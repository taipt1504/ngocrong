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
}
