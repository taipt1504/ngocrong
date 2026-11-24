package nro.hook.item;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ItemGuardTest {
   private static final int[] NONE = {};

   @Test
   public void starsSetsPlusAndUntradeableAreAlwaysProtected() {
      assertTrue(ItemGuard.isProtected(27, new int[] {102}, new int[] {1}, true));
      assertTrue(ItemGuard.isProtected(27, new int[] {107}, new int[] {3}, true));
      assertTrue(ItemGuard.isProtected(27, new int[] {130}, new int[] {0}, true));
      assertTrue(ItemGuard.isProtected(27, new int[] {72}, new int[] {2}, true));
      assertTrue(ItemGuard.isProtected(27, new int[] {30}, new int[] {0}, true));
   }

   @Test
   public void plusZeroIsNotAnUpgrade() {
      assertFalse(ItemGuard.isProtected(27, new int[] {72}, new int[] {0}, false));
   }

   @Test
   public void gearBeansBallsAndCurrencyNeedAnExplicitListing() {
      assertTrue(ItemGuard.isProtected(0, NONE, NONE, false));
      assertTrue(ItemGuard.isProtected(6, NONE, NONE, false));
      assertTrue(ItemGuard.isProtected(12, NONE, NONE, false));
      assertTrue(ItemGuard.isProtected(9, NONE, NONE, false));
      assertFalse(ItemGuard.isProtected(0, NONE, NONE, true));
   }

   @Test
   public void plainJunkIsNotProtected() {
      assertFalse(ItemGuard.isProtected(14, new int[] {31}, new int[] {5}, false));
   }

   @Test
   public void valuableMeansStarsSetOrUpgradeOnly() {
      assertTrue(ItemGuard.isValuable(new int[] {102}, new int[] {1}));
      assertTrue(ItemGuard.isValuable(new int[] {31, 107}, new int[] {5, 3}));
      assertTrue(ItemGuard.isValuable(new int[] {127}, new int[] {0}));
      assertTrue(ItemGuard.isValuable(new int[] {144}, new int[] {0}));
      assertTrue(ItemGuard.isValuable(new int[] {72}, new int[] {1}));
   }

   @Test
   public void plainItemsUntradeableAloneAndPlusZeroAreNotValuable() {
      assertFalse(ItemGuard.isValuable(NONE, NONE)); // a plain copy of any template, gear included
      assertFalse(ItemGuard.isValuable(new int[] {72}, new int[] {0}));
      assertFalse(ItemGuard.isValuable(new int[] {30}, new int[] {0}));
      assertFalse(ItemGuard.isValuable(new int[] {126, 145}, new int[] {1, 1}));
      assertFalse(ItemGuard.isValuable(null));
   }

   @Test
   public void whatIsValuableIsAlwaysProtected() {
      int[][] ids = {{102}, {107}, {127}, {144}, {72}};
      for (int i = 0; i < ids.length; i++) {
         assertTrue(ItemGuard.isProtected(14, ids[i], new int[] {1}, true)); // never dropped nor sold, listed or not
      }
   }

   @Test
   public void tuVutKeepsOnlyCrystalStarGearAndDpsTypes9And10() {
      assertTrue("stars set", ItemGuard.keeps(102, 0, 3));
      assertTrue("holes made", ItemGuard.keeps(107, 0, 2));
      assertFalse("no hole", ItemGuard.keeps(107, 0, 0));
      assertTrue(ItemGuard.keeps(200, 9, 1));
      assertTrue(ItemGuard.keeps(200, 10, 1));
      assertFalse("không giao dịch", ItemGuard.keeps(30, 0, 0));
      assertFalse("+N", ItemGuard.keeps(72, 0, 5));
      assertFalse("set line", ItemGuard.keeps(130, 0, 0));
   }
}
