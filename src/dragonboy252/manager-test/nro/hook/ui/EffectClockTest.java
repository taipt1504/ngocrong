package nro.hook.ui;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Đồng hồ hiệu ứng (view7): the text the strip shows, from the stock timers only (view5's TN: TnGainTest). */
public class EffectClockTest {
   @Test
   public void partsAreCommaSeparatedAndOnlyWhenOn() {
      StringBuffer b = new StringBuffer();
      EffectClock.part(b, "TDHS", true, 3);
      EffectClock.part(b, "Thôi miên", false, 7);
      EffectClock.part(b, "Bị trói", true, -1);
      EffectClock.part(b, "Khiên", true, 0);
      assertEquals("TDHS 3s, Bị trói, Khiên 0s", b.toString());
   }

   @Test
   public void cooldownsShowTenthsRoundedUp() {
      assertEquals("2,1s", EffectClock.seconds(2010L));
      assertEquals("0,1s", EffectClock.seconds(1L));
      assertEquals("1,0s", EffectClock.seconds(1000L));
      assertEquals("0,0s", EffectClock.seconds(-5L));
   }
}
