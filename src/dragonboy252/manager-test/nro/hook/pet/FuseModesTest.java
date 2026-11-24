package nro.hook.pet;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Auto Hợp Thể as MOD DP 250: by HP (number or %, 1 s between earrings) and by time (fuse after N s, split after M s). */
public class FuseModesTest {
   @Test
   public void byHpFusesUnderTheNumberOrThePercentage() {
      assertTrue(PetKeeper.hpDue(false, 9, 1000, 10, 0, 5000, 0));
      assertTrue(PetKeeper.hpDue(false, 99, 1000, 0, 10, 5000, 0));
      assertFalse("at 10 %", PetKeeper.hpDue(false, 100, 1000, 0, 10, 5000, 0));
      assertFalse("fused", PetKeeper.hpDue(true, 1, 1000, 10, 10, 5000, 0));
      assertFalse("1 s since the last earring", PetKeeper.hpDue(false, 1, 1000, 10, 10, 999, 0));
      assertFalse("off", PetKeeper.hpDue(false, 1, 1000, 0, 0, 5000, 0));
   }

   @Test
   public void byTimeAlternates() {
      assertTrue("split for 60 s: fuse", PetKeeper.timedDue(false, 60000, 0, 60000, 30000));
      assertFalse(PetKeeper.timedDue(false, 59999, 0, 60000, 30000));
      assertTrue("fused for 30 s: split", PetKeeper.timedDue(true, 30000, 0, 60000, 30000));
      assertFalse(PetKeeper.timedDue(true, 29999, 0, 60000, 30000));
   }
}
