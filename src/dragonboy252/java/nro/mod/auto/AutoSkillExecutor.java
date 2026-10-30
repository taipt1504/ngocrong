package nro.mod.auto;

import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Mob;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;

public class AutoSkillExecutor {
   public static int restoreAfterTtnlDelay = 3000;
   public static long delayStartTime;
   public static boolean isDelaying;
   public static int delayMs;
   public static Skill skillToRestoreAfterTtnl;
   public static boolean isAutoTtnl;
   public static long restoreAfterTtnlTime;

   public static Skill getSkillByTemplateId(int templateId) {
      for (int i = 0; i < Char.myCharz().vSkill.size(); i++) {
         Skill skill = (Skill)Char.myCharz().vSkill.elementAt(i);
         if (skill != null && skill.template.id == templateId) {
            return (Skill)Char.myCharz().vSkill.elementAt(i);
         }
      }

      return null;
   }

   public static void startDelay(int ms) {
      isDelaying = true;
      delayStartTime = System.currentTimeMillis();
      delayMs = ms;
   }

   public static int getCooldownRemaining(Skill skill) {
      return (int)(skill.coolDown - System.currentTimeMillis() + skill.lastTimeUseThisSkill);
   }

   public static boolean hasEnoughMana(Skill skill) {
      if (skill.template.manaUseType == 2) {
         return true;
      } else {
         return skill.template.manaUseType != 1 ? Char.myCharz().cMP >= skill.manaUse : Char.myCharz().cMP >= skill.manaUse * Char.myCharz().cMPFull / 100L;
      }
   }

   public static void useBuffSkill(Skill skill) {
      if (Char.myCharz().myskill != skill) {
         GameScr.gI().selectSkill(skill, true);
         GameScr.gI().selectSkill(skill, true);
      } else {
         GameScr.gI().selectSkill(skill, true);
      }
   }

   public static boolean isDelayRunning() {
      boolean flag = isDelaying && System.currentTimeMillis() - delayStartTime >= delayMs;
      if (flag) {
         isDelaying = false;
      }

      return isDelaying;
   }

   public static void restoreSkillAfterTtnlIfDue() {
      if (skillToRestoreAfterTtnl != null && System.currentTimeMillis() >= restoreAfterTtnlTime) {
         GameScr.gI().selectSkill(skillToRestoreAfterTtnl, true);
         skillToRestoreAfterTtnl = null;
      }
   }

   public static void updateAutoTtnl() {
      try {
         restoreSkillAfterTtnlIfDue();
         if (!isAutoTtnl || isDelayRunning() || TaiptMod.isMeDead() || TileMap.mapID == Char.myCharz().cgender + 21) {
            return;
         }

         for (int i = 0; i < GameScr.onScreenSkill.length; i++) {
            Skill skill = GameScr.onScreenSkill[i];
            if (skill != null && skill.template.id == 8) {
               boolean flag = false;
               if (TaiptMod.ttnlMode != 0 || getCooldownRemaining(skill) > 0 && skill.lastTimeUseThisSkill != 0L) {
                  if (TaiptMod.ttnlMode == 1
                     && (
                        Char.myCharz().cHP <= Char.myCharz().cHPFull * TaiptMod.ttnlHpMpPercent / 100L
                           || Char.myCharz().cMP <= Char.myCharz().cMPFull * TaiptMod.ttnlHpMpPercent / 100L
                     )
                     && (getCooldownRemaining(skill) <= 0 || skill.lastTimeUseThisSkill == 0L)) {
                     flag = true;
                  }
               } else {
                  flag = true;
               }

               if (flag) {
                  Skill skill1 = Char.myCharz().myskill;
                  useBuffSkill(skill);
                  if (TaiptMod.ttnlMode == 0) {
                     skill.lastTimeUseThisSkill = System.currentTimeMillis();
                  } else {
                     startDelay(1000);
                  }

                  if (skill1 != null && skill1 != skill) {
                     skillToRestoreAfterTtnl = skill1;
                     restoreAfterTtnlTime = System.currentTimeMillis() + restoreAfterTtnlDelay;
                  }

                  return;
               }
            }
         }
      } catch (Exception exception) {
      }
   }
}
