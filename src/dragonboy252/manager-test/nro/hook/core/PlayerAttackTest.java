package nro.hook.core;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Attacked by a player (FEATURES.md 2.15 C21): leave the zone as the stock auto-play would, once, one path. */
public class PlayerAttackTest {
   @Test
   public void onlyAPlayerOnlyWhileTheModHoldsTheBodyOncePerZone() {
      assertTrue(ZoneKeeper.fleePlayer(12345, true, false, false));
      assertFalse(ZoneKeeper.fleePlayer(-5, true, false, false)); // a boss or a pet: no player
      assertFalse(ZoneKeeper.fleePlayer(12345, false, false, false)); // the stock auto-play reacts on its own
      assertFalse(ZoneKeeper.fleePlayer(12345, true, true, false)); // once per zone
      assertFalse(ZoneKeeper.fleePlayer(12345, true, false, true)); // a zone change already under way
   }
}
