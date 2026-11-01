package nro.hook.supply;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class HomeHealTest {
   @Test
   public void theChickenOnTheHomeFloorIsNobodysOrOurs() {
      assertTrue(HomeHeal.isChicken(74, -1, 42));
      assertTrue(HomeHeal.isChicken(74, 42, 42));
      assertFalse(HomeHeal.isChicken(74, 7, 42)); // another player's drop
      assertFalse(HomeHeal.isChicken(73, -1, 42)); // Đùi gà, not the floor's Đùi gà nướng
   }
}
