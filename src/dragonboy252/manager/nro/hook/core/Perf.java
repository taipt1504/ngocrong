package nro.hook.core;

import java.util.Enumeration;
import java.util.Hashtable;

/**
 * Timing probes of the hook (docs/design/control-manager.md 1.3), the counterpart of the manager's perf.Perf. Off
 * unless the JVM runs with -Dnro.perf=true (or the manager turns it on, setOn): a probe then costs one boolean read.
 * When on, each probe keeps its samples of the last 10 s in µs and tick() prints "[perf] hook.name n avg p95 max" per
 * probe every 10 s. Game thread only, like the rest of the hook; no lambdas (class version 49).
 */
public final class Perf {
   public static volatile boolean on = "true".equals(System.getProperty("nro.perf"));
   private static final long REPORT_MS = 10000L;
   /** name -> long[] {count, samples...}, grown on demand. */
   private static final Hashtable series = new Hashtable();
   private static long reportedAt;

   private Perf() {
   }

   public static void setOn(boolean v) {
      on = v;
   }

   /** @return a start time for end(), 0 when off */
   public static long start() {
      return on ? System.nanoTime() : 0L;
   }

   public static void end(String name, long t0) {
      if (on && t0 != 0L) {
         record(name, (System.nanoTime() - t0) / 1000L);
      }
   }

   public static void record(String name, long us) {
      if (!on) {
         return;
      }

      long[] s = (long[])series.get(name);
      if (s == null) {
         s = new long[33];
      } else if (s[0] + 1 >= s.length) {
         long[] g = new long[s.length * 2];
         System.arraycopy(s, 0, g, 0, s.length);
         s = g;
      }

      s[(int)++s[0]] = us;
      series.put(name, s);
   }

   /** Prints and forgets the window every 10 s; call once per tick. */
   public static void tick(long now) {
      if (!on || now - reportedAt < REPORT_MS) {
         return;
      }

      reportedAt = now;
      Enumeration e = series.keys();
      while (e.hasMoreElements()) {
         String name = (String)e.nextElement();
         long[] s = (long[])series.get(name);
         int n = (int)s[0];
         if (n == 0) {
            continue;
         }

         long[] v = new long[n];
         System.arraycopy(s, 1, v, 0, n);
         sort(v);
         long sum = 0L;
         for (int i = 0; i < n; i++) {
            sum += v[i];
         }

         System.out.println("[perf] hook." + name + " n=" + n + " avg=" + sum / n + "us p95=" + v[Math.max(0, (n * 95 + 99) / 100 - 1)]
            + "us max=" + v[n - 1] + "us");
         s[0] = 0L;
      }
   }

   private static void sort(long[] v) {
      for (int i = 1; i < v.length; i++) {
         long x = v[i];
         int j = i - 1;
         while (j >= 0 && v[j] > x) {
            v[j + 1] = v[j];
            j--;
         }

         v[j + 1] = x;
      }
   }
}
