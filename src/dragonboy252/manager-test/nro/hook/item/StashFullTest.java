package nro.hook.item;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Cất đồ vào rương khi đầy túi (stashfull, FEATURES.md 2.5): when a trip starts by itself. */
public class StashFullTest {
   @Test
   public void aNearlyFullBagWithSomethingValuableWhileFightingStartsATrip() {
      assertTrue(StashTrip.due(true, false, 2, 1, true, false, 1000L, 0L));
      assertTrue(StashTrip.due(true, false, 0, 3, true, false, 1000L, 0L));
   }

   @Test
   public void otherwiseNoTrip() {
      assertFalse(StashTrip.due(false, false, 0, 3, true, false, 1000L, 0L)); // off
      assertFalse(StashTrip.due(true, true, 0, 3, true, false, 1000L, 0L)); // the chest took no more this session
      assertFalse(StashTrip.due(true, false, 3, 3, true, false, 1000L, 0L)); // three free slots
      assertFalse(StashTrip.due(true, false, 0, 0, true, false, 1000L, 0L)); // nothing worth keeping
      assertFalse(StashTrip.due(true, false, 0, 3, false, false, 1000L, 0L)); // not fighting
      assertFalse(StashTrip.due(true, false, 0, 3, true, true, 1000L, 0L)); // a trip, HomeHeal, dead, captcha
      assertFalse(StashTrip.due(true, false, 0, 3, true, false, 1000L, 2000L)); // the last trip moved nothing
   }
}
