package nro.hook.farm;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Chỉ đánh các loại quái and Đánh siêu quái (DoD: only listed mob kinds; a super mob only with the switch on). */
public class FarmCardsTest {
   @Test
   public void anEmptyMobListTakesEveryMobElseOnlyTheListed() {
      assertTrue(FarmEngine.wantedMob(new int[0], 68));
      assertTrue(FarmEngine.wantedMob(new int[] {12, 68}, 68));
      assertFalse(FarmEngine.wantedMob(new int[] {12}, 68));
   }

   @Test
   public void aSuperMobOnlyWithDanhSieuQuai() {
      FarmPlanner.Params p = new FarmPlanner.Params();
      FarmPlanner.MobView sup = new FarmPlanner.MobView(1, 0, 0, 500L, 1000L, true);
      sup.superMob = true;
      p.skipSuper = true;
      assertFalse(FarmPlanner.eligible(sup, p));
      p.skipSuper = false;
      assertTrue(FarmPlanner.eligible(sup, p));
   }
}
