package dev.taipt.manager.ui.stats;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Rectangle;
import java.io.BufferedWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntFunction;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.Scrollable;
import javax.swing.SpinnerDateModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModProfile;
import dev.taipt.manager.stats.StatRow;
import dev.taipt.manager.stats.StatsQuery;
import dev.taipt.manager.stats.StatsService;
import dev.taipt.manager.store.ItemNames;
import dev.taipt.manager.store.MapNames;
import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Privacy;
import dev.taipt.manager.ui.Theme;
import dev.taipt.manager.ui.WrapLayout;

/**
 * Thống kê (docs/design/stats-dashboard.md 5): one filter row (accounts or a group, a range, a feature, Làm mới,
 * Xuất CSV) above KPI tiles with the change against the period just before, six charts in a grid of two columns (one
 * when narrow) and three sortable tables (by map and zone, by combat variant, drops). The figures are read and summed
 * on manager-stats (StatsQuery); this panel only paints them. While shown it reads again every 60 s. Accounts are
 * named as the privacy mode says. Swing thread only.
 */
public final class StatsPanel extends JPanel {
    public interface Host {
        StatsService stats();

        List<Account> accounts();

        List<ModProfile> profiles();

        /** Whether Ghi thống kê chơi is on. */
        boolean recording();

        /** Cài đặt → Thống kê. */
        void openSettings();

        /** A short confirmation (toast). */
        void saved(String message);
    }

    static final String[] RANGES = {"Hôm nay", "7 ngày", "30 ngày", "Tháng này", "Tuỳ chọn"};
    static final String[] FEATURES = {"", StatRow.FARM, StatRow.EVENT, StatRow.BOSS, StatRow.IDLE};
    static final String[] FEATURE_NAMES = {"Mọi tính năng", "Tàn sát", "Săn sự kiện", "Auto boss", "Khác (đứng, đi map)"};
    private static final String[] BUDGET = {"Đánh", "Chờ hồi chiêu", "Chờ quái hồi", "Di chuyển", "Nhặt", "Đổi khu",
        "Hồi máu", "Khác"};
    private static final int[] BUDGET_COL = {StatRow.T_ATTACK, StatRow.T_COOLDOWN, StatRow.T_RESPAWN, StatRow.T_TRAVEL,
        StatRow.T_PICK, StatRow.T_HOP, StatRow.T_RECOVER, StatRow.T_OTHER};

    private final Host host;
    private final ZoneId zone;
    private final JComboBox<Choice> who = new JComboBox<>();
    private final JToggleButton[] range = new JToggleButton[RANGES.length];
    private final JSpinner from = dateSpinner();
    private final JSpinner to = dateSpinner();
    private final JPanel custom = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S1, 0));
    private final JComboBox<String> feature = new JComboBox<>(FEATURE_NAMES);
    private final JButton export = new JButton("Xuất CSV…", Icons.icon(Icons.EXPORT, 14));
    private final JButton reload = new JButton(Icons.icon(Icons.REFRESH, 14));
    private final JPanel offBand = new JPanel(new BorderLayout(Theme.S2, 0));
    private final JLabel status = Theme.note(" ");
    private final JPanel tiles = new WidthPanel(new WrapLayout(FlowLayout.LEFT, Theme.S2, Theme.S2));
    private final XYChart tnChart = new XYChart(XYChart.Mode.LINE);
    private final XYChart hitChart = new XYChart(XYChart.Mode.STACK);
    private final XYChart budgetChart = new XYChart(XYChart.Mode.STACK);
    private final XYChart bossChart = new XYChart(XYChart.Mode.STACK);
    private final EventStrip events = new EventStrip();
    private final HeatMap heat = new HeatMap();
    private final List<ChartCard> cards = new ArrayList<>();
    private final MapTable byMap = new MapTable(false);
    private final MapTable byVariant = new MapTable(true);
    private final DropTable drops = new DropTable();
    private final AtomicInteger generation = new AtomicInteger();
    private final Timer live = new Timer(60_000, e -> reload());
    private final JPanel head = new WidthPanel(new FlowLayout()); // BoxLayout set in the constructor
    private final Content content = new Content();
    private StatsQuery.StatsView view;
    private String shownKey = "";
    private List<String> labels = Collections.emptyList();
    private boolean filling;

    public StatsPanel(Host host, ZoneId zone) {
        super(new BorderLayout());
        this.host = host;
        this.zone = zone;
        setBackground(Theme.bg());

        JLabel title = new JLabel("Thống kê");
        title.setFont(title.getFont().deriveFont(Font.BOLD, Theme.pt(18f)));
        ButtonGroup rg = new ButtonGroup();
        JPanel ranges = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        ranges.setOpaque(false);
        for (int i = 0; i < RANGES.length; i++) {
            JToggleButton b = new JToggleButton(RANGES[i]);
            b.putClientProperty("JButton.buttonType", "segmented");
            b.putClientProperty("JButton.segmentPosition", i == 0 ? "first" : i == RANGES.length - 1 ? "last" : "middle");
            rg.add(b);
            range[i] = b;
            ranges.add(b);
            b.addActionListener(e -> {
                custom.setVisible(range[4].isSelected());
                Theme.remember("stats.range", String.valueOf(indexOfRange()));
                reload();
            });
        }
        int saved = parse(Theme.recall("stats.range", "1"), 1);
        range[Math.max(0, Math.min(RANGES.length - 1, saved))].setSelected(true);
        from.setValue(Date.from(LocalDate.now(zone).minusDays(13).atStartOfDay(zone).toInstant()));
        to.setValue(Date.from(LocalDate.now(zone).atStartOfDay(zone).toInstant()));
        custom.setOpaque(false);
        custom.add(new JLabel("Từ"));
        custom.add(from);
        custom.add(new JLabel("đến"));
        custom.add(to);
        custom.setVisible(range[4].isSelected());
        from.addChangeListener(e -> reload());
        to.addChangeListener(e -> reload());
        who.addActionListener(e -> {
            if (!filling) reload();
        });
        who.getAccessibleContext().setAccessibleName("Tài khoản hoặc nhóm");
        feature.addActionListener(e -> reload());
        feature.getAccessibleContext().setAccessibleName("Tính năng");
        reload.setToolTipText("Đọc lại số liệu");
        reload.getAccessibleContext().setAccessibleName("Làm mới");
        reload.addActionListener(e -> reload());
        export.setToolTipText("Số liệu của khoảng đang chọn, theo giờ (theo phút khi xem một ngày), tên tài khoản như đang"
            + " hiện");
        export.addActionListener(e -> exportCsv());

        JPanel filters = new WidthPanel(new WrapLayout(FlowLayout.LEFT, Theme.S2, Theme.S1));
        filters.setOpaque(false);
        filters.add(who);
        filters.add(ranges);
        filters.add(custom);
        filters.add(feature);
        filters.add(reload);
        filters.add(export);

        offBand.setBackground(Theme.tint(Theme.waitColor()));
        offBand.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S3, Theme.S2, Theme.S3));
        JLabel offText = new JLabel("Chưa bật ghi thống kê: số liệu chỉ có từ lúc bật. Dữ liệu chỉ lưu trên máy này.",
            Icons.icon(Icons.WARN, 14, Theme.waitColor()), SwingConstants.LEFT);
        JButton turnOn = new JButton("Bật trong Cài đặt");
        turnOn.addActionListener(e -> host.openSettings());
        offBand.add(offText, BorderLayout.CENTER);
        offBand.add(turnOn, BorderLayout.EAST);

        head.setLayout(new javax.swing.BoxLayout(head, javax.swing.BoxLayout.Y_AXIS));
        head.setOpaque(false);
        head.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S2, Theme.S4));
        for (JComponent c : new JComponent[] {title, filters, offBand, status}) {
            c.setAlignmentX(LEFT_ALIGNMENT);
            head.add(c);
        }

        tiles.setOpaque(false);
        configureCharts();
        JPanel grid = new WidthPanel(new Columns(Theme.px(1000), Theme.S3));
        grid.setOpaque(false);
        for (ChartCard c : cards) grid.add(c);

        JTabbedPane tables = new JTabbedPane();
        tables.addTab("Theo map và khu", byMap.scroll());
        tables.addTab("Theo biến thể đánh", byVariant.scroll());
        tables.addTab("Vật phẩm nhặt", drops.scroll());
        tables.setPreferredSize(new Dimension(Theme.px(900), Theme.px(320)));
        tables.setMaximumSize(new Dimension(Integer.MAX_VALUE, Theme.px(320)));

        content.setLayout(new javax.swing.BoxLayout(content, javax.swing.BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(0, Theme.S4, Theme.S4, Theme.S4));
        content.setOpaque(false);
        for (JComponent c : new JComponent[] {tiles, grid, tables}) {
            c.setAlignmentX(LEFT_ALIGNMENT);
            content.add(c);
            content.add(javax.swing.Box.createVerticalStrut(Theme.S3));
        }
        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(24);
        scroll.getViewport().setOpaque(false);
        scroll.setOpaque(false);
        add(head, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        addHierarchyListener(e -> {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) == 0) return;
            if (isShowing()) {
                fillChoices();
                reload();
                live.start();
            } else {
                live.stop();
            }
        });
        fillChoices();
    }

    private static JSpinner dateSpinner() {
        JSpinner s = new JSpinner(new SpinnerDateModel());
        s.setEditor(new JSpinner.DateEditor(s, "dd/MM/yyyy"));
        return s;
    }

    private int indexOfRange() {
        for (int i = 0; i < range.length; i++) {
            if (range[i].isSelected()) return i;
        }
        return 1;
    }

    /** Accounts and groups changed, or the privacy mode: the choices again, the same one kept. */
    public void accountsChanged() {
        fillChoices();
        if (isShowing()) reload();
    }

    private static final class Choice {
        final String key;
        final String text;
        final List<String> ids;

        Choice(String key, String text, List<String> ids) {
            this.key = key;
            this.text = text;
            this.ids = ids;
        }

        @Override
        public String toString() {
            return text;
        }
    }

    private void fillChoices() {
        Choice was = (Choice) who.getSelectedItem();
        String key = was != null ? was.key : Theme.recall("stats.who", "*");
        filling = true;
        try {
            who.removeAllItems();
            List<Account> accounts = host.accounts();
            List<String> all = new ArrayList<>();
            for (Account a : accounts) all.add(a.id);
            who.addItem(new Choice("*", "Mọi tài khoản (" + accounts.size() + ")", all));
            for (ModProfile p : host.profiles()) {
                List<String> ids = new ArrayList<>();
                for (Account a : accounts) {
                    if (p.id.equals(a.profileId)) ids.add(a.id);
                }
                if (!ids.isEmpty()) who.addItem(new Choice("g:" + p.id, "Nhóm " + p.name + " (" + ids.size() + ")", ids));
            }
            for (Account a : accounts) {
                who.addItem(new Choice("a:" + a.id, Privacy.label(a), Collections.singletonList(a.id)));
            }
            for (int i = 0; i < who.getItemCount(); i++) {
                if (who.getItemAt(i).key.equals(key)) who.setSelectedIndex(i);
            }
        } finally {
            filling = false;
        }
    }

    StatsQuery.Filter filter() {
        LocalDate today = LocalDate.now(zone);
        LocalDate a;
        LocalDate b = today;
        switch (indexOfRange()) {
            case 0: a = today; break;
            case 2: a = today.minusDays(29); break;
            case 3: a = today.withDayOfMonth(1); break;
            case 4:
                a = Instant.ofEpochMilli(((Date) from.getValue()).getTime()).atZone(zone).toLocalDate();
                b = Instant.ofEpochMilli(((Date) to.getValue()).getTime()).atZone(zone).toLocalDate();
                if (a.isAfter(b)) {
                    LocalDate t = a;
                    a = b;
                    b = t;
                }
                if (b.isAfter(a.plusDays(400))) a = b.minusDays(400);
                break;
            default: a = today.minusDays(6);
        }
        Choice c = (Choice) who.getSelectedItem();
        List<String> ids = c != null ? c.ids : Collections.<String>emptyList();
        return new StatsQuery.Filter(ids, a, b, FEATURES[Math.max(0, feature.getSelectedIndex())]);
    }

    /** Reads the figures again off the Swing thread; an answer to an older filter is dropped. */
    public void reload() {
        if (filling) return;
        offBand.setVisible(!host.recording());
        Choice c = (Choice) who.getSelectedItem();
        if (c != null) Theme.remember("stats.who", c.key);
        StatsQuery.Filter f = filter();
        List<String> names = accountLabels(f.accounts);
        int gen = generation.incrementAndGet();
        status.setText("Đang đọc số liệu…");
        StatsService s = host.stats();
        s.submit(() -> {
            StatsQuery.StatsView v;
            String err = null;
            try {
                v = StatsQuery.run(s.accountsDir(), f, s.zone());
            } catch (Exception e) {
                v = null;
                err = String.valueOf(e);
            }
            StatsQuery.StatsView done = v;
            String why = err;
            SwingUtilities.invokeLater(() -> {
                if (gen != generation.get()) return;
                if (done == null) {
                    status.setText("Không đọc được số liệu: " + why);
                    return;
                }
                show(done, names);
            });
            return null;
        });
    }

    private List<String> accountLabels(List<String> ids) {
        Map<String, String> byId = new LinkedHashMap<>();
        for (Account a : host.accounts()) byId.put(a.id, Privacy.label(a));
        List<String> out = new ArrayList<>();
        for (String id : ids) out.add(byId.getOrDefault(id, "TK"));
        return out;
    }

    /** Paints a finished query (also for the screenshots of tests). */
    void show(StatsQuery.StatsView v, List<String> accountNames) {
        StatsQuery.Filter f = v.filter;
        String key = f.accounts + " " + f.from + " " + f.to + " " + f.feature;
        boolean other = !key.equals(shownKey); // a new filter starts at the top; a live reload keeps the place
        shownKey = key;
        view = v;
        labels = accountNames;
        String span = f.days() == 1 ? DAY.format(f.from) : DAY.format(f.from) + " – " + DAY.format(f.to);
        status.setText(span + " · " + accountNames.size() + " tài khoản · " + Viz.hours(v.total.v[StatRow.MS])
            + " trong game" + (v.daysWithoutEvents > 0 ? " · " + v.daysWithoutEvents
            + " ngày cũ chỉ còn số gộp (không còn từng sự kiện)" : ""));
        fillTiles(v);
        fillCharts(v);
        byMap.set(v.byMap);
        byVariant.set(v.byVariant);
        drops.set(v.drops);
        for (ChartCard c : cards) c.refresh();
        revalidate();
        repaint();
        if (other) SwingUtilities.invokeLater(() -> content.scrollRectToVisible(new Rectangle(0, 0, 1, 1)));
    }

    // ---- tiles -------------------------------------------------------------------------------------------------

    private void fillTiles(StatsQuery.StatsView v) {
        tiles.removeAll();
        StatRow a = v.total;
        StatRow b = v.previous;
        String vs = v.filter.days() == 1 ? "so với hôm qua" : "so với " + v.filter.days() + " ngày trước";
        if (a.v[StatRow.MS] == 0) vs = "";
        tiles.add(tile("TN mỗi giờ chơi", Viz.compact(a.perHour(StatRow.TN)), a.perHour(StatRow.TN),
            b.perHour(StatRow.TN), true, vs, Viz.exact(Math.round(a.perHour(StatRow.TN))) + " TN/giờ"));
        tiles.add(tile("Tổng TN", Viz.compact(a.v[StatRow.TN]), a.v[StatRow.TN], b.v[StatRow.TN], true, vs,
            Viz.exact(a.v[StatRow.TN]) + " TN, sức mạnh +" + Viz.exact(a.v[StatRow.SM])));
        tiles.add(tile("Đòn trúng mỗi phút", Viz.dec(a.perMinute(StatRow.LANDED), 1), a.perMinute(StatRow.LANDED),
            b.perMinute(StatRow.LANDED), true, vs, Viz.exact(a.v[StatRow.LANDED]) + " đòn trúng"));
        tiles.add(tile("Gói đánh trúng", Viz.percent(a.ratio(StatRow.LANDED, StatRow.ATK)),
            a.ratio(StatRow.LANDED, StatRow.ATK), b.ratio(StatRow.LANDED, StatRow.ATK), true, vs,
            Viz.exact(a.v[StatRow.LANDED]) + " / " + Viz.exact(a.v[StatRow.ATK]) + " gói đánh quái"));
        tiles.add(tile("Quái hạ", Viz.compact(a.v[StatRow.KILLS]), a.v[StatRow.KILLS], b.v[StatRow.KILLS], true, vs,
            Viz.exact(a.v[StatRow.LAST_HITS]) + " đòn cuối của mình"));
        tiles.add(tile("Boss hạ", Viz.compact(a.v[StatRow.B_KILLED]), a.v[StatRow.B_KILLED], b.v[StatRow.B_KILLED], true,
            vs, Viz.exact(a.v[StatRow.B_OWN]) + " đòn cuối của mình"));
        tiles.add(tile("Chết", Viz.compact(a.v[StatRow.DEATHS]), a.v[StatRow.DEATHS], b.v[StatRow.DEATHS], false, vs,
            Viz.dec(a.perHour(StatRow.DEATHS), 2) + " lần/giờ"));
        tiles.add(tile("Mất kết nối", Viz.compact(a.v[StatRow.DISC]), a.v[StatRow.DISC], b.v[StatRow.DISC], false, vs,
            Viz.exact(a.v[StatRow.LOGINS]) + " lần vào game"));
        tiles.add(tile("Giờ trong game", Viz.hours(a.v[StatRow.MS]), a.v[StatRow.MS], b.v[StatRow.MS], true, vs,
            "Người chơi cùng khu TB " + Viz.dec(a.mean(StatRow.PLAYER_MS), 1)));
    }

    /** A stat tile: label, value, the change against the period before (arrow, sign, and whether that is good). */
    private static JComponent tile(String label, String value, double now, double before, boolean upGood, String vs,
                                   String detail) {
        boolean none = vs.isEmpty(); // nothing played in the range: no change to tell
        JPanel p = new JPanel(new BorderLayout(0, 2));
        p.setBackground(Theme.surface());
        p.setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 1, 1, 1),
            BorderFactory.createEmptyBorder(Theme.S2, Theme.S3, Theme.S2, Theme.S3)));
        JLabel l = Theme.note(label);
        JLabel v = new JLabel(value);
        v.setFont(v.getFont().deriveFont(Font.BOLD, Theme.pt(22f)));
        JLabel d = new JLabel(none ? "Chưa chơi trong khoảng này" : delta(now, before, upGood) + " " + vs);
        d.setFont(d.getFont().deriveFont(Font.PLAIN, Theme.pt(11f)));
        d.setForeground(before == now || before == 0 && now == 0 ? Theme.muted()
            : (now > before) == upGood ? Theme.ok() : Theme.err());
        if (before == 0 && now != 0 || none) d.setForeground(Theme.muted());
        JPanel south = new JPanel(new BorderLayout());
        south.setOpaque(false);
        south.add(d, BorderLayout.NORTH);
        south.add(Theme.note(detail), BorderLayout.SOUTH);
        p.add(l, BorderLayout.NORTH);
        p.add(v, BorderLayout.CENTER);
        p.add(south, BorderLayout.SOUTH);
        p.setToolTipText(label + ": " + value + " · " + detail);
        p.getAccessibleContext().setAccessibleName(label + " " + value + ", " + delta(now, before, upGood) + " " + vs);
        Dimension pref = p.getPreferredSize();
        p.setPreferredSize(new Dimension(Math.max(Theme.px(176), pref.width), pref.height));
        return p;
    }

    static String delta(double now, double before, boolean upGood) {
        if (before == 0 && now == 0) return "= không đổi";
        if (before == 0) return "mới";
        double r = (now - before) / Math.abs(before);
        if (Math.abs(r) < 0.005) return "= không đổi";
        return (r > 0 ? "▲ +" : "▼ −") + Viz.percent(Math.abs(r));
    }

    // ---- charts ------------------------------------------------------------------------------------------------

    private void configureCharts() {
        tnChart.setFormats(Viz::compact, Viz::compact, "TN/giờ");
        tnChart.setExact(v -> Viz.exact(Math.round(v)));
        hitChart.setFormats(Viz::compact, v -> Viz.dec(v, 1), "/phút");
        budgetChart.setFormats(v -> Viz.dec(v, 0) + " %", v -> Viz.dec(v, 1) + " %", "");
        budgetChart.setFixedMax(100);
        bossChart.setFormats(v -> Viz.dec(v, 0), v -> Viz.dec(v, 0), "");
        tnChart.setEmptyText("Chưa có số liệu: bật Ghi thống kê chơi rồi vào game.");
        budgetChart.setEmptyText("Chưa có giờ nào của Tàn sát hay Săn sự kiện trong khoảng này.");
        bossChart.setEmptyText("Chưa hạ boss nào trong khoảng này.");
        cards.add(new ChartCard("TN mỗi giờ chơi", "Tổng TN chia số giờ trong game của từng khoảng; chỗ trống: không chơi",
            tnChart, tnChart::table));
        cards.add(new ChartCard("Đòn đánh mỗi phút", "Đòn trúng và đòn phí của Tàn sát mỗi phút trong game", hitChart,
            hitChart::table));
        cards.add(new ChartCard("Thời gian theo việc", "Phần trăm thời gian của Tàn sát và Săn sự kiện mỗi ngày",
            budgetChart, budgetChart::table));
        cards.add(new ChartCard("Boss hạ", "Boss mỗi ngày: đòn cuối của mình và của người khác hoặc không rõ", bossChart,
            bossChart::table));
        cards.add(new ChartCard("Chết, mất kết nối, đăng nhập", "Từng lần, theo thời gian; rê chuột để xem tài khoản và map",
            events, events::table));
        cards.add(new ChartCard("TN mỗi giờ theo giờ và thứ", "Giờ nào trong tuần cho TN/giờ cao nhất; ô viền: không chơi",
            heat, heat::table));
    }

    private void fillCharts(StatsQuery.StatsView v) {
        List<StatRow> s = v.series;
        int n = s.size();
        double[] x = new double[n];
        double[] w = new double[n];
        double[] tn = new double[n];
        double[] landed = new double[n];
        double[] wasted = new double[n];
        for (int i = 0; i < n; i++) {
            StatRow r = s.get(i);
            x[i] = r.t;
            w[i] = r.v[StatRow.MS];
            boolean played = r.v[StatRow.MS] > 0;
            tn[i] = played ? r.perHour(StatRow.TN) : Double.NaN;
            boolean farmed = played && (r.v[StatRow.LANDED] + r.v[StatRow.WASTED] > 0);
            landed[i] = farmed ? r.perMinute(StatRow.LANDED) : Double.NaN;
            wasted[i] = farmed ? r.perMinute(StatRow.WASTED) : Double.NaN;
        }
        IntFunction<String> lab = i -> label(s.get(i).t, v.res);
        tnChart.setData(new String[] {"TN/giờ"}, new int[] {0}, x, new double[][] {tn}, w, lab);
        tnChart.setAxisLabels(i -> axis(s, i, v.res));
        hitChart.setData(new String[] {"Trúng", "Phí"}, new int[] {0, 1}, x, new double[][] {landed, wasted}, w, lab);
        hitChart.setAxisLabels(i -> axis(s, i, v.res));
        hitChart.setExtra(i -> {
            StatRow r = s.get(i);
            List<Viz.Line> l = new ArrayList<>();
            l.add(new Viz.Line(null, "trong đó quái sắp chết", Viz.dec(r.perMinute(StatRow.W_LOW), 1)));
            l.add(new Viz.Line(null, "trong đó bị tranh", Viz.dec(r.perMinute(StatRow.W_CONT), 1)));
            l.add(new Viz.Line(null, "Gói đánh quái", Viz.dec(r.perMinute(StatRow.ATK), 1)));
            return l;
        });

        // per day (per bucket when the range is one day)
        List<StatRow> d = v.filter.days() == 1 ? v.series : v.days;
        StatsQuery.Resolution dres = v.filter.days() == 1 ? v.res : StatsQuery.Resolution.DAY;
        int m = d.size();
        double[] dx = new double[m];
        double[] dw = new double[m];
        double[][] budget = new double[BUDGET.length][m];
        double[] own = new double[m];
        double[] other = new double[m];
        for (int i = 0; i < m; i++) {
            StatRow r = d.get(i);
            dx[i] = r.t;
            long all = 0;
            for (int c : BUDGET_COL) all += r.v[c];
            dw[i] = all;
            for (int k = 0; k < BUDGET.length; k++) budget[k][i] = all > 0 ? r.v[BUDGET_COL[k]] * 100.0 / all : Double.NaN;
            own[i] = r.v[StatRow.B_OWN];
            other[i] = r.v[StatRow.B_KILLED] - r.v[StatRow.B_OWN];
        }
        IntFunction<String> dlab = i -> label(d.get(i).t, dres);
        int[] slots = new int[BUDGET.length];
        for (int k = 0; k < slots.length; k++) slots[k] = k;
        budgetChart.setData(BUDGET, slots, dx, budget, dw, dlab);
        budgetChart.setAxisLabels(i -> axis(d, i, dres));
        bossChart.setData(new String[] {"Đòn cuối của mình", "Người khác / không rõ"}, new int[] {0, 1}, dx,
            new double[][] {own, other}, null, dlab);
        bossChart.setAxisLabels(i -> axis(d, i, dres));
        bossChart.setExtra(i -> {
            StatRow r = d.get(i);
            List<Viz.Line> l = new ArrayList<>();
            l.add(new Viz.Line(null, "Boss sự kiện thấy", Viz.exact(r.v[StatRow.B_FOUND])));
            l.add(new Viz.Line(null, "Quái sự kiện hạ", Viz.exact(r.v[StatRow.EV_KILLS])));
            return l;
        });
        events.setData(v.marks, v.rangeStart, v.rangeEnd, i -> i < labels.size() ? labels.get(i) : "TK",
            MapNames::label, t -> FULL.format(LocalDateTime.ofInstant(Instant.ofEpochMilli(t), zone)));
        heat.setData(v.heatTn, v.heatMs);
    }

    private static final String[] DOW = {"T2", "T3", "T4", "T5", "T6", "T7", "CN"};
    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DM = DateTimeFormatter.ofPattern("dd/MM");
    private static final DateTimeFormatter HM = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter FULL = DateTimeFormatter.ofPattern("dd/MM HH:mm");

    /** "T3 04/11 14:00", or "T3 04/11" for a day. */
    private String label(long t, StatsQuery.Resolution res) {
        LocalDateTime d = LocalDateTime.ofInstant(Instant.ofEpochMilli(t), zone);
        String day = DOW[d.getDayOfWeek().getValue() - DayOfWeek.MONDAY.getValue()] + " " + DM.format(d);
        return res == StatsQuery.Resolution.DAY ? day : day + " " + HM.format(d);
    }

    /** Axis names: hours for one day, days otherwise; "" where the bucket starts nothing worth naming. */
    private String axis(List<StatRow> rows, int i, StatsQuery.Resolution res) {
        LocalDateTime d = LocalDateTime.ofInstant(Instant.ofEpochMilli(rows.get(i).t), zone);
        if (res == StatsQuery.Resolution.TEN_MIN) return d.getMinute() == 0 && d.getHour() % 3 == 0 ? HM.format(d) : "";
        if (res == StatsQuery.Resolution.HOUR) return d.getHour() == 0 ? DM.format(d) : "";
        return DM.format(d);
    }

    // ---- tables ------------------------------------------------------------------------------------------------

    /** Numbers stay numbers in the model (the sorter compares them), formatted when drawn. */
    private abstract static class NumTable extends AbstractTableModel {
        final JTable table = new JTable(this) {
            @Override
            public boolean getScrollableTracksViewportWidth() {
                // fill a wide page; on a narrow one keep readable columns and scroll inside the table only
                return getParent() == null || getPreferredSize().width < getParent().getWidth();
            }
        };

        NumTable() {
            table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
            addTableModelListener(e -> {
                if (e.getFirstRow() == javax.swing.event.TableModelEvent.HEADER_ROW) fitHeaders();
            });
            table.setAutoCreateRowSorter(false);
            table.setRowSorter(new TableRowSorter<>(this));
            table.setFillsViewportHeight(true);
            table.setDefaultRenderer(Double.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
                    super.getTableCellRendererComponent(t, v, sel, focus, r, c);
                    setHorizontalAlignment(SwingConstants.RIGHT);
                    setText(format(t.convertColumnIndexToModel(c), (Double) v));
                    return this;
                }
            });
            table.setFont(table.getFont().deriveFont(Theme.pt(12f)));
        }

        abstract String format(int col, Double v);

        /** Each column at least as wide as its header (and the first, the name, wider). */
        void fitHeaders() {
            if (table.getColumnCount() != getColumnCount()) table.createDefaultColumnsFromModel(); // built before the subclass
            java.awt.FontMetrics fm = table.getFontMetrics(table.getFont());
            for (int c = 0; c < table.getColumnCount(); c++) {
                int w = fm.stringWidth(getColumnName(c)) + Theme.px(c == 0 ? 120 : 28);
                table.getColumnModel().getColumn(c).setPreferredWidth(w);
                table.getColumnModel().getColumn(c).setMinWidth(Math.min(w, Theme.px(60)));
            }
        }

        JScrollPane scroll() {
            fitHeaders();
            JScrollPane sp = new JScrollPane(table);
            sp.setBorder(BorderFactory.createEmptyBorder());
            return sp;
        }
    }

    private static final class MapTable extends NumTable {
        final boolean variants;
        List<StatRow> rows = Collections.emptyList();
        static final String[] MAP_COLS = {"Map", "Khu", "Tính năng", "Giờ chơi", "TN/giờ", "Đòn trúng/phút", "Gói trúng",
            "TN/đòn trúng", "TN/quái sống/phút", "Quái hạ/giờ", "Đòn cuối", "Người chơi TB", "Quái sống TB", "Chết",
            "Đổi khu/giờ"};
        static final String[] VAR_COLS = {"Biến thể", "Giờ chơi", "TN/giờ", "Đòn trúng/phút", "Gói trúng", "Đòn phí",
            "TN/đòn trúng", "TN/quái sống/phút", "Đòn cuối", "Chết/giờ", "FPS TB"};

        MapTable(boolean variants) {
            this.variants = variants;
        }

        void set(List<StatRow> r) {
            rows = r;
            fireTableDataChanged();
        }

        @Override
        public int getRowCount() {
            return rows == null ? 0 : rows.size(); // asked by the sorter before the field is set
        }

        @Override
        public int getColumnCount() {
            return variants ? VAR_COLS.length : MAP_COLS.length;
        }

        @Override
        public String getColumnName(int c) {
            return variants ? VAR_COLS[c] : MAP_COLS[c];
        }

        @Override
        public Class<?> getColumnClass(int c) {
            return c < (variants ? 1 : 3) ? String.class : Double.class;
        }

        @Override
        public Object getValueAt(int i, int c) {
            StatRow r = rows.get(i);
            if (variants) {
                switch (c) {
                    case 0: return r.variant;
                    case 1: return r.hours();
                    case 2: return r.perHour(StatRow.TN);
                    case 3: return r.perMinute(StatRow.LANDED);
                    case 4: return r.ratio(StatRow.LANDED, StatRow.ATK);
                    case 5: return r.ratio(StatRow.WASTED, StatRow.ATK);
                    case 6: return r.ratio(StatRow.TN, StatRow.LANDED);
                    case 7: return r.tnPerMobMinute();
                    case 8: return r.ratio(StatRow.LAST_HITS, StatRow.KILLS);
                    case 9: return r.perHour(StatRow.DEATHS);
                    default: return r.mean(StatRow.FPS_MS);
                }
            }
            switch (c) {
                case 0: return r.map >= 0 ? MapNames.label(r.map) : "—";
                case 1: return r.zone >= 0 ? String.valueOf(r.zone) : "—";
                case 2: return featureName(r.feature);
                case 3: return r.hours();
                case 4: return r.perHour(StatRow.TN);
                case 5: return r.perMinute(StatRow.LANDED);
                case 6: return r.ratio(StatRow.LANDED, StatRow.ATK);
                case 7: return r.ratio(StatRow.TN, StatRow.LANDED);
                case 8: return r.tnPerMobMinute();
                case 9: return r.perHour(StatRow.KILLS);
                case 10: return r.ratio(StatRow.LAST_HITS, StatRow.KILLS);
                case 11: return r.mean(StatRow.PLAYER_MS);
                case 12: return r.mean(StatRow.MOB_MS);
                case 13: return (double) r.v[StatRow.DEATHS];
                default: return r.perHour(StatRow.ZONE_CH);
            }
        }

        @Override
        String format(int c, Double v) {
            String name = getColumnName(c);
            if (name.equals("Giờ chơi")) return Viz.hours(Math.round(v * 3_600_000));
            if (name.equals("Gói trúng") || name.equals("Đòn phí") || name.equals("Đòn cuối")) return Viz.percent(v);
            if (name.equals("Chết")) return Viz.exact(Math.round(v));
            if (name.contains("TB") || name.endsWith("/phút") || name.endsWith("/giờ") && v < 100) return Viz.dec(v, 1);
            return Viz.compact(v);
        }
    }

    private static final class DropTable extends NumTable {
        List<StatsQuery.DropSum> rows = Collections.emptyList();
        static final String[] COLS = {"Vật phẩm", "Số lần nhặt", "Tổng số lượng", "Nhặt nhiều nhất ở"};

        void set(List<StatsQuery.DropSum> r) {
            rows = r;
            fireTableDataChanged();
        }

        @Override
        public int getRowCount() {
            return rows == null ? 0 : rows.size(); // asked by the sorter before the field is set
        }

        @Override
        public int getColumnCount() {
            return COLS.length;
        }

        @Override
        public String getColumnName(int c) {
            return COLS[c];
        }

        @Override
        public Class<?> getColumnClass(int c) {
            return c == 1 || c == 2 ? Double.class : String.class;
        }

        @Override
        public Object getValueAt(int i, int c) {
            StatsQuery.DropSum d = rows.get(i);
            switch (c) {
                case 0: {
                    ItemNames.Item it = ItemNames.get(d.item);
                    return (it != null ? it.name : "Vật phẩm") + " (" + d.item + ")";
                }
                case 1: return (double) d.count;
                case 2: return (double) d.qty;
                default: return d.topMap >= 0 ? MapNames.label(d.topMap) : "—";
            }
        }

        @Override
        String format(int c, Double v) {
            return Viz.exact(Math.round(v));
        }
    }

    static String featureName(String f) {
        int i = Arrays.asList(FEATURES).indexOf(f);
        return i > 0 ? FEATURE_NAMES[i] : f;
    }

    // ---- export ------------------------------------------------------------------------------------------------

    private void exportCsv() {
        StatsQuery.Filter f = filter();
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("thong-ke-" + f.from + "_" + f.to + ".csv"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File out = fc.getSelectedFile();
        Map<String, String> names = new LinkedHashMap<>();
        for (Account a : host.accounts()) names.put(a.id, Privacy.label(a));
        StatsService s = host.stats();
        s.submit(() -> {
            String msg;
            try (BufferedWriter w = Files.newBufferedWriter(out.toPath(), StandardCharsets.UTF_8)) {
                int n = StatsQuery.exportCsv(s.accountsDir(), f, s.zone(), names, MapNames::label, w);
                msg = "Đã xuất " + n + " dòng thống kê vào " + out.getName() + ".";
            } catch (Exception e) {
                msg = "Không xuất được thống kê: " + e;
            }
            String m = msg;
            SwingUtilities.invokeLater(() -> host.saved(m));
            return null;
        });
    }

    StatsQuery.StatsView view() {
        return view;
    }

    /** Tests and screenshots: a range button by index, without reading. */
    void selectRange(int i) {
        range[i].setSelected(true);
        custom.setVisible(i == 4);
    }

    /** Tests and screenshots: the "not recording" band as the setting would show it. */
    void setRecordingShown(boolean on) {
        offBand.setVisible(!on);
    }

    int contentHeight() {
        return content.getPreferredSize().height;
    }

    int headHeight() {
        return head.getPreferredSize().height;
    }

    // ---- layout ------------------------------------------------------------------------------------------------

    /**
     * A row whose height depends on its width (wrapped tiles, the chart grid): its preferred size is taken at the
     * width its parent will give it, so the first layout after a resize is already right.
     */
    private static final class WidthPanel extends JPanel {
        WidthPanel(LayoutManager l) {
            super(l);
        }

        @Override
        public Dimension getPreferredSize() {
            Container p = getParent();
            if (p != null && p.getWidth() > 0) {
                Insets in = p.getInsets();
                int w = p.getWidth() - in.left - in.right;
                if (w != getWidth()) setSize(w, Math.max(1, getHeight()));
            }
            return super.getPreferredSize();
        }

        @Override
        public Dimension getMaximumSize() {
            return new Dimension(Integer.MAX_VALUE, getPreferredSize().height); // never stretched nor squeezed
        }
    }

    /** The scrolled content follows the viewport's width (the grid decides its columns from it). */
    private static final class Content extends JPanel implements Scrollable {
        @Override
        public void setBounds(int x, int y, int w, int h) {
            boolean wider = w != getWidth();
            super.setBounds(x, y, w, h);
            if (wider) invalidate(); // heights follow the width: lay out again at the new one
        }

        /** Asked by the viewport before it sizes us: answer for the width we are about to get. */
        @Override
        public Dimension getPreferredSize() {
            Container p = getParent();
            if (p instanceof javax.swing.JViewport && p.getWidth() > 0 && p.getWidth() != getWidth()) {
                setSize(p.getWidth(), Math.max(1, getHeight()));
            }
            return super.getPreferredSize();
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
            return r.height - 48;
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

    /** Two equal columns from `wide` px of width, one below; each row as tall as its tallest card. */
    static final class Columns implements LayoutManager {
        private final int wide;
        private final int gap;

        Columns(int wide, int gap) {
            this.wide = wide;
            this.gap = gap;
        }

        private int cols(Container p) {
            int w = p.getWidth() > 0 ? p.getWidth() : p.getParent() != null ? p.getParent().getWidth() : 0;
            return w >= wide ? 2 : 1;
        }

        @Override
        public void layoutContainer(Container p) {
            Insets in = p.getInsets();
            int cols = cols(p);
            int w = p.getWidth() - in.left - in.right;
            int cw = (w - gap * (cols - 1)) / cols;
            int y = in.top;
            Component[] cs = p.getComponents();
            for (int i = 0; i < cs.length; i += cols) {
                int h = 0;
                for (int k = 0; k < cols && i + k < cs.length; k++) h = Math.max(h, cs[i + k].getPreferredSize().height);
                for (int k = 0; k < cols && i + k < cs.length; k++) {
                    cs[i + k].setBounds(in.left + k * (cw + gap), y, cw, h);
                }
                y += h + gap;
            }
        }

        @Override
        public Dimension preferredLayoutSize(Container p) {
            Insets in = p.getInsets();
            int cols = cols(p);
            Component[] cs = p.getComponents();
            int y = 0;
            int maxW = 0;
            for (int i = 0; i < cs.length; i += cols) {
                int h = 0;
                int rw = 0;
                for (int k = 0; k < cols && i + k < cs.length; k++) {
                    Dimension d = cs[i + k].getPreferredSize();
                    h = Math.max(h, d.height);
                    rw += d.width;
                }
                maxW = Math.max(maxW, rw);
                y += h + gap;
            }
            return new Dimension(maxW + in.left + in.right, Math.max(0, y - gap) + in.top + in.bottom);
        }

        @Override
        public Dimension minimumLayoutSize(Container p) {
            return new Dimension(Theme.px(320), 0);
        }

        @Override
        public void addLayoutComponent(String name, Component c) {
        }

        @Override
        public void removeLayoutComponent(Component c) {
        }
    }

    private static int parse(String s, int d) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return d;
        }
    }
}
