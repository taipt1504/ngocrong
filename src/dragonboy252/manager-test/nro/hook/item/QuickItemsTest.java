package nro.hook.item;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** MOD DP 250's Sử dụng nhanh sets and Auto Sell Gold's count. */
public class QuickItemsTest {
   @Test
   public void aSetTakesAndGivesBackSignatures() {
      String s = EquipSet.toggle("", "1.47-3");
      assertEquals("1.47-3", s);
      s = EquipSet.toggle(s, "2.6-100");
      assertEquals("1.47-3;2.6-100", s);
      assertTrue(EquipSet.holds(s, "2.6-100"));
      assertFalse("another copy with other options", EquipSet.holds(s, "2.6-101"));
      assertEquals("2.6-100", EquipSet.toggle(s, "1.47-3"));
      assertEquals("", EquipSet.toggle("2.6-100", "2.6-100"));
   }

   @Test
   public void sellsAsManyBarsAsKeepTheGoldUnderTwoBillion() {
      assertEquals(10, SellGold.count(0L, 10));
      assertEquals(54, SellGold.count(0L, 100)); // 2 000 000 000 / 36 900 000
      assertEquals(0, SellGold.count(1990000000L, 5));
   }
}
