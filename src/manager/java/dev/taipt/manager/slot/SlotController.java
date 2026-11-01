package dev.taipt.manager.slot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import javax.swing.SwingUtilities;

import org.microemu.app.Config;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.MultiScreenPanel;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.mod.ModStatus;
import dev.taipt.manager.mod.SkillNames;
import dev.taipt.manager.perf.Perf;
import dev.taipt.manager.store.MapNames;
import dev.taipt.manager.store.ModRms;

/**
 * Watches the emulator slots and logs accounts into them.
 *
 * Everything runs on one thread ("manager-poll"): the 1 s poll and the login/logout requests, so the session table
 * needs no locking. Swing objects (slot list, loadGame, close) are touched through invokeAndWait; the game snapshot
 * (reflection, may block on the slot classloader) is read on the poll thread. Reading state sends nothing to the
 * game server. A failed or dropped login is retried on its own only for accounts with auto login on (AutoLogin).
 */
public final class SlotController implements LoginTarget {
    public interface Listener {
        /** Called on the Swing thread after every poll and every session change. */
        void onUpdate(List<SlotInfo> slots, Map<String, AccountSession> sessions);
    }

    /** pickSlot result: no empty slot, open one more tab. */
    static final int NEW_TAB = -1;
    /** Slots open at once (Settings.maxSlots). */
    private volatile int maxSlots = 10;
    private static final long LOAD_TIMEOUT_MS = 60_000;
    private static final long LOGIN_TIMEOUT_MS = 45_000;
    /** A dialog that appears this long after the login command, before the game screen, is taken as the error. */
    private static final long DIALOG_GRACE_MS = 5_000;
    /** Polls in a row without the game screen before an in-game account counts as disconnected. */
    private static final int MISSING_POLLS = 3;

    private static final class Raw {
        final int id;
        final SlotInfo.Emu emu;
        final ClassLoader loader;
        final boolean showing;

        Raw(int id, SlotInfo.Emu emu, ClassLoader loader, boolean showing) {
            this.id = id;
            this.emu = emu;
            this.loader = loader;
            this.showing = showing;
        }
    }

    /** Last visibility sent to each slot's game, by class loader (a reload starts visible). */
    private final Map<Integer, Object[]> renderSent = new HashMap<>();

    /** Mutable session, poll thread only. */
    /** Pause between two "offline" nudges of a game stuck on its login screen. */
    private static final long NUDGE_MS = 5_000L;

    private static final class Session {
        final Account account;
        final int attempt;
        AccountSession.State state = AccountSession.State.LOADING;
        int slotId;
        long deadline;
        long postedAt;
        int postedSeq;
        String dialogAtPost = "";
        /** Last "offline" sent to bring the game back from its login screen to the server list. */
        long nudgedAt;
        boolean downloadRequested;
        int lastPercent = -1;
        int missing;
        String charName = "";
        String map = "";
        String error = "";
        /** Snapshot seq when the mod group was sent; -1 when not sent. */
        int modPostedSeq = -1;
        Map<String, String> modDesired = Collections.emptyMap();
        final Set<String> modMatched = new HashSet<>();
        ModStatus mod = ModStatus.NONE;
        boolean modKeysChecked;
        /** Alert latches: captcha shown, stamina empty, names already reported in this map. */
        boolean captchaSeen;
        boolean staminaSeen;
        String alertMap = "";
        final Set<String> knownPlayers = new HashSet<>();
        final Set<String> knownBosses = new HashSet<>();
        final List<String> newStrangers = new ArrayList<>();
        final Map<String, String> spendSeen = new HashMap<>();
        long strangerLogAt;
        /** Crowded server: connection drops seen while logging in, the last connected flag, last progress line. */
        int drops;
        int offlinePolls;
        boolean wasConnected;
        long progressLogAt;
        /** WAITING: when the next attempt starts. */
        long retryAt;
        /** In game: current map id, and since when the account is in game. */
        int mapId = -1;
        int zone = -1;
        /** Lịch sử nhặt: the last pick sequence of this game load already written. */
        final int[] pickSeq = {0};
        /** Săn boss sự kiện: the hunter's last warning, logged once each time it changes. */
        String eventWarn = "";
        /** In game: "x,y" of the character, for Go back to the same point after a drop. */
        String pos = "";
        /** Go back: tries so far to get back to the zone held before a drop, and when the last one was sent. */
        int zoneAsks;
        long zoneAskedAt;
        long inGameSince;
        /** Auto map: the goto state last logged ("ok:5", "need:..."), the capsule landing list last saved. */
        String gotoLogged = "";
        String capsuleSaved = "";
        /** Probe 6/13: an apply was sent and its result is not in yet. */
        boolean perfAwait;

        Session(Account account, int attempt) {
            this.account = account;
            this.attempt = attempt;
        }

        AccountSession view() {
            return new AccountSession(state, slotId, charName, map, error, attempt, mod);
        }
    }

    private final MultiScreenPanel screens;
    private final String launchJar;
    private final Map<Integer, GameLink> links = new HashMap<>();
    private final Map<Integer, SlotInfo> lastLogged = new HashMap<>();
    private final Map<Integer, ClassLoader> loaders = new HashMap<>();
    private final Map<String, Session> sessions = new LinkedHashMap<>();
    private final Map<String, Integer> attempts = new ConcurrentHashMap<>();
    /** Auto login, poll thread only: attempts in a row per account, and the map to walk back to after a drop. */
    private final Map<String, Integer> retries = new HashMap<>();
    private final Map<String, Integer> returnMap = new HashMap<>();
    /** Go back: the map and zone the account held when it dropped, poll thread only. */
    private final Map<String, int[]> returnZone = new HashMap<>();
    /** Go back "đúng vị trí": the point ("x,y") held when it dropped, walked to once back in the zone. */
    private final Map<String, String> returnPos = new HashMap<>();
    private final Set<String> knownServers = new LinkedHashSet<>();
    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private final ScheduledExecutorService worker = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = new Thread(r, "manager-poll");
        t.setDaemon(true);
        return t;
    });
    private volatile List<SlotInfo> current = Collections.emptyList();
    private volatile Map<String, AccountSession> published = Collections.emptyMap();
    private volatile List<String> servers = Collections.emptyList();
    private volatile String gameJar = "";
    private volatile int dialMs = 1500;
    private volatile int keyWaitMs = 3000;
    private volatile int maxDialing = 2;
    /** Mod group values for an account id (empty: no group). Set by the window, read on the poll thread. */
    private volatile Function<String, Map<String, String>> modValues = id -> Collections.emptyMap();
    private volatile Path accountDataDir = Config.getConfigPath().toPath().resolve("manager").resolve("accounts");

    /** @param launchJar the game jar the emulator was started with, used when the settings name none */
    public SlotController(MultiScreenPanel screens, String launchJar) {
        this.screens = screens;
        this.launchJar = launchJar != null ? launchJar : "";
    }

    public void start() {
        worker.scheduleWithFixedDelay(() -> safely(this::poll), 0, 1, TimeUnit.SECONDS);
    }

    public void addListener(Listener l) {
        listeners.add(l);
    }

    public void setModValues(Function<String, Map<String, String>> provider) {
        modValues = provider;
    }

    /** Sends each account's mod group again, to those of them that are in game. */
    public void applyMods(Collection<String> accountIds) {
        List<String> ids = new ArrayList<>(accountIds);
        long queued = System.nanoTime();
        for (String id : ids) Perf.mark("apply:" + id, queued); // probe 6/13: ack seen on the Swing thread
        worker.execute(() -> safely(() -> {
            Perf.record("apply.queue", (System.nanoTime() - queued) / 1000L); // probe 4
            for (String id : ids) {
                Session s = sessions.get(id);
                if (s != null && s.state == AccountSession.State.IN_GAME) {
                    sendMods(s);
                    s.perfAwait = Perf.ON;
                    sendTravel(s);
                    goToGoal(s, slotInfo(s.slotId));
                }
            }
            publish();
        }));
    }

    /** Walks each account that is in game to a map (the game's Xmap stepper, walking mode). */
    public void gotoMap(Collection<String> accountIds, int mapId) {
        List<String> ids = new ArrayList<>(accountIds);
        worker.execute(() -> safely(() -> {
            for (String id : ids) {
                Session s = sessions.get(id);
                if (s != null && s.state == AccountSession.State.IN_GAME) {
                    link(s.slotId).post(loaders.get(s.slotId), "goto", String.valueOf(mapId));
                    s.gotoLogged = "";
                    ManagerLog.info(s.account, "đi tới " + MapNames.label(mapId) + ".");
                }
            }
        }));
    }

    /** "map [mapId] khu z, x,y" of an account in game, or "" (from the last poll). */
    public String position(String accountId) {
        Session s = sessions.get(accountId);
        if (s == null || s.state != AccountSession.State.IN_GAME) {
            return "";
        }
        for (SlotInfo i : current) {
            if (i.slotId == s.slotId) {
                return i.map + " [" + i.mapId + "] khu " + i.zone + ", " + i.pos;
            }
        }
        return "";
    }

    /** A one-shot player action on each account in game (hook.control.Actions: capsule, earring, zone N, uppoint S). */
    public void act(Collection<String> accountIds, String action, String arg, String logText) {
        List<String> ids = new ArrayList<>(accountIds);
        worker.execute(() -> safely(() -> {
            for (String id : ids) {
                Session s = sessions.get(id);
                if (s != null && s.state == AccountSession.State.IN_GAME) {
                    if (arg.isEmpty()) {
                        link(s.slotId).post(loaders.get(s.slotId), "act", action);
                    } else {
                        link(s.slotId).post(loaders.get(s.slotId), "act", action, arg);
                    }
                    ManagerLog.info(s.account, logText + ".");
                }
            }
        }));
    }

    /** Walk home and move every bag stack of these item ids into the chest (hook.item.StashTrip). */
    public void stash(Collection<String> accountIds, String itemIds) {
        List<String> ids = new ArrayList<>(accountIds);
        worker.execute(() -> safely(() -> {
            for (String id : ids) {
                Session s = sessions.get(id);
                if (s != null && s.state == AccountSession.State.IN_GAME) {
                    link(s.slotId).post(loaders.get(s.slotId), "stash", itemIds);
                    ManagerLog.info(s.account, "về nhà cất " + itemIds + " vào rương.");
                }
            }
        }));
    }

    public void setMaxSlots(int max) {
        maxSlots = max;
    }

    public int maxSlots() {
        return maxSlots;
    }

    /** Crowded-server dialing for auto login accounts (Settings.dialMs, keyWaitMs, maxDialing). */
    public void setDialing(int dialMs, int keyWaitMs, int maxDialing) {
        this.dialMs = dialMs;
        this.keyWaitMs = keyWaitMs;
        this.maxDialing = maxDialing;
    }

    public void setGameJar(String path) {
        gameJar = path != null ? path : "";
    }

    /** The jar a login loads: the one in the settings, else the one the emulator was started with. */
    public String effectiveGameJar() {
        return gameJar.isEmpty() ? launchJar : gameJar;
    }

    public List<SlotInfo> slots() {
        return current;
    }

    /** Server names seen in any slot so far, in the game's order. */
    public List<String> knownServers() {
        return servers;
    }

    @Override
    public AccountSession session(String accountId) {
        AccountSession s = published.get(accountId);
        if (s != null) {
            return s;
        }
        Integer n = attempts.get(accountId);
        return n == null ? AccountSession.IDLE : new AccountSession(AccountSession.State.IDLE, 0, "", "", "", n);
    }

    /** A login asked for by the user: starts the auto login count again. */
    @Override
    public void login(Account a) {
        worker.execute(() -> safely(() -> {
            retries.remove(a.id);
            returnMap.remove(a.id);
            returnZone.remove(a.id);
            returnPos.remove(a.id);
            doLogin(a);
        }));
    }

    /** Closes the account's slot and forgets the session. */
    public void logout(String accountId) {
        worker.execute(() -> safely(() -> doLogout(accountId)));
    }

    /**
     * @param ids   slot ids in order
     * @param empty the ids that are empty and free
     * @return the slot to use, NEW_TAB to open one more, or 0 when all max slots are busy
     */
    static int pickSlot(List<Integer> ids, Set<Integer> empty, int preferred, int max) {
        if (preferred > 0 && empty.contains(preferred)) {
            return preferred;
        }
        for (int id : ids) {
            if (empty.contains(id)) {
                return id;
            }
        }
        return ids.size() < max ? NEW_TAB : 0;
    }

    private void doLogin(Account a) throws Exception {
        Session old = sessions.get(a.id);
        if (old != null && (old.state.busy() || old.state == AccountSession.State.IN_GAME)) {
            ManagerLog.warn(a, "đang chạy, bỏ qua.");
            return;
        }
        if (old != null && old.state == AccountSession.State.WAITING && old.slotId > 0 && retryInSlot(old)) {
            return; // auto login kept the game loaded: log in again from its server list
        }
        if (old != null && old.slotId > 0) {
            closeSlot(old.slotId, old.account); // retry after FAILED/DISCONNECTED: start from a fresh slot
        }

        Session s = new Session(a, attempts.merge(a.id, 1, Integer::sum));
        sessions.put(a.id, s);
        File jar = new File(effectiveGameJar());
        if (!jar.isFile()) {
            fail(s, "Không tìm thấy file game: " + jar);
            return;
        }
        if (!a.proxyId.isEmpty()) {
            ProxyInfo px = ProxyManager.getInstance().getProxyById(a.proxyId);
            if (px == null || !px.isEnabled()) {
                fail(s, "Proxy " + a.proxyId + " không còn hoặc đang tắt; không đăng nhập bằng IP máy thay thế.");
                return;
            }
        }

        int[] chosen = {0};
        SwingUtilities.invokeAndWait(() -> {
            EmulatorSlotPanel slot = chooseSlot(a.preferredSlot);
            if (slot == null) {
                return;
            }
            chosen[0] = slot.getSlotId();
            wipeLoginData(chosen[0]);
            try {
                ModRms.restoreToSlot(accountDir(a), slotDir(chosen[0]), ModRms.suiteName(jar));
            } catch (IOException e) {
                ManagerLog.warn(a, "không chép được cài đặt mod vào slot " + chosen[0] + ": " + e);
            }
            ProxyManager.getInstance().assignProxy("slot_" + chosen[0], a.proxyId.isEmpty() ? null : a.proxyId);
            slot.updateProxyStatus();
            slot.loadGame(jar);
        });
        if (chosen[0] == 0) {
            fail(s, "Hết slot trống (tối đa " + maxSlots + "; tăng trong Cài đặt).");
            return;
        }
        s.slotId = chosen[0];
        s.deadline = System.currentTimeMillis() + LOAD_TIMEOUT_MS;
        ManagerLog.info(a, "→ slot " + s.slotId + (a.proxyId.isEmpty() ? "" : ", proxy " + a.proxyId)
            + ". Nạp game.");
        publish();
    }

    /**
     * Auto login: the next attempt in the slot that is still loaded (its game waits offline on the server list, see
     * scheduleRetry), instead of closing it and loading the jar again. False when the slot is no longer usable.
     */
    private boolean retryInSlot(Session old) {
        SlotInfo si = slotInfo(old.slotId);
        if (si == null || si.emu != SlotInfo.Emu.RUNNING) {
            return false;
        }
        Session s = new Session(old.account, attempts.merge(old.account.id, 1, Integer::sum));
        s.slotId = old.slotId;
        s.state = AccountSession.State.READY;
        s.deadline = System.currentTimeMillis() + LOAD_TIMEOUT_MS;
        sessions.put(old.account.id, s);
        ManagerLog.info(old.account, "đăng nhập lại trong slot " + s.slotId + ", không nạp lại game.");
        publish();
        return true;
    }

    /** Swing thread. */
    private EmulatorSlotPanel chooseSlot(int preferred) {
        List<Integer> ids = new ArrayList<>();
        Set<Integer> empty = new HashSet<>();
        Set<Integer> taken = new HashSet<>();
        for (Session s : sessions.values()) {
            taken.add(s.slotId);
        }
        for (EmulatorSlotPanel p : screens.getAllSlots()) {
            ids.add(p.getSlotId());
            if (p.getCurrentState() == EmulatorSlotPanel.State.EMPTY && !taken.contains(p.getSlotId())) {
                empty.add(p.getSlotId());
            }
        }
        int id = pickSlot(ids, empty, preferred, maxSlots);
        if (id == NEW_TAB) {
            screens.addNewTab();
            List<EmulatorSlotPanel> all = screens.getAllSlots();
            for (EmulatorSlotPanel p : all) {
                if (!ids.contains(p.getSlotId())) {
                    return p;
                }
            }
            return null;
        }
        return id > 0 ? screens.getSlot(id) : null;
    }

    private void doLogout(String accountId) throws Exception {
        retries.remove(accountId);
        returnMap.remove(accountId);
        returnZone.remove(accountId);
        Session s = sessions.remove(accountId);
        if (s == null) {
            return;
        }
        if (s.slotId > 0) {
            closeSlot(s.slotId, s.account);
        }
        ManagerLog.info(s.account, "thoát" + (s.slotId > 0 ? ", trả slot " + s.slotId : "") + ".");
        publish();
    }

    private void closeSlot(int slotId, Account owner) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            EmulatorSlotPanel p = screens.getSlot(slotId);
            if (p != null) {
                p.destroyCurrentMidlet();
                p.setState(EmulatorSlotPanel.State.EMPTY);
            }
        });
        releaseSlot(slotId, owner);
    }

    /** The slot is empty: keep the account's mod settings, then remove them and the saved login from the slot. */
    private void releaseSlot(int slotId, Account owner) {
        try {
            ModRms.saveToAccount(slotDir(slotId), accountDir(owner));
        } catch (IOException e) {
            ManagerLog.warn(owner, "không lưu được cài đặt mod từ slot " + slotId + ": " + e);
        }
        wipeLoginData(slotId);
    }

    private Path accountDir(Account a) {
        return accountDataDir.resolve(a.id).resolve("rms");
    }

    private static File slotDir(int slotId) {
        return new File(Config.getConfigPath(), "slot_" + slotId);
    }

    /**
     * Deletes the account records the game keeps in the slot's RMS (acc, pass, userAo<server>), so a reused slot
     * cannot log in the previous account on its own and no password stays behind (DESIGN.md 3.3).
     */
    static void wipeLoginData(int slotId) {
        File[] suites = new File(Config.getConfigPath(), "slot_" + slotId).listFiles();
        if (suites == null) {
            return;
        }
        for (File suite : suites) {
            File[] files = suite.isDirectory() ? suite.listFiles() : null;
            if (files == null) {
                continue;
            }
            for (File f : files) {
                String n = f.getName();
                if (n.equals("vjacc.rs") || n.equals("vjpass.rs") || (n.startsWith("vjuserAo") && n.endsWith(".rs"))) {
                    if (!f.delete()) {
                        ManagerLog.warn("không xoá được " + f);
                    }
                }
            }
        }
    }

    private void poll() throws Exception {
        long perfT0 = Perf.start();
        List<Raw> raws = new ArrayList<>();
        long perfWait = Perf.start();
        SwingUtilities.invokeAndWait(() -> {
            for (EmulatorSlotPanel p : screens.getAllSlots()) {
                raws.add(new Raw(p.getSlotId(), SlotInfo.Emu.valueOf(p.getCurrentState().name()), p.slotClassLoader,
                    p.isShowing()));
            }
        });
        Perf.end("poll.edtwait", perfWait); // probe 3: how long the poll waited for the Swing thread

        Map<Integer, SlotInfo> byId = new HashMap<>();
        List<SlotInfo> infos = new ArrayList<>();
        loaders.clear();
        for (Raw r : raws) {
            long perfSlot = Perf.start();
            Map<String, String> snap = null;
            if (r.emu == SlotInfo.Emu.RUNNING) {
                snap = link(r.id).snapshot(r.loader);
                loaders.put(r.id, r.loader);
                if (snap != null) shareIcons(r.id, r.loader);
                Object[] sent = renderSent.get(r.id);
                if (snap != null && (sent == null || sent[0] != r.loader || (Boolean) sent[1] != r.showing)) {
                    // slots not on screen (other tabs) paint about once a second to save CPU
                    if (link(r.id).setVisible(r.loader, r.showing)) {
                        renderSent.put(r.id, new Object[] {r.loader, r.showing});
                    }
                }
            }
            SlotInfo info = new SlotInfo(r.id, r.emu, snap);
            if (snap != null) Perf.end("poll.slot", perfSlot); // snapshot copy + SlotInfo of one slot
            if (!info.equals(lastLogged.get(r.id))) {
                System.out.println("[manager] " + info.summary()); // stdout only: too chatty for the window
                lastLogged.put(r.id, info);
            }
            SkillNames.learn(info.skillset);
            MapNames.learn(info.maps);
            dev.taipt.manager.store.MobNames.learn(info.mobTypes);
            dev.taipt.manager.store.ItemNames.learn(info.items);
            dev.taipt.manager.store.ItemNames.seeBag(info.bag);
            dev.taipt.manager.store.ItemNames.seeGround(info.ground);
            dev.taipt.manager.store.BossNames.learn(info.bossIcons);
            if (knownServers.addAll(info.servers)) {
                servers = Collections.unmodifiableList(new ArrayList<>(knownServers));
            }
            byId.put(r.id, info);
            infos.add(info);
        }
        current = Collections.unmodifiableList(infos);
        fetchIcons();

        for (Session s : new ArrayList<>(sessions.values())) {
            advance(s, byId.get(s.slotId));
        }
        // after advance: this poll's slot list predates the new attempt, its slot would look closed by hand
        long now = System.currentTimeMillis();
        for (Session s : new ArrayList<>(sessions.values())) {
            if (s.state == AccountSession.State.WAITING && now >= s.retryAt) {
                ManagerLog.info(s.account, "tự đăng nhập lại (lần " + retries.getOrDefault(s.account.id, 0) + ").");
                doLogin(s.account);
            }
        }
        shareOwners();
        bossScan(now);
        long perfPub = Perf.start();
        publish();
        Perf.end("poll.publish", perfPub);
        Perf.end("poll", perfT0);
    }

    /** Rà boss: when each account of a group last asked for a zone (poll thread). */
    private final Map<String, Long> scanAskedAt = new HashMap<>();
    private static final long SCAN_ASK_MS = 15_000L;

    /**
     * "Rà boss" of Auto boss: the accounts of a group that have it on stand in different zones of their map; when one
     * of them sees a boss of the group's list (any boss when the list is empty), the others in that map ask for its
     * zone, like a player. One zone request per account per 15 s.
     */
    private void bossScan(long now) {
        Map<String, List<Session>> groups = new LinkedHashMap<>();
        for (Session s : sessions.values()) {
            if (s.state != AccountSession.State.IN_GAME) continue;
            Map<String, String> v = modValues.apply(s.account.id);
            if ("1".equals(v.get("bossscan")) && !s.account.profileId.isEmpty()) {
                groups.computeIfAbsent(s.account.profileId, k -> new ArrayList<>()).add(s);
            }
        }
        for (List<Session> group : groups.values()) {
            if (group.size() < 2) continue;
            List<String> names = new ArrayList<>();
            for (String n : modValues.apply(group.get(0).account.id).getOrDefault("bossnames", "").split(",")) {
                if (!n.trim().isEmpty()) names.add(n.trim().toLowerCase());
            }
            SlotInfo seen = null;
            Session finder = null;
            for (Session s : group) {
                SlotInfo i = slotInfo(s.slotId);
                if (i != null && i.zone >= 0 && wantedBoss(i.bosses, names)) {
                    seen = i;
                    finder = s;
                    break;
                }
            }
            if (seen != null) {
                for (Session s : group) {
                    SlotInfo i = slotInfo(s.slotId);
                    if (s != finder && i != null && i.mapId == seen.mapId && i.zone != seen.zone) {
                        askZone(s, seen.zone, now, "rà boss: boss ở khu " + seen.zone + " (" + finder.account.label + " thấy)");
                    }
                }
                continue;
            }
            // nobody sees one: one account per zone, the later ones of a shared zone move to the lowest free zone
            Map<Integer, Set<Integer>> used = new HashMap<>();
            List<Session> sorted = new ArrayList<>(group);
            sorted.sort((a, b) -> a.account.id.compareTo(b.account.id));
            for (Session s : sorted) {
                SlotInfo i = slotInfo(s.slotId);
                if (i == null || i.zone < 0) continue;
                Set<Integer> zones = used.computeIfAbsent(i.mapId, k -> new HashSet<>());
                if (zones.add(i.zone)) continue;
                int free = 0;
                while (zones.contains(free)) free++;
                zones.add(free);
                askZone(s, free, now, "rà boss: đứng ở khu " + free);
            }
        }
    }

    static boolean wantedBoss(List<String> bosses, List<String> names) {
        for (String b : bosses) {
            if (names.isEmpty()) return true;
            for (String n : names) {
                if (b.toLowerCase().contains(n)) return true;
            }
        }
        return false;
    }

    private void askZone(Session s, int zone, long now, String why) {
        Long at = scanAskedAt.get(s.account.id);
        if (at != null && now - at < SCAN_ASK_MS) return;
        scanAskedAt.put(s.account.id, now);
        link(s.slotId).post(loaders.get(s.slotId), "act", "zone", String.valueOf(zone));
        ManagerLog.info(s.account, why + ".");
    }

    /**
     * Go back after a drop: after the relogin, once back in the map it held, asks for the old zone
     * like a player (at most 3 times, 15 s apart). Forgets it once there, or after the tries.
     */
    private void zoneBack(Session s, SlotInfo slot, long now) {
        int[] back = returnZone.get(s.account.id);
        if (slot.mapId != back[0] || slot.zone < 0) {
            return; // walkBack still on its way
        }
        if (slot.zone == back[1] || s.zoneAsks >= 3) {
            returnZone.remove(s.account.id);
            s.zone = slot.zone;
            String p = returnPos.remove(s.account.id);
            if (slot.zone == back[1] && p != null && "2".equals(modValues.apply(s.account.id).get("gb"))) {
                link(s.slotId).post(loaders.get(s.slotId), "act", "move", p);
                ManagerLog.info(s.account, "về lại vị trí " + p + " như trước khi mất kết nối.");
            }
            return;
        }
        if (now - s.zoneAskedAt >= 15_000L) {
            s.zoneAsks++;
            s.zoneAskedAt = now;
            link(s.slotId).post(loaders.get(s.slotId), "act", "zone", String.valueOf(back[1]));
            ManagerLog.info(s.account, "về lại khu " + back[1] + " như trước khi mất kết nối.");
        }
    }

    /** "Auto login" of the account's mod group; on unless the group turns it off (enhance-plan.md). */
    private boolean autoLogin(Account a) {
        return !"0".equals(modValues.apply(a.id).get("autologin"));
    }

    /** "Go back" of the account's mod group: walk back to the map and zone held before a drop. */
    private boolean goBack(Account a) {
        String v = modValues.apply(a.id).get("gb");
        return v != null && !"0".equals(v);
    }

    private void advance(Session s, SlotInfo slot) throws Exception {
        long now = System.currentTimeMillis();
        AccountSession.State st = s.state;
        if (s.slotId > 0 && (slot == null || slot.emu == SlotInfo.Emu.EMPTY)) {
            // closed by hand (the slot's × button) or the tab was removed
            sessions.remove(s.account.id);
            releaseSlot(s.slotId, s.account);
            ManagerLog.info(s.account, "slot " + s.slotId + " đã đóng.");
            return;
        }
        if (slot == null) {
            return;
        }
        switch (st) {
            case LOADING:
            case READY:
                if (slot.emu == SlotInfo.Emu.ERROR) {
                    fail(s, "Lỗi nạp game vào slot " + s.slotId + ".");
                } else if (slot.emu == SlotInfo.Emu.RUNNING && slot.screen == SlotInfo.Screen.SERVER_LIST
                    && !slot.servers.isEmpty() && slot.data.equals("ready")) {
                    if (autoLogin(s.account) && dialingCount() >= maxDialing) {
                        s.deadline = now + LOAD_TIMEOUT_MS; // wait for a dialing slot to get in or give up
                        s.state = AccountSession.State.READY;
                    } else {
                        sendLogin(s, slot, now);
                    }
                } else if (slot.emu == SlotInfo.Emu.RUNNING && slot.screen == SlotInfo.Screen.SERVER_LIST
                    && !slot.data.isEmpty() && !slot.data.equals("ready")) {
                    s.state = AccountSession.State.READY;
                    if (!s.downloadRequested) {
                        s.downloadRequested = link(s.slotId).post(loaders.get(s.slotId), "download");
                        ManagerLog.info(s.account, "slot " + s.slotId + " chưa có dữ liệu game, tải lần đầu.");
                    }
                    if (slot.percent != s.lastPercent) {
                        s.lastPercent = slot.percent;
                        s.deadline = now + LOAD_TIMEOUT_MS; // still downloading: keep waiting
                    }
                } else if (slot.emu == SlotInfo.Emu.RUNNING && slot.screen == SlotInfo.Screen.LOGIN && !slot.connected
                    && now - s.nudgedAt >= NUDGE_MS) {
                    // the game left the server list between two attempts (after "Hệ thống đang quá tải"): the login
                    // command starts from the server list, so bring it back instead of waiting out LOAD_TIMEOUT_MS
                    s.nudgedAt = now;
                    link(s.slotId).post(loaders.get(s.slotId), "offline");
                } else if (now > s.deadline) {
                    fail(s, "Quá " + LOAD_TIMEOUT_MS / 1000 + " s chưa tới màn chọn server.");
                } else if (st == AccountSession.State.LOADING && slot.emu == SlotInfo.Emu.RUNNING) {
                    s.state = AccountSession.State.READY;
                    titleSlot(s.slotId, s.account.label);
                }
                break;
            case LOGGING_IN:
                if (slot.screen == SlotInfo.Screen.IN_GAME) {
                    s.state = AccountSession.State.IN_GAME;
                    s.charName = slot.charName;
                    s.map = slot.map;
                    s.mapId = slot.mapId;
                    s.inGameSince = now;
                    dev.taipt.manager.store.ItemIcons.retryAbsent();
                    ManagerLog.ok(s.account, "vào game" + (slot.map.isEmpty() ? "" : ", " + slot.map)
                        + (slot.dials > 0 ? " (gọi " + slot.dials + " lần, key sau " + slot.keyMs + " ms)" : "") + ".");
                    sendMods(s);
                    sendTravel(s);
                    if (!walkBack(s, slot)) goToGoal(s, slot);
                } else if (slot.seq > s.postedSeq && !slot.error.isEmpty()) {
                    fail(s, slot.error);
                } else if (!slot.dialog.isEmpty() && !slot.dialog.equals(s.dialogAtPost)
                    && now - s.postedAt > DIALOG_GRACE_MS) {
                    fail(s, "Game báo: " + slot.dialog);
                } else if (now > s.deadline) {
                    fail(s, s.drops > 0 || s.offlinePolls > 5
                        ? "Server đông: " + (now - s.postedAt) / 60_000 + " phút vẫn chưa vào được."
                        : "Quá " + LOGIN_TIMEOUT_MS / 1000 + " s chưa vào game.");
                } else {
                    busyServer(s, slot, now);
                }
                break;
            case IN_GAME:
                updateMods(s, slot);
                alerts(s, slot);
                if (slot.screen == SlotInfo.Screen.IN_GAME && slot.connected) {
                    s.missing = 0;
                    s.charName = slot.charName;
                    s.map = slot.map;
                    s.mapId = slot.mapId;
                    if (returnZone.containsKey(s.account.id)) {
                        zoneBack(s, slot, now);
                    } else {
                        s.zone = slot.zone;
                        s.pos = slot.pos;
                    }
                    if (now - s.inGameSince >= AutoLogin.STABLE_MS) {
                        retries.remove(s.account.id);
                    }
                    travelProgress(s, slot);
                    recordPicks(s, slot);
                    String warn = slot.event.getOrDefault("warn", "");
                    if (!warn.equals(s.eventWarn)) {
                        s.eventWarn = warn;
                        if (!warn.isEmpty()) ManagerLog.warn(s.account, "Săn boss sự kiện: " + warn + ".");
                    }
                } else if (slot.connected && slot.screen == SlotInfo.Screen.OTHER) {
                    s.missing = 0; // another game screen while still online (seen on Vũ trụ 15), not a drop
                } else if (++s.missing >= MISSING_POLLS) {
                    s.state = AccountSession.State.DISCONNECTED;
                    String why = "Mất kết nối" + (slot.dialog.isEmpty() ? "." : " (game báo: " + slot.dialog + ").");
                    if (autoLogin(s.account) && goBack(s.account) && s.mapId >= 0) {
                        returnMap.put(s.account.id, s.mapId);
                        if (s.zone >= 0 && !"3".equals(modValues.apply(s.account.id).get("gb"))) { // 3: map only
                            returnZone.put(s.account.id, new int[] {s.mapId, s.zone});
                            if (!s.pos.isEmpty()) returnPos.put(s.account.id, s.pos);
                        }
                    }
                    if (!scheduleRetry(s, why, true)) {
                        ManagerLog.warn(s.account, why + " (slot " + s.slotId + "). Không tự đăng nhập lại.");
                    }
                }
                break;
            case DISCONNECTED:
                if (slot.screen == SlotInfo.Screen.IN_GAME && slot.connected) {
                    s.state = AccountSession.State.IN_GAME;
                    s.missing = 0;
                    ManagerLog.ok(s.account, "đã vào lại game.");
                }
                break;
            default:
                break;
        }
    }

    private Set<String> ownersSent = new HashSet<>();

    /** Tells every game which characters are ours (for bean donation to own accounts only). */
    private void shareOwners() {
        Set<String> names = new java.util.TreeSet<>();
        for (Session s : sessions.values()) {
            if (s.state == AccountSession.State.IN_GAME && !s.charName.isEmpty()) names.add(s.charName);
        }
        if (names.equals(ownersSent)) {
            return;
        }
        List<String> cmd = new ArrayList<>();
        cmd.add("owners");
        cmd.addAll(names);
        for (Session s : sessions.values()) {
            if (s.state == AccountSession.State.IN_GAME) {
                link(s.slotId).post(loaders.get(s.slotId), cmd.toArray(new String[0]));
            }
        }
        ownersSent = names;
    }

    /** Sends the account's mod group to its game (MODS.md 4.2); the hook runs it once the bag is loaded. */
    private void sendMods(Session s) {
        Map<String, String> values = modValues.apply(s.account.id);
        List<String> args = ModCatalog.applyArgs(values);
        if (args.isEmpty()) {
            s.modPostedSeq = -1;
            s.mod = ModStatus.NONE;
            return;
        }
        List<String> cmd = new ArrayList<>();
        cmd.add("mod");
        cmd.addAll(args);
        SlotInfo slot = slotInfo(s.slotId);
        if (slot == null || !link(s.slotId).post(loaders.get(s.slotId), cmd.toArray(new String[0]))) {
            ManagerLog.warn(s.account, "không gửi được nhóm mod.");
            return;
        }
        Map<String, String> desired = new LinkedHashMap<>();
        for (int i = 0; i + 1 < args.size(); i += 2) {
            desired.put(args.get(i), args.get(i + 1));
        }
        s.modDesired = desired;
        s.modPostedSeq = slot.seq;
        s.modMatched.clear();
        s.mod = ModStatus.NONE;
        ManagerLog.info(s.account, "áp nhóm mod (" + desired.size() + " giá trị).");
    }

    private void updateMods(Session s, SlotInfo slot) {
        if (!s.modKeysChecked && !slot.modKeys.isEmpty()) {
            s.modKeysChecked = true;
            Set<String> hook = new HashSet<>(Arrays.asList(slot.modKeys.split(",")));
            Set<String> cat = new HashSet<>(ModCatalog.hookKeys()); // manager-only keys never reach the game
            if (!hook.equals(cat)) {
                ManagerLog.warn("Slot " + s.slotId + ": key mod của game khác catalog của manager (game "
                    + hook.size() + ", manager " + cat.size() + "). Build lại game.jar.");
            }
        }
        if (s.modPostedSeq < 0 || slot.seq <= s.modPostedSeq) {
            return;
        }
        ModStatus.State before = s.mod.state;
        s.mod = ModStatus.compute(s.modDesired, slot.mod, slot.modResult, slot.buff, s.modMatched);
        if (s.perfAwait) {
            s.perfAwait = false;
            acked.add(s.account.id);
        }
        if (s.mod.state != before && s.mod.state != ModStatus.State.OK) {
            ManagerLog.warn(s.account, "mod " + s.mod.state.label.toLowerCase() + ": "
                + String.join("; ", s.mod.details));
        }
    }

    /**
     * Alerts across slots (features/display-perf-misc.md (b)): captcha (the farm engine pauses itself; the user must
     * answer it by hand, never automatically), empty stamina, strangers and bosses entering the map. Own accounts are
     * not strangers. Each event is reported once per map visit.
     */
    private void alerts(Session s, SlotInfo slot) {
        if (slot.captcha && !s.captchaSeen) {
            ManagerLog.error(s.account, "(slot " + s.slotId + ") CAPTCHA — cần trả lời bằng tay. Tàn sát v2 đã tạm dừng.");
            java.awt.Toolkit.getDefaultToolkit().beep();
            SwingUtilities.invokeLater(() -> {
                EmulatorSlotPanel p = screens.getSlot(s.slotId);
                if (p != null) screens.setActiveSlot(p);
            });
        }
        s.captchaSeen = slot.captcha;
        for (Map.Entry<String, String> e : slot.spend.entrySet()) {
            String before = s.spendSeen.put(e.getKey(), e.getValue());
            if (before != null && !before.equals(e.getValue())) {
                ModCatalog.Feature f = ModCatalog.get(e.getKey());
                ManagerLog.warn(s.account, "(slot " + s.slotId + ") " + (f != null ? f.label : e.getKey()) + " — lần thứ " + e.getValue()
                    + " trong phiên.");
            }
        }
        if (slot.stamina <= 0 && !s.staminaSeen && slot.screen == SlotInfo.Screen.IN_GAME) {
            ManagerLog.warn(s.account, "(slot " + s.slotId + ") hết thể lực, không đánh được.");
        }
        s.staminaSeen = slot.stamina <= 0;
        if (!slot.map.equals(s.alertMap)) {
            s.alertMap = slot.map;
            s.knownPlayers.clear();
            s.knownPlayers.addAll(slot.players); // who was already there is not news
            s.knownBosses.clear();
        }
        Set<String> own = new HashSet<>();
        for (Session o : sessions.values()) {
            if (!o.charName.isEmpty()) own.add(o.charName);
        }
        for (String p : slot.players) {
            if (s.knownPlayers.add(p) && !own.contains(p)) {
                s.newStrangers.add(p);
            }
        }
        long now = System.currentTimeMillis();
        if (!s.newStrangers.isEmpty() && now - s.strangerLogAt >= 60_000) { // busy maps: one line a minute at most
            List<String> shown = s.newStrangers.subList(0, Math.min(3, s.newStrangers.size()));
            ManagerLog.warn(s.account, "(slot " + s.slotId + ") " + s.newStrangers.size() + " người lạ vào map " + slot.map + ": "
                + String.join(", ", shown) + (s.newStrangers.size() > 3 ? "…" : "") + ".");
            s.newStrangers.clear();
            s.strangerLogAt = now;
        }
        for (String b : slot.bosses) {
            if (s.knownBosses.add(b)) {
                ManagerLog.warn(s.account, "(slot " + s.slotId + ") boss trong map " + slot.map + ": " + b + ".");
            }
        }
    }

    private SlotInfo slotInfo(int slotId) {
        for (SlotInfo i : current) {
            if (i.slotId == slotId) {
                return i;
            }
        }
        return null;
    }

    /**
     * Crowded server: the game reconnects every ~5 s on the server screen until the server answers the key exchange;
     * a dropped connection may last less than one poll. With auto login, every poll that sees the game offline (or a
     * drop) moves the deadline, up to AutoLogin.BUSY_WAIT_MS after the login command, so the attempt keeps waiting;
     * the 45 s limit only counts while the connection holds. A progress line every minute.
     */
    private void busyServer(Session s, SlotInfo slot, long now) {
        boolean dropped = s.wasConnected && !slot.connected;
        if (dropped) {
            s.drops++;
        }
        if (!slot.connected) {
            s.offlinePolls++;
        }
        if (autoLogin(s.account) && (dropped || !slot.connected)) {
            s.deadline = Math.max(s.deadline, Math.min(now + LOGIN_TIMEOUT_MS, s.postedAt + AutoLogin.BUSY_WAIT_MS));
        }
        s.wasConnected = slot.connected;
        if ((s.drops > 0 || s.offlinePolls > 5) && now - s.progressLogAt >= 60_000) {
            s.progressLogAt = now;
            ManagerLog.info(s.account, "server đông, chưa vào được sau " + (now - s.postedAt) / 1000 + " s"
                + (slot.dials > 0 ? ", đã gọi " + slot.dials + " lần" : "") + (autoLogin(s.account) ? ", vẫn chờ." : "."));
        }
    }

    /** The capsules the account's Auto map group allows (special unless turned off, normal only when turned on). */
    private void sendTravel(Session s) {
        String known = "";
        try {
            Path f = capsuleFile(s.account);
            if (Files.isRegularFile(f)) known = new String(Files.readAllBytes(f), java.nio.charset.StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            ManagerLog.warn(s.account, "không đọc được danh sách capsule: " + e);
        }
        s.capsuleSaved = known;
        Map<String, String> v = modValues.apply(s.account.id);
        int bits = ("0".equals(v.get("mapcs194")) ? 0 : 1) | ("1".equals(v.get("mapcs193")) ? 2 : 0);
        link(s.slotId).post(loaders.get(s.slotId), "travel", String.valueOf(bits), known);
    }

    /** Logs the end of an auto map trip once, and keeps the capsule landing list the game learned. */
    private void travelProgress(Session s, SlotInfo slot) {
        String g = slot.gotoState;
        if ((g.startsWith("ok:") || g.startsWith("need:")) && !g.equals(s.gotoLogged)) {
            s.gotoLogged = g;
            if (g.startsWith("ok:")) {
                ManagerLog.ok(s.account, "đã tới " + MapNames.label(Integer.parseInt(g.substring(3))) + ".");
            } else {
                ManagerLog.warn(s.account, "không đi tới map được: " + g.substring(5) + ".");
            }
        }
        if (!slot.capsuleMaps.isEmpty() && !slot.capsuleMaps.equals(s.capsuleSaved)) {
            s.capsuleSaved = slot.capsuleMaps;
            try {
                Path f = capsuleFile(s.account);
                Files.createDirectories(f.getParent());
                Files.write(f, slot.capsuleMaps.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            } catch (IOException e) {
                ManagerLog.warn(s.account, "không lưu được danh sách capsule: " + e);
            }
        }
    }

    private Path capsuleFile(Account a) {
        return accountDataDir.resolve(a.id).resolve("capsule.txt");
    }

    /**
     * After an auto login that followed a drop: walk back to the map the account was in (Go back).
     * @return whether it holds a map to go back to (then "Map đích" waits: Go back puts it where it was)
     */
    private boolean walkBack(Session s, SlotInfo slot) {
        Integer back = returnMap.remove(s.account.id);
        if (back != null && back >= 0 && slot.mapId >= 0 && slot.mapId != back) {
            link(s.slotId).post(loaders.get(s.slotId), "goto", String.valueOf(back));
            ManagerLog.info(s.account, "quay lại map " + back + " như trước khi mất kết nối.");
        }
        return back != null && back >= 0;
    }

    /** Lịch sử nhặt: appends the account's new picks unless its group turned the history off. */
    private void recordPicks(Session s, SlotInfo slot) {
        List<dev.taipt.manager.store.PickHistory.Pick> picks =
            dev.taipt.manager.store.PickHistory.newPicks(slot.picks, s.pickSeq);
        if (picks.isEmpty()) return;
        for (dev.taipt.manager.store.PickHistory.Pick p : picks) dev.taipt.manager.store.ItemNames.seeGround(String.valueOf(p.item));
        if ("0".equals(modValues.apply(s.account.id).get("pickhist"))) return;
        try {
            dev.taipt.manager.store.PickHistory.append(pickFile(s.account.id), picks);
        } catch (IOException e) {
            ManagerLog.warn(s.account, "không ghi được lịch sử nhặt: " + e);
        }
    }

    /** The last snapshot of the account's game, or null when it is not in game (quick view). */
    public SlotInfo infoOf(String accountId) {
        Session s = sessions.get(accountId);
        if (s == null || s.state != AccountSession.State.IN_GAME) return null;
        for (SlotInfo i : current) {
            if (i.slotId == s.slotId) return i;
        }
        return null;
    }

    /** The account's pick history file (store.PickHistory). */
    public Path pickFile(String accountId) {
        return dev.taipt.manager.store.PickHistory.file(accountDataDir, accountId);
    }

    /** Game loads (by class loader) that already have the manager's icon store. */
    private final Map<ClassLoader, Boolean> iconsGiven = new java.util.WeakHashMap<>();

    /**
     * The icon store shared by every slot (store.ItemIcons, a folder of "<id>.png"): every game reads it before asking
     * the server, which answers only about 130 icon requests per login; what the server sends any game is written
     * there, so the other games and later logins have it.
     */
    private void shareIcons(int slotId, ClassLoader cl) {
        GameLink l = link(slotId);
        if (!iconsGiven.containsKey(cl)) {
            java.nio.file.Path d = dev.taipt.manager.store.ItemIcons.dir();
            if (d != null && l.setIconDir(cl, d.toString())) iconsGiven.put(cl, Boolean.TRUE);
        }
        Object[] fresh = l.takeFreshIcons(cl);
        if (fresh == null) return;
        int[] ids = (int[]) fresh[0];
        byte[][] png = (byte[][]) fresh[1];
        for (int i = 0; i < ids.length; i++) dev.taipt.manager.store.ItemIcons.put(ids[i], png[i]);
    }

    /** Item icons the UI asked for, from the first game in play (a few per poll: each is one RMS read). */
    private void fetchIcons() {
        for (Session s : sessions.values()) {
            if (s.state != AccountSession.State.IN_GAME) continue;
            for (int id : dev.taipt.manager.store.ItemIcons.take(40)) {
                byte[] b = link(s.slotId).icon(loaders.get(s.slotId), id);
                if (b == null) {
                    dev.taipt.manager.store.ItemIcons.again(id); // queued in the game, read on its thread
                } else {
                    dev.taipt.manager.store.ItemIcons.put(id, b.length > 0 ? b : null);
                }
            }
            return;
        }
    }

    /** "Map đích" of Auto map: walk to it on entering the game and when the group is applied. */
    private void goToGoal(Session s, SlotInfo slot) {
        int goal;
        try {
            goal = Integer.parseInt(modValues.apply(s.account.id).getOrDefault("mapgoal", "-1").trim());
        } catch (NumberFormatException e) {
            return;
        }
        if (goal < 0 || slot == null || slot.mapId == goal) {
            return;
        }
        link(s.slotId).post(loaders.get(s.slotId), "goto", String.valueOf(goal));
        s.gotoLogged = "";
        ManagerLog.info(s.account, "đi tới map đích " + MapNames.label(goal) + ".");
    }

    /**
     * Auto login: closes the slot and schedules the next attempt, unless the account has it off, the reason cannot
     * be fixed by trying again, or there were too many attempts in a row.
     * @return whether a retry was scheduled
     */
    private boolean scheduleRetry(Session s, String why, boolean dropped) throws Exception {
        if (!autoLogin(s.account) || !AutoLogin.retryable(why)) {
            return false;
        }
        int n = retries.merge(s.account.id, 1, Integer::sum);
        if (n > AutoLogin.MAX_RETRIES) {
            retries.remove(s.account.id);
            ManagerLog.error(s.account, "đã tự đăng nhập lại " + AutoLogin.MAX_RETRIES + " lần liền không được, dừng.");
            return false;
        }
        if (s.slotId > 0) {
            link(s.slotId).cancel(loaders.get(s.slotId));
            if (keepsSlot(s) && !why.contains("danh sách server")) { // a new load fetches the server list again
                // keep the game loaded: back to its server list, offline and quiet until the next attempt
                Thread.sleep(300L); // the cancel clears the game's command queue on its next tick
                link(s.slotId).post(loaders.get(s.slotId), "offline");
            } else {
                closeSlot(s.slotId, s.account);
                s.slotId = 0;
            }
        }
        long now = System.currentTimeMillis();
        s.retryAt = now + AutoLogin.delayMs(n, why, dropped);
        String at = new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date(s.retryAt));
        s.state = AccountSession.State.WAITING;
        s.error = why + " Thử lại lúc " + at + " (lần " + n + ").";
        ManagerLog.warn(s.account, why + " Tự đăng nhập lại lúc " + at + " (lần " + n + "/"
            + AutoLogin.MAX_RETRIES + ").");
        return true;
    }

    /** The slot's game got past loading (server list or later): a new attempt can start from it without a reload. */
    private boolean keepsSlot(Session s) {
        SlotInfo si = slotInfo(s.slotId);
        return si != null && si.emu == SlotInfo.Emu.RUNNING && si.data.equals("ready")
            && si.screen != SlotInfo.Screen.UNKNOWN && si.screen != SlotInfo.Screen.SPLASH;
    }

    /** Auto login accounts logging in now: each one dials the server on its own. */
    private int dialingCount() {
        int n = 0;
        for (Session o : sessions.values()) {
            if (autoLogin(o.account) && o.state == AccountSession.State.LOGGING_IN) n++;
        }
        return n;
    }

    private void sendLogin(Session s, SlotInfo slot, long now) throws Exception {
        if (!slot.servers.contains(s.account.server)) {
            fail(s, "Server \"" + s.account.server + "\" không có trong danh sách server của game.");
            return;
        }
        String dial = autoLogin(s.account) ? String.valueOf(dialMs) : "0"; // 0: the game's own pace
        if (!link(s.slotId).post(loaders.get(s.slotId), "login", s.account.username, s.account.password,
            s.account.server, dial, String.valueOf(keyWaitMs))) {
            fail(s, "Game trong slot " + s.slotId + " không có ManagerHook.");
            return;
        }
        s.state = AccountSession.State.LOGGING_IN;
        s.postedAt = now;
        s.postedSeq = slot.seq;
        s.dialogAtPost = slot.dialog;
        s.deadline = now + LOGIN_TIMEOUT_MS;
        s.wasConnected = slot.connected;
        ManagerLog.info(s.account, "gửi đăng nhập vào " + s.account.server + ".");
    }

    private void fail(Session s, String why) throws Exception {
        if (scheduleRetry(s, why, false)) {
            return;
        }
        if (s.slotId > 0) {
            // the slot stays open to show the game's message; make sure the game does not log in later on its own
            link(s.slotId).cancel(loaders.get(s.slotId));
        }
        s.state = AccountSession.State.FAILED;
        s.error = why;
        ManagerLog.error(s.account, why + " Không thử lại.");
    }

    private void titleSlot(int slotId, String label) {
        SwingUtilities.invokeLater(() -> {
            EmulatorSlotPanel p = screens.getSlot(slotId);
            if (p != null && p.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
                p.gameTitle = label;
                p.lblTitle.setText("Tab " + slotId + ": " + label);
                screens.updateTabTitle(p);
            }
        });
    }

    private GameLink link(int slotId) {
        return links.computeIfAbsent(slotId, k -> new GameLink());
    }

    /** Accounts whose apply was acknowledged since the last publish (probe 6/13), poll thread. */
    private final List<String> acked = new ArrayList<>();
    /** Snapshot build times already shown, by slot (M2 freshness). */
    private final Map<Integer, Long> shownNanos = new HashMap<>();

    private void publish() {
        List<String> ackedNow = acked.isEmpty() ? Collections.<String>emptyList() : new ArrayList<>(acked);
        acked.clear();
        Map<Integer, Long> fresh = new HashMap<>();
        if (Perf.ON) {
            for (SlotInfo i : current) {
                Long seen = shownNanos.get(i.slotId);
                if (i.nanos != 0L && (seen == null || seen != i.nanos)) {
                    fresh.put(i.slotId, i.nanos);
                    shownNanos.put(i.slotId, i.nanos);
                }
            }
        }
        Map<String, AccountSession> m = new LinkedHashMap<>();
        for (Map.Entry<String, Session> e : sessions.entrySet()) {
            m.put(e.getKey(), e.getValue().view());
        }
        published = Collections.unmodifiableMap(m);
        List<SlotInfo> slots = current;
        Map<String, AccountSession> sess = published;
        SwingUtilities.invokeLater(() -> {
            for (Listener l : listeners) {
                l.onUpdate(slots, sess);
            }
            for (String id : ackedNow) Perf.since("apply:" + id, "apply.e2e");
            long now = System.nanoTime();
            for (Long built : fresh.values()) Perf.record("ui.age", (now - built) / 1000L); // M2
        });
    }

    private static void safely(ThrowingRunnable r) {
        try {
            r.run();
        } catch (Throwable t) {
            ManagerLog.error("lỗi nội bộ: " + t);
            t.printStackTrace();
        }
    }

    private interface ThrowingRunnable {
        void run() throws Exception;
    }
}
