package nro.mod.auto;

import nro.map.MovePoint;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Mob;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;

public class AutoKaioken {
   /** Mob template ids for "Quái chỉ định" (kaiokenTargetMode 1), set by the Control Manager. */
   public static int[] targetTemplates = new int[0];
   public static boolean autoKaioken;
   public static long lastJumpTime;

   public static void update() {
      if (!nro.hook.core.PickCore.busy()
         && !GameScr.isAutoPlaySuspended
         && Char.myCharz().statusMe != 14
         && Char.myCharz().cHP > 0L
         && !Char.myCharz().isCharge
         && !Char.myCharz().isFlyAndCharge
         && !Char.myCharz().isUseChargeSkill()) {
         if (Char.myPetz().petStatus != 1) {
            Service.gI().petStatus((byte)1);
         }

         if (TaiptMod.kaiokenMode == 0) {
            // the bounce is the stock jump (GameScr: up held while standing), not a charMove of ours: the stock
            // flight sends the move packets as it rises and lands
            Char c0 = Char.myCharz();
            if (bounceDue(System.currentTimeMillis(), lastJumpTime, c0.statusMe, c0.isLockMove)) {
               c0.cvy = -10;
               c0.cvx = 0;
               c0.statusMe = 3;
               c0.cp1 = 0;
               lastJumpTime = System.currentTimeMillis();
            }
         } else {
            Mob mob = findNearestMob();
            if (mob != null && mob.x > 50 && mob.y > 50) {
               Char.myCharz().currentMovePoint = new MovePoint(mob.x + Res.random(-5, 5), mob.y); // the stock walk
            }
         }
      }
   }

   /** Up đệ Kaioken: the next bounce is due 1 s after the last, standing (statusMe 1) and free to move. Pure. */
   public static boolean bounceDue(long now, long lastJump, int statusMe, boolean lockMove) {
      return now - lastJump >= 1000L && statusMe == 1 && !lockMove;
   }

   public static Mob findNearestMob() {
      Mob mob = null;
      int i = 9999;

      for (int j = 0; j < GameScr.vMob.size(); j++) {
         Mob mob1 = (Mob)GameScr.vMob.elementAt(j);
         if (mob1.status != 0
            && mob1.status != 1
            && mob1.hp > 0L
            && !mob1.isMobMe
            && !mob1.checkIsBoss()
            && (TaiptMod.kaiokenTargetMode == 0 || TaiptMod.kaiokenTargetMode == 1 && isTarget(mob1.templateId))) {
            int k = Res.distance(mob1.x, mob1.y, Char.myCharz().cx, Char.myCharz().cy);
            if (i > k) {
               i = k;
               mob = mob1;
            }
         }
      }

      return mob;
   }

   private static boolean isTarget(int templateId) {
      for (int i = 0; i < targetTemplates.length; i++) {
         if (targetTemplates[i] == templateId) {
            return true;
         }
      }

      return false;
   }
}
