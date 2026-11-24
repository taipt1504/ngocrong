package nro.hook.control;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** "Cài Đặt Thoát Game" of MOD DP 250: pet power, minutes online, a clock time, a maintenance notice. */
public class AutoCloseTest {
   @Test
   public void leavesOnEachTrigger() {
      assertTrue(AutoClose.reason(100, 100, true, 0, 0, -1, 0, 0, 0, false, false).startsWith("sức mạnh đệ"));
      assertEquals("no pet", "", AutoClose.reason(100, 100, false, 0, 0, -1, 0, 0, 0, false, false));
      assertTrue(AutoClose.reason(0, 0, false, 1, 60001, -1, 0, 0, 0, false, false).startsWith("online"));
      assertEquals("", AutoClose.reason(0, 0, false, 1, 60000, -1, 0, 0, 0, false, false));
      assertTrue(AutoClose.reason(0, 0, false, 0, 0, 3, 20, 3, 25, false, false).startsWith("tới mốc 3:20"));
      assertEquals("before the minute", "", AutoClose.reason(0, 0, false, 0, 0, 3, 20, 3, 19, false, false));
      assertEquals("another hour", "", AutoClose.reason(0, 0, false, 0, 0, 3, 20, 4, 25, false, false));
      assertTrue(AutoClose.reason(0, 0, false, 0, 0, -1, 0, 0, 0, true, true).startsWith("server"));
      assertEquals("all off", "", AutoClose.reason(0, 0, true, 0, 99999999, -1, 0, 3, 20, false, true));
   }

   @Test
   public void parsesTheClockTime() {
      assertArrayEquals(new int[] {3, 20}, AutoClose.parseAt("3:20"));
      assertArrayEquals(new int[] {23, 0}, AutoClose.parseAt("23"));
      assertArrayEquals(new int[] {-1, 0}, AutoClose.parseAt(""));
      assertArrayEquals(new int[] {-1, 0}, AutoClose.parseAt("25:00"));
      assertArrayEquals(new int[] {-1, 0}, AutoClose.parseAt("x"));
   }
}
