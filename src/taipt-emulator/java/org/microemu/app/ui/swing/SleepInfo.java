package org.microemu.app.ui.swing;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * What the sleep screen shows (SleepGlassPane): one line per tab from the game's own snapshot
 * (nro.ManagerHook.snapshot(), read by reflection from the tab's class loader as the Control Manager's HookAdapter does,
 * so the game needs no change) and one line for the JVM. The format methods are pure; snapshot() is the only reflection.
 */
public final class SleepInfo {
   /** nro.ManagerHook.snapshot per tab class loader; a loader without the hook maps to null (not looked up again). */
   private static final Map<ClassLoader, Method> SNAPSHOT = new WeakHashMap<>();

   private SleepInfo() {
   }

   /** The game's latest snapshot in this class loader, or null (no hook, not ticked yet, any reflection failure). */
   public static Map<?, ?> snapshot(ClassLoader loader) {
      if (loader == null) {
         return null;
      }

      try {
         Method m;
         synchronized (SNAPSHOT) {
            if (SNAPSHOT.containsKey(loader)) {
               m = SNAPSHOT.get(loader);
            } else {
               m = null;
               try {
                  m = loader.loadClass("nro.ManagerHook").getMethod("snapshot");
               } catch (Throwable t) {
                  // another MIDlet, or a game.jar without the hook
               }

               SNAPSHOT.put(loader, m);
            }
         }

         Object o = m != null ? m.invoke(null) : null;
         return o instanceof Map ? (Map<?, ?>)o : null;
      } catch (Throwable t) {
         return null;
      }
   }

   /** The lines of every tab: in game, what the player is doing; else the tab's state. */
   public static String[] tabLines(List<EmulatorSlotPanel> slots) {
      String[] lines = new String[slots.size()];
      for (int i = 0; i < lines.length; i++) {
         EmulatorSlotPanel p = slots.get(i);
         EmulatorSlotPanel.State st = p.getCurrentState();
         lines[i] = tabLine(p.getSlotId(), st == EmulatorSlotPanel.State.RUNNING ? snapshot(p.slotClassLoader) : null, stateText(st));
      }

      return lines;
   }

   static String stateText(EmulatorSlotPanel.State st) {
      if (st == EmulatorSlotPanel.State.EMPTY) {
         return "Trống";
      } else if (st == EmulatorSlotPanel.State.LOADING) {
         return "Đang tải";
      } else {
         return st == EmulatorSlotPanel.State.RUNNING ? "Đang chạy" : String.valueOf(st);
      }
   }

   /**
    * "Tab 1 · <char> · <map> khu 5 · HP 1200/1500 · Tàn sát: <state>, 120 quái, 900/giờ · TN +1.2M (3.4M/giờ) · Ping: 42 ms".
    * Without a snapshot: "Tab 1 · <state>"; out of game: "Tab 1 · <screen> · Ping: ...".
    */
   public static String tabLine(int slotId, Map<?, ?> s, String state) {
      StringBuilder sb = new StringBuilder("Tab ").append(slotId);
      if (s == null) {
         return sb.append(" · ").append(state).toString();
      }

      String screen = str(s, "screen");
      if (!"IN_GAME".equals(screen)) {
         sb.append(" · ").append(screen.isEmpty() ? state : screen);
         return sb.append(" · ").append(ping(s)).toString();
      }

      String name = str(s, "char");
      if (!name.isEmpty()) {
         sb.append(" · ").append(name);
      }

      sb.append(" · ").append(str(s, "map")).append(" khu ").append(str(s, "zone"));
      String hp = str(s, "me.hp");
      if (!hp.isEmpty()) {
         sb.append(" · HP ").append(hp);
      }

      String farm = str(s, "farm.state");
      if (farm.isEmpty()) {
         sb.append(" · Tàn sát: tắt");
      } else {
         sb.append(" · Tàn sát: ").append(farm).append(", ").append(str(s, "farm.kills")).append(" quái, ")
            .append(compact(num(s, "farm.kph", 0L))).append("/giờ");
      }

      long sec = num(s, "bench.sec", -1L);
      long gain = num(s, "bench.tnGain", -1L);
      if (gain >= 0L) {
         sb.append(" · TN +").append(compact(gain));
         if (sec >= 60L) {
            sb.append(" (").append(compact(gain * 3600L / sec)).append("/giờ)");
         }
      }

      return sb.append(" · ").append(ping(s)).toString();
   }

   /** "Ping: 42 ms" from the snapshot's net.ping (ms, -1 unknown), "Ping: –" when unknown or absent. */
   public static String ping(Map<?, ?> s) {
      long ms = num(s, "net.ping", -1L);
      return ms >= 0L ? "Ping: " + ms + " ms" : "Ping: –";
   }

   /** "JVM: heap 512 / 2048 MB · 48 luồng · chạy 01:02:03". */
   public static String jvmLine(long usedBytes, long maxBytes, int threads, long uptimeMs) {
      long t = Math.max(0L, uptimeMs / 1000L);
      return "JVM: heap " + usedBytes / 1048576L + " / " + maxBytes / 1048576L + " MB · " + threads + " luồng · chạy "
         + String.format(Locale.US, "%02d:%02d:%02d", t / 3600L, t / 60L % 60L, t % 60L);
   }

   /** The JVM line for this process now. */
   public static String jvmLine() {
      Runtime r = Runtime.getRuntime();
      long uptime;
      try {
         uptime = java.lang.management.ManagementFactory.getRuntimeMXBean().getUptime();
      } catch (Throwable t) {
         uptime = 0L;
      }

      return jvmLine(r.totalMemory() - r.freeMemory(), r.maxMemory(), Thread.activeCount(), uptime);
   }

   /** 950, 12.3K, 4.5M, 1.2B. */
   static String compact(long v) {
      long a = Math.abs(v);
      if (a < 1000L) {
         return String.valueOf(v);
      } else if (a < 1000000L) {
         return String.format(Locale.US, "%.1fK", v / 1e3);
      } else {
         return a < 1000000000L ? String.format(Locale.US, "%.1fM", v / 1e6) : String.format(Locale.US, "%.1fB", v / 1e9);
      }
   }

   private static String str(Map<?, ?> s, String k) {
      Object o = s.get(k);
      return o != null ? String.valueOf(o) : "";
   }

   private static long num(Map<?, ?> s, String k, long def) {
      Object o = s.get(k);
      if (o == null) {
         return def;
      }

      try {
         return Long.parseLong(String.valueOf(o).trim());
      } catch (NumberFormatException e) {
         return def;
      }
   }
}
