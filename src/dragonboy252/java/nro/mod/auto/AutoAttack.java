package nro.mod.auto;

import nro.hook.farm.EventHunter;
import nro.hook.farm.FarmEngine;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;

/**
 * "Boss cần auto đánh" (akb), run from ModControl.tick (docs/control-manager/FEATURES.md X2, P0.3): attacks the
 * nearest listed boss that is alive. Without TDLT the stock sticky fire on charFocus (the double tap) walks into reach
 * and fires at the stock pace. With TDLT, as Tàn sát: one jump onto the boss (one charMove, FarmEngine.teleportToward)
 * and the stock attack packet with one target, never sooner than Tàn sát's gate (FarmEngine.attackDue, E3). Stands back
 * while Tàn sát or Săn boss sự kiện runs: they pick their own targets.
 */
public class AutoAttack {
   public static boolean autoAttackBoss;
   /** The stock sticky fire is armed again at most this often (EventHunter.ARM_MS). */
   private static final long ARM_MS = 1000L;
   /** After the server pulled us back (FarmEngine.ST_RESET), no teleport for this long (E9). */
   private static final long RESET_BACKOFF_MS = 2000L;
   private static Char target;
   private static long armAt;
   private static long lastSend;
   private static long resetAt;

   /** Tàn sát and Săn boss sự kiện choose and fire on their own: akb (and its focus by name) stands back. */
   public static boolean standsAside() {
      return FarmEngine.running() || EventHunter.running();
   }

   public static void updateAttackBoss() {
      try {
         if (!autoAttackBoss || standsAside() || TaiptMod.isMeDead()) {
            return;
         }

         Char c0 = Char.myCharz();
         MyVector myvector = GameScr.vCharInMap;
         Char c1 = null;
         double d0 = Double.MAX_VALUE;

         for (int i = 0; myvector != null && i < myvector.size(); i++) {
            Char c2 = (Char)myvector.elementAt(i);
            if (c2 != null && c2.cName != null && BossInfo.isBossChar(c2) && c2.cHP > 0L && c0.isMeCanAttackOtherPlayer(c2)) {
               boolean flag = false;
               if (TaiptMod.attackBossMode == 0) {
                  flag = true;
               } else if (BossInfo.isWatchedBoss(c2.cName) && c2.cHP <= TaiptMod.bossHpLimit) {
                  flag = true;
               }

               if (flag) {
                  double d1 = (double)c0.cx - c2.cx;
                  double d2 = (double)c0.cy - c2.cy;
                  double d3 = Math.sqrt(d1 * d1 + d2 * d2);
                  if (d3 < d0) {
                     d0 = d3;
                     c1 = c2;
                  }
               }
            }
         }

         if (c1 == null) {
            // dead or gone: never a packet at it, and the stock fire lets it go too
            if (target != null && c0.charFocus == target) {
               c0.charFocus = null;
               GameScr.gI().auto = 0;
            }

            target = null;
            return;
         }

         if (c1 != target) {
            target = c1;
            armAt = 0L;
         }

         if (c0.charFocus != c1) {
            KeepTarget.clearMyFocus();
            c0.charFocus = c1;
         }

         long now = System.currentTimeMillis();
         if (FarmEngine.teleporting()) {
            quickHit(c0, c1, now);
         } else if (GameScr.gI().auto <= 0 && c0.currentMovePoint == null && now - armAt >= ARM_MS) {
            GameScr.gI().doDoubleClickToObj(c1); // stock sticky fire: walks into reach, fires at the skill's pace
            armAt = now;
         }
      } catch (Exception exception) {
         GameScr.info1.addInfo("Lỗi: " + exception.getMessage(), 0);
      }
   }

   /**
    * Under TDLT: out of reach, one jump onto the ground under the boss, whatever the distance, only in a slot the
    * attack may go out in (so at most one charMove per attack); then the stock attack packet with the boss as its one
    * target.
    */
   private static void quickHit(Char me, Char c, long now) {
      Skill s = me.myskill;
      if (s == null || Char.isLoadingMap || s.template.type == 3 || s.template.id == 10 || s.template.id == 11 || s.paintCanNotUseSkill) {
         return;
      }

      GameScr.gI().auto = 0; // the stock auto-fire would cast at it too
      me.currentMovePoint = null;
      if (me.statusMe == FarmEngine.ST_RESET) {
         resetAt = now; // the server refused a teleport and pulls us back: wait it out
         return;
      }

      if (!FarmEngine.attackDue(now, s.lastTimeUseThisSkill, s.coolDown, lastSend)) {
         return;
      }

      if (!inReach(me, c, s)) {
         int gy = FarmEngine.ground(c.cx, c.cy, Math.max(24, s.dy));
         if (gy < 0 || !FarmEngine.teleportDue(now) || now - resetAt < RESET_BACKOFF_MS) {
            return;
         }

         FarmEngine.teleportToward(me, c.cx, gy, now);
         if (!inReach(me, c, s)) {
            return; // landed off its reach (teleportTo put us on a step top): the next slot
         }
      }

      s.lastTimeUseThisSkill = now; // what the stock cast stamps
      MyVector v = new MyVector("vChar");
      v.addElement(c);
      Service.gI().sendPlayerAttack(new MyVector("vMob"), v, 2); // the stock packet for a char focus
      lastSend = now;
   }

   /** The stock fire's reach (EventHunter.inReach): dx - 20 px across, the skill's dy up and down. */
   private static boolean inReach(Char me, Char c, Skill s) {
      return Math.abs(me.cx - c.cx) <= Math.max(24, s.dx - 20) && Math.abs(me.cy - c.cy) <= Math.max(24, s.dy);
   }
}
