package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.Window;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;

import dev.taipt.manager.store.ItemIcons;
import dev.taipt.manager.store.ItemNames;

/**
 * Choose items by name and icon (Auto nhặt lists): every item template the game sent, searchable by name or id, ticked
 * ones first. Ids typed by hand before the names were known stay chosen.
 */
final class ItemPickerDialog extends JDialog {
    static final int ICON = 24;

    private final List<ItemNames.Item> rows = new ArrayList<>();
    private final Set<Integer> chosen;
    private boolean groundOnly;
    private final JTextField search = new JTextField(22);
    private String result;

    private final AbstractTableModel model = new AbstractTableModel() {
        private final String[] cols = {"", "", "Tên", "Id"};

        @Override public int getRowCount() { return rows.size(); }

        @Override public int getColumnCount() { return cols.length; }

        @Override public String getColumnName(int c) { return cols[c]; }

        @Override public Class<?> getColumnClass(int c) { return c == 0 ? Boolean.class : c == 3 ? Integer.class : Object.class; }

        @Override public boolean isCellEditable(int r, int c) { return c == 0; }

        @Override
        public Object getValueAt(int r, int c) {
            ItemNames.Item it = rows.get(r);
            switch (c) {
                case 0: return chosen.contains(it.id);
                case 1: return it;
                case 2: return groundOnly && ItemNames.seenOnGround(it.id) ? it.name + "  · đã thấy rơi" : it.name;
                default: return it.id;
            }
        }

        @Override
        public void setValueAt(Object v, int r, int c) {
            if (Boolean.TRUE.equals(v)) chosen.add(rows.get(r).id); else chosen.remove(rows.get(r).id);
            fireTableCellUpdated(r, c);
            updateCount();
        }
    };
    private final JLabel count = new JLabel();

    /**
     * @param ids        comma separated ids chosen now
     * @param groundOnly only items that can be picked up from the ground (Auto nhặt lists), those seen dropped first
     */
    ItemPickerDialog(Window owner, String title, String help, String ids, boolean groundOnly) {
        super(owner, title, ModalityType.APPLICATION_MODAL);
        chosen = new LinkedHashSet<>();
        for (String s : ids.split(",")) {
            try {
                if (!s.trim().isEmpty()) chosen.add(Integer.parseInt(s.trim()));
            } catch (NumberFormatException ignored) {
                // dropped
            }
        }
        for (ItemNames.Item it : ItemNames.all()) {
            if (chosen.contains(it.id)) rows.add(it);
        }
        for (Integer id : chosen) {
            if (ItemNames.get(id) == null) rows.add(ItemNames.unknown(id)); // typed by hand, name unknown
        }
        if (groundOnly) {
            for (ItemNames.Item it : ItemNames.all()) {
                if (!chosen.contains(it.id) && ItemNames.seenOnGround(it.id)) rows.add(it);
            }
        }
        for (ItemNames.Item it : ItemNames.all()) {
            if (chosen.contains(it.id) || groundOnly && (ItemNames.seenOnGround(it.id) || !ItemNames.pickable(it))) continue;
            rows.add(it);
        }
        this.groundOnly = groundOnly;

        JTable table = new EmptyTable(model, "Chưa có danh sách item: đăng nhập một nhân vật một lần để lấy từ game.");
        table.setRowHeight(ICON + 6);
        table.getColumnModel().getColumn(0).setMaxWidth(34);
        table.getColumnModel().getColumn(1).setMaxWidth(ICON + 12);
        table.getColumnModel().getColumn(3).setMaxWidth(70);
        table.getColumnModel().getColumn(1).setCellRenderer(new IconRenderer());
        TableRowSorter<AbstractTableModel> sorter = new TableRowSorter<>(model);
        sorter.setSortable(0, false);
        sorter.setSortable(1, false);
        table.setRowSorter(sorter);
        Theme.search(search, "Tìm theo tên hoặc id…");
        search.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filter(sorter); }
            @Override public void removeUpdate(DocumentEvent e) { filter(sorter); }
            @Override public void changedUpdate(DocumentEvent e) { filter(sorter); }
        });
        ItemIcons.Listener repaint = () -> javax.swing.SwingUtilities.invokeLater(table::repaint);
        ItemIcons.addListener(repaint);

        JPanel top = new JPanel(new BorderLayout(0, Theme.S2));
        top.add(Theme.note(help), BorderLayout.NORTH);
        top.add(search, BorderLayout.CENTER);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(460, 420));

        JButton none = new JButton("Bỏ chọn hết");
        none.addActionListener(e -> {
            chosen.clear();
            model.fireTableDataChanged();
            updateCount();
        });
        JButton cancel = new JButton("Huỷ");
        cancel.addActionListener(e -> dispose());
        JButton ok = new JButton("Xong");
        Theme.primary(ok);
        ok.addActionListener(e -> {
            StringBuilder b = new StringBuilder();
            for (Integer id : chosen) b.append(b.length() > 0 ? ", " : "").append(id);
            result = b.toString();
            dispose();
        });
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S2, 0));
        left.add(none);
        left.add(count);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S2, 0));
        right.add(cancel);
        right.add(ok);
        JPanel south = new JPanel(new BorderLayout());
        south.add(left, BorderLayout.WEST);
        south.add(right, BorderLayout.EAST);
        getRootPane().setDefaultButton(ok);

        JPanel all = new JPanel(new BorderLayout(0, Theme.S2));
        all.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S2, Theme.S3));
        all.add(top, BorderLayout.NORTH);
        all.add(scroll, BorderLayout.CENTER);
        all.add(south, BorderLayout.SOUTH);
        getContentPane().add(all);
        updateCount();
        pack();
        setLocationRelativeTo(owner);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ItemIcons.removeListener(repaint);
            }
        });
    }

    /** @return the chosen ids "a, b, c" (may be ""), or null when cancelled */
    String showDialog() {
        setVisible(true);
        return result;
    }

    private void filter(TableRowSorter<AbstractTableModel> sorter) {
        String q = search.getText().trim().toLowerCase();
        sorter.setRowFilter(q.isEmpty() ? null : new RowFilter<AbstractTableModel, Integer>() {
            @Override
            public boolean include(Entry<? extends AbstractTableModel, ? extends Integer> e) {
                ItemNames.Item it = rows.get(e.getIdentifier());
                return it.name.toLowerCase().contains(q) || String.valueOf(it.id).equals(q);
            }
        });
    }

    private void updateCount() {
        count.setText(chosen.size() + " món đã chọn");
    }

    private static final java.util.Map<Long, ImageIcon> scaled = new java.util.HashMap<>();

    /** An item icon scaled to size (Swing thread), or null while it is not known (the poll fetches it). */
    static ImageIcon icon(int iconId, int size) {
        ImageIcon done = scaled.get((long) iconId << 8 | size);
        if (done != null) return done;
        BufferedImage img = ItemIcons.get(iconId);
        if (img == null) return null;
        double k = Math.min((double) size / img.getWidth(), (double) size / img.getHeight());
        done = new ImageIcon(img.getScaledInstance(Math.max(1, (int) (img.getWidth() * k)),
            Math.max(1, (int) (img.getHeight() * k)), Image.SCALE_SMOOTH));
        scaled.put((long) iconId << 8 | size, done);
        return done;
    }

    private static final class IconRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
            super.getTableCellRendererComponent(t, "", sel, focus, r, c);
            setHorizontalAlignment(CENTER);
            setIcon(v instanceof ItemNames.Item ? icon(((ItemNames.Item) v).icon, ICON) : null);
            return this;
        }
    }
}
