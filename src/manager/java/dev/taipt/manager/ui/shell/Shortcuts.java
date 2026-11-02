package dev.taipt.manager.ui.shell;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JRootPane;
import javax.swing.KeyStroke;

/**
 * Window shortcuts (docs/design/control-manager.md 3.3): registered on the root pane, WHEN_IN_FOCUSED_WINDOW, with ⌘
 * on macOS and Ctrl elsewhere (getMenuShortcutKeyMask: Java 8 has no ...MaskEx). Keys that edit (Delete, Enter, Space)
 * stay WHEN_FOCUSED on their table or card, so typing in a search field never deletes an account.
 */
public final class Shortcuts {
    private static final boolean MAC = System.getProperty("os.name", "").toLowerCase().contains("mac");

    private Shortcuts() {
    }

    public static int menu() {
        try {
            return Toolkit.getDefaultToolkit().getMenuShortcutKeyMask();
        } catch (java.awt.HeadlessException e) {
            return MAC ? InputEvent.META_MASK : InputEvent.CTRL_MASK;
        }
    }

    /** ⌘/Ctrl + key. */
    public static KeyStroke menu(int keyCode) {
        return KeyStroke.getKeyStroke(keyCode, menu());
    }

    /** ⌘/Ctrl + Shift + key. */
    public static KeyStroke menuShift(int keyCode) {
        return KeyStroke.getKeyStroke(keyCode, menu() | InputEvent.SHIFT_MASK);
    }

    /** Registers every fixed command that has a key on the window. */
    public static void bind(JRootPane root, CommandRegistry registry) {
        for (Command c : registry.fixed()) {
            if (c.key == null) continue;
            root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(c.key, c.id);
            root.getActionMap().put(c.id, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    c.run();
                }

                /** A command off here leaves the key to the focused control (Esc, ⌘Z in a field). */
                @Override
                public boolean isEnabled() {
                    return c.enabled();
                }
            });
        }
    }

    /** "⌘K", "⌘⇧." on macOS; "Ctrl+K", "Ctrl+Shift+." elsewhere; "" for null. */
    public static String text(KeyStroke k) {
        if (k == null) return "";
        int m = k.getModifiers();
        StringBuilder b = new StringBuilder();
        boolean menu = (m & (InputEvent.META_MASK | InputEvent.CTRL_MASK)) != 0;
        if (MAC) {
            if ((m & InputEvent.CTRL_MASK) != 0) b.append('⌃');
            if ((m & InputEvent.ALT_MASK) != 0) b.append('⌥');
            if ((m & InputEvent.SHIFT_MASK) != 0) b.append('⇧');
            if ((m & InputEvent.META_MASK) != 0) b.append('⌘');
        } else {
            if (menu) b.append("Ctrl+");
            if ((m & InputEvent.ALT_MASK) != 0) b.append("Alt+");
            if ((m & InputEvent.SHIFT_MASK) != 0) b.append("Shift+");
        }
        b.append(keyName(k.getKeyCode()));
        return b.toString();
    }

    private static String keyName(int code) {
        switch (code) {
            case KeyEvent.VK_ENTER: return MAC ? "↵" : "Enter";
            case KeyEvent.VK_PERIOD: return ".";
            case KeyEvent.VK_SLASH: return "/";
            case KeyEvent.VK_ESCAPE: return "Esc";
            case KeyEvent.VK_DELETE: return MAC ? "⌦" : "Delete";
            default: return KeyEvent.getKeyText(code);
        }
    }
}
