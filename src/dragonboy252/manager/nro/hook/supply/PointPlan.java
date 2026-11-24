package nro.hook.supply;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.core.EventBus;
import nro.hook.core.Values;
import nro.model.Char;
import nro.net.Cmd;
import nro.net.Service;

/**
 * Auto Cộng Chỉ Số of MOD DP 250 (AutoPoint, docs/research/moddp250/03 section 4): a plan of steps
 * "20sd-200hp-120mp-500sd-1def", each a base level to reach (hp, mp = KI, sd = sức đánh, def = giáp), done in order.
 * The first step not reached gets one upPotential(type, n): n is the largest pack of 100, 10 or 1 the potential pays
 * for, cut to what the step still needs (HP and KI go by 20 a point), as DP. While the potential pays for nothing it
 * waits (Tàn sát brings more). DP sends every 100 ms; here the next add also waits for the server's new points
 * (ME_LOAD_POINT) up to REPLY_MS, so a slow reply never sends one too many. Game thread only.
 */
public final class PointPlan {
   public static final String DEFAULT_PLAN = "20sd-200hp-120mp-500sd-1def";
   static final long GAP_MS = 100L;
   static final long REPLY_MS = 1000L;
   public static final String[] KEYS = {"autopoint", "pointplan"};

   private static boolean on;
   private static String plan = DEFAULT_PLAN;
   /** Steps of the plan: {type, level}; type 0 HP, 1 KI, 2 sức đánh, 3 giáp. */
   private static int[][] steps = parse(DEFAULT_PLAN);
   private static long sentAt = -100000L;
   private static int repliesAtSend = -1;
   private static String state = "";

   private PointPlan() {
   }

   /** "20sd-200hp-…" to {type, level} steps; a malformed step is skipped. Pure. */
   static int[][] parse(String text) {
      Vector v = new Vector();
      int from = 0;
      String t = text == null ? "" : text.toLowerCase();
      while (from < t.length()) {
         int dash = t.indexOf('-', from);
         String part = (dash < 0 ? t.substring(from) : t.substring(from, dash)).trim();
         from = dash < 0 ? t.length() : dash + 1;
         int digits = 0;
         while (digits < part.length() && Character.isDigit(part.charAt(digits))) digits++;
         if (digits == 0 || digits > 12) {
            continue;
         }

         String stat = part.substring(digits).trim();
         int type = stat.equals("hp") ? 0 : stat.equals("mp") || stat.equals("ki") ? 1 : stat.equals("sd") ? 2
            : stat.equals("def") ? 3 : -1;
         if (type >= 0) {
            long level = Long.parseLong(part.substring(0, digits));
            v.addElement(new int[] {type, (int)Math.min(Integer.MAX_VALUE, level)});
         }
      }

      int[][] a = new int[v.size()][];
      v.copyInto(a);
      return a;
   }

   /** The index of the first step not reached, -1 when every one is. Pure. @param base HP, KI, sức đánh, giáp gốc */
   static int current(int[][] steps, long[] base) {
      for (int i = 0; i < steps.length; i++) {
         if (base[steps[i][0]] < steps[i][1]) {
            return i;
         }
      }

      return -1;
   }

   /** Points the step still needs: (level - base) / 20 rounded up for HP and KI, the difference otherwise. Pure. */
   static long need(int type, long base, long level) {
      long d = Math.max(0L, level - base);
      return type <= 1 ? (d + 19L) / 20L : d;
   }

   /**
    * The largest pack (100, 10, 1, or 0 for none) the potential pays for, by the game's prices (the stock add of
    * AutoUpPotential): HP/KI cost base + 1000 a point rising 20 a point, sức đánh base × expForOneAdd rising one base,
    * giáp only one at a time. Pure.
    */
   static int pack(int type, long base, long tn, long expForOneAdd) {
      if (type == 3) {
         return tn >= base * 1000L + 50000L ? 1 : 0;
      }

      if (type == 2) {
         long j = expForOneAdd;
         if (tn > 100L * (2L * base + 99L) / 2L * j) return 100;
         if (tn > 10L * (2L * base + 9L) / 2L * j) return 10;
         return tn >= base * j ? 1 : 0;
      }

      long ij = base + 1000L;
      if (tn > 100L * (2L * ij + 1980L) / 2L) return 100;
      if (tn > 10L * (2L * ij + 180L) / 2L) return 10;
      return tn >= ij ? 1 : 0;
   }

   /** What to add now: {type, n}, or null when nothing (plan done or not enough potential). Pure. */
   static int[] next(int[][] steps, long[] base, long tn, long expForOneAdd) {
      int i = current(steps, base);
      if (i < 0) {
         return null;
      }

      int type = steps[i][0];
      int k = pack(type, base[type], tn, expForOneAdd);
      if (k == 0) {
         return null;
      }

      return new int[] {type, (int)Math.min(k, need(type, base[type], steps[i][1]))};
   }

   public static void tick() {
      if (!on) {
         return;
      }

      long now = System.currentTimeMillis();
      int replies = EventBus.count(Cmd.ME_LOAD_POINT);
      if (now - sentAt < GAP_MS || replies == repliesAtSend && now - sentAt < REPLY_MS) {
         return;
      }

      Char me = Char.myCharz();
      long[] base = {me.cHPGoc, me.cMPGoc, me.cDamGoc, me.cDefGoc};
      if (steps.length == 0) {
         state = "need:danh sách chỉ số cần cộng đang trống";
         return;
      }

      int i = current(steps, base);
      int[] add = next(steps, base, me.cTiemNang, me.expForOneAdd);
      if (add == null) {
         state = i < 0 ? "xong" : "wait:chờ tiềm năng";
         return;
      }

      Service.gI().upPotential(add[0], add[1]);
      sentAt = now;
      repliesAtSend = replies;
      state = "bước " + (i + 1) + "/" + steps.length;
   }

   public static String get(String key) {
      return key.equals("autopoint") ? Values.bool(on) : plan;
   }

   public static String set(String key, String value) {
      if (key.equals("autopoint")) {
         on = Values.on(value);
      } else {
         plan = value == null ? "" : value.trim();
         steps = parse(plan);
      }

      return "ok";
   }

   public static void report(Hashtable h) {
      if (on) {
         h.put("buff.autopoint", state);
      }
   }
}
