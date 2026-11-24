package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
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
 * The detail drawer's tabs for one account (docs/design/control-manager.md 3.2, was the "Xem nhanh" dialog): master,
 * pet, bag, the pick history by time and by item, the event boss hunt. Live figures come from the game's last
 * snapshot (read only, nothing is asked of the server); the pet's are as of the last pet info the game asked for.
 * Refreshed each second only while the drawer shows; the pick history file is read off the Swing thread. Swing thread
 * only.
 */
final class QuickView {
    private static final java.util.concurrent.ExecutorService READER = java.util.concurrent.Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "manager-picks");
        t.setDaemon(true);
        return t;
    });
    private static final String[][] STATS = {{"power", "Sức mạnh"}, {"hp", "HP"}, {"mp", "KI"}, {"dam", "Sức đánh"},
        {"def", "Giáp"}, {"crit", "Chí mạng"}, {"stamina", "Thể lực"}};

    private final SlotController slots;
    private Account account;
    private final Timer timer = new Timer(1000, e -> refresh());
    private final java.util.List<Object[]> tabs = new ArrayList<>(); // {title, icon, component}
    private boolean reading;
    private final JPanel master = new JPanel(new GridBagLayout());
    private final JPanel pet = new JPanel(new GridBagLayout());
    private final List<Object[]> bagRows = new ArrayList<>();
    private final List<PickHistory.Pick> picks = new ArrayList<>();
    private final List<Map.Entry<Integer, long[]>> byItem = new ArrayList<>();
    private final JLabel historyNote = Theme.note("");
    /** Time spent picking in the history (PickHistory.activeMs), for the hour rate of "Theo item". */
    private long activeMs;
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
    /** Lịch sử diệt boss (store.BossKills), oldest first. */
    private final List<dev.taipt.manager.store.BossKills.Kill> kills = new ArrayList<>();
    private final AbstractTableModel killModel = new AbstractTableModel() {
        private final SimpleDateFormat fmt = new SimpleDateFormat("dd/MM HH:mm:ss");

        @Override public int getRowCount() { return kills.size(); }

        @Override public int getColumnCount() { return 5; }

        @Override public String getColumnName(int c) { return new String[] {"Lúc", "Boss", "Map", "Khu", "Đòn cuối"}[c]; }

        @Override
        public Object getValueAt(int r, int c) {
            dev.taipt.manager.store.BossKills.Kill k = kills.get(kills.size() - 1 - r); // newest first
            switch (c) {
                case 0: return fmt.format(new Date(k.at));
                case 1: return k.boss;
                case 2: return MapNames.label(k.map);
                case 3: return String.valueOf(k.zone);
                default: return k.ours ? "của mình" : "";
            }
        }
    };
    /** Thông báo boss (store.BossNotices), oldest first. */
    private final List<dev.taipt.manager.store.BossNotices.Notice> notices = new ArrayList<>();
    private final AbstractTableModel noticeModel = new AbstractTableModel() {
        private final SimpleDateFormat fmt = new SimpleDateFormat("dd/MM HH:mm:ss");

        @Override public int getRowCount() { return notices.size(); }

        @Override public int getColumnCount() { return 5; }

        @Override public String getColumnName(int c) { return new String[] {"Lúc", "Nhóm", "Boss", "Sự kiện", "Map / người diệt"}[c]; }

        @Override
        public Object getValueAt(int r, int c) {
            dev.taipt.manager.store.BossNotices.Notice n = notices.get(notices.size() - 1 - r); // newest first
            switch (c) {
                case 0: return fmt.format(new Date(n.at));
                case 1: return dev.taipt.manager.store.BossNotices.group(n.boss);
                case 2: return n.boss;
                case 3: return n.appeared ? "xuất hiện" : "bị tiêu diệt";
                default: return n.appeared ? n.map : n.killer;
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

        @Override public int getColumnCount() { return 5; }

        @Override public String getColumnName(int c) {
            return new String[] {"", "Item", "Tổng số lượng", "Số lần nhặt", "Trung bình/giờ"}[c];
        }

        @Override
        public Object getValueAt(int r, int c) {
            Map.Entry<Integer, long[]> e = byItem.get(r);
            switch (c) {
                case 0: return item(e.getKey());
                case 1: return name(e.getKey());
                case 2: return num(e.getValue()[0]);
                case 3: return num(e.getValue()[1]);
                default: return PickHistory.perHour(e.getValue()[0], activeMs);
            }
        }
    };

    QuickView(SlotController slots) {
        this.slots = slots;
        master.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S3, Theme.S4));
        pet.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S3, Theme.S4));
        tabs.add(new Object[] {"Sư phụ", Icons.icon(Icons.USER, 14), top(master)});
        tabs.add(new Object[] {"Đệ tử", Icons.icon(Icons.PET, 14), top(pet)});
        tabs.add(new Object[] {"Hành trang", Icons.icon(Icons.ITEM, 14), new JScrollPane(table(bagModel, 0))});
        JTabbedPane history = new JTabbedPane();
        history.addTab("Theo thời gian", new JScrollPane(table(timeModel, 1)));
        history.addTab("Theo item", new JScrollPane(table(itemModel, 0)));
        history.addTab("Diệt boss", new JScrollPane(new EmptyTable(killModel,
            "Chưa hạ boss nào khi Boss cần auto đánh, Đi săn boss hoặc Săn boss sự kiện đang đánh")));
        history.addTab("Thông báo boss", new JScrollPane(new EmptyTable(noticeModel,
            "Chưa có thông báo boss nào của server (boss xuất hiện, bị tiêu diệt)")));
        JPanel h = new JPanel(new BorderLayout(0, Theme.S1));
        h.add(history, BorderLayout.CENTER);
        h.add(historyNote, BorderLayout.SOUTH);
        h.setBorder(BorderFactory.createEmptyBorder(Theme.S1, Theme.S1, Theme.S1, Theme.S1));
        tabs.add(new Object[] {"Lịch sử nhặt", Icons.icon(Icons.LOG, 14), h});
        hunt.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S2, Theme.S4));
        JPanel hp = new JPanel(new BorderLayout(0, Theme.S1));
        hp.add(hunt, BorderLayout.NORTH);
        hp.add(new JScrollPane(table(lootModel, 0)), BorderLayout.CENTER);
        hp.setBorder(BorderFactory.createEmptyBorder(Theme.S1, Theme.S1, Theme.S1, Theme.S1));
        tabs.add(new Object[] {"Săn boss", Icons.icon(Icons.CROWN, 14), hp});
        ItemIcons.addListener(() -> javax.swing.SwingUtilities.invokeLater(() -> {
            for (Object[] t : tabs) ((JComponent) t[2]).repaint();
        }));
    }

    /** Adds the tabs (Sư phụ, Đệ tử, Hành trang, Lịch sử nhặt, Săn boss) to the drawer's tab pane. */
    void addTabsTo(JTabbedPane pane) {
        for (Object[] t : tabs) pane.addTab((String) t[0], (javax.swing.Icon) t[1], (JComponent) t[2]);
    }

    /** Shows another account: everything read again at once. */
    void setAccount(Account a) {
        if (a == account || a != null && account != null && a.id.equals(account.id)) {
            account = a;
            return;
        }
        account = a;
        bagShown = "";
        historyReadAt = 0;
        picks.clear();
        byItem.clear();
        loot.clear();
        lootFrom.clear();
        kills.clear();
        killModel.fireTableDataChanged();
        timeModel.fireTableDataChanged();
        itemModel.fireTableDataChanged();
        lootModel.fireTableDataChanged();
        if (a != null) refresh();
    }

    /** Refreshes each second while the drawer is in view. */
    void running(boolean on) {
        if (on && !timer.isRunning()) {
            timer.start();
            if (account != null) refresh();
        } else if (!on) {
            timer.stop();
        }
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

    void refresh() {
        if (account == null) return;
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
        if (now - historyReadAt >= 5000L && !reading) {
            historyReadAt = now;
            reading = true;
            Account forAccount = account;
            java.nio.file.Path file = slots.pickFile(account.id);
            java.nio.file.Path killFile = slots.killFile(account.id);
            java.nio.file.Path noticeFile = slots.noticeFile(account.id);
            READER.execute(() -> {
                List<PickHistory.Pick> all = null;
                List<dev.taipt.manager.store.BossKills.Kill> bosses = Collections.emptyList();
                List<dev.taipt.manager.store.BossNotices.Notice> seen = Collections.emptyList();
                String err = null;
                try {
                    all = PickHistory.read(file);
                    bosses = dev.taipt.manager.store.BossKills.read(killFile);
                    seen = dev.taipt.manager.store.BossNotices.read(noticeFile);
                } catch (IOException e) {
                    err = e.getMessage();
                }
                List<PickHistory.Pick> read = all;
                List<dev.taipt.manager.store.BossKills.Kill> readKills = bosses;
                List<dev.taipt.manager.store.BossNotices.Notice> readNotices = seen;
                String error = err;
                javax.swing.SwingUtilities.invokeLater(() -> {
                    reading = false;
                    if (forAccount == account) {
                        history(read, error);
                        if (readKills.size() != kills.size()) {
                            kills.clear();
                            kills.addAll(readKills);
                            killModel.fireTableDataChanged();
                        }
                        if (readNotices.size() != notices.size()) {
                            notices.clear();
                            notices.addAll(readNotices);
                            noticeModel.fireTableDataChanged();
                        }
                    }
                });
            });
        }
    }

    private void history(List<PickHistory.Pick> all, String error) {
        if (all == null) {
            historyNote.setText("Không đọc được lịch sử nhặt: " + error);
            return;
        }
        if (all.size() != picks.size()) {
            picks.clear();
            picks.addAll(all);
            byItem.clear();
            byItem.addAll(PickHistory.byItem(all).entrySet());
            activeMs = PickHistory.activeMs(all);
            timeModel.fireTableDataChanged();
            itemModel.fireTableDataChanged();
            lootFrom.clear();
            loot.clear();
            loot.addAll(PickHistory.eventLoot(all, lootFrom).entrySet());
            lootModel.fireTableDataChanged();
        }
        historyNote.setText(all.isEmpty() ? "Chưa có món nào. Lịch sử ghi khi nhóm mod bật \"Ghi lịch sử nhặt\" (mặc định bật)."
            : all.size() + " lần nhặt, từ " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date(all.get(0).at)));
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
            JLabel name = new JLabel(Privacy.character(s.getOrDefault(prefix + "name", "")));
            name.setFont(name.getFont().deriveFont(Font.BOLD, Theme.pt(15f)));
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
