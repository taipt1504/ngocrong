package nro.hook.combat;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** MOD DP 250's Namek self buff: Trị thương on ourselves every 5 s, Namek only. */
public class NamekBuffTest {
   @Test
   public void everyFiveSecondsForANamek() {
      assertTrue(SkillKeeper.namekBuffDue(true, 1, 5000, 0));
      assertFalse(SkillKeeper.namekBuffDue(true, 1, 4999, 0));
      assertFalse("Trái Đất", SkillKeeper.namekBuffDue(true, 0, 5000, 0));
      assertFalse("off", SkillKeeper.namekBuffDue(false, 1, 5000, 0));
   }
}
