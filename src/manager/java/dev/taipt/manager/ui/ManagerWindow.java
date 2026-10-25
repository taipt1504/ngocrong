package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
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
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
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
import dev.taipt.manager.mod.ModProfile;
import dev.taipt.manager.mod.ModStatus;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.LoginOrchestrator;
import dev.taipt.manager.slot.SlotController;
import dev.taipt.manager.slot.SlotInfo;
import dev.taipt.manager.store.Backup;
import dev.taipt.manager.store.ManagerStore;

/** The Control Manager window: account table, slot list, log. Swing thread only. */
public final class ManagerWindow extends JFrame {
    private static final Color OK = new Color(0, 140, 80);
    private static final Color BUSY = new Color(0, 100, 200);
    private static final Color WAIT = new Color(170, 110, 0);
    private static final Color ERR = new Color(200, 40, 40);
    private static final int MAX_LOG_LINES = 500;

    private final ManagerStore store;
    private final Path storeDir;
    private final SlotController slots;
    private final LoginOrchestrator loginAll;
    /** Replaced, never mutated: also read by the poll thread through the mod values provider. */
    private volatile List<Account> accounts = new ArrayList<>();
    private volatile List<ModProfile> profiles = new ArrayList<>();
    private ModGroupsPanel groupsPanel;
    private Settings settings = Settings.DEFAULT;
    private final Set<String> checked = new LinkedHashSet<>();
    private Map<String, AccountSession> sessions = Collections.emptyMap();
    private List<SlotInfo> slotInfos = Collections.emptyList();

    private final AccountModel model = new AccountModel();
    private final JTable table = new JTable(model);
    private final TableRowSorter<AccountModel> sorter = new TableRowSorter<>(model);
    private final SlotModel slotModel = new SlotModel();
    private final JTextArea log = new JTextArea();
    private final JTextField search = new JTextField(14);
    private final JButton loginAllButton = new JButton("Đăng nhập tất cả");
    private final JButton stopButton = new JButton("Dừng hàng đợi");
    private final JButton logoutChecked = new JButton("Thoát đã chọn");
    private final JPanel progressPanel = new JPanel(new BorderLayout(10, 0));
    private final JLabel progressText = new JLabel();
    private final JProgressBar progress = new JProgressBar();
    private final JLabel header = new JLabel();

    public ManagerWindow(ManagerStore store, Path storeDir, SlotController slots, LoginOrchestrator loginAll) {
        super("TaiPT.DEV Control Manager");
        this.store = store;
        this.storeDir = storeDir;
        this.slots = slots;
        this.loginAll = loginAll;
        setDefaultCloseOperation(HIDE_ON_CLOSE);

        try {
            accounts = new ArrayList<>(store.loadAccounts());
            settings = store.loadSettings();
            profiles = new ArrayList<>(store.loadProfiles());
        } catch (IOException | RuntimeException e) {
            error("Không đọc được dữ liệu tài khoản trong " + storeDir + ": " + e);
        }
        slots.setGameJar(settings.gameJar);
        slots.setDialing(settings.dialMs, settings.keyWaitMs, settings.maxDialing);
        slots.setTravel(settings.capsuleMode, settings.capsuleSaveHops);
        slots.setModValues(this::modValuesFor);

        buildUi();
        model.fireTableDataChanged(); // the sorter was built before the accounts were loaded
        ManagerLog.addListener((time, level, text) -> SwingUtilities.invokeLater(() -> appendLog(time, level, text)));
        slots.addListener((s, sess) -> {
            slotInfos = s;
            sessions = sess;
            refresh();
        });
        loginAll.addListener(o -> SwingUtilities.invokeLater(this::refresh));
        ManagerLog.info("Mở Control Manager. Đọc " + accounts.size() + " tài khoản.");
        refresh();
    }

    private void buildUi() {
        JButton add = new JButton("Thêm tài khoản");
        JButton edit = new JButton("Sửa");
        JButton delete = new JButton("Xoá");
        JButton login = new JButton("Đăng nhập");
        JButton logout = new JButton("Thoát");
        JButton settingsButton = new JButton("Cài đặt");
        add.addActionListener(e -> addAccount());
        edit.addActionListener(e -> withSelected(this::editAccount));
        delete.addActionListener(e -> withSelected(this::deleteAccount));
        login.addActionListener(e -> withSelected(this::loginOne));
        logout.addActionListener(e -> withSelected(a -> logoutOne(a, true)));
        loginAllButton.addActionListener(e -> confirmLoginAll());
        stopButton.addActionListener(e -> loginAll.stop());
        logoutChecked.addActionListener(e -> logoutCheckedAccounts());
        settingsButton.addActionListener(e -> editSettings());
        add.setIcon(Icons.icon(Icons.ADD, 16));
        edit.setIcon(Icons.icon(Icons.EDIT, 16));
        delete.setIcon(Icons.icon(Icons.DELETE, 16));
        login.setIcon(Icons.icon(Icons.LOGIN, 16));
        logout.setIcon(Icons.icon(Icons.LOGOUT, 16));
        loginAllButton.setIcon(Icons.icon(Icons.PLAY_ALL, 16));
        stopButton.setIcon(Icons.icon(Icons.STOP, 16));
        logoutChecked.setIcon(Icons.icon(Icons.LOGOUT, 16));
        settingsButton.setIcon(Icons.icon(Icons.SETTINGS, 16));
        JButton exportButton = new JButton("Xuất cấu hình…", Icons.icon(Icons.EXPORT, 16));
        JButton importButton = new JButton("Nhập cấu hình…", Icons.icon(Icons.IMPORT, 16));
        exportButton.addActionListener(e -> exportConfig());
        importButton.addActionListener(e -> importConfig());

        JPanel bar = new JPanel(new WrapLayout(FlowLayout.LEFT, 6, 6));
        bar.add(add);
        bar.add(edit);
        bar.add(delete);
        bar.add(Box.createHorizontalStrut(12));
        bar.add(login);
        bar.add(logout);
        bar.add(Box.createHorizontalStrut(12));
        bar.add(loginAllButton);
        bar.add(stopButton);
        bar.add(logoutChecked);
        bar.add(Box.createHorizontalStrut(12));
        JButton assignGroup = new JButton("Gán nhóm mod…");
        JButton applyMods = new JButton("Áp dụng mod");
        assignGroup.setIcon(Icons.icon(Icons.GROUP, 16));
        applyMods.setIcon(Icons.icon(Icons.APPLY, 16));
        assignGroup.addActionListener(e -> assignGroup());
        applyMods.addActionListener(e -> applyModsToChosen());
        bar.add(assignGroup);
        bar.add(applyMods);
        JButton gotoMap = new JButton("Đi tới map…", Icons.icon(Icons.MAP, 16));
        gotoMap.addActionListener(e -> gotoMapChosen());
        bar.add(gotoMap);
        JButton actions = new JButton("Thao tác…");
        actions.addActionListener(e -> actionsMenu(actions));
        bar.add(actions);
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });

        JPanel top = new JPanel(new BorderLayout());
        top.setBorder(BorderFactory.createEmptyBorder(6, 10, 0, 6));
        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        tools.add(new JLabel("Tìm", Icons.icon(Icons.SEARCH, 14), JLabel.LEFT));
        tools.add(search);
        tools.add(exportButton);
        tools.add(importButton);
        tools.add(settingsButton);
        top.add(tools, BorderLayout.EAST);
        progressPanel.setBorder(BorderFactory.createEmptyBorder(4, 10, 6, 10));
        progressPanel.add(progressText, BorderLayout.WEST);
        progressPanel.add(progress, BorderLayout.CENTER);

        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        for (JComponent c : new JComponent[] {top, bar, progressPanel}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
            north.add(c);
        }

        table.setRowSorter(sorter);
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setDefaultRenderer(Object.class, new StatusRenderer());
        int[] widths = {30, 130, 110, 90, 60, 80, 110, 110, 110, 220};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        table.getColumnModel().getColumn(0).setMaxWidth(36);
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

        JTable slotTable = new JTable(slotModel);
        slotTable.setRowHeight(22);
        slotTable.setDefaultRenderer(Object.class, new SlotRenderer());
        slotTable.getColumnModel().getColumn(0).setMaxWidth(40);
        log.setEditable(false);
        log.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        log.setLineWrap(true);
        JPanel right = new JPanel(new BorderLayout());
        JScrollPane slotScroll = new JScrollPane(slotTable);
        slotScroll.setBorder(section("Slot emulator", Icons.SLOT));
        slotScroll.setPreferredSize(new Dimension(320, 290));
        JScrollPane logScroll = new JScrollPane(log);
        logScroll.setBorder(section("Nhật ký", Icons.LOG));
        right.add(slotScroll, BorderLayout.NORTH);
        right.add(logScroll, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(table), right);
        split.setResizeWeight(1);
        JPanel accountsTab = new JPanel(new BorderLayout());
        accountsTab.add(north, BorderLayout.NORTH);
        accountsTab.add(split, BorderLayout.CENTER);
        groupsPanel = new ModGroupsPanel(new GroupsHost());
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Tài khoản", Icons.icon(Icons.USER, 16), accountsTab);
        tabs.addTab("Nhóm mod", Icons.icon(Icons.GROUP, 16), groupsPanel);
        getContentPane().add(new Banner(header), BorderLayout.NORTH);
        getContentPane().add(tabs, BorderLayout.CENTER);
        setSize(1240, 680);
        split.setDividerLocation(880);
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
            "Xoá \"" + a.label + "\" khỏi danh sách quản lý?\nNhân vật trong game không bị ảnh hưởng.", "Xoá tài khoản",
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
        if (confirm && JOptionPane.showConfirmDialog(this, "Thoát " + a.label + " và đóng slot " + s.slotId + "?",
            "Thoát", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }
        slots.logout(a.id);
    }

    private void logoutCheckedAccounts() {
        List<Account> list = new ArrayList<>();
        for (Account a : accounts) {
            if (checked.contains(a.id) && session(a).state != AccountSession.State.IDLE) {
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
            names.append(todo.size()).append(". ").append(a.label).append(" · ").append(a.server).append(" · ")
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
        JSpinner gap = new JSpinner(new SpinnerNumberModel(settings.loginGapSec, 3, 600, 1));
        JCheckBox stop = new JCheckBox("Dừng khi một tài khoản lỗi", settings.stopOnError);
        JPanel gapRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        gapRow.add(new JLabel("Giãn cách giữa hai tài khoản (giây): "));
        gapRow.add(gap);
        for (JComponent c : new JComponent[] {list, (JComponent) Box.createVerticalStrut(10), gapRow, stop}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
            p.add(c);
        }
        if (sharedIp > settings.ipWarnLimit) {
            JLabel warn = new JLabel("<html><b>" + sharedIp + " tài khoản sẽ dùng chung IP máy</b> (ngưỡng cảnh báo: "
                + settings.ipWarnLimit + "). Server chính thức có giới hạn tài khoản theo IP nhưng không công bố con số.</html>");
            warn.setForeground(WAIT);
            warn.setAlignmentX(Component.LEFT_ALIGNMENT);
            warn.setPreferredSize(new Dimension(420, 50));
            p.add(Box.createVerticalStrut(8));
            p.add(warn);
        }
        JLabel note = new JLabel("<html>Đăng nhập lần lượt từng tài khoản. Tài khoản lỗi không được thử lại tự động.</html>");
        note.setForeground(Color.GRAY);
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
        loginAll.start(todo, next.loginGapSec * 1000L, next.stopOnError);
    }

    private void editSettings() {
        Settings s = new SettingsDialog(this, settings, slots.effectiveGameJar(), storeDir).showDialog();
        if (s != null && saveSettings(s)) {
            slots.setGameJar(s.gameJar);
            slots.setDialing(s.dialMs, s.keyWaitMs, s.maxDialing);
            slots.setTravel(s.capsuleMode, s.capsuleSaveHops);
            ManagerLog.info("Lưu cài đặt.");
        }
    }

    // ---- config file (store/Backup) -----------------------------------------------------------------------------

    private void exportConfig() {
        JCheckBox withPasswords = new JCheckBox("Kèm mật khẩu tài khoản và proxy", true);
        JLabel warn = new JLabel("<html>File chứa mật khẩu ở dạng chữ thường nếu tích ô trên. Không gửi file cho người"
            + " khác, không đưa lên mạng.<br>Bỏ tích thì nhập ở máy khác phải gõ lại mật khẩu.</html>");
        warn.setForeground(WAIT);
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
            + "\nCấu hình hiện tại được chép vào thư mục backup trước khi thay.";
        if (JOptionPane.showConfirmDialog(this, msg, "Nhập cấu hình", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.WARNING_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            Path saved = Backup.restore(c, store, storeDir, proxies());
            ProxyManager.getInstance().setProxies(new ArrayList<>(c.proxies));
            org.microemu.app.Config.saveProxies();
            accounts = new ArrayList<>(store.loadAccounts());
            profiles = new ArrayList<>(store.loadProfiles());
            settings = store.loadSettings();
            slots.setGameJar(settings.gameJar);
            slots.setDialing(settings.dialMs, settings.keyWaitMs, settings.maxDialing);
            slots.setTravel(settings.capsuleMode, settings.capsuleSaveHops);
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
        table.setRowSelectionInterval(row, row);
        Account a = accounts.get(table.convertRowIndexToModel(row));
        JPopupMenu m = new JPopupMenu();
        add(m, "Đăng nhập", () -> loginOne(a));
        add(m, "Thoát", () -> logoutOne(a, true));
        m.addSeparator();
        add(m, "Sửa", () -> editAccount(a));
        add(m, "Xoá", () -> deleteAccount(a));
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
                    if (p.id.equals(a.profileId)) return p.values;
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
        if (list.isEmpty() && table.getSelectedRow() >= 0) {
            list.add(accounts.get(table.convertRowIndexToModel(table.getSelectedRow())));
        }
        return list;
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
        List<String> ids = new ArrayList<>();
        for (Account a : chosenAccounts()) {
            if (session(a).state == AccountSession.State.IN_GAME) ids.add(a.id);
        }
        if (ids.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn tài khoản đang trong game trước.");
            return;
        }
        MapPickerDialog d = new MapPickerDialog(this, settings.capsuleMode);
        int mapId = d.showDialog();
        if (mapId < 0) return;
        if (d.capsuleMode() != settings.capsuleMode && saveSettings(settings.withCapsule(d.capsuleMode()))) {
            slots.setTravel(settings.capsuleMode, settings.capsuleSaveHops);
        }
        slots.gotoMap(ids, mapId);
    }

    /** One-shot player actions (what the mod's in-game buttons did) for the chosen accounts that are in game. */
    private void actionsMenu(JButton anchor) {
        JPopupMenu m = new JPopupMenu();
        add(m, "Dùng capsule (mở danh sách map trong game)", () -> actChosen("capsule", "", "dùng capsule"));
        add(m, "Dùng bông tai Porata", () -> actChosen("earring", "", "dùng bông tai"));
        add(m, "Đổi khu…", () -> {
            String z = JOptionPane.showInputDialog(this, "Đổi sang khu số:", "Đổi khu", JOptionPane.PLAIN_MESSAGE);
            if (z != null && z.trim().matches("\\d{1,2}")) actChosen("zone", z.trim(), "đổi sang khu " + z.trim());
        });
        add(m, "Cộng tiềm năng…", () -> {
            String[] stats = {"HP", "KI", "Sức đánh", "Giáp"};
            Object pick = JOptionPane.showInputDialog(this, "Cộng toàn bộ tiềm năng vào (không hoàn lại được):",
                "Cộng tiềm năng", JOptionPane.WARNING_MESSAGE, null, stats, stats[0]);
            for (int i = 0; i < stats.length; i++) {
                if (stats[i].equals(pick)) actChosen("uppoint", String.valueOf(i), "cộng tiềm năng vào " + stats[i]);
            }
        });
        add(m, "Dừng cộng tiềm năng", () -> actChosen("uppoint", "-1", "dừng cộng tiềm năng"));
        m.addSeparator();
        add(m, "Đi bộ tới toạ độ…", () -> {
            String xy = JOptionPane.showInputDialog(this, "Toạ độ x y (xem bằng \"Xem toạ độ\"):", "Đi tới toạ độ",
                JOptionPane.PLAIN_MESSAGE);
            if (xy != null && xy.trim().matches("\\d+[ ,]+\\d+")) {
                String[] p = xy.trim().split("[ ,]+");
                actChosen("move", p[0] + "," + p[1], "đi bộ tới " + p[0] + ", " + p[1]);
            }
        });
        add(m, "Tới mục tiêu đang chọn trong game", () -> actChosen("focus", "", "tới mục tiêu đang chọn"));
        add(m, "Xem toạ độ", () -> {
            StringBuilder b = new StringBuilder();
            for (Account a : chosenAccounts()) {
                String p = slots.position(a.id);
                b.append(a.label).append(": ").append(p.isEmpty() ? "không trong game" : p).append('\n');
            }
            JOptionPane.showMessageDialog(this, b.length() == 0 ? "Chọn tài khoản trước." : b.toString(), "Toạ độ",
                JOptionPane.INFORMATION_MESSAGE);
        });
        m.show(anchor, 0, anchor.getHeight());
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

    private void applyModsToChosen() {
        List<String> ids = new ArrayList<>();
        for (Account a : chosenAccounts()) {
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
            try {
                store.saveProfiles(next);
                profiles = new ArrayList<>(next);
                model.fireTableDataChanged();
                return true;
            } catch (IOException e) {
                error("Không lưu được nhóm mod: " + e);
                return false;
            }
        }

        public boolean saveAccounts(List<Account> next) { return ManagerWindow.this.saveAccounts(next); }

        public boolean inGame(String accountId) {
            AccountSession s = sessions.get(accountId);
            return s != null && s.state == AccountSession.State.IN_GAME;
        }

        public void applyMods(java.util.Collection<String> ids) {
            if (!ids.isEmpty()) slots.applyMods(ids);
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
            try {
                store.saveDraft(draft);
            } catch (IOException e) {
                ManagerLog.warn("Không ghi được bản nháp nhóm mod: " + e);
            }
        }

        public void clearDraft() {
            try {
                store.clearDraft();
            } catch (IOException e) {
                ManagerLog.warn("Không xoá được bản nháp nhóm mod: " + e);
            }
        }
    }

    // ---- state --------------------------------------------------------------------------------------------------

    private boolean saveAccounts(List<Account> next) {
        try {
            store.saveAccounts(next);
            accounts = next;
            model.fireTableDataChanged();
            refresh();
            return true;
        } catch (IOException e) {
            error("Không lưu được tài khoản: " + e);
            return false;
        }
    }

    private boolean saveSettings(Settings next) {
        try {
            store.saveSettings(next);
            settings = next;
            return true;
        } catch (IOException e) {
            error("Không lưu được cài đặt: " + e);
            return false;
        }
    }

    private void refresh() {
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
        header.setText(inGame + "/" + accounts.size() + " tài khoản trong game · " + used + "/" + slotInfos.size()
            + " slot đang dùng (tối đa " + SlotController.MAX_SLOTS + ")");
        boolean running = loginAll.running();
        loginAllButton.setText(checked.isEmpty() ? "Đăng nhập tất cả" : "Đăng nhập đã chọn (" + checked.size() + ")");
        loginAllButton.setEnabled(!running);
        stopButton.setEnabled(running);
        logoutChecked.setEnabled(!checked.isEmpty());
        progressPanel.setVisible(running);
        if (running) {
            progress.setMaximum(Math.max(1, loginAll.total()));
            progress.setValue(loginAll.done());
            String next = loginAll.waitingFor();
            progressText.setText("Đăng nhập tất cả: " + loginAll.done() + "/" + loginAll.total() + " xong"
                + (next.isEmpty() ? "" : " · tiếp theo: " + next + " sau " + settings.loginGapSec + " s"));
        }
        if (!accounts.isEmpty()) {
            model.fireTableRowsUpdated(0, accounts.size() - 1);
        }
        slotModel.fireTableDataChanged();
    }

    private void filter() {
        String q = search.getText().trim().toLowerCase();
        sorter.setRowFilter(q.isEmpty() ? null : new RowFilter<AccountModel, Integer>() {
            @Override
            public boolean include(Entry<? extends AccountModel, ? extends Integer> e) {
                Account a = accounts.get(e.getIdentifier());
                return (a.label + " " + a.username + " " + a.server).toLowerCase().contains(q);
            }
        });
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

    private void appendLog(String time, ManagerLog.Level level, String text) {
        String mark = level == ManagerLog.Level.ERROR ? "[lỗi] " : level == ManagerLog.Level.WARN ? "[!] " : "";
        log.append(time + "  " + mark + text + "\n");
        int extra = log.getLineCount() - MAX_LOG_LINES;
        if (extra > 0) {
            try {
                log.replaceRange("", 0, log.getLineEndOffset(extra - 1));
            } catch (javax.swing.text.BadLocationException ignored) {
            }
        }
        log.setCaretPosition(log.getDocument().getLength());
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
            return new Object[] {"Đang chờ", WAIT, "thứ " + n + " trong hàng đợi"};
        }
        String detail = "";
        Color c = Color.GRAY;
        switch (s.state) {
            case IN_GAME:
                c = OK;
                detail = s.charName + (s.map.isEmpty() ? "" : " · " + s.map) + farmText(s.slotId);
                break;
            case FAILED:
            case DISCONNECTED:
                c = ERR;
                detail = s.error;
                break;
            case WAITING:
                c = WAIT;
                detail = s.error;
                break;
            case LOADING:
            case READY:
            case LOGGING_IN:
                c = BUSY;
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

    /** Mod column: label, color, (unused), tooltip with the details. */
    private static Object[] modStatus(AccountSession s) {
        ModStatus m = s.mod;
        Color c = m.state == ModStatus.State.OK ? OK : m.state == ModStatus.State.NEED ? WAIT
            : m.state == ModStatus.State.CHANGED ? ERR : m.state == ModStatus.State.SELF_OFF ? BUSY : Color.GRAY;
        return new Object[] {m.state.label, c, "", String.join("\n", m.details)};
    }

    /** " · Tàn sát v2: 12 quái (240/giờ), 4 lần rơi đồ của mình, 5 nhặt" for an account running the farm engine. */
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
        private final String[] cols = {"", "Tên gợi nhớ", "Tài khoản", "Server", "Slot", "Proxy", "Nhóm mod", "Trạng thái",
            "Mod", "Chi tiết"};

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
                case 1: return a.label;
                case 2: return a.username;
                case 3: return a.server;
                case 4: return s.slotId > 0 ? "Slot " + s.slotId : a.preferredSlot > 0 ? "ưu tiên " + a.preferredSlot : "tự động";
                case 5: return a.proxyId.isEmpty() ? "—" : proxyName(a.proxyId);
                case 6: return groupName(a.profileId);
                case 7: return status(a);
                case 8: return modStatus(s);
                default: return status(a)[2];
            }
        }
    }

    /** Titled border with a small icon in front of the title. */
    private static javax.swing.border.Border section(String title, String icon) {
        javax.swing.border.TitledBorder b = BorderFactory.createTitledBorder("    " + title);
        b.setTitleFont(b.getTitleFont() != null ? b.getTitleFont().deriveFont(Font.BOLD) : new Font(Font.DIALOG, Font.BOLD, 12));
        javax.swing.Icon ic = Icons.icon(icon, 13);
        return new javax.swing.border.CompoundBorder(b, BorderFactory.createEmptyBorder()) {
            @Override
            public void paintBorder(Component c, java.awt.Graphics g, int x, int y, int w, int h) {
                super.paintBorder(c, g, x, y, w, h);
                ic.paintIcon(c, g, x + 10, y + 1);
            }
        };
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

    private static final class StatusRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
            Object[] st = v instanceof Object[] ? (Object[]) v : null;
            super.getTableCellRendererComponent(t, st != null ? st[0] : v, sel, focus, r, c);
            setIcon(st != null && st[1] instanceof Color && st.length == 3 ? dot((Color) st[1]) : null);
            setForeground(st != null && !sel ? (Color) st[1] : sel ? t.getSelectionForeground() : t.getForeground());
            setFont(st != null ? getFont().deriveFont(Font.BOLD) : getFont());
            String tip = st != null && st.length > 3 ? (String) st[3] : !(v instanceof Object[]) && v != null ? v.toString() : null;
            setToolTipText(tip == null || tip.isEmpty() ? null : tip);
            return this;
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
                if (session(a).slotId == s.slotId) return a.label;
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
                col = s.equals("trống") ? Color.GRAY : s.equals("trong game") ? OK
                    : s.startsWith("lỗi") || s.contains("mất kết nối") ? ERR : BUSY;
            }
            setForeground(sel ? t.getSelectionForeground() : col);
            setIcon(c == 1 ? dot(col) : null);
            return this;
        }
    }
}
