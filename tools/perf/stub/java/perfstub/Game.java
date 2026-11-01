package perfstub;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/**
 * The fake game behind the stub's nro.ManagerHook (both jars): a scripted slot that goes SPLASH, SERVER_LIST (server
 * "Giả lập", data ready), then IN_GAME one second after "login", with HP, position and kill counters moving, so the
 * manager sees about 200 snapshot keys change as with a real game. It sends nothing anywhere.
 *
 * API 1 (-Dnro.perf.api=1, or the legacy jar): the old hook's behaviour, one full snapshot every 400 ms and "mod" in
 * the command queue (blocking it until in game). API 2: a fast part published when its signature changed (at most
 * every 250 ms) or at once for an ack, a stop, a screen change or a finished command; a slow part rebuilt only when it
 * changed (slowVer); the desired-state register and the stop flag, applied at the top of the next tick; the injected
 * notifier called after each publish.
 *
 * -Dnro.perf.still=1 (read every tick) stops the movement: an idle slot whose snapshot does not change.
 *
 * Applying a key costs -Dnro.perf.applyus µs of busy time (500 by default) for the keys that write RMS in the real
 * hook (ModFlags display keys), 20 µs for the others.
 *
 * Game thread only, except the methods marked otherwise. No lambdas, no generics (class version 49).
 */
public final class Game {
   public static boolean legacy;
   private static final String SERVER = "Giả lập";
   private static final String[] RMS_KEYS = {"view1", "view2", "view3", "view4", "view5", "view6", "tg", "xdh", "anquai", "anitem", "fx"};
   private static final String[] ACTION_KEYS = {"farm", "event", "akb", "ak", "anhat", "tdlt", "dau", "chodau", "atc", "kok", "drop", "petmode"};
   private static final long FAST_MS = 250L;
   private static final long FULL_MS = 400L;

   private static final Vector queue = new Vector();
   private static volatile boolean cancelRequested;
   private static volatile boolean hidden;
   private static volatile Runnable notifier;
   private static volatile Object[] desired;
   private static volatile long stopId;
   private static volatile Hashtable fast;
   private static volatile Hashtable slow;

   private static long startedAt;
   private static String screen = "SPLASH";
   private static boolean connected;
   private static long loginAt;
   private static int seq;
   private static String error = "";
   private static String modResult = "";
   private static final Hashtable mods = new Hashtable();
   private static final Hashtable lastResult = new Hashtable();
   private static long appliedVer;
   private static String modAck = "";
   private static long modAckNanos;
   private static long stoppedId;
   private static int slowVer;
   private static boolean slowDirty = true;
   private static long publishedAt;
   private static boolean urgent = true;
   private static long signature;
   private static int hp = 1000;
   private static int x = 100;
   private static int kills;
   private static long lastMove;
   private static String items;
   private static int api = -1;

   private Game() {
   }

   public static int api() {
      if (api < 0) {
         api = legacy ? 1 : Integer.parseInt(StubMidlet.prop("nro.perf.api", "2"));
      }

      return api;
   }

   // ---- manager side (any thread) ---------------------------------------------------------------------------------

   public static void post(String[] cmd) {
      synchronized (queue) {
         queue.addElement(cmd);
      }
   }

   public static void cancel() {
      cancelRequested = true;
   }

   public static void setVisible(boolean visible) {
      hidden = !visible;
   }

   public static void setNotifier(Runnable r) {
      notifier = r;
   }

   public static void setDesired(long ver, String[] kv, long nanos) {
      desired = new Object[] {new Long(ver), kv, new Long(nanos)};
   }

   public static void requestStop(long id) {
      stopId = id;
   }

   public static Hashtable snapshot() {
      return fast;
   }

   public static Hashtable slow() {
      return slow;
   }

   // ---- game thread -----------------------------------------------------------------------------------------------

   public static void tick() {
      long now = System.currentTimeMillis();
      if (startedAt == 0L) {
         startedAt = now;
      }

      if (api() >= 2 && stopId != stoppedId) {
         stop();
      }

      if (cancelRequested) {
         synchronized (queue) {
            queue.removeAllElements();
         }

         cancelRequested = false;
      }

      if (!queue.isEmpty()) {
         String[] cmd = (String[])queue.elementAt(0);
         if (run(cmd, now)) {
            queue.removeElement(cmd);
            seq++;
            urgent = true;
         }
      }

      Object[] d = desired;
      if (api() >= 2 && d != null && ((Long)d[0]).longValue() != appliedVer && screen.equals("IN_GAME")) {
         applyDesired(d);
      }

      evolve(now);
      if (api() < 2) {
         if (now - publishedAt >= FULL_MS || urgent) {
            fast = full();
            publishedAt = now;
            urgent = false;
         }

         return;
      }

      if (slowDirty) {
         slow = buildSlow();
         slowVer++;
         slowDirty = false;
         urgent = true;
      }

      long sig = hp * 31L + x * 17L + kills * 7L + seq + screen.hashCode();
      if (urgent || sig != signature && now - publishedAt >= FAST_MS) {
         signature = sig;
         fast = buildFast();
         publishedAt = now;
         urgent = false;
         Runnable r = notifier;
         if (r != null) {
            try {
               r.run();
            } catch (Throwable t) {
               // never let the manager stop the game thread
            }
         }
      }
   }

   private static boolean run(String[] cmd, long now) {
      String c = cmd[0];
      if (c.equals("login")) {
         if (!screen.equals("SERVER_LIST")) {
            return false;
         }

         if (loginAt == 0L) {
            loginAt = now;
            connected = true;
            return false;
         }

         if (now - loginAt < 1000L) {
            return false;
         }

         loginAt = 0L;
         screen = "IN_GAME";
         slowDirty = true;
         return true;
      }

      if (c.equals("offline")) {
         screen = "SERVER_LIST";
         connected = false;
         return true;
      }

      if (c.equals("mod")) {
         if (!screen.equals("IN_GAME")) {
            return false; // the old hook keeps it queued: it blocks every later command
         }

         StringBuffer sb = new StringBuffer();
         for (int i = 1; i + 1 < cmd.length; i += 2) {
            sb.append(sb.length() > 0 ? ";" : "").append(cmd[i]).append('=').append(set(cmd[i], cmd[i + 1]));
         }

         modResult = sb.toString();
         slowDirty = true;
         return true;
      }

      return true; // download, goto, act, stash, travel, owners: nothing to do offline
   }

   private static void applyDesired(Object[] d) {
      String[] kv = (String[])d[1];
      StringBuffer sb = new StringBuffer();
      for (int i = 0; i + 1 < kv.length; i += 2) {
         sb.append(sb.length() > 0 ? ";" : "").append(kv[i]).append('=').append(set(kv[i], kv[i + 1]));
      }

      modAck = sb.toString();
      modResult = modAck;
      appliedVer = ((Long)d[0]).longValue();
      modAckNanos = ((Long)d[2]).longValue();
      slowDirty = true;
      urgent = true;
   }

   private static String set(String key, String value) {
      boolean rms = false;
      for (int i = 0; i < RMS_KEYS.length; i++) {
         rms |= RMS_KEYS[i].equals(key);
      }

      long until = System.nanoTime() + (rms ? Long.parseLong(StubMidlet.prop("nro.perf.applyus", "500")) : 20L) * 1000L;
      while (System.nanoTime() < until) {
         // simulated RMS write / setter work
      }

      mods.put(key, value);
      lastResult.put(key, "ok");
      return "ok";
   }

   /** Out-of-band stop: in-session toggles of the action keys off, no RMS, then an ack at once. */
   private static void stop() {
      for (int i = 0; i < ACTION_KEYS.length; i++) {
         if ("1".equals(mods.get(ACTION_KEYS[i]))) {
            mods.put(ACTION_KEYS[i], "0");
         }
      }

      stoppedId = stopId;
      slowDirty = true;
      urgent = true;
   }

   private static void evolve(long now) {
      if (screen.equals("SPLASH") && now - startedAt >= 300L) {
         screen = "SERVER_LIST";
         urgent = true;
      }

      if (!screen.equals("IN_GAME") || now - lastMove < 500L || "1".equals(System.getProperty("nro.perf.still"))) {
         return; // -Dnro.perf.still=1 (the bench sets it while idle): a character standing still, nothing changes
      }

      lastMove = now;
      x = 100 + (int)(now / 500L % 200L);
      if (now / 1000L % 2L == 0L) {
         hp = 500 + (int)(now / 1000L % 500L);
      }

      if (now / 500L % 4L == 0L) {
         kills++;
      }
   }

   private static void common(Hashtable h) {
      h.put("screen", screen);
      h.put("connected", String.valueOf(connected || screen.equals("IN_GAME")));
      h.put("key", String.valueOf(connected));
      h.put("dials", "0");
      h.put("keyMs", "-1");
      h.put("server", screen.equals("IN_GAME") ? SERVER : "");
      h.put("servers", SERVER + "\nGiả lập 2");
      h.put("data", "ready");
      h.put("percent", "100");
      h.put("error", error);
      h.put("seq", String.valueOf(seq));
      h.put("pending", String.valueOf(queue.size()));
      h.put("modResult", modResult);
      h.put("nanos", String.valueOf(System.nanoTime()));
      if (!screen.equals("IN_GAME")) {
         return;
      }

      h.put("char", "Nhân vật giả");
      h.put("map", "Làng giả");
      h.put("mapId", "5");
      h.put("zone", "2");
      h.put("pos", x + ",336");
      h.put("me.name", "Nhân vật giả");
      h.put("me.hp", hp + "/1000");
      h.put("me.mp", "800/1000");
      h.put("me.power", "123456789");
      h.put("me.tn", "1000000");
      h.put("me.gold", "500000000");
      h.put("farm.state", "run");
      h.put("farm.kills", String.valueOf(kills));
      h.put("farm.kph", "2400");
      h.put("captcha", "0");
      h.put("stamina", "1000");
      h.put("gems", "100");
      h.put("tdlt.on", "1");
      h.put("tdlt.stock", "1");
      h.put("bagFree", "20");
      h.put("stat.mydrops", String.valueOf(kills / 3));
      h.put("players", "");
      h.put("bosses", "");
   }

   private static void slowPart(Hashtable h) {
      if (!screen.equals("IN_GAME")) {
         return;
      }

      StringBuffer keys = new StringBuffer();
      Enumeration e = mods.keys();
      while (e.hasMoreElements()) {
         String k = (String)e.nextElement();
         h.put("mod." + k, mods.get(k));
      }

      h.put("modKeys", keys.toString()); // empty: the manager skips its catalog check
      h.put("items", items());
      h.put("maps", "Trái đất|0=Nhà giả;5=Làng giả;7=Đồi giả");
      h.put("skillset", "0|0=Đấm giả;1=Kamejoko giả");
      h.put("mobtypes", "5|1=Quái giả;2=Quái giả 2");
      h.put("bag", "521|5\n13|99");
      h.put("bossicons", "");
      h.put("picks", "");
      for (int i = 0; i < 60; i++) {
         h.put("bench.k" + i, String.valueOf(i));
      }
   }

   private static String items() {
      if (items == null) {
         StringBuffer b = new StringBuffer();
         for (int i = 0; i < 1700; i++) {
            b.append(i > 0 ? "\n" : "").append(i).append("|1|").append(1000 + i).append("|Vật phẩm giả ").append(i);
         }

         items = b.toString();
      }

      return items;
   }

   private static Hashtable buildFast() {
      Hashtable h = new Hashtable();
      common(h);
      h.put("slowVer", String.valueOf(slowVer));
      h.put("modVer", String.valueOf(appliedVer));
      h.put("modAck", modAck);
      h.put("modAckNanos", String.valueOf(modAckNanos));
      h.put("stopId", String.valueOf(stoppedId));
      return h;
   }

   private static Hashtable buildSlow() {
      Hashtable h = new Hashtable();
      slowPart(h);
      return h;
   }

   private static Hashtable full() {
      Hashtable h = new Hashtable();
      common(h);
      slowPart(h);
      return h;
   }
}
