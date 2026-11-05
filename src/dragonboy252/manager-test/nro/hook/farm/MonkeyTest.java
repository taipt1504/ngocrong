package nro.hook.farm;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Biến hình in Tàn sát's skill list (run T10): only when it can start. */
public class MonkeyTest {
   @Test
   public void biếnHìnhOnlyWhenNotAMonkeyAndNotCharging() {
      assertTrue(FarmEngine.monkeyUsable(0, false));
      assertFalse("a monkey already", FarmEngine.monkeyUsable(1, false));
      assertFalse("charging one", FarmEngine.monkeyUsable(0, true));
   }

   @Test
   public void noNewBodyWithinSixSecondsIsARefusal() {
      assertFalse("the new body came at 2.4 s in run T10", FarmEngine.monkeyRefused(2400L));
      assertFalse(FarmEngine.monkeyRefused(5999L));
      assertTrue(FarmEngine.monkeyRefused(6000L));
   }
}
