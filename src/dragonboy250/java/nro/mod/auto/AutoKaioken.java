package nro.mod.auto;

import nro.map.MovePoint;
import nro.mod.TaiptMod;
import nro.mod.xmap.AutoMove;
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
      if (!AutoPick.isPicking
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
            if (System.currentTimeMillis() - lastJumpTime >= 1000L) {
               if (Math.abs(Char.myCharz().cy - Char.myCharz().ySd) > 20) {
                  Char c0 = Char.myCharz();
                  c0.cy += 40;
                  Service.gI().charMove();
                  lastJumpTime = System.currentTimeMillis();
               } else {
                  Char c1 = Char.myCharz();
                  c1.cy -= 40;
                  Service.gI().charMove();
                  lastJumpTime = System.currentTimeMillis();
               }
            }
         } else {
            Mob mob = findNearestMob();
            if (mob != null && mob.x > 50 && mob.y > 50) {
               if (TaiptMod.kaiokenMoveType == 0) {
                  Char.myCharz().currentMovePoint = new MovePoint(mob.x + Res.random(-5, 5), mob.y);
               } else if (TaiptMod.kaiokenMoveType == 1) {
                  TaiptMod.teleportTo(mob.x, mob.y);
               } else if (TaiptMod.kaiokenMoveType == 2) {
                  AutoMove.moveToMob(mob);
               }
            }
         }
      }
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
