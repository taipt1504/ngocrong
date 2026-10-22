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
   public static int restoreSkillDelay = 3000;
   public static int restoreAfterTtnlDelay = 3000;
   public static long delayStartTime;
   public static long restoreSkillTime;
   public static Skill skillToRestore;
   public static boolean isAutoSkill;
   public static boolean isDelaying;
   public static int delayMs;
   public static Skill skillToRestoreAfterTtnl;
   public static boolean isAutoTtnl;
   public static long restoreAfterTtnlTime;
   public static Skill prevSkill;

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

   public static void restoreSkillIfDue() {
      if (skillToRestore != null && System.currentTimeMillis() >= restoreSkillTime) {
         GameScr.gI().selectSkill(skillToRestore, true);
         skillToRestore = null;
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

   public static void updateAutoSkill() {
      try {
         restoreSkillIfDue();
         AutoTanSat.applyPendingSkills();
         if (!isAutoSkill
            || AutoTanSat.isEnabled
            || isDelayRunning()
            || Char.myCharz().isStandAndCharge
            || Char.myCharz().isCharge
            || Char.myCharz().isFlyAndCharge
            || Char.myCharz().stone
            || Char.myCharz().holdEffID != 0
            || Char.myCharz().blindEff
            || Char.myCharz().sleepEff
            || TaiptMod.isMeDead()
            || TileMap.mapID == Char.myCharz().cgender + 21) {
            return;
         }

         boolean flag = false;

         for (int i = 0; i < AutoTanSat.autoSkills.size(); i++) {
            if (AutoTanSat.autoSkills.elementAt(i) != null) {
               flag = true;
               break;
            }
         }

         if (!flag) {
            isAutoSkill = false;
            GameScr.info1.addInfo("Chưa có skill trong danh sách Auto Skill", 0);
            return;
         }

         int l = AutoTanSat.autoSkills.size();

         for (int j = 0; j < l; j++) {
            int k = (AutoTanSat.lastSkillIndex + 1 + j) % l;
            Skill skill = (Skill)AutoTanSat.autoSkills.elementAt(k);
            if (skill != null
               && (getCooldownRemaining(skill) <= -100 || skill.lastTimeUseThisSkill == 0L)
               && hasEnoughMana(skill)
               && (
                  AutoTanSat.lastSkillTemplateId == -1
                     || AutoTanSat.lastSkillTemplateId == skill.template.id
                     || System.currentTimeMillis() - AutoTanSat.skillSwitchTime >= 1000L
               )) {
               if (skill.template.type == 3) {
                  if (AutoTanSat.lastSkillTemplateId != skill.template.id) {
                     AutoTanSat.lastSkillTemplateId = skill.template.id;
                     AutoTanSat.skillSwitchTime = System.currentTimeMillis();
                  }

                  AutoTanSat.lastSkillIndex = k;
                  Skill skill1 = Char.myCharz().myskill;
                  useBuffSkill(skill);
                  AutoTanSat.markSkillUsed(skill);
                  if (skill1 != null && skill1 != skill) {
                     skillToRestore = skill1;
                     restoreSkillTime = System.currentTimeMillis() + restoreSkillDelay;
                  }

                  return;
               }

               if (skill.template.type == 1 || skill.template.type == 2 || skill.template.type == 4) {
                  Mob mob = Char.myCharz().mobFocus;
                  Char c0 = Char.myCharz().charFocus;
                  boolean flag1 = false;
                  if (mob != null && AutoTanSat.distanceToMob(mob) <= skill.dx + 48) {
                     flag1 = true;
                  } else if (c0 != null && AutoTanSat.distanceToChar(c0) <= skill.dx + 48) {
                     flag1 = true;
                  }

                  if (flag1) {
                     if (AutoTanSat.lastSkillTemplateId != skill.template.id) {
                        AutoTanSat.lastSkillTemplateId = skill.template.id;
                        AutoTanSat.skillSwitchTime = System.currentTimeMillis();
                     }

                     AutoTanSat.lastSkillIndex = k;
                     if (Char.myCharz().myskill != skill) {
                        if (prevSkill == null) {
                           prevSkill = Char.myCharz().myskill;
                        }

                        GameScr.gI().selectSkill(skill, true);
                        startDelay(250);
                        return;
                     }

                     if (mob != null) {
                        MyVector myvector = new MyVector("vMob");
                        myvector.addElement(mob);
                        Service.gI().sendPlayerAttack(myvector, new MyVector("vChar"), -1);
                     } else {
                        MyVector myvector1 = new MyVector("vChar");
                        myvector1.addElement(c0);
                        Service.gI().sendPlayerAttack(new MyVector("vMob"), myvector1, 1);
                     }

                     AutoTanSat.markSkillUsed(skill);
                     if (prevSkill != null && prevSkill != skill) {
                        GameScr.gI().selectSkill(prevSkill, true);
                     }

                     prevSkill = null;
                     return;
                  }
               }
            }
         }
      } catch (Exception exception) {
      }
   }

   public static void updateAutoTtnl() {
      try {
         restoreSkillAfterTtnlIfDue();
         if (!isAutoTtnl || isDelayRunning() || TaiptMod.isMeDead() || AutoTanSat.isEnabled || TileMap.mapID == Char.myCharz().cgender + 21) {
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
