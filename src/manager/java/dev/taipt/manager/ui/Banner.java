package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/** The window's top band: dragon ball logo, product name, and the live counts on the right. */
final class Banner extends JPanel {
    private static final Color FROM = new Color(0x1B, 0x24, 0x3A);
    private static final Color TO = new Color(0x3A, 0x2A, 0x4F);

    Banner(JLabel stats) {
        super(new BorderLayout(12, 0));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 16));

        JLabel logo = new JLabel(Icons.icon(Icons.DRAGON_BALL, 36));
        JLabel title = new JLabel("TaiPT.DEV Control Manager");
        title.setForeground(Color.WHITE);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        JLabel sub = new JLabel("Quản lý nhiều tài khoản · nhóm mod · tự đăng nhập · đi tới map");
        sub.setForeground(new Color(0xC9, 0xD2, 0xE6));
        sub.setFont(sub.getFont().deriveFont(12f));
        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(title);
        text.add(Box.createVerticalStrut(2));
        text.add(sub);

        stats.setForeground(new Color(0xFF, 0xD2, 0x8A));
        stats.setFont(stats.getFont().deriveFont(Font.BOLD, 12.5f));

        JPanel left = new JPanel(new BorderLayout(12, 0));
        left.setOpaque(false);
        left.add(logo, BorderLayout.WEST);
        left.add(text, BorderLayout.CENTER);
        add(left, BorderLayout.WEST);
        add(stats, BorderLayout.EAST);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setPaint(new GradientPaint(0, 0, FROM, getWidth(), getHeight(), TO));
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setPaint(new GradientPaint(0, getHeight() - 3, Icons.ACCENT, getWidth(), getHeight() - 3, new Color(0xF2, 0xC1, 0x4E)));
        g.fillRect(0, getHeight() - 3, getWidth(), 3);
        g.dispose();
        super.paintComponent(g0);
    }
}
