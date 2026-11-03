package dev.taipt.manager.ui.shell;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * ⌘/Ctrl+K (docs/design/control-manager.md 3.3): a field and the matching commands of the registry, typed without
 * diacritics. ↑/↓ choose, Enter runs (after the palette closes, so a dialog the command opens gets the focus), Esc
 * closes. Commands that spend resources ask through their own confirmation like every other path. Swing thread only.
 */
public final class CommandPalette extends Overlay {
    static final int LIMIT = 40;
    private final CommandRegistry registry;
    private final JTextField field = new JTextField();
    private final DefaultListModel<Command> model = new DefaultListModel<>();
    private final JList<Command> list = new JList<>(model);
    private final JLabel empty = Theme.note(" ");
    private Component before;

    public CommandPalette(JRootPane root, CommandRegistry registry) {
        super(root, 600, 440);
        this.registry = registry;
        card.setLayout(new BorderLayout(0, Theme.S1));
        card.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S2, Theme.S3));
        Theme.search(field, "Tìm hoặc gõ lệnh: đăng nhập, tàn sát, tk 2… (không cần dấu)");
        field.putClientProperty("JTextField.showClearButton", false);
        field.setFont(field.getFont().deriveFont(Theme.pt(15f)));
        noFocusTraversal(field);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setCellRenderer(new Row());
        list.setFocusable(false);
        list.setOpaque(false);
        field.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { search(); }
            public void removeUpdate(DocumentEvent e) { search(); }
            public void changedUpdate(DocumentEvent e) { search(); }
        });
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int i = list.getSelectedIndex();
                if (e.getKeyCode() == KeyEvent.VK_DOWN && i < model.size() - 1) {
                    list.setSelectedIndex(i + 1);
                } else if (e.getKeyCode() == KeyEvent.VK_UP && i > 0) {
                    list.setSelectedIndex(i - 1);
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    runSelected();
                } else {
                    return;
                }
                list.ensureIndexIsVisible(list.getSelectedIndex());
                e.consume();
            }
        });
        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (list.locationToIndex(e.getPoint()) >= 0) runSelected();
            }
        });
        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(Theme.lines(1, 0, 0, 0));
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        empty.setBorder(BorderFactory.createEmptyBorder(0, Theme.S1, 0, 0));
        card.add(field, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        card.add(empty, BorderLayout.SOUTH);
    }

    /** Opens with the field empty (the fixed commands listed) or with text. */
    public void open(String text) {
        before = javax.swing.FocusManager.getCurrentManager().getFocusOwner();
        field.setText(text);
        search();
        open();
    }

    public boolean showing() {
        return isOpen();
    }

    public void dismiss() {
        close();
    }

    /** Tests and screenshots: the titles listed now. */
    public java.util.List<String> titles() {
        java.util.List<String> out = new java.util.ArrayList<>();
        for (int i = 0; i < model.size(); i++) out.add(model.get(i).title);
        return out;
    }

    @Override
    protected void focusFirst() {
        SwingUtilities.invokeLater(field::requestFocusInWindow);
    }

    @Override
    protected void closed() {
        if (before != null && before.isShowing()) before.requestFocusInWindow();
    }

    private void search() {
        List<Command> hits = registry.search(field.getText(), LIMIT);
        model.clear();
        for (Command c : hits) model.addElement(c);
        if (!model.isEmpty()) list.setSelectedIndex(0);
        empty.setText(model.isEmpty() ? "Không có lệnh nào khớp \"" + field.getText().trim() + "\"."
            : "↑↓ chọn · Enter chạy · Esc đóng");
    }

    private void runSelected() {
        Command c = list.getSelectedValue();
        if (c == null) return;
        close();
        SwingUtilities.invokeLater(c::run);
    }

    /** Title on the left; section and shortcut on the right, muted. */
    private static final class Row extends JPanel implements ListCellRenderer<Command> {
        private final JLabel title = new JLabel();
        private final JLabel side = new JLabel();

        Row() {
            super(new BorderLayout(Theme.S2, 0));
            setBorder(BorderFactory.createEmptyBorder(5, Theme.S2, 5, Theme.S2));
            side.setFont(side.getFont().deriveFont(Font.PLAIN, Theme.pt(11.5f)));
            add(title, BorderLayout.CENTER);
            add(side, BorderLayout.EAST);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Command> l, Command c, int i, boolean sel,
                                                      boolean focus) {
            title.setText(c.title);
            title.setIcon(Icons.icon(icon(c.group), 14));
            title.setIconTextGap(8);
            String key = c.keyText();
            side.setText(c.group + (key.isEmpty() ? "" : "   " + key));
            setOpaque(sel);
            setBackground(Theme.selected());
            title.setForeground(Theme.text());
            side.setForeground(Theme.muted());
            return this;
        }

        private static String icon(String group) {
            switch (group) {
                case "Đi tới": return Icons.HOME;
                case "Tài khoản": return Icons.USER;
                case "Nhóm mod": return Icons.GROUP;
                case "Tính năng": return Icons.SWORD;
                case "Cài đặt": return Icons.SETTINGS;
                default: return Icons.BOLT;
            }
        }
    }
}
