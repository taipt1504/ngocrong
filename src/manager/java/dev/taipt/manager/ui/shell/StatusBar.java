package dev.taipt.manager.ui.shell;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * The bottom bar (docs/design/control-manager.md 3.1): in game / logging in / errors, the "Đăng nhập tất cả" queue
 * with its progress and "Dừng hàng", heap in use, the last result ("Đã áp 8/8 slot · 120 ms"). Swing thread only.
 */
public final class StatusBar extends JPanel {
    public final JLabel counts = new JLabel();
    public final JPanel queue = new JPanel(new BorderLayout(Theme.S2, 0));
    public final JLabel queueText = new JLabel();
    public final JProgressBar queueBar = new JProgressBar();
    public final JButton queueStop = Theme.tool(new JButton("Dừng hàng", Icons.icon(Icons.STOP, 12)));
    public final JLabel heap = new JLabel();
    public final JLabel result = new JLabel();

    public StatusBar() {
        super(new BorderLayout(Theme.S4, 0));
        setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 0, 0, 0),
            BorderFactory.createEmptyBorder(3, Theme.S3, 3, Theme.S3)));
        for (JLabel l : new JLabel[] {counts, queueText, heap, result}) l.setFont(l.getFont().deriveFont(Font.PLAIN, Theme.pt(12f)));
        queueBar.setPreferredSize(new Dimension(Theme.px(140), Theme.px(8)));
        queue.setOpaque(false);
        queue.add(queueText, BorderLayout.WEST);
        JPanel bar = new JPanel(new java.awt.GridBagLayout());
        bar.setOpaque(false);
        bar.add(queueBar);
        queue.add(bar, BorderLayout.CENTER);
        queue.add(queueStop, BorderLayout.EAST);
        queue.setVisible(false);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S3, 0));
        right.setOpaque(false);
        right.add(result);
        right.add(heap);
        heap.setToolTipText("Heap của JVM đang dùng / tối đa (Cài đặt → Hiệu năng)");
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S4, 0));
        left.setOpaque(false);
        left.add(counts);
        left.add(queue);
        add(left, BorderLayout.CENTER);
        add(right, BorderLayout.EAST);
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(Theme.surfaceRaised());
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}
