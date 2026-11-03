package nro.hook.core;

import nro.mod.FarmStats;
import nro.model.Char;

/**
 * The master's potential gained since the gains started, for view5's "TN Sư phụ" and its rate (FEATURES.md 2.8):
 * counted every frame in game whether view5 is shown or not (one subtraction), shown by ModStrip when it is. The gains
 * start at the first frame in game with the character loaded (FarmStats.reset, which the SM and gold lines share, so
 * every rate has one start) and start over at each FarmStats.reset. Points spent (cộng điểm) lower TN and are no gain.
 * Out of the game the last look is dropped, so a relogin or another character books no jump. Game thread only.
 */
public final class TnGain {
   private static long since = -2L;
   private static long gained;
   /** TN at the last look, -1 none (out of the game, or not started). */
   private static long last = -1L;

   private TnGain() {
   }

   /** Each frame in game (ManagerHook.tick). */
   public static void tick() {
      if (FarmStats.startTime <= 0L) {
         FarmStats.reset(); // sets nothing while the character is not loaded (power 0)
      }

      count(FarmStats.startTime, Char.myCharz().cTiemNang);
   }

   /** One look at TN under the gains that started at start (FarmStats.startTime, ≤ 0 not started). */
   static void count(long start, long tn) {
      if (start <= 0L) {
         return;
      }

      if (since != start) {
         since = start;
         gained = 0L;
         last = tn;
      }

      gained += gain(last, tn);
      last = tn;
   }

   /** Out of the game (server list, login, character choice): the next look starts the sample again. */
   public static void offline() {
      last = -1L;
   }

   /** The potential gained since FarmStats.startTime. */
   public static long gained() {
      return gained;
   }

   /** The potential gained between two looks: a drop is points spent, not a gain; no look before, no gain. Pure. */
   static long gain(long before, long now) {
      return before >= 0L && now > before ? now - before : 0L;
   }
}
