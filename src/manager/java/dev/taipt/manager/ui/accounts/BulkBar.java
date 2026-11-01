package dev.taipt.manager.ui.accounts;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;
import dev.taipt.manager.ui.WrapLayout;
import dev.taipt.manager.ui.shell.Command;

/**
 * The bar under the accounts table while rows are chosen (docs/design/control-manager.md 3.2, 3.3): "Đã chọn n" and
 * the actions on them, each a registry command, so the button, the palette and the shortcut stay the same thing.
 * Swing thread only.
 */
public final class BulkBar extends JPanel {
    private final JLabel count = new JLabel();
    private final JPanel buttons = new JPanel(new WrapLayout(FlowLayout.LEFT, 2, 0));
    private final List<Object[]> items = new ArrayList<>(); // {button, command}

    public BulkBar(Runnable clear) {
        super(new BorderLayout(Theme.S2, 0));
        setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 0, 0, 0),
            BorderFactory.createEmptyBorder(Theme.S1, Theme.S3, Theme.S1, Theme.S2)));
        count.setFont(count.getFont().deriveFont(Font.BOLD));
        buttons.setOpaque(false);
        JButton none = Theme.tool(new JButton("Bỏ chọn", Icons.icon(Icons.CLOSE, 14)));
        none.addActionListener(e -> clear.run());
        add(count, BorderLayout.WEST);
        add(buttons, BorderLayout.CENTER);
        add(none, BorderLayout.EAST);
        setVisible(false);
    }

    /** A button for a command, with its title or a shorter label. */
    public JButton add(Command c, String label, String icon) {
        JButton b = Theme.tool(new JButton(label != null ? label : c.title, icon != null ? Icons.icon(icon, 14) : null));
        String key = c.keyText();
        b.setToolTipText(c.title + (key.isEmpty() ? "" : " (" + key + ")"));
        b.addActionListener(e -> c.run());
        buttons.add(b);
        items.add(new Object[] {b, c});
        return b;
    }

    /** Any other control (a menu button). */
    public void add(JComponent c) {
        buttons.add(c);
    }

    public void addGap() {
        javax.swing.JSeparator s = new javax.swing.JSeparator(javax.swing.SwingConstants.VERTICAL);
        s.setPreferredSize(new java.awt.Dimension(Theme.S3, 20));
        buttons.add(s);
    }

    /** Shows "Đã chọn n" and the enabled states, or hides the bar for n = 0. */
    public void update(int n) {
        setVisible(n > 0);
        count.setText("Đã chọn " + n);
        for (Object[] it : items) ((JButton) it[0]).setEnabled(((Command) it[1]).enabled());
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(Theme.selected());
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    static Icon icon(String kind) {
        return Icons.icon(kind, 14);
    }
}
