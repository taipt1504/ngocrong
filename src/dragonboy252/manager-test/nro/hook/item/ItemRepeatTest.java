package nro.hook.item;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** MOD DP 250's "Sử Dụng Theo Số Lượng": n uses, cut to what the bag holds; buff groups share one effect. */
public class ItemRepeatTest {
   @Test
   public void stopsNFewerThanAtStartCutToTheBag() {
      assertEquals(7, ItemRepeat.stopAt(10, 3));
      assertEquals(0, ItemRepeat.stopAt(10, 50));
      assertEquals(9, ItemRepeat.stopAt(10, 0));
   }

   @Test
   public void aRunIsDoneAtItsStopCount() {
      ItemRepeat.Run r = new ItemRepeat.Run(380, 7, 100L);
      assertFalse(ItemRepeat.done(r, 8));
      assertTrue(ItemRepeat.done(r, 7));
      assertTrue(ItemRepeat.done(r, 0));
   }

   @Test
   public void plainAndSecondVersionsShareOneEffectAndBoKhiIsGrouped() {
      assertArrayEquals(new int[] {381, 1150}, BuffScheduler.group(1150));
      assertArrayEquals(new int[] {383, 1151}, BuffScheduler.group(383));
      assertArrayEquals(new int[] {663, 664, 665, 666, 667}, BuffScheduler.group(665));
      assertArrayEquals(new int[] {379}, BuffScheduler.group(379));
   }
}
