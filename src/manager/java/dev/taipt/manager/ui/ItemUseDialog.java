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
 * "Item dùng tự động" of Auto item: the timed items (consumables whose description gives a length) the characters had
 * in their bags, plus the known buff items and those already chosen; tick an item and set its buffer in seconds. Items
 * that change the pet or fusion, capsules for the map list, TDLT and the pet's x2 charm are never offered (the hook
 * refuses them too: hook.item.BuffScheduler.NEVER).
 */
final class ItemUseDialog extends JDialog {
    /** Buff items worth offering even before a character showed them: detector, capsule, the five buffs, mask, grapes. */
    private static final List<Integer> KNOWN = Arrays.asList(379, 380, 381, 382, 383, 384, 385, 764, 211, 212);
    private static final Set<Integer> NEVER = new java.util.HashSet<>(Arrays.asList(193, 194, 400, 401, 402, 403, 404,
        454, 521, 759, 921, 1628, 1884, 1890));

    private final List<ItemNames.Item> rows = new ArrayList<>();
    private final Map<Integer, Integer> chosen = new LinkedHashMap<>();
    private String result;

    private final AbstractTableModel model = new AbstractTableModel() {
        private final String[] cols = {"", "", "Item", "Đệm (giây)"};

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
                case 2: return it.name + "  (" + it.id + ")";
                default: return chosen.getOrDefault(it.id, defaultBuffer(it.id));
            }
        }

        @Override
        public void setValueAt(Object v, int r, int c) {
            int id = rows.get(r).id;
            if (c == 0) {
                if (Boolean.TRUE.equals(v)) chosen.put(id, defaultBuffer(id)); else chosen.remove(id);
            } else if (v instanceof Integer) {
                chosen.put(id, Math.max(0, Math.min(3600, (Integer) v)));
            }
            fireTableRowsUpdated(r, r);
        }
    };

    ItemUseDialog(Window owner, String value) {
        super(owner, "Item dùng tự động", ModalityType.APPLICATION_MODAL);
        for (String part : value.split(",")) {
            String[] p = part.trim().split(":");
            try {
                if (!p[0].isEmpty()) chosen.put(Integer.parseInt(p[0].trim()), p.length > 1 ? Integer.parseInt(p[1].trim()) : 5);
            } catch (NumberFormatException ignored) {
                // dropped
            }
        }
        Set<Integer> ids = new LinkedHashSet<>(chosen.keySet());
        ids.addAll(KNOWN);
        for (Integer id : ItemNames.seenInBags()) {
            ItemNames.Item it = ItemNames.get(id);
            if (it != null && it.timed && (it.type == 27 || it.type == 29)) ids.add(id);
        }
        for (Integer id : ids) {
            if (NEVER.contains(id)) continue;
            ItemNames.Item it = ItemNames.get(id);
            rows.add(it != null ? it : ItemNames.unknown(id));
        }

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

        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(480, 380));
        JPanel all = new JPanel(new BorderLayout(0, Theme.S2));
        all.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S2, Theme.S3));
        all.add(Theme.note("<html>Item dùng được mà nhân vật đã có trong túi (đăng nhập để cập nhật danh sách). Dùng lại sau"
            + " khi hết hiệu lực + đệm + 0–3 s.</html>"), BorderLayout.NORTH);
        all.add(scroll, BorderLayout.CENTER);
        all.add(buttons, BorderLayout.SOUTH);
        getContentPane().add(all);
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

    /** The detector keeps working about 5 min after its icon ends (seen on Vũ trụ 15); capsule and grapes have none. */
    static int defaultBuffer(int id) {
        return id == 379 ? 300 : id == 380 || id == 211 || id == 212 ? 0 : 5;
    }
}
