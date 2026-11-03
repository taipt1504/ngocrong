package dev.taipt.manager.ui.shell;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * The bar always in view (docs/design/control-manager.md 3.1): product name, the command palette field (⌘/Ctrl+K), the
 * last apply, the red "Dừng tất cả" (green "Tiếp tục" while stopped), the light/dark switch and the shortcut list.
 * Swing thread only.
 */
public final class TopBar extends JPanel {
    public final JButton palette = new JButton();
    public final JLabel applied = new JLabel();
    public final JButton stop = new JButton("Dừng tất cả");
    public final JToggleButton theme = Theme.tool(new JToggleButton());
    /** Privacy mode (C26): names hidden on screen */
    public final JToggleButton privacy = Theme.tool(new JToggleButton(Icons.icon(Icons.EYE, 16)));
    public final JButton keys = Theme.tool(new JButton(Icons.icon(Icons.KEYBOARD, 16)));

    public TopBar() {
        super(new BorderLayout(Theme.S3, 0));
        setBorder(BorderFactory.createCompoundBorder(Theme.lines(0, 0, 1, 0),
            BorderFactory.createEmptyBorder(Theme.S2, Theme.S3, Theme.S2, Theme.S3)));
        JLabel title = new JLabel("Control Manager", Icons.icon(Icons.DRAGON_BALL, 22), JLabel.LEFT);
        title.setIconTextGap(8);
        title.setFont(title.getFont().deriveFont(Font.BOLD, Theme.pt(15f)));
        title.setToolTipText("TaiPT.DEV Control Manager");

        palette.setLayout(new BorderLayout());
        palette.setIcon(Icons.icon(Icons.SEARCH, 14));
        palette.setText("Tìm hoặc gõ lệnh…");
        palette.setHorizontalAlignment(JButton.LEFT);
        palette.setIconTextGap(8);
        JLabel hint = new JLabel(Shortcuts.text(Shortcuts.menu(KeyEvent.VK_K)));
        hint.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground");
        hint.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, Theme.S2));
        palette.add(hint, BorderLayout.EAST);
        palette.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground; background: $TextField.background;"
            + " borderColor: $Component.borderColor; focusedBorderColor: $Component.focusedBorderColor");
        palette.setPreferredSize(new Dimension(Theme.px(380), Theme.px(30)));
        palette.setFocusable(false); // ⌘/Ctrl+K from anywhere; the field never sits there looking focused
        palette.setToolTipText("Bảng lệnh: mọi thao tác, tài khoản, tính năng, cài đặt");
        JPanel middle = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        middle.setOpaque(false);
        middle.add(palette);

        applied.setFont(applied.getFont().deriveFont(Font.BOLD, Theme.pt(12f)));
        applied.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, Theme.S2));
        stop.setToolTipText("Tắt ngay mọi mod đang chạy ở mọi slot (không đóng game, không hỏi); bấm lại để Tiếp tục ("
            + Shortcuts.text(Shortcuts.menuShift(KeyEvent.VK_PERIOD)) + ")");
        stop.setFocusable(false); // never the window's first focus (Space would stop everything); ⌘/Ctrl+Shift+. instead
        theme.setToolTipText("Đổi giao diện sáng / tối");
        theme.getAccessibleContext().setAccessibleName("Đổi giao diện sáng / tối");
        keys.setToolTipText("Phím tắt (" + Shortcuts.text(Shortcuts.menu(KeyEvent.VK_SLASH)) + ")");
        keys.getAccessibleContext().setAccessibleName("Phím tắt");
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S1, 0));
        right.setOpaque(false);
        right.add(applied);
        right.add(stop);
        privacy.setToolTipText("Chế độ riêng tư: che tên tài khoản và tên nhân vật trên màn hình (bảng, nhật ký, slot emulator)");
        privacy.getAccessibleContext().setAccessibleName("Chế độ riêng tư");
        right.add(privacy);
        right.add(theme);
        right.add(keys);

        add(title, BorderLayout.WEST);
        add(middle, BorderLayout.CENTER);
        add(right, BorderLayout.EAST);
        syncTheme();
    }

    /** The switch shows what it turns to: a sun in dark mode, a moon in light mode. */
    public void syncTheme() {
        theme.setSelected(Theme.dark());
        theme.setIcon(Icons.icon(Theme.dark() ? Icons.SUN : Icons.MOON, 16));
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(Theme.surfaceRaised());
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}
