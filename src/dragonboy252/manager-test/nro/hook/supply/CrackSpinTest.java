package nro.hook.supply;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Auto quay as MOD DP 250: at most 7 balls a packet, the last packet the rest. */
public class CrackSpinTest {
   @Test
   public void sevenBallsAPacketThenTheRest() {
      assertEquals(7, CrackSpin.balls(20));
      assertEquals(6, CrackSpin.balls(6));
      assertEquals(0, CrackSpin.balls(0));
      assertEquals(0, CrackSpin.balls(-1));
   }
}
