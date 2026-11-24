package nro.hook.ui;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** MOD DP 250's "Fake chỉ số": "optId-param,..." pairs, a malformed pair skipped. */
public class ItemMenuTest {
   @Test
   public void parsesOptionPairs() {
      int[][] o = ItemMenu.parseOptions("47-3, 6-100,bad,22-5");
      assertEquals(3, o.length);
      assertArrayEquals(new int[] {47, 3}, o[0]);
      assertArrayEquals(new int[] {6, 100}, o[1]);
      assertArrayEquals(new int[] {22, 5}, o[2]);
   }
}
