package dev.taipt.manager.link;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Hashtable;

import org.microemu.app.classloader.MIDletClassLoader;

/**
 * The manager-to-hook reflection boundary on one JVM (docs/design/control-manager.md 2.3): a MIDletClassLoader over the
 * stub game, as EmulatorSlotPanel.loadGame builds it, the hook bound, and every method of the contract called 200
 * times. Run in the test JVM and, through main, in child JVMs of other Java versions (ReflectionBoundaryTest).
 */
public final class ReflectionBoundaryCheck {
    static final int CALLS = 200;

    private ReflectionBoundaryCheck() {
    }

    /** @return null when every call went through, else what failed */
    static String run(File stubJar, File legacyJar) {
        try {
            check(load(stubJar), true);
            check(load(legacyJar), false);
            adapter(load(stubJar), 2);
            adapter(load(legacyJar), 1);
            return null;
        } catch (Throwable t) {
            java.io.StringWriter w = new java.io.StringWriter();
            t.printStackTrace(new java.io.PrintWriter(w));
            return w.toString();
        }
    }

    static ClassLoader load(File jar) throws Exception {
        MIDletClassLoader cl = new MIDletClassLoader(MIDletClassLoader.class.getClassLoader());
        cl.setDelegatingToParent(true);
        cl.addURL(jar.toURI().toURL());
        return cl;
    }

    private static void check(ClassLoader cl, boolean api2) throws Exception {
        Class<?> c = cl.loadClass("nro.ManagerHook");
        Method snapshot = c.getMethod("snapshot");
        Method post = c.getMethod("post", String[].class);
        Method cancel = c.getMethod("cancel");
        Method setVisible = c.getMethod("setVisible", boolean.class);
        Method icon = c.getMethod("icon", int.class);
        Method setIconDir = c.getMethod("setIconDir", String.class);
        Method takeFreshIcons = c.getMethod("takeFreshIcons");
        Method tick = c.getMethod("tick");
        Method api = optional(c, "api");
        if (api2 != (api != null)) throw new AssertionError("api() present: " + (api != null));
        for (int i = 0; i < CALLS; i++) {
            post.invoke(null, (Object) new String[] {"owners", "TK " + i});
            setVisible.invoke(null, i % 2 == 0);
            icon.invoke(null, i);
            setIconDir.invoke(null, "");
            takeFreshIcons.invoke(null);
            tick.invoke(null);
            Object h = snapshot.invoke(null);
            if (h != null && !(h instanceof Hashtable)) throw new AssertionError("snapshot type " + h.getClass());
            cancel.invoke(null);
        }
        if (!api2) return;
        Method setNotifier = c.getMethod("setNotifier", Runnable.class);
        Method slow = c.getMethod("slow");
        Method setDesired = c.getMethod("setDesired", long.class, String[].class, long.class);
        Method requestStop = c.getMethod("requestStop", long.class);
        final int[] notified = {0};
        setNotifier.invoke(null, (Runnable) () -> notified[0]++);
        for (int i = 0; i < CALLS; i++) {
            if (((Integer) api.invoke(null)) < 1) throw new AssertionError("api()");
            setDesired.invoke(null, (long) i + 1, new String[] {"anquai", i % 2 == 0 ? "1" : "0"}, System.nanoTime());
            requestStop.invoke(null, (long) i + 1);
            tick.invoke(null);
            slow.invoke(null);
            snapshot.invoke(null);
        }
        setNotifier.invoke(null, (Object) null);
    }

    /** The manager's own binding: HookAdapter sees the contract version and every call goes through. */
    private static void adapter(ClassLoader cl, int api) {
        HookAdapter h = HookAdapter.bind(cl);
        if (!h.ok() || h.api != api) throw new AssertionError("HookAdapter api " + h.api + ", broken " + h.broken());
        final int[] notified = {0};
        if (api >= 2 && !h.setNotifier(() -> notified[0]++)) throw new AssertionError("setNotifier");
        for (int i = 0; i < CALLS; i++) {
            if (!h.post("owners", "TK " + i)) throw new AssertionError("post");
            h.setVisible(i % 2 == 0);
            h.icon(i);
            h.takeFreshIcons();
            h.snapshot();
            h.cancel();
            if (api >= 2) {
                if (!h.setDesired(i + 1, new String[] {"anquai", "1"}, System.nanoTime())) throw new AssertionError("setDesired");
                if (!h.requestStop(i + 1)) throw new AssertionError("requestStop");
                h.slow();
            } else if (h.setDesired(i + 1, new String[0], 0L) || h.requestStop(1)) {
                throw new AssertionError("API 1 has no register");
            }
        }
        if (!h.ok()) throw new AssertionError("broken: " + h.broken());
    }

    private static Method optional(Class<?> c, String name, Class<?>... args) {
        try {
            return c.getMethod(name, args);
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    /** Child JVM: exit 0 when the boundary holds. */
    public static void main(String[] args) {
        String err = run(new File(args[0]), new File(args[1]));
        if (err != null) {
            System.err.println(err);
            System.exit(1);
        }
        System.out.println("ok " + System.getProperty("java.version"));
    }
}
