package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.io.File;
import java.lang.management.ManagementFactory;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Scrollable;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;

import dev.taipt.manager.Settings;

/**
 * Cài đặt as a page (docs/design/control-manager.md 3.1, replaces the settings dialog and the JVM guide): Chung, Đăng
 * nhập, Server đông, Hiển thị, Dữ liệu, Hiệu năng. Edits wait for "Lưu cài đặt"; display choices apply at once. The
 * heap figures are read off the Swing thread and never force a GC (it would stop every slot). Swing thread only.
 */
final class SettingsPanel extends JPanel {
    interface Host {
        Settings settings();

        boolean save(Settings next);

        String effectiveGameJar();

        Path storeDir();

        /** Slots with a game loaded, for the heap per slot. */
        int gameSlots();

        void exportConfig();

        void importConfig();

        void setDark(boolean dark);

        boolean usernameShown();

        void showUsername(boolean on);

        /** Privacy mode (C26): names hidden on screen. */
        void setPrivacy(boolean on);

        /** ui.properties view switches changed (emulator "mịn", reduced motion, density): apply them now. */
        void viewPrefsChanged();

        void saved(String message);
    }

    static final String[] SECTIONS = {"Chung", "Đăng nhập", "Server đông", "Hiển thị", "Thống kê", "Dữ liệu",
        "Hiệu năng"};
    private final Host host;
    private final JTextField gameJar = new JTextField(30);
    private final JSpinner maxSlots = new JSpinner(new SpinnerNumberModel(10, 1, Settings.MAX_SLOTS_LIMIT, 1));
    private final JSpinner gap = new JSpinner(new SpinnerNumberModel(10000, 3000, 600000, 500));
    private final JCheckBox stopOnError = new JCheckBox("Dừng \"Đăng nhập tất cả\" khi một tài khoản lỗi");
    private final JSpinner ipWarn = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
    private final JSpinner dial = new JSpinner(new SpinnerNumberModel(5000, 1000, 30000, 250));
    private final JSpinner keyWait = new JSpinner(new SpinnerNumberModel(3000, 1000, 10000, 250));
    private final JSpinner maxDialing = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
    private final JRadioButton light = new JRadioButton("Sáng");
    private final JRadioButton dark = new JRadioButton("Tối");
    private final JCheckBox username = new JCheckBox("Hiện cột \"Tài khoản\" (tên đăng nhập) trong bảng Tài khoản");
    private final JCheckBox privacy = new JCheckBox("Chế độ riêng tư: che tên tài khoản và tên nhân vật trên màn hình");
    private final JCheckBox smooth = new JCheckBox("Emulator: hiển thị mịn (phóng ảnh slot bằng nội suy ở mọi cỡ)");
    private final JCheckBox reduced = new JCheckBox("Giảm chuyển động (không nhấp nháy viền captcha, không mờ dần)");
    private final javax.swing.JComboBox<String> scale = new javax.swing.JComboBox<>(new String[] {"90 %", "100 %", "115 %",
        "130 %"});
    private final JRadioButton compact = new JRadioButton("Gọn");
    private final JRadioButton roomy = new JRadioButton("Thoáng");
    private final JCheckBox statsOn = new JCheckBox("Ghi thống kê chơi (mỗi phút, từng tài khoản, chỉ lưu trên máy này)");
    private final JSpinner statsDays = new JSpinner(new SpinnerNumberModel(30, Settings.STATS_DAYS_MIN,
        Settings.STATS_DAYS_MAX, 1));
    private final JLabel iconCount = new JLabel();
    private final JButton iconImport = new JButton("Nhập thư mục icon…");
    private final JTextArea jvm = new JTextArea();
    private final JButton save = new JButton("Lưu cài đặt");
    private final JButton revert = new JButton("Bỏ thay đổi");
    private final JLabel dirtyText = new JLabel(" ");
    private final Form form = new Form();
    private final Map<String, JComponent> sections = new LinkedHashMap<>();
    private boolean loading;

    SettingsPanel(Host host) {
        super(new BorderLayout());
        this.host = host;
        gameJar.setToolTipText("Để trống: dùng file game mở cùng emulator");
        JButton browse = new JButton("Chọn…");
        browse.addActionListener(e -> {
            String def = host.effectiveGameJar();
            JFileChooser fc = new JFileChooser(gameJar.getText().isEmpty() ? new File(def) : new File(gameJar.getText()));
            fc.setFileFilter(new FileNameExtensionFilter("MIDlet jar", "jar"));
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) gameJar.setText(fc.getSelectedFile().getAbsolutePath());
        });
        ButtonGroup themes = new ButtonGroup();
        themes.add(light);
        themes.add(dark);
        light.addActionListener(e -> host.setDark(false));
        dark.addActionListener(e -> host.setDark(true));
        username.addActionListener(e -> host.showUsername(username.isSelected()));
        privacy.addActionListener(e -> host.setPrivacy(privacy.isSelected()));
        smooth.addActionListener(e -> {
            Theme.remember("emu.smooth", smooth.isSelected() ? "1" : "0");
            host.viewPrefsChanged();
        });
        reduced.addActionListener(e -> {
            Theme.remember("motion.reduced", reduced.isSelected() ? "1" : "0");
            host.viewPrefsChanged();
        });
        scale.addActionListener(e -> {
            if (loading) return;
            Theme.remember("ui.scale", Theme.SCALES.get(scale.getSelectedIndex()));
            host.saved("Cỡ chữ " + scale.getSelectedItem() + ": áp dụng khi mở lại Control Manager.");
        });
        ButtonGroup density = new ButtonGroup();
        density.add(compact);
        density.add(roomy);
        compact.addActionListener(e -> {
            Theme.remember("density", "compact");
            host.viewPrefsChanged();
        });
        roomy.addActionListener(e -> {
            Theme.remember("density", "roomy");
            host.viewPrefsChanged();
        });
        iconImport.setToolTipText("Thư mục các file <id>.png (bộ icon x1); chỉ thêm icon kho chưa có");
        iconImport.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
            iconImport.setEnabled(false);
            importIcons(this, fc.getSelectedFile().toPath(), n -> {
                iconImport.setEnabled(true);
                countIcons();
                if (n >= 0) host.saved("Thêm " + n + " icon vào kho.");
            });
        });
        JButton export = new JButton("Xuất cấu hình…", Icons.icon(Icons.EXPORT, 14));
        export.addActionListener(e -> host.exportConfig());
        JButton imp = new JButton("Nhập cấu hình…", Icons.icon(Icons.IMPORT, 14));
        imp.addActionListener(e -> host.importConfig());
        JButton measure = new JButton("Đo lại", Icons.icon(Icons.REFRESH, 14));
        measure.addActionListener(e -> measure());
        jvm.setEditable(false);
        ((javax.swing.text.DefaultCaret) jvm.getCaret()).setUpdatePolicy(javax.swing.text.DefaultCaret.NEVER_UPDATE);
        jvm.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        jvm.setMargin(new Insets(Theme.S2, Theme.S2, Theme.S2, Theme.S2));
        jvm.setBorder(Theme.lines(1, 1, 1, 1));

        JLabel title = new JLabel("Cài đặt");
        title.setFont(title.getFont().deriveFont(Font.BOLD, Theme.pt(18f)));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, Theme.S2, 0));
        form.add(title, form.full());
        section("Chung");
        form.row("File game nạp vào slot", row(gameJar, browse));
        form.row("Số slot (tài khoản) chạy cùng lúc", row(maxSlots, null));
        section("Đăng nhập");
        form.row("Giãn cách giữa hai tài khoản (ms)", row(gap, null));
        form.row("", stopOnError);
        form.row("Cảnh báo khi số tài khoản dùng IP máy vượt", row(ipWarn, null));
        form.note("Server chính thức có giới hạn tài khoản theo IP nhưng không công bố con số.");
        section("Server đông");
        form.row("Gọi lại sau khi rớt (ms)", row(dial, null));
        form.row("Bỏ kết nối chưa có key sau (ms)", row(keyWait, null));
        form.row("Số slot gọi cùng lúc", row(maxDialing, null));
        form.note("Chỉ áp cho tài khoản bật \"Tự đăng nhập lại\". Gọi càng dày, nhiều slot cùng gọi trên một IP thì càng dễ"
            + " bị server chặn IP.");
        section("Hiển thị");
        form.row("Giao diện", row(light, dark));
        form.row("", username);
        form.row("", privacy);
        form.row("Mật độ bảng", row(compact, roomy));
        form.row("Cỡ chữ", row(scale, null));
        form.note("Cỡ chữ áp dụng khi mở lại Control Manager (cả menu của cửa sổ emulator); các mục khác áp ngay.");
        form.row("", reduced);
        form.row("", smooth);
        form.note("Không cần Lưu cài đặt.");
        section("Thống kê");
        form.row("", statsOn);
        form.row("Giữ số liệu từng phút (ngày)", row(statsDays, null));
        form.note("Mặc định tắt. Ghi vào accounts/<id>/stats/ trong thư mục dữ liệu: không gửi đi đâu, không ghi tên người"
            + " chơi khác. Quá số ngày trên chỉ còn bản gộp theo giờ (giữ mãi). Xem ở mục Thống kê.");
        section("Dữ liệu");
        form.row("Thư mục dữ liệu", new JLabel(String.valueOf(host.storeDir())));
        form.note("Tài khoản lưu dạng văn bản rõ trong thư mục này (thư mục 0700, file 0600), giống cách game lưu trong RMS.");
        form.row("Kho icon (dùng chung mọi slot)", row(iconCount, iconImport));
        form.row("Sao lưu", row(export, imp));
        section("Hiệu năng");
        form.row("Heap và số slot", row(measure, null));
        form.add(jvm, form.full());
        form.end();

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(24);

        Theme.primary(save);
        save.addActionListener(e -> saveNow());
        revert.addActionListener(e -> load());
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 0, 0, 0),
            BorderFactory.createEmptyBorder(Theme.S2, Theme.S4, Theme.S2, Theme.S4)));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S2, 0));
        buttons.add(revert);
        buttons.add(save);
        bar.add(dirtyText, BorderLayout.WEST);
        bar.add(buttons, BorderLayout.EAST);
        add(scroll, BorderLayout.CENTER);
        add(bar, BorderLayout.SOUTH);

        DocumentListener doc = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { changed(); }
            public void removeUpdate(DocumentEvent e) { changed(); }
            public void changedUpdate(DocumentEvent e) { changed(); }
        };
        gameJar.getDocument().addDocumentListener(doc);
        for (JSpinner s : new JSpinner[] {maxSlots, gap, ipWarn, dial, keyWait, maxDialing, statsDays}) s.addChangeListener(e -> changed());
        stopOnError.addActionListener(e -> changed());
        statsOn.addActionListener(e -> changed());
        addHierarchyListener(e -> {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0 && isShowing()) {
                countIcons();
                measure();
                light.setSelected(!Theme.dark());
                dark.setSelected(Theme.dark());
                username.setSelected(host.usernameShown());
                privacy.setSelected(Privacy.on());
                smooth.setSelected("1".equals(Theme.recall("emu.smooth", "0")));
                reduced.setSelected("1".equals(Theme.recall("motion.reduced", "0")));
                boolean c = !"roomy".equals(Theme.recall("density", "compact"));
                compact.setSelected(c);
                boolean was = loading;
                loading = true; // showing the saved choice is no change
                scale.setSelectedIndex(Math.max(0, Theme.SCALES.indexOf(Theme.recall("ui.scale", "1"))));
                loading = was;
                roomy.setSelected(!c);
            }
        });
        load();
    }

    private void section(String name) {
        JLabel h = new JLabel(name);
        h.setFont(h.getFont().deriveFont(Font.BOLD, Theme.pt(15f)));
        h.setBorder(BorderFactory.createCompoundBorder(Theme.lines(0, 0, 1, 0),
            BorderFactory.createEmptyBorder(Theme.S4, 0, Theme.S1, 0)));
        GridBagConstraints c = form.full();
        c.insets = new Insets(Theme.S2, 0, Theme.S2, 0);
        form.add(h, c);
        sections.put(name, h);
    }

    private static JComponent row(JComponent a, JComponent b) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S2, 0));
        p.add(a);
        if (b != null) p.add(b);
        return p;
    }

    /** Back to the saved settings. */
    void load() {
        loading = true;
        try {
            Settings s = host.settings();
            gameJar.setText(s.gameJar);
            maxSlots.setValue(s.maxSlots);
            gap.setValue(s.loginGapMs);
            stopOnError.setSelected(s.stopOnError);
            ipWarn.setValue(s.ipWarnLimit);
            dial.setValue(s.dialMs);
            keyWait.setValue(s.keyWaitMs);
            maxDialing.setValue(s.maxDialing);
            statsOn.setSelected(s.statsOn);
            statsDays.setValue(s.statsDays);
        } finally {
            loading = false;
        }
        changed();
    }

    private Settings edited() {
        return new Settings(gameJar.getText().trim(), (Integer) gap.getValue(), stopOnError.isSelected(),
            (Integer) ipWarn.getValue(), (Integer) dial.getValue(), (Integer) keyWait.getValue(),
            (Integer) maxDialing.getValue(), (Integer) maxSlots.getValue(), statsOn.isSelected(),
            (Integer) statsDays.getValue());
    }

    boolean dirty() {
        Settings a = host.settings();
        Settings b = edited();
        return !(a.gameJar.equals(b.gameJar) && a.maxSlots == b.maxSlots && a.loginGapMs == b.loginGapMs
            && a.stopOnError == b.stopOnError && a.ipWarnLimit == b.ipWarnLimit && a.dialMs == b.dialMs
            && a.keyWaitMs == b.keyWaitMs && a.maxDialing == b.maxDialing && a.statsOn == b.statsOn
            && a.statsDays == b.statsDays);
    }

    private void changed() {
        if (loading) return;
        boolean d = dirty();
        save.setEnabled(d);
        revert.setEnabled(d);
        dirtyText.setText(d ? "Có thay đổi chưa lưu" : " ");
        dirtyText.setForeground(Theme.waitColor());
        dirtyText.setIcon(d ? Icons.icon(Icons.WARN, 14, Theme.waitColor()) : null);
    }

    private void saveNow() {
        if (host.save(edited())) {
            changed();
            host.saved("Đã lưu cài đặt.");
        }
    }

    /** Scrolls to a section (palette: "Cài đặt: Hiệu năng"). */
    void showSection(String name) {
        JComponent h = sections.get(name);
        if (h == null) return;
        javax.swing.SwingUtilities.invokeLater(() -> {
            Rectangle r = h.getBounds();
            r.height = form.getVisibleRect().height;
            form.scrollRectToVisible(r);
        });
    }

    private void countIcons() {
        Path d = dev.taipt.manager.store.ItemIcons.dir();
        new javax.swing.SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() {
                if (d == null) return "chưa có";
                try (java.util.stream.Stream<Path> s = java.nio.file.Files.list(d)) {
                    return s.count() + " icon";
                } catch (java.io.IOException e) {
                    return "chưa có";
                }
            }

            @Override
            protected void done() {
                try {
                    iconCount.setText(get());
                } catch (Exception ignored) {
                    iconCount.setText("chưa có");
                }
            }
        }.execute();
    }

    private void measure() {
        int inGame = host.gameSlots();
        int max = (Integer) maxSlots.getValue();
        new javax.swing.SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() {
                return jvmText(inGame, max);
            }

            @Override
            protected void done() {
                try {
                    jvm.setText(get());
                } catch (Exception e) {
                    jvm.setText("Không đọc được số đo heap: " + e);
                }
            }
        }.execute();
    }

    private static final long MB = 1024L * 1024L;

    /** How many slots this JVM can hold and how to give it more heap, measured on the running manager. */
    static String jvmText(int inGame, int maxSlots) {
        Runtime rt = Runtime.getRuntime();
        long used = usedAfterGc();
        if (used < 0) used = (rt.totalMemory() - rt.freeMemory()) / MB;
        long max = rt.maxMemory() / MB;
        String xmx = "";
        for (String a : ManagementFactory.getRuntimeMXBean().getInputArguments()) {
            if (a.startsWith("-Xmx")) xmx = a;
        }
        StringBuilder t = new StringBuilder();
        t.append("Heap tối đa của JVM: ").append(max).append(" MB")
            .append(xmx.isEmpty() ? " (mặc định của Java, thường 1/4 RAM máy)" : " (" + xmx + ")").append('\n');
        t.append("Đang dùng sau GC: ").append(used).append(" MB với ").append(inGame).append(" slot đang chạy game\n");
        if (inGame > 0) {
            long per = Math.max(1, used / inGame); // includes the manager itself: errs on the safe side
            long fit = max * 8 / 10 / per; // keep 20 % for GC headroom
            t.append("Ước tính mỗi slot: ~").append(per).append(" MB → heap hiện tại chứa được khoảng ").append(fit)
                .append(" slot\n");
            long need = (per * maxSlots * 10 / 8 + 255) / 256 * 256;
            t.append("Để chạy ").append(maxSlots).append(" slot cần khoảng -Xmx").append(need).append("m\n");
        } else {
            t.append("Chưa có slot nào chạy game: đăng nhập vài tài khoản rồi bấm Đo lại để đo heap mỗi slot.\n");
        }
        t.append('\n');
        t.append("Tăng số tài khoản chạy cùng lúc:\n");
        t.append("1. Mục Chung → \"Số slot\" (giới hạn của manager, mặc định 10).\n");
        t.append("2. Nếu heap không đủ, khởi động lại manager với -Xmx lớn hơn:\n");
        t.append("   ./gradlew runManager -Pxmx=4g\n");
        t.append("   java -Xmx4g -jar build/libs/manager.jar build/libs/game.jar\n");
        t.append("3. Mỗi slot còn tốn CPU: bật thẻ \"Cấu hình đồ hoạ\" (xoá đồ hoạ, độ dài khung hình ≥ 40 ms)\n");
        t.append("   cho các slot treo lâu.\n");
        t.append("4. Server giới hạn số tài khoản theo IP (không công bố): nhiều tài khoản nên dùng proxy.");
        return t.toString();
    }

    /** MB in use after the last GC (sum of the pools' collection usage), or -1 when no pool reports one yet. */
    private static long usedAfterGc() {
        long sum = 0;
        boolean any = false;
        for (java.lang.management.MemoryPoolMXBean p : ManagementFactory.getMemoryPoolMXBeans()) {
            java.lang.management.MemoryUsage u = p.getType() == java.lang.management.MemoryType.HEAP ? p.getCollectionUsage() : null;
            if (u != null && u.getUsed() > 0) {
                sum += u.getUsed();
                any = true;
            }
        }
        return any ? sum / MB : -1;
    }

    /**
     * "Nhập thư mục icon…" off the Swing thread (docs/design/control-manager.md 2.9): a SwingWorker copies the files,
     * a progress window with Huỷ follows it, and done gets the number added (-1 on error, already reported) on the
     * Swing thread.
     */
    static javax.swing.SwingWorker<Integer, int[]> importIcons(Component owner, Path from, java.util.function.IntConsumer done) {
        javax.swing.ProgressMonitor pm = new javax.swing.ProgressMonitor(owner, "Nhập icon từ " + from.getFileName(), "",
            0, 100);
        pm.setMillisToDecideToPopup(300);
        javax.swing.SwingWorker<Integer, int[]> w = new javax.swing.SwingWorker<Integer, int[]>() {
            @Override
            protected Integer doInBackground() throws Exception {
                return dev.taipt.manager.store.ItemIcons.importFolder(from, (seen, total) -> publish(new int[] {seen, total}),
                    () -> isCancelled() || pm.isCanceled());
            }

            @Override
            protected void process(java.util.List<int[]> chunks) {
                int[] last = chunks.get(chunks.size() - 1);
                pm.setMaximum(Math.max(1, last[1]));
                pm.setProgress(last[0]);
                pm.setNote(last[0] + "/" + last[1] + " file");
            }

            @Override
            protected void done() {
                pm.close();
                int n = -1;
                try {
                    n = get();
                } catch (Exception ex) {
                    javax.swing.JOptionPane.showMessageDialog(owner, "Không đọc được thư mục: " + ex.getMessage());
                }
                done.accept(n);
            }
        };
        w.execute();
        return w;
    }

    /** The form: label and field rows, notes, section titles; fills the width, scrolls down. */
    private static final class Form extends JPanel implements Scrollable {
        private int y;

        Form() {
            super(new GridBagLayout());
            setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S4, Theme.S4));
        }

        GridBagConstraints full() {
            GridBagConstraints c = new GridBagConstraints();
            c.gridy = y++;
            c.gridwidth = 2;
            c.fill = GridBagConstraints.HORIZONTAL;
            c.weightx = 1;
            c.anchor = GridBagConstraints.WEST;
            return c;
        }

        void row(String label, JComponent field) {
            GridBagConstraints c = new GridBagConstraints();
            c.gridy = y++;
            c.anchor = GridBagConstraints.WEST;
            c.insets = new Insets(3, 0, 3, Theme.S4);
            JLabel l = new JLabel(label);
            l.setPreferredSize(new Dimension(300, l.getPreferredSize().height));
            add(l, c);
            c.gridx = 1;
            c.weightx = 1;
            c.fill = GridBagConstraints.HORIZONTAL;
            add(field, c);
        }

        void note(String text) {
            GridBagConstraints c = new GridBagConstraints();
            c.gridy = y++;
            c.gridx = 1;
            c.anchor = GridBagConstraints.WEST;
            c.insets = new Insets(0, Theme.S2, Theme.S2, 0);
            JLabel l = new JLabel("<html><div style='width:520px'>" + text + "</div></html>");
            Theme.mute(l);
            add(l, c);
        }

        void end() {
            GridBagConstraints c = full();
            c.weighty = 1;
            add(new JLabel(), c);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle r, int o, int d) {
            return 24;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle r, int o, int d) {
            return r.height;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}
