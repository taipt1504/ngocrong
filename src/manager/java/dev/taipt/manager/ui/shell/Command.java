package dev.taipt.manager.ui.shell;

import java.util.function.BooleanSupplier;

import javax.swing.KeyStroke;

/**
 * One thing the user can do, shared by buttons, menus, window shortcuts and the command palette (3.3): the same
 * action and the same enabled state everywhere. Immutable.
 */
public final class Command {
    public final String id;
    public final String title;
    /** Palette section: "Lệnh", "Đi tới", "Tài khoản", "Nhóm mod", "Tính năng", "Cài đặt". */
    public final String group;
    /** Extra words the palette matches (not shown). */
    public final String keywords;
    /** Window shortcut, or null. */
    public final KeyStroke key;
    final Runnable action;
    final BooleanSupplier enabled;

    public Command(String id, String title, String group, String keywords, KeyStroke key, Runnable action,
                   BooleanSupplier enabled) {
        this.id = id;
        this.title = title;
        this.group = group;
        this.keywords = keywords != null ? keywords : "";
        this.key = key;
        this.action = action;
        this.enabled = enabled;
    }

    public Command(String id, String title, String group, Runnable action) {
        this(id, title, group, "", null, action, null);
    }

    public boolean enabled() {
        return enabled == null || enabled.getAsBoolean();
    }

    /** Runs the action when enabled. @return whether it ran */
    public boolean run() {
        if (!enabled()) return false;
        action.run();
        return true;
    }

    /** "⌘K" / "Ctrl+K" for the key, "" without one. */
    public String keyText() {
        return Shortcuts.text(key);
    }

    @Override
    public String toString() {
        return title;
    }
}
