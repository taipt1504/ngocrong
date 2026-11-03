package dev.taipt.manager.ui.fleet;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.function.IntConsumer;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * Tổng quan's "Bắt đầu" card (control-manager.md 3.6): three steps ticked off as they are done (an account, a mod
 * group given to an account, an account in game once), each with a button while it is not. The window hides it for
 * good once all three are done or it is closed. Swing thread.
 */
public final class StartCard extends JPanel {
    public static final String[] STEPS = {"Thêm tài khoản", "Gán nhóm mod cho tài khoản", "Đăng nhập vào game"};
    static final String[] ACTIONS = {"Thêm tài khoản", "Mở Nhóm mod", "Đăng nhập tất cả"};
    private final JLabel[] labels = new JLabel[STEPS.length];
    private final JButton[] buttons = new JButton[STEPS.length];
    private final JLabel count = new JLabel();
    private boolean[] shown = new boolean[0];
    /** Space under the card, inside it, so a hidden card leaves no gap in Tổng quan's head. */
    private static final int GAP = Theme.S2;

    /** @param step called with the step's index for its button; close for the card's ×, closing it for good */
    public StartCard(IntConsumer step, Runnable close) {
        super(new BorderLayout(0, Theme.S1));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S3, Theme.S2 + GAP, Theme.S2)); // GAP: below the card
        JLabel title = new JLabel("Bắt đầu");
        title.setFont(title.getFont().deriveFont(Font.BOLD));
        Theme.mute(count);
        JButton x = Theme.tool(new JButton(Icons.icon(Icons.CLOSE, 14)));
        x.setToolTipText("Ẩn thẻ Bắt đầu");
        x.getAccessibleContext().setAccessibleName("Ẩn thẻ Bắt đầu");
        x.addActionListener(e -> close.run());
        JPanel head = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S2, 0));
        head.setOpaque(false);
        head.add(title);
        head.add(count);
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(head, BorderLayout.WEST);
        top.add(x, BorderLayout.EAST);
        JPanel list = new JPanel();
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        list.setOpaque(false);
        for (int i = 0; i < STEPS.length; i++) {
            int n = i;
            labels[i] = new JLabel((i + 1) + ". " + STEPS[i]);
            labels[i].setIconTextGap(Theme.S2);
            buttons[i] = Theme.tool(new JButton(ACTIONS[i] + " →"));
            buttons[i].addActionListener(e -> step.accept(n));
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S2, 0));
            row.setOpaque(false);
            row.setAlignmentX(LEFT_ALIGNMENT);
            row.add(labels[i]);
            row.add(buttons[i]);
            list.add(row);
        }
        add(top, BorderLayout.NORTH);
        add(list, BorderLayout.CENTER);
        Theme.onChange(() -> {
            boolean[] d = shown;
            shown = new boolean[0];
            update(d);
        });
    }

    /** @param done one flag per step */
    public void update(boolean[] done) {
        if (java.util.Arrays.equals(done, shown)) return;
        shown = done.clone();
        int n = 0;
        for (int i = 0; i < STEPS.length; i++) {
            boolean d = i < done.length && done[i];
            if (d) n++;
            labels[i].setIcon(d ? Icons.icon(Icons.CHECK, 14, Theme.ok()) : new Ring());
            labels[i].setForeground(d ? Theme.muted() : Theme.text());
            buttons[i].setVisible(!d);
            buttons[i].setForeground(Theme.accent()); // reads as the step's action, not as its text
        }
        count.setText(n + "/" + STEPS.length);
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Theme.surface());
        int h = getHeight() - GAP - 1;
        g.fillRoundRect(0, 0, getWidth() - 1, h, 10, 10);
        g.setColor(Theme.line());
        g.drawRoundRect(0, 0, getWidth() - 1, h, 10, 10);
        g.setColor(Theme.accent());
        g.fillRoundRect(0, 0, 4, h, 4, 4);
        g.dispose();
    }

    /** An empty circle: a step still to do (shape, not only color, says it). */
    private static final class Ring implements javax.swing.Icon {
        public int getIconWidth() { return 14; }

        public int getIconHeight() { return 14; }

        public void paintIcon(java.awt.Component c, Graphics g0, int x, int y) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(Theme.muted());
            g.setStroke(new java.awt.BasicStroke(1.5f));
            g.drawOval(x + 1, y + 1, 11, 11);
            g.dispose();
        }
    }
}
