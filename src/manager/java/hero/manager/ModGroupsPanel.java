package hero.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;

/**
 * The "Nhóm mod" tab (MODS.md section 6): groups on the left, the selected group's features in the middle, members on
 * the right. Edits stay in the panel until "Lưu". Swing thread only.
 */
final class ModGroupsPanel extends JPanel {
    interface Host {
        List<ModProfile> profiles();

        List<Account> accounts();

        boolean saveProfiles(List<ModProfile> profiles);

        boolean saveAccounts(List<Account> accounts);

        boolean inGame(String accountId);

        void applyMods(Collection<String> accountIds);
    }

    private final Host host;
    private final DefaultListModel<ModProfile> groupModel = new DefaultListModel<>();
    private final JList<ModProfile> groups = new JList<>(groupModel);
    private final FeatureModel features = new FeatureModel();
    private final MemberModel members = new MemberModel();
    private final JButton saveApply = new JButton();
    private final JLabel dirtyLabel = new JLabel(" ");
    /** Working copy of the selected group's values and members. */
    private Map<String, String> values = new LinkedHashMap<>();
    private Set<String> memberIds = new LinkedHashSet<>();
    private ModProfile current;
    private boolean dirty;

    ModGroupsPanel(Host host) {
        super(new BorderLayout());
        this.host = host;

        groups.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        groups.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && groups.getSelectedValue() != current) {
                select(groups.getSelectedValue());
            }
        });
        JButton add = new JButton("Thêm");
        JButton rename = new JButton("Đổi tên");
        JButton copy = new JButton("Nhân bản");
        JButton delete = new JButton("Xoá");
        add.addActionListener(e -> addGroup(null));
        copy.addActionListener(e -> {
            if (current != null) addGroup(current);
        });
        rename.addActionListener(e -> renameGroup());
        delete.addActionListener(e -> deleteGroup());
        JPanel groupButtons = new JPanel(new GridLayout(2, 2, 4, 4));
        groupButtons.add(add);
        groupButtons.add(rename);
        groupButtons.add(copy);
        groupButtons.add(delete);
        JPanel left = new JPanel(new BorderLayout(0, 6));
        left.setBorder(BorderFactory.createTitledBorder("Nhóm mod"));
        left.add(new JScrollPane(groups), BorderLayout.CENTER);
        left.add(groupButtons, BorderLayout.SOUTH);
        left.setPreferredSize(new Dimension(220, 400));

        JTable featureTable = new JTable(features) {
            @Override
            public TableCellRenderer getCellRenderer(int row, int column) {
                if (column == 3 && features.getValueAt(row, 3) == null) {
                    return new DefaultTableCellRenderer();
                }
                return super.getCellRenderer(row, column);
            }
        };
        featureTable.setRowHeight(24);
        int[] w = {70, 90, 260, 50, 60, 60, 300};
        for (int i = 0; i < w.length; i++) {
            featureTable.getColumnModel().getColumn(i).setPreferredWidth(w[i]);
        }
        featureTable.setDefaultRenderer(Object.class, new NoteRenderer());
        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createTitledBorder("Tính năng (không tích \"Quản lý\" = để nguyên như trong game)"));
        center.add(new JScrollPane(featureTable), BorderLayout.CENTER);

        JTable memberTable = new JTable(members);
        memberTable.setRowHeight(22);
        memberTable.getColumnModel().getColumn(0).setMaxWidth(30);
        JButton save = new JButton("Lưu");
        save.addActionListener(e -> save(false));
        saveApply.addActionListener(e -> save(true));
        JPanel saveRow = new JPanel(new GridLayout(3, 1, 4, 4));
        saveRow.add(save);
        saveRow.add(saveApply);
        saveRow.add(dirtyLabel);
        JPanel right = new JPanel(new BorderLayout(0, 6));
        right.setBorder(BorderFactory.createTitledBorder("Thành viên"));
        right.add(new JScrollPane(memberTable), BorderLayout.CENTER);
        right.add(saveRow, BorderLayout.SOUTH);
        right.setPreferredSize(new Dimension(280, 400));

        JSplitPane inner = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, center, right);
        inner.setResizeWeight(1);
        JSplitPane outer = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, inner);
        add(outer, BorderLayout.CENTER);
        JLabel hint = new JLabel("  Mod được áp một lần khi tài khoản vào game và khi bấm \"Lưu và áp dụng\". "
            + "Item buff: dùng lại sau khi hết hiệu lực + đệm + ngẫu nhiên 0–3 s.");
        hint.setForeground(Color.GRAY);
        add(hint, BorderLayout.SOUTH);
        reload(null);
    }

    /** Re-reads groups and accounts from the host, keeping the selection when possible. */
    void reload(String selectId) {
        if (dirty && current != null) {
            return; // don't lose unsaved edits; the next save reloads
        }
        String keep = selectId != null ? selectId : current != null ? current.id : null;
        groupModel.clear();
        ModProfile pick = null;
        for (ModProfile p : host.profiles()) {
            groupModel.addElement(p);
            if (p.id.equals(keep)) pick = p;
        }
        if (pick == null && !groupModel.isEmpty()) pick = groupModel.get(0);
        current = null;
        groups.setSelectedValue(pick, true);
        select(pick);
    }

    /** Account states changed: refresh the member list's "trong game" column and the apply button. */
    void refreshMembers() {
        members.fireTableDataChanged();
        updateButtons();
    }

    private void select(ModProfile p) {
        if (dirty && current != null && p != current) {
            int r = JOptionPane.showConfirmDialog(this, "Nhóm \"" + current.name + "\" có thay đổi chưa lưu. Bỏ thay đổi?",
                "Nhóm mod", JOptionPane.OK_CANCEL_OPTION);
            if (r != JOptionPane.OK_OPTION) {
                groups.setSelectedValue(current, true);
                return;
            }
        }
        current = p;
        values = p != null ? new LinkedHashMap<>(p.values) : new LinkedHashMap<>();
        memberIds = new LinkedHashSet<>();
        if (p != null) {
            for (Account a : host.accounts()) {
                if (a.profileId.equals(p.id)) memberIds.add(a.id);
            }
        }
        setDirty(false);
        features.fireTableDataChanged();
        members.fireTableDataChanged();
    }

    private void addGroup(ModProfile from) {
        String name = JOptionPane.showInputDialog(this, "Tên nhóm mod:", from != null ? from.name + " (bản sao)" : "Nhóm mới");
        if (name == null || name.trim().isEmpty()) return;
        ModProfile p = new ModProfile(null, name, from != null ? from.values : new LinkedHashMap<>());
        List<ModProfile> next = new ArrayList<>(host.profiles());
        next.add(p);
        if (host.saveProfiles(next)) {
            dirty = false;
            reload(p.id);
            ManagerLog.info("Thêm nhóm mod " + p.name + ".");
        }
    }

    private void renameGroup() {
        if (current == null) return;
        String name = JOptionPane.showInputDialog(this, "Tên mới:", current.name);
        if (name == null || name.trim().isEmpty()) return;
        List<ModProfile> next = new ArrayList<>(host.profiles());
        next.replaceAll(p -> p.id.equals(current.id) ? p.withName(name) : p);
        if (host.saveProfiles(next)) {
            dirty = false;
            reload(current.id);
        }
    }

    private void deleteGroup() {
        if (current == null) return;
        int r = JOptionPane.showConfirmDialog(this, "Xoá nhóm \"" + current.name + "\"? " + memberIds.size()
            + " tài khoản sẽ không còn nhóm mod (cài đặt trong game giữ nguyên).", "Xoá nhóm mod", JOptionPane.OK_CANCEL_OPTION);
        if (r != JOptionPane.OK_OPTION) return;
        List<Account> accounts = new ArrayList<>(host.accounts());
        accounts.replaceAll(a -> a.profileId.equals(current.id) ? a.withProfile("") : a);
        List<ModProfile> next = new ArrayList<>(host.profiles());
        next.removeIf(p -> p.id.equals(current.id));
        if (host.saveAccounts(accounts) && host.saveProfiles(next)) {
            ManagerLog.info("Xoá nhóm mod " + current.name + ".");
            dirty = false;
            current = null;
            reload(null);
        }
    }

    private void save(boolean apply) {
        if (current == null) return;
        List<String> outside = new ArrayList<>();
        for (ModCatalog.Feature f : ModCatalog.all()) {
            String v = values.get(f.key);
            if (v != null && f.check(v) == null && f.outsideMechanics(v)) {
                outside.add(f.label + " = " + v + " (" + f.mechanics + ")");
            }
        }
        List<String> spends = new ArrayList<>();
        for (ModCatalog.Feature f : ModCatalog.all()) {
            if (f.tier == ModCatalog.Tier.SPENDS && "1".equals(values.get(f.key))) {
                spends.add(f.label);
            }
        }
        if (!spends.isEmpty() && JOptionPane.showConfirmDialog(this,
            "Nhóm này bật tính năng tiêu ngọc / tài nguyên cho " + memberIds.size() + " tài khoản:\n- "
                + String.join("\n- ", spends) + "\n\nCó giới hạn mỗi phiên và được ghi nhật ký. Vẫn lưu?",
            "Tiêu tài nguyên", JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        if (!outside.isEmpty() && JOptionPane.showConfirmDialog(this,
            "Các giá trị sau nằm ngoài cơ chế game, người dùng tự chịu trách nhiệm:\n- " + String.join("\n- ", outside)
                + "\n\nVẫn lưu?", "Ngoài cơ chế game", JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE)
            != JOptionPane.OK_OPTION) {
            return;
        }
        ModProfile updated = current.withValues(values);
        List<ModProfile> profiles = new ArrayList<>(host.profiles());
        profiles.replaceAll(p -> p.id.equals(updated.id) ? updated : p);
        List<Account> accounts = new ArrayList<>(host.accounts());
        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);
            boolean in = memberIds.contains(a.id);
            if (in && !a.profileId.equals(updated.id)) {
                accounts.set(i, a.withProfile(updated.id));
            } else if (!in && a.profileId.equals(updated.id)) {
                accounts.set(i, a.withProfile(""));
            }
        }
        if (!host.saveProfiles(profiles) || !host.saveAccounts(accounts)) return;
        ManagerLog.info("Lưu nhóm mod " + updated.name + " (" + memberIds.size() + " tài khoản).");
        dirty = false;
        current = updated;
        if (apply) {
            List<String> live = new ArrayList<>();
            for (String id : memberIds) {
                if (host.inGame(id)) live.add(id);
            }
            host.applyMods(live);
        }
        reload(updated.id);
    }

    private void setDirty(boolean d) {
        dirty = d;
        dirtyLabel.setText(d ? "Có thay đổi chưa lưu" : " ");
        dirtyLabel.setForeground(new Color(170, 110, 0));
        updateButtons();
    }

    private void updateButtons() {
        int live = 0;
        for (String id : memberIds) {
            if (host.inGame(id)) live++;
        }
        saveApply.setText("Lưu và áp dụng (" + live + " đang trong game)");
    }

    private String groupName(String id) {
        for (ModProfile p : host.profiles()) {
            if (p.id.equals(id)) return p.name;
        }
        return "";
    }

    private final class FeatureModel extends AbstractTableModel {
        private final String[] cols = {"Quản lý", "Nhóm", "Tính năng", "Bật", "Số", "Đệm (s)", "Ghi chú"};

        public int getRowCount() { return ModCatalog.all().size(); }

        public int getColumnCount() { return cols.length; }

        @Override
        public String getColumnName(int c) { return cols[c]; }

        @Override
        public Class<?> getColumnClass(int c) { return c == 0 || c == 3 ? Boolean.class : Object.class; }

        @Override
        public boolean isCellEditable(int r, int c) {
            ModCatalog.Feature f = ModCatalog.all().get(r);
            boolean managed = values.containsKey(f.key);
            if (current == null) return false;
            if (c == 0) return true;
            if (c == 3) return managed && f.type == ModCatalog.Type.BOOL;
            if (c == 4) return managed && f.type != ModCatalog.Type.BOOL;
            if (c == 5) return managed && f.timed;
            return false;
        }

        public Object getValueAt(int r, int c) {
            ModCatalog.Feature f = ModCatalog.all().get(r);
            String v = values.get(f.key);
            switch (c) {
                case 0: return v != null;
                case 1: return f.section;
                case 2: return f.label;
                case 3: return f.type == ModCatalog.Type.BOOL ? (Object) "1".equals(v != null ? v : "0") : null;
                case 4: return f.type != ModCatalog.Type.BOOL ? (v != null ? v : f.def) : "";
                case 5: return f.timed ? values.getOrDefault(f.key + ".buf", String.valueOf(ModCatalog.DEFAULT_BUFFER_SEC)) : "";
                default:
                    String note = f.note;
                    if (!f.tier.badge.isEmpty()) note = "[" + f.tier.badge + "] " + note;
                    if (!f.mechanics.isEmpty()) note = note + (note.isEmpty() ? "" : " · ") + "cơ chế: " + f.mechanics;
                    return note;
            }
        }

        @Override
        public void setValueAt(Object val, int r, int c) {
            ModCatalog.Feature f = ModCatalog.all().get(r);
            if (c == 0) {
                if (Boolean.TRUE.equals(val)) {
                    values.put(f.key, f.def);
                    if (f.timed) values.put(f.key + ".buf", String.valueOf(ModCatalog.DEFAULT_BUFFER_SEC));
                } else {
                    values.remove(f.key);
                    values.remove(f.key + ".buf");
                }
            } else if (c == 3) {
                values.put(f.key, Boolean.TRUE.equals(val) ? "1" : "0");
            } else if (c == 4) {
                String s = String.valueOf(val).trim();
                String err = f.check(s);
                if (err != null) {
                    JOptionPane.showMessageDialog(ModGroupsPanel.this, f.label + ": " + err);
                    return;
                }
                values.put(f.key, s);
            } else if (c == 5) {
                values.put(f.key + ".buf", ModCatalog.validBuffer(String.valueOf(val).trim()));
            }
            setDirty(true);
            fireTableRowsUpdated(r, r);
        }
    }

    private final class MemberModel extends AbstractTableModel {
        private final String[] cols = {"", "Tài khoản", "Đang ở nhóm"};

        public int getRowCount() { return host.accounts().size(); }

        public int getColumnCount() { return cols.length; }

        @Override
        public String getColumnName(int c) { return cols[c]; }

        @Override
        public Class<?> getColumnClass(int c) { return c == 0 ? Boolean.class : Object.class; }

        @Override
        public boolean isCellEditable(int r, int c) { return c == 0 && current != null; }

        public Object getValueAt(int r, int c) {
            Account a = host.accounts().get(r);
            if (c == 0) return memberIds.contains(a.id);
            if (c == 1) return a.label + (host.inGame(a.id) ? " · trong game" : "");
            String g = groupName(a.profileId);
            return g.isEmpty() ? "—" : g;
        }

        @Override
        public void setValueAt(Object val, int r, int c) {
            Account a = host.accounts().get(r);
            if (Boolean.TRUE.equals(val)) memberIds.add(a.id); else memberIds.remove(a.id);
            setDirty(true);
            fireTableRowsUpdated(r, r);
        }
    }

    private static final class NoteRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
            super.getTableCellRendererComponent(t, v, sel, focus, r, c);
            setToolTipText(c == 6 && v != null && !v.toString().isEmpty() ? v.toString() : null);
            if (!sel) setForeground(c == 6 ? Color.GRAY : t.getForeground());
            return this;
        }
    }
}
