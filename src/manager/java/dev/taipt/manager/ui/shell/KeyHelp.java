package dev.taipt.manager.ui.shell;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import dev.taipt.manager.ui.Theme;

/** ⌘/Ctrl+/: every window shortcut with its command, from the registry (3.3). Swing thread only. */
public final class KeyHelp extends Overlay {
    private final CommandRegistry registry;
    private final JPanel rows = new JPanel(new GridBagLayout());
    private final JScrollPane scroll;

    public KeyHelp(JRootPane root, CommandRegistry registry) {
        super(root, 520, 520);
        this.registry = registry;
        card.setLayout(new BorderLayout(0, Theme.S2));
        card.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S4, Theme.S3, Theme.S4));
        JLabel title = Theme.header("Phím tắt", dev.taipt.manager.ui.Icons.KEYBOARD);
        card.add(title, BorderLayout.NORTH);
        rows.setOpaque(false);
        scroll = new JScrollPane(rows);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        card.add(scroll, BorderLayout.CENTER);
        card.add(Theme.note("Chỉ trong cửa sổ Control Manager; trong game không có phím tắt của mod. Esc đóng."),
            BorderLayout.SOUTH);
    }

    @Override
    void open() {
        rows.removeAll();
        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(3, 0, 3, Theme.S4);
        int y = 0;
        for (Command c : registry.fixed()) {
            if (c.key == null) continue;
            g.gridy = y++;
            g.gridx = 0;
            JLabel k = new JLabel(c.keyText());
            k.setFont(k.getFont().deriveFont(java.awt.Font.BOLD));
            rows.add(k, g);
            g.gridx = 1;
            g.weightx = 1;
            rows.add(new JLabel(c.title), g);
            g.weightx = 0;
        }
        String[][] local = {{"Enter", "Tài khoản: sửa · Tổng quan: chi tiết"}, {"Delete", "Xoá tài khoản đang chọn"},
            {"Esc", "Đóng ngăn chi tiết, bảng lệnh"}};
        for (String[] r : local) {
            g.gridy = y++;
            g.gridx = 0;
            JLabel k = new JLabel(r[0]);
            k.setFont(k.getFont().deriveFont(java.awt.Font.BOLD));
            rows.add(k, g);
            g.gridx = 1;
            rows.add(new JLabel(r[1]), g);
        }
        g.gridy = y;
        g.weighty = 1;
        rows.add(javax.swing.Box.createVerticalGlue(), g);
        super.open();
    }

    public void display() {
        open();
    }

    public void hideHelp() {
        close();
    }

    public boolean showing() {
        return isOpen();
    }

    @Override
    protected void focusFirst() {
        SwingUtilities.invokeLater(scroll::requestFocusInWindow);
    }
}
