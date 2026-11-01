package nro.hook.supply;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** FEATURES.md X21, X23: TDLT's failed-use counter starts over when applied again; no requestPean beside stock auto. */
public class SupplyResetTest {
   @Test
   public void tdltTriesStartOverWhenAppliedAgain() {
      TdltKeeper.useMisses = 3;
      TdltKeeper.set("tdlt", "1");
      assertEquals(0, TdltKeeper.useMisses);
      TdltKeeper.useMisses = 3;
      TdltKeeper.set("tdlt", "0");
      TdltKeeper.set("tdlt", "1");
      assertEquals(0, TdltKeeper.useMisses);
      TdltKeeper.set("tdlt", "0");
   }

   @Test
   public void applyingAgainKeepsWaitingForTheIconOfAUseJustSent() {
      TdltKeeper.usedAt = 123456L; // a 521 just went out
      TdltKeeper.set("tdlt", "1");
      assertEquals(123456L, TdltKeeper.usedAt); // no second 521 before the icon (it would switch TDLT off)
      TdltKeeper.set("tdlt", "0");
      TdltKeeper.usedAt = -1L;
   }

   @Test
   public void beansAreAskedForOnlyUnderTdltWithTheStockAutoPlayOff() {
      assertTrue(BeanKeeper.mayRequestPean(true, false)); // TDLT on, Tàn sát or a trip holds the stock loop off
      assertFalse(BeanKeeper.mayRequestPean(true, true)); // the stock loop asks itself
      assertFalse(BeanKeeper.mayRequestPean(false, false)); // no TDLT: a player never asks
   }
}
