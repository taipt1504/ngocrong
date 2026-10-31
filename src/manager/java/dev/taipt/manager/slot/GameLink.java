package dev.taipt.manager.slot;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import dev.taipt.manager.ManagerLog;

/**
 * Reflection link to nro.ManagerHook inside one slot's game.
 *
 * Each slot loads the game in its own classloader, replaced on every load/reload, so the Method handles are cached
 * per classloader. MIDletClassLoader.loadClass is synchronized: never call this on the Swing thread.
 */
final class GameLink {
    private ClassLoader loader;
    private Method snapshot;
    private Method post;
    private Method cancel;
    private Method setVisible;
    private Method icon;
    private Method putIcons;
    private Method takeFreshIcons;

    /** @return the latest snapshot, or null when the game has not ticked yet or has no hook */
    synchronized Map<String, String> snapshot(ClassLoader cl) {
        if (!bind(cl)) {
            return null;
        }
        try {
            Hashtable<?, ?> h = (Hashtable<?, ?>) snapshot.invoke(null);
            if (h == null) {
                return null;
            }
            Map<String, String> m = new HashMap<>();
            for (Map.Entry<?, ?> e : h.entrySet()) {
                m.put(String.valueOf(e.getKey()), String.valueOf(e.getValue()));
            }
            return m;
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    /** @return false when the game has no hook (for example an unrelated MIDlet) */
    synchronized boolean post(ClassLoader cl, String... cmd) {
        if (!bind(cl)) {
            return false;
        }
        try {
            post.invoke(null, (Object) cmd);
            return true;
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

    /** Drops the game's queued commands, including a login still waiting for its connection. */
    synchronized void cancel(ClassLoader cl) {
        if (!bind(cl)) {
            return;
        }
        try {
            cancel.invoke(null);
        } catch (ReflectiveOperationException e) {
            ManagerLog.warn("cancel failed: " + e);
        }
    }

    /** Tells the game whether its slot is on screen (hidden slots paint about once a second). */
    synchronized boolean setVisible(ClassLoader cl, boolean visible) {
        if (!bind(cl) || setVisible == null) {
            return false;
        }
        try {
            setVisible.invoke(null, visible);
            return true;
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

    /** An item icon's PNG as the game saved it, or null (no such icon, or a game without this hook method). */
    synchronized byte[] icon(ClassLoader cl, int iconId) {
        if (!bind(cl) || icon == null) {
            return null;
        }
        try {
            return (byte[]) icon.invoke(null, iconId);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    /** Gives the game the icons the manager keeps (ManagerHook.putIcons); false for an older game. */
    synchronized boolean putIcons(ClassLoader cl, int[] ids, byte[][] png) {
        if (!bind(cl) || putIcons == null) return false;
        try {
            putIcons.invoke(null, ids, png);
            return true;
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

    /** Icons the server sent the game since the last call, {int[] ids, byte[][] png}, or null. */
    synchronized Object[] takeFreshIcons(ClassLoader cl) {
        if (!bind(cl) || takeFreshIcons == null) return null;
        try {
            return (Object[]) takeFreshIcons.invoke(null);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    private boolean bind(ClassLoader cl) {
        if (cl == null) {
            return false;
        }
        if (cl != loader) {
            loader = cl;
            snapshot = null;
            post = null;
            cancel = null;
            setVisible = null;
            icon = null;
            putIcons = null;
            takeFreshIcons = null;
            try {
                Class<?> c = cl.loadClass("nro.ManagerHook");
                snapshot = c.getMethod("snapshot");
                post = c.getMethod("post", String[].class);
                cancel = c.getMethod("cancel");
                setVisible = c.getMethod("setVisible", boolean.class);
                try {
                    icon = c.getMethod("icon", int.class);
                    putIcons = c.getMethod("putIcons", int[].class, byte[][].class);
                    takeFreshIcons = c.getMethod("takeFreshIcons");
                } catch (NoSuchMethodException e) {
                    // an older game build: no icons
                }
            } catch (ReflectiveOperationException | LinkageError e) {
                ManagerLog.warn("game has no nro.ManagerHook: " + e);
            }
        }
        return snapshot != null;
    }
}
