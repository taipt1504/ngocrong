package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Color;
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
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.AbstractTableModel;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.mod.ModProfile;
import dev.taipt.manager.store.ManagerStore;

/**
 * The "Nhóm mod" tab (MODS.md section 6): groups on the left, the selected group's features in the middle, members on
 * the right. Edits stay in the panel until "Lưu", with a draft on disk so a quit does not lose them (restored, still
 * unsaved, on the next start). Swing thread only.
 */
final class ModGroupsPanel extends JPanel {
    interface Host {
        List<ModProfile> profiles();

        List<Account> accounts();

        boolean saveProfiles(List<ModProfile> profiles);

        boolean saveAccounts(List<Account> accounts);

        boolean inGame(String accountId);

        void applyMods(Collection<String> accountIds);

        /** @return the unsaved edits left by the last run, or null */
        ManagerStore.Draft loadDraft();

        void saveDraft(ManagerStore.Draft draft);

        void clearDraft();
    }

    private final Host host;
    private final DefaultListModel<ModProfile> groupModel = new DefaultListModel<>();
    private final JList<ModProfile> groups = new JList<>(groupModel);
    private final FeatureCards cards = new FeatureCards(() -> setDirty(true));
    private final JCheckBox onlyManaged = new JCheckBox("Chỉ hiện tính năng đang quản lý");
    private String category = "";
    private String query = "";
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
        add.setIcon(Icons.icon(Icons.ADD, 14));
        rename.setIcon(Icons.icon(Icons.EDIT, 14));
        copy.setIcon(Icons.icon(Icons.GROUP, 14));
        delete.setIcon(Icons.icon(Icons.DELETE, 14));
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

        JPanel filters = new JPanel(new WrapLayout(FlowLayout.LEFT, 4, 2));
        javax.swing.ButtonGroup cats = new javax.swing.ButtonGroup();
        List<String> catNames = new ArrayList<>();
        catNames.add("Tất cả");
        catNames.addAll(ModCatalog.CATEGORIES);
        for (String c : catNames) {
            javax.swing.JToggleButton b = new javax.swing.JToggleButton(c, Icons.icon(Icons.ofCategory(c), 14), c.equals("Tất cả"));
            b.setFocusable(false);
            b.addActionListener(e -> {
                category = c.equals("Tất cả") ? "" : c;
                applyFilter();
            });
            cats.add(b);
            filters.add(b);
        }
        javax.swing.JTextField search = new javax.swing.JTextField(12);
        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { query = search.getText(); applyFilter(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { query = search.getText(); applyFilter(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { query = search.getText(); applyFilter(); }
        });
        onlyManaged.setFocusable(false);
        onlyManaged.addActionListener(e -> applyFilter());
        JPanel filterRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 2));
        filterRight.add(new JLabel("Tìm"));
        filterRight.add(search);
        filterRight.add(onlyManaged);
        JPanel filterBar = new JPanel(new BorderLayout());
        filterBar.add(filters, BorderLayout.CENTER);
        filterBar.add(filterRight, BorderLayout.SOUTH);
        javax.swing.JScrollPane cardScroll = new javax.swing.JScrollPane(cards);
        cardScroll.getVerticalScrollBar().setUnitIncrement(16);
        cardScroll.setBorder(BorderFactory.createEmptyBorder());
        JPanel center = new JPanel(new BorderLayout(0, 4));
        center.setBorder(BorderFactory.createTitledBorder("Tính năng của nhóm"));
        center.add(filterBar, BorderLayout.NORTH);
        center.add(cardScroll, BorderLayout.CENTER);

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
        ManagerStore.Draft draft = host.loadDraft();
        reload(draft != null ? draft.profileId : null);
        if (draft != null && current != null && current.id.equals(draft.profileId)) {
            values = new LinkedHashMap<>(draft.values);
            memberIds = new LinkedHashSet<>();
            for (Account a : host.accounts()) {
                if (draft.memberIds.contains(a.id)) memberIds.add(a.id);
            }
            cards.show(values, true);
            members.fireTableDataChanged();
            setDirty(true);
            dirtyLabel.setText("Có thay đổi chưa lưu (từ lần trước)");
            ManagerLog.info("Mở lại thay đổi chưa lưu của nhóm mod " + current.name + ": bấm Lưu để giữ.");
        }
    }

    /** The config was replaced (import): drop the working copy and show the new groups. */
    void discardAndReload() {
        setDirty(false);
        current = null;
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
        cards.show(values, p != null);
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
        if (values.containsKey("tg") && values.containsKey("td")) {
            JOptionPane.showMessageDialog(this, "\"Tốc game\" (thẻ Di chuyển) và \"Độ dài khung hình\" (thẻ Nhẹ máy) cùng"
                + " chỉnh một giá trị trong game. Chỉ quản lý một trong hai.", "Lưu nhóm", JOptionPane.WARNING_MESSAGE);
            return;
        }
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
        if (d && current != null) {
            host.saveDraft(new ManagerStore.Draft(current.id, new LinkedHashMap<>(values), new ArrayList<>(memberIds)));
        } else if (!d) {
            host.clearDraft();
        }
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

    private void applyFilter() {
        cards.filter(category, query, onlyManaged.isSelected());
    }
}
