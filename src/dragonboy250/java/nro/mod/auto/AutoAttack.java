package nro.mod.auto;

import nro.GameCanvas;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;

public class AutoAttack {
   public static long[] lastSkillUseTimes = new long[10];
   public static long lastBossTeleportTime;
   public static boolean autoAttackBoss;
   public static boolean autoAttack;

   public static void updateAutoAttack() {
      try {
         if (!autoAttack
            || Char.isLoadingMap
            || TaiptMod.isMeDead()
            || Char.myCharz().myskill.template.type == 3
            || Char.myCharz().myskill.template.id == 10
            || Char.myCharz().myskill.template.id == 11
            || Char.myCharz().myskill.paintCanNotUseSkill) {
            return;
         }

         int i = getCurrentSkillSlot();
         if (i >= 0 && i < lastSkillUseTimes.length && System.currentTimeMillis() - lastSkillUseTimes[i] > getSkillDelay(Char.myCharz().myskill)) {
            if (GameScr.isMeCanAttackMob(Char.myCharz().mobFocus) && Res.abs(Char.myCharz().mobFocus.x - Char.myCharz().cx) < Char.myCharz().myskill.dx * 1.5) {
               Char.myCharz().myskill.lastTimeUseThisSkill = System.currentTimeMillis();
               attackMobFocus();
               lastSkillUseTimes[i] = System.currentTimeMillis();
               return;
            }

            if (Char.myCharz().charFocus != null
               && Char.myCharz().isMeCanAttackOtherPlayer(Char.myCharz().charFocus)
               && Res.abs(Char.myCharz().charFocus.cx - Char.myCharz().cx) < Char.myCharz().myskill.dx * 1.5) {
               Char.myCharz().myskill.lastTimeUseThisSkill = System.currentTimeMillis();
               attackCharFocus();
               lastSkillUseTimes[i] = System.currentTimeMillis();
            }
         }
      } catch (Exception exception) {
      }
   }

   public static int getCurrentSkillSlot() {
      Skill[] askill = GameCanvas.isTouch ? GameScr.onScreenSkill : GameScr.keySkill;
      if (askill != null && askill.length != 0) {
         for (int i = 0; i < askill.length; i++) {
            if (askill[i] != null && askill[i] == Char.myCharz().myskill) {
               return i;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static void updateAttackBoss() {
      try {
         if (!autoAttackBoss || TaiptMod.isMeDead()) {
            return;
         }

         Char c0 = Char.myCharz();
         MyVector myvector = GameScr.vCharInMap;
         if (myvector == null || myvector.isEmpty()) {
            return;
         }

         Char c1 = null;
         double d0 = Double.MAX_VALUE;

         for (int i = 0; i < myvector.size(); i++) {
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

         if (c1 != null) {
            KeepTarget.clearMyFocus();
            c0.charFocus = c1;
            int j = Math.abs(c0.cx - c1.cx);
            int k = Math.abs(c0.cy - c1.cy);
            if (j <= 40 && k <= 40) {
               tryAttackCharFocus();
            } else {
               long l = System.currentTimeMillis();
               if (l - lastBossTeleportTime >= 500L) {
                  lastBossTeleportTime = l;
                  TaiptMod.teleportTo(c1.cx, c1.cy);
               }
            }
         }
      } catch (Exception exception) {
         GameScr.info1.addInfo("Lỗi: " + exception.getMessage(), 0);
      }
   }

   public static long getSkillDelay(Skill skill) {
      if (skill.template.id != 29 && skill.template.id != 22 && skill.template.id != 7 && skill.template.id != 18 && skill.template.id != 23) {
         long i = (long)(skill.coolDown * 1.2);
         return i < 406L ? 406L : i;
      } else {
         return skill.coolDown + 500L;
      }
   }

   public static void attackMobFocus() {
      try {
         MyVector myvector = new MyVector("vMob");
         myvector.addElement(Char.myCharz().mobFocus);
         Service.gI().sendPlayerAttack(myvector, new MyVector(""), 1);
      } catch (Exception exception) {
      }
   }

   public static void attackCharFocus() {
      try {
         MyVector myvector = new MyVector("vChar");
         myvector.addElement(Char.myCharz().charFocus);
         Service.gI().sendPlayerAttack(new MyVector(""), myvector, 2);
      } catch (Exception exception) {
      }
   }

   public static void tryAttackCharFocus() {
      if (!Char.isLoadingMap
         && Char.myCharz().myskill.template.type != 3
         && Char.myCharz().myskill.template.id != 10
         && Char.myCharz().myskill.template.id != 11
         && !Char.myCharz().myskill.paintCanNotUseSkill) {
         int i = getCurrentSkillSlot();
         if (i >= 0
            && i < lastSkillUseTimes.length
            && System.currentTimeMillis() - lastSkillUseTimes[i] > getSkillDelay(Char.myCharz().myskill)
            && Char.myCharz().charFocus != null
            && Char.myCharz().isMeCanAttackOtherPlayer(Char.myCharz().charFocus)
            && Res.abs(Char.myCharz().charFocus.cx - Char.myCharz().cx) < Char.myCharz().myskill.dx * 1.5) {
            Char.myCharz().myskill.lastTimeUseThisSkill = System.currentTimeMillis();
            attackCharFocus();
            lastSkillUseTimes[i] = System.currentTimeMillis();
         }
      }
   }
}
