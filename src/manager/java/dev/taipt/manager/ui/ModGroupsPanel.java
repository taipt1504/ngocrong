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

        /** "Đã áp 5/5 slot · 98 ms" for the last apply, "" before any. */
        String applySummary();

        /** @return the unsaved edits left by the last run, or null */
        ManagerStore.Draft loadDraft();

        void saveDraft(ManagerStore.Draft draft);

        void clearDraft();
    }

    private final Host host;
    private final DefaultListModel<ModProfile> groupModel = new DefaultListModel<>();
    private final JList<ModProfile> groups = new JList<ModProfile>(groupModel) {
        @Override
        protected void paintComponent(java.awt.Graphics g) {
            super.paintComponent(g);
            if (groupModel.isEmpty()) {
                g.setColor(Theme.muted());
                g.setFont(getFont());
                g.drawString("Chưa có nhóm nào.", Theme.S3, Theme.S4 + 8);
                g.drawString("Bấm \"Thêm\" để tạo nhóm đầu tiên.", Theme.S3, Theme.S4 + 28);
            }
        }
    };
    private final FeatureCards cards = new FeatureCards(() -> setDirty(true));
    private final JCheckBox onlyManaged = new JCheckBox("Chỉ hiện tính năng đang quản lý");
    private String category = "";
    private String query = "";
    private final MemberModel members = new MemberModel();
    private final JButton saveApply = new JButton();
    private final JLabel dirtyLabel = new JLabel(" ");
    private final JLabel applyLabel = new JLabel(" ");
    /** Id of the group whose values the cards show (they edit the values map in place). */
    private String shown;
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
            if (!e.getValueIsAdjusting() && !reloading && groups.getSelectedValue() != current) {
                select(groups.getSelectedValue());
            }
        });
        groups.setFixedCellHeight(30);
        groups.setCellRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean sel, boolean focus) {
                super.getListCellRendererComponent(l, v, i, sel, focus);
                ModProfile p = (ModProfile) v;
                int n = 0;
                for (Account a : host.accounts()) {
                    if (a.profileId.equals(p.id)) n++;
                }
                setText(p.name + (n > 0 ? "   · " + n + " tài khoản" : ""));
                setIcon(Icons.icon(Icons.GROUP, 14));
                setIconTextGap(8);
                setBorder(BorderFactory.createEmptyBorder(0, Theme.S2, 0, Theme.S2));
                return this;
            }
        });
        JButton add = Theme.tool(new JButton("Thêm", Icons.icon(Icons.ADD, 14)));
        JButton rename = Theme.tool(new JButton("Đổi tên", Icons.icon(Icons.EDIT, 14)));
        JButton copy = Theme.tool(new JButton("Nhân bản", Icons.icon(Icons.GROUP, 14)));
        JButton delete = Theme.tool(new JButton("Xoá", Icons.icon(Icons.DELETE, 14)));
        add.addActionListener(e -> addGroup(null));
        copy.addActionListener(e -> {
            if (current != null) addGroup(current);
        });
        rename.addActionListener(e -> renameGroup());
        delete.addActionListener(e -> deleteGroup());
        JPanel groupButtons = new JPanel(new GridLayout(2, 2, Theme.S1, Theme.S1));
        groupButtons.setBorder(BorderFactory.createEmptyBorder(Theme.S1, Theme.S1, Theme.S2, Theme.S1));
        groupButtons.add(add);
        groupButtons.add(rename);
        groupButtons.add(copy);
        groupButtons.add(delete);
        JScrollPane groupScroll = new JScrollPane(groups);
        groupScroll.setBorder(Theme.lines(1, 0, 1, 0));
        JPanel left = new JPanel(new BorderLayout());
        left.add(head("Nhóm mod", Icons.GROUP), BorderLayout.NORTH);
        left.add(groupScroll, BorderLayout.CENTER);
        left.add(groupButtons, BorderLayout.SOUTH);
        left.setPreferredSize(new Dimension(230, 400));

        // category chips (wrap to a second line when narrow), then search and "only managed"
        JPanel filters = new JPanel(new WrapLayout(FlowLayout.LEFT, Theme.S1, Theme.S1 / 2));
        javax.swing.ButtonGroup cats = new javax.swing.ButtonGroup();
        List<String> catNames = new ArrayList<>();
        catNames.add("Tất cả");
        catNames.addAll(ModCatalog.CATEGORIES);
        for (String c : catNames) {
            javax.swing.JToggleButton b = new javax.swing.JToggleButton(c, Icons.icon(Icons.ofCategory(c), 14), c.equals("Tất cả"));
            b.setFocusable(false);
            b.putClientProperty("JButton.buttonType", "roundRect");
            b.addActionListener(e -> {
                category = c.equals("Tất cả") ? "" : c;
                applyFilter();
            });
            cats.add(b);
            filters.add(b);
        }
        search = new javax.swing.JTextField(18);
        Theme.search(search, "Tìm tính năng…");
        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { typed(search.getText()); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { typed(search.getText()); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { typed(search.getText()); }
        });
        onlyManaged.setFocusable(false);
        onlyManaged.addActionListener(e -> applyFilter());
        JPanel searchRow = new JPanel(new BorderLayout(Theme.S2, 0));
        searchRow.add(search, BorderLayout.WEST);
        searchRow.add(onlyManaged, BorderLayout.CENTER);
        JPanel filterBar = new JPanel(new BorderLayout(0, Theme.S2));
        filterBar.setBorder(BorderFactory.createEmptyBorder(0, Theme.S2, Theme.S2, Theme.S2));
        filterBar.add(filters, BorderLayout.NORTH);
        filterBar.add(searchRow, BorderLayout.SOUTH);
        javax.swing.JScrollPane cardScroll = new javax.swing.JScrollPane(cards);
        cardScroll.getVerticalScrollBar().setUnitIncrement(16);
        cardScroll.setBorder(Theme.lines(1, 0, 0, 0));
        JPanel top = new JPanel(new BorderLayout());
        top.add(head("Tính năng của nhóm", Icons.SWORD), BorderLayout.NORTH);
        top.add(filterBar, BorderLayout.CENTER);
        filters.addComponentListener(new java.awt.event.ComponentAdapter() {
            private int width = -1;

            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                if (filters.getWidth() != width) { // the wrapped height depends on the width: ask for it again
                    width = filters.getWidth();
                    javax.swing.SwingUtilities.invokeLater(top::revalidate);
                }
            }
        });
        JPanel center = new JPanel(new BorderLayout());
        center.add(top, BorderLayout.NORTH);
        center.add(cardScroll, BorderLayout.CENTER);

        EmptyTable memberTable = new EmptyTable(members, "Chưa có tài khoản.\nThêm ở tab Tài khoản.");
        memberTable.setRowHeight(26);
        memberTable.getColumnModel().getColumn(0).setMaxWidth(30);
        JButton save = new JButton("Lưu");
        save.addActionListener(e -> save(false));
        saveApply.addActionListener(e -> save(true));
        saveApply.setIcon(Icons.icon(Icons.APPLY, 14, java.awt.Color.WHITE));
        Theme.primary(saveApply);
        dirtyLabel.setBorder(BorderFactory.createEmptyBorder(0, Theme.S1, 0, 0));
        JPanel saveButtons = new JPanel(new BorderLayout(Theme.S2, 0));
        saveButtons.add(save, BorderLayout.WEST);
        saveButtons.add(saveApply, BorderLayout.CENTER);
        JPanel saveRow = new JPanel(new BorderLayout(0, Theme.S1));
        saveRow.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S2, Theme.S2, Theme.S2));
        saveRow.add(dirtyLabel, BorderLayout.NORTH);
        saveRow.add(saveButtons, BorderLayout.CENTER);
        applyLabel.setBorder(BorderFactory.createEmptyBorder(0, Theme.S1, 0, 0));
        saveRow.add(applyLabel, BorderLayout.SOUTH);
        JScrollPane memberScroll = new JScrollPane(memberTable);
        memberScroll.setBorder(Theme.lines(1, 0, 1, 0));
        JPanel right = new JPanel(new BorderLayout());
        right.add(head("Thành viên", Icons.USER), BorderLayout.NORTH);
        right.add(memberScroll, BorderLayout.CENTER);
        right.add(saveRow, BorderLayout.SOUTH);
        right.setPreferredSize(new Dimension(300, 400));

        JSplitPane inner = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, center, right);
        inner.setResizeWeight(1);
        inner.setBorder(null);
        JSplitPane outer = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, inner);
        outer.setBorder(null);
        add(outer, BorderLayout.CENTER);
        JLabel hint = Theme.note("Mod được áp một lần khi tài khoản vào game và khi bấm \"Lưu và áp dụng\". "
            + "Auto item: dùng lại sau khi hết hiệu lực + đệm + ngẫu nhiên 0–3 s.");
        hint.setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 0, 0, 0),
            BorderFactory.createEmptyBorder(Theme.S1, Theme.S3, Theme.S1, Theme.S3)));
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
        reloading = true; // clearing the list would select nothing, then the group again: two rebuilds of every card
        try {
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
        } finally {
            reloading = false;
        }
    }

    private boolean reloading;

    /** Account states changed: refresh the member list's "trong game" column and the apply button. */
    void refreshMembers() {
        if (members.getRowCount() > 0) members.fireTableRowsUpdated(0, members.getRowCount() - 1); // keeps the selection
        groups.repaint(); // member counts
        updateButtons();
        String applied = host.applySummary();
        applyLabel.setText(applied.isEmpty() ? " " : applied);
        applyLabel.setForeground(applied.contains("lỗi") ? Theme.err() : applied.contains("thiếu") || applied.contains("chờ")
            || applied.contains("chưa") ? Theme.waitColor() : Theme.ok());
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
        // the group just saved, shown again with the same values: keep the cards (rebuilding them all costs 20-60 ms)
        boolean same = p != null && shown != null && p.id.equals(shown) && p.values.equals(values);
        current = p;
        if (!same) values = p != null ? new LinkedHashMap<>(p.values) : new LinkedHashMap<>();
        memberIds = new LinkedHashSet<>();
        if (p != null) {
            for (Account a : host.accounts()) {
                if (a.profileId.equals(p.id)) memberIds.add(a.id);
            }
        }
        setDirty(false);
        if (!same) cards.show(values, p != null);
        shown = p != null ? p.id : null;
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
        long perfT0 = dev.taipt.manager.perf.Perf.start();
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
            host.applyMods(new ArrayList<>(memberIds)); // in game: applied next tick; logging in: on entering the game
        }
        reload(updated.id);
        dev.taipt.manager.perf.Perf.end("ui.groups.save", perfT0); // probe 9
    }

    private void setDirty(boolean d) {
        long perfT0 = dev.taipt.manager.perf.Perf.start();
        dirty = d;
        if (d && current != null) {
            host.saveDraft(new ManagerStore.Draft(current.id, new LinkedHashMap<>(values), new ArrayList<>(memberIds)));
        } else if (!d) {
            host.clearDraft();
        }
        dirtyLabel.setText(d ? "● Có thay đổi chưa lưu" : " ");
        dirtyLabel.setForeground(Theme.waitColor());
        updateButtons();
        dev.taipt.manager.perf.Perf.end("ui.groups.dirty", perfT0); // probe 9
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

    /** The theme changed: rebuild the cards, which keep their colors. */
    void restyle() {
        applyFilter();
        groups.repaint();
    }

    private static JLabel head(String text, String icon) {
        JLabel l = Theme.header(text, icon);
        l.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S2, Theme.S2, 0));
        return l;
    }

    private javax.swing.JTextField search;
    /** When the search field last changed (System.nanoTime), for the M6 probe; 0 when no search is pending. */
    private long typedAt;

    /** Filters 120 ms after the last keystroke (docs/design/control-manager.md M6), not on every character. */
    private final javax.swing.Timer searchDelay = new javax.swing.Timer(120, e -> applyFilter());

    private void typed(String text) {
        typedAt = System.nanoTime();
        query = text;
        searchDelay.setRepeats(false);
        searchDelay.restart();
    }

    private void applyFilter() {
        cards.filter(category, query, onlyManaged.isSelected());
        if (typedAt != 0L) {
            dev.taipt.manager.perf.Perf.record("ui.search", (System.nanoTime() - typedAt) / 1000L); // M6
            typedAt = 0L;
        }
    }

    // ---- commands (palette, window shortcuts) ---------------------------------------------------------------------

    /** ⌘/Ctrl+N on this page. */
    void addGroupFromCommand() {
        addGroup(null);
    }

    /** ⌘/Ctrl+S, ⌘/Ctrl+Enter. */
    void saveFromCommand(boolean apply) {
        save(apply);
    }

    /** ⌘/Ctrl+F on this page. */
    void focusSearch() {
        search.requestFocusInWindow();
        search.selectAll();
    }

    /** A feature card chosen in the palette: every category, the card's title in the search field. */
    void showFeature(String title) {
        search.setText(title);
        applyFilter();
    }

    // ---- bench (perf.PerfRun, only with -Dnro.perf=true) -------------------------------------------------------

    /** "Lưu và áp dụng" of the selected group after editing these values, as the cards and the button do. */
    void perfSaveAndApply(Map<String, String> changes) {
        if (current == null) return;
        values.putAll(changes);
        setDirty(true);
        save(true);
    }

    /** Types text into the feature search field (one call per keystroke). */
    void perfSearch(String text) {
        search.setText(text);
    }
}
