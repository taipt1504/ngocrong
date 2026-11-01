package nro.mod.auto;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class AutoUpPotentialTest {
   @Test
   public void eachAddWaitsForTheServersNewPointsAndHalfASecond() {
      AutoUpPotential.start(2);
      assertTrue(AutoUpPotential.isDue(1000, 7)); // first add at once
      AutoUpPotential.sent(1000, 7);
      assertFalse(AutoUpPotential.isDue(1600, 7)); // no -42 yet
      assertFalse(AutoUpPotential.isDue(1300, 8)); // -42 came, 500 ms not passed
      assertTrue(AutoUpPotential.isDue(1500, 8));
      AutoUpPotential.isRunning = false;
   }

   @Test
   public void stopsWhenTheServerDoesNotAnswer() {
      AutoUpPotential.start(0);
      assertTrue(AutoUpPotential.isDue(0, 3));
      AutoUpPotential.sent(0, 3);
      assertFalse(AutoUpPotential.isDue(4999, 3));
      assertTrue(AutoUpPotential.isRunning);
      assertFalse(AutoUpPotential.isDue(5000, 3));
      assertFalse(AutoUpPotential.isRunning);
   }
}
