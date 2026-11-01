package dev.taipt.manager.link;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Hashtable;

import javax.swing.SwingUtilities;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.perf.Perf;

/**
 * The reflection link to nro.ManagerHook inside one slot's game, one per slot class loader
 * (docs/design/control-manager.md 2.3). bind() runs once, off the Swing thread (MIDletClassLoader.loadClass is
 * synchronized), and caches every Method; after that a call is one Method.invoke on a cached handle. Immutable apart
 * from the broken reason, so any manager thread may call it.
 *
 * api(): 2 for a hook with the push contract (setNotifier, slow, setDesired, requestStop), 1 for a game.jar built
 * before it (no api() method): the manager then polls snapshot() every second and sends the "mod" command, as it did.
 *
 * A reflection failure (IllegalAccessError, LinkageError, a missing class) is not swallowed into false: the adapter
 * turns broken with the reason, logged once, and the UI shows it (the beta-2 failure mode: a group that never reached
 * the game without anyone seeing it). An exception thrown by the hook method itself is only logged.
 */
public final class HookAdapter {
    public final ClassLoader loader;
    public final int api;
    private final Method snapshot;
    private final Method post;
    private final Method cancel;
    private final Method setVisible;
    private final Method icon;
    private final Method setIconDir;
    private final Method takeFreshIcons;
    private final Method slow;
    private final Method setNotifier;
    private final Method setDesired;
    private final Method requestStop;
    private final Method setPerf;
    private volatile String broken;

    /** No game loaded: every call fails, nothing is logged. */
    public static final HookAdapter NONE = new HookAdapter(null, null, "chưa nạp game");

    private HookAdapter(ClassLoader loader, Class<?> c, String brokenWhy) {
        this.loader = loader;
        Method[] m = new Method[12];
        int version = 0;
        if (c != null) {
            m[0] = method(c, "snapshot");
            m[1] = method(c, "post", String[].class);
            m[2] = method(c, "cancel");
            m[3] = method(c, "setVisible", boolean.class);
            m[4] = method(c, "icon", int.class);
            m[5] = method(c, "setIconDir", String.class);
            m[6] = method(c, "takeFreshIcons");
            Method api = method(c, "api");
            if (api != null) {
                m[7] = method(c, "slow");
                m[8] = method(c, "setNotifier", Runnable.class);
                m[9] = method(c, "setDesired", long.class, String[].class, long.class);
                m[10] = method(c, "requestStop", long.class);
                m[11] = method(c, "setPerf", boolean.class);
                try {
                    version = (Integer) api.invoke(null);
                } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
                    brokenWhy = "api(): " + e;
                }
            } else {
                version = 1;
            }
            if (m[0] == null || m[1] == null) brokenWhy = "nro.ManagerHook không có snapshot/post";
            if (version >= 2 && (m[7] == null || m[8] == null || m[9] == null || m[10] == null)) version = 1;
        }
        snapshot = m[0];
        post = m[1];
        cancel = m[2];
        setVisible = m[3];
        icon = m[4];
        setIconDir = m[5];
        takeFreshIcons = m[6];
        slow = m[7];
        setNotifier = m[8];
        setDesired = m[9];
        requestStop = m[10];
        setPerf = m[11];
        api = brokenWhy != null ? 0 : version;
        broken = brokenWhy;
    }

    /** Binds the hook of a slot's class loader; manager-core only, never the Swing thread. Never null. */
    public static HookAdapter bind(ClassLoader cl) {
        checkThread("bind");
        Class<?> c = null;
        String why = null;
        try {
            c = cl.loadClass("nro.ManagerHook");
        } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
            why = "không nạp được nro.ManagerHook: " + e;
        }
        HookAdapter a = new HookAdapter(cl, c, why);
        if (a.broken != null) ManagerLog.error("Liên kết game hỏng: " + a.broken);
        if (a.api >= 2 && Perf.ON) a.call(a.setPerf, true);
        return a;
    }

    /** Why calls into this game fail, or null while the link works. */
    public String broken() {
        return broken;
    }

    public boolean ok() {
        return broken == null;
    }

    /** The fast part of the snapshot (API 2), or the whole snapshot (API 1); null until the game ticked. */
    public Hashtable<?, ?> snapshot() {
        return (Hashtable<?, ?>) call(snapshot);
    }

    /** API 2: the slow part (items, maps, mod.*, ...), read only when slowVer changed. */
    public Hashtable<?, ?> slow() {
        return (Hashtable<?, ?>) call(slow);
    }

    /** Queues a command in the game's FIFO; false when the link is broken. */
    public boolean post(String... cmd) {
        return call(post, (Object) cmd) != FAILED;
    }

    public void cancel() {
        call(cancel);
    }

    public boolean setVisible(boolean visible) {
        return setVisible != null && call(setVisible, visible) != FAILED;
    }

    public byte[] icon(int iconId) {
        Object r = icon != null ? call(icon, iconId) : null;
        return r instanceof byte[] ? (byte[]) r : null;
    }

    public boolean setIconDir(String dir) {
        return setIconDir != null && call(setIconDir, dir) != FAILED;
    }

    public Object[] takeFreshIcons() {
        Object r = takeFreshIcons != null ? call(takeFreshIcons) : null;
        return r instanceof Object[] ? (Object[]) r : null;
    }

    /** API 2: the notifier the game runs after each publish (on its own thread: it must never block). */
    public boolean setNotifier(Runnable r) {
        return setNotifier != null && call(setNotifier, r) != FAILED;
    }

    /** API 2: writes the desired-state register (latest wins, applied on the game thread next tick in game). */
    public boolean setDesired(long ver, String[] kv, long nanos) {
        return setDesired != null && call(setDesired, ver, kv, nanos) != FAILED;
    }

    /** API 2: the out-of-band stop flag, seen at the top of the next tick. */
    public boolean requestStop(long id) {
        return requestStop != null && call(requestStop, id) != FAILED;
    }

    private static final Object FAILED = new Object();

    private Object call(Method m, Object... args) {
        if (m == null || broken != null) return FAILED;
        checkThread(m.getName());
        try {
            return m.invoke(null, args);
        } catch (InvocationTargetException e) {
            ManagerLog.warn("nro.ManagerHook." + m.getName() + " lỗi: " + e.getCause());
            return null;
        } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
            broken = m.getName() + ": " + e;
            ManagerLog.error("Liên kết game hỏng: " + broken);
            return FAILED;
        }
    }

    private static Method method(Class<?> c, String name, Class<?>... args) {
        try {
            return c.getMethod(name, args);
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    /** Dev builds (-Dnro.perf=true): a call from the Swing thread is a bug (it may wait on the slot's class loader). */
    private static void checkThread(String what) {
        if (Perf.ON && SwingUtilities.isEventDispatchThread()) {
            new IllegalStateException("HookAdapter." + what + " on the Swing thread").printStackTrace();
        }
    }
}
