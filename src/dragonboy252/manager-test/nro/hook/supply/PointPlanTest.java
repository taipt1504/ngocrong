package nro.hook.supply;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/** Auto Cộng Chỉ Số as MOD DP 250: base levels reached in the plan's order, each add the largest pack cut to the need. */
public class PointPlanTest {
   @Test
   public void parsesDpsDefaultPlan() {
      int[][] s = PointPlan.parse(PointPlan.DEFAULT_PLAN);
      assertEquals(5, s.length);
      assertArrayEquals(new int[] {2, 20}, s[0]);
      assertArrayEquals(new int[] {0, 200}, s[1]);
      assertArrayEquals(new int[] {1, 120}, s[2]);
      assertArrayEquals(new int[] {2, 500}, s[3]);
      assertArrayEquals(new int[] {3, 1}, s[4]);
   }

   @Test
   public void skipsMalformedSteps() {
      assertEquals(1, PointPlan.parse("abc-20xx-100HP-").length);
      assertEquals(0, PointPlan.parse("").length);
   }

   @Test
   public void theFirstStepNotReachedIsWorkedOn() {
      int[][] s = PointPlan.parse("20sd-200hp");
      assertEquals(0, PointPlan.current(s, new long[] {500, 100, 10, 0}));
      assertEquals(1, PointPlan.current(s, new long[] {100, 100, 20, 0}));
      assertEquals(-1, PointPlan.current(s, new long[] {200, 100, 20, 0}));
   }

   @Test
   public void hpAndKiGoBy20() {
      assertEquals(5, PointPlan.need(0, 100, 200));
      assertEquals(6, PointPlan.need(1, 100, 201));
      assertEquals(37, PointPlan.need(2, 463, 500));
      assertEquals(0, PointPlan.need(3, 5, 1));
   }

   @Test
   public void addsTheLargestPackCutToTheNeed() {
      int[][] s = PointPlan.parse("500sd");
      assertArrayEquals(new int[] {2, 37}, PointPlan.next(s, new long[] {0, 0, 463, 0}, Long.MAX_VALUE / 4, 100));
      assertArrayEquals(new int[] {2, 100}, PointPlan.next(s, new long[] {0, 0, 10, 0}, Long.MAX_VALUE / 4, 100));
      assertNull("no potential", PointPlan.next(s, new long[] {0, 0, 10, 0}, 0, 100));
      assertNull("done", PointPlan.next(s, new long[] {0, 0, 500, 0}, Long.MAX_VALUE / 4, 100));
   }

   @Test
   public void packFollowsTheGamesPrices() {
      assertEquals(1, PointPlan.pack(0, 100, 1100, 0));
      assertEquals(0, PointPlan.pack(0, 100, 1099, 0));
      assertEquals(1, PointPlan.pack(2, 10, 1000, 100));
      assertEquals(0, PointPlan.pack(3, 10, 59999, 0));
      assertEquals(1, PointPlan.pack(3, 10, 60000, 0));
   }
}
