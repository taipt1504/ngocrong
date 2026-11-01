package nro.hook.control;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Tốc chạy (speed, FEATURES.md X4): written once per change of the choice or of the server's value, never every tick. */
public class RunSpeedTest {
   @Test
   public void zeroKeepsTheServerSpeedAndAChoiceIsWrittenOncePerServerChange() {
      assertEquals(-1, ModControl.speedToWrite(0, 4)); // default: the server's 4 stays
      assertEquals(-1, ModControl.speedToWrite(0, 4));
      assertEquals(6, ModControl.speedToWrite(6, 4)); // the player picks 6: one write
      assertEquals(-1, ModControl.speedToWrite(6, 6)); // the next ticks write nothing
      assertEquals(-1, ModControl.speedToWrite(6, 6));
      assertEquals(6, ModControl.speedToWrite(6, 5)); // ME_LOAD_POINT set 5: written again once
      assertEquals(-1, ModControl.speedToWrite(6, 6));
      assertEquals(8, ModControl.speedToWrite(8, 6)); // another choice
      assertEquals(-1, ModControl.speedToWrite(8, 8));
      assertEquals(5, ModControl.speedToWrite(0, 8)); // back to 0: the server's last value, once
      assertEquals(-1, ModControl.speedToWrite(0, 5));
      assertEquals(-1, ModControl.speedToWrite(0, 3)); // the server changes it again: left alone
      assertEquals(-1, ModControl.speedToWrite(0, 3));
   }
}
