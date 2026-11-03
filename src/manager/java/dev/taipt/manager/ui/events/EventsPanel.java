package dev.taipt.manager.ui.events;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.ui.Theme;
import dev.taipt.manager.ui.fleet.Kind;
import dev.taipt.manager.ui.fleet.StatusIcon;

/**
 * Nhật ký (docs/design/control-manager.md 3.1, 3.7): the event list with filters for account, level and text (no
 * diacritics needed, 120 ms after the last key). Compact, the same view sits in the detail drawer for one account.
 * Follows the end of the list while scrolled to the bottom. Swing thread only.
 */
public final class EventsPanel extends JPanel {
    private static final String[] LEVELS = {"Mọi mức", "Cảnh báo và lỗi", "Chỉ lỗi"};
    private final EventLog log;
    private final boolean compact;
    private final JComboBox<Object> account = new JComboBox<>();
    private final JComboBox<String> level = new JComboBox<>(LEVELS);
    private final JTextField search = new JTextField(18);
    private final JLabel count = new JLabel();
    private final Model model = new Model();
    private final JTable table = new JTable(model) {
        @Override
        protected void paintComponent(java.awt.Graphics g) {
            super.paintComponent(g);
            if (getRowCount() > 0) return;
            g.setColor(Theme.muted());
            String t = log.size() == 0 ? "Chưa có sự kiện. Đăng nhập, áp mod, cảnh báo sẽ hiện ở đây."
                : "Không có dòng nào khớp bộ lọc.";
            g.drawString(t, Math.max(Theme.S3, (getVisibleRect().width - g.getFontMetrics().stringWidth(t)) / 2), 40);
        }
    };
    private final JScrollPane scroll = new JScrollPane(table);
    private final Timer typed = new Timer(120, e -> reload());
    private List<EventLog.Event> rows = new ArrayList<>();
    private EventLog.Filter filter = EventLog.Filter.ALL;
    private String fixedAccount = "";
    private boolean syncing;

    /** Who an account is, for the account filter. */
    public static final class Choice {
        final String id;
        final String label;

        public Choice(String id, String label) {
            this.id = id;
            this.label = label;
        }

        @Override
        public String toString() {
            return dev.taipt.manager.ui.Privacy.scrub(label); // the filter list too: "TK n" in privacy mode
        }
    }

    /** @param compact the drawer's view: one account (setAccount), no title or account filter */
    public EventsPanel(EventLog log, boolean compact) {
        super(new BorderLayout());
        this.log = log;
        this.compact = compact;
        typed.setRepeats(false);
        Theme.search(search, "Tìm trong nhật ký…");
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { typed.restart(); }
            public void removeUpdate(DocumentEvent e) { typed.restart(); }
            public void changedUpdate(DocumentEvent e) { typed.restart(); }
        });
        level.addActionListener(e -> reload());
        account.addActionListener(e -> {
            if (!syncing) reload();
        });
        JButton clear = Theme.tool(new JButton("Xoá lọc"));
        clear.addActionListener(e -> {
            syncing = true;
            account.setSelectedIndex(account.getItemCount() > 0 ? 0 : -1);
            syncing = false;
            level.setSelectedIndex(0);
            search.setText("");
            reload();
        });
        JPanel tools = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S2, 0));
        if (!compact) {
            JLabel title = new JLabel("Nhật ký");
            title.setFont(title.getFont().deriveFont(Font.BOLD, Theme.pt(18f)));
            tools.add(title);
            tools.add(account);
        }
        tools.add(level);
        tools.add(search);
        if (!compact) tools.add(clear);
        Theme.mute(count);
        tools.add(count);
        tools.setBorder(BorderFactory.createEmptyBorder(compact ? Theme.S2 : Theme.S3, Theme.S2, Theme.S2, Theme.S2));

        table.setRowHeight(Theme.px(24));
        table.setShowHorizontalLines(false);
        table.setDefaultRenderer(Object.class, new Cell());
        table.getColumnModel().getColumn(0).setPreferredWidth(70);
        table.getColumnModel().getColumn(0).setMaxWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(90);
        table.getColumnModel().getColumn(1).setMaxWidth(110);
        if (compact) {
            table.removeColumn(table.getColumnModel().getColumn(2));
        } else {
            table.getColumnModel().getColumn(2).setPreferredWidth(120);
            table.getColumnModel().getColumn(2).setMaxWidth(200);
        }
        table.getColumnModel().getColumn(compact ? 2 : 3).setPreferredWidth(700);
        scroll.setBorder(Theme.lines(1, 0, 0, 0));
        add(tools, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        log.addListener(this::added);
        reload();
    }

    /** The accounts of the account filter (the window's accounts, in order). */
    public void setAccounts(List<Choice> choices) {
        if (compact) return;
        Object keep = account.getSelectedItem();
        String keepId = keep instanceof Choice ? ((Choice) keep).id : "";
        syncing = true;
        try {
            account.removeAllItems();
            account.addItem(new Choice("", "Mọi tài khoản"));
            int sel = 0;
            for (Choice c : choices) {
                account.addItem(c);
                if (c.id.equals(keepId)) sel = account.getItemCount() - 1;
            }
            account.setSelectedIndex(sel);
        } finally {
            syncing = false;
        }
    }

    /** Compact view: the account whose lines are shown. */
    public void setAccount(String accountId) {
        if (accountId.equals(fixedAccount)) return;
        fixedAccount = accountId;
        reload();
    }

    /** Full view: show one account's lines (from the palette or the drawer). */
    public void showAccount(String accountId) {
        for (int i = 0; i < account.getItemCount(); i++) {
            Object o = account.getItemAt(i);
            if (o instanceof Choice && ((Choice) o).id.equals(accountId)) account.setSelectedIndex(i);
        }
    }

    public void focusSearch() {
        search.requestFocusInWindow();
        search.selectAll();
    }

    private void reload() {
        Object a = account.getSelectedItem();
        String id = compact ? fixedAccount : a instanceof Choice ? ((Choice) a).id : "";
        filter = new EventLog.Filter(id, level.getSelectedIndex(), search.getText());
        rows = compact && id.isEmpty() ? new ArrayList<EventLog.Event>() : log.filter(filter);
        model.fireTableDataChanged();
        count();
        toEnd();
    }

    private void added(EventLog.Event e, int dropped) {
        boolean atEnd = atEnd();
        if (dropped > 0 && !rows.isEmpty() && rows.get(0).seq <= e.seq - EventLog.MAX) {
            rows.remove(0);
            model.fireTableRowsDeleted(0, 0);
        }
        if (compact && fixedAccount.isEmpty() || !filter.accepts(e)) return;
        rows.add(e);
        model.fireTableRowsInserted(rows.size() - 1, rows.size() - 1);
        count();
        if (atEnd) toEnd();
    }

    private void count() {
        count.setText(rows.size() + (rows.size() == log.size() ? "" : "/" + log.size()) + " dòng");
    }

    private boolean atEnd() {
        JScrollBar v = scroll.getVerticalScrollBar();
        return v.getValue() + v.getVisibleAmount() >= v.getMaximum() - 30;
    }

    private void toEnd() {
        javax.swing.SwingUtilities.invokeLater(() -> {
            if (table.getRowCount() > 0) table.scrollRectToVisible(table.getCellRect(table.getRowCount() - 1, 0, true));
        });
    }

    /** Rows shown now, for tests. */
    int rowCount() {
        return rows.size();
    }

    private final class Model extends AbstractTableModel {
        private final String[] cols = {"Giờ", "Mức", "Tài khoản", "Nội dung"};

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
        public Object getValueAt(int r, int c) {
            EventLog.Event e = rows.get(r);
            switch (c) {
                case 0: return e.time;
                case 1: return e.level;
                case 2: return dev.taipt.manager.ui.Privacy.scrub(e.account);
                default: return dev.taipt.manager.ui.Privacy.scrub(e.text);
            }
        }
    }

    /** The level with its shape and a word: Lỗi ✕, Cảnh báo !, Xong ●, Tin ○. */
    private static final class Cell extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
            ManagerLog.Level lv = v instanceof ManagerLog.Level ? (ManagerLog.Level) v : null;
            super.getTableCellRendererComponent(t, lv != null ? word(lv) : v, sel, focus, r, c);
            setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            setIcon(lv != null ? new StatusIcon(kind(lv), 11) : null);
            setIconTextGap(6);
            setToolTipText(c == t.getColumnCount() - 1 && v != null ? String.valueOf(v) : null);
            if (!sel) setForeground(lv != null && lv != ManagerLog.Level.INFO ? StatusIcon.color(kind(lv)) : t.getForeground());
            return this;
        }

        static String word(ManagerLog.Level l) {
            switch (l) {
                case ERROR: return "Lỗi";
                case WARN: return "Cảnh báo";
                case OK: return "Xong";
                default: return "Tin";
            }
        }

        static Kind kind(ManagerLog.Level l) {
            switch (l) {
                case ERROR: return Kind.ERROR;
                case WARN: return Kind.WARN;
                case OK: return Kind.OK;
                default: return Kind.IDLE;
            }
        }
    }

    /** Mật độ Thoáng: rows this many px taller than the compact 24. */
    public void setRowExtra(int extra) {
        table.setRowHeight(Theme.px(24 + extra));
    }
}
