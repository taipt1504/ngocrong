package nro.hook.core;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PaceTest {
   @Test
   public void firstCallIsDueThenOncePerPeriodOfRealTime() {
      Pace p = new Pace(100);
      assertTrue(p.due(5000));
      assertFalse(p.due(5000)); // same frame
      assertFalse(p.due(5099));
      assertTrue(p.due(5100));
      assertFalse(p.due(5150));
      assertTrue(p.due(5400)); // a slow frame: due once, not three times
      assertFalse(p.due(5499));
   }
}
