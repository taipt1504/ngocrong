package nro.hook.combat;

import java.util.Random;

import nro.Char;
import nro.HeroMod;
import nro.Service;

/**
 * Revive with gems for the Control Manager (features/combat-boss.md F44), replacing the mod's loop that sends a
 * revive every ~0.8 s while dead: one request per death after a human-like 1.5-2.5 s, only with at least 2 gems
 * (private-server rule), at most `max` per session, counted for the manager. Game thread only.
 */
public final class Reviver {
   private static final long WAIT_ALIVE_MS = 10000L;
   private static final Random RANDOM = new Random();

   public static boolean enabled;
   public static int max = 3;
   public static int used;
   private static long deadSince = -1L;
   private static long sentAt = -1L;
   private static String state = "";

   private Reviver() {
   }

   public static void setEnabled(boolean on) {
      enabled = on;
      HeroMod.autoRevive = false; // only one reviver
      if (on) {
         state = "";
      }
   }

   public static String state() {
      return enabled ? state : "";
   }

   public static void tick() {
      if (!enabled) {
         return;
      }

      long now = System.currentTimeMillis();
      if (!HeroMod.isMeDead()) {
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
}
