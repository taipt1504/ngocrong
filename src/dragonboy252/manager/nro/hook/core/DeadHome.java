package nro.hook.core;

import nro.mod.TaiptMod;
import nro.net.Service;

/**
 * Dead: the dead menu's free "Về nhà" (-15, Service.returnTownFromDead; never the gem revive) for every mod feature,
 * one sender instead of Go back's and the event hunter's own. While a feature that drives the character is on (Go
 * back gb 1/2, Tàn sát, the event hunter, akb, Đi săn boss), FIRST_MS into the death (HUNTER_FIRST_MS with the event
 * hunter: an event map may revive us itself), then every RETRY_MS while still dead. Dead is TaiptMod.isMeDead (HP 0
 * or statusMe 14): the stock menu takes statusMe 5 too (Panel), and run S1 sat in 5 the whole death, where Go back's
 * statusMe 14 gate never sent. A -15 that the server does not answer is Link's (the session is gone). Game thread only.
 */
public final class DeadHome {
   /** The death flight (statusMe 5) is about over: the stock dead menu would be up. */
   static final long FIRST_MS = 2000L;
   static final long HUNTER_FIRST_MS = 45000L;
   static final long RETRY_MS = 20000L;

   private static long deadSince = -1L;
   private static long askedAt;
   private static int asks;

   private DeadHome() {
   }

   /**
    * Whether to send -15 now. Pure.
    * @param active    a feature that drives the character is on
    * @param hunter    the event hunter is on
    * @param deadFor   ms since the death was seen
    * @param sinceAsked ms since the last -15 of this death
    * @param asked     -15 sent this death
    */
   static boolean ask(boolean active, boolean hunter, long deadFor, long sinceAsked, int asked) {
      return active && deadFor >= (hunter ? HUNTER_FIRST_MS : FIRST_MS) && (asked == 0 || sinceAsked >= RETRY_MS);
   }

   static boolean active() {
      return GoBackTask.mode() != 0 || nro.hook.farm.FarmEngine.running() || nro.hook.farm.EventHunter.running()
         || nro.hook.combat.BossAttack.enabled || nro.hook.farm.BossHunt.hunting();
   }

   public static void tick() {
      if (!TaiptMod.isMeDead()) {
         deadSince = -1L;
         asks = 0;
         return;
      }

      long now = System.currentTimeMillis();
      if (deadSince < 0L) {
         deadSince = now;
      }

      if (ask(active(), nro.hook.farm.EventHunter.running(), now - deadSince, now - askedAt, asks)) {
         Service.gI().returnTownFromDead();
         askedAt = now;
         asks++;
         System.out.println("[deadhome] " + now + " dead " + (now - deadSince) / 1000L + " s: Về nhà (-15) #" + asks);
      }
   }

   /** Logged out: the next login counts its own death. */
   public static void offline() {
      deadSince = -1L;
      asks = 0;
   }

   /** -15 sent this death (0 alive). */
   public static int asks() {
      return asks;
   }

   /** Ms since the last -15 of this death. */
   static long sinceAsked(long now) {
      return now - askedAt;
   }
}
