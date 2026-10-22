package hero.manager;

import java.io.File;
import java.util.ArrayList;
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

import javax.swing.SwingUtilities;

import org.microemu.app.Config;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.MultiScreenPanel;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;

/**
 * Watches the emulator slots and logs accounts into them.
 *
 * Everything runs on one thread ("manager-poll"): the 1 s poll and the login/logout requests, so the session table
 * needs no locking. Swing objects (slot list, loadGame, close) are touched through invokeAndWait; the game snapshot
 * (reflection, may block on the slot classloader) is read on the poll thread. Reading state sends nothing to the
 * game server. A failed or dropped login is never retried on its own.
 */
public final class SlotController implements LoginTarget {
    public interface Listener {
        /** Called on the Swing thread after every poll and every session change. */
        void onUpdate(List<SlotInfo> slots, Map<String, AccountSession> sessions);
    }

    /** pickSlot result: no empty slot, open one more tab. */
    static final int NEW_TAB = -1;
    static final int MAX_SLOTS = 10;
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

        Raw(int id, SlotInfo.Emu emu, ClassLoader loader) {
            this.id = id;
            this.emu = emu;
            this.loader = loader;
        }
    }

    /** Mutable session, poll thread only. */
    private static final class Session {
        final Account account;
        final int attempt;
        AccountSession.State state = AccountSession.State.LOADING;
        int slotId;
        long deadline;
        long postedAt;
        int postedSeq;
        String dialogAtPost = "";
        boolean downloadRequested;
        int lastPercent = -1;
        int missing;
        String charName = "";
        String map = "";
        String error = "";

        Session(Account account, int attempt) {
            this.account = account;
            this.attempt = attempt;
        }

        AccountSession view() {
            return new AccountSession(state, slotId, charName, map, error, attempt);
        }
    }

    private final MultiScreenPanel screens;
    private final String launchJar;
    private final Map<Integer, GameLink> links = new HashMap<>();
    private final Map<Integer, SlotInfo> lastLogged = new HashMap<>();
    private final Map<Integer, ClassLoader> loaders = new HashMap<>();
    private final Map<String, Session> sessions = new LinkedHashMap<>();
    private final Map<String, Integer> attempts = new ConcurrentHashMap<>();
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

    @Override
    public void login(Account a) {
        worker.execute(() -> safely(() -> doLogin(a)));
    }

    /** Closes the account's slot and forgets the session. */
    public void logout(String accountId) {
        worker.execute(() -> safely(() -> doLogout(accountId)));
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
        Session old = sessions.get(a.id);
        if (old != null && (old.state.busy() || old.state == AccountSession.State.IN_GAME)) {
            ManagerLog.warn(a.label + ": đang chạy, bỏ qua.");
            return;
        }
        if (old != null && old.slotId > 0) {
            closeSlot(old.slotId); // retry after FAILED/DISCONNECTED: start from a fresh slot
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
        Session s = sessions.remove(accountId);
        if (s == null) {
            return;
        }
        if (s.slotId > 0) {
            closeSlot(s.slotId);
        }
        ManagerLog.info(s.account.label + ": thoát" + (s.slotId > 0 ? ", trả slot " + s.slotId : "") + ".");
        publish();
    }

    private void closeSlot(int slotId) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            EmulatorSlotPanel p = screens.getSlot(slotId);
            if (p != null) {
                p.destroyCurrentMidlet();
                p.setState(EmulatorSlotPanel.State.EMPTY);
            }
        });
        wipeLoginData(slotId);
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
                raws.add(new Raw(p.getSlotId(), SlotInfo.Emu.valueOf(p.getCurrentState().name()), p.slotClassLoader));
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
            }
            SlotInfo info = new SlotInfo(r.id, r.emu, snap);
            if (!info.equals(lastLogged.get(r.id))) {
                System.out.println("[manager] " + info.summary()); // stdout only: too chatty for the window
                lastLogged.put(r.id, info);
            }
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
        publish();
    }

    private void advance(Session s, SlotInfo slot) throws Exception {
        long now = System.currentTimeMillis();
        AccountSession.State st = s.state;
        if (s.slotId > 0 && (slot == null || slot.emu == SlotInfo.Emu.EMPTY)) {
            // closed by hand (the slot's × button) or the tab was removed
            sessions.remove(s.account.id);
            wipeLoginData(s.slotId);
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
                    sendLogin(s, slot, now);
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
                    ManagerLog.ok(s.account.label + ": vào game" + (slot.map.isEmpty() ? "" : ", " + slot.map) + ".");
                } else if (slot.seq > s.postedSeq && !slot.error.isEmpty()) {
                    fail(s, slot.error);
                } else if (!slot.dialog.isEmpty() && !slot.dialog.equals(s.dialogAtPost)
                    && now - s.postedAt > DIALOG_GRACE_MS) {
                    fail(s, "Game báo: " + slot.dialog);
                } else if (now > s.deadline) {
                    fail(s, "Quá " + LOGIN_TIMEOUT_MS / 1000 + " s chưa vào game.");
                }
                break;
            case IN_GAME:
                if (slot.screen == SlotInfo.Screen.IN_GAME && slot.connected) {
                    s.missing = 0;
                    s.charName = slot.charName;
                    s.map = slot.map;
                } else if (++s.missing >= MISSING_POLLS) {
                    s.state = AccountSession.State.DISCONNECTED;
                    ManagerLog.warn(s.account.label + ": mất kết nối (slot " + s.slotId + "). Không tự đăng nhập lại.");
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

    private void sendLogin(Session s, SlotInfo slot, long now) {
        if (!slot.servers.contains(s.account.server)) {
            fail(s, "Server \"" + s.account.server + "\" không có trong danh sách server của game.");
            return;
        }
        if (!link(s.slotId).post(loaders.get(s.slotId), "login", s.account.username, s.account.password,
            s.account.server)) {
            fail(s, "Game trong slot " + s.slotId + " không có ManagerHook.");
            return;
        }
        s.state = AccountSession.State.LOGGING_IN;
        s.postedAt = now;
        s.postedSeq = slot.seq;
        s.dialogAtPost = slot.dialog;
        s.deadline = now + LOGIN_TIMEOUT_MS;
        ManagerLog.info(s.account.label + ": gửi đăng nhập vào " + s.account.server + ".");
    }

    private void fail(Session s, String why) {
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
