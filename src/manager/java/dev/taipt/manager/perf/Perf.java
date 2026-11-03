package dev.taipt.manager.perf;

import java.awt.AWTEvent;
import java.awt.EventQueue;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Timing probes of the Control Manager (docs/design/control-manager.md 1.3). Off unless the JVM runs with
 * -Dnro.perf=true: every call then costs one boolean read. When on, each probe keeps its samples in µs; a line
 * "[perf] name n avg p95 max" per probe goes to stdout every 10 s (that window only), and the bench run (PerfRun)
 * reads the whole run with stats().
 */
public final class Perf {
    public static final boolean ON = Boolean.getBoolean("nro.perf");
    /** An EDT event longer than this is logged on its own (probe 12). */
    private static final long SLOW_EDT_US = 50_000;
    private static final int MAX_SAMPLES = 200_000;

    private static final class Series {
        long[] run = new long[256];
        int runN;
        long[] window = new long[64];
        int windowN;

        synchronized void add(long us) {
            if (runN < MAX_SAMPLES) {
                if (runN == run.length) run = Arrays.copyOf(run, run.length * 2);
                run[runN++] = us;
            }
            if (windowN == window.length) window = Arrays.copyOf(window, window.length * 2);
            window[windowN++] = us;
        }
    }

    private static final Map<String, Series> series = new ConcurrentHashMap<>();
    /** Start marks keyed by what they wait for (an apply per account, a stop), for end-to-end probes. */
    private static final Map<String, Long> marks = new ConcurrentHashMap<>();
    private static ScheduledExecutorService reporter;

    private Perf() {
    }

    /** Starts the 10 s report and the EDT probe; does nothing when off. Call once, early. */
    public static synchronized void install() {
        if (!ON || reporter != null) return;
        reporter = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "manager-perf");
            t.setDaemon(true);
            return t;
        });
        reporter.scheduleAtFixedRate(Perf::report, 10, 10, TimeUnit.SECONDS);
        EventQueue.invokeLater(() -> {
            Toolkit.getDefaultToolkit().getSystemEventQueue().push(new TimedQueue());
            javax.swing.RepaintManager.setCurrentManager(new TimedRepaint());
        });
    }

    /**
     * Where a slow repaint goes (bench only): layout ("edt.layout") and paint ("edt.paint") of each RepaintManager pass,
     * and for a pass over SLOW_PAINT_US the class of the largest invalid or dirty component.
     */
    private static final class TimedRepaint extends javax.swing.RepaintManager {
        private static final long SLOW_PAINT_US = 30_000;
        private java.awt.Component biggestDirty;
        private long biggestArea;
        private java.awt.Component lastInvalid;

        @Override
        public synchronized void addInvalidComponent(javax.swing.JComponent c) {
            lastInvalid = c;
            super.addInvalidComponent(c);
        }

        /** Dirty area per class this pass, showing components only (a hidden one is dropped by Swing, never painted). */
        private final Map<String, long[]> dirty = new java.util.HashMap<>();

        @Override
        public void addDirtyRegion(javax.swing.JComponent c, int x, int y, int w, int h) {
            long a = (long) w * h;
            if (c.isShowing()) {
                if (a > biggestArea) {
                    biggestArea = a;
                    biggestDirty = c;
                }
                synchronized (dirty) {
                    long[] v = dirty.get(c.getClass().getName());
                    if (v == null) dirty.put(c.getClass().getName(), v = new long[2]);
                    v[0] += a;
                    v[1]++;
                }
            }
            super.addDirtyRegion(c, x, y, w, h);
        }

        /**
         * The three classes with the largest dirty area: "class area px x count". Also records "edt.dirty_kpx", the
         * area asked to repaint in the pass (raw px: the tables print it divided by 1000, so their ms columns read kpx).
         */
        private String top() {
            synchronized (dirty) {
                long total = 0;
                for (long[] v : dirty.values()) total += v[0];
                if (total > 0) record("edt.dirty_kpx", total);
                List<Map.Entry<String, long[]>> l = new java.util.ArrayList<>(dirty.entrySet());
                l.sort((p, q) -> Long.compare(q.getValue()[0], p.getValue()[0]));
                StringBuilder b = new StringBuilder();
                for (int i = 0; i < Math.min(3, l.size()); i++) {
                    String n = l.get(i).getKey();
                    b.append(i > 0 ? ", " : "").append(n.substring(n.lastIndexOf('.') + 1)).append(' ')
                        .append(l.get(i).getValue()[0]).append("px x").append(l.get(i).getValue()[1]);
                }
                dirty.clear();
                return b.toString();
            }
        }

        @Override
        public void validateInvalidComponents() {
            java.awt.Component inv = lastInvalid;
            long t0 = System.nanoTime();
            super.validateInvalidComponents();
            long us = (System.nanoTime() - t0) / 1000L;
            record("edt.layout", us);
            if (us > SLOW_PAINT_US) {
                dev.taipt.manager.ManagerLog.stdout("[perf] edt.layout " + us + "us last invalid " + (inv != null ? inv.getClass().getName() : ""));
            }
        }

        @Override
        public void paintDirtyRegions() {
            java.awt.Component big = biggestDirty;
            long area = biggestArea;
            biggestDirty = null;
            biggestArea = 0;
            String top = top();
            long t0 = System.nanoTime();
            super.paintDirtyRegions();
            long us = (System.nanoTime() - t0) / 1000L;
            record("edt.paint", us);
            if (us > SLOW_PAINT_US) {
                dev.taipt.manager.ManagerLog.stdout("[perf] edt.paint " + us + "us biggest " + (big != null ? big.getClass().getName() : "")
                    + " " + area + " px; " + top);
            }
        }
    }

    /** @return a start time for end(), 0 when off */
    public static long start() {
        return ON ? System.nanoTime() : 0L;
    }

    public static void end(String name, long t0) {
        if (ON && t0 != 0L) record(name, (System.nanoTime() - t0) / 1000L);
    }

    public static void record(String name, long us) {
        if (!ON) return;
        series.computeIfAbsent(name, k -> new Series()).add(us);
    }

    /** Remembers when something started (key), unless a mark for it is already there. */
    public static void mark(String key, long nanos) {
        if (ON) marks.putIfAbsent(key, nanos);
    }

    /** Records the time since the mark of key under name and drops the mark; nothing when there is none. */
    public static void since(String key, String name) {
        if (!ON) return;
        Long t0 = marks.remove(key);
        if (t0 != null) record(name, (System.nanoTime() - t0) / 1000L);
    }

    public static boolean marked(String key) {
        return ON && marks.containsKey(key);
    }

    /** How many marks start with prefix (bench: applies or stops still waiting for their result). */
    public static int pending(String prefix) {
        int n = 0;
        for (String k : marks.keySet()) {
            if (k.startsWith(prefix)) n++;
        }
        return n;
    }

    /** Forgets every sample and mark (between bench phases). */
    public static void reset() {
        series.clear();
        marks.clear();
    }

    /** {n, p50, p95, max, sum, p99} in µs over the whole run of one probe, or null when it has no sample. */
    public static long[] stats(String name) {
        Series s = series.get(name);
        if (s == null) return null;
        long[] v;
        synchronized (s) {
            v = Arrays.copyOf(s.run, s.runN);
        }
        return summary(v);
    }

    /** Probe names with samples, sorted. */
    public static List<String> names() {
        return new ArrayList<>(new TreeMap<>(series).keySet());
    }

    static long[] summary(long[] v) {
        if (v.length == 0) return null;
        Arrays.sort(v);
        long sum = 0;
        for (long x : v) sum += x;
        return new long[] {v.length, pct(v, 50), pct(v, 95), v[v.length - 1], sum, pct(v, 99)};
    }

    static long pct(long[] sorted, int p) {
        int i = (int) Math.ceil(p / 100.0 * sorted.length) - 1;
        return sorted[Math.max(0, Math.min(sorted.length - 1, i))];
    }

    private static void report() {
        Map<String, long[]> lines = new LinkedHashMap<>();
        for (Map.Entry<String, Series> e : new TreeMap<>(series).entrySet()) {
            Series s = e.getValue();
            long[] w;
            synchronized (s) {
                w = Arrays.copyOf(s.window, s.windowN);
                s.windowN = 0;
            }
            long[] st = summary(w);
            if (st != null) lines.put(e.getKey(), st);
        }
        for (Map.Entry<String, long[]> e : lines.entrySet()) {
            long[] st = e.getValue();
            System.out.println("[perf] " + e.getKey() + " n=" + st[0] + " avg=" + st[4] / st[0] + "us p95=" + st[2]
                + "us max=" + st[3] + "us");
        }
    }

    /** Probe 12: every EDT event timed, those over 50 ms logged with their type and source. */
    private static final class TimedQueue extends EventQueue {
        @Override
        protected void dispatchEvent(AWTEvent event) {
            long t0 = System.nanoTime();
            try {
                super.dispatchEvent(event);
            } finally {
                long us = (System.nanoTime() - t0) / 1000L;
                record("edt.event", us);
                if (us > SLOW_EDT_US) {
                    record("edt.slow", us);
                    Object src = event.getSource();
                    dev.taipt.manager.ManagerLog.stdout("[perf] edt.slow " + us + "us " + event.getClass().getSimpleName() + " "
                        + (src != null ? src.getClass().getName() : "") + " " + paramOf(event));
                }
            }
        }

        private static String paramOf(AWTEvent e) {
            String s = e.paramString();
            return s.length() > 120 ? s.substring(0, 120) : s;
        }
    }
}
