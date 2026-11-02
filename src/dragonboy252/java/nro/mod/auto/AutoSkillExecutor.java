package nro.mod.auto;

import nro.model.Char;
import nro.model.Skill;
import nro.screen.GameScr;

public class AutoSkillExecutor {
   public static Skill getSkillByTemplateId(int templateId) {
      for (int i = 0; i < Char.myCharz().vSkill.size(); i++) {
         Skill skill = (Skill)Char.myCharz().vSkill.elementAt(i);
         if (skill != null && skill.template.id == templateId) {
            return (Skill)Char.myCharz().vSkill.elementAt(i);
         }
      }

      return null;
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
}
