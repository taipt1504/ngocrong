package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.AbstractTableModel;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.mod.ModProfile;
import dev.taipt.manager.store.ManagerStore;
import dev.taipt.manager.ui.groups.ConfirmSheet;
import dev.taipt.manager.ui.groups.GroupDiff;
import dev.taipt.manager.ui.groups.SpendCheck;
import dev.taipt.manager.ui.groups.UndoStack;

/**
 * Nhóm mod in four columns (docs/design/control-manager.md 3.2, MODS.md section 6): groups and members | search and the
 * 14 categories with their on/total counts | the cards of the category | the change list before saving, undo / redo,
 * Lưu, Lưu và áp dụng, the last apply and the saved versions. Edits stay in the panel until "Lưu", with a draft on disk
 * so a quit does not lose them (restored, still unsaved, on the next start). Every save goes through SpendCheck: one
 * box, only when a spending key turns on, an account joins a group that spends, or a value leaves the mechanics.
 * Swing thread only.
 */
final class ModGroupsPanel extends JPanel {
    interface Host {
        List<ModProfile> profiles();

        List<Account> accounts();

        boolean saveProfiles(List<ModProfile> profiles);

        boolean saveAccounts(List<Account> accounts);

        boolean inGame(String accountId);

        /** The map the account's character stands in, -1 when it is not in game. */
        int mapOf(String accountId);

        void applyMods(Collection<String> accountIds);

        /** "Đã áp 5/5 slot · 98 ms" for the last apply, "" before any. */
        String applySummary();

        /** @return the unsaved edits left by the last run, or null */
        ManagerStore.Draft loadDraft();

        void saveDraft(ManagerStore.Draft draft);

        void clearDraft();

        /** Keeps the group's values before and after a save in its history (off the Swing thread). */
        void saveVersions(String profileId, Map<String, String> before, Map<String, String> after);

        /** Reads the group's saved versions off the Swing thread, then hands them over on it. */
        void loadVersions(String profileId, java.util.function.Consumer<List<ManagerStore.Version>> done);
    }

    /** The working copy at one moment, for undo. Immutable. */
    private static final class Snap {
        final Map<String, String> values;
        final Set<String> members;

        Snap(Map<String, String> values, Set<String> members) {
            this.values = new LinkedHashMap<>(values);
            this.members = new LinkedHashSet<>(members);
        }
    }

    private static final String ALL = "Tất cả";
    private final Host host;
    private final DefaultListModel<ModProfile> groupModel = new DefaultListModel<>();
    private final JList<ModProfile> groups = new JList<ModProfile>(groupModel) {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (groupModel.isEmpty()) {
                g.setColor(Theme.muted());
                g.setFont(getFont());
                g.drawString("Nhóm mod gom cài đặt", Theme.S3, Theme.S4 + 8);
                g.drawString("cho nhiều tài khoản.", Theme.S3, Theme.S4 + 26);
                g.drawString("Bấm \"Thêm\" để tạo nhóm.", Theme.S3, Theme.S4 + 44);
            }
        }
    };
    private final FeatureCards cards = new FeatureCards(this::edited);
    private final JCheckBox onlyManaged = new JCheckBox("Chỉ đang quản lý");
    private final DefaultListModel<String> catModel = new DefaultListModel<>();
    private final JList<String> categories = new JList<>(catModel);
    private String category = "";
    private String query = "";
    private final MemberModel members = new MemberModel();
    private final JLabel memberTitle = Theme.header("Thành viên", Icons.USER);
    private final JButton save = new JButton("Lưu");
    private final JButton saveApply = new JButton();
    private final JButton undoButton = Theme.tool(new JButton("Hoàn tác", Icons.icon(Icons.REFRESH, 14)));
    private final JButton redoButton = Theme.tool(new JButton("Làm lại"));
    private final JLabel changesTitle = Theme.header("Thay đổi", Icons.EDIT);
    private final JPanel changeList = new JPanel();
    private final JLabel applyLabel = new JLabel(" ");
    private final JLabel errorLabel = new JLabel(" ");
    private final UndoStack<Snap> undo = new UndoStack<>(100);
    private Snap last;
    /** Id of the group whose values the cards show (they edit the values map in place). */
    private String shown;
    /** Working copy of the selected group's values and members. */
    private Map<String, String> values = new LinkedHashMap<>();
    private Set<String> memberIds = new LinkedHashSet<>();
    private ModProfile current;
    private boolean dirty;
    private GroupDiff diff = GroupDiff.of(new LinkedHashMap<String, String>(), new LinkedHashMap<String, String>(),
        new LinkedHashSet<String>(), new LinkedHashSet<String>());

    /**
     * The maps where the group's characters stand now ("Chỉ định quái để đánh" lists only their mobs); when none of
     * them is in game, where any character stands.
     */
    private Set<Integer> currentMaps() {
        Set<Integer> maps = new LinkedHashSet<>();
        for (String id : memberIds) {
            int m = host.mapOf(id);
            if (m >= 0) maps.add(m);
        }
        if (maps.isEmpty()) {
            for (Account a : host.accounts()) {
                int m = host.mapOf(a.id);
                if (m >= 0) maps.add(m);
            }
        }
        return maps;
    }

    ModGroupsPanel(Host host) {
        super(new BorderLayout());
        this.host = host;
        cards.setCurrentMaps(this::currentMaps);
        JComponent col1 = groupsColumn();
        JComponent col2 = categoriesColumn();
        JComponent col4 = changesColumn();
        javax.swing.JScrollPane cardScroll = new javax.swing.JScrollPane(cards);
        cardScroll.getVerticalScrollBar().setUnitIncrement(16);
        cardScroll.setBorder(BorderFactory.createEmptyBorder());
        JPanel center = new JPanel(new BorderLayout());
        center.add(cardScroll, BorderLayout.CENTER);
        JLabel hint = Theme.note("Áp một lần khi tài khoản vào game và khi bấm \"Lưu và áp dụng\". Auto item: dùng lại sau khi"
            + " hết hiệu lực + đệm + ngẫu nhiên 0–3 s.");
        hint.setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 0, 0, 0),
            BorderFactory.createEmptyBorder(Theme.S1, Theme.S3, Theme.S1, Theme.S3)));
        center.add(hint, BorderLayout.SOUTH);
        JPanel west = new JPanel(new BorderLayout());
        west.add(col1, BorderLayout.WEST);
        west.add(col2, BorderLayout.CENTER);
        add(west, BorderLayout.WEST);
        add(center, BorderLayout.CENTER);
        add(col4, BorderLayout.EAST);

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
            last = snap();
            setDirty(true);
            ManagerLog.info("Mở lại thay đổi chưa lưu của nhóm mod " + current.name + ": bấm Lưu để giữ.");
        }
    }

    // ---- columns ------------------------------------------------------------------------------------------------

    private JComponent groupsColumn() {
        groups.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        groups.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !reloading && groups.getSelectedValue() != current) {
                select(groups.getSelectedValue());
            }
        });
        groups.setFixedCellHeight(30);
        groups.setCellRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean sel, boolean focus) {
                super.getListCellRendererComponent(l, v, i, sel, focus);
                ModProfile p = (ModProfile) v;
                int n = 0;
                for (Account a : host.accounts()) {
                    if (a.profileId.equals(p.id)) n++;
                }
                boolean draft = dirty && current != null && p.id.equals(current.id);
                setText("<html>" + p.name.replace("<", "&lt;") + (draft ? " <b>·</b> <i>chưa lưu</i>" : "")
                    + "</html>");
                setIcon(Icons.icon(Icons.GROUP, 14));
                setIconTextGap(8);
                setToolTipText(n + " tài khoản" + (draft ? ", có thay đổi chưa lưu" : ""));
                setBorder(BorderFactory.createEmptyBorder(0, Theme.S2, 0, Theme.S2));
                return this;
            }
        });
        JButton add = Theme.tool(new JButton("Thêm", Icons.icon(Icons.ADD, 14)));
        JButton rename = Theme.tool(new JButton("Đổi tên", Icons.icon(Icons.EDIT, 14)));
        JButton copy = Theme.tool(new JButton("Nhân bản", Icons.icon(Icons.GROUP, 14)));
        JButton delete = Theme.tool(new JButton("Xoá", Icons.icon(Icons.DELETE, 14)));
        add.setToolTipText("Thêm nhóm (" + dev.taipt.manager.ui.shell.Shortcuts.text(
            dev.taipt.manager.ui.shell.Shortcuts.menu(java.awt.event.KeyEvent.VK_N)) + ")");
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
        JPanel top = new JPanel(new BorderLayout());
        top.add(head("Nhóm", Icons.GROUP), BorderLayout.NORTH);
        top.add(groupScroll, BorderLayout.CENTER);
        top.add(groupButtons, BorderLayout.SOUTH);

        EmptyTable memberTable = new EmptyTable(members, "Chưa có tài khoản.\nThêm ở Tài khoản.");
        memberTable.setRowHeight(Theme.px(26));
        memberTable.setTableHeader(null);
        memberTable.getColumnModel().getColumn(0).setMaxWidth(30);
        memberTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(javax.swing.JTable t, Object v, boolean sel, boolean f, int r,
                                                           int c) {
                super.getTableCellRendererComponent(t, v, sel, f, r, c);
                Account a = host.accounts().get(r);
                boolean in = host.inGame(a.id);
                setIcon(new dev.taipt.manager.ui.fleet.StatusIcon(in ? dev.taipt.manager.ui.fleet.Kind.OK
                    : dev.taipt.manager.ui.fleet.Kind.IDLE, 10));
                setIconTextGap(6);
                String g = groupName(a.profileId);
                setToolTipText((in ? "Trong game" : "Chưa trong game") + (g.isEmpty() ? "" : " · đang ở nhóm " + g));
                return this;
            }
        });
        JScrollPane memberScroll = new JScrollPane(memberTable);
        memberScroll.setBorder(Theme.lines(1, 0, 0, 0));
        memberTitle.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S2, Theme.S1, 0));
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(memberTitle, BorderLayout.NORTH);
        bottom.add(memberScroll, BorderLayout.CENTER);

        JPanel col = new JPanel(new GridLayout(2, 1));
        col.add(top);
        col.add(bottom);
        col.setPreferredSize(new Dimension(Theme.px(220), Theme.px(400)));
        col.setBorder(Theme.lines(0, 0, 0, 1));
        return col;
    }

    private JComponent categoriesColumn() {
        search = new javax.swing.JTextField(14);
        cards.clearSearch = () -> search.setText("");
        Theme.search(search, "Tìm tính năng…");
        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { typed(search.getText()); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { typed(search.getText()); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { typed(search.getText()); }
        });
        onlyManaged.setFocusable(false);
        onlyManaged.addActionListener(e -> applyFilter());
        catModel.addElement(ALL);
        for (String c : ModCatalog.CATEGORIES) catModel.addElement(c);
        categories.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        categories.setSelectedIndex(0);
        categories.setFixedCellHeight(28);
        categories.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            String c = categories.getSelectedValue();
            category = c == null || c.equals(ALL) ? "" : c;
            applyFilter();
        });
        categories.setCellRenderer(new javax.swing.ListCellRenderer<String>() {
            private final JPanel row = new JPanel(new BorderLayout(Theme.S1, 0));
            private final JLabel name = new JLabel();
            private final JLabel count = new JLabel();

            {
                row.setBorder(BorderFactory.createEmptyBorder(0, Theme.S2, 0, Theme.S2));
                name.setIconTextGap(8);
                count.setFont(count.getFont().deriveFont(Font.PLAIN, Theme.pt(11.5f)));
                row.add(name, BorderLayout.CENTER);
                row.add(count, BorderLayout.EAST);
            }

            @Override
            public Component getListCellRendererComponent(JList<? extends String> l, String c, int i, boolean sel,
                                                          boolean focus) {
                name.setText(c);
                name.setIcon(Icons.icon(Icons.ofCategory(c), 14));
                int[] n = counts(c.equals(ALL) ? "" : c);
                count.setText(n[0] + "/" + n[1]);
                row.setOpaque(sel);
                row.setBackground(Theme.selected());
                name.setForeground(sel ? Theme.accent() : Theme.text());
                count.setForeground(n[0] > 0 ? (sel ? Theme.accent() : Theme.text()) : Theme.muted());
                row.getAccessibleContext().setAccessibleName(c + ", " + n[0] + " trên " + n[1] + " thẻ bật");
                return row;
            }
        });
        JPanel top = new JPanel(new BorderLayout(0, Theme.S1));
        top.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S2, Theme.S2, Theme.S2));
        top.add(search, BorderLayout.NORTH);
        top.add(onlyManaged, BorderLayout.CENTER);
        JScrollPane scroll = new JScrollPane(categories);
        scroll.setBorder(Theme.lines(1, 0, 0, 0));
        JPanel col = new JPanel(new BorderLayout());
        col.add(top, BorderLayout.NORTH);
        col.add(scroll, BorderLayout.CENTER);
        col.setPreferredSize(new Dimension(Theme.px(210), Theme.px(400)));
        col.setBorder(Theme.lines(0, 0, 0, 1));
        return col;
    }

    private JComponent changesColumn() {
        changeList.setLayout(new BoxLayout(changeList, BoxLayout.Y_AXIS));
        changeList.setBorder(BorderFactory.createEmptyBorder(Theme.S1, Theme.S2, Theme.S2, Theme.S2));
        JPanel listWrap = new JPanel(new BorderLayout());
        listWrap.add(changeList, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(listWrap, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBorder(Theme.lines(1, 0, 1, 0));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        changesTitle.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S2, Theme.S1, 0));

        String z = dev.taipt.manager.ui.shell.Shortcuts.text(dev.taipt.manager.ui.shell.Shortcuts.menu(
            java.awt.event.KeyEvent.VK_Z));
        undoButton.setToolTipText("Hoàn tác (" + z + ")");
        redoButton.setToolTipText("Làm lại (" + dev.taipt.manager.ui.shell.Shortcuts.text(
            dev.taipt.manager.ui.shell.Shortcuts.menuShift(java.awt.event.KeyEvent.VK_Z)) + ")");
        undoButton.addActionListener(e -> undo());
        redoButton.addActionListener(e -> redo());
        JButton history = Theme.tool(new JButton("Bản đã lưu…", Icons.icon(Icons.LOG, 14)));
        history.setToolTipText("Khôi phục một trong 10 bản đã lưu gần nhất của nhóm (qua bảng thay đổi, rồi Lưu)");
        history.addActionListener(e -> versionsMenu(history));
        JPanel undoRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        undoRow.add(undoButton);
        undoRow.add(redoButton);
        undoRow.add(history);

        save.setToolTipText("Lưu (" + dev.taipt.manager.ui.shell.Shortcuts.text(
            dev.taipt.manager.ui.shell.Shortcuts.menu(java.awt.event.KeyEvent.VK_S)) + ")");
        save.addActionListener(e -> save(false));
        saveApply.addActionListener(e -> save(true));
        saveApply.setIcon(Icons.icon(Icons.APPLY, 14, Theme.onAccent()));
        saveApply.setToolTipText("Lưu rồi áp ngay cho thành viên đang trong game ("
            + dev.taipt.manager.ui.shell.Shortcuts.text(dev.taipt.manager.ui.shell.Shortcuts.menu(
            java.awt.event.KeyEvent.VK_ENTER)) + ")");
        Theme.primary(saveApply);
        errorLabel.setForeground(Theme.err());
        JPanel buttons = new JPanel(new GridLayout(2, 1, 0, Theme.S1));
        buttons.add(save);
        buttons.add(saveApply);
        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S2, Theme.S2, Theme.S2));
        for (JComponent c : new JComponent[] {undoRow, errorLabel, buttons, applyLabel}) {
            c.setAlignmentX(LEFT_ALIGNMENT);
            bottom.add(c);
            bottom.add(Box.createVerticalStrut(Theme.S1));
        }
        JPanel col = new JPanel(new BorderLayout());
        col.add(changesTitle, BorderLayout.NORTH);
        col.add(scroll, BorderLayout.CENTER);
        col.add(bottom, BorderLayout.SOUTH);
        col.setPreferredSize(new Dimension(Theme.px(290), Theme.px(400)));
        col.setBorder(Theme.lines(0, 1, 0, 0));
        return col;
    }

    /** Cards on / cards of a category ("" for all): on = the main switch on, or managed for a card without one. */
    private int[] counts(String cat) {
        int on = 0;
        int all = 0;
        for (ModCatalog.Component c : ModCatalog.components()) {
            if (!c.built() || !cat.isEmpty() && !c.category.equals(cat)) continue;
            all++;
            boolean managed = false;
            for (String k : c.keys) managed |= values.containsKey(k);
            if (c.mainKey != null ? "1".equals(values.get(c.mainKey)) : managed) on++;
        }
        return new int[] {on, all};
    }

    // ---- groups -------------------------------------------------------------------------------------------------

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
        if (!isShowing()) return; // shown again: the next refresh catches up (a pump runs on every change)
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

    private String label(String accountId) {
        for (Account a : host.accounts()) {
            if (a.id.equals(accountId)) return Privacy.label(a);
        }
        return accountId;
    }

    private void save(boolean apply) {
        if (current == null) return;
        if (diff.errors() > 0) {
            JOptionPane.showMessageDialog(this, "Còn " + diff.errors() + " giá trị ngoài miền (đánh dấu đỏ trong bảng thay đổi)."
                + " Sửa rồi lưu lại.", "Nhóm mod", JOptionPane.WARNING_MESSAGE);
            return;
        }
        long perfT0 = dev.taipt.manager.perf.Perf.start();
        List<String> memberLabels = new ArrayList<>();
        List<String> joining = new ArrayList<>();
        for (String id : memberIds) {
            memberLabels.add(label(id));
            boolean was = false;
            for (Account a : host.accounts()) was |= a.id.equals(id) && a.profileId.equals(current.id);
            if (!was) joining.add(label(id));
        }
        SpendCheck.Ask ask = SpendCheck.save(current.values, values, memberLabels, joining);
        if (!ConfirmSheet.ask(this, apply ? "Lưu và áp dụng nhóm " + current.name : "Lưu nhóm " + current.name, ask)) {
            return;
        }
        Map<String, String> before = new LinkedHashMap<>(current.values);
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
        host.saveVersions(updated.id, before, updated.values);
        ManagerLog.info("Lưu nhóm mod " + updated.name + " (" + memberIds.size() + " tài khoản).");
        dirty = false;
        current = updated;
        if (apply) {
            host.applyMods(new ArrayList<>(memberIds)); // in game: applied next tick; logging in: on entering the game
        }
        reload(updated.id);
        dev.taipt.manager.perf.Perf.end("ui.groups.save", perfT0); // probe 9
    }

    // ---- edits, undo, change list -------------------------------------------------------------------------------

    private Snap snap() {
        return new Snap(values, memberIds);
    }

    /** A card or a member changed the working copy (already applied to values / memberIds). */
    private void edited() {
        Snap now = snap();
        if (last != null) {
            String what = "";
            for (String k : now.values.keySet()) {
                if (!now.values.get(k).equals(last.values.get(k))) what += k + ",";
            }
            for (String k : last.values.keySet()) {
                if (!now.values.containsKey(k)) what += k + ",";
            }
            if (!now.members.equals(last.members)) what += "members,";
            if (!what.isEmpty()) undo.edited(last, what, System.currentTimeMillis());
        }
        last = now;
        setDirty(true);
    }

    private void undo() {
        Snap s = undo.undo(snap());
        if (s != null) restore(s);
    }

    private void redo() {
        Snap s = undo.redo(snap());
        if (s != null) restore(s);
    }

    /** Puts a snapshot back into the working copy (same maps: the cards edit them in place) and rebuilds the cards. */
    private void restore(Snap s) {
        values.clear();
        values.putAll(s.values);
        memberIds.clear();
        memberIds.addAll(s.members);
        last = snap();
        cards.show(values, current != null);
        members.fireTableDataChanged();
        markDirty();
    }

    /** One change put back to the saved value, as an undoable edit. */
    private void revert(GroupDiff.Change c) {
        Snap before = snap();
        if (c.from == null) values.remove(c.key);
        else values.put(c.key, c.from);
        undo.edited(before, "", System.currentTimeMillis());
        last = snap();
        cards.show(values, current != null);
        markDirty();
    }

    private void revertMember(String id, boolean wasMember) {
        Snap before = snap();
        if (wasMember) memberIds.add(id);
        else memberIds.remove(id);
        undo.edited(before, "", System.currentTimeMillis());
        last = snap();
        members.fireTableDataChanged();
        markDirty();
    }

    /** The saved versions of the group: picking one loads it as edits (undoable, shown in the change list). */
    private void versionsMenu(JComponent anchor) {
        if (current == null) return;
        String id = current.id;
        host.loadVersions(id, list -> {
            if (current == null || !current.id.equals(id)) return;
            JPopupMenu m = new JPopupMenu();
            SimpleDateFormat fmt = new SimpleDateFormat("HH:mm dd/MM/yyyy");
            int shownCount = 0;
            for (ManagerStore.Version v : list) {
                if (v.values.equals(current.values)) continue; // the group as saved now
                int n = GroupDiff.of(current.values, v.values, memberIds, memberIds).changes.size();
                JMenuItem i = new JMenuItem(fmt.format(new Date(v.at)) + " · khác bản đang lưu " + n + " giá trị");
                i.addActionListener(e -> {
                    Snap before = snap();
                    values.clear();
                    values.putAll(v.values);
                    undo.edited(before, "", System.currentTimeMillis());
                    last = snap();
                    cards.show(values, true);
                    markDirty();
                });
                m.add(i);
                shownCount++;
            }
            if (shownCount == 0) {
                JMenuItem none = new JMenuItem("Chưa có bản đã lưu nào khác bản hiện tại");
                none.setEnabled(false);
                m.add(none);
            }
            m.show(anchor, 0, anchor.getHeight());
        });
    }

    private void markDirty() {
        dirty = true;
        afterChange();
    }

    private void setDirty(boolean d) {
        long perfT0 = dev.taipt.manager.perf.Perf.start();
        dirty = d;
        if (!d) {
            undo.clear();
            last = snap();
        }
        afterChange();
        dev.taipt.manager.perf.Perf.end("ui.groups.dirty", perfT0); // probe 9
    }

    private void afterChange() {
        Set<String> savedMembers = new LinkedHashSet<>();
        if (current != null) {
            for (Account a : host.accounts()) {
                if (a.profileId.equals(current.id)) savedMembers.add(a.id);
            }
        }
        diff = GroupDiff.of(current != null ? current.values : new LinkedHashMap<String, String>(), values, savedMembers,
            memberIds);
        if (dirty && current != null && !diff.isEmpty()) {
            host.saveDraft(new ManagerStore.Draft(current.id, new LinkedHashMap<>(values), new ArrayList<>(memberIds)));
        } else {
            host.clearDraft();
        }
        if (diff.isEmpty()) dirty = false;
        showChanges();
        updateButtons();
        categories.repaint();
        groups.repaint();
    }

    private void showChanges() {
        changeList.removeAll();
        changesTitle.setText("Thay đổi" + (diff.isEmpty() ? "" : " (" + diff.size() + ")"));
        if (diff.isEmpty()) {
            JLabel none = Theme.note("<html><div style='width:230px'>Chưa có thay đổi. Chỉnh thẻ ở giữa; mọi thay đổi hiện ở"
                + " đây trước khi lưu.</div></html>");
            changeList.add(none);
        }
        for (GroupDiff.Change c : diff.changes) changeList.add(changeRow(c));
        for (String id : diff.joined) changeList.add(memberRow(id, true));
        for (String id : diff.left) changeList.add(memberRow(id, false));
        changeList.revalidate();
        changeList.repaint();
        int errors = diff.errors();
        errorLabel.setText(errors == 0 ? " " : errors + " lỗi: sửa giá trị đánh dấu đỏ trước khi lưu");
        errorLabel.setIcon(errors == 0 ? null : Icons.icon(Icons.WARN, 14, Theme.err()));
        save.setEnabled(current != null && !diff.isEmpty() && errors == 0);
        saveApply.setEnabled(current != null && errors == 0);
        undoButton.setEnabled(undo.canUndo());
        redoButton.setEnabled(undo.canRedo());
    }

    private JComponent changeRow(GroupDiff.Change c) {
        String title = c.card.isEmpty() || c.card.equals(c.label) ? c.label : c.card + " · " + c.label;
        Color to = c.error != null ? Theme.err() : c.spendsOn ? Theme.err() : Theme.text();
        String extra = c.error != null ? "<br><span style='color:" + hex(Theme.err()) + "'>" + esc(c.error) + "</span>"
            : c.spendsOn ? "<br><span style='color:" + hex(Theme.err()) + "'>tiêu tài nguyên: hỏi khi lưu</span>" : "";
        JLabel text = new JLabel("<html><div style='width:200px'><b>" + esc(title) + "</b><br><span style='color:"
            + hex(Theme.muted()) + "'>" + esc(c.fromText) + "</span> → <span style='color:" + hex(to) + "'>" + esc(c.toText)
            + "</span>" + extra + "</div></html>");
        return row(text, "Trả về giá trị đã lưu", () -> revert(c));
    }

    private JComponent memberRow(String id, boolean joined) {
        JLabel text = new JLabel("<html><div style='width:200px'><b>" + esc(label(id)) + "</b><br>" + (joined
            ? "vào nhóm" : "rời nhóm") + "</div></html>");
        return row(text, joined ? "Bỏ khỏi nhóm" : "Giữ trong nhóm", () -> revertMember(id, !joined));
    }

    private static JComponent row(JLabel text, String tip, Runnable revert) {
        JPanel p = new JPanel(new BorderLayout(Theme.S1, 0));
        p.setBorder(BorderFactory.createCompoundBorder(Theme.lines(0, 0, 1, 0),
            BorderFactory.createEmptyBorder(Theme.S1, 0, Theme.S1, 0)));
        JButton back = Theme.tool(new JButton(Icons.icon(Icons.REFRESH, 12)));
        back.setToolTipText(tip);
        back.getAccessibleContext().setAccessibleName(tip);
        back.addActionListener(e -> revert.run());
        p.add(text, BorderLayout.CENTER);
        p.add(back, BorderLayout.EAST);
        p.setAlignmentX(LEFT_ALIGNMENT);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, p.getPreferredSize().height));
        return p;
    }

    private static String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static String hex(Color c) {
        return String.format("#%02x%02x%02x", c.getRed(), c.getGreen(), c.getBlue());
    }

    private void updateButtons() {
        int live = 0;
        for (String id : memberIds) {
            if (host.inGame(id)) live++;
        }
        saveApply.setText("Lưu và áp dụng (" + live + " trong game)");
        memberTitle.setText("Thành viên (" + memberIds.size() + ")");
    }

    private String groupName(String id) {
        for (ModProfile p : host.profiles()) {
            if (p.id.equals(id)) return p.name;
        }
        return "";
    }

    private final class MemberModel extends AbstractTableModel {
        private final String[] cols = {"", "Tài khoản"};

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
            String g = groupName(a.profileId);
            return Privacy.label(a) + (current != null && !g.isEmpty() && !a.profileId.equals(current.id) ? "  (" + g + ")" : "");
        }

        @Override
        public void setValueAt(Object val, int r, int c) {
            Account a = host.accounts().get(r);
            if (Boolean.TRUE.equals(val)) memberIds.add(a.id); else memberIds.remove(a.id);
            edited();
            fireTableRowsUpdated(r, r);
        }
    }

    /** The theme changed: rebuild the cards, which keep their colors. */
    void restyle() {
        applyFilter();
        cards.show(values, current != null);
        showChanges();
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
        // a search looks in every category: the list says so instead of hiding matches in another one
        cards.filter(query.trim().isEmpty() ? category : "", query, onlyManaged.isSelected());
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

    /** ⌘/Ctrl+Z, ⌘/Ctrl+Shift+Z. */
    void undoFromCommand(boolean redo) {
        if (redo) redo();
        else undo();
    }

    /** ⌘/Ctrl+F on this page. */
    void focusSearch() {
        search.requestFocusInWindow();
        search.selectAll();
    }

    /** A feature card chosen in the palette: its title in the search field (searches every category). */
    void showFeature(String title) {
        search.setText(title);
        query = title;
        applyFilter();
    }

    // ---- first switch ----------------------------------------------------------------------------------------------

    /**
     * Lays the page out at its section's size and paints it once off screen while it is still hidden, one piece per
     * Swing event (a column, or one card of the card list), so the first switch to Nhóm mod finds the layout done and
     * the text, HTML views and icons already measured and cached; that first paint was 50–150 ms in one event (bench,
     * docs/design/control-manager-bench.md). Stops as soon as the page is shown. Swing thread only.
     */
    void prewarm() {
        java.awt.Container parent = getParent();
        if (isShowing() || parent == null || parent.getWidth() <= 0) return;
        long t0 = dev.taipt.manager.perf.Perf.start();
        java.awt.Insets in = parent.getInsets();
        setBounds(in.left, in.top, parent.getWidth() - in.left - in.right, parent.getHeight() - in.top - in.bottom);
        validate();
        dev.taipt.manager.perf.Perf.end("ui.groups.prewarm", t0);
        List<JComponent> pieces = new ArrayList<>();
        pieces(this, pieces);
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(Math.max(1, getWidth()),
            Math.max(1, getHeight()), java.awt.image.BufferedImage.TYPE_INT_ARGB);
        int[] next = {0};
        javax.swing.Timer t = new javax.swing.Timer(5, null);
        t.addActionListener(e -> {
            if (isShowing() || next[0] >= pieces.size()) {
                t.stop();
                return;
            }
            long p0 = dev.taipt.manager.perf.Perf.start();
            JComponent c = pieces.get(next[0]++);
            if (c.isVisible() && c.getWidth() > 0 && c.getHeight() > 0) {
                java.awt.Graphics2D g = img.createGraphics();
                g.clipRect(0, 0, Math.min(c.getWidth(), img.getWidth()), Math.min(c.getHeight(), img.getHeight()));
                c.paint(g);
                g.dispose();
            }
            dev.taipt.manager.perf.Perf.end("ui.groups.prewarm", p0);
        });
        t.start();
    }

    /** Pieces small enough to paint in one short event: the cards one by one, other big containers child by child. */
    private static void pieces(java.awt.Container c, List<JComponent> out) {
        for (Component k : c.getComponents()) {
            if (!(k instanceof JComponent) || !k.isVisible()) continue;
            boolean big = (long) k.getWidth() * k.getHeight() > 150_000L;
            if (k instanceof FeatureCards || big && ((JComponent) k).getComponentCount() > 0) pieces((JComponent) k, out);
            else out.add((JComponent) k);
        }
    }

    // ---- bench (perf.PerfRun, only with -Dnro.perf=true) -------------------------------------------------------

    /** "Lưu và áp dụng" of the selected group after editing these values, as the cards and the button do. */
    void perfSaveAndApply(Map<String, String> changes) {
        if (current == null) return;
        values.putAll(changes);
        edited();
        save(true);
    }

    /** Types text into the feature search field (one call per keystroke). */
    void perfSearch(String text) {
        search.setText(text);
    }

    /** Screenshots: a couple of edits so the change list shows. */
    void perfEdit(Map<String, String> changes) {
        if (current == null) return;
        values.putAll(changes);
        edited();
        cards.show(values, true);
    }
}
