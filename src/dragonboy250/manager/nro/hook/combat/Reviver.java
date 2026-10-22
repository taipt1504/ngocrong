package nro.hook.combat;

import java.util.Hashtable;
import java.util.Random;

import nro.hook.core.Values;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.net.Service;

/**
 * Revive with gems for the Control Manager (features/combat-boss.md F44), replacing the mod's loop that sends a
 * revive every ~0.8 s while dead: one request per death after a human-like 1.5-2.5 s, only with at least 2 gems
 * (private-server rule), at most `max` per session, counted for the manager. Game thread only.
 */
public final class Reviver {
   private static final long WAIT_ALIVE_MS = 10000L;
   private static final Random RANDOM = new Random();

   private static boolean enabled;
   private static int max = 3;
   private static int used;
   private static long deadSince = -1L;
   private static long sentAt = -1L;
   private static String state = "";

   private Reviver() {
   }

   private static void setEnabled(boolean on) {
      enabled = on;
      TaiptMod.autoRevive = false; // only one reviver
      if (on) {
         state = "";
      }
   }

   private static String state() {
      return enabled ? state : "";
   }

   public static void tick() {
      if (!enabled) {
         return;
      }

      long now = System.currentTimeMillis();
      if (!TaiptMod.isMeDead()) {
         deadSince = -1L;
         sentAt = -1L;
         if (!state.startsWith("need:")) {
            state = "";
         }

         return;
      }

      if (deadSince < 0L) {
         deadSince = now + 1500L + RANDOM.nextInt(1000);
      }

      if (now < deadSince || sentAt >= 0L && now - sentAt < WAIT_ALIVE_MS) {
         return;
      }

      if (used >= max) {
         state = "need:đã hồi sinh " + used + "/" + max + " lần trong phiên";
         return;
      }

      if (Char.myCharz().checkLuong() < 2) {
         state = "need:cần ≥ 2 ngọc";
         return;
      }

      Service.gI().wakeUpFromDead();
      sentAt = now;
      used++;
      state = "revive:" + used;
   }

   public static final String[] KEYS = {"ahsmax", "ahs"};

   public static String get(String key) {
      return key.equals("ahs") ? Values.bool(enabled) : String.valueOf(max);
   }

   public static String set(String key, String value) {
      if (key.equals("ahs")) {
         setEnabled(Values.on(value));
      } else {
         max = Math.max(0, Integer.parseInt(value));
      }

      return "ok";
   }

   public static void report(Hashtable h) {
      if (enabled) {
         h.put("spend.ahs", String.valueOf(used));
         h.put("buff.ahs", state());
      }
   }
}
