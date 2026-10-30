package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Skill;
import nro.net.Service;
import nro.util.MyVector;

public class AutoHealNamek {
   public static long delayStart;
   public static int delayTime;
   public static boolean isDelaying;
   public static boolean isEnabled;

   public static boolean checkDelay() {
      boolean flag = isDelaying && System.currentTimeMillis() - delayStart >= delayTime;
      if (flag) {
         isDelaying = false;
      }

      return isDelaying;
   }

   public static void setDelay(int delay) {
      isDelaying = true;
      delayStart = System.currentTimeMillis();
      delayTime = delay;
   }

   public static void update() {
      try {
         if (!isEnabled || checkDelay() || TaiptMod.isMeDead()) {
            return;
         }

         Skill skill = AutoSkillExecutor.getSkillByTemplateId(7);
         if (TaiptMod.namekReviveMode == 0
            && (AutoSkillExecutor.getCooldownRemaining(skill) <= 0 || skill.lastTimeUseThisSkill == 0L)
            && AutoSkillExecutor.hasEnoughMana(skill)) {
            Service.gI().selectSkill(7);
            healChar(Char.myCharz());
            Service.gI().selectSkill(Char.myCharz().myskill.template.id);
            skill.lastTimeUseThisSkill = System.currentTimeMillis();
         } else if (TaiptMod.namekReviveMode == 1
            && (
               Char.myCharz().cHP <= Char.myCharz().cHPFull * TaiptMod.namekReviveHpMpPercent / 100L
                  || Char.myCharz().cMP <= Char.myCharz().cMPFull * TaiptMod.namekReviveHpMpPercent / 100L
            )
            && AutoSkillExecutor.hasEnoughMana(skill)) {
            Service.gI().selectSkill(7);
            healChar(Char.myCharz());
            Service.gI().selectSkill(Char.myCharz().myskill.template.id);
            setDelay(1000);
         }
      } catch (Exception exception) {
      }
   }

   public static void healChar(Char target) {
      try {
         MyVector myvector = new MyVector("");
         myvector.addElement(target);
         Service.gI().sendPlayerAttack(new MyVector(""), myvector, -1);
      } catch (Exception exception) {
      }
   }
}
