package hero.manager;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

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

    private boolean bind(ClassLoader cl) {
        if (cl == null) {
            return false;
        }
        if (cl != loader) {
            loader = cl;
            snapshot = null;
            post = null;
            cancel = null;
            try {
                Class<?> c = cl.loadClass("nro.ManagerHook");
                snapshot = c.getMethod("snapshot");
                post = c.getMethod("post", String[].class);
                cancel = c.getMethod("cancel");
            } catch (ReflectiveOperationException | LinkageError e) {
                ManagerLog.warn("game has no nro.ManagerHook: " + e);
            }
        }
        return snapshot != null;
    }
}
