package nro.hook.combat;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Skill được chọn (DoD: a listed skill is used when ready; Tái tạo năng lượng and Trị thương only when needed). */
public class SkillKeeperTest {
   @Test
   public void taiTaoAtHalfHpOrKiTriThuongUnder70OthersAlways() {
      assertTrue(SkillKeeper.wanted(8, 50, 100, 100, 100));
      assertTrue(SkillKeeper.wanted(8, 100, 100, 50, 100));
      assertFalse(SkillKeeper.wanted(8, 51, 100, 51, 100));
      assertTrue(SkillKeeper.wanted(7, 69, 100, 100, 100));
      assertFalse(SkillKeeper.wanted(7, 70, 100, 100, 100));
      assertTrue(SkillKeeper.wanted(21, 100, 100, 100, 100));
   }

   @Test
   public void bossSkillKeepsTheSelectedListedOneElseAReadyOne() {
      nro.model.Skill a = new nro.model.Skill();
      nro.model.Skill b = new nro.model.Skill();
      nro.model.Skill[] list = {a, b};
      assertTrue(SkillKeeper.fightSkill(list, new boolean[] {false, true}, new boolean[] {true, true}, b) == b);
      assertTrue(SkillKeeper.fightSkill(list, new boolean[] {false, true}, new boolean[] {true, true}, null) == b);
      assertTrue(SkillKeeper.fightSkill(list, new boolean[] {false, false}, new boolean[] {true, true}, null) == a);
      assertTrue(SkillKeeper.fightSkill(list, new boolean[] {true, true}, new boolean[] {false, false}, null) == null);
   }
}
