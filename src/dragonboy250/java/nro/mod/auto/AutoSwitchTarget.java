package nro.mod.auto;

import java.util.Vector;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.screen.GameScr;

public class AutoSwitchTarget {
   public static Vector targets = new Vector();
   public static int targetCount = 0;
   public static long attackDelay;
   public static int targetIndex;
   public static boolean enabled;
   public static long lastAttackTime;

   public static void toggleTarget(Char target) {
      if (target != null) {
         int i = target.charID;
         int j = -1;

         for (int k = 0; k < targets.size(); k++) {
            if (((Char)targets.elementAt(k)).charID == i) {
               j = k;
               break;
            }
         }

         if (j == -1) {
            targets.addElement(target);
            GameScr.info1.addInfo("Đã thêm " + target.cName + " vào danh sách đánh chuyển mục tiêu", 0);
            targetCount++;
         } else {
            targets.removeElementAt(j);
            GameScr.info1.addInfo("Đã xóa " + target.cName + " khỏi danh sách đánh chuyển mục tiêu", 0);
            targetCount--;
         }
      }
   }

   public static void update() {
      if (enabled
         && !TaiptMod.isMeDead()
         && Char.myCharz().myskill.template.type != 3
         && Char.myCharz().myskill.template.id != 10
         && Char.myCharz().myskill.template.id != 11
         && !Char.myCharz().myskill.paintCanNotUseSkill) {
         if (targetCount == 0) {
            GameScr.info1.addInfo("Danh sách chuyển mục tiêu trống!", 0);
            enabled = false;
         } else {
            if (TaiptMod.switchTargetMode == 0) {
               attackDelay = AutoSkillExecutor.getCooldownRemaining(Char.myCharz().myskill);
            } else {
               attackDelay = TaiptMod.switchTargetDelay;
            }

            if (targetIndex >= targetCount) {
               targetIndex = 0;
            }

            if (System.currentTimeMillis() - lastAttackTime >= attackDelay) {
               lastAttackTime = System.currentTimeMillis();
               Char.myCharz().charFocus = GameScr.findCharInMap(((Char)targets.elementAt(targetIndex)).charID);
               targetIndex++;
               if (targetIndex >= targetCount) {
                  targetIndex = 0;
               }

               if (Char.myCharz().charFocus != null
                  && Char.myCharz().isMeCanAttackOtherPlayer(Char.myCharz().charFocus)
                  && Math.abs(Char.myCharz().charFocus.cx - Char.myCharz().cx) < Char.myCharz().myskill.dx * 1.5) {
                  Char.myCharz().myskill.lastTimeUseThisSkill = System.currentTimeMillis();
                  AutoAttack.attackCharFocus();
               }
            }
         }
      }
   }
}
