package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;

import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.Settings;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.link.ApplyTracker;
import dev.taipt.manager.mod.ModProfile;
import dev.taipt.manager.mod.ModStatus;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.LoginOrchestrator;
import dev.taipt.manager.slot.SlotController;
import dev.taipt.manager.slot.SlotInfo;
import dev.taipt.manager.store.Backup;
import dev.taipt.manager.store.ManagerStore;
import dev.taipt.manager.ui.events.EventLog;
import dev.taipt.manager.ui.events.EventsPanel;
import dev.taipt.manager.ui.fleet.FleetPanel;
import dev.taipt.manager.ui.fleet.FleetRow;
import dev.taipt.manager.ui.shell.AppShell;
import dev.taipt.manager.ui.shell.Command;
import dev.taipt.manager.ui.shell.CommandPalette;
import dev.taipt.manager.ui.shell.CommandRegistry;
import dev.taipt.manager.ui.shell.KeyHelp;
import dev.taipt.manager.ui.shell.NavState;
import dev.taipt.manager.ui.shell.Shortcuts;

/** The Control Manager window: account table, slot list, log. Swing thread only. */
public final class ManagerWindow extends JFrame {

    private final ManagerStore store;
    private final Path storeDir;
    private final SlotController slots;
    private final LoginOrchestrator loginAll;
    /** Replaced, never mutated: also read by the poll thread through the mod values provider. */
    private volatile List<Account> accounts = new ArrayList<>();
    private volatile List<ModProfile> profiles = new ArrayList<>();
    private ModGroupsPanel groupsPanel;
    private FleetPanel fleet;
    private DetailDrawer drawer;
    private SettingsPanel settingsPage;
    private dev.taipt.manager.ui.stats.StatsPanel statsPage;
    private dev.taipt.manager.ui.shell.Toasts toasts;
    /** Last Tổng quan rows by account id, for the drawer. */
    private final Map<String, FleetRow> fleetRows = new java.util.HashMap<>();
    private Settings settings = Settings.DEFAULT;
    private final Set<String> checked = new LinkedHashSet<>();
    private Map<String, AccountSession> sessions = Collections.emptyMap();
    private List<SlotInfo> slotInfos = Collections.emptyList();

    private final AccountModel model = new AccountModel();
    private final EmptyTable table = new EmptyTable(model, "Chưa có tài khoản nào.\nBấm \"Thêm\" (" + shortcutName("N") + ") hoặc Cài đặt → Dữ liệu → Nhập cấu hình.");
    private final TableRowSorter<AccountModel> sorter = new TableRowSorter<>(model);
    private final SlotModel slotModel = new SlotModel();
    private final EventLog events = new EventLog();
    private final EventsPanel eventsPage = new EventsPanel(events, false);
    private final EventsPanel accountEvents = new EventsPanel(events, true);
    /** Warnings and errors logged while Nhật ký was not in view (the rail's badge). */
    private int unread;
    private List<Account> eventAccounts;
    /** What the top bar shows now, to leave it alone when nothing changed. */
    private String topShown = "";
    private String stopShown = "";
    private final JTextField search = new JTextField(14);
    private final JButton loginAllButton = new JButton("Đăng nhập tất cả");
    private final JButton stopButton = new JButton("Dừng hàng đợi");
    private final JLabel accountsTitle = new JLabel("Tài khoản");
    private javax.swing.table.TableColumn usernameColumn;
    private final dev.taipt.manager.ui.accounts.BulkBar bulk = new dev.taipt.manager.ui.accounts.BulkBar(this::clearChosen);
    /** Last rendered row per table, to fire updates for changed rows only (selection and edits stay). */
    private final List<String> accountRows = new ArrayList<>();
    private final List<String> slotRows = new ArrayList<>();
    /** Tổng quan first (3.1); the section left open last time, or Nhóm mod for an older manager that was on that tab. */
    private final NavState nav = new NavState(Theme.recall("page", "groups".equals(Theme.recall("tab", "")) ? NavState.GROUPS
        : NavState.OVERVIEW));
    private final AppShell shell = new AppShell(nav);
    private final CommandRegistry commands = new CommandRegistry();
    private final CommandPalette palette = new CommandPalette(getRootPane(), commands);
    private final KeyHelp keyHelp = new KeyHelp(getRootPane(), commands);
    private final dev.taipt.manager.ui.shell.FirstRunWizard wizard = new dev.taipt.manager.ui.shell.FirstRunWizard(
        getRootPane(), new dev.taipt.manager.ui.shell.FirstRunWizard.Host() {
            public void addAccount() { ManagerWindow.this.addAccount(); }

            public int accountCount() { return accounts.size(); }

            public void addGroup() {
                nav.select(NavState.GROUPS);
                groupsPanel.addGroupFromCommand();
            }

            public void loginFirst() {
                if (!accounts.isEmpty()) loginOne(accounts.get(0));
            }

            public void tileWindows() { ManagerWindow.this.tileWindows(); }
        });

    public ManagerWindow(ManagerStore store, Path storeDir, SlotController slots, LoginOrchestrator loginAll) {
        super("TaiPT.DEV Control Manager");
        this.store = store;
        this.storeDir = storeDir;
        this.slots = slots;
        this.loginAll = loginAll;
        setIconImages(org.microemu.app.Main.iconImages());
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                // Nhóm mod laid out and painted off screen in small pieces once the window is up, not on the first switch
                javax.swing.Timer t = new javax.swing.Timer(1500, ev -> groupsPanel.prewarm());
                t.setRepeats(false);
                t.start();
            }

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                Thread t = new Thread(() -> {
                    slots.flushStats(); // the open statistics minutes join the queue first
                    writer.flush(2000);
                }, "manager-io-flush"); // pending writes now, not on the EDT
                t.setDaemon(true);
                t.start();
            }
        });

        try {
            accounts = new ArrayList<>(store.loadAccounts());
            settings = store.loadSettings();
            profiles = new ArrayList<>(store.loadProfiles());
        } catch (IOException | RuntimeException e) {
            error("Không đọc được dữ liệu tài khoản trong " + storeDir + ": " + e);
        }
        slots.setGameJar(settings.gameJar);
        slots.setDialing(settings.dialMs, settings.keyWaitMs, settings.maxDialing);
        slots.stats().configure(settings.statsOn, settings.statsDays);
        slots.setMaxSlots(settings.maxSlots);
        slots.setModValues(this::modValuesFor);
        slots.onSaveToGroup((id, own) -> SwingUtilities.invokeLater(() -> saveOwnToGroup(id, own)));

        buildUi();
        model.fireTableDataChanged(); // the sorter was built before the accounts were loaded
        ManagerLog.addListener((time, level, account, text) -> SwingUtilities.invokeLater(() -> {
            events.append(time, level, account != null ? account.id : "", account != null ? account.label : "", text);
            if ((level == ManagerLog.Level.WARN || level == ManagerLog.Level.ERROR) && !NavState.EVENTS.equals(nav.page())) {
                shell.rail.setBadge(NavState.EVENTS, ++unread);
            }
        }));
        nav.addListener(() -> {
            if (NavState.EVENTS.equals(nav.page()) && unread > 0) {
                unread = 0;
                shell.rail.setBadge(NavState.EVENTS, 0);
            }
        });
        slots.addListener((s, sess) -> { // on the Swing thread, batched by the controller's UiPump
            slotInfos = s;
            sessions = sess;
            refresh();
        });
        slots.onSessionsChanged(loginAll::sessionsChanged);
        slots.onSlotFocus(this::selectFromEmulator);
        applyViewPrefs();
        loginAll.addListener(o -> SwingUtilities.invokeLater(this::refresh));
        ManagerLog.info("Mở Control Manager. Đọc " + accounts.size() + " tài khoản.");
        refresh();
        if (accounts.isEmpty() && !dev.taipt.manager.perf.PerfRun.active()) {
            SwingUtilities.invokeLater(this::startWizard); // first run (control-manager.md 3.6): no account yet
        }
    }

    private void buildUi() {
        groupsPanel = new ModGroupsPanel(new GroupsHost());
        buildCommands();
        JComponent accountsPage = accountsPage();
        JTable slotTable = new EmptyTable(slotModel, "Chưa có slot nào");
        slotTable.setRowHeight(Theme.px(26));
        slotTable.setDefaultRenderer(Object.class, new SlotRenderer());
        slotTable.getColumnModel().getColumn(0).setMaxWidth(40);

        shell.addPage(NavState.OVERVIEW, overviewPage(slotTable));
        drawer = new DetailDrawer(slots, new DrawerHost());
        shell.setDrawer(drawer);
        nav.addListener(this::syncDrawer);
        shell.addPage(NavState.ACCOUNTS, accountsPage);
        shell.addPage(NavState.GROUPS, groupsPanel);
        shell.addPage(NavState.EVENTS, eventsPage);
        drawer.addTab("Nhật ký", Icons.LOG, accountEvents);
        statsPage = new dev.taipt.manager.ui.stats.StatsPanel(new StatsHost(), slots.stats().zone());
        shell.addPage(NavState.STATS, statsPage);
        settingsPage = new SettingsPanel(new SettingsHost());
        shell.addPage(NavState.SETTINGS, settingsPage);
        nav.addListener(() -> Theme.remember("page", nav.page()));
        nav.addListener(this::refresh); // a section shown again catches up on what it skipped while hidden

        shell.top.palette.addActionListener(e -> palette.open(""));
        shell.top.stop.addActionListener(e -> stopOrResume());
        shell.top.stop.setToolTipText("Dừng mod của mọi tài khoản (chuột phải: dừng cả hàng \"Đăng nhập tất cả\")");
        shell.top.stop.addMouseListener(new MouseAdapter() { // the button's menu (7.2): stop the login queue too
            @Override
            public void mousePressed(MouseEvent e) {
                stopMenu(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                stopMenu(e);
            }
        });
        shell.top.theme.addActionListener(e -> toggleTheme());
        shell.top.privacy.addActionListener(e -> setPrivacy(shell.top.privacy.isSelected()));
        shell.top.keys.addActionListener(e -> keyHelp.display());
        shell.status.queueStop.addActionListener(e -> loginAll.stop());
        Shortcuts.bind(getRootPane(), commands);
        toasts = new dev.taipt.manager.ui.shell.Toasts(getRootPane());
        getContentPane().add(shell, BorderLayout.CENTER);
        // the type scale grows with Cỡ chữ (flatlaf.uiScale): the window too, within the screen
        java.awt.Rectangle screen = java.awt.GraphicsEnvironment.isHeadless() ? new java.awt.Rectangle(0, 0, 4000, 4000)
            : java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setSize(Math.min(Theme.px(1320), screen.width), Math.min(Theme.px(800), screen.height));
        setMinimumSize(new Dimension(Math.min(Theme.px(960), screen.width), Math.min(Theme.px(600), screen.height)));
        boundsRestored = dev.taipt.manager.ui.shell.WindowBounds.restoreAndTrack(this, Theme.recall("win.bounds", ""),
            "1".equals(Theme.recall("win.max", "0")), Theme::remember);
        new javax.swing.Timer(5000, e -> heap()).start(); // heap only: everything else follows the data
        heap();
    }

    private boolean boundsRestored;

    /** The window was put back where it was last time (ui.properties): the launcher does not centre it then. */
    public boolean boundsRestored() {
        return boundsRestored;
    }

    /** The emulator clicked a slot: its account's row and card are selected, the drawer follows if open. */
    private void selectFromEmulator(int slotId) {
        String id = slots.accountOfSlot(slotId);
        if (id == null) return;
        for (int i = 0; i < accounts.size(); i++) {
            if (!accounts.get(i).id.equals(id)) continue;
            int v = table.convertRowIndexToView(i);
            if (v >= 0 && !(table.getSelectedRowCount() == 1 && table.getSelectedRow() == v)) {
                table.setRowSelectionInterval(v, v);
                table.scrollRectToVisible(table.getCellRect(v, 0, true));
            }
        }
        if (fleet != null) fleet.select(id);
        nav.follow(id);
    }

    private String linkBand = "";
    private final dev.taipt.manager.ui.accounts.SlotReload reload = new dev.taipt.manager.ui.accounts.SlotReload();

    /** "Nạp lại slot": every account on a broken slot is logged out, then in again once idle (refresh drains it). */
    private void reloadBrokenSlots() {
        List<Account> list = new ArrayList<>();
        StringBuilder names = new StringBuilder();
        for (Integer slot : slots.brokenLinks().keySet()) {
            Account a = account(slots.accountOfSlot(slot));
            if (a == null) continue;
            list.add(a);
            names.append(names.length() > 0 ? ", " : "").append("slot ").append(slot).append(" (").append(Privacy.label(a)).append(')');
        }
        if (list.isEmpty()) {
            toasts.show("Slot liên kết hỏng không thuộc tài khoản nào của manager: đóng nó trong emulator.", true);
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Nạp lại " + names + ": thoát rồi đăng nhập lại?", "Nạp lại slot",
            JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }
        List<String> ids = new ArrayList<>();
        for (Account a : list) {
            ids.add(a.id);
            logoutOne(a, false);
        }
        reload.start(ids, System.currentTimeMillis());
        refresh();
    }

    /** Accounts of "Nạp lại slot" whose session is idle again: logged in now. */
    private void reloadDue() {
        for (String id : reload.due(id -> account(id) == null || session(account(id)).state == AccountSession.State.IDLE,
            System.currentTimeMillis())) {
            Account a = account(id);
            if (a != null) loginOne(a);
        }
    }
    private String apiBand = "";

    /** The link bands (control-manager.md 3.7): red for a broken link, amber for a game.jar with the old hook. */
    private void linkBands() {
        Map<Integer, String> broken = slots.brokenLinks();
        StringBuilder t = new StringBuilder();
        StringBuilder detail = new StringBuilder();
        for (Map.Entry<Integer, String> e : broken.entrySet()) {
            t.append(t.length() > 0 ? ", " : "").append(e.getKey());
            detail.append("slot ").append(e.getKey()).append(": ").append(e.getValue()).append('\n');
        }
        String text = t.length() == 0 ? "" : "Không gửi được tới slot " + t + " (liên kết hỏng): mod không áp, không dừng được ở đó."
            + " \"Nạp lại slot\" thoát rồi đăng nhập lại tài khoản.";
        if (!text.equals(linkBand)) {
            linkBand = text;
            if (text.isEmpty()) {
                shell.banners.hide("link");
            } else {
                String copy = detail.toString();
                int first = broken.keySet().iterator().next();
                shell.banners.show("link", dev.taipt.manager.ui.shell.Banners.Kind.ERROR, text,
                    "Nạp lại slot", (Runnable) this::reloadBrokenSlots,
                    "Sao chép chi tiết lỗi", (Runnable) () -> java.awt.Toolkit.getDefaultToolkit().getSystemClipboard()
                        .setContents(new java.awt.datatransfer.StringSelection(copy), null),
                    "Mở slot", (Runnable) () -> slots.view().requestFocus(first, true));
            }
        }
        List<Integer> old = slots.oldApiSlots();
        String a = old.isEmpty() ? "" : "Game bản cũ ở slot " + old.toString().replaceAll("[\\[\\]]", "")
            + ": cập nhật chậm hơn (1 lần/giây) và Dừng tất cả chỉ tới được khi vào game.";
        if (!a.equals(apiBand)) {
            apiBand = a;
            if (a.isEmpty()) {
                shell.banners.hide("api1");
            } else {
                shell.banners.show("api1", dev.taipt.manager.ui.shell.Banners.Kind.WARN, a, "Hướng dẫn cập nhật",
                    (Runnable) () -> toasts.show("Dùng game.jar đi cùng manager.jar trong cùng bản phát hành (HUONG-DAN.md mục 1)."));
            }
        }
    }

    /** Settings → Hiển thị that live in ui.properties: privacy, emulator "mịn", reduced motion, density. */
    private void applyViewPrefs() {
        boolean p = "1".equals(Theme.recall("privacy", "0"));
        Privacy.setOn(p);
        shell.top.privacy.setSelected(p);
        slots.setPrivacy(p);
        slots.view().setDisplay("1".equals(Theme.recall("emu.smooth", "0")));
        slots.view().setMotion(!"1".equals(Theme.recall("motion.reduced", "0")));
        int extra = "roomy".equals(Theme.recall("density", "compact")) ? 8 : 0; // Thoáng: 8 px more per row
        table.setRowHeight(Theme.px(28 + extra));
        if (fleet != null) fleet.setRowExtra(extra);
        eventsPage.setRowExtra(extra);
    }

    void setPrivacy(boolean on) {
        Privacy.setOn(on);
        Theme.remember("privacy", on ? "1" : "0");
        shell.top.privacy.setSelected(on);
        slots.setPrivacy(on);
        model.fireTableDataChanged();
        refresh();
        if (statsPage != null) statsPage.accountsChanged();
        if (toasts != null) toasts.show(on ? "Chế độ riêng tư: đã che tên" : "Đã tắt chế độ riêng tư");
    }

    /** "Xếp cạnh nhau": the manager on the left half of its screen, the emulator on the right (control-manager.md 3.9). */
    private void tileWindows() {
        java.awt.Window emu = javax.swing.SwingUtilities.getWindowAncestor((java.awt.Component) slots.view());
        java.awt.GraphicsConfiguration gc = getGraphicsConfiguration();
        java.awt.Rectangle b = gc.getBounds();
        java.awt.Insets in = java.awt.Toolkit.getDefaultToolkit().getScreenInsets(gc);
        java.awt.Rectangle r = new java.awt.Rectangle(b.x + in.left, b.y + in.top, b.width - in.left - in.right,
            b.height - in.top - in.bottom);
        int half = r.width / 2;
        setExtendedState(NORMAL);
        setBounds(r.x, r.y, Math.max(getMinimumSize().width, half), r.height);
        if (emu instanceof java.awt.Frame) {
            ((java.awt.Frame) emu).setExtendedState(java.awt.Frame.NORMAL);
            emu.setBounds(r.x + half, r.y, r.width - half, r.height);
            emu.toFront();
        }
        toFront();
    }

    private void toggleTheme() {
        Theme.setDark(!Theme.dark());
        shell.top.syncTheme();
        if (groupsPanel != null) groupsPanel.restyle();
        refresh();
    }

    /** Heap in use / max on the status bar (no GC is forced: it would stop every slot). */
    private void heap() {
        Runtime rt = Runtime.getRuntime();
        long mb = 1024L * 1024L;
        shell.status.heap.setText("Heap " + (rt.totalMemory() - rt.freeMemory()) / mb + " MB / "
            + String.format(java.util.Locale.ROOT, "%.1f GB", rt.maxMemory() / (1024.0 * mb)).replace('.', ','));
    }

    // ---- commands (palette, shortcuts, buttons) --------------------------------------------------------------------

    private void buildCommands() {
        String go = "Đi tới";
        String cmd = "Lệnh";
        for (int i = 0; i < NavState.PAGES.size(); i++) {
            String page = NavState.PAGES.get(i);
            commands.add(new Command("nav." + page, NavState.TITLES.get(i), go, "mục trang", Shortcuts.menu(KeyEvent.VK_1 + i),
                () -> nav.select(page), null));
        }
        commands.add(new Command("palette", "Bảng lệnh", cmd, "tìm lệnh", Shortcuts.menu(KeyEvent.VK_K),
            () -> palette.open(""), () -> !palette.showing()));
        commands.add(new Command("keys", "Bảng phím tắt", cmd, "phím tắt", Shortcuts.menu(KeyEvent.VK_SLASH),
            keyHelp::display, null));
        commands.add(new Command("stop", "Dừng tất cả / Tiếp tục", cmd, "khẩn cấp dừng mod tiếp tục",
            Shortcuts.menuShift(KeyEvent.VK_PERIOD), this::stopOrResume, null));
        commands.add(new Command("stop.queue", "Dừng tất cả và dừng hàng đăng nhập", cmd, "khan cap dung mod hang doi dang nhap",
            null, this::stopAllAndQueue, () -> !slots.anyStopped() || loginAll.running()));
        commands.add(new Command("drawer.close", "Đóng ngăn chi tiết", cmd, "", KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
            nav::closeDrawer, nav::drawerVisible));
        commands.add(new Command("find", "Tìm trong mục đang mở", cmd, "tìm kiếm lọc", Shortcuts.menu(KeyEvent.VK_F),
            this::findInPage, null));
        commands.add(new Command("new", "Thêm tài khoản / thêm nhóm", cmd, "tạo mới", Shortcuts.menu(KeyEvent.VK_N),
            () -> {
                if (NavState.GROUPS.equals(nav.page())) groupsPanel.addGroupFromCommand();
                else addAccount();
            }, null));
        commands.add(new Command("account.add", "Thêm tài khoản", cmd, "tạo", null, this::addAccount, null));
        commands.add(new Command("account.view", "Chi tiết tài khoản đang chọn", cmd, "chi tiet su phu de hanh trang",
            null, () -> withSelected(this::quickView), () -> selectedAccount() != null));
        commands.add(new Command("account.edit", "Sửa tài khoản đang chọn", cmd, "", null,
            () -> withSelected(this::editAccount), () -> selectedAccount() != null && chosenAccounts().size() == 1));
        commands.add(new Command("account.delete", "Xoá tài khoản đang chọn", cmd, "", null,
            () -> withSelected(this::deleteAccount), () -> selectedAccount() != null && chosenAccounts().size() == 1));
        commands.add(new Command("login.all", "Đăng nhập tất cả (hoặc đã chọn)", cmd, "dang nhap", null,
            this::confirmLoginAll, () -> !loginAll.running()));
        commands.add(new Command("login.chosen", "Đăng nhập tài khoản đang chọn", cmd, "", Shortcuts.menu(KeyEvent.VK_L),
            this::loginChosen, null));
        commands.add(new Command("queue.stop", "Dừng hàng đợi đăng nhập", cmd, "huy", null, loginAll::stop, loginAll::running));
        commands.add(new Command("logout.chosen", "Thoát tài khoản đã chọn", cmd, "dong slot", null,
            this::logoutCheckedAccounts, null));
        commands.add(new Command("assign", "Gán nhóm mod cho tài khoản đã chọn…", cmd, "", null, this::assignGroup, null));
        commands.add(new Command("apply.chosen", "Áp mod cho tài khoản đã chọn", cmd, "ap dung", null,
            this::applyModsToChosen, null));
        commands.add(new Command("goto.chosen", "Đi tới map… (tài khoản đã chọn)", cmd, "di chuyen", null,
            this::gotoMapChosen, null));
        commands.add(new Command("act.capsule", "Dùng capsule", cmd, "bay", null,
            () -> actChosen("capsule", "", "dùng capsule"), null));
        commands.add(new Command("act.earring", "Dùng bông tai Porata", cmd, "hop the", null,
            () -> actChosen("earring", "", "dùng bông tai"), null));
        commands.add(new Command("act.zone", "Đổi khu…", cmd, "khu", null, this::zoneChosen, null));
        commands.add(new Command("act.uppoint", "Cộng tiềm năng…", cmd, "tiem nang", null, this::upPointChosen, null));
        commands.add(new Command("act.uppoint.stop", "Dừng cộng tiềm năng", cmd, "", null,
            () -> actChosen("uppoint", "-1", "dừng cộng tiềm năng"), null));
        commands.add(new Command("act.useitem", "Dùng item nhiều lần…", cmd, "su dung so luong", null, this::useItemChosen,
            null));
        commands.add(new Command("act.crackball", "Quay vòng quay ngọc rồng…", cmd, "vong quay", null,
            this::crackBallChosen, null));
        commands.add(new Command("act.move", "Đi bộ tới toạ độ…", cmd, "toa do", null, this::moveChosen, null));
        commands.add(new Command("act.focus", "Tới mục tiêu đang chọn trong game", cmd, "", null,
            () -> actChosen("focus", "", "tới mục tiêu đang chọn"), null));
        commands.add(new Command("act.position", "Xem toạ độ", cmd, "vi tri", null, this::showPositions, null));
        commands.add(new Command("act.diag", "Chẩn đoán màn hình (ghi vào Nhật ký)", cmd, "chan doan loi man hinh debug", null,
            () -> actChosen("diag", "", "chẩn đoán màn hình"), null));
        commands.add(new Command("export", "Xuất cấu hình…", cmd, "sao luu backup", null, this::exportConfig, null));
        commands.add(new Command("import", "Nhập cấu hình…", cmd, "khoi phuc restore", null, this::importConfig, null));
        commands.add(new Command("theme", "Đổi giao diện sáng / tối", cmd, "dark light theme", null, this::toggleTheme, null));
        commands.add(new Command("wizard", "Hướng dẫn bắt đầu", cmd, "lan dau onboarding huong dan them tai khoan", null,
            this::startWizard, null));
        commands.add(new Command("privacy", "Chế độ riêng tư (che tên)", cmd, "an ten rieng tu privacy chia se man hinh", null,
            () -> setPrivacy(!Privacy.on()), null));
        commands.add(new Command("slot.open", "Mở slot của tài khoản đang chọn", cmd, "emulator dua len truoc focus", null,
            () -> withSelected(a -> slots.focusSlot(a.id, true)), () -> selectedAccount() != null));
        commands.add(new Command("window.tile", "Xếp cạnh nhau (manager và emulator)", cmd, "chia doi man hinh cua so",
            null, this::tileWindows, null));
        commands.add(new Command("groups.save", "Lưu nhóm mod", cmd, "", Shortcuts.menu(KeyEvent.VK_S),
            () -> groupsPanel.saveFromCommand(false), () -> NavState.GROUPS.equals(nav.page())));
        commands.add(new Command("groups.undo", "Hoàn tác (nhóm mod)", cmd, "undo", Shortcuts.menu(KeyEvent.VK_Z),
            () -> groupsPanel.undoFromCommand(false), () -> NavState.GROUPS.equals(nav.page())));
        commands.add(new Command("groups.redo", "Làm lại (nhóm mod)", cmd, "redo", Shortcuts.menuShift(KeyEvent.VK_Z),
            () -> groupsPanel.undoFromCommand(true), () -> NavState.GROUPS.equals(nav.page())));
        commands.add(new Command("groups.apply", "Lưu và áp dụng nhóm mod", cmd, "", Shortcuts.menu(KeyEvent.VK_ENTER),
            () -> groupsPanel.saveFromCommand(true), () -> NavState.GROUPS.equals(nav.page())));
        for (String sec : SettingsPanel.SECTIONS) {
            commands.add(new Command("settings." + sec, "Cài đặt: " + sec, "Cài đặt", settingsWords(sec), null, () -> {
                nav.select(NavState.SETTINGS);
                settingsPage.showSection(sec);
            }, null));
        }
        commands.add(new Command("settings.jvm", "Heap và JVM", "Cài đặt", "bo nho slot xmx hieu nang", null, () -> {
            nav.select(NavState.SETTINGS);
            settingsPage.showSection("Hiệu năng");
        }, null));
        commands.add(new Command("settings.icons", "Nhập thư mục icon…", "Cài đặt", "kho icon du lieu", null, () -> {
            nav.select(NavState.SETTINGS);
            settingsPage.showSection("Dữ liệu");
        }, null));
        commands.addProvider(this::dynamicCommands);
    }

    private static String settingsWords(String section) {
        switch (section) {
            case "Chung": return "file game jar so slot";
            case "Đăng nhập": return "gian cach ip loi";
            case "Server đông": return "goi lai key dial";
            case "Hiển thị": return "sang toi theme cot";
            case "Dữ liệu": return "thu muc icon sao luu xuat nhap";
            default: return "heap jvm bo nho";
        }
    }

    /** Accounts, groups and feature cards as they are now: asked on each palette search. */
    private List<Command> dynamicCommands() {
        List<Command> out = new ArrayList<>();
        for (Account a : accounts) {
            out.add(new Command("acc.login." + a.id, "Đăng nhập " + Privacy.label(a), "Tài khoản", a.server, null,
                () -> loginOne(a), () -> session(a).state == AccountSession.State.IDLE
                || session(a).state == AccountSession.State.FAILED));
            out.add(new Command("acc.logout." + a.id, "Thoát " + Privacy.label(a), "Tài khoản", a.server, null,
                () -> logoutOne(a, true), () -> session(a).state != AccountSession.State.IDLE));
            out.add(new Command("acc.view." + a.id, "Chi tiết " + Privacy.label(a), "Tài khoản", "chi tiet su phu de hanh trang",
                null, () -> quickView(a), null));
            out.add(new Command("acc.edit." + a.id, "Sửa " + Privacy.label(a), "Tài khoản", a.server, null, () -> editAccount(a), null));
            out.add(new Command("acc.log." + a.id, "Nhật ký của " + Privacy.label(a), "Tài khoản", "su kien log", null, () -> {
                nav.select(NavState.EVENTS);
                eventsPage.showAccount(a.id);
            }, null));
        }
        for (ModProfile p : profiles) {
            out.add(new Command("grp.open." + p.id, "Mở nhóm " + p.name, "Nhóm mod", "", null, () -> {
                nav.select(NavState.GROUPS);
                groupsPanel.reload(p.id);
            }, null));
            out.add(new Command("grp.apply." + p.id, "Áp mod cho nhóm " + p.name, "Nhóm mod", "ap dung", null,
                () -> applyGroup(p), null));
        }
        for (dev.taipt.manager.mod.ModCatalog.Component c : dev.taipt.manager.mod.ModCatalog.components()) {
            out.add(new Command("feat." + c.id, c.title, "Tính năng", c.category + " " + c.description, null, () -> {
                nav.select(NavState.GROUPS);
                groupsPanel.showFeature(c.title);
            }, null));
        }
        return out;
    }

    private void findInPage() {
        switch (nav.page()) {
            case NavState.ACCOUNTS:
                search.requestFocusInWindow();
                search.selectAll();
                break;
            case NavState.GROUPS:
                groupsPanel.focusSearch();
                break;
            case NavState.EVENTS:
                eventsPage.focusSearch();
                break;
            default:
                palette.open("");
        }
    }

    private void loginChosen() {
        List<Account> chosen = chosenAccounts();
        if (chosen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn tài khoản trước.");
            return;
        }
        for (Account a : chosen) loginOne(a);
    }

    /** "Áp mod cho nhóm X" of the palette: the group's members in game get the saved group now. */
    private void applyGroup(ModProfile p) {
        List<String> ids = new ArrayList<>();
        for (Account a : accounts) {
            if (a.profileId.equals(p.id) && session(a).state == AccountSession.State.IN_GAME) ids.add(a.id);
        }
        if (ids.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nhóm " + p.name + " không có tài khoản nào đang trong game.");
            return;
        }
        slots.applyMods(ids);
    }

    /**
     * Tài khoản (docs/design/control-manager.md 3.2): three tools (Thêm, Đăng nhập tất cả, Dừng hàng), the table, and
     * the bulk bar for the chosen rows; every other action is in the bulk bar, the right-click menu and the palette.
     */
    private JComponent accountsPage() {
        JButton add = new JButton("Thêm", Icons.icon(Icons.ADD, 16));
        add.setToolTipText("Thêm tài khoản (" + shortcutName("N") + ")");
        add.addActionListener(e -> addAccount());
        loginAllButton.addActionListener(e -> confirmLoginAll());
        loginAllButton.setIcon(Icons.icon(Icons.PLAY_ALL, 16, Theme.onAccent()));
        Theme.primary(loginAllButton);
        stopButton.addActionListener(e -> loginAll.stop());
        stopButton.setIcon(Icons.icon(Icons.STOP, 16));
        Theme.search(search, "Tìm tài khoản, server, nhóm… (" + shortcutName("F") + ")");
        search.setColumns(24);
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });
        accountsTitle.setFont(accountsTitle.getFont().deriveFont(Font.BOLD, Theme.pt(18f)));
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S3, 0));
        left.add(accountsTitle);
        left.add(search);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S2, 0));
        right.add(add);
        right.add(loginAllButton);
        right.add(stopButton);
        JPanel head = new JPanel(new BorderLayout());
        head.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S1, Theme.S2, Theme.S3));
        head.add(left, BorderLayout.WEST);
        head.add(right, BorderLayout.EAST);

        table.setRowSorter(sorter);
        table.setRowHeight(Theme.px(28));
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        table.setDefaultRenderer(Object.class, new StatusRenderer());
        int[] widths = {30, 130, 110, 100, 110, 160, 130, 70, 80, 240};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        table.getColumnModel().getColumn(0).setMaxWidth(36);
        usernameColumn = table.getColumnModel().getColumn(2);
        showUsername("1".equals(Theme.recall("col.username", "0")));
        table.getTableHeader().addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                headerMenu(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                headerMenu(e);
            }
        });
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.columnAtPoint(e.getPoint()) != 0) {
                    withSelected(ManagerWindow.this::editAccount);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                popup(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                popup(e);
            }
        });
        key(table, javax.swing.JComponent.WHEN_FOCUSED, KeyEvent.VK_ENTER, 0, () -> withSelected(this::editAccount));
        key(table, javax.swing.JComponent.WHEN_FOCUSED, KeyEvent.VK_DELETE, 0, () -> withSelected(this::deleteAccount));
        key(table, javax.swing.JComponent.WHEN_FOCUSED, KeyEvent.VK_BACK_SPACE, 0, () -> withSelected(this::deleteAccount));
        table.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            Account a = selectedAccount();
            if (a != null) nav.follow(a.id);
            if (a != null) slots.focusSlot(a.id, false); // its slot active in the emulator (control-manager.md 3.9)
            bulk.update(chosenAccounts().size());
        });

        bulk.add(commands.get("login.chosen"), "Đăng nhập", Icons.LOGIN);
        bulk.add(commands.get("logout.chosen"), "Thoát", Icons.LOGOUT);
        bulk.addGap();
        bulk.add(commands.get("assign"), "Gán nhóm…", Icons.GROUP);
        bulk.add(commands.get("apply.chosen"), "Áp mod", Icons.APPLY);
        bulk.add(commands.get("goto.chosen"), "Đi tới map…", Icons.MAP);
        JButton actions = Theme.tool(new JButton("Thao tác ▾", Icons.icon(Icons.BOLT, 14)));
        actions.setToolTipText("Capsule, bông tai, đổi khu, cộng tiềm năng, đi tới toạ độ, xem toạ độ");
        actions.addActionListener(e -> actionsMenu(actions));
        bulk.add(actions);
        bulk.addGap();
        bulk.add(commands.get("account.view"), "Chi tiết", Icons.EYE);
        bulk.add(commands.get("account.edit"), "Sửa", Icons.EDIT);
        bulk.add(commands.get("account.delete"), "Xoá", Icons.DELETE);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(Theme.lines(1, 0, 0, 0));
        JPanel page = new JPanel(new BorderLayout());
        page.add(head, BorderLayout.NORTH);
        page.add(tableScroll, BorderLayout.CENTER);
        page.add(bulk, BorderLayout.SOUTH);
        return page;
    }

    /** Tổng quan: the fleet, and the emulator's slots (also those not opened by the manager) folded under it. */
    private JComponent overviewPage(JTable slotTable) {
        fleet = new FleetPanel(new FleetPanel.Host() {
            public void open(String id) {
                nav.openDrawer(id);
            }

            public JPopupMenu menu(String id) {
                Account a = account(id);
                return a != null ? accountMenu(a) : null;
            }

            public void addAccount() {
                if (accounts.isEmpty()) startWizard(); // the empty Tổng quan's button opens the first-run steps
                else ManagerWindow.this.addAccount();
            }

            public void loginAll() {
                confirmLoginAll();
            }
        });
        startCard.setVisible(false);
        fleet.setStartCard(startCard);
        JScrollPane slotScroll = new JScrollPane(slotTable);
        slotScroll.setPreferredSize(new Dimension(400, 150));
        slotScroll.setBorder(Theme.lines(1, 0, 0, 0));
        slotScroll.setVisible("1".equals(Theme.recall("overview.slots", "0")));
        javax.swing.JToggleButton toggle = Theme.tool(new javax.swing.JToggleButton("Slot emulator",
            Icons.icon(Icons.SLOT, 14), slotScroll.isVisible()));
        toggle.setToolTipText("Mọi slot của emulator, cả slot không do manager mở, và màn hình đang ở");
        JPanel slotsSection = new JPanel(new BorderLayout());
        toggle.addActionListener(e -> {
            slotScroll.setVisible(toggle.isSelected());
            Theme.remember("overview.slots", toggle.isSelected() ? "1" : "0");
            slotsSection.revalidate();
        });
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S2, 2));
        bar.setBorder(Theme.lines(1, 0, 0, 0));
        bar.add(toggle);
        slotsSection.add(bar, BorderLayout.NORTH);
        slotsSection.add(slotScroll, BorderLayout.CENTER);
        JPanel page = new JPanel(new BorderLayout());
        page.add(fleet, BorderLayout.CENTER);
        page.add(slotsSection, BorderLayout.SOUTH);
        return page;
    }

    private boolean[] perfStart;
    private final dev.taipt.manager.ui.fleet.StartCard startCard = new dev.taipt.manager.ui.fleet.StartCard(this::startStep,
        () -> {
            Theme.remember("start.done", "1");
            updateStartCard();
        });

    /** The first-run steps; the "Bắt đầu" card follows them from then on (3.6: an existing user never gets it). */
    private void startWizard() {
        Theme.remember("start.shown", "1");
        wizard.start();
        updateStartCard();
    }

    private void startStep(int step) {
        if (step == 0) {
            if (accounts.isEmpty()) startWizard();
            else addAccount();
        } else if (step == 1) {
            nav.select(NavState.GROUPS);
        } else {
            confirmLoginAll();
        }
    }

    /**
     * The "Bắt đầu" card (3.6), shown once the first-run steps were opened: an account, an account in a mod group, an
     * account in game once (remembered: a logout does not untick it). All three done or the card closed: hidden for good.
     */
    private void updateStartCard() {
        if (perfStart != null) { // screenshots: a card half done, whatever the fake accounts did
            startCard.update(perfStart);
            startCard.setVisible(true);
            return;
        }
        if ("1".equals(Theme.recall("start.done", "0")) || !"1".equals(Theme.recall("start.shown", "0"))) {
            if (startCard.isVisible()) startCard.setVisible(false);
            return;
        }
        boolean grouped = false;
        boolean inGame = "1".equals(Theme.recall("start.ingame", "0"));
        for (Account a : accounts) {
            if (!groupName(a.profileId).equals("—")) grouped = true;
            if (session(a).state == AccountSession.State.IN_GAME) inGame = true;
        }
        if (inGame) Theme.remember("start.ingame", "1");
        boolean[] done = {!accounts.isEmpty(), grouped, inGame};
        if (done[0] && done[1] && done[2]) {
            Theme.remember("start.done", "1");
            startCard.setVisible(false);
            return;
        }
        startCard.update(done);
        if (!startCard.isVisible()) startCard.setVisible(true);
    }

    private Account account(String id) {
        for (Account a : accounts) {
            if (a.id.equals(id)) return a;
        }
        return null;
    }

    /** Right-click menu of one account on Tổng quan. */
    private JPopupMenu accountMenu(Account a) {
        JPopupMenu m = new JPopupMenu();
        add(m, "Đăng nhập", () -> loginOne(a));
        add(m, "Thoát", () -> logoutOne(a, true));
        m.addSeparator();
        add(m, "Chi tiết", () -> nav.openDrawer(a.id));
        add(m, "Mở slot trong emulator", () -> slots.focusSlot(a.id, true));
        add(m, "Áp mod", () -> applyModsTo(Collections.singletonList(a)));
        add(m, "Đi tới map…", () -> gotoMapFor(Collections.singletonList(a)));
        add(m, "Sửa", () -> editAccount(a));
        return m;
    }

    private void updateFleet() {
        if (fleet == null) return;
        List<String> queued = new ArrayList<>(loginAll.queued());
        List<FleetRow> rows = new ArrayList<>();
        List<String> groups = new ArrayList<>();
        fleetRows.clear();
        for (Account a : accounts) {
            AccountSession s = session(a);
            SlotInfo info = null;
            if (s.slotId > 0) {
                for (SlotInfo i : slotInfos) {
                    if (i.slotId == s.slotId) info = i;
                }
            }
            String g = groupName(a.profileId);
            if (!g.equals("—") && !groups.contains(g)) groups.add(g);
            FleetRow r = FleetRow.of(a, s, info, g.equals("—") ? "" : g, queued.indexOf(a.id) + 1, slots.applyState(a.id),
                slots.stopped(a.id));
            rows.add(r);
            fleetRows.put(a.id, r);
        }
        fleet.update(rows, groups);
        if (drawer != null && !drawer.accountId().isEmpty()) drawer.update(fleetRows.get(drawer.accountId()));
    }

    /** The drawer follows NavState: shown account, the highlighted card and row. */
    private void syncDrawer() {
        String id = nav.drawerAccount();
        Account a = account(id);
        if (a == null) {
            if (!id.isEmpty()) nav.closeDrawer();
            fleet.select("");
            return;
        }
        drawer.show(a, fleetRows.get(id));
        slots.focusSlot(id, false);
        accountEvents.setAccount(id);
        fleet.select(id);
    }

    private final class DrawerHost implements DetailDrawer.Host {
        public void login(String id) {
            Account a = account(id);
            if (a != null) loginOne(a);
        }

        public void logout(String id) {
            Account a = account(id);
            if (a != null) logoutOne(a, true);
        }

        public void apply(String id) {
            Account a = account(id);
            if (a != null) applyModsTo(Collections.singletonList(a));
        }

        public void edit(String id) {
            Account a = account(id);
            if (a != null) editAccount(a);
        }

        public void gotoMap(String id) {
            Account a = account(id);
            if (a != null) gotoMapFor(Collections.singletonList(a));
        }

        public void close() {
            nav.closeDrawer();
        }
    }

    /** "Tài khoản" (the login name) is hidden unless asked for from the header's menu (3.2). */
    private void showUsername(boolean on) {
        javax.swing.table.TableColumnModel cm = table.getColumnModel();
        boolean shown = false;
        for (int i = 0; i < cm.getColumnCount(); i++) shown |= cm.getColumn(i) == usernameColumn;
        if (on && !shown) {
            cm.addColumn(usernameColumn);
            cm.moveColumn(cm.getColumnCount() - 1, 2);
        } else if (!on && shown) {
            cm.removeColumn(usernameColumn);
        }
        Theme.remember("col.username", on ? "1" : "0");
    }

    private void headerMenu(MouseEvent e) {
        if (!e.isPopupTrigger()) return;
        JPopupMenu m = new JPopupMenu();
        javax.swing.JCheckBoxMenuItem user = new javax.swing.JCheckBoxMenuItem("Hiện cột Tài khoản (tên đăng nhập)",
            "1".equals(Theme.recall("col.username", "0")));
        user.addActionListener(ev -> showUsername(user.isSelected()));
        m.add(user);
        m.show(table.getTableHeader(), e.getX(), e.getY());
    }

    /** The row with the selection's lead, or null. */
    private Account selectedAccount() {
        int row = table.getSelectedRow();
        return row < 0 ? null : accounts.get(table.convertRowIndexToModel(row));
    }

    private static void key(JComponent c, int when, int code, int mods, Runnable action) {
        String name = "key-" + code + "-" + mods;
        c.getInputMap(when).put(javax.swing.KeyStroke.getKeyStroke(code, mods), name);
        c.getActionMap().put(name, new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                action.run();
            }
        });
    }

    private static String shortcutName(String key) {
        return (System.getProperty("os.name", "").toLowerCase().contains("mac") ? "⌘" : "Ctrl+") + key;
    }

    // ---- actions ------------------------------------------------------------------------------------------------

    private void addAccount() {
        Account a = new AccountDialog(this, null, accounts, slots.knownServers()).showDialog();
        if (a != null) {
            List<Account> next = new ArrayList<>(accounts);
            next.add(a);
            if (saveAccounts(next)) {
                ManagerLog.info("Thêm tài khoản " + a.label + ".");
            }
        }
    }

    private void editAccount(Account old) {
        Account a = new AccountDialog(this, old, accounts, slots.knownServers()).showDialog();
        if (a != null) {
            List<Account> next = new ArrayList<>(accounts);
            next.set(next.indexOf(old), a);
            if (saveAccounts(next)) {
                ManagerLog.info("Sửa tài khoản " + a.label + "."
                    + (session(a).state == AccountSession.State.IDLE ? "" : " Áp dụng từ lần đăng nhập sau."));
            }
        }
    }

    private void deleteAccount(Account a) {
        AccountSession s = session(a);
        if (s.state.busy() || s.state == AccountSession.State.IN_GAME || loginAll.queued().contains(a.id)) {
            JOptionPane.showMessageDialog(this, "Thoát tài khoản trước khi xoá.", "Xoá tài khoản",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this,
            "Xoá \"" + Privacy.label(a) + "\" khỏi danh sách quản lý?\nNhân vật trong game không bị ảnh hưởng.", "Xoá tài khoản",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
        if (ok == JOptionPane.OK_OPTION) {
            List<Account> next = new ArrayList<>(accounts);
            next.remove(a);
            if (saveAccounts(next)) {
                checked.remove(a.id);
                if (s.slotId > 0) {
                    slots.logout(a.id); // a FAILED session still holds its slot
                } else {
                    if (s.state == AccountSession.State.WAITING) {
                        slots.logout(a.id); // or it would log in again on its own
                    }
                    store.deleteAccountData(a.id);
                }
                ManagerLog.info("Xoá tài khoản " + a.label + " khỏi danh sách.");
            }
        }
    }

    private void loginOne(Account a) {
        AccountSession s = session(a);
        if (s.state.busy() || s.state == AccountSession.State.IN_GAME || loginAll.queued().contains(a.id)) {
            return;
        }
        slots.login(a);
    }

    private void logoutOne(Account a, boolean confirm) {
        AccountSession s = session(a);
        if (s.state == AccountSession.State.IDLE) {
            return;
        }
        if (confirm && JOptionPane.showConfirmDialog(this, "Thoát " + Privacy.label(a) + " và đóng slot " + s.slotId + "?",
            "Thoát", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }
        slots.logout(a.id);
    }

    private void logoutCheckedAccounts() {
        List<Account> list = new ArrayList<>();
        for (Account a : chosenAccounts()) {
            if (session(a).state != AccountSession.State.IDLE) {
                list.add(a);
            }
        }
        if (list.isEmpty() || JOptionPane.showConfirmDialog(this, "Thoát " + list.size() + " tài khoản và đóng slot?",
            "Thoát", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }
        for (Account a : list) {
            logoutOne(a, false);
        }
    }

    private void confirmLoginAll() {
        List<Account> base = new ArrayList<>();
        for (Account a : accounts) {
            if (checked.isEmpty() || checked.contains(a.id)) {
                base.add(a);
            }
        }
        List<Account> todo = new ArrayList<>();
        int sharedIp = 0;
        for (Account a : accounts) {
            AccountSession s = session(a);
            if (a.proxyId.isEmpty() && (s.state == AccountSession.State.IN_GAME || s.state.busy())) {
                sharedIp++;
            }
        }
        StringBuilder names = new StringBuilder();
        for (Account a : base) {
            AccountSession s = session(a);
            if (s.state == AccountSession.State.IN_GAME || s.state.busy()) {
                continue;
            }
            todo.add(a);
            if (a.proxyId.isEmpty()) {
                sharedIp++;
            }
            names.append(todo.size()).append(". ").append(Privacy.label(a)).append(" · ").append(a.server).append(" · ")
                .append(a.proxyId.isEmpty() ? "IP máy" : "proxy " + proxyName(a.proxyId)).append('\n');
        }
        if (todo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có tài khoản nào cần đăng nhập.");
            return;
        }

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JTextArea list = new JTextArea(names.toString().trim());
        list.setEditable(false);
        list.setOpaque(false);
        JSpinner gap = new JSpinner(new SpinnerNumberModel(settings.loginGapMs, 3000, 600000, 500));
        JCheckBox stop = new JCheckBox("Dừng khi một tài khoản lỗi", settings.stopOnError);
        JPanel gapRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        gapRow.add(new JLabel("Giãn cách giữa hai tài khoản (ms): "));
        gapRow.add(gap);
        for (JComponent c : new JComponent[] {list, (JComponent) Box.createVerticalStrut(10), gapRow, stop}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
            p.add(c);
        }
        if (sharedIp > settings.ipWarnLimit) {
            JLabel warn = new JLabel("<html><b>" + sharedIp + " tài khoản sẽ dùng chung IP máy</b> (ngưỡng cảnh báo: "
                + settings.ipWarnLimit + "). Server chính thức có giới hạn tài khoản theo IP nhưng không công bố con số.</html>");
            warn.setForeground(Theme.waitColor());
            warn.setAlignmentX(Component.LEFT_ALIGNMENT);
            warn.setPreferredSize(new Dimension(420, 50));
            p.add(Box.createVerticalStrut(8));
            p.add(warn);
        }
        JLabel note = new JLabel("<html>Đăng nhập lần lượt từng tài khoản. Tài khoản lỗi không được thử lại tự động.</html>");
        note.setForeground(Theme.muted());
        note.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(Box.createVerticalStrut(8));
        p.add(note);

        int ok = JOptionPane.showConfirmDialog(this, p, "Đăng nhập " + todo.size() + " tài khoản",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (ok != JOptionPane.OK_OPTION) {
            return;
        }
        Settings next = settings.withLogin((Integer) gap.getValue(), stop.isSelected());
        saveSettings(next);
        loginAll.start(todo, (long) next.loginGapMs, next.stopOnError);
    }

    /** Cài đặt saved: the controller takes the new values at once. */
    private boolean applySettings(Settings s) {
        if (!saveSettings(s)) return false;
        slots.setGameJar(s.gameJar);
        slots.setDialing(s.dialMs, s.keyWaitMs, s.maxDialing);
        slots.stats().configure(s.statsOn, s.statsDays);
        slots.setMaxSlots(s.maxSlots);
        ManagerLog.info("Lưu cài đặt.");
        refresh();
        return true;
    }

    /** Thống kê (docs/design/stats-dashboard.md): the figures come from the recorder's files, read off the EDT. */
    private final class StatsHost implements dev.taipt.manager.ui.stats.StatsPanel.Host {
        public dev.taipt.manager.stats.StatsService stats() { return slots.stats(); }

        public List<Account> accounts() { return accounts; }

        public List<ModProfile> profiles() { return profiles; }

        public boolean recording() { return settings.statsOn; }

        public void openSettings() {
            nav.select(NavState.SETTINGS);
            settingsPage.showSection("Thống kê");
        }

        public void saved(String message) { toasts.show(message); }
    }

    private final class SettingsHost implements SettingsPanel.Host {
        public Settings settings() { return settings; }

        public void setPrivacy(boolean on) { ManagerWindow.this.setPrivacy(on); }

        public void viewPrefsChanged() { applyViewPrefs(); }

        public boolean save(Settings next) { return applySettings(next); }

        public String effectiveGameJar() { return slots.effectiveGameJar(); }

        public Path storeDir() { return storeDir; }

        public int gameSlots() { return ManagerWindow.this.gameSlots(); }

        public void exportConfig() { ManagerWindow.this.exportConfig(); }

        public void importConfig() { ManagerWindow.this.importConfig(); }

        public void setDark(boolean dark) {
            if (Theme.dark() != dark) toggleTheme();
        }

        public boolean usernameShown() { return "1".equals(Theme.recall("col.username", "0")); }

        public void showUsername(boolean on) { ManagerWindow.this.showUsername(on); }

        public void saved(String message) { toasts.show(message); }
    }

    /** Slots with a game loaded, for the heap-per-slot figure of the JVM guide. */
    private int gameSlots() {
        int n = 0;
        for (SlotInfo s : slotInfos) {
            if (s.emu != SlotInfo.Emu.EMPTY) n++;
        }
        return n;
    }

    // ---- config file (store/Backup) -----------------------------------------------------------------------------

    private void exportConfig() {
        JCheckBox withPasswords = new JCheckBox("Kèm mật khẩu tài khoản và proxy", true);
        JLabel warn = new JLabel("<html>File chứa mật khẩu ở dạng chữ thường nếu tích ô trên. Không gửi file cho người"
            + " khác, không đưa lên mạng.<br>Bỏ tích thì nhập ở máy khác phải gõ lại mật khẩu.</html>");
        warn.setForeground(Theme.waitColor());
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.add(withPasswords, BorderLayout.NORTH);
        p.add(warn, BorderLayout.CENTER);
        if (JOptionPane.showConfirmDialog(this, p, "Xuất cấu hình", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
        fc.setSelectedFile(new java.io.File(System.getProperty("user.home"), "taiptdev-manager-"
            + new java.text.SimpleDateFormat("yyyyMMdd").format(new java.util.Date()) + ".json"));
        if (fc.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        Path f = fc.getSelectedFile().toPath();
        if (java.nio.file.Files.exists(f) && JOptionPane.showConfirmDialog(this, f.getFileName() + " đã có. Ghi đè?",
            "Xuất cấu hình", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }
        writer.flush(2000); // the export reads the files: pending saves first
        try {
            String json = Backup.export(store, storeDir, proxies(), withPasswords.isSelected());
            java.nio.file.Files.deleteIfExists(f);
            try {
                java.nio.file.Files.createFile(f, java.nio.file.attribute.PosixFilePermissions.asFileAttribute(
                    java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")));
            } catch (UnsupportedOperationException e) {
                java.nio.file.Files.createFile(f);
            }
            java.nio.file.Files.write(f, json.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            ManagerLog.info("Xuất cấu hình ra " + f + (withPasswords.isSelected() ? " (có mật khẩu)." : " (không mật khẩu)."));
            toasts.show("Đã xuất cấu hình: " + f.getFileName());
        } catch (IOException | RuntimeException e) {
            error("Không xuất được cấu hình: " + e);
        }
    }

    private void importConfig() {
        boolean busy = loginAll.running();
        for (SlotInfo si : slotInfos) {
            if (si.emu != SlotInfo.Emu.EMPTY) busy = true;
        }
        for (AccountSession se : sessions.values()) {
            if (se.state == AccountSession.State.WAITING) busy = true;
        }
        if (busy) {
            JOptionPane.showMessageDialog(this, "Thoát mọi tài khoản và đóng mọi slot trước khi nhập cấu hình.",
                "Nhập cấu hình", JOptionPane.WARNING_MESSAGE);
            return;
        }
        javax.swing.JFileChooser fc = new javax.swing.JFileChooser(System.getProperty("user.home"));
        fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Cấu hình Control Manager (.json)", "json"));
        if (fc.showOpenDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        Path f = fc.getSelectedFile().toPath();
        Backup.Contents c;
        try {
            c = Backup.parse(new String(java.nio.file.Files.readAllBytes(f), java.nio.charset.StandardCharsets.UTF_8));
        } catch (IOException | RuntimeException e) {
            error("Không đọc được " + f.getFileName() + ": " + e.getMessage());
            return;
        }
        String msg = "Thay toàn bộ cấu hình hiện tại bằng file " + f.getFileName() + ":\n- " + c.accounts.size()
            + " tài khoản, " + c.profiles.size() + " nhóm mod, " + c.proxies.size() + " proxy, " + c.files.size()
            + " file cài đặt khác\n" + (c.passwords ? "" : "- File không có mật khẩu: tài khoản trùng id giữ mật khẩu"
            + " hiện tại, còn lại phải nhập lại\n")
            + importSpends(c)
            + "\nCấu hình hiện tại được chép vào thư mục backup trước khi thay.";
        if (JOptionPane.showConfirmDialog(this, msg, "Nhập cấu hình", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.WARNING_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        writer.flush(2000); // no pending save may land on top of the imported files
        try {
            Path saved = Backup.restore(c, store, storeDir, proxies());
            ProxyManager.getInstance().setProxies(new ArrayList<>(c.proxies));
            org.microemu.app.Config.saveProxies();
            accounts = new ArrayList<>(store.loadAccounts());
            profiles = new ArrayList<>(store.loadProfiles());
            settings = store.loadSettings();
            if (settingsPage != null) settingsPage.load();
            slots.setGameJar(settings.gameJar);
            slots.setDialing(settings.dialMs, settings.keyWaitMs, settings.maxDialing);
            slots.stats().configure(settings.statsOn, settings.statsDays);
            slots.setMaxSlots(settings.maxSlots);
        slots.setMaxSlots(settings.maxSlots);
            dev.taipt.manager.mod.SkillNames.init(storeDir);
            dev.taipt.manager.store.MapNames.init(storeDir);
            dev.taipt.manager.store.MobNames.init(storeDir);
            checked.clear();
            model.fireTableDataChanged();
            groupsPanel.discardAndReload();
            refresh();
            ManagerLog.info("Nhập cấu hình từ " + f + ": " + accounts.size() + " tài khoản, " + profiles.size()
                + " nhóm mod." + (saved != null ? " Cấu hình cũ chép ở " + saved + "." : ""));
        } catch (IOException | RuntimeException e) {
            error("Không nhập được cấu hình: " + e);
        }
    }

    /** Import is a path that can turn spending keys on (3.3): the groups of the file that spend, in the same box. */
    private String importSpends(Backup.Contents c) {
        StringBuilder b = new StringBuilder();
        for (ModProfile p : c.profiles) {
            ModProfile now = null;
            for (ModProfile q : profiles) {
                if (q.id.equals(p.id)) now = q;
            }
            List<String> on = dev.taipt.manager.ui.groups.SpendCheck.turnedOn(now != null ? now.values
                : Collections.<String, String>emptyMap(), p.values);
            if (!on.isEmpty()) b.append("- Nhóm ").append(p.name).append(" bật tiêu tài nguyên: ").append(String.join(", ", on))
                .append('\n');
        }
        return b.length() == 0 ? "" : "\nTiêu ngọc / tài nguyên (có giới hạn mỗi phiên, ghi nhật ký):\n" + b;
    }

    @SuppressWarnings("unchecked")
    private static List<ProxyInfo> proxies() {
        return new ArrayList<>((List<ProxyInfo>) ProxyManager.getInstance().getProxies());
    }

    private void popup(MouseEvent e) {
        if (!e.isPopupTrigger()) {
            return;
        }
        int row = table.rowAtPoint(e.getPoint());
        if (row < 0) {
            return;
        }
        if (!table.isRowSelected(row)) table.setRowSelectionInterval(row, row);
        Account a = accounts.get(table.convertRowIndexToModel(row));
        JPopupMenu m = new JPopupMenu();
        add(m, "Đăng nhập", () -> loginOne(a));
        add(m, "Thoát", () -> logoutOne(a, true));
        m.addSeparator();
        add(m, "Chi tiết (sư phụ, đệ tử, hành trang, lịch sử nhặt)", () -> quickView(a));
        add(m, "Mở slot trong emulator", () -> slots.focusSlot(a.id, true));
        add(m, "Sửa", () -> editAccount(a));
        add(m, "Xoá", () -> deleteAccount(a));
        m.addSeparator();
        int n = chosenAccounts().size();
        String of = n > 1 ? " (" + n + " tài khoản)" : "";
        add(m, "Gán nhóm mod…" + of, this::assignGroup);
        add(m, "Áp mod" + of, this::applyModsToChosen);
        add(m, "Đi tới map…" + of, this::gotoMapChosen);
        javax.swing.JMenu act = new javax.swing.JMenu("Thao tác" + of);
        for (String id : new String[] {"act.capsule", "act.earring", "act.zone", "act.uppoint", "act.uppoint.stop",
            "act.useitem", "act.crackball", "act.move", "act.focus", "act.position", "act.diag"}) {
            Command c = commands.get(id);
            JMenuItem i = new JMenuItem(c.title);
            i.addActionListener(ev -> c.run());
            act.add(i);
        }
        m.add(act);
        m.show(table, e.getX(), e.getY());
    }

    private static void add(JPopupMenu m, String text, Runnable r) {
        JMenuItem i = new JMenuItem(text);
        i.addActionListener(e -> r.run());
        m.add(i);
    }

    // ---- mod groups ---------------------------------------------------------------------------------------------

    /** Values of the account's mod group, for SlotController (poll thread). */
    private Map<String, String> modValuesFor(String accountId) {
        for (Account a : accounts) {
            if (a.id.equals(accountId)) {
                for (ModProfile p : profiles) {
                    // the group's values, then this account's own values changed in game (MOD DP 250 per account)
                    if (p.id.equals(a.profileId)) return dev.taipt.manager.store.Overrides.merge(p.values, slots.overrides().of(a.id));
                }
            }
        }
        return Collections.emptyMap();
    }

    /** Checked accounts, or the selected one when nothing is checked. */
    private List<Account> chosenAccounts() {
        List<Account> list = new ArrayList<>();
        for (Account a : accounts) {
            if (checked.contains(a.id)) list.add(a);
        }
        if (list.isEmpty()) {
            for (int row : table.getSelectedRows()) list.add(accounts.get(table.convertRowIndexToModel(row)));
        }
        return list;
    }

    private void clearChosen() {
        checked.clear();
        table.clearSelection();
        refresh();
    }

    private void assignGroup() {
        List<Account> chosen = chosenAccounts();
        if (chosen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tích hoặc chọn tài khoản trước.");
            return;
        }
        List<Object> options = new ArrayList<>(profiles);
        options.add("(không nhóm)");
        Object pick = JOptionPane.showInputDialog(this, "Gán " + chosen.size() + " tài khoản vào nhóm mod:", "Gán nhóm mod",
            JOptionPane.PLAIN_MESSAGE, null, options.toArray(), options.get(0));
        if (pick == null) return;
        String id = pick instanceof ModProfile ? ((ModProfile) pick).id : "";
        List<String> joining = new ArrayList<>();
        for (Account a : chosen) {
            if (!a.profileId.equals(id)) joining.add(Privacy.label(a));
        }
        if (pick instanceof ModProfile && !dev.taipt.manager.ui.groups.ConfirmSheet.ask(this, "Gán nhóm " + pick,
            dev.taipt.manager.ui.groups.SpendCheck.assign(((ModProfile) pick).values, joining))) {
            return;
        }
        List<Account> next = new ArrayList<>(accounts);
        List<String> ids = new ArrayList<>();
        for (Account a : chosen) {
            next.set(next.indexOf(a), a.withProfile(id));
            ids.add(a.id);
        }
        if (saveAccounts(next)) {
            ManagerLog.info("Gán " + chosen.size() + " tài khoản vào " + (id.isEmpty() ? "không nhóm" : "nhóm " + pick) + ".");
            slots.applyMods(ids); // those in game get the new group now
            groupsPanel.reload(null);
        }
    }

    /** Walk the chosen accounts that are in game to a map (by id, as in the game's map list). */
    private void gotoMapChosen() {
        gotoMapFor(chosenAccounts());
    }

    private void gotoMapFor(List<Account> chosen) {
        List<String> ids = new ArrayList<>();
        for (Account a : chosen) {
            if (session(a).state == AccountSession.State.IN_GAME) ids.add(a.id);
        }
        if (ids.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn tài khoản đang trong game trước.");
            return;
        }
        int mapId = new MapPickerDialog(this, "Đi tới map", "Đi").showDialog();
        if (mapId < 0) return;
        slots.gotoMap(ids, mapId);
    }

    /** One-shot player actions (what the mod's in-game buttons did) for the chosen accounts that are in game. */
    private void actionsMenu(JButton anchor) {
        JPopupMenu m = new JPopupMenu();
        for (String id : new String[] {"act.capsule", "act.earring", "act.zone", "act.uppoint", "act.uppoint.stop", "",
            "act.useitem", "act.crackball", "", "act.move", "act.focus", "act.position", "", "act.diag"}) {
            if (id.isEmpty()) {
                m.addSeparator();
                continue;
            }
            Command c = commands.get(id);
            add(m, c.title, c::run);
        }
        m.show(anchor, 0, anchor.getHeight());
    }

    private void zoneChosen() {
        String z = JOptionPane.showInputDialog(this, "Đổi sang khu số:", "Đổi khu", JOptionPane.PLAIN_MESSAGE);
        if (z != null && z.trim().matches("\\d{1,2}")) actChosen("zone", z.trim(), "đổi sang khu " + z.trim());
    }

    private void upPointChosen() {
        String[] stats = {"HP", "KI", "Sức đánh", "Giáp"};
        Object pick = JOptionPane.showInputDialog(this, "Cộng toàn bộ tiềm năng vào (không hoàn lại được):",
            "Cộng tiềm năng", JOptionPane.WARNING_MESSAGE, null, stats, stats[0]);
        for (int i = 0; i < stats.length; i++) {
            if (stats[i].equals(pick)) actChosen("uppoint", String.valueOf(i), "cộng tiềm năng vào " + stats[i]);
        }
    }

    /** MOD DP 250's "Sử Dụng Theo Số Lượng / Nâng Cao": item id, how many, delay (ms, at least 100). */
    private void useItemChosen() {
        String v = JOptionPane.showInputDialog(this, "ID item, số lượng, delay ms (tối thiểu 100), ví dụ 380, 10, 1000."
            + "\nSố lượng 0 = ngừng auto item đó:", "Dùng item nhiều lần", JOptionPane.PLAIN_MESSAGE);
        String arg = useItemArg(v);
        if (arg != null) actChosen("useitem", arg, "dùng item " + arg);
    }

    /** "id, n[, ms]" from the dialog to the hook's "id,n[,ms]", or null when malformed. */
    static String useItemArg(String v) {
        if (v == null || !v.trim().matches("\\d{1,5}\\s*[ ,]\\s*\\d{1,7}(\\s*[ ,]\\s*\\d{1,7})?")) return null;
        return String.join(",", v.trim().split("\\s*[ ,]\\s*"));
    }

    /** MOD DP 250's "Auto" of the Vòng quay ngọc rồng screen: N turns while the screen is open. */
    private void crackBallChosen() {
        String v = JOptionPane.showInputDialog(this, "Nhập số lượt quay (mở màn vòng quay trong game trước; 0 = dừng):",
            "Vòng quay ngọc rồng", JOptionPane.PLAIN_MESSAGE);
        if (v != null && v.trim().matches("\\d{1,6}")) actChosen("crackball", v.trim(), "quay " + v.trim() + " lượt");
    }

    private void moveChosen() {
        String xy = JOptionPane.showInputDialog(this, "Toạ độ x y (xem bằng \"Xem toạ độ\"):", "Đi tới toạ độ",
            JOptionPane.PLAIN_MESSAGE);
        if (xy != null && xy.trim().matches("\\d+[ ,]+\\d+")) {
            String[] p = xy.trim().split("[ ,]+");
            actChosen("move", p[0] + "," + p[1], "đi bộ tới " + p[0] + ", " + p[1]);
        }
    }

    private void showPositions() {
        StringBuilder b = new StringBuilder();
        for (Account a : chosenAccounts()) {
            String p = slots.position(a.id);
            b.append(Privacy.label(a)).append(": ").append(p.isEmpty() ? "không trong game" : p).append('\n');
        }
        JOptionPane.showMessageDialog(this, b.length() == 0 ? "Chọn tài khoản trước." : b.toString(), "Toạ độ",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void actChosen(String action, String arg, String logText) {
        List<String> ids = new ArrayList<>();
        for (Account a : chosenAccounts()) {
            if (session(a).state == AccountSession.State.IN_GAME) ids.add(a.id);
        }
        if (ids.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn tài khoản đang trong game trước.");
            return;
        }
        slots.act(ids, action, arg, logText);
    }

    /**
     * "Lưu cho toàn bộ" from the game (MOD DP 250): the account's own values go into its mod group, the account's own
     * values are dropped, and the group is applied again to its members in game.
     */
    private void saveOwnToGroup(String accountId, Map<String, String> own) {
        Account a = null;
        for (Account x : accounts) if (x.id.equals(accountId)) a = x;
        if (a == null || a.profileId.isEmpty() || own.isEmpty()) return;
        List<ModProfile> next = new ArrayList<>();
        for (ModProfile p : profiles) {
            if (p.id.equals(a.profileId)) {
                Map<String, String> v = new java.util.LinkedHashMap<>(p.values);
                v.putAll(own);
                next.add(new ModProfile(p.id, p.name, v));
            } else {
                next.add(p);
            }
        }
        profiles = next;
        saveProfilesFile();
        try {
            slots.overrides().clear(accountId);
        } catch (java.io.IOException e) {
            ManagerLog.warn(a, "không xoá được cài đặt riêng: " + e);
        }
        List<String> members = new ArrayList<>();
        for (Account x : accounts) {
            if (x.profileId.equals(a.profileId) && session(x).state == AccountSession.State.IN_GAME) members.add(x.id);
        }
        if (!members.isEmpty()) slots.applyMods(members);
        model.fireTableDataChanged();
    }

    private void applyModsToChosen() {
        applyModsTo(chosenAccounts());
    }

    private void applyModsTo(List<Account> chosen) {
        List<String> ids = new ArrayList<>();
        for (Account a : chosen) {
            if (!a.profileId.isEmpty() && session(a).state == AccountSession.State.IN_GAME) ids.add(a.id);
        }
        if (ids.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có tài khoản nào (đã chọn) vừa có nhóm mod vừa đang trong game.");
            return;
        }
        slots.applyMods(ids);
    }

    private final class GroupsHost implements ModGroupsPanel.Host {
        public List<ModProfile> profiles() { return profiles; }

        public List<Account> accounts() { return accounts; }

        public boolean saveProfiles(List<ModProfile> next) {
            List<ModProfile> copy = new ArrayList<>(next);
            profiles = copy;
            writer.submit("profiles", 0, () -> store.saveProfiles(copy), e -> saveFailed("nhóm mod", e,
                () -> saveProfilesFile()));
            model.fireTableDataChanged();
            return true;
        }

        public boolean saveAccounts(List<Account> next) { return ManagerWindow.this.saveAccounts(next); }

        public boolean inGame(String accountId) {
            AccountSession s = sessions.get(accountId);
            return s != null && s.state == AccountSession.State.IN_GAME;
        }

        public int mapOf(String accountId) {
            if (!inGame(accountId)) return -1;
            dev.taipt.manager.slot.SlotInfo i = slots.infoOf(accountId);
            return i != null ? i.mapId : -1;
        }

        public void applyMods(java.util.Collection<String> ids) {
            if (!ids.isEmpty()) slots.applyMods(ids);
        }

        public String applySummary() {
            return slots.applySummary();
        }

        public ManagerStore.Draft loadDraft() {
            try {
                return store.loadDraft();
            } catch (IOException | RuntimeException e) {
                ManagerLog.warn("Không đọc được thay đổi chưa lưu của nhóm mod: " + e);
                return null;
            }
        }

        public void saveDraft(ManagerStore.Draft draft) {
            // 500 ms after the last edit, off the Swing thread; same key as clearDraft so a late draft never follows a save
            writer.submit("draft", 500, () -> store.saveDraft(draft),
                e -> ManagerLog.warn("Không ghi được bản nháp nhóm mod: " + e));
        }

        public void saveVersions(String profileId, Map<String, String> before, Map<String, String> after) {
            long now = System.currentTimeMillis();
            Map<String, String> a = new java.util.LinkedHashMap<>(before);
            Map<String, String> b = new java.util.LinkedHashMap<>(after);
            writer.submit("history." + profileId, 0, () -> {
                store.addVersion(profileId, a, now - 1); // the version replaced, when the history does not have it yet
                store.addVersion(profileId, b, now);
            }, e -> ManagerLog.warn("Không ghi được lịch sử nhóm mod: " + e));
        }

        public void loadVersions(String profileId, java.util.function.Consumer<List<ManagerStore.Version>> done) {
            new javax.swing.SwingWorker<List<ManagerStore.Version>, Void>() {
                @Override
                protected List<ManagerStore.Version> doInBackground() throws Exception {
                    writer.flush(2000); // a save just made is in the list
                    return store.loadVersions(profileId);
                }

                @Override
                protected void done() {
                    try {
                        done.accept(get());
                    } catch (Exception e) {
                        ManagerLog.warn("Không đọc được lịch sử nhóm mod: " + e);
                        done.accept(Collections.<ManagerStore.Version>emptyList());
                    }
                }
            }.execute();
        }

        public void clearDraft() {
            writer.submit("draft", 0, store::clearDraft, e -> ManagerLog.warn("Không xoá được bản nháp nhóm mod: " + e));
        }
    }

    // ---- state --------------------------------------------------------------------------------------------------

    /** Every file goes through manager-io (docs/design/control-manager.md 2.8); the window keeps the new state at once. */
    private final dev.taipt.manager.store.StoreWriter writer = dev.taipt.manager.store.StoreWriter.shared();

    private boolean saveAccounts(List<Account> next) {
        List<Account> copy = new ArrayList<>(next);
        accounts = next;
        writer.submit("accounts", 0, () -> store.saveAccounts(copy), e -> saveFailed("tài khoản", e,
            () -> saveAccounts(accounts)));
        model.fireTableDataChanged();
        refresh();
        return true;
    }

    private boolean saveSettings(Settings next) {
        settings = next;
        writer.submit("settings", 0, () -> store.saveSettings(next), e -> saveFailed("cài đặt", e,
            () -> saveSettings(settings)));
        return true;
    }

    /** manager-io: a save failed; the data in memory is still right, the user is told (Thử lại = save again). */
    /**
     * manager-io: a save failed. The data in memory is still right: a band says so (3.7) with "Thử lại" (the latest
     * state written again) and "Mở thư mục", instead of a blocking dialog.
     */
    private void saveFailed(String what, IOException e, Runnable retry) {
        ManagerLog.error("Không lưu được " + what + ": " + e);
        SwingUtilities.invokeLater(() -> shell.banners.show("save." + what, dev.taipt.manager.ui.shell.Banners.Kind.ERROR,
            "Không lưu được " + what + " vào " + storeDir + ": " + e.getMessage() + ". Dữ liệu trong cửa sổ vẫn đúng.",
            "Thử lại", retry, "Mở thư mục", (Runnable) this::openStoreDir));
    }

    private void saveProfilesFile() {
        List<ModProfile> copy = new ArrayList<>(profiles);
        writer.submit("profiles", 0, () -> store.saveProfiles(copy), e -> saveFailed("nhóm mod", e, this::saveProfilesFile));
    }

    private void openStoreDir() {
        try {
            java.awt.Desktop.getDesktop().open(storeDir.toFile());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Thư mục dữ liệu: " + storeDir);
        }
    }

    private void refresh() {
        long perfT0 = dev.taipt.manager.perf.Perf.start();
        linkBands();
        reloadDue();
        zoneAlerts();
        if (Privacy.on()) {
            java.util.Set<String> names = new java.util.HashSet<>(zoneAlerts.attackers());
            for (SlotInfo i : slotInfos) if (i.charName != null && !i.charName.isEmpty()) names.add(i.charName);
            for (AccountSession x : sessions.values()) if (!x.charName.isEmpty()) names.add(x.charName);
            Privacy.learn(accounts, names);
        }
        if (groupsPanel != null) {
            groupsPanel.refreshMembers();
        }
        int inGame = 0;
        for (Account a : accounts) {
            if (session(a).state == AccountSession.State.IN_GAME) {
                inGame++;
            }
        }
        int used = 0;
        for (SlotInfo s : slotInfos) {
            if (s.emu != SlotInfo.Emu.EMPTY) {
                used++;
            }
        }
        String applied = slots.applySummary();
        String stopped = slots.stopSummary();
        int busy = 0;
        int failed = 0;
        for (Account a : accounts) {
            AccountSession.State st = session(a).state;
            if (st.busy() || st == AccountSession.State.WAITING) busy++;
            if (st == AccountSession.State.FAILED || st == AccountSession.State.DISCONNECTED) failed++;
        }
        shell.status.counts.setText(inGame + "/" + accounts.size() + " trong game · " + busy + " đang đăng nhập · "
            + failed + " lỗi · " + used + "/" + slotInfos.size() + " slot (tối đa " + settings.maxSlots + ")");
        shell.status.counts.setForeground(failed > 0 ? Theme.err() : Theme.text());
        shell.status.result.setText(applied.isEmpty() ? stopped : applied + (stopped.isEmpty() ? "" : " · " + stopped));
        boolean anyStopped = slots.anyStopped();
        String topKey = applied + '\u0001' + Theme.dark();
        if (!topKey.equals(topShown)) { // a style or icon set again re-lays the bar out: only when it changed
            topShown = topKey;
            shell.top.applied.setText(applied);
            shell.top.applied.setForeground(applied.contains("lỗi") || applied.contains("hỏng") ? Theme.err()
                : applied.contains("thiếu") || applied.contains("chờ") || applied.contains("chưa") ? Theme.waitColor()
                : Theme.ok());
            shell.top.applied.setIcon(applied.isEmpty() ? null : Icons.icon(applied.contains("lỗi") ? Icons.CLOSE
                : applied.contains("thiếu") || applied.contains("chưa") ? Icons.WARN : Icons.CHECK, 14,
                shell.top.applied.getForeground()));
        }
        String stopKey = stopped + '\u0001' + anyStopped + '\u0001' + Theme.dark();
        if (!stopKey.equals(stopShown)) { // apart from "Đã áp": an ack must not restyle and repaint the stop button
            stopShown = stopKey;
            JButton stopAllButton = shell.top.stop;
            stopAllButton.setText(anyStopped ? "Tiếp tục" + (stopped.isEmpty() ? "" : " (" + stopped + ")") : "Dừng tất cả");
            Theme.danger(stopAllButton, anyStopped);
            stopAllButton.setIcon(Icons.icon(anyStopped ? Icons.LOGIN : Icons.STOP, 16,
                anyStopped ? Theme.onOk() : Theme.onDanger()));
        }
        boolean running = loginAll.running();
        loginAllButton.setText(checked.isEmpty() ? "Đăng nhập tất cả" : "Đăng nhập đã chọn (" + checked.size() + ")");
        loginAllButton.setEnabled(!running);
        stopButton.setEnabled(running);
        accountsTitle.setText("Tài khoản (" + accounts.size() + ")");
        if (eventAccounts != accounts) {
            eventAccounts = accounts;
            List<EventsPanel.Choice> choices = new ArrayList<>();
            for (Account a : accounts) choices.add(new EventsPanel.Choice(a.id, a.label));
            eventsPage.setAccounts(choices);
        }
        bulk.update(chosenAccounts().size());
        shell.status.queue.setVisible(running);
        if (running) {
            shell.status.queueBar.setMaximum(Math.max(1, loginAll.total()));
            shell.status.queueBar.setValue(loginAll.done());
            String next = loginAll.waitingFor();
            shell.status.queueText.setText("Đăng nhập tất cả: " + loginAll.done() + "/" + loginAll.total() + " xong"
                + (next.isEmpty() ? "" : " · tiếp theo: " + next + " sau " + settings.loginGapMs + " ms"));
        }
        updateStartCard();
        updateFleet();
        int rows = fireChangedRows(model, accountRows) + fireChangedRows(slotModel, slotRows);
        dev.taipt.manager.perf.Perf.record("ui.pump.rows", rows);
        dev.taipt.manager.perf.Perf.end("ui.refresh", perfT0); // probe 7
    }

    private final dev.taipt.manager.ui.events.ZoneAlerts zoneAlerts = new dev.taipt.manager.ui.events.ZoneAlerts();

    /** A player attacked an account and it left the zone, or it left for a boss not in the list: a toast and a log line. */
    private void zoneAlerts() {
        for (Account a : accounts) {
            int slot = session(a).slotId;
            if (slot <= 0) continue;
            for (SlotInfo i : slotInfos) {
                if (i.slotId != slot || i.screen != SlotInfo.Screen.IN_GAME) continue;
                for (dev.taipt.manager.ui.events.ZoneAlerts.Alert z : zoneAlerts.check(a.id, i.zoneInfo, Privacy.on())) {
                    ManagerLog.warn(a, "(slot " + slot + ") " + z.text);
                    if (toasts != null) toasts.show(Privacy.label(a) + ": " + z.text, true);
                }
            }
        }
    }

    /** Fires an update for the rows whose rendered values changed; a changed row count rebuilds. @return rows fired */
    private static int fireChangedRows(javax.swing.table.AbstractTableModel m, List<String> last) {
        int n = m.getRowCount();
        if (n != last.size()) {
            last.clear();
            for (int r = 0; r < n; r++) last.add(rowKey(m, r));
            m.fireTableDataChanged();
            return n;
        }
        int fired = 0;
        for (int r = 0; r < n; r++) {
            String k = rowKey(m, r);
            if (!k.equals(last.get(r))) {
                last.set(r, k);
                m.fireTableRowsUpdated(r, r);
                fired++;
            }
        }
        return fired;
    }

    private static String rowKey(javax.swing.table.TableModel m, int r) {
        StringBuilder b = new StringBuilder();
        for (int c = 0; c < m.getColumnCount(); c++) {
            Object v = m.getValueAt(r, c);
            b.append(v instanceof Object[] ? java.util.Arrays.deepToString((Object[]) v) : String.valueOf(v)).append('\u0001');
        }
        return b.toString();
    }

    /**
     * "Dừng tất cả" at once (no question: stopping is safe and undone with Tiếp tục); "Tiếp tục" goes through the same
     * spend check as "Lưu và áp dụng" before the groups go back in.
     */
    private void stopOrResume() {
        if (!slots.anyStopped()) {
            slots.stopAll(loginAll.queued());
            refresh();
            return;
        }
        List<String> spends = new ArrayList<>();
        List<String> affected = new ArrayList<>();
        for (Account a : accounts) {
            if (!slots.stopped(a.id)) continue;
            List<String> on = dev.taipt.manager.ui.groups.SpendCheck.on(modValuesFor(a.id));
            if (on.isEmpty()) continue;
            affected.add(Privacy.label(a));
            for (String f : on) if (!spends.contains(f)) spends.add(f);
        }
        // the stop turned these keys off in the game: going on turns them on again, the same question as a save
        if (!spends.isEmpty() && !dev.taipt.manager.ui.groups.ConfirmSheet.ask(this, "Tiếp tục",
            dev.taipt.manager.ui.groups.SpendCheck.save(Collections.<String, String>emptyMap(), spendMap(spends),
                affected, Collections.<String>emptyList()))) {
            return;
        }
        slots.resumeAll();
        refresh();
    }

    private void stopMenu(MouseEvent e) {
        if (!e.isPopupTrigger()) return;
        JPopupMenu m = new JPopupMenu();
        Command c = commands.get("stop.queue");
        JMenuItem i = new JMenuItem(c.title);
        i.setEnabled(c.enabled());
        i.addActionListener(ev -> c.run());
        m.add(i);
        m.show(shell.top.stop, e.getX(), e.getY());
    }

    /** "Dừng cả đăng nhập" (open question 5's option): the mods stop as with Dừng tất cả, and the queue stops too. */
    private void stopAllAndQueue() {
        if (!slots.anyStopped()) slots.stopAll(loginAll.queued());
        loginAll.stop();
        refresh();
    }

    /** Every word typed, without diacritics, in the account's label, login, server or group. */
    /** The spending features named, on: what SpendCheck asks about when going on after a stop. */
    private static Map<String, String> spendMap(List<String> labels) {
        Map<String, String> m = new java.util.LinkedHashMap<>();
        for (dev.taipt.manager.mod.ModCatalog.Feature f : dev.taipt.manager.mod.ModCatalog.all()) {
            if (f.tier == dev.taipt.manager.mod.ModCatalog.Tier.SPENDS && labels.contains(f.label)) m.put(f.key, "1");
        }
        return m;
    }

    private void filter() {
        String q = search.getText().trim();
        sorter.setRowFilter(q.isEmpty() ? null : new RowFilter<AccountModel, Integer>() {
            @Override
            public boolean include(Entry<? extends AccountModel, ? extends Integer> e) {
                Account a = accounts.get(e.getIdentifier());
                return dev.taipt.manager.ui.shell.Fold.matches(q, a.label + " " + a.username + " " + a.server + " "
                    + groupName(a.profileId));
            }
        });
    }

    private void quickView(Account a) {
        nav.openDrawer(a.id);
    }

    private void withSelected(java.util.function.Consumer<Account> action) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn một tài khoản trong bảng trước.");
            return;
        }
        action.accept(accounts.get(table.convertRowIndexToModel(row)));
    }

    private AccountSession session(Account a) {
        AccountSession s = sessions.get(a.id);
        return s != null ? s : AccountSession.IDLE;
    }

    private static String proxyName(String id) {
        ProxyInfo p = ProxyManager.getInstance().getProxyById(id);
        return p != null ? p.name : id + " (không còn)";
    }

    private void error(String text) {
        ManagerLog.error(text);
        JOptionPane.showMessageDialog(this, text, "TaiPT.DEV Control Manager", JOptionPane.ERROR_MESSAGE);
    }

    // ---- table models -------------------------------------------------------------------------------------------

    /** Status text and color for one account, including its place in the "log in all" queue. */
    private Object[] status(Account a) {
        AccountSession s = session(a);
        if (loginAll.queued().contains(a.id) && !s.state.busy()) {
            int n = new ArrayList<>(loginAll.queued()).indexOf(a.id) + 1;
            return new Object[] {"Đang chờ", Theme.waitColor(), "thứ " + n + " trong hàng đợi"};
        }
        String detail = "";
        Color c = Theme.muted();
        switch (s.state) {
            case IN_GAME:
                c = Theme.ok();
                detail = Privacy.character(s.charName) + (s.map.isEmpty() ? "" : " · " + s.map) + pingText(s.slotId)
                    + farmText(s.slotId);
                break;
            case FAILED:
            case DISCONNECTED:
                c = Theme.err();
                detail = s.error;
                break;
            case WAITING:
                c = Theme.waitColor();
                detail = s.error;
                break;
            case LOADING:
            case READY:
            case LOGGING_IN:
                c = Theme.busy();
                break;
            default:
                break;
        }
        return new Object[] {s.state.label, c, detail};
    }

    private String groupName(String profileId) {
        for (ModProfile p : profiles) {
            if (p.id.equals(profileId)) return p.name;
        }
        return "—";
    }

    /**
     * Mod column: label, color, (unused), tooltip with the details. The same chip as Tổng quan's (FleetRow): "Đang
     * dừng" after Dừng tất cả, then the apply's own state (Đang áp, Chờ vào game, Lỗi, Liên kết hỏng, Chưa xác nhận),
     * then the hook's report.
     */
    private Object[] modStatus(Account a, AccountSession s) {
        if (slots.stopped(a.id)) {
            return new Object[] {"Đang dừng", Theme.waitColor(), "", "Dừng tất cả: mod của tài khoản này tắt tới khi bấm Tiếp tục"};
        }
        ApplyTracker.State ap = slots.applyState(a.id);
        if (ap == ApplyTracker.State.BROKEN) {
            return new Object[] {"Liên kết hỏng", Theme.err(), "", "Không gửi được tới slot " + s.slotId + ": nạp lại slot"};
        }
        if (ap == ApplyTracker.State.ERROR) return new Object[] {"Lỗi", Theme.err(), "", String.join("\n", s.mod.details)};
        if (ap == ApplyTracker.State.SENDING) return new Object[] {"Đang áp", Theme.busy(), "", ""};
        if (ap == ApplyTracker.State.WAIT_GAME) return new Object[] {"Chờ vào game", Theme.waitColor(), "", ""};
        if (ap == ApplyTracker.State.UNCONFIRMED) {
            return new Object[] {"Chưa xác nhận", Theme.waitColor(), "", "Game chưa báo đã áp sau 3 s"};
        }
        ModStatus m = s.mod;
        Color c = m.state == ModStatus.State.OK ? Theme.ok() : m.state == ModStatus.State.NEED ? Theme.waitColor()
            : m.state == ModStatus.State.CHANGED ? Theme.err() : m.state == ModStatus.State.SELF_OFF ? Theme.busy() : Theme.muted();
        return new Object[] {m.state.label, c, "", String.join("\n", m.details)};
    }

    /** " · Tàn sát v2: 12 quái (240/giờ), 4 lần rơi đồ của mình, 5 nhặt" for an account running the farm engine. */
    /** " · ping 85 ms" from the slot's snapshot, "" while unknown. */
    private String pingText(int slotId) {
        for (SlotInfo i : slotInfos) {
            if (i.slotId == slotId && i.ping >= 0) return " · ping " + i.ping + " ms";
        }
        return "";
    }

    private String farmText(int slotId) {
        for (SlotInfo i : slotInfos) {
            if (i.slotId == slotId && !i.farm.isEmpty()) {
                String st = i.farm.getOrDefault("state", "");
                return " · Tàn sát v2: " + i.farm.getOrDefault("kills", "0") + " quái (" + i.farm.getOrDefault("kph", "0")
                    + "/giờ), " + i.farm.getOrDefault("drops", "0") + " lần rơi đồ của mình, " + i.farm.getOrDefault("picks", "0") + " nhặt" + (st.startsWith("paused:") ? ", tạm dừng: "
                    + st.substring(7) : "");
            }
        }
        return "";
    }

    private final class AccountModel extends AbstractTableModel {
        private final String[] cols = {"", "Tên gợi nhớ", "Tài khoản", "Server", "Nhóm mod", "Trạng thái", "Mod", "Slot",
            "Proxy", "Chi tiết"};

        public int getRowCount() { return accounts.size(); }

        public int getColumnCount() { return cols.length; }

        @Override
        public String getColumnName(int c) { return cols[c]; }

        @Override
        public Class<?> getColumnClass(int c) { return c == 0 ? Boolean.class : Object.class; }

        @Override
        public boolean isCellEditable(int r, int c) { return c == 0; }

        @Override
        public void setValueAt(Object v, int r, int c) {
            String id = accounts.get(r).id;
            if (Boolean.TRUE.equals(v)) checked.add(id); else checked.remove(id);
            refresh();
        }

        public Object getValueAt(int r, int c) {
            Account a = accounts.get(r);
            AccountSession s = session(a);
            switch (c) {
                case 0: return checked.contains(a.id);
                case 1: return Privacy.label(a);
                case 2: return Privacy.login(a.username);
                case 3: return a.server;
                case 4: return groupName(a.profileId);
                case 5: return status(a);
                case 6: return modStatus(a, s);
                case 7: return s.slotId > 0 ? "Slot " + s.slotId : a.preferredSlot > 0 ? "ưu tiên " + a.preferredSlot : "tự động";
                case 8: return a.proxyId.isEmpty() ? "—" : proxyName(a.proxyId);
                default: return status(a)[2];
            }
        }
    }

    /** A filled dot in the status color, in front of status texts. */
    private static javax.swing.Icon dot(Color col) {
        return new javax.swing.Icon() {
            public int getIconWidth() { return 10; }

            public int getIconHeight() { return 10; }

            public void paintIcon(Component c, java.awt.Graphics g0, int x, int y) {
                java.awt.Graphics2D g = (java.awt.Graphics2D) g0.create();
                g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(col);
                g.fillOval(x + 1, y + 1, 8, 8);
                g.dispose();
            }
        };
    }

    /** Status and mod columns as colored chips (dot + text on a tinted pill); other cells as plain text. */
    private static final class StatusRenderer extends DefaultTableCellRenderer {
        private Color chip;

        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
            Object[] st = v instanceof Object[] ? (Object[]) v : null;
            super.getTableCellRendererComponent(t, st != null ? st[0] : v, sel, focus, r, c);
            chip = st != null && st[1] instanceof Color && !String.valueOf(st[0]).isEmpty() ? (Color) st[1] : null;
            setIcon(chip != null ? dot(chip) : null);
            setIconTextGap(6);
            setForeground(chip != null && !sel ? chip : sel ? t.getSelectionForeground() : t.getForeground());
            setFont(chip != null ? t.getFont().deriveFont(Font.BOLD) : t.getFont());
            setBorder(BorderFactory.createEmptyBorder(0, chip != null ? 10 : 6, 0, 6));
            String tip = st != null && st.length > 3 ? (String) st[3] : !(v instanceof Object[]) && v != null ? v.toString() : null;
            setToolTipText(tip == null || tip.isEmpty() ? null : tip);
            return this;
        }

        @Override
        protected void paintComponent(java.awt.Graphics g0) {
            if (chip == null) {
                super.paintComponent(g0);
                return;
            }
            java.awt.Graphics2D g = (java.awt.Graphics2D) g0.create();
            g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(getBackground()); // always: isOpaque() is false where it matches the table, not the selection
            g.fillRect(0, 0, getWidth(), getHeight());
            java.awt.FontMetrics fm = g.getFontMetrics(getFont());
            int w = Math.min(getWidth() - 6, 10 + 6 + fm.stringWidth(getText()) + 14);
            int h = getHeight() - 8;
            g.setColor(Theme.tint(chip));
            g.fillRoundRect(3, 4, w, h, h, h);
            g.dispose();
            // the background is painted above, under the pill. Restore true, not isOpaque(): that one is computed per
            // cell (false on unselected rows) and saving it left the renderer transparent for the selected row
            setOpaque(false);
            super.paintComponent(g0);
            setOpaque(true);
        }
    }

    private final class SlotModel extends AbstractTableModel {
        private final String[] cols = {"Slot", "Trạng thái", "Tài khoản"};

        public int getRowCount() { return slotInfos.size(); }

        public int getColumnCount() { return cols.length; }

        @Override
        public String getColumnName(int c) { return cols[c]; }

        public Object getValueAt(int r, int c) {
            SlotInfo s = slotInfos.get(r);
            if (c == 0) return s.slotId;
            if (c == 1) {
                switch (s.emu) {
                    case EMPTY: return "trống";
                    case LOADING: return "đang nạp game";
                    case ERROR: return "lỗi nạp game";
                    default: return screenText(s);
                }
            }
            for (Account a : accounts) {
                if (session(a).slotId == s.slotId) return Privacy.label(a);
            }
            return s.emu == SlotInfo.Emu.EMPTY ? "" : "(không do manager mở)";
        }

        private String screenText(SlotInfo s) {
            switch (s.screen) {
                case SPLASH: return "màn khởi động";
                case SERVER_LIST:
                    if (s.data.equals("downloading")) return "đang tải dữ liệu game " + s.percent + "%";
                    return s.data.equals("missing") ? "chưa tải dữ liệu game" : "màn chọn server";
                case LOGIN: return "màn đăng nhập";
                case SELECT_CHAR: return "chọn nhân vật";
                case IN_GAME: return s.connected ? "trong game" : "trong game, mất kết nối";
                case UNKNOWN: return "đang chạy";
                default: return "đang chạy (" + s.screen + ")";
            }
        }
    }

    private static final class SlotRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
            super.getTableCellRendererComponent(t, v, sel, focus, r, c);
            String s = String.valueOf(v);
            Color col = t.getForeground();
            if (c == 1) {
                col = s.equals("trống") ? Theme.muted() : s.equals("trong game") ? Theme.ok()
                    : s.startsWith("lỗi") || s.contains("mất kết nối") ? Theme.err() : Theme.busy();
            }
            setForeground(sel ? t.getSelectionForeground() : col);
            setIcon(c == 1 ? dot(col) : null);
            return this;
        }
    }

    // ---- bench (perf.PerfRun, only with -Dnro.perf=true) -----------------------------------------------------------

    /** Swing thread. */
    public void perfSaveAndApply(Map<String, String> changes) {
        perfOnly();
        groupsPanel.perfSaveAndApply(changes);
    }

    /** Swing thread. */
    public void perfStopAll() {
        perfOnly();
        slots.stopAll(loginAll.queued());
    }

    /** Swing thread: Tiếp tục without the spend question (the bench group has no spending key). */
    public void perfResumeAll() {
        perfOnly();
        slots.resumeAll();
    }

    /** Swing thread: shows a section of the rail (NavState page id). */
    public void perfPage(String page) {
        perfOnly();
        nav.select(page);
    }

    /** Swing thread. */
    public void perfSearch(String text) {
        perfOnly();
        nav.select(NavState.GROUPS);
        groupsPanel.perfSearch(text);
    }

    /** Swing thread: "Nhập thư mục icon…" of the settings without the file chooser. */
    public void perfImportIcons(java.nio.file.Path from) {
        perfOnly();
        long t0 = dev.taipt.manager.perf.Perf.start();
        importBusy = true;
        SettingsPanel.importIcons(this, from, n -> importBusy = false);
        dev.taipt.manager.perf.Perf.end("icons.import", t0); // Swing thread time only: the copy runs on a worker
    }

    private volatile boolean importBusy;

    public boolean perfImportBusy() {
        return importBusy;
    }

    /** Swing thread: light or dark for the screenshots of perf.PerfShots. */
    public void perfTheme(boolean dark) {
        perfOnly();
        if (Theme.dark() != dark) toggleTheme();
    }

    /** Swing thread: puts the window in one of PerfShots.SCENES. */
    public void perfScene(String scene) {
        perfOnly();
        palette.dismiss();
        keyHelp.hideHelp();
        wizard.dismiss();
        checked.clear();
        if (!scene.equals("drawer")) nav.closeDrawer();
        if (Privacy.on() != scene.equals("privacy")) setPrivacy(scene.equals("privacy"));
        shell.banners.hide("perf.link");
        shell.banners.hide("perf.api1");
        perfStart = scene.equals("start") ? new boolean[] {true, false, false} : null;
        switch (scene) {
            case "stats":
                nav.select(NavState.STATS);
                break;
            case "settings-view":
                nav.select(NavState.SETTINGS);
                settingsPage.showSection("Hiển thị");
                break;
            case "start":
                nav.select(NavState.OVERVIEW);
                fleet.showTable(false);
                break;
            case "alert": // the toast of a player's attack (ZoneAlerts), as a slot reporting zone.attackedby would show it
                nav.select(NavState.OVERVIEW);
                fleet.showTable(false);
                refresh();
                if (!accounts.isEmpty()) toasts.show(Privacy.label(accounts.get(0)) + ": bị người chơi Kẻ lạ đánh, đã rời khu.", true);
                return;
            case "wizard":
                nav.select(NavState.OVERVIEW);
                wizard.start();
                break;
            case "privacy":
                nav.select(NavState.ACCOUNTS);
                break;
            case "bands": // the two link bands as a broken slot and an old game.jar would show them
                nav.select(NavState.OVERVIEW);
                shell.banners.show("perf.link", dev.taipt.manager.ui.shell.Banners.Kind.ERROR,
                    "Không gửi được tới slot 3 (liên kết hỏng): mod không áp, không dừng được ở đó. \"Nạp lại slot\" thoát"
                        + " rồi đăng nhập lại tài khoản.", "Nạp lại slot", (Runnable) () -> { }, "Sao chép chi tiết lỗi", (Runnable) () -> { }, "Mở slot", (Runnable) () -> { });
                shell.banners.show("perf.api1", dev.taipt.manager.ui.shell.Banners.Kind.WARN,
                    "Game bản cũ ở slot 5: cập nhật chậm hơn (1 lần/giây) và Dừng tất cả chỉ tới được khi vào game.",
                    "Hướng dẫn cập nhật", (Runnable) () -> { });
                break;
            case "palette":
                nav.select(NavState.OVERVIEW);
                palette.open("dang nhap");
                break;
            case "keys":
                keyHelp.display();
                break;
            case "overview-table":
                nav.select(NavState.OVERVIEW);
                fleet.showTable(true);
                break;
            case "drawer":
                fleet.showTable(false);
                if (!accounts.isEmpty()) nav.openDrawer(accounts.get(0).id);
                break;
            case "groups":
                nav.select(NavState.GROUPS);
                java.util.Map<String, String> edit = new java.util.LinkedHashMap<>();
                edit.put("farmhpmax", "5000");
                edit.put("anquai", "1");
                edit.put("drop", "1");
                groupsPanel.perfEdit(edit);
                break;
            case "accounts-bulk":
                nav.select(NavState.ACCOUNTS);
                for (int i = 0; i < Math.min(2, accounts.size()); i++) checked.add(accounts.get(i).id);
                break;
            default:
                if (scene.equals("overview")) fleet.showTable(false);
                nav.select(scene.startsWith("overview") ? NavState.OVERVIEW : scene);
        }
        refresh();
    }

    /** The perf* entry points run the bench only (they skip the spend question): never in a normal run. */
    private static void perfOnly() {
        if (!dev.taipt.manager.perf.PerfRun.active()) throw new IllegalStateException("bench only (-Dnro.perf.run)");
    }
}
