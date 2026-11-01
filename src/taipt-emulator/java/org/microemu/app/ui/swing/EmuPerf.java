package org.microemu.app.ui.swing;

import java.lang.reflect.Method;

/**
 * Timing probes of the emulator (docs/design/client-ui.md 5, phase 0). The emulator cannot see the Control Manager,
 * so the samples go to its perf.Perf by reflection, found once, which prints "[perf] name n avg p95 max" every 10 s
 * with its other probes. Off unless the JVM runs with -Dnro.perf=true and the manager is on the class path: a probe
 * then costs one null check.
 */
public final class EmuPerf {
   private static final Method RECORD = find();

   private EmuPerf() {
   }

   private static Method find() {
      if (!Boolean.getBoolean("nro.perf")) {
         return null;
      }

      ClassLoader[] loaders = {EmuPerf.class.getClassLoader(), Thread.currentThread().getContextClassLoader()};
      for (ClassLoader l : loaders) {
         try {
            return Class.forName("dev.taipt.manager.perf.Perf", true, l).getMethod("record", String.class, long.class);
         } catch (Throwable t) {
         }
      }

      return null;
   }

   /** @return a start time for end(), 0 when off */
   public static long start() {
      return RECORD != null ? System.nanoTime() : 0L;
   }

   public static void end(String name, long t0) {
      if (t0 != 0L) {
         record(name, (System.nanoTime() - t0) / 1000L);
      }
   }

   public static void record(String name, long us) {
      if (RECORD != null) {
         try {
            RECORD.invoke(null, name, us);
         } catch (Throwable t) {
         }
      }
   }
}
