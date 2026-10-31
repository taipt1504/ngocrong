package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.slot.SlotController;
import dev.taipt.manager.slot.SlotInfo;
import dev.taipt.manager.store.ItemIcons;
import dev.taipt.manager.store.ItemNames;
import dev.taipt.manager.store.MapNames;
import dev.taipt.manager.store.PickHistory;

/**
 * Quick view of one account (tab Tài khoản): master, pet, bag, and the pick history by time and by item. Live figures
 * come from the game's last snapshot (read only, nothing is asked of the server); the pet's are as of the last pet
 * info the game asked for. Swing thread only.
 */
final class QuickViewDialog extends JDialog {
    private static final String[][] STATS = {{"power", "Sức mạnh"}, {"hp", "HP"}, {"mp", "KI"}, {"dam", "Sức đánh"},
        {"def", "Giáp"}, {"crit", "Chí mạng"}, {"stamina", "Thể lực"}};

    private final SlotController slots;
    private final Account account;
    private final JPanel master = new JPanel(new GridBagLayout());
    private final JPanel pet = new JPanel(new GridBagLayout());
    private final List<Object[]> bagRows = new ArrayList<>();
    private final List<PickHistory.Pick> picks = new ArrayList<>();
    private final List<Map.Entry<Integer, long[]>> byItem = new ArrayList<>();
    private final JLabel historyNote = Theme.note("");
    private final JPanel hunt = new JPanel(new GridBagLayout());
    private final List<Map.Entry<Integer, long[]>> loot = new ArrayList<>();
    private final Map<Integer, String> lootFrom = new java.util.HashMap<>();
    private final AbstractTableModel lootModel = new AbstractTableModel() {
        @Override public int getRowCount() { return loot.size(); }

        @Override public int getColumnCount() { return 5; }

        @Override public String getColumnName(int c) { return new String[] {"", "Item", "Tổng số lượng", "Số lần nhặt", "Từ boss"}[c]; }

        @Override
        public Object getValueAt(int r, int c) {
            Map.Entry<Integer, long[]> e = loot.get(r);
            switch (c) {
                case 0: return item(e.getKey());
                case 1: return name(e.getKey());
                case 2: return num(e.getValue()[0]);
                case 3: return num(e.getValue()[1]);
                default: return lootFrom.getOrDefault(e.getKey(), "");
            }
        }
    };
    private long historyReadAt;
    private String bagShown = "";

    private final AbstractTableModel bagModel = new AbstractTableModel() {
        @Override public int getRowCount() { return bagRows.size(); }

        @Override public int getColumnCount() { return 3; }

        @Override public String getColumnName(int c) { return new String[] {"", "Item", "Số lượng"}[c]; }

        @Override public Object getValueAt(int r, int c) { return bagRows.get(r)[c]; }
    };
    private final AbstractTableModel timeModel = new AbstractTableModel() {
        private final SimpleDateFormat fmt = new SimpleDateFormat("dd/MM HH:mm:ss");

        @Override public int getRowCount() { return picks.size(); }

        @Override public int getColumnCount() { return 5; }

        @Override public String getColumnName(int c) { return new String[] {"Lúc", "", "Item", "Số lượng", "Map"}[c]; }

        @Override
        public Object getValueAt(int r, int c) {
            PickHistory.Pick p = picks.get(picks.size() - 1 - r); // newest first
            switch (c) {
                case 0: return fmt.format(new Date(p.at));
                case 1: return item(p.item);
                case 2: return name(p.item);
                case 3: return num(p.quantity);
                default: return MapNames.label(p.map);
            }
        }
    };
    private final AbstractTableModel itemModel = new AbstractTableModel() {
        @Override public int getRowCount() { return byItem.size(); }

        @Override public int getColumnCount() { return 4; }

        @Override public String getColumnName(int c) { return new String[] {"", "Item", "Tổng số lượng", "Số lần nhặt"}[c]; }

        @Override
        public Object getValueAt(int r, int c) {
            Map.Entry<Integer, long[]> e = byItem.get(r);
            switch (c) {
                case 0: return item(e.getKey());
                case 1: return name(e.getKey());
                case 2: return num(e.getValue()[0]);
                default: return num(e.getValue()[1]);
            }
        }
    };

    QuickViewDialog(Window owner, SlotController slots, Account account) {
        super(owner, "Xem nhanh · " + account.label, ModalityType.MODELESS);
        this.slots = slots;
        this.account = account;
        master.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S3, Theme.S4));
        pet.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S3, Theme.S4));

        JTabbedPane tabs = new JTabbedPane();
        tabs.putClientProperty("JTabbedPane.tabType", "underlined");
        tabs.addTab("Sư phụ", Icons.icon(Icons.USER, 14), top(master));
        tabs.addTab("Đệ tử", Icons.icon(Icons.PET, 14), top(pet));
        tabs.addTab("Hành trang", Icons.icon(Icons.ITEM, 14), new JScrollPane(table(bagModel, 0)));
        JTabbedPane history = new JTabbedPane();
        history.addTab("Theo thời gian", new JScrollPane(table(timeModel, 1)));
        history.addTab("Theo item", new JScrollPane(table(itemModel, 0)));
        JPanel h = new JPanel(new BorderLayout(0, Theme.S1));
        h.add(history, BorderLayout.CENTER);
        h.add(historyNote, BorderLayout.SOUTH);
        h.setBorder(BorderFactory.createEmptyBorder(Theme.S1, Theme.S1, Theme.S1, Theme.S1));
        tabs.addTab("Lịch sử nhặt", Icons.icon(Icons.LOG, 14), h);
        hunt.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S2, Theme.S4));
        JPanel hp = new JPanel(new BorderLayout(0, Theme.S1));
        hp.add(hunt, BorderLayout.NORTH);
        hp.add(new JScrollPane(table(lootModel, 0)), BorderLayout.CENTER);
        hp.setBorder(BorderFactory.createEmptyBorder(Theme.S1, Theme.S1, Theme.S1, Theme.S1));
        tabs.addTab("Săn boss", Icons.icon(Icons.CROWN, 14), hp);
        getContentPane().add(tabs);
        setPreferredSize(new Dimension(560, 480));
        pack();
        setLocationRelativeTo(owner);

        ItemIcons.Listener repaint = () -> javax.swing.SwingUtilities.invokeLater(tabs::repaint);
        ItemIcons.addListener(repaint);
        Timer t = new Timer(1000, e -> refresh());
        t.start();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                t.stop();
                ItemIcons.removeListener(repaint);
            }
        });
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        refresh();
    }

    private static JComponent top(JPanel p) {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.add(p, BorderLayout.NORTH);
        return new JScrollPane(wrap);
    }

    private static JTable table(AbstractTableModel m, int iconCol) {
        JTable t = new EmptyTable(m, "Chưa có dữ liệu");
        t.setRowHeight(ItemPickerDialog.ICON + 6);
        t.getColumnModel().getColumn(iconCol).setMaxWidth(ItemPickerDialog.ICON + 12);
        t.getColumnModel().getColumn(iconCol).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean f, int r, int c) {
                super.getTableCellRendererComponent(tb, "", sel, f, r, c);
                setHorizontalAlignment(CENTER);
                setIcon(v instanceof ItemNames.Item ? ItemPickerDialog.icon(((ItemNames.Item) v).icon, ItemPickerDialog.ICON) : null);
                return this;
            }
        });
        return t;
    }

    private void refresh() {
        SlotInfo i = slots.infoOf(account.id);
        Map<String, String> s = i != null ? i.stats : Collections.<String, String>emptyMap();
        fill(master, s, "me.", i == null ? "Tài khoản không ở trong game." : "",
            i == null ? new String[0][] : new String[][] {{"Map", i.map + " · khu " + i.zone},
                {"Tiềm năng", num(s.get("me.tn"))}, {"Vàng", num(s.get("me.gold"))}, {"Ngọc", num(s.get("me.gem"))},
                {"Hồng ngọc", num(s.get("me.ruby"))}, {"Hợp thể", "1".equals(s.get("me.fused")) ? "có" : "không"}});
        fill(pet, s, "petinfo.", i == null ? "Tài khoản không ở trong game."
                : !"1".equals(s.get("pet.has")) ? "Nhân vật chưa có đệ tử." : "",
            new String[][] {{"Trạng thái", status(s.get("pet.status"))}});
        if (i != null && !i.bag.equals(bagShown)) {
            bagShown = i.bag;
            bagRows.clear();
            for (String line : i.bag.split("\n")) {
                String[] p = line.split("\\|");
                if (p.length < 2) continue;
                try {
                    int id = Integer.parseInt(p[0]);
                    bagRows.add(new Object[] {item(id), name(id), num(p[1])});
                } catch (NumberFormatException ignored) {
                    // skipped
                }
            }
            bagModel.fireTableDataChanged();
        }
        fillHunt(i);
        long now = System.currentTimeMillis();
        if (now - historyReadAt >= 5000L) {
            historyReadAt = now;
            try {
                List<PickHistory.Pick> all = PickHistory.read(slots.pickFile(account.id));
                if (all.size() != picks.size()) {
                    picks.clear();
                    picks.addAll(all);
                    byItem.clear();
                    byItem.addAll(PickHistory.byItem(all).entrySet());
                    timeModel.fireTableDataChanged();
                    itemModel.fireTableDataChanged();
                    lootFrom.clear();
                    loot.clear();
                    loot.addAll(PickHistory.eventLoot(all, lootFrom).entrySet());
                    lootModel.fireTableDataChanged();
                }
                historyNote.setText(all.isEmpty() ? "Chưa có món nào. Lịch sử ghi khi nhóm mod bật \"Ghi lịch sử nhặt\" (mặc định bật)."
                    : all.size() + " lần nhặt, từ " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date(all.get(0).at)));
            } catch (IOException e) {
                historyNote.setText("Không đọc được lịch sử nhặt: " + e.getMessage());
            }
        }
    }

    /** Săn boss sự kiện: what the hunter does now and what it killed since it was turned on (this game session). */
    private void fillHunt(SlotInfo i) {
        hunt.removeAll();
        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(3, 0, 3, Theme.S4);
        Map<String, String> e = i != null ? i.event : Collections.<String, String>emptyMap();
        int y = 0;
        if (e.isEmpty()) {
            g.gridy = y;
            hunt.add(Theme.note(i == null ? "Tài khoản không ở trong game."
                : "Chưa săn trong lần vào game này: bật \"Săn boss Halloween\" trong nhóm mod (Săn boss sự kiện)."), g);
        } else {
            y = row(hunt, g, y, "Trạng thái", huntState(e.getOrDefault("state", "")));
            if (!e.getOrDefault("warn", "").isEmpty()) {
                JLabel w = new JLabel("<html>" + e.get("warn") + "</html>");
                w.setForeground(Theme.waitColor());
                g.gridy = y++;
                g.gridx = 0;
                g.gridwidth = 2;
                hunt.add(w, g);
                g.gridwidth = 1;
            }
            long since = 0L;
            try {
                since = Long.parseLong(e.getOrDefault("since", "0"));
            } catch (NumberFormatException ignored) {
                // unknown
            }
            int total = 0;
            StringBuilder k = new StringBuilder();
            for (String part : e.getOrDefault("kills", "").split(",")) {
                int colon = part.lastIndexOf(':');
                if (colon < 0) continue;
                k.append(k.length() > 0 ? ", " : "").append(part, 0, colon).append(' ').append(part.substring(colon + 1));
                try {
                    total += Integer.parseInt(part.substring(colon + 1));
                } catch (NumberFormatException ignored) {
                    // skipped
                }
            }
            y = row(hunt, g, y, "Đã hạ", k.length() == 0 ? "chưa con nào" : k.toString());
            if (since > 0L) {
                long min = Math.max(1L, (System.currentTimeMillis() - since) / 60000L);
                y = row(hunt, g, y, "Thời gian", min + " phút, từ " + new SimpleDateFormat("HH:mm").format(new Date(since))
                    + " (" + String.format(Locale.ROOT, "%.1f", total * 60.0 / min) + " con/giờ)");
            }
            g.gridy = y;
            g.gridx = 0;
            g.gridwidth = 2;
            hunt.add(Theme.note("Item dưới đây: mọi lần nhặt khi đang săn hoặc trong 30 s sau khi hạ boss, mọi lần chạy."), g);
        }
        hunt.revalidate();
        hunt.repaint();
    }

    private static String huntState(String s) {
        if (s.isEmpty()) return "bắt đầu";
        if (s.equals("off")) return "đã tắt";
        if (s.equals("pick")) return "nhặt đồ";
        if (s.startsWith("hit:")) {
            String[] p = s.substring(4).split(" ");
            String hp = p.length > 0 ? p[p.length - 1] : "";
            int slash = hp.indexOf('/');
            String name = s.substring(4, Math.max(4, s.length() - hp.length())).trim();
            return slash < 0 ? "đánh " + name : "đánh " + name + " (" + num(hp.substring(0, slash)) + " / "
                + num(hp.substring(slash + 1)) + " HP)";
        }
        if (s.startsWith("scan:")) return "dò " + s.substring(5);
        if (s.startsWith("go:")) {
            try {
                return "đi tới " + MapNames.label(Integer.parseInt(s.substring(3)));
            } catch (NumberFormatException e) {
                return s;
            }
        }
        if (s.startsWith("need:")) return "cần: " + s.substring(5);
        if (s.startsWith("wait:")) return "chờ: " + s.substring(5);
        return s;
    }

    private static void fill(JPanel p, Map<String, String> s, String prefix, String empty, String[][] extra) {
        p.removeAll();
        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(3, 0, 3, Theme.S4);
        int y = 0;
        if (!empty.isEmpty()) {
            g.gridy = y;
            p.add(Theme.note(empty), g);
        } else {
            JLabel name = new JLabel(s.getOrDefault(prefix + "name", ""));
            name.setFont(name.getFont().deriveFont(Font.BOLD, 15f));
            g.gridy = y++;
            g.gridwidth = 2;
            p.add(name, g);
            g.gridwidth = 1;
            for (String[] st : STATS) y = row(p, g, y, st[1], value(s.get(prefix + st[0])));
            for (String[] e : extra) y = row(p, g, y, e[0], e[1]);
        }
        p.revalidate();
        p.repaint();
    }

    private static int row(JPanel p, GridBagConstraints g, int y, String label, String value) {
        g.gridy = y;
        g.gridx = 0;
        JLabel l = new JLabel(label);
        l.setForeground(Theme.muted());
        p.add(l, g);
        g.gridx = 1;
        p.add(new JLabel(value), g);
        g.gridx = 0;
        return y + 1;
    }

    private static String value(String v) {
        if (v == null) return "—";
        int slash = v.indexOf('/');
        return slash < 0 ? num(v) : num(v.substring(0, slash)) + " / " + num(v.substring(slash + 1));
    }

    private static String status(String v) {
        if (v == null) return "—";
        switch (v) {
            case "0": return "Đi theo";
            case "1": return "Bảo vệ";
            case "2": return "Tấn công";
            case "3": return "Về nhà";
            default: return v;
        }
    }

    private static String num(Object v) {
        if (v == null) return "—";
        try {
            return NumberFormat.getIntegerInstance(new Locale("vi", "VN")).format(Long.parseLong(String.valueOf(v).trim()));
        } catch (NumberFormatException e) {
            return String.valueOf(v);
        }
    }

    private static ItemNames.Item item(int id) {
        ItemNames.Item it = ItemNames.get(id);
        return it != null ? it : ItemNames.unknown(id);
    }

    private static String name(int id) {
        return item(id).name;
    }
}
