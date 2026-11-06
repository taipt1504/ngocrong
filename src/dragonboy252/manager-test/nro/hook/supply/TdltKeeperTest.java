package nro.hook.supply;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** TDLT (DoD: 521 is used when its effect is off and one is in the bag; never while it runs; stops after 3 misses). */
public class TdltKeeperTest {
   @Test
   public void usedOnlyWhenOffAndInTheBag() {
      assertTrue(TdltKeeper.useDue(false, 1, 0));
      assertFalse("running: using it again turns it off", TdltKeeper.useDue(true, 1, 0));
      assertFalse("none in the bag", TdltKeeper.useDue(false, 0, 0));
      assertFalse("the server took none of 3", TdltKeeper.useDue(false, 1, 3));
   }
}
