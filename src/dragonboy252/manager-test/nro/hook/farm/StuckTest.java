package nro.hook.farm;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Variant st: a walk without TDLT that gets no closer: jump, the other side, give up. */
public class StuckTest {
   @Test
   public void noProgressForOneAndAHalfSecondsStepsUp() {
      Stuck s = new Stuck();
      assertEquals(Stuck.NONE, s.step(7, 400, 0L));
      assertEquals(Stuck.NONE, s.step(7, 395, 1000L)); // 5 px: no progress
      assertEquals(Stuck.JUMP, s.step(7, 395, 1500L));
      assertEquals(Stuck.NONE, s.step(7, 395, 2999L));
      assertEquals(Stuck.OTHER_SIDE, s.step(7, 395, 3000L));
      assertEquals(Stuck.GIVE_UP, s.step(7, 395, 4500L));
      assertEquals("once given up, nothing more", Stuck.NONE, s.step(7, 395, 9000L));
   }

   @Test
   public void progressOrANewTargetStartsOver() {
      Stuck s = new Stuck();
      s.step(7, 400, 0L);
      assertEquals(Stuck.NONE, s.step(7, 380, 1400L)); // 20 px closer
      assertEquals(Stuck.NONE, s.step(7, 380, 2800L));
      assertEquals(Stuck.JUMP, s.step(7, 380, 2900L));
      assertEquals(Stuck.NONE, s.step(8, 380, 3000L)); // another mob
      assertEquals(Stuck.NONE, s.step(8, 380, 4400L));
      assertEquals(Stuck.JUMP, s.step(8, 380, 4500L));
      s.clear();
      assertEquals(Stuck.NONE, s.step(8, 380, 4600L));
   }
}
