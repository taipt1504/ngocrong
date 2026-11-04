package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Window;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import dev.taipt.manager.store.ItemIcons;
import dev.taipt.manager.store.ItemNames;

/**
 * "Item dùng tự động" of Auto item: every timed item of the game (consumables whose description gives a length), those
 * a character had in its bag first, plus the capsule and grapes; searchable, tick an item and set its buffer in seconds. Items
 * that change the pet or fusion, capsules for the map list, TDLT and the pet's x2 charm are never offered (the hook
 * refuses them too: hook.item.BuffScheduler.NEVER).
 */
final class ItemUseDialog extends JDialog {
    /** Buff items worth offering even before a character showed them: detector, capsule, the five buffs, mask, grapes. */
    private static final List<Integer> KNOWN = Arrays.asList(379, 380, 381, 382, 383, 384, 385, 764, 211, 212);
    private static final Set<Integer> NEVER = new java.util.HashSet<>(Arrays.asList(193, 194, 400, 401, 402, 403, 404,
        454, 521, 759, 921, 1628, 1884, 1890));

    private final List<ItemNames.Item> rows = new ArrayList<>();
    private final List<ItemNames.Item> all = new ArrayList<>();
    private Set<Integer> inBags = java.util.Collections.emptySet();
    private final Map<Integer, Integer> chosen = new LinkedHashMap<>();
    private String result;

    private final AbstractTableModel model = new AbstractTableModel() {
        private final String[] cols = {"", "", "Item", "Đệm (ms)"};

        @Override public int getRowCount() { return rows.size(); }

        @Override public int getColumnCount() { return cols.length; }

        @Override public String getColumnName(int c) { return cols[c]; }

        @Override public Class<?> getColumnClass(int c) { return c == 0 ? Boolean.class : c == 3 ? Integer.class : Object.class; }

        @Override public boolean isCellEditable(int r, int c) { return c == 0 || c == 3 && chosen.containsKey(rows.get(r).id); }

        @Override
        public Object getValueAt(int r, int c) {
            ItemNames.Item it = rows.get(r);
            switch (c) {
                case 0: return chosen.containsKey(it.id);
                case 1: return it;
                case 2: return it.name + "  (" + it.id + ")" + (inBags.contains(it.id) ? "  · trong túi" : "");
                default: return chosen.getOrDefault(it.id, defaultBuffer(it.id));
            }
        }

        @Override
        public void setValueAt(Object v, int r, int c) {
            int id = rows.get(r).id;
            if (c == 0) {
                if (Boolean.TRUE.equals(v)) chosen.put(id, defaultBuffer(id)); else chosen.remove(id);
            } else if (v instanceof Integer) {
                chosen.put(id, Math.max(0, Math.min(3600000, (Integer) v)));
            }
            fireTableRowsUpdated(r, r);
        }
    };

    ItemUseDialog(Window owner, String value) {
        super(owner, "Item dùng tự động", ModalityType.APPLICATION_MODAL);
        for (String part : value.split(",")) {
            String[] p = part.trim().split(":");
            try {
                if (!p[0].isEmpty()) chosen.put(Integer.parseInt(p[0].trim()), p.length > 1 ? Integer.parseInt(p[1].trim()) : 5000);
            } catch (NumberFormatException ignored) {
                // dropped
            }
        }
        Set<Integer> inBags = ItemNames.seenInBags();
        Set<Integer> ids = new LinkedHashSet<>(chosen.keySet());
        for (Integer id : KNOWN) {
            if (inBags.contains(id)) ids.add(id);
        }
        for (Integer id : inBags) {
            if (usable(ItemNames.get(id))) ids.add(id);
        }
        ids.addAll(KNOWN);
        for (ItemNames.Item it : ItemNames.all()) {
            if (usable(it)) ids.add(it.id);
        }
        for (Integer id : ids) {
            if (NEVER.contains(id)) continue;
            ItemNames.Item it = ItemNames.get(id);
            all.add(it != null ? it : ItemNames.unknown(id));
        }
        this.inBags = inBags;
        rows.addAll(all);

        JTable table = new EmptyTable(model, "");
        table.setRowHeight(ItemPickerDialog.ICON + 6);
        table.getColumnModel().getColumn(0).setMaxWidth(34);
        table.getColumnModel().getColumn(1).setMaxWidth(ItemPickerDialog.ICON + 12);
        table.getColumnModel().getColumn(3).setMaxWidth(110);
        table.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
                super.getTableCellRendererComponent(t, "", sel, focus, r, c);
                setHorizontalAlignment(CENTER);
                setIcon(v instanceof ItemNames.Item ? ItemPickerDialog.icon(((ItemNames.Item) v).icon, ItemPickerDialog.ICON) : null);
                return this;
            }
        });
        ItemIcons.Listener repaint = () -> javax.swing.SwingUtilities.invokeLater(table::repaint);
        ItemIcons.addListener(repaint);

        JButton cancel = new JButton("Huỷ");
        cancel.addActionListener(e -> dispose());
        JButton ok = new JButton("Xong");
        Theme.primary(ok);
        ok.addActionListener(e -> {
            if (table.isEditing()) table.getCellEditor().stopCellEditing();
            StringBuilder b = new StringBuilder();
            for (Map.Entry<Integer, Integer> c : chosen.entrySet()) {
                b.append(b.length() > 0 ? "," : "").append(c.getKey()).append(':').append(c.getValue());
            }
            result = b.toString();
            dispose();
        });
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S2, 0));
        buttons.add(cancel);
        buttons.add(ok);
        getRootPane().setDefaultButton(ok);

        javax.swing.JTextField search = new javax.swing.JTextField(20);
        Theme.search(search, "Tìm theo tên hoặc id…");
        javax.swing.JCheckBox bagOnly = new javax.swing.JCheckBox("Chỉ item đã có trong túi");
        Runnable filter = () -> {
            if (table.isEditing()) table.getCellEditor().stopCellEditing();
            String q = search.getText().trim().toLowerCase();
            rows.clear();
            for (ItemNames.Item it : all) {
                if (bagOnly.isSelected() && !inBags.contains(it.id) && !chosen.containsKey(it.id)) continue;
                if (!q.isEmpty() && !it.name.toLowerCase().contains(q) && !String.valueOf(it.id).equals(q)) continue;
                rows.add(it);
            }
            model.fireTableDataChanged();
        };
        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { filter.run(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { filter.run(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { filter.run(); }
        });
        bagOnly.addActionListener(e -> filter.run());
        JPanel tools = new JPanel(new BorderLayout(Theme.S2, 0));
        tools.add(search, BorderLayout.CENTER);
        tools.add(bagOnly, BorderLayout.EAST);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(480, 380));
        JPanel top = new JPanel(new BorderLayout(0, Theme.S2));
        top.add(Theme.note("<html>Mọi item có thời hạn của game; item nhân vật đã có trong túi lên đầu. Dùng lại sau khi hết"
            + " hiệu lực + đệm (ms) + 0–3 000 ms; không có trong túi thì bỏ qua.</html>"), BorderLayout.NORTH);
        top.add(tools, BorderLayout.CENTER);
        JPanel content = new JPanel(new BorderLayout(0, Theme.S2));
        content.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S2, Theme.S3));
        content.add(top, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        getContentPane().add(content);
        pack();
        setLocationRelativeTo(owner);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ItemIcons.removeListener(repaint);
            }
        });
    }

    /** @return "id:buf,id:buf", or null when cancelled */
    String showDialog() {
        setVisible(true);
        return result;
    }

    /** A consumable whose effect has a length, the kind Auto item can keep going. */
    private static boolean usable(ItemNames.Item it) {
        return it != null && it.timed && (it.type == 27 || it.type == 29);
    }

    /** The detector keeps working about 5 min after its icon ends (seen on Vũ trụ 15); capsule and grapes have none. */
    static int defaultBuffer(int id) {
        return id == 379 ? 300000 : id == 380 || id == 211 || id == 212 ? 0 : 5000;
    }
}
