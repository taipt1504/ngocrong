package nro.hook.core;

import nro.mod.TaiptMod;
import nro.net.Service;

/**
 * Dead: the dead menu's free "Về nhà" (-15, Service.returnTownFromDead; the gem revive only with hoisinh, below) for every mod feature,
 * one sender instead of Go back's and the event hunter's own. While a feature that drives the character is on (Go
 * back gb 1/2, Tàn sát, the event hunter, akb, Đi săn boss), FIRST_MS into the death (HUNTER_FIRST_MS with the event
 * hunter: an event map may revive us itself), then every RETRY_MS while still dead. Dead is TaiptMod.isMeDead (HP 0
 * or statusMe 14): the stock menu takes statusMe 5 too (Panel), and run S1 sat in 5 the whole death, where Go back's
 * statusMe 14 gate never sent. A -15 that the server does not answer is Link's (the session is gone).
 * Tự hồi sinh bằng ngọc (hoisinh, user 2026-11-06): with it on, a death while a feature drives the character or the
 * stock TDLT auto-play runs is answered with the dead menu's "Hồi sinh ngay (1 ngọc)" (ME_LIVE, Service.wakeUpFromDead)
 * when the character has a gem, so the training goes on where it died. At most REVIVE_TRIES per death, REVIVE_RETRY_MS
 * apart; a death the server does not revive, no gem, or more than REVIVE_MAX revives in REVIVE_WINDOW_MS (a map that
 * kills faster than it pays) falls back to the free Về nhà above. Game thread only.
 */
public final class DeadHome {
   /** The death flight (statusMe 5) is about over: the stock dead menu would be up. */
   static final long FIRST_MS = 2000L;
   static final long HUNTER_FIRST_MS = 45000L;
   static final long RETRY_MS = 20000L;
   static final int REVIVE_TRIES = 2;
   static final long REVIVE_RETRY_MS = 5000L;
   static final int REVIVE_MAX = 10;
   static final long REVIVE_WINDOW_MS = 600000L;
   public static final String[] KEYS = {"hoisinh"};

   static boolean revive;
   private static int revives;
   private static long revivedAt;
   /** When the last REVIVE_MAX revives were sent, oldest overwritten first. */
   private static final long[] reviveTimes = new long[REVIVE_MAX];
   private static int reviveCount;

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

   /**
    * Whether to send the gem revive now. Pure.
    * @param on       hoisinh on
    * @param training a feature drives the character, or the stock TDLT auto-play runs
    * @param gems     gems and bound gems
    * @param recent   revives sent in the last REVIVE_WINDOW_MS
    */
   static boolean reviveNow(boolean on, boolean training, int gems, long deadFor, long sinceRevive, int tried,
      int recent) {
      return on && training && gems >= 1 && recent < REVIVE_MAX && tried < REVIVE_TRIES && deadFor >= FIRST_MS
         && (tried == 0 || sinceRevive >= REVIVE_RETRY_MS);
   }

   /** Whether the revive still has this death: the free Về nhà waits for it. Pure. */
   static boolean reviveHolds(boolean on, boolean training, int gems, long sinceRevive, int tried, int recent) {
      return on && training && gems >= 1 && (tried < REVIVE_TRIES && recent < REVIVE_MAX
         || tried > 0 && sinceRevive < REVIVE_RETRY_MS);
   }

   /** Revives sent in the window ending now. Pure. */
   static int recent(long[] times, long now) {
      int n = 0;
      for (int i = 0; i < times.length; i++) {
         if (times[i] > 0L && now - times[i] < REVIVE_WINDOW_MS) n++;
      }

      return n;
   }

   public static String get(String key) {
      return nro.hook.core.Values.bool(revive);
   }

   public static String set(String key, String value) {
      revive = nro.hook.core.Values.on(value);
      return "ok";
   }

   static boolean active() {
      return GoBackTask.mode() != 0 || nro.hook.farm.FarmEngine.running() || nro.hook.farm.EventHunter.running()
         || nro.hook.combat.BossAttack.enabled || nro.hook.farm.BossHunt.hunting();
   }

   public static void tick() {
      if (!TaiptMod.isMeDead()) {
         deadSince = -1L;
         asks = 0;
         revives = 0;
         return;
      }

      long now = System.currentTimeMillis();
      if (deadSince < 0L) {
         deadSince = now;
      }

      nro.model.Char me = nro.model.Char.myCharz();
      int gems = me.luong + me.luongKhoa;
      if (revives > 0) traceAsk(now);
      boolean training = active() || nro.screen.GameScr.canAutoPlay;
      int recent = recent(reviveTimes, now);
      if (reviveNow(revive, training, gems, now - deadSince, now - revivedAt, revives, recent)) {
         Service.gI().wakeUpFromDead();
         revivedAt = now;
         revives++;
         reviveTimes[reviveCount++ % REVIVE_MAX] = now;
         System.out.println("[deadhome] " + now + " dead " + (now - deadSince) / 1000L + " s: Hồi sinh (1 ngọc) #" + revives
            + ", ngọc " + gems);
         return;
      }

      if (reviveHolds(revive, training, gems, now - revivedAt, revives, recent)) {
         return;
      }

      if (ask(active(), nro.hook.farm.EventHunter.running(), now - deadSince, now - askedAt, asks)) {
         Service.gI().returnTownFromDead();
         askedAt = now;
         asks++;
         System.out.println("[deadhome] " + now + " dead " + (now - deadSince) / 1000L + " s: Về nhà (-15) #" + asks);
      }
   }

   private static String askSeen = "";

   /** What the game shows after our revive (a menu or a dialog the server opened), once each: the answer it waits for. */
   private static void traceAsk(long now) {
      StringBuffer b = new StringBuffer();
      nro.ui.Menu m = nro.GameCanvas.menu;
      if (m != null && m.showMenu && m.menuItems != null) {
         for (int i = 0; i < m.menuItems.size(); i++) {
            nro.ui.Command c = (nro.ui.Command)m.menuItems.elementAt(i);
            b.append(" | ").append(c.caption);
         }
      }

      if (nro.GameCanvas.currentDialog != null) {
         b.append(" dialog ").append(nro.GameCanvas.currentDialog.getClass().getName());
         nro.ui.MsgDlg d = nro.GameCanvas.msgdlg;
         if (d != null && d == nro.GameCanvas.currentDialog && d.info != null) {
            for (int i = 0; i < d.info.length; i++) b.append(' ').append(d.info[i]);
         }
      }

      String t = b.toString().replace('\n', ' ');
      if (!t.equals(askSeen)) {
         askSeen = t;
         if (t.length() > 0) System.out.println("[deadhome] " + now + " after revive the game shows:" + t);
      }
   }

   /** Logged out: the next login counts its own death. */
   public static void offline() {
      deadSince = -1L;
      asks = 0;
      revives = 0;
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
