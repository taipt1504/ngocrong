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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

import javax.swing.SwingUtilities;

import org.microemu.app.Config;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.MultiScreenPanel;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.link.ApplyTracker;
import dev.taipt.manager.link.HookAdapter;
import dev.taipt.manager.link.Badges;
import dev.taipt.manager.link.SlotRegistry;
import dev.taipt.manager.link.StopState;
import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.mod.ModStatus;
import dev.taipt.manager.mod.SkillNames;
import dev.taipt.manager.perf.Perf;
import dev.taipt.manager.store.MapNames;
import dev.taipt.manager.store.ModRms;
import dev.taipt.manager.store.StoreWriter;
import dev.taipt.manager.ui.UiPump;

/**
 * Watches the emulator slots and logs accounts into them (docs/design/control-manager.md 2).
 *
 * Threads:
 * - "manager-core" owns the session table (no locking): it binds a HookAdapter per slot class loader, reads a slot's
 *   snapshot when the game's notifier says it published (API 2) or every second (a game.jar before API 2), runs the
 *   login state machine, auto login, Go back and Rà boss, and a 1 s timer for deadlines. It never waits for the Swing
 *   thread and does no file I/O (StoreWriter, "manager-io").
 * - "manager-cmd" writes the user's commands into the games at once: the desired mod state (versioned, latest wins,
 *   acknowledged per slot), the stop flag, FIFO commands. It only reads published, thread-safe tables.
 * - The slot list comes from the emulator (SlotRegistry, pushed on the Swing thread); Swing work (loadGame, close)
 *   goes through invokeLater with the rest handed back to core. Updates reach the UI through a UiPump (33 ms batches,
 *   acks and alerts at once).
 * Reading state sends nothing to the game server. A failed or dropped login is retried on its own only for accounts
 * with auto login on (AutoLogin), never for an account stopped with "Dừng tất cả" until "Tiếp tục".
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

    /** Last visibility sent to each slot's game (core); cleared with the slot's adapter (a reload starts visible). */
    private final Map<Integer, Boolean> renderSent = new HashMap<>();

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
        /** Captcha, spends, stamina, strangers and bosses, each told once (SlotAlerts). */
        final SlotAlerts alerts = new SlotAlerts();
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
        /** Lịch sử diệt boss: the last kill sequence of this game load already written. */
        final int[] killSeq = {0};
        /** The last boss notice sequence recorded (store.BossNotices). */
        final int[] noticeSeq = {0};
        /** The last in-game setting change taken (store.Overrides). */
        final int[] editSeq = {0};
        /** The in-game menu's catalog went to this session's game. */
        boolean catalogSent;
        /** In game: "x,y" of the character, for Go back to the same point after a drop. */
        String pos = "";
        long inGameSince;
        /** Auto map: the goto state last logged ("ok:5", "need:..."), the capsule landing list last saved. */
        String gotoLogged = "";
        String capsuleSaved = "";
        /** Tự đổi khu: the zone ceilings (farm.zonemem) last saved for this account (FEATURES.md P2.8). */
        String zoneMemSaved = "";
        /** Probe 6/13: an apply was sent and its result is not in yet (game before API 2). */
        boolean perfAwait;
        /** API 2: the last desired version the game acknowledged. */
        long ackVer;
        /** The slow part's version last turned into a mod status (API 2). */
        int modSlowVer = -1;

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
    /** One adapter per slot class loader (core writes; manager-cmd reads through targets). */
    private final Map<Integer, HookAdapter> adapters = new HashMap<>();
    private final Map<Integer, SlotInfo> lastLogged = new HashMap<>();
    private final Map<Integer, SlotInfo> infos = new HashMap<>();
    /** API 2: the slow part last read per slot, {Integer slowVer, Hashtable}, core only. */
    private final Map<Integer, Object[]> slowParts = new HashMap<>();
    /** The hook tables behind each slot's SlotInfo, {fast, slow}: the same tables mean nothing changed. Core only. */
    private final Map<Integer, Object[]> lastRead = new HashMap<>();
    /** When the game of a slot last told the core it published (System.nanoTime), core only. */
    private final Map<Integer, Long> heardAt = new HashMap<>();
    private final SlotRegistry registry = new SlotRegistry(this::slotsChanged);
    private final Set<Integer> notified = ConcurrentHashMap.newKeySet();
    private final AtomicBoolean drainQueued = new AtomicBoolean();
    private final AtomicBoolean registryQueued = new AtomicBoolean();
    /** What manager-cmd needs to reach an account's game, rebuilt by core on every publish. */
    private volatile Map<String, Target> targets = Collections.emptyMap();
    /** The desired mod state last written per account (manager-cmd and core write, core reads at the ack). */
    private final Map<String, Object[]> lastDesired = new ConcurrentHashMap<>(); // {Long ver, Map values}
    private final AtomicLong desiredVer = new AtomicLong();
    private final ApplyTracker tracker = new ApplyTracker();
    private final StopState stops = new StopState();
    /** Slots the Swing thread picked for a login and has not loaded yet (Swing thread only). */
    private final Set<Integer> reserved = new HashSet<>();
    private final UiPump pump = new UiPump(this::deliver);
    private volatile boolean urgent;

    /** An account's game as manager-cmd sees it. Immutable. */
    private static final class Target {
        final int slotId;
        final HookAdapter hook;
        final boolean inGame;

        Target(int slotId, HookAdapter hook, boolean inGame) {
            this.slotId = slotId;
            this.hook = hook;
            this.inGame = inGame;
        }
    }
    private final Map<String, Session> sessions = new LinkedHashMap<>();
    private final Map<String, Integer> attempts = new ConcurrentHashMap<>();
    /** Auto login, poll thread only: attempts in a row per account, and the map to walk back to after a drop. */
    private final Map<String, Integer> retries = new HashMap<>();
    /** Auto login, poll thread only: logins in a row the server did not answer at all (AutoLogin.silent). */
    private final Map<String, Integer> silent = new HashMap<>();
    /** Auto login, poll thread only: drops in a row that look like a second login kicking us (AutoLogin.kick). */
    private final Map<String, Integer> kicks = new HashMap<>();
    /**
     * Go back: {map, zone ("-1" while a feature picks the zone), "x,y"} the account held when it dropped, sent to the
     * hook's GoBackTask after the relogin (FEATURES.md 2.1, P1.7); poll thread only.
     */
    private final Map<String, String[]> returnTo = new HashMap<>();
    private final Set<String> knownServers = new LinkedHashSet<>();
    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private final ScheduledExecutorService worker = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = new Thread(r, "manager-core");
        t.setDaemon(true);
        return t;
    });
    private final ExecutorService cmd = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "manager-cmd");
        t.setDaemon(true);
        return t;
    });
    private volatile List<SlotInfo> current = Collections.emptyList();
    private volatile Map<String, AccountSession> published = Collections.emptyMap();
    private volatile List<String> servers = Collections.emptyList();
    private volatile String gameJar = "";
    private volatile int dialMs = 5000;
    private volatile int keyWaitMs = 3000;
    private volatile int maxDialing = 2;
    /** Mod group values for an account id (empty: no group). Set by the window, read on the poll thread. */
    private volatile Function<String, Map<String, String>> modValues = id -> Collections.emptyMap();
    private volatile Path accountDataDir = Config.getConfigPath().toPath().resolve("manager").resolve("accounts");
    /** Each account's own mod values over its group, changed in game (store.Overrides). */
    private final dev.taipt.manager.store.Overrides overrides = new dev.taipt.manager.store.Overrides(accountDataDir);
    /** "Lưu cho toàn bộ" asked in game: the account id and its own values, to put into its mod group (Swing side). */
    private volatile java.util.function.BiConsumer<String, Map<String, String>> saveToGroup = (id, v) -> { };
    /** Thống kê (docs/design/stats-dashboard.md): the recorder samples on this thread, off until the setting is on. */
    private final dev.taipt.manager.stats.StatsService stats =
        new dev.taipt.manager.stats.StatsService(accountDataDir, java.time.ZoneId.systemDefault());

    /** @param launchJar the game jar the emulator was started with, used when the settings name none */
    public SlotController(MultiScreenPanel screens, String launchJar) {
        this.screens = screens;
        this.launchJar = launchJar != null ? launchJar : "";
    }

    public void start() {
        registry.attach(screens);
        worker.scheduleWithFixedDelay(() -> safely(this::timer), 1, 1, TimeUnit.SECONDS);
    }

    /** Privacy mode (C26): the emulator's strips and tab titles show "Slot n", never an account label. */
    private volatile boolean privacy;
    /** The strip last sent per slot (core thread): setBadge only when it changes. */
    private final Map<Integer, org.microemu.app.ui.swing.SlotBadge> badgeSent = new HashMap<>();

    /** The play statistics (recorder, files, queries). */
    public dev.taipt.manager.stats.StatsService stats() {
        return stats;
    }

    /** Writes the statistics minutes still open (window close, before StoreWriter.flush); core thread. */
    public void flushStats() {
        try {
            worker.submit(stats.recorder()::flushAll).get(1, java.util.concurrent.TimeUnit.SECONDS);
        } catch (Exception e) {
            ManagerLog.warn("không ghi được phút thống kê cuối: " + e);
        }
    }

    public void setPrivacy(boolean on) {
        if (privacy == on) return;
        privacy = on;
        worker.execute(() -> safely(() -> {
            for (Session s : sessions.values()) { // tab titles follow at once, not only at the next load
                if (s.slotId > 0 && s.state != AccountSession.State.LOADING) titleSlot(s.slotId, Badges.alias(s.account, s.slotId, on));
            }
            publish();
        }));
    }

    /** The emulator view (any thread): the strip, focus, "mịn" and motion go through it (client-ui.md 3.5.3). */
    public org.microemu.app.ui.swing.SlotView view() {
        return screens;
    }

    /** Selected in the manager: the account's slot becomes the emulator's active one; front also raises its window. */
    public void focusSlot(String accountId, boolean front) {
        AccountSession s = published.get(accountId);
        if (s != null && s.slotId > 0) screens.requestFocus(s.slotId, front);
    }

    /** The account whose session holds a slot, null when none (any thread, from the last published state). */
    public String accountOfSlot(int slotId) {
        for (Map.Entry<String, AccountSession> e : published.entrySet()) {
            if (e.getValue().slotId == slotId) return e.getKey();
        }
        return null;
    }

    /** Swing thread: told when the user clicks a slot in the emulator (SlotViewListener.onFocus). */
    public void onSlotFocus(java.util.function.IntConsumer c) {
        registry.setFocusListener(c);
    }

    /** Slots of running sessions whose link is broken: slot id to the reason (rebuilt by core on every publish). */
    private volatile Map<Integer, String> brokenLinks = Collections.emptyMap();
    /** Slots of running sessions whose game.jar has the old hook (API 1): slower updates, no out-of-band stop. */
    private volatile List<Integer> oldApiSlots = Collections.emptyList();

    /** Slot id to the broken link's reason, for the error band (control-manager.md 3.7). Any thread. */
    public Map<Integer, String> brokenLinks() {
        return brokenLinks;
    }

    /** Slots running a game.jar with hook API 1, for the amber band (control-manager.md 3.7). Any thread. */
    public List<Integer> oldApiSlots() {
        return oldApiSlots;
    }

    private void links() {
        Map<Integer, String> b = new java.util.TreeMap<>();
        List<Integer> old = new ArrayList<>();
        for (Session s : sessions.values()) {
            HookAdapter h = s.slotId > 0 ? adapters.get(s.slotId) : null;
            if (h == null || h == HookAdapter.NONE || s.state == AccountSession.State.LOADING) continue;
            if (!h.ok()) b.put(s.slotId, h.broken());
            else if (h.api < 2 && !old.contains(s.slotId)) old.add(s.slotId);
        }
        Collections.sort(old);
        if (!b.equals(brokenLinks)) brokenLinks = Collections.unmodifiableMap(b);
        if (!old.equals(oldApiSlots)) oldApiSlots = Collections.unmodifiableList(old);
    }

    /** The emulator's strips, sent only for the slots whose strip changed. Core thread. */
    private void badges(List<SlotInfo> slots) {
        Map<Integer, org.microemu.app.ui.swing.SlotBadge> now = new HashMap<>();
        for (Session s : sessions.values()) {
            if (s.slotId <= 0) continue;
            SlotInfo info = null;
            for (SlotInfo i : slots) {
                if (i.slotId == s.slotId) info = i;
            }
            now.put(s.slotId, Badges.of(s.account, s.state, info, s.slotId, privacy));
        }
        for (Map.Entry<Integer, org.microemu.app.ui.swing.SlotBadge> e : now.entrySet()) {
            if (!e.getValue().equals(badgeSent.get(e.getKey()))) {
                badgeSent.put(e.getKey(), e.getValue());
                screens.setBadge(e.getKey(), e.getValue());
            }
        }
        for (java.util.Iterator<Integer> it = badgeSent.keySet().iterator(); it.hasNext(); ) {
            Integer id = it.next();
            if (!now.containsKey(id)) {
                it.remove();
                screens.setBadge(id, null);
            }
        }
    }

    public void addListener(Listener l) {
        listeners.add(l);
    }

    public void setModValues(Function<String, Map<String, String>> provider) {
        modValues = provider;
    }

    /**
     * "Lưu và áp dụng": writes each account's mod group into its game's desired-state register at once, on
     * manager-cmd, without waiting for the core thread (docs/design/control-manager.md 2.4). The game applies it on
     * its next tick in game and acknowledges it; applySummary() follows the batch. A game.jar before API 2 gets the
     * old "mod" command from the core thread. Accounts stopped with "Dừng tất cả" are skipped (only "Tiếp tục" clears
     * them). Call on the Swing thread: the group values are read here.
     */
    public void applyMods(Collection<String> accountIds) {
        long t0 = System.nanoTime();
        List<String> ids = new ArrayList<>();
        List<String> stopped = new ArrayList<>();
        Map<String, String[]> kv = new HashMap<>();
        for (String id : accountIds) {
            if (stops.isStopped(id)) {
                stopped.add(id);
                continue;
            }
            ids.add(id);
            kv.put(id, ModCatalog.applyArgs(modValues.apply(id)).toArray(new String[0]));
            Perf.mark("apply:" + id, t0); // probe 13: ack on screen
        }
        tracker.begin(t0, ids, stopped);
        // an idle game publishes nothing: look again when "chưa xác nhận" may be due
        worker.schedule(() -> pump.urgent(), 3100, TimeUnit.MILLISECONDS);
        cmd.execute(() -> {
            List<String> legacy = new ArrayList<>();
            for (String id : ids) {
                Target t = targets.get(id);
                if (t == null) {
                    tracker.skip(id);
                    Perf.since("apply:" + id, "apply.skipped");
                    continue; // not running: the group goes in on its next login
                }
                if (t.hook.api >= 2) {
                    writeDesired(id, t, kv.get(id), t0, true);
                } else if (!t.hook.ok()) {
                    tracker.broken(id);
                } else {
                    tracker.sent(id, 1, t.inGame);
                    legacy.add(id);
                }
            }
            Perf.record("apply.cmd", (System.nanoTime() - t0) / 1000L); // click to every register written
            worker.execute(() -> safely(() -> {
                Perf.record("apply.queue", (System.nanoTime() - t0) / 1000L); // probe 4
                for (String id : ids) {
                    Session s = sessions.get(id);
                    if (s == null || s.state != AccountSession.State.IN_GAME) continue;
                    if (legacy.contains(id)) {
                        sendMods(s);
                        s.perfAwait = true;
                    }
                    sendTravel(s);
                    goToGoal(s, slotInfo(s.slotId));
                }
                publish();
            }));
        });
        pump.urgent();
    }

    /**
     * manager-cmd (or core at login): one versioned write into the game's register; never queued behind anything.
     * @param userBatch part of a "Lưu và áp dụng" / "Tiếp tục" batch (ApplyTracker); a login or stop write is not
     */
    private void writeDesired(String accountId, Target t, String[] kv, long t0, boolean userBatch) {
        long ver = desiredVer.incrementAndGet();
        Map<String, String> want = new LinkedHashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) want.put(kv[i], kv[i + 1]);
        lastDesired.put(accountId, new Object[] {ver, want});
        boolean ok = t.hook.setDesired(ver, kv, t0);
        if (!userBatch) return;
        if (ok) {
            tracker.sent(accountId, ver, t.inGame);
        } else {
            tracker.broken(accountId);
        }
    }

    /** Result of the last apply batch for the UI ("Đã áp 8/8 slot · 120 ms", ...). */
    public String applySummary() {
        return tracker.summary();
    }

    public ApplyTracker.State applyState(String accountId) {
        return tracker.state(accountId);
    }

    /**
     * "Dừng tất cả" (FEATURES C24): every running account's game turns its acting features off at the top of its next
     * tick, out of band (not queued behind a login), and the accounts stay stopped in the manager: a relogin (auto
     * login included) does not apply the group, Go back, Rà boss and Map đích leave them alone, until resumeAll().
     * Swing thread; returns at once.
     */
    public void stopAll(Collection<String> queued) {
        long t0 = System.nanoTime();
        Map<String, Target> t = targets;
        List<String> running = new ArrayList<>(t.keySet());
        // every account with a session (loading, waiting for auto login, in game) and those queued for login
        Set<String> all = new LinkedHashSet<>(published.keySet());
        all.addAll(queued);
        all.addAll(running);
        long id = stops.stop(all, running);
        for (String a : running) Perf.mark("stop:" + a, t0); // probe 19
        cmd.execute(() -> {
            String[] off = ModCatalog.stoppedArgs();
            for (Map.Entry<String, Target> e : t.entrySet()) {
                HookAdapter h = e.getValue().hook;
                if (h.api >= 2) {
                    writeDesired(e.getKey(), e.getValue(), off, t0, false); // a relogin in the same game must not turn them on
                    h.requestStop(id);
                } else {
                    String[] cmdArgs = new String[off.length + 1];
                    cmdArgs[0] = "mod";
                    System.arraycopy(off, 0, cmdArgs, 1, off.length);
                    h.post(cmdArgs); // a game before API 2: through its command queue, in game only (no ack)
                    stops.acked(e.getKey(), id);
                    Perf.since("stop:" + e.getKey(), "stop.posted.api1");
                }
            }
            Perf.record("stop.cmd", (System.nanoTime() - t0) / 1000L);
        });
        ManagerLog.warn("Dừng tất cả: " + running.size() + " tài khoản đang chạy (" + all.size()
            + " tính cả đang đăng nhập và trong hàng đợi); mod tắt tới khi bấm Tiếp tục.");
        pump.urgent();
    }

    /** "Tiếp tục": clears every stop and applies each account's group again. Swing thread, after the spend check. */
    public List<String> resumeAll() {
        List<String> ids = stops.resume();
        ManagerLog.info("Tiếp tục: áp lại nhóm mod cho " + ids.size() + " tài khoản.");
        applyMods(ids);
        return ids;
    }

    public boolean stopped(String accountId) {
        return stops.isStopped(accountId);
    }

    public boolean anyStopped() {
        return stops.any();
    }

    /** "Đã dừng 3/4" while a stop is on, else "". */
    public String stopSummary() {
        return stops.summary();
    }

    /** Walks each account that is in game to a map (the game's Xmap stepper, walking mode). */
    public void gotoMap(Collection<String> accountIds, int mapId) {
        List<String> ids = new ArrayList<>(accountIds);
        worker.execute(() -> safely(() -> {
            for (String id : ids) {
                Session s = sessions.get(id);
                if (s != null && s.state == AccountSession.State.IN_GAME) {
                    hook(s.slotId).post("goto", String.valueOf(mapId));
                    s.gotoLogged = "";
                    ManagerLog.info(s.account, "đi tới " + MapNames.label(mapId) + ".");
                }
            }
        }));
    }

    /** "map [mapId] khu z, x,y" of an account in game, or "" (from the last poll). */
    public String position(String accountId) {
        AccountSession s = published.get(accountId);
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
                        hook(s.slotId).post("act", action);
                    } else {
                        hook(s.slotId).post("act", action, arg);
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
                    hook(s.slotId).post("stash", itemIds);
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
        String before = gameJar;
        gameJar = path != null ? path : "";
        if (!gameJar.equals(before) && otherJar(gameJar, launchJar)) {
            ManagerLog.warn("Slot nạp game từ " + gameJar + " (Cài đặt → File game nạp vào slot), không phải game.jar cùng"
                + " thư mục với manager (" + launchJar + "). Nếu đó là file của bản cũ thì các bản sửa mới không chạy trong"
                + " game: để trống ô này.");
        }
    }

    /** The settings name a game jar that is not the one the manager was started with. Pure. */
    static boolean otherJar(String setting, String launch) {
        if (setting.isEmpty() || launch.isEmpty()) return false;
        try {
            return !new java.io.File(setting).getCanonicalFile().equals(new java.io.File(launch).getCanonicalFile());
        } catch (java.io.IOException e) {
            return !setting.equals(launch);
        }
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
            silent.remove(a.id);
            kicks.remove(a.id);
            returnTo.remove(a.id);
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
        Session s = new Session(a, attempts.merge(a.id, 1, Integer::sum));
        s.deadline = System.currentTimeMillis() + LOAD_TIMEOUT_MS; // the slot pick and load chain must end by then
        sessions.put(a.id, s);
        if (old != null && old.slotId > 0) {
            // retry after FAILED/DISCONNECTED: start from a fresh slot, once the old one is closed and saved
            closeSlot(old.slotId, old.account, () -> startLoad(s));
        } else {
            startLoad(s);
        }
        publish();
    }

    /**
     * Picks a slot and loads the game into it without waiting for the Swing thread: the slot is chosen there (and kept
     * from other logins), the account's mod settings go into the slot on manager-io, then the Swing thread loads the
     * game and the core thread takes the slot. Core thread.
     */
    private void startLoad(Session s) throws Exception {
        if (sessions.get(s.account.id) != s) return; // logged out or replaced meanwhile
        Account a = s.account;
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
        Set<Integer> taken = new HashSet<>();
        for (Session o : sessions.values()) taken.add(o.slotId);
        int max = maxSlots;
        SwingUtilities.invokeLater(() -> {
            EmulatorSlotPanel slot = chooseSlot(a.preferredSlot, taken, max);
            if (slot == null) {
                worker.execute(() -> safely(() -> {
                    if (sessions.get(a.id) == s) fail(s, "Hết slot trống (tối đa " + max + "; tăng trong Cài đặt).");
                    publish();
                }));
                return;
            }
            int id = slot.getSlotId();
            reserved.add(id);
            StoreWriter.shared().execute(() -> { // after any release of this slot still queued there
                wipeLoginData(id);
                try {
                    ModRms.restoreToSlot(accountDir(a), slotDir(id), ModRms.suiteName(jar));
                } catch (IOException e) {
                    ManagerLog.warn(a, "không chép được cài đặt mod vào slot " + id + ": " + e);
                }
                try {
                    if (ModRms.seedServerList(Config.getConfigPath(), slotDir(id), ModRms.suiteName(jar))) {
                        ManagerLog.info(a, "slot " + id + " chưa có danh sách máy chủ: chép từ slot khác.");
                    }
                } catch (IOException e) {
                    ManagerLog.warn(a, "không chép được danh sách máy chủ vào slot " + id + ": " + e);
                }
                SwingUtilities.invokeLater(() -> {
                    reserved.remove(id);
                    ProxyManager.getInstance().assignProxy("slot_" + id, a.proxyId.isEmpty() ? null : a.proxyId);
                    slot.updateProxyStatus();
                    slot.loadGame(jar);
                    worker.execute(() -> safely(() -> {
                        if (sessions.get(a.id) != s) return; // gone meanwhile: the slot shows the game, nobody owns it
                        s.slotId = id;
                        s.deadline = System.currentTimeMillis() + LOAD_TIMEOUT_MS;
                        ManagerLog.info(a, "→ slot " + id + (a.proxyId.isEmpty() ? "" : ", proxy " + a.proxyId)
                            + ". Nạp game.");
                        publish();
                    }));
                });
            });
        });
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

    /** Swing thread. taken: slots of the sessions as the core thread saw them; reserved: picked, not loaded yet. */
    private EmulatorSlotPanel chooseSlot(int preferred, Set<Integer> taken, int max) {
        List<Integer> ids = new ArrayList<>();
        Set<Integer> empty = new HashSet<>();
        for (EmulatorSlotPanel p : screens.getAllSlots()) {
            ids.add(p.getSlotId());
            if (p.getCurrentState() == EmulatorSlotPanel.State.EMPTY && !taken.contains(p.getSlotId())
                && !reserved.contains(p.getSlotId())) {
                empty.add(p.getSlotId());
            }
        }
        int id = pickSlot(ids, empty, preferred, max);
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
        silent.remove(accountId);
        kicks.remove(accountId);
        returnTo.remove(accountId);
        Session s = sessions.remove(accountId);
        stats.recorder().leave(accountId, System.currentTimeMillis());
        if (s == null) {
            return;
        }
        if (s.slotId > 0) {
            closeSlot(s.slotId, s.account, null);
        }
        ManagerLog.info(s.account, "thoát" + (s.slotId > 0 ? ", trả slot " + s.slotId : "") + ".");
        publish();
    }

    /**
     * Closes the slot on the Swing thread, then saves and wipes its files on manager-io; then (may be null) runs on
     * the core thread after that. Returns at once.
     */
    private void closeSlot(int slotId, Account owner, ThrowingRunnable then) {
        SwingUtilities.invokeLater(() -> {
            EmulatorSlotPanel p = screens.getSlot(slotId);
            if (p != null) {
                p.destroyCurrentMidlet();
                p.setState(EmulatorSlotPanel.State.EMPTY);
            }
            releaseSlot(slotId, owner, then);
        });
    }

    /**
     * The slot is empty: keep the account's mod settings, then remove them and the saved login from the slot
     * (manager-io), then run then (may be null) on the core thread.
     */
    private void releaseSlot(int slotId, Account owner, ThrowingRunnable then) {
        StoreWriter.shared().execute(() -> {
            try {
                ModRms.saveToAccount(slotDir(slotId), accountDir(owner));
            } catch (IOException e) {
                ManagerLog.warn(owner, "không lưu được cài đặt mod từ slot " + slotId + ": " + e);
            }
            wipeLoginData(slotId);
            if (then != null) worker.execute(() -> safely(then));
        });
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

    /** Swing thread (SlotRegistry): the slot list changed; the core thread looks at it once. */
    private void slotsChanged() {
        if (registryQueued.compareAndSet(false, true)) {
            worker.execute(() -> safely(() -> {
                registryQueued.set(false);
                Set<Integer> ids = new HashSet<>(infos.keySet());
                for (SlotRegistry.Entry e : registry.table()) ids.add(e.id);
                for (int id : ids) ingest(id);
                afterIngest(false);
            }));
        }
    }

    /**
     * The game of a slot published (its thread runs this through the notifier): queue the slot id for the core thread
     * and return. No lock, no I/O, never blocks the game.
     */
    private final class Notifier implements Runnable {
        final int slotId;
        final ClassLoader loader;

        Notifier(int slotId, ClassLoader loader) {
            this.slotId = slotId;
            this.loader = loader;
        }

        @Override
        public void run() {
            long t0 = Perf.start();
            notified.add(slotId);
            if (drainQueued.compareAndSet(false, true)) worker.execute(drain);
            Perf.end("notify", t0); // probe 15
        }
    }

    private final Runnable drain = () -> safely(() -> {
        drainQueued.set(false);
        long t0 = Perf.start();
        List<Integer> ids = new ArrayList<>(notified);
        notified.removeAll(ids);
        for (int id : ids) {
            heardAt.put(id, System.nanoTime());
            ingest(id);
        }
        afterIngest(false);
        Perf.end("core.ingest", t0); // probe 16
    });

    /**
     * Every second: what has deadlines (login timeouts, auto login retries, Rà boss), the games before API 2 (read here
     * as the old poll did), and any API 2 game not heard from for 5 s (in case its notifier stopped).
     */
    private void timer() throws Exception {
        long t0 = Perf.start();
        long now = System.nanoTime();
        for (SlotRegistry.Entry e : registry.table()) {
            if (e.emu != SlotInfo.Emu.RUNNING) continue;
            HookAdapter h = adapters.get(e.id);
            Long heard = heardAt.get(e.id);
            if (h == null || h.api < 2 || heard == null || now - heard > 5_000_000_000L) ingest(e.id);
        }
        afterIngest(true);
        Perf.end("poll", t0);
    }

    /** Reads one slot's game as it is now and keeps the result in infos; core thread. */
    private void ingest(int id) {
        long t0 = Perf.start();
        SlotRegistry.Entry e = registry.get(id);
        if (e == null) {
            infos.remove(id);
            lastRead.remove(id);
            dropAdapter(id);
            return;
        }
        HookAdapter h = adapterFor(e);
        Map<?, ?> fast = null;
        Map<?, ?> slow = null;
        boolean slowChanged = false;
        if (e.emu == SlotInfo.Emu.RUNNING && h != null && h.ok()) {
            fast = h.snapshot();
            if (fast != null && h.api >= 2) {
                int ver = num(fast.get("slowVer"));
                Object[] cached = slowParts.get(id);
                if (cached == null || (Integer) cached[0] != ver) {
                    slow = h.slow();
                    slowParts.put(id, new Object[] {ver, slow});
                    slowChanged = true;
                } else {
                    slow = (Map<?, ?>) cached[1];
                }
            }
            if (fast != null) {
                shareIcons(id, h);
                Boolean sent = renderSent.get(id);
                if (sent == null || sent != e.shown) {
                    // slots not on screen (other tabs) paint about once a second to save CPU
                    if (h.setVisible(e.shown)) renderSent.put(id, e.shown);
                }
            }
        }
        SlotInfo prev = infos.get(id);
        Object[] seen = lastRead.get(id);
        if (prev != null && prev.emu == e.emu && seen != null && seen[0] == fast && seen[1] == slow) {
            return; // the game published nothing new since the last read: keep the same SlotInfo, nothing to tell
        }
        lastRead.put(id, new Object[] {fast, slow});
        SlotInfo info = new SlotInfo(id, e.emu, fast, slow);
        SlotInfo before = infos.put(id, info);
        if (fast != null) Perf.end("poll.slot", t0); // snapshot + SlotInfo of one slot
        if (!info.equals(lastLogged.get(id))) {
            ManagerLog.stdout("[manager] " + info.summary()); // stdout only (manager-log thread): too chatty for the window
            lastLogged.put(id, info);
        }
        if (h == null || h.api < 2 || slowChanged) {
            SkillNames.learn(info.skillset);
            MapNames.learn(info.maps);
            dev.taipt.manager.store.MobNames.learn(info.mobTypes);
            dev.taipt.manager.store.ItemNames.learn(info.items);
            dev.taipt.manager.store.ItemNames.seeBag(info.bag);
            dev.taipt.manager.store.ItemNames.seeGround(info.ground);
            dev.taipt.manager.store.BossNames.learn(info.bossIcons);
        }
        if (knownServers.addAll(info.servers)) {
            servers = Collections.unmodifiableList(new ArrayList<>(knownServers));
        }
        if (before == null || before.screen != info.screen || before.connected != info.connected
            || before.captcha != info.captcha || before.emu != info.emu) {
            urgent = true;
        }
        if (h != null && h.api >= 2 && fast != null) acks(id, fast, info, slowChanged);
    }

    /** API 2: the game acknowledged a desired version or a stop (both on the fast path to the UI). */
    private void acks(int slotId, Map<?, ?> fast, SlotInfo info, boolean slowChanged) {
        Session s = sessionIn(slotId);
        if (s == null) return;
        if (s.state == AccountSession.State.IN_GAME) {
            try {
                recordEdits(s, info); // before the status: a change made in game is the account's own, not "đổi"
            } catch (Exception e) {
                ManagerLog.warn(s.account, "không lưu được thay đổi trong game: " + e);
            }
        }
        long ver = lnum(fast.get("modVer"));
        if (ver != 0 && ver != s.ackVer) {
            s.ackVer = ver;
            String ack = String.valueOf(fast.get("modAck"));
            Object[] d = lastDesired.get(s.account.id);
            @SuppressWarnings("unchecked")
            Map<String, String> want = d != null && (Long) d[0] == ver ? (Map<String, String>) d[1] : null;
            ModStatus.State was = s.mod.state;
            if (want != null) { // an older version's ack is not compared with newer values
                s.modDesired = want;
                s.modMatched.clear();
                s.mod = want.isEmpty() ? ModStatus.NONE : ModStatus.compute(want, info.mod, ack, info.buff, s.modMatched);
            }
            s.modSlowVer = num(fast.get("slowVer"));
            if (s.mod.state != was && s.mod.state != ModStatus.State.OK && s.mod.state != ModStatus.State.NONE) {
                ManagerLog.warn(s.account, "mod " + s.mod.state.label.toLowerCase() + ": " + String.join("; ", s.mod.details));
            }
            if (tracker.acked(s.account.id, ver, ack)) {
                if (Perf.ON) {
                    acked.add(s.account.id); // probe 13: shown on the Swing thread
                    ackSent.put(s.account.id, info.nanos); // when the game built the snapshot carrying the ack
                }
            }
            urgent = true;
        } else if (slowChanged && !s.modDesired.isEmpty()) {
            // the values in game changed later (an engine turned itself off, a key changed in game)
            ModStatus.State was = s.mod.state;
            s.mod = ModStatus.compute(s.modDesired, info.mod, info.modResult, info.buff, s.modMatched);
            if (s.mod.state != was && s.mod.state != ModStatus.State.OK) {
                ManagerLog.warn(s.account, "mod " + s.mod.state.label.toLowerCase() + ": " + String.join("; ", s.mod.details));
            }
        }
        long stopId = lnum(fast.get("stopId"));
        if (stopId != 0 && stops.acked(s.account.id, stopId)) {
            if (Perf.ON) stopAcked.add(s.account.id);
            urgent = true;
        }
    }

    /** After reading slots: session state machines, auto login, shared data, then the UI. Core thread. */
    private void afterIngest(boolean timerTick) throws Exception {
        List<SlotInfo> list = new ArrayList<>();
        for (SlotRegistry.Entry e : registry.table()) {
            SlotInfo i = infos.get(e.id);
            if (i != null) list.add(i);
        }
        List<SlotInfo> was = current;
        boolean same = was.size() == list.size();
        for (int i = 0; same && i < list.size(); i++) same = was.get(i) == list.get(i);
        if (!same) current = Collections.unmodifiableList(list); // an unchanged list keeps its identity: no publish
        if (timerTick) fetchIcons();
        for (Session s : new ArrayList<>(sessions.values())) {
            advance(s, slotInfo(s.slotId), timerTick);
        }
        if (timerTick) {
            // after advance: this tick's slot list predates the new attempt, its slot would look closed by hand
            long now = System.currentTimeMillis();
            for (Session s : new ArrayList<>(sessions.values())) {
                if (s.state == AccountSession.State.WAITING && now >= s.retryAt) {
                    ManagerLog.info(s.account, "tự đăng nhập lại (lần " + retries.getOrDefault(s.account.id, 0) + ").");
                    doLogin(s.account);
                }
            }
            bossScan(now);
            for (Session s : sessions.values()) {
                if (s.state != AccountSession.State.IN_GAME) continue;
                SlotInfo i = slotInfo(s.slotId);
                if (i != null && i.screen == SlotInfo.Screen.IN_GAME && i.connected) stats.recorder().sample(s.account.id, i, now);
            }
            stats.tick(now);
        }
        long perfPub = Perf.start();
        publish();
        Perf.end("poll.publish", perfPub);
    }

    /** The adapter of the slot's current class loader, bound once (core thread); null when no game is loaded. */
    private HookAdapter adapterFor(SlotRegistry.Entry e) {
        HookAdapter h = adapters.get(e.id);
        if (e.loader == null || e.emu == SlotInfo.Emu.EMPTY) {
            if (h != null) dropAdapter(e.id);
            return null;
        }
        if (h != null && h.loader == e.loader) return h;
        if (h != null) dropAdapter(e.id);
        if (e.emu != SlotInfo.Emu.RUNNING) return null; // bind once the MIDlet is up
        h = HookAdapter.bind(e.loader);
        adapters.put(e.id, h);
        if (h.api >= 2) h.setNotifier(new Notifier(e.id, e.loader));
        if (!h.ok()) urgent = true;
        return h;
    }

    /** Forgets a slot's adapter: its Methods hold the whole game's class loader (docs/design/control-manager.md 2.3). */
    private void dropAdapter(int id) {
        HookAdapter h = adapters.remove(id);
        if (h != null && h.ok() && h.api >= 2) h.setNotifier(null);
        slowParts.remove(id);
        renderSent.remove(id);
        heardAt.remove(id);
    }

    private Session sessionIn(int slotId) {
        for (Session s : sessions.values()) {
            if (s.slotId == slotId) return s;
        }
        return null;
    }

    private static int num(Object v) {
        try {
            return v != null ? Integer.parseInt(v.toString()) : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static long lnum(Object v) {
        try {
            return v != null ? Long.parseLong(v.toString()) : 0L;
        } catch (NumberFormatException e) {
            return 0L;
        }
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

    /** Map đích: a goal is set, we are not there, and the account is not stopped. Pure. */
    static boolean goalDue(int goal, int mapId, boolean stopped) {
        return goal >= 0 && mapId != goal && !stopped;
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
        if (stops.isStopped(s.account.id)) return;
        Long at = scanAskedAt.get(s.account.id);
        if (at != null && now - at < SCAN_ASK_MS) return;
        scanAskedAt.put(s.account.id, now);
        hook(s.slotId).post("act", "zone", String.valueOf(zone));
        ManagerLog.info(s.account, why + ".");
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

    /**
     * Go back returns to the map only while a feature picks the zone itself: Tự đổi khu, Rà boss, Săn boss sự kiện,
     * Đi săn boss (FEATURES.md 2.1, the ZoneCore choosers); the old "map only" choice (gb 3) is migrated to 1
     * (ManagerStore.migrate).
     */
    static boolean zoneChosenByMod(Map<String, String> values) {
        for (String k : ZONE_CHOOSERS) {
            if ("1".equals(values.get(k))) return true;
        }
        return false;
    }

    /** The keys of the features that pick the zone themselves (ZoneCore: bossscan > bosshunt, evhunt > farmhop). */
    static final String[] ZONE_CHOOSERS = {"farmhop", "bossscan", "evhunt", "bosshunt"};

    /** @param timerTick the 1 s timer, not a push: only it counts polls without the game screen (MISSING_POLLS) */
    private void advance(Session s, SlotInfo slot, boolean timerTick) throws Exception {
        long now = System.currentTimeMillis();
        AccountSession.State st = s.state;
        if (s.slotId > 0 && (slot == null || slot.emu == SlotInfo.Emu.EMPTY)) {
            // closed by hand (the slot's × button) or the tab was removed
            sessions.remove(s.account.id);
            stats.recorder().leave(s.account.id, now);
            releaseSlot(s.slotId, s.account, null);
            ManagerLog.info(s.account, "slot " + s.slotId + " đã đóng.");
            return;
        }
        if (slot == null) {
            if (s.slotId == 0 && st == AccountSession.State.LOADING && timerTick && now > s.deadline) {
                fail(s, "Quá " + LOAD_TIMEOUT_MS / 1000 + " s chưa nạp được game vào slot.");
            }
            return;
        }
        switch (st) {
            case LOADING:
            case READY:
                switch (LoginFlow.load(slot.emu, slot.screen, !slot.servers.isEmpty(), slot.data.equals("ready"),
                    !slot.data.isEmpty() && !slot.data.equals("ready"), autoLogin(s.account) && dialingCount() >= maxDialing,
                    slot.connected, now - s.nudgedAt >= NUDGE_MS && timerTick, now > s.deadline,
                    st == AccountSession.State.LOADING)) {
                    case LOAD_ERROR:
                        fail(s, "Lỗi nạp game vào slot " + s.slotId + ".");
                        break;
                    case WAIT_DIAL:
                        s.deadline = now + LOAD_TIMEOUT_MS; // wait for a dialing slot to get in or give up
                        s.state = AccountSession.State.READY;
                        break;
                    case LOGIN:
                        sendLogin(s, slot, now);
                        break;
                    case DOWNLOAD:
                        s.state = AccountSession.State.READY;
                        if (!s.downloadRequested) {
                            s.downloadRequested = hook(s.slotId).post("download");
                            ManagerLog.info(s.account, "slot " + s.slotId + " chưa có dữ liệu game, tải lần đầu.");
                        }
                        if (slot.percent != s.lastPercent) {
                            s.lastPercent = slot.percent;
                            s.deadline = now + LOAD_TIMEOUT_MS; // still downloading: keep waiting
                        }
                        break;
                    case NUDGE:
                        // the game left the server list between two attempts (after "Hệ thống đang quá tải"): the login
                        // command starts from the server list, so bring it back instead of waiting out LOAD_TIMEOUT_MS
                        s.nudgedAt = now;
                        hook(s.slotId).post("offline");
                        break;
                    case TIMEOUT:
                        fail(s, "Quá " + LOAD_TIMEOUT_MS / 1000 + " s chưa tới màn chọn server.");
                        break;
                    case RUNNING:
                        s.state = AccountSession.State.READY;
                        titleSlot(s.slotId, Badges.alias(s.account, s.slotId, privacy));
                        break;
                    default:
                        break;
                }
                break;
            case LOGGING_IN:
                switch (LoginFlow.login(slot.screen == SlotInfo.Screen.IN_GAME, slot.seq > s.postedSeq && !slot.error.isEmpty(),
                    !slot.dialog.isEmpty() && !slot.dialog.equals(s.dialogAtPost) && now - s.postedAt > DIALOG_GRACE_MS,
                    now > s.deadline, timerTick)) {
                    case IN_GAME:
                        s.state = AccountSession.State.IN_GAME;
                        s.charName = slot.charName;
                        s.map = slot.map;
                        s.mapId = slot.mapId;
                        s.inGameSince = now;
                        stats.recorder().login(s.account.id, now, retries.containsKey(s.account.id), slot.mapId, slot.zone);
                        silent.remove(s.account.id);
                        dev.taipt.manager.store.ItemIcons.retryAbsent();
                        ManagerLog.ok(s.account, "vào game" + (slot.map.isEmpty() ? "" : ", " + slot.map)
                            + (slot.dials > 0 ? " (gọi " + slot.dials + " lần, key sau " + slot.keyMs + " ms)" : "") + ".");
                        sendMods(s);
                        sendTravel(s);
                        sendZoneMemory(s);
                        if (!goBackAfterLogin(s)) goToGoal(s, slot);
                        break;
                    case ERROR:
                        fail(s, slot.error);
                        break;
                    case DIALOG:
                        noteKick(s, AutoLogin.kick(slot.dialog, -1L, slot.screen == SlotInfo.Screen.LOGIN));
                        fail(s, "Game báo: " + slot.dialog);
                        break;
                    case TIMEOUT:
                        fail(s, s.drops > 0 || s.offlinePolls > 5
                            ? "Server đông: " + (now - s.postedAt) / 60_000 + " phút vẫn chưa vào được."
                            : "Quá " + LOGIN_TIMEOUT_MS / 1000 + " s chưa vào game.");
                        break;
                    case BUSY:
                        busyServer(s, slot, now);
                        break;
                    default:
                        break;
                }
                break;
            case IN_GAME:
                checkGameVersion(s, slot);
                if (hook(s.slotId).api < 2) updateMods(s, slot);
                alerts(s, slot);
                if (!slot.quit.isEmpty()) {
                    // Tự thoát game (MOD DP 250): this account only, and no auto login after it
                    ManagerLog.warn(s.account, "tự thoát game: " + slot.quit + ".");
                    doLogout(s.account.id);
                    break;
                }
                if (slot.screen == SlotInfo.Screen.IN_GAME && slot.connected) {
                    s.missing = 0;
                    s.charName = slot.charName;
                    s.map = slot.map;
                    s.mapId = slot.mapId;
                    s.zone = slot.zone;
                    s.pos = slot.pos;
                    if (now - s.inGameSince >= AutoLogin.STABLE_MS) {
                        retries.remove(s.account.id);
                    }
                    if (now - s.inGameSince >= AutoLogin.KICK_SESSION_MS) {
                        kicks.remove(s.account.id);
                    }
                    travelProgress(s, slot);
                    saveZoneMemory(s, slot);
                    recordPicks(s, slot);
                    recordKills(s, slot);
                    recordNotices(s, slot);
                    recordEdits(s, slot); // also on the API 2 snapshot path (acks); the sequence keeps each edit once
                    for (String line : s.alerts.events(s.slotId, slot.event.getOrDefault("diag", ""),
                        slot.event.getOrDefault("warn", ""))) {
                        ManagerLog.warn(s.account, line);
                    }
                } else if (slot.connected && slot.screen == SlotInfo.Screen.OTHER) {
                    s.missing = 0; // another game screen while still online (seen on Vũ trụ 15), not a drop
                } else if (timerTick && ++s.missing >= MISSING_POLLS) {
                    s.state = AccountSession.State.DISCONNECTED;
                    stats.recorder().disconnect(s.account.id, now);
                    String why = "Mất kết nối" + (slot.dialog.isEmpty() ? "." : " (game báo: " + slot.dialog + ").");
                    if (autoLogin(s.account) && goBack(s.account) && s.mapId >= 0) {
                        boolean zone = s.zone >= 0 && !zoneChosenByMod(modValues.apply(s.account.id));
                        returnTo.put(s.account.id, new String[] {String.valueOf(s.mapId),
                            String.valueOf(zone ? s.zone : -1), s.pos});
                    }
                    noteKick(s, AutoLogin.kick(why, now - s.inGameSince, false));
                    if (!scheduleRetry(s, why, true)) {
                        ManagerLog.warn(s.account, why + " (slot " + s.slotId + "). Không tự đăng nhập lại.");
                    }
                }
                break;
            case DISCONNECTED:
                if (slot.screen == SlotInfo.Screen.IN_GAME && slot.connected) {
                    s.state = AccountSession.State.IN_GAME;
                    s.missing = 0;
                    stats.recorder().login(s.account.id, now, true, slot.mapId, slot.zone);
                    ManagerLog.ok(s.account, "đã vào lại game.");
                }
                break;
            default:
                break;
        }
    }

    /**
     * Sends the account's mod group to its game (MODS.md 4.2): API 2 through the desired-state register (applied on
     * the next tick in game, acknowledged with its version), a game before API 2 through the "mod" command, which the
     * hook runs once the bag is loaded. A stopped account gets only its stop keys, off.
     */
    private void sendMods(Session s) {
        HookAdapter h = hook(s.slotId);
        if (!s.catalogSent) {
            List<String> cat = new ArrayList<>();
            cat.add("modcat");
            cat.addAll(ModCatalog.menuLines());
            s.catalogSent = h.post(cat.toArray(new String[0])); // the in-game mod menu's labels (hook.ui.ModMenu)
        }
        if (h.api >= 2) {
            String[] kv = stops.isStopped(s.account.id) ? ModCatalog.stoppedArgs()
                : ModCatalog.applyArgs(modValues.apply(s.account.id)).toArray(new String[0]);
            writeDesired(s.account.id, new Target(s.slotId, h, s.state == AccountSession.State.IN_GAME), kv, System.nanoTime(),
                false);
            s.mod = ModStatus.NONE;
            ManagerLog.info(s.account, (stops.isStopped(s.account.id) ? "đang dừng: chỉ tắt mod" : "áp nhóm mod (" + kv.length / 2 + " giá trị)") + ".");
            return;
        }
        Map<String, String> values = modValues.apply(s.account.id);
        List<String> args = stops.isStopped(s.account.id) ? Arrays.asList(ModCatalog.stoppedArgs()) : ModCatalog.applyArgs(values);
        if (args.isEmpty()) {
            s.modPostedSeq = -1;
            s.mod = ModStatus.NONE;
            return;
        }
        List<String> cmd = new ArrayList<>();
        cmd.add("mod");
        cmd.addAll(args);
        SlotInfo slot = slotInfo(s.slotId);
        if (slot == null || !hook(s.slotId).post(cmd.toArray(new String[0]))) {
            ManagerLog.warn(s.account, "không gửi được nhóm mod.");
            return;
        }
        Map<String, String> desired = pairs(args);
        s.modDesired = desired;
        s.modPostedSeq = slot.seq;
        s.modMatched.clear();
        s.mod = ModStatus.NONE;
        ManagerLog.info(s.account, "áp nhóm mod (" + desired.size() + " giá trị).");
    }

    /**
     * The game in the slot is the one this manager was built with: its mod keys are the catalog's. A different set is
     * almost always an old game.jar, from "File game nạp vào slot" in Cài đặt left pointing at an earlier version's
     * folder (that setting outlives an upgrade): none of the newer fixes or features, such as Chẩn đoán màn hình, run.
     */
    private void checkGameVersion(Session s, SlotInfo slot) {
        if (s.modKeysChecked || slot.modKeys.isEmpty()) {
            return;
        }
        s.modKeysChecked = true;
        List<String> missing = missingKeys(slot.modKeys, ModCatalog.hookKeys());
        if (!missing.isEmpty()) {
            ManagerLog.warn(s.account, "game trong slot " + s.slotId + " là bản khác manager (thiếu " + missing.size()
                + " tính năng, ví dụ " + String.join(", ", missing.subList(0, Math.min(3, missing.size())))
                + "). Kiểm tra Cài đặt → File game nạp vào slot: để trống hoặc chọn game.jar cùng thư mục manager.jar"
                + " (đang dùng " + effectiveGameJar() + ").");
        }
    }

    /** The catalog's hook keys (manager-only keys never reach the game) the game's "k1,k2,..." lacks, in order. Pure. */
    static List<String> missingKeys(String gameKeys, Iterable<String> hookKeys) {
        Set<String> game = new HashSet<>(Arrays.asList(gameKeys.split(",")));
        List<String> missing = new ArrayList<>();
        for (String k : hookKeys) {
            if (!game.contains(k)) missing.add(k);
        }
        return missing;
    }

    /** "k1, v1, k2, v2, ..." as an ordered map (an odd last key is dropped). Pure. */
    static Map<String, String> pairs(List<String> args) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < args.size(); i += 2) {
            m.put(args.get(i), args.get(i + 1));
        }
        return m;
    }

    private void updateMods(Session s, SlotInfo slot) {
        if (s.modPostedSeq < 0 || slot.seq <= s.modPostedSeq) {
            return;
        }
        ModStatus.State before = s.mod.state;
        s.mod = ModStatus.compute(s.modDesired, slot.mod, slot.modResult, slot.buff, s.modMatched);
        if (s.perfAwait) {
            s.perfAwait = false;
            tracker.acked(s.account.id, 1, slot.modResult);
            if (Perf.ON) acked.add(s.account.id);
            urgent = true;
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
        Set<String> own = new HashSet<>();
        for (Session o : sessions.values()) {
            if (!o.charName.isEmpty()) own.add(o.charName);
        }
        Account a = s.account;
        int slotId = s.slotId;
        s.alerts.check(slotId, slot.captcha, slot.spend, slot.stamina, slot.screen == SlotInfo.Screen.IN_GAME, slot.map,
            slot.players, slot.bosses, own, System.currentTimeMillis(), new SlotAlerts.Sink() {
                public void error(String text) {
                    ManagerLog.error(a, text);
                }

                public void warn(String text) {
                    ManagerLog.warn(a, text);
                }

                public void info(String text) {
                    ManagerLog.info(a, text);
                }

                public void captcha() {
                    java.awt.Toolkit.getDefaultToolkit().beep();
                    screens.requestFocus(slotId, true); // the slot active and the emulator window in front (survey B9.10)
                }

                public String label(String key) {
                    ModCatalog.Feature f = ModCatalog.get(key);
                    return f != null ? f.label : key;
                }
            });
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
        String known = AccountText.read(capsuleFile(s.account), s.account, "danh sách capsule");
        s.capsuleSaved = known;
        Map<String, String> v = modValues.apply(s.account.id);
        int bits = ("0".equals(v.get("mapcs194")) ? 0 : 1) | ("1".equals(v.get("mapcs193")) ? 2 : 0);
        hook(s.slotId).post("travel", String.valueOf(bits), known);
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
            AccountText.write(capsuleFile(s.account), slot.capsuleMaps, s.account, "danh sách capsule");
        }
    }

    /**
     * Tự đổi khu's zone ceilings (farm.zonemem, per map and zone, each kept 10 min from when it was measured) across
     * logins (FEATURES.md P2.8, farm-strategy.md 19.3): read back into the game after the login.
     */
    private void sendZoneMemory(Session s) {
        String known = AccountText.read(zoneMemFile(s.account), s.account, "trần khu đã lưu");
        s.zoneMemSaved = known;
        if (!known.isEmpty()) hook(s.slotId).post("zonemem", known);
    }

    /** Keeps the zone ceilings the game reports (farm.zonemem) when they change. */
    private void saveZoneMemory(Session s, SlotInfo slot) {
        String mem = slot.farm.getOrDefault("zonemem", "");
        if (mem.isEmpty() || mem.equals(s.zoneMemSaved)) return;
        s.zoneMemSaved = mem;
        AccountText.write(zoneMemFile(s.account), mem, s.account, "trần khu");
    }

    private Path zoneMemFile(Account a) {
        return accountDataDir.resolve(a.id).resolve("zonemem.txt");
    }

    private Path capsuleFile(Account a) {
        return accountDataDir.resolve(a.id).resolve("capsule.txt");
    }

    /**
     * After an auto login that followed a drop: hands the map, zone and point the account held to the hook's Go back
     * ("goto map zone x,y", GoBackTask), which goes there by Travel, ZoneCore and MoveCore as the gb mode says.
     * @return whether it holds a place to go back to (then "Map đích" waits: Go back puts it where it was)
     */
    private boolean goBackAfterLogin(Session s) {
        String[] back = returnTo.remove(s.account.id);
        if (back != null && !stops.isStopped(s.account.id)) {
            hook(s.slotId).post("goto", back[0], back[1], back[2]);
            ManagerLog.info(s.account, "quay lại map " + back[0] + ("-1".equals(back[1]) ? "" : ", khu " + back[1])
                + " như trước khi mất kết nối.");
        }
        return back != null;
    }

    /** Lịch sử nhặt: appends the account's new picks unless its group turned the history off. */
    private void recordPicks(Session s, SlotInfo slot) {
        List<dev.taipt.manager.store.PickHistory.Pick> picks =
            dev.taipt.manager.store.PickHistory.newPicks(slot.picks, s.pickSeq);
        if (picks.isEmpty()) return;
        for (dev.taipt.manager.store.PickHistory.Pick p : picks) dev.taipt.manager.store.ItemNames.seeGround(String.valueOf(p.item));
        stats.recorder().picks(s.account.id, picks);
        if ("0".equals(modValues.apply(s.account.id).get("pickhist"))) return;
        Path f = pickFile(s.account.id);
        Account a = s.account;
        StoreWriter.shared().execute(() -> { // appends keep their order on manager-io
            try {
                dev.taipt.manager.store.PickHistory.append(f, picks);
            } catch (IOException e) {
                ManagerLog.warn(a, "không ghi được lịch sử nhặt: " + e);
            }
        });
    }

    /**
     * Lịch sử diệt boss (FEATURES.md 2.13, P2.7): logs and appends the account's new boss kills unless its group turned
     * the pick history off (one card, "Ghi lịch sử nhặt").
     */
    private void recordKills(Session s, SlotInfo slot) {
        List<dev.taipt.manager.store.BossKills.Kill> kills = dev.taipt.manager.store.BossKills.newKills(slot.kills, s.killSeq);
        if (kills.isEmpty()) return;
        for (dev.taipt.manager.store.BossKills.Kill k : kills) {
            ManagerLog.info(s.account, dev.taipt.manager.store.BossKills.logLine(k, MapNames.label(k.map)));
        }
        stats.recorder().kills(s.account.id, kills, System.currentTimeMillis());
        if ("0".equals(modValues.apply(s.account.id).get("pickhist"))) return;
        Path f = killFile(s.account.id);
        Account a = s.account;
        StoreWriter.shared().execute(() -> { // appends keep their order on manager-io
            try {
                dev.taipt.manager.store.BossKills.append(f, kills);
            } catch (IOException e) {
                ManagerLog.warn(a, "không ghi được lịch sử diệt boss: " + e);
            }
        });
    }

    /** Thông báo boss (MOD DP 250): the account's new server boss notices, appended unless the pick history is off. */
    private void recordNotices(Session s, SlotInfo slot) {
        List<dev.taipt.manager.store.BossNotices.Notice> n = dev.taipt.manager.store.BossNotices.newNotices(slot.bossLog,
            s.noticeSeq);
        if (n.isEmpty() || "0".equals(modValues.apply(s.account.id).get("pickhist"))) return;
        Path f = noticeFile(s.account.id);
        Account a = s.account;
        StoreWriter.shared().execute(() -> {
            try {
                dev.taipt.manager.store.BossNotices.append(f, n);
            } catch (IOException e) {
                ManagerLog.warn(a, "không ghi được thông báo boss: " + e);
            }
        });
    }

    /** Each account's own mod values (changed in game), applied over its group. */
    public dev.taipt.manager.store.Overrides overrides() {
        return overrides;
    }

    /** Who puts an account's own values into its mod group when the game asks ("@group"). */
    public void onSaveToGroup(java.util.function.BiConsumer<String, Map<String, String>> f) {
        saveToGroup = f;
    }

    /**
     * Settings changed in game (MOD DP 250 menu, hotkeys, chat commands; hook.control.ModEdits): a valid value becomes
     * the account's own value over its group (sent again at every login), an invalid one is refused and the group's
     * value sent back; "@group" puts the account's own values into its group, "@reset" drops them.
     */
    private void recordEdits(Session s, SlotInfo slot) throws Exception {
        for (String[] e : dev.taipt.manager.store.Overrides.newEdits(slot.edits, s.editSeq)) {
            String key = e[0];
            String value = e[1];
            if (key.equals("@reset")) {
                overrides.clear(s.account.id);
                ManagerLog.info(s.account, "bỏ cài đặt riêng, áp lại nhóm mod (trong game).");
                sendMods(s);
            } else if (key.equals("@group")) {
                Map<String, String> own = overrides.of(s.account.id);
                saveToGroup.accept(s.account.id, own);
                ManagerLog.info(s.account, "lưu " + own.size() + " cài đặt riêng vào nhóm mod (trong game).");
            } else {
                ModCatalog.Feature f = ModCatalog.get(key);
                String why = f == null ? "không có trong danh mục" : f.managerOnly ? "chỉ chỉnh ở manager" : f.check(value);
                if (why != null) {
                    ManagerLog.warn(s.account, "bỏ thay đổi trong game " + key + "=" + value + ": " + why + ".");
                    sendMods(s);
                    continue;
                }
                overrides.put(s.account.id, key, value);
                Map<String, String> want = new java.util.HashMap<>(s.modDesired);
                want.put(key, value);
                s.modDesired = want;
                ManagerLog.info(s.account, "trong game: " + (f.label.isEmpty() ? key : f.label) + " = " + value + ".");
            }
        }
    }

    /** The account's boss notice history file (store.BossNotices). */
    public Path noticeFile(String accountId) {
        return dev.taipt.manager.store.BossNotices.file(accountDataDir, accountId);
    }

    /** The account's boss kill history file (store.BossKills). */
    public Path killFile(String accountId) {
        return dev.taipt.manager.store.BossKills.file(accountDataDir, accountId);
    }

    /** The last snapshot of the account's game, or null when it is not in game (quick view). */
    public SlotInfo infoOf(String accountId) {
        AccountSession s = published.get(accountId);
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
    private void shareIcons(int slotId, HookAdapter l) {
        ClassLoader cl = l.loader;
        if (!iconsGiven.containsKey(cl)) {
            java.nio.file.Path d = dev.taipt.manager.store.ItemIcons.dir();
            if (d != null && l.setIconDir(d.toString())) iconsGiven.put(cl, Boolean.TRUE);
        }
        Object[] fresh = l.takeFreshIcons();
        if (fresh == null) return;
        int[] ids = (int[]) fresh[0];
        byte[][] png = (byte[][]) fresh[1];
        for (int i = 0; i < ids.length; i++) dev.taipt.manager.store.ItemIcons.putLater(ids[i], png[i]);
    }

    /** Item icons the UI asked for, from the first game in play (a few per poll: each is one RMS read). */
    private void fetchIcons() {
        for (Session s : sessions.values()) {
            if (s.state != AccountSession.State.IN_GAME) continue;
            for (int id : dev.taipt.manager.store.ItemIcons.take(40)) {
                byte[] b = hook(s.slotId).icon(id);
                if (b == null) {
                    dev.taipt.manager.store.ItemIcons.again(id); // queued in the game, read on its thread
                } else {
                    dev.taipt.manager.store.ItemIcons.putLater(id, b.length > 0 ? b : null);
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
        if (slot == null || !goalDue(goal, slot.mapId, stops.isStopped(s.account.id))) {
            return;
        }
        hook(s.slotId).post("goto", String.valueOf(goal));
        s.gotoLogged = "";
        ManagerLog.info(s.account, "đi tới map đích " + MapNames.label(goal) + ".");
    }

    /**
     * Auto login: closes the slot and schedules the next attempt, unless the account has it off or the reason cannot
     * be fixed by trying again (no limit on the attempts: until it gets into the game).
     * @return whether a retry was scheduled
     */
    private boolean scheduleRetry(Session s, String why, boolean dropped) throws Exception {
        if (!autoLogin(s.account) || !AutoLogin.retryable(why)) {
            return false;
        }
        int n = retries.merge(s.account.id, 1, Integer::sum);
        if (s.slotId > 0) {
            hook(s.slotId).cancel();
            if (keepsSlot(s) && !why.contains("danh sách server")) { // a new load fetches the server list again
                // keep the game loaded: back to its server list, offline and quiet until the next attempt; the cancel
                // only drops the commands queued before it, so "offline" right behind it stays
                hook(s.slotId).post("offline");
            } else {
                closeSlot(s.slotId, s.account, null);
                s.slotId = 0;
            }
        }
        long now = System.currentTimeMillis();
        int quiet = AutoLogin.silent(why) ? silent.getOrDefault(s.account.id, 0) : 0;
        long kickPause = AutoLogin.kickDelayMs(kicks.getOrDefault(s.account.id, 0));
        s.retryAt = now + Math.max(kickPause,
            quiet > 0 ? AutoLogin.silentDelayMs(quiet) : AutoLogin.delayMs(n, why, dropped));
        if (kickPause > 0) {
            why = why + " " + AutoLogin.KICK_NOTE;
        }
        String at = new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date(s.retryAt));
        s.state = AccountSession.State.WAITING;
        s.error = why + " Thử lại lúc " + at + " (lần " + n + ").";
        ManagerLog.warn(s.account, why + " Tự đăng nhập lại lúc " + at + " (lần " + n
            + (quiet > 0 ? ", server không trả lời " + quiet + " lần liền" : "") + ").");
        return true;
    }

    /** Counts a drop that looks like a kick by a second login (AutoLogin.kick); any other failure ends the run. */
    private void noteKick(Session s, boolean kicked) {
        if (kicked) {
            kicks.merge(s.account.id, 1, Integer::sum);
        } else {
            kicks.remove(s.account.id);
        }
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
        if (!hook(s.slotId).post("login", s.account.username, s.account.password,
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
        if (autoLogin(s.account) && AutoLogin.silent(why)) {
            silent.merge(s.account.id, 1, Integer::sum); // the pause grows (silentDelayMs); auto login goes on
        }
        if (scheduleRetry(s, why, false)) {
            return;
        }
        if (s.slotId > 0) {
            // the slot stays open to show the game's message; make sure the game does not log in later on its own
            hook(s.slotId).cancel();
        }
        s.state = AccountSession.State.FAILED;
        if (autoLogin(s.account) && AutoLogin.lockout(why)) {
            s.error = why + " " + AutoLogin.LOCKOUT_STOP;
            ManagerLog.warn(s.account, s.error);
            return;
        }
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

    /** The game of a slot (core thread); a dead adapter that refuses every call when none is bound. */
    private HookAdapter hook(int slotId) {
        HookAdapter h = adapters.get(slotId);
        return h != null ? h : HookAdapter.NONE;
    }

    /** Accounts whose apply (probe 13) or stop (probe 19) was acknowledged since the last publish; core thread. */
    private final List<String> acked = new ArrayList<>();
    private final Map<String, Long> ackSent = new HashMap<>();
    private final List<String> stopAcked = new ArrayList<>();
    /** Snapshot build times already shown, by slot (M2 freshness). */
    private final Map<Integer, Long> shownNanos = new HashMap<>();
    private Map<String, AccountSession> lastPublished = Collections.emptyMap();
    private List<SlotInfo> lastSlots = Collections.emptyList();
    /** Perf: what the next Swing update reports, handed over from core. */
    private final java.util.concurrent.ConcurrentLinkedQueue<Object[]> perfShown = new java.util.concurrent.ConcurrentLinkedQueue<>();

    /**
     * Hands the new state to the UI when something changed: through the 33 ms batch, or at once (acks, stops, screen
     * and connection changes, captcha, broken links). Also rebuilds what manager-cmd reads. Core thread.
     */
    private void publish() {
        Map<String, AccountSession> m = new LinkedHashMap<>();
        Map<String, Target> t = new HashMap<>();
        for (Map.Entry<String, Session> e : sessions.entrySet()) {
            Session s = e.getValue();
            m.put(e.getKey(), s.view());
            HookAdapter h = adapters.get(s.slotId);
            if (s.slotId > 0 && h != null) t.put(e.getKey(), new Target(s.slotId, h, s.state == AccountSession.State.IN_GAME));
        }
        targets = Collections.unmodifiableMap(t);
        List<SlotInfo> slots = current;
        badges(slots);
        links();
        boolean changed = !m.equals(lastPublished) || slots != lastSlots;
        if (!changed && !urgent) return;
        published = Collections.unmodifiableMap(m);
        lastPublished = m;
        lastSlots = slots;
        if (Perf.ON) {
            for (String id : acked) perfShown.add(new Object[] {"apply:" + id, ackSent.remove(id)});
            for (String id : stopAcked) perfShown.add(new Object[] {"stop:" + id, null});
            for (SlotInfo i : slots) {
                Long seen = shownNanos.get(i.slotId);
                if (i.nanos != 0L && (seen == null || seen != i.nanos)) {
                    shownNanos.put(i.slotId, i.nanos);
                    perfShown.add(new Object[] {"age", i.nanos});
                }
            }
        }
        acked.clear();
        stopAcked.clear();
        loginAllWake();
        if (urgent) {
            urgent = false;
            pump.urgent();
        } else {
            pump.post();
        }
    }

    /** Swing thread (UiPump): the listeners get the latest state, whatever was published since the last update. */
    private void deliver() {
        List<SlotInfo> slots = current;
        Map<String, AccountSession> sess = published;
        for (Listener l : listeners) {
            l.onUpdate(slots, sess);
        }
        if (!Perf.ON) return;
        long now = System.nanoTime();
        for (Object[] p; (p = perfShown.poll()) != null; ) {
            String k = (String) p[0];
            if (k.equals("age")) {
                Perf.record("ui.age", (now - (Long) p[1]) / 1000L); // M2
            } else if (k.startsWith("apply:")) {
                Perf.since(k, "apply.e2e"); // M1 offline, from the click (or the hook's t0) to the screen
                if (p[1] != null) Perf.record("apply.ack.ui", (now - (Long) p[1]) / 1000L);
            } else {
                Perf.since(k, "stop.e2e"); // M5
            }
        }
    }

    /** LoginOrchestrator waits on session changes instead of sleeping. */
    private volatile Runnable loginAllWake = () -> { };

    public void onSessionsChanged(Runnable r) {
        loginAllWake = r;
    }

    private void loginAllWake() {
        loginAllWake.run();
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
