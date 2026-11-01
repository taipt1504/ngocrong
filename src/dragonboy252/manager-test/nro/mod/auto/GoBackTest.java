package nro.mod.auto;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class GoBackTest {
   @Test
   public void backInTheMapTheWalkEndsInTheSavedZoneOrAnyZoneUnderMapOnly() {
      assertTrue(GoBack.zoneDone(5, 5, false));
      assertFalse(GoBack.zoneDone(7, 5, false)); // asks for zone 5 again
      assertTrue(GoBack.zoneDone(7, 5, true)); // "Trở lại map": the zone hop's zone is kept
   }
}
