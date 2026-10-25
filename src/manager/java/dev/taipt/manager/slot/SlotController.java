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
    public static final int MAX_SLOTS = 10;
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
        long petGoalSeenAt = -1L;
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
        /** "sz": tries so far to get back to the zone held before a drop, and when the last one was sent. */
        int zoneAsks;
        long zoneAskedAt;
        long inGameSince;
        /** Auto map: the goto state last logged ("ok:5", "need:..."), the capsule landing list last saved. */
        String gotoLogged = "";
        String capsuleSaved = "";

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
    /** "sz": the map and zone the account held when it dropped, poll thread only. */
    private final Map<String, int[]> returnZone = new HashMap<>();
    /** "onoff": accounts the schedule logged out, to log in again when their off time ends; poll thread only. */
    private final Map<String, Account> scheduledOff = new LinkedHashMap<>();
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
    private volatile int capsuleMode = 1;
    private volatile int capsuleSaveHops = 4;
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
        worker.execute(() -> safely(() -> {
            for (String id : ids) {
                Session s = sessions.get(id);
                if (s != null && s.state == AccountSession.State.IN_GAME) {
                    sendMods(s);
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
                    ManagerLog.info(s.account.label + ": đi tới " + MapNames.label(mapId) + ".");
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
                    ManagerLog.info(s.account.label + ": " + logText + ".");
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
                    ManagerLog.info(s.account.label + ": về nhà cất " + itemIds + " vào rương.");
                }
            }
        }));
    }

    /** Auto map capsule use (Settings.capsuleMode, capsuleSaveHops); sent to the games in play now and at login. */
    public void setTravel(int mode, int saveHops) {
        capsuleMode = mode;
        capsuleSaveHops = saveHops;
        worker.execute(() -> safely(() -> {
            for (Session s : sessions.values()) {
                if (s.state == AccountSession.State.IN_GAME) sendTravel(s);
            }
        }));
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
            scheduledOff.remove(a.id);
            doLogin(a);
        }));
    }

    /** Closes the account's slot and forgets the session. */
    public void logout(String accountId) {
        worker.execute(() -> safely(() -> {
            scheduledOff.remove(accountId); // logged out by hand: the schedule does not bring it back
            doLogout(accountId);
        }));
    }

    /**
     * @param ids   slot ids in order
     * @param empty the ids that are empty and free
     * @return the slot to use, NEW_TAB to open one more, or 0 when all MAX_SLOTS are busy
     */
    static int pickSlot(List<Integer> ids, Set<Integer> empty, int preferred) {
        if (preferred > 0 && empty.contains(preferred)) {
            return preferred;
        }
        for (int id : ids) {
            if (empty.contains(id)) {
                return id;
            }
        }
        return ids.size() < MAX_SLOTS ? NEW_TAB : 0;
    }

    private void doLogin(Account a) throws Exception {
        if (petGoalReached.contains(a.id)) {
            ManagerLog.info(a.label + ": đệ đã đủ sức mạnh trong phiên này, bỏ qua. Đổi mục tiêu rồi khởi động lại manager để đăng nhập lại.");
            return;
        }
        Session old = sessions.get(a.id);
        if (old != null && (old.state.busy() || old.state == AccountSession.State.IN_GAME)) {
            ManagerLog.warn(a.label + ": đang chạy, bỏ qua.");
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
                ManagerLog.warn(a.label + ": không chép được cài đặt mod vào slot " + chosen[0] + ": " + e);
            }
            ProxyManager.getInstance().assignProxy("slot_" + chosen[0], a.proxyId.isEmpty() ? null : a.proxyId);
            slot.updateProxyStatus();
            slot.loadGame(jar);
        });
        if (chosen[0] == 0) {
            fail(s, "Hết slot trống (tối đa " + MAX_SLOTS + ").");
            return;
        }
        s.slotId = chosen[0];
        s.deadline = System.currentTimeMillis() + LOAD_TIMEOUT_MS;
        ManagerLog.info(a.label + " → slot " + s.slotId + (a.proxyId.isEmpty() ? "" : ", proxy " + a.proxyId)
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
        ManagerLog.info(old.account.label + ": đăng nhập lại trong slot " + s.slotId + ", không nạp lại game.");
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
        int id = pickSlot(ids, empty, preferred);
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
        ManagerLog.info(s.account.label + ": thoát" + (s.slotId > 0 ? ", trả slot " + s.slotId : "") + ".");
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
            ManagerLog.warn(owner.label + ": không lưu được cài đặt mod từ slot " + slotId + ": " + e);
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
        List<Raw> raws = new ArrayList<>();
        SwingUtilities.invokeAndWait(() -> {
            for (EmulatorSlotPanel p : screens.getAllSlots()) {
                raws.add(new Raw(p.getSlotId(), SlotInfo.Emu.valueOf(p.getCurrentState().name()), p.slotClassLoader,
                    p.isShowing()));
            }
        });

        Map<Integer, SlotInfo> byId = new HashMap<>();
        List<SlotInfo> infos = new ArrayList<>();
        loaders.clear();
        for (Raw r : raws) {
            Map<String, String> snap = null;
            if (r.emu == SlotInfo.Emu.RUNNING) {
                snap = link(r.id).snapshot(r.loader);
                loaders.put(r.id, r.loader);
                Object[] sent = renderSent.get(r.id);
                if (snap != null && (sent == null || sent[0] != r.loader || (Boolean) sent[1] != r.showing)) {
                    // slots not on screen (other tabs) paint about once a second to save CPU
                    if (link(r.id).setVisible(r.loader, r.showing)) {
                        renderSent.put(r.id, new Object[] {r.loader, r.showing});
                    }
                }
            }
            SlotInfo info = new SlotInfo(r.id, r.emu, snap);
            if (!info.equals(lastLogged.get(r.id))) {
                System.out.println("[manager] " + info.summary()); // stdout only: too chatty for the window
                lastLogged.put(r.id, info);
            }
            SkillNames.learn(info.skillset);
            MapNames.learn(info.maps);
            dev.taipt.manager.store.MobNames.learn(info.mobTypes);
            if (knownServers.addAll(info.servers)) {
                servers = Collections.unmodifiableList(new ArrayList<>(knownServers));
            }
            byId.put(r.id, info);
            infos.add(info);
        }
        current = Collections.unmodifiableList(infos);

        for (Session s : new ArrayList<>(sessions.values())) {
            advance(s, byId.get(s.slotId));
        }
        // after advance: this poll's slot list predates the new attempt, its slot would look closed by hand
        long now = System.currentTimeMillis();
        for (Session s : new ArrayList<>(sessions.values())) {
            if (s.state == AccountSession.State.WAITING && now >= s.retryAt) {
                ManagerLog.info(s.account.label + ": tự đăng nhập lại (lần " + retries.getOrDefault(s.account.id, 0) + ").");
                doLogin(s.account);
            }
        }
        for (Account a : new ArrayList<>(scheduledOff.values())) {
            if (!offNow(modValues.apply(a.id), now)) {
                scheduledOff.remove(a.id);
                ManagerLog.info(a.label + ": hết giờ tắt theo lịch, đăng nhập lại.");
                doLogin(a);
            }
        }
        shareOwners();
        publish();
    }

    /**
     * "sz" (the mod's "Về lại khu cũ"): after a drop and relogin, once back in the map it held, asks for the old zone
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
            return;
        }
        if (now - s.zoneAskedAt >= 15_000L) {
            s.zoneAsks++;
            s.zoneAskedAt = now;
            link(s.slotId).post(loaders.get(s.slotId), "act", "zone", String.valueOf(back[1]));
            ManagerLog.info(s.account.label + ": về lại khu " + back[1] + " như trước khi mất kết nối.");
        }
    }

    /** "onoff": whether now (Vietnam time) is in the account's off window "offat".."onat" (HHMM, may cross midnight). */
    static boolean offNow(Map<String, String> values, long now) {
        if (!"1".equals(values.get("onoff"))) {
            return false;
        }
        java.time.ZonedDateTime t = java.time.Instant.ofEpochMilli(now).atZone(java.time.ZoneId.of("Asia/Ho_Chi_Minh"));
        return inWindow(hm(values.get("offat")), hm(values.get("onat")), t.getHour() * 60 + t.getMinute());
    }

    static boolean inWindow(int off, int on, int nowMin) {
        if (off < 0 || on < 0 || off == on) {
            return false;
        }
        return off < on ? nowMin >= off && nowMin < on : nowMin >= off || nowMin < on;
    }

    /** HHMM (e.g. 2230) as minutes of the day, -1 when not a time. */
    static int hm(String v) {
        try {
            int n = Integer.parseInt(v.trim());
            int h = n / 100;
            int m = n % 100;
            return h < 24 && m < 60 ? h * 60 + m : -1;
        } catch (RuntimeException e) {
            return -1;
        }
    }

    private void advance(Session s, SlotInfo slot) throws Exception {
        long now = System.currentTimeMillis();
        AccountSession.State st = s.state;
        if (s.slotId > 0 && (slot == null || slot.emu == SlotInfo.Emu.EMPTY)) {
            // closed by hand (the slot's × button) or the tab was removed
            sessions.remove(s.account.id);
            releaseSlot(s.slotId, s.account);
            ManagerLog.info(s.account.label + ": slot " + s.slotId + " đã đóng.");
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
                    if (s.account.autoLogin && dialingCount() >= maxDialing) {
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
                        ManagerLog.info(s.account.label + ": slot " + s.slotId + " chưa có dữ liệu game, tải lần đầu.");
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
                    ManagerLog.ok(s.account.label + ": vào game" + (slot.map.isEmpty() ? "" : ", " + slot.map)
                        + (slot.dials > 0 ? " (gọi " + slot.dials + " lần, key sau " + slot.keyMs + " ms)" : "") + ".");
                    sendMods(s);
                    sendTravel(s);
                    walkBack(s, slot);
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
                if (petGoal(s, slot, now)) {
                    return;
                }
                if (slot.screen == SlotInfo.Screen.IN_GAME && slot.connected) {
                    s.missing = 0;
                    s.charName = slot.charName;
                    s.map = slot.map;
                    s.mapId = slot.mapId;
                    if (returnZone.containsKey(s.account.id)) {
                        zoneBack(s, slot, now);
                    } else {
                        s.zone = slot.zone;
                    }
                    if (offNow(modValues.apply(s.account.id), now)) {
                        scheduledOff.put(s.account.id, s.account);
                        ManagerLog.info(s.account.label + ": tới giờ tắt theo lịch, thoát.");
                        doLogout(s.account.id);
                        return;
                    }
                    if (now - s.inGameSince >= AutoLogin.STABLE_MS) {
                        retries.remove(s.account.id);
                    }
                    travelProgress(s, slot);
                } else if (slot.connected && slot.screen == SlotInfo.Screen.OTHER) {
                    s.missing = 0; // another game screen while still online (seen on Vũ trụ 15), not a drop
                } else if (++s.missing >= MISSING_POLLS) {
                    s.state = AccountSession.State.DISCONNECTED;
                    String why = "Mất kết nối" + (slot.dialog.isEmpty() ? "." : " (game báo: " + slot.dialog + ").");
                    if (s.account.autoLogin && s.mapId >= 0) {
                        returnMap.put(s.account.id, s.mapId);
                        if ("1".equals(modValues.apply(s.account.id).get("sz")) && s.zone >= 0) {
                            returnZone.put(s.account.id, new int[] {s.mapId, s.zone});
                        }
                    }
                    if (!scheduleRetry(s, why, true)) {
                        ManagerLog.warn(s.account.label + ": " + why + " (slot " + s.slotId + "). Không tự đăng nhập lại.");
                    }
                }
                break;
            case DISCONNECTED:
                if (slot.screen == SlotInfo.Screen.IN_GAME && slot.connected) {
                    s.state = AccountSession.State.IN_GAME;
                    s.missing = 0;
                    ManagerLog.ok(s.account.label + ": đã vào lại game.");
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
            ManagerLog.warn(s.account.label + ": không gửi được nhóm mod.");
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
        ManagerLog.info(s.account.label + ": áp nhóm mod (" + desired.size() + " giá trị).");
    }

    private void updateMods(Session s, SlotInfo slot) {
        if (!s.modKeysChecked && !slot.modKeys.isEmpty()) {
            s.modKeysChecked = true;
            Set<String> hook = new HashSet<>(Arrays.asList(slot.modKeys.split(",")));
            Set<String> cat = new HashSet<>(ModCatalog.keys());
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
        if (s.mod.state != before && s.mod.state != ModStatus.State.OK) {
            ManagerLog.warn(s.account.label + ": mod " + s.mod.state.label.toLowerCase() + ": "
                + String.join("; ", s.mod.details));
        }
    }

    /**
     * Alerts across slots (features/display-perf-misc.md (b)): captcha (the farm engine pauses itself; the user must
     * answer it by hand, never automatically), empty stamina, strangers and bosses entering the map. Own accounts are
     * not strangers. Each event is reported once per map visit.
     */
    private void alerts(Session s, SlotInfo slot) {
        String who = s.account.label + " (slot " + s.slotId + ")";
        if (slot.captcha && !s.captchaSeen) {
            ManagerLog.error(who + ": CAPTCHA — cần trả lời bằng tay. Tàn sát v2 đã tạm dừng.");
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
                ManagerLog.warn(who + ": " + (f != null ? f.label : e.getKey()) + " — lần thứ " + e.getValue()
                    + " trong phiên.");
            }
        }
        if (slot.stamina <= 0 && !s.staminaSeen && slot.screen == SlotInfo.Screen.IN_GAME) {
            ManagerLog.warn(who + ": hết thể lực, không đánh được.");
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
            ManagerLog.warn(who + ": " + s.newStrangers.size() + " người lạ vào map " + slot.map + ": "
                + String.join(", ", shown) + (s.newStrangers.size() > 3 ? "…" : "") + ".");
            s.newStrangers.clear();
            s.strangerLogAt = now;
        }
        for (String b : slot.bosses) {
            if (s.knownBosses.add(b)) {
                ManagerLog.warn(who + ": boss trong map " + slot.map + ": " + b + ".");
            }
        }
    }

    /** Accounts whose pet reached its power goal in this manager run: not logged in again. */
    private final Set<String> petGoalReached = ConcurrentHashMap.newKeySet();

    /**
     * Pet power goal (features/pet-beans-tdlt.md 3): two readings at least 30 s apart at or above the goal, then the
     * farming features are switched off and the slot is closed. The mod's version exits the game loop.
     */
    private boolean petGoal(Session s, SlotInfo slot, long now) throws Exception {
        String g = modValues.apply(s.account.id).get("petgoalm");
        long goal;
        try {
            goal = g != null ? Long.parseLong(g) * 1_000_000L : 0L;
        } catch (NumberFormatException e) {
            goal = 0L;
        }
        if (goal <= 0L || !slot.hasPet || slot.petPower < goal) {
            s.petGoalSeenAt = -1L;
            return false;
        }
        if (s.petGoalSeenAt < 0L) {
            s.petGoalSeenAt = now;
            return false;
        }
        if (now - s.petGoalSeenAt < 30_000L) {
            return false;
        }
        link(s.slotId).post(loaders.get(s.slotId), "mod", "farm", "0", "kok", "0", "ak", "0", "atc", "0", "gsm", "0",
            "ahsnm", "0", "cflag", "0");
        Thread.sleep(2000L);
        ManagerLog.ok(s.account.label + ": đệ đủ sức mạnh (" + slot.petPower + " ≥ " + goal + "). Tắt auto và thoát.");
        petGoalReached.add(s.account.id);
        sessions.remove(s.account.id);
        closeSlot(s.slotId, s.account);
        return true;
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
        if (s.account.autoLogin && (dropped || !slot.connected)) {
            s.deadline = Math.max(s.deadline, Math.min(now + LOGIN_TIMEOUT_MS, s.postedAt + AutoLogin.BUSY_WAIT_MS));
        }
        s.wasConnected = slot.connected;
        if ((s.drops > 0 || s.offlinePolls > 5) && now - s.progressLogAt >= 60_000) {
            s.progressLogAt = now;
            ManagerLog.info(s.account.label + ": server đông, chưa vào được sau " + (now - s.postedAt) / 1000 + " s"
                + (slot.dials > 0 ? ", đã gọi " + slot.dials + " lần" : "") + (s.account.autoLogin ? ", vẫn chờ." : "."));
        }
    }

    /** The capsule settings and this account's known capsule landing maps, to its game. */
    private void sendTravel(Session s) {
        String known = "";
        try {
            Path f = capsuleFile(s.account);
            if (Files.isRegularFile(f)) known = new String(Files.readAllBytes(f), java.nio.charset.StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            ManagerLog.warn(s.account.label + ": không đọc được danh sách capsule: " + e);
        }
        s.capsuleSaved = known;
        link(s.slotId).post(loaders.get(s.slotId), "travel", String.valueOf(capsuleMode), String.valueOf(capsuleSaveHops),
            known);
    }

    /** Logs the end of an auto map trip once, and keeps the capsule landing list the game learned. */
    private void travelProgress(Session s, SlotInfo slot) {
        String g = slot.gotoState;
        if ((g.startsWith("ok:") || g.startsWith("need:")) && !g.equals(s.gotoLogged)) {
            s.gotoLogged = g;
            if (g.startsWith("ok:")) {
                ManagerLog.ok(s.account.label + ": đã tới " + MapNames.label(Integer.parseInt(g.substring(3))) + ".");
            } else {
                ManagerLog.warn(s.account.label + ": không đi tới map được: " + g.substring(5) + ".");
            }
        }
        if (!slot.capsuleMaps.isEmpty() && !slot.capsuleMaps.equals(s.capsuleSaved)) {
            s.capsuleSaved = slot.capsuleMaps;
            try {
                Path f = capsuleFile(s.account);
                Files.createDirectories(f.getParent());
                Files.write(f, slot.capsuleMaps.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            } catch (IOException e) {
                ManagerLog.warn(s.account.label + ": không lưu được danh sách capsule: " + e);
            }
        }
    }

    private Path capsuleFile(Account a) {
        return accountDataDir.resolve(a.id).resolve("capsule.txt");
    }

    /** After an auto login that followed a drop: walk back to the map the account was in. */
    private void walkBack(Session s, SlotInfo slot) {
        Integer back = returnMap.remove(s.account.id);
        if (back != null && back >= 0 && slot.mapId >= 0 && slot.mapId != back) {
            link(s.slotId).post(loaders.get(s.slotId), "goto", String.valueOf(back));
            ManagerLog.info(s.account.label + ": quay lại map " + back + " như trước khi mất kết nối.");
        }
    }

    /**
     * Auto login: closes the slot and schedules the next attempt, unless the account has it off, the reason cannot
     * be fixed by trying again, or there were too many attempts in a row.
     * @return whether a retry was scheduled
     */
    private boolean scheduleRetry(Session s, String why, boolean dropped) throws Exception {
        if (!s.account.autoLogin || !AutoLogin.retryable(why)) {
            return false;
        }
        int n = retries.merge(s.account.id, 1, Integer::sum);
        if (n > AutoLogin.MAX_RETRIES) {
            retries.remove(s.account.id);
            ManagerLog.error(s.account.label + ": đã tự đăng nhập lại " + AutoLogin.MAX_RETRIES + " lần liền không được, dừng.");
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
        ManagerLog.warn(s.account.label + ": " + why + " Tự đăng nhập lại lúc " + at + " (lần " + n + "/"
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
            if (o.account.autoLogin && o.state == AccountSession.State.LOGGING_IN) n++;
        }
        return n;
    }

    private void sendLogin(Session s, SlotInfo slot, long now) throws Exception {
        if (!slot.servers.contains(s.account.server)) {
            fail(s, "Server \"" + s.account.server + "\" không có trong danh sách server của game.");
            return;
        }
        String dial = s.account.autoLogin ? String.valueOf(dialMs) : "0"; // 0: the game's own pace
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
        ManagerLog.info(s.account.label + ": gửi đăng nhập vào " + s.account.server + ".");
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
        ManagerLog.error(s.account.label + ": " + why + " Không thử lại.");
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

    private void publish() {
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
