package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import dev.taipt.manager.store.MapNames;

/**
 * "Đi tới map": planets on the left, their maps on the right, a search over every map name, and the capsule choice.
 * The route itself (fewest maps, capsule hops) is worked out in the game (hook.core.Travel). Before any character was
 * in game the names are unknown: the id field is the way in then.
 */
final class MapPickerDialog extends JDialog {
    private static final class Entry {
        final int id;
        final String text;

        Entry(int id, String name) {
            this.id = id;
            this.text = name + "  ·  " + id;
        }

        @Override
        public String toString() {
            return text;
        }
    }

    private final DefaultListModel<String> planets = new DefaultListModel<>();
    private final DefaultListModel<Entry> maps = new DefaultListModel<>();
    private final JList<String> planetList = new JList<>(planets);
    private final JList<Entry> mapList = new JList<>(maps);
    private final JTextField search = new JTextField(18);
    private final JTextField idField = new JTextField(5);
    private final JComboBox<String> capsule = new JComboBox<>(new String[] {
        "Không dùng capsule", "Capsule đặc biệt (không mất)", "Cả capsule thường (mất 1 cái mỗi lần)"});
    private int result = -1;

    MapPickerDialog(Window owner, int capsuleMode) {
        super(owner, "Đi tới map", ModalityType.APPLICATION_MODAL);
        capsule.setSelectedIndex(capsuleMode);
        for (String p : MapNames.planets().keySet()) planets.addElement(p);
        planetList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        mapList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        planetList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fill(planetList.getSelectedValue(), "");
        });
        search.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }
        });
        mapList.addListSelectionListener(e -> {
            Entry m = mapList.getSelectedValue();
            if (m != null) idField.setText(String.valueOf(m.id));
        });
        mapList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) go();
            }
        });

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        top.add(new JLabel("Tìm", Icons.icon(Icons.SEARCH, 14), JLabel.LEFT));
        top.add(search);
        top.add(new JLabel("Id map"));
        top.add(idField);

        JScrollPane left = new JScrollPane(planetList);
        left.setPreferredSize(new Dimension(150, 320));
        left.setBorder(BorderFactory.createTitledBorder("Hành tinh"));
        JScrollPane right = new JScrollPane(mapList);
        right.setPreferredSize(new Dimension(300, 320));
        right.setBorder(BorderFactory.createTitledBorder("Map"));
        JPanel lists = new JPanel(new BorderLayout(8, 0));
        lists.add(left, BorderLayout.WEST);
        lists.add(right, BorderLayout.CENTER);

        String hint = MapNames.planets().isEmpty()
            ? "Chưa có tên map: đăng nhập một nhân vật một lần để lấy danh sách từ game, hoặc nhập id map."
            : "Đường đi ngắn nhất (ít map nhất) do game tính, gồm cả bay bằng capsule nếu chọn.";
        JPanel bottom = new JPanel(new GridLayout(0, 1, 0, 4));
        JPanel cap = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        cap.add(new JLabel("Capsule bay", Icons.icon(Icons.CAPSULE, 14), JLabel.LEFT));
        cap.add(capsule);
        bottom.add(cap);
        JLabel note = new JLabel(hint);
        note.setForeground(java.awt.Color.GRAY);
        bottom.add(note);

        JButton cancel = new JButton("Huỷ");
        JButton ok = new JButton("Đi", Icons.icon(Icons.MAP, 14));
        cancel.addActionListener(e -> dispose());
        ok.addActionListener(e -> go());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancel);
        buttons.add(ok);
        getRootPane().setDefaultButton(ok);

        JPanel south = new JPanel(new BorderLayout());
        south.add(bottom, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);
        JPanel all = new JPanel(new BorderLayout(0, 8));
        all.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        all.add(top, BorderLayout.NORTH);
        all.add(lists, BorderLayout.CENTER);
        all.add(south, BorderLayout.SOUTH);
        getContentPane().add(all);
        if (!planets.isEmpty()) planetList.setSelectedIndex(0);
        pack();
        setLocationRelativeTo(owner);
    }

    /** @return the chosen map id, or -1 when cancelled */
    int showDialog() {
        setVisible(true);
        return result;
    }

    int capsuleMode() {
        return capsule.getSelectedIndex();
    }

    private void filter() {
        String q = search.getText().trim().toLowerCase();
        if (q.isEmpty()) {
            fill(planetList.getSelectedValue(), "");
        } else {
            fill(null, q);
        }
    }

    /** One planet's maps, or (planet null) every map whose name contains the query. */
    private void fill(String planet, String query) {
        maps.clear();
        List<Entry> found = new ArrayList<>();
        for (Map.Entry<String, Map<Integer, String>> p : MapNames.planets().entrySet()) {
            if (planet != null && !p.getKey().equals(planet)) continue;
            for (Map.Entry<Integer, String> m : p.getValue().entrySet()) {
                if (query.isEmpty() || m.getValue().toLowerCase().contains(query) || String.valueOf(m.getKey()).equals(query)) {
                    found.add(new Entry(m.getKey(), m.getValue()));
                }
            }
        }
        for (Entry e : found) maps.addElement(e);
    }

    private void go() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            if (id >= 0) {
                result = id;
                dispose();
            }
        } catch (NumberFormatException e) {
            idField.requestFocus();
        }
    }
}
