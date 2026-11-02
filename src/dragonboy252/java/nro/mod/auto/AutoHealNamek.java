package nro.mod.auto;

import nro.model.Char;
import nro.net.Service;
import nro.util.MyVector;

/** Trị thương on a char (Skill được chọn, SkillKeeper): the stock packet, through Service's 500 ms attack floor. */
public class AutoHealNamek {
   public static void healChar(Char target) {
      try {
         MyVector myvector = new MyVector("");
         myvector.addElement(target);
         Service.gI().sendPlayerAttack(new MyVector(""), myvector, -1);
      } catch (Exception exception) {
      }
   }
}
