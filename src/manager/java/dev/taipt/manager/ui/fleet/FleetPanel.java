package dev.taipt.manager.ui.fleet;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;
import dev.taipt.manager.ui.WrapLayout;

/**
 * Tổng quan (docs/design/control-manager.md 3.2): KPI strip, alerts waiting for the user, then every account as a
 * card grid or as the C30 table (same rows), filtered by state and group. Click opens the detail drawer. Cards and
 * rows are updated in place from FleetRow keys: an unchanged account costs no repaint. Swing thread only.
 */
public final class FleetPanel extends JPanel {
    public interface Host {
        /** Opens the detail drawer on an account (and selects it). */
        void open(String accountId);

        /** Right-click menu of an account. */
        JPopupMenu menu(String accountId);

        void addAccount();

        void loginAll();
    }

    private static final String[] FILTERS = {"Mọi trạng thái", "Trong game", "Đang đăng nhập, chờ", "Có vấn đề",
        "Chưa đăng nhập"};
    private final Host host;
    private List<FleetRow> rows = new ArrayList<>();
    private final List<String> rowKeys = new ArrayList<>();
    private final JLabel title = new JLabel("Tổng quan");
    private final JPanel kpis = new JPanel(new GridLayout(1, 6, Theme.S2, 0));
    private final Map<String, JLabel[]> kpi = new LinkedHashMap<>();
    private final JPanel alerts = new JPanel();
    private final Set<String> seen = new HashSet<>();
    private final JComboBox<String> stateFilter = new JComboBox<>(FILTERS);
    private final JComboBox<String> groupFilter = new JComboBox<>();
    private final JToggleButton gridMode = Theme.tool(new JToggleButton(Icons.icon(Icons.GRID, 16)));
    private final JToggleButton tableMode = Theme.tool(new JToggleButton(Icons.icon(Icons.LIST, 16)));
    private final CardLayout views = new CardLayout();
    private final JPanel body = new JPanel(views);
    private final Grid grid = new Grid();
    private final Map<String, FleetCard> cards = new LinkedHashMap<>();
    private final RowModel model = new RowModel();
    private final JTable table = new JTable(model);
    private final TableRowSorter<RowModel> sorter = new TableRowSorter<>(model);
    private final JPanel empty = new JPanel();
    private final JLabel emptyText = new JLabel();
    private final JButton emptyAction = new JButton();
    private final JPanel head = new JPanel();
    private String selected = "";
    private boolean syncing;

    public FleetPanel(Host host) {
        super(new BorderLayout());
        this.host = host;
        title.setFont(title.getFont().deriveFont(Font.BOLD, Theme.pt(18f)));
        kpis.setOpaque(false);
        tile("in", "Trong game");
        tile("busy", "Đang đăng nhập");
        tile("err", "Lỗi");
        tile("warn", "Cảnh báo");
        tile("kph", "Quái / giờ");
        tile("tn", "TN / giờ");

        alerts.setLayout(new BoxLayout(alerts, BoxLayout.Y_AXIS));
        alerts.setOpaque(false);

        ButtonGroup modes = new ButtonGroup();
        modes.add(gridMode);
        modes.add(tableMode);
        gridMode.setToolTipText("Lưới thẻ");
        gridMode.getAccessibleContext().setAccessibleName("Lưới thẻ");
        tableMode.setToolTipText("Bảng: TN/giờ, quái/giờ, sức mạnh đệ, sắp xếp được");
        tableMode.getAccessibleContext().setAccessibleName("Bảng");
        boolean asTable = "table".equals(Theme.recall("fleet.view", "grid"));
        gridMode.setSelected(!asTable);
        tableMode.setSelected(asTable);
        gridMode.addActionListener(e -> view(false));
        tableMode.addActionListener(e -> view(true));
        stateFilter.addActionListener(e -> {
            if (!syncing) filter();
        });
        groupFilter.addActionListener(e -> {
            if (!syncing) filter();
        });
        JPanel tools = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S1, 0));
        tools.setOpaque(false);
        tools.add(gridMode);
        tools.add(tableMode);
        tools.add(javax.swing.Box.createHorizontalStrut(Theme.S3));
        tools.add(new JLabel("Lọc:"));
        tools.add(stateFilter);
        tools.add(groupFilter);

        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S2, Theme.S3));
        for (JComponent c : new JComponent[] {title, gap(), kpis, gap(), alerts, tools}) {
            c.setAlignmentX(LEFT_ALIGNMENT);
            head.add(c);
        }

        grid.setLayout(new WrapLayout(FlowLayout.LEFT, Theme.S2, Theme.S2));
        grid.setBorder(BorderFactory.createEmptyBorder(0, Theme.S1, Theme.S2, Theme.S1));
        JScrollPane gridScroll = new JScrollPane(grid);
        gridScroll.setBorder(BorderFactory.createEmptyBorder());
        gridScroll.getVerticalScrollBar().setUnitIncrement(24);

        table.setRowSorter(sorter);
        table.setRowHeight(Theme.px(28));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setDefaultRenderer(Object.class, new Cell());
        table.setDefaultRenderer(Long.class, new Cell());
        table.setAutoCreateRowSorter(false);
        int[] widths = {120, 150, 190, 110, 230, 80, 80, 100, 140};
        for (int i = 0; i < widths.length; i++) table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        for (int c = 5; c <= 7; c++) sorter.setComparator(c, (a, b) -> Long.compare((Long) a, (Long) b));
        table.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting() || syncing || table.getSelectedRow() < 0) return;
            String id = rows.get(table.convertRowIndexToModel(table.getSelectedRow())).id;
            if (!id.equals(selected)) host.open(id);
        });
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                popup(e, table.rowAtPoint(e.getPoint()) >= 0
                    ? rows.get(table.convertRowIndexToModel(table.rowAtPoint(e.getPoint()))).id : null);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                mousePressed(e);
            }
        });
        table.getInputMap(WHEN_FOCUSED).put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "open");
        table.getActionMap().put("open", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (table.getSelectedRow() >= 0) host.open(rows.get(table.convertRowIndexToModel(table.getSelectedRow())).id);
            }
        });
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(Theme.lines(1, 0, 0, 0));

        empty.setLayout(new BoxLayout(empty, BoxLayout.Y_AXIS));
        empty.setBorder(BorderFactory.createEmptyBorder(48, 0, 0, 0));
        emptyText.setFont(emptyText.getFont().deriveFont(Font.BOLD, Theme.pt(15f)));
        emptyText.setAlignmentX(CENTER_ALIGNMENT);
        emptyAction.setAlignmentX(CENTER_ALIGNMENT);
        Theme.primary(emptyAction);
        emptyAction.addActionListener(e -> {
            if (rows.isEmpty()) host.addAccount();
            else host.loginAll();
        });
        empty.add(emptyText);
        empty.add(javax.swing.Box.createVerticalStrut(Theme.S3));
        empty.add(emptyAction);

        body.add(gridScroll, "grid");
        body.add(tableScroll, "table");
        body.add(empty, "empty");
        add(head, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
        Theme.onChange(() -> {
            for (FleetCard c : cards.values()) c.recolor();
            refreshAlerts();
        });
    }

    /** The "Bắt đầu" card under the title (control-manager.md 3.6); hidden with setVisible by its owner. */
    public void setStartCard(JComponent card) {
        card.setAlignmentX(LEFT_ALIGNMENT);
        head.add(card, 2); // the card keeps its own gap below, so a hidden card leaves none
    }

    private static JComponent gap() {
        return (JComponent) javax.swing.Box.createVerticalStrut(Theme.S2);
    }

    private void tile(String key, String label) {
        JPanel t = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(Theme.surface());
                g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g.setColor(Theme.line());
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            }
        };
        t.setOpaque(false);
        t.setBorder(BorderFactory.createEmptyBorder(6, Theme.S3, 6, Theme.S3));
        JLabel name = new JLabel(label);
        Theme.mute(name);
        JLabel value = new JLabel("—");
        value.setFont(value.getFont().deriveFont(Font.BOLD, Theme.pt(20f)));
        t.add(name, BorderLayout.NORTH);
        t.add(value, BorderLayout.CENTER);
        kpi.put(key, new JLabel[] {name, value});
        kpis.add(t);
    }

    /** Mật độ Thoáng: rows this many px taller than the compact 28. */
    public void setRowExtra(int extra) {
        table.setRowHeight(Theme.px(28 + extra));
    }

    /** The detail drawer's account, highlighted in the grid and the table ("" for none). */
    public void select(String id) {
        selected = id != null ? id : "";
        for (FleetCard c : cards.values()) c.setSelected(c.id.equals(selected));
        syncing = true;
        try {
            int i = indexOf(selected);
            int v = i < 0 ? -1 : table.convertRowIndexToView(i);
            if (v >= 0) {
                table.setRowSelectionInterval(v, v);
                table.scrollRectToVisible(table.getCellRect(v, 0, true));
            } else {
                table.clearSelection();
            }
        } finally {
            syncing = false;
        }
    }

    /** New figures for every account (the window's refresh, batched by UiPump). */
    public void update(List<FleetRow> next, List<String> groups) {
        boolean sameIds = next.size() == rows.size();
        for (int i = 0; sameIds && i < next.size(); i++) sameIds = next.get(i).id.equals(rows.get(i).id);
        rows = new ArrayList<>(next);
        if (!sameIds) {
            cards.keySet().retainAll(ids(next));
            for (FleetRow r : next) {
                if (!cards.containsKey(r.id)) {
                    FleetCard c = new FleetCard(r.id);
                    c.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mousePressed(MouseEvent e) {
                            c.requestFocusInWindow();
                            if (!popup(e, c.id) && javax.swing.SwingUtilities.isLeftMouseButton(e)) host.open(c.id);
                        }

                        @Override
                        public void mouseReleased(MouseEvent e) {
                            popup(e, c.id);
                        }
                    });
                    c.getInputMap(WHEN_FOCUSED).put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "open");
                    c.getInputMap(WHEN_FOCUSED).put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "open");
                    c.getActionMap().put("open", new AbstractAction() {
                        @Override
                        public void actionPerformed(java.awt.event.ActionEvent e) {
                            host.open(c.id);
                        }
                    });
                    c.addFocusListener(new java.awt.event.FocusAdapter() {
                        @Override
                        public void focusGained(java.awt.event.FocusEvent e) {
                            c.repaint();
                            c.scrollRectToVisible(new Rectangle(0, 0, c.getWidth(), c.getHeight()));
                        }

                        @Override
                        public void focusLost(java.awt.event.FocusEvent e) {
                            c.repaint();
                        }
                    });
                    cards.put(r.id, c);
                }
            }
            rowKeys.clear();
            for (FleetRow r : next) rowKeys.add(r.key());
            model.fireTableDataChanged();
        } else {
            for (int i = 0; i < next.size(); i++) {
                String k = next.get(i).key();
                if (!k.equals(rowKeys.get(i))) {
                    rowKeys.set(i, k);
                    model.fireTableRowsUpdated(i, i);
                }
            }
        }
        for (FleetRow r : next) cards.get(r.id).update(r);
        syncGroups(groups);
        kpis(next);
        refreshAlerts();
        filter();
        select(selected);
    }

    private static Set<String> ids(List<FleetRow> rows) {
        Set<String> s = new HashSet<>();
        for (FleetRow r : rows) s.add(r.id);
        return s;
    }

    private void syncGroups(List<String> groups) {
        List<String> want = new ArrayList<>();
        want.add("Mọi nhóm");
        want.addAll(groups);
        boolean same = want.size() == groupFilter.getItemCount();
        for (int i = 0; same && i < want.size(); i++) same = want.get(i).equals(groupFilter.getItemAt(i));
        if (same) return;
        Object keep = groupFilter.getSelectedItem();
        syncing = true;
        try {
            groupFilter.removeAllItems();
            for (String g : want) groupFilter.addItem(g);
            groupFilter.setSelectedItem(keep != null && want.contains(keep) ? keep : want.get(0));
        } finally {
            syncing = false;
        }
    }

    private void kpis(List<FleetRow> rs) {
        int in = 0;
        int busy = 0;
        int err = 0;
        long kph = 0;
        long tn = 0;
        for (FleetRow r : rs) {
            if (r.inGame) in++;
            if (r.kind == Kind.BUSY || r.kind == Kind.WAIT) busy++;
            if (r.kind == Kind.ERROR) err++;
            if (r.kph > 0) kph += r.kph;
            if (r.tnPerHour > 0) tn += r.tnPerHour;
        }
        set("in", in + "/" + rs.size(), in > 0 ? Kind.OK : Kind.IDLE);
        set("busy", String.valueOf(busy), busy > 0 ? Kind.BUSY : Kind.IDLE);
        set("err", String.valueOf(err), err > 0 ? Kind.ERROR : Kind.IDLE);
        set("warn", String.valueOf(alertRows().size()), alertRows().isEmpty() ? Kind.IDLE : Kind.WARN);
        set("kph", FleetRow.compact(kph), Kind.IDLE);
        set("tn", FleetRow.compact(tn), Kind.IDLE);
    }

    private void set(String key, String value, Kind k) {
        JLabel v = kpi.get(key)[1];
        String shown = value + k + Theme.dark();
        if (shown.equals(v.getClientProperty("shown"))) return; // a new icon object would re-lay the strip out
        v.putClientProperty("shown", shown);
        v.setText(value);
        v.setIcon(k == Kind.IDLE ? null : new StatusIcon(k, 14));
        v.setForeground(k == Kind.IDLE || k == Kind.OK ? Theme.text() : StatusIcon.color(k));
    }

    /** Accounts needing the user: captcha, lost connection, failed login. Seen ones come back when the reason changes. */
    private List<FleetRow> alertRows() {
        List<FleetRow> out = new ArrayList<>();
        for (FleetRow r : rows) {
            if ((r.kind == Kind.WARN || r.kind == Kind.ERROR) && !seen.contains(alertKey(r))) out.add(r);
        }
        return out;
    }

    private static String alertKey(FleetRow r) {
        return r.id + '\u0001' + r.state + '\u0001' + r.place;
    }

    private String alertsShown = "";

    private void refreshAlerts() {
        List<FleetRow> list = alertRows();
        StringBuilder k = new StringBuilder(Theme.dark() ? "d" : "l");
        for (FleetRow r : list) k.append(alertKey(r)).append('\u0002');
        if (k.toString().equals(alertsShown)) return;
        alertsShown = k.toString();
        alerts.removeAll();
        int n = 0;
        for (FleetRow r : list) {
            if (n++ == 4) {
                alerts.add(Theme.note("… và " + (list.size() - 4) + " cảnh báo khác (lọc \"Có vấn đề\")"));
                break;
            }
            alerts.add(alert(r));
            alerts.add(javax.swing.Box.createVerticalStrut(Theme.S1));
        }
        alerts.setVisible(!list.isEmpty());
        alerts.revalidate();
        alerts.repaint();
    }

    private JComponent alert(FleetRow r) {
        Kind k = r.kind;
        JPanel p = new JPanel(new BorderLayout(Theme.S2, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(Theme.surface());
                g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                g.setColor(Theme.tint(StatusIcon.color(k)));
                g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                g.setColor(StatusIcon.color(k));
                g.fillRoundRect(0, 0, 4, getHeight(), 4, 4);
            }
        };
        p.setOpaque(false);
        p.setBorder(BorderFactory.createEmptyBorder(4, Theme.S3, 4, Theme.S1));
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, Theme.px(34)));
        JLabel text = new JLabel(r.label + ": " + r.state + (r.place.isEmpty() ? "" : " · " + r.place), new StatusIcon(k),
            JLabel.LEFT);
        text.setIconTextGap(8);
        text.setForeground(Theme.text());
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S1, 0));
        actions.setOpaque(false);
        JButton open = new JButton("Chi tiết");
        open.addActionListener(e -> host.open(r.id));
        JButton ok = Theme.tool(new JButton("Đã xem"));
        ok.addActionListener(e -> {
            seen.add(alertKey(r));
            refreshAlerts();
            kpis(rows);
        });
        actions.add(open);
        actions.add(ok);
        p.add(text, BorderLayout.CENTER);
        p.add(actions, BorderLayout.EAST);
        return p;
    }

    private void view(boolean asTable) {
        Theme.remember("fleet.view", asTable ? "table" : "grid");
        filter();
    }

    private boolean passes(FleetRow r) {
        int f = stateFilter.getSelectedIndex();
        boolean state = f <= 0 || f == 1 && r.inGame || f == 2 && (r.kind == Kind.BUSY || r.kind == Kind.WAIT)
            || f == 3 && (r.kind == Kind.ERROR || r.kind == Kind.WARN || r.modKind == Kind.ERROR || r.modKind == Kind.WARN)
            || f == 4 && r.kind == Kind.IDLE;
        String g = (String) groupFilter.getSelectedItem();
        return state && (g == null || groupFilter.getSelectedIndex() <= 0 || g.equals(r.group));
    }

    private String filtered = "";

    /** Re-grids only when what passes the filters changed (re-adding every card re-lays the grid out). */
    private void filter() {
        StringBuilder k = new StringBuilder();
        k.append(stateFilter.getSelectedIndex()).append(groupFilter.getSelectedIndex()).append(tableMode.isSelected());
        for (FleetRow r : rows) k.append(r.id).append(passes(r) ? '+' : '-').append(r.inGame || r.kind != Kind.IDLE ? 1 : 0);
        if (k.toString().equals(filtered)) return;
        filtered = k.toString();
        grid.removeAll();
        int shown = 0;
        int running = 0;
        for (FleetRow r : rows) {
            if (r.inGame || r.kind != Kind.IDLE) running++;
            if (!passes(r)) continue;
            grid.add(cards.get(r.id));
            shown++;
        }
        grid.revalidate();
        grid.repaint();
        sorter.setRowFilter(new javax.swing.RowFilter<RowModel, Integer>() {
            @Override
            public boolean include(Entry<? extends RowModel, ? extends Integer> e) {
                return passes(rows.get(e.getIdentifier()));
            }
        });
        if (rows.isEmpty()) {
            emptyText.setText("Chưa có tài khoản nào");
            emptyAction.setText("Thêm tài khoản");
            views.show(body, "empty");
        } else if (running == 0 && stateFilter.getSelectedIndex() <= 0 && groupFilter.getSelectedIndex() <= 0) {
            emptyText.setText("Chưa tài khoản nào đang chạy");
            emptyAction.setText("Đăng nhập tất cả");
            views.show(body, "empty");
        } else {
            views.show(body, tableMode.isSelected() ? "table" : "grid");
        }
        title.setText("Tổng quan" + (shown < rows.size() ? " · " + shown + "/" + rows.size() : ""));
    }

    private boolean popup(MouseEvent e, String id) {
        if (!e.isPopupTrigger() || id == null) return false;
        host.open(id);
        JPopupMenu m = host.menu(id);
        if (m != null) m.show(e.getComponent(), e.getX(), e.getY());
        return true;
    }

    private int indexOf(String id) {
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).id.equals(id)) return i;
        }
        return -1;
    }

    /** Tests and screenshots: show the table (true) or the grid. */
    public void showTable(boolean on) {
        (on ? tableMode : gridMode).setSelected(true);
        view(on);
    }

    /** Cards wrap to the viewport width and scroll down. */
    private static final class Grid extends JPanel implements Scrollable {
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

    /** FEATURES C30: one row per account, sortable figures. */
    private final class RowModel extends AbstractTableModel {
        private final String[] cols = {"Tên", "Trạng thái", "Nơi / lý do", "Nhóm", "Bộ máy", "Quái/giờ", "TN/giờ",
            "Sức mạnh đệ", "Mod"};

        @Override
        public int getRowCount() {
            return rows.size();
        }

        @Override
        public int getColumnCount() {
            return cols.length;
        }

        @Override
        public String getColumnName(int c) {
            return cols[c];
        }

        @Override
        public Class<?> getColumnClass(int c) {
            return c >= 5 && c <= 7 ? Long.class : Object.class;
        }

        @Override
        public Object getValueAt(int r, int c) {
            FleetRow f = rows.get(r);
            switch (c) {
                case 0: return f.label;
                case 1: return new Object[] {f.state, f.kind};
                case 2: return f.place;
                case 3: return f.group;
                case 4: return f.engine;
                case 5: return f.kph;
                case 6: return f.tnPerHour;
                case 7: return f.petPower;
                default: return new Object[] {f.mod, f.modKind, String.join("\n", f.modDetails)};
            }
        }
    }

    /** Status cells with their shape, figures right-aligned and compact. */
    private static final class Cell extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
            Object shown = v instanceof Object[] ? ((Object[]) v)[0] : v instanceof Long ? FleetRow.compact((Long) v) : v;
            super.getTableCellRendererComponent(t, shown, sel, focus, r, c);
            setHorizontalAlignment(v instanceof Long ? SwingConstants.RIGHT : SwingConstants.LEFT);
            setFont(v instanceof Long ? new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12) : t.getFont());
            setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            setIcon(null);
            setToolTipText(null);
            if (v instanceof Object[]) {
                Object[] st = (Object[]) v;
                Kind k = (Kind) st[1];
                if (!String.valueOf(st[0]).isEmpty()) setIcon(new StatusIcon(k));
                setIconTextGap(6);
                if (!sel) setForeground(k == Kind.IDLE ? t.getForeground() : StatusIcon.color(k));
                if (st.length > 2 && !String.valueOf(st[2]).isEmpty()) {
                    setToolTipText("<html>" + String.valueOf(st[2]).replace("\n", "<br>") + "</html>");
                }
            } else if (!sel) {
                setForeground(t.getForeground());
            }
            return this;
        }
    }

}
