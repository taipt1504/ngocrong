package nro.hook.ui;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** MOD DP 250's overlay: tapping a line acts on it; the zone list follows DP's filters. */
public class StripTapTest {
   @Test
   public void aTapPicksTheLineUnderIt() {
      assertEquals(0, ModStrip.lineAt(710, 105, 700, 100, 120, 10, 3));
      assertEquals(2, ModStrip.lineAt(710, 129, 700, 100, 120, 10, 3));
      assertEquals("below the block", -1, ModStrip.lineAt(710, 130, 700, 100, 120, 10, 3));
      assertEquals("left of it", -1, ModStrip.lineAt(699, 105, 700, 100, 120, 10, 3));
      assertEquals("never drawn", -1, ModStrip.lineAt(710, 105, 700, -1, 120, 10, 3));
   }

   @Test
   public void actionsAreKindAndValue() {
      assertArrayEquals(new String[] {"map", "Rừng nấm"}, StripTap.parse("map:Rừng nấm"));
      assertArrayEquals(new String[] {"char", "-12"}, StripTap.parse("char:-12"));
      assertNull(StripTap.parse(null));
   }

   @Test
   public void theZoneListFollowsTheFilters() {
      // boss, pet, gender, clanMate, bosses, td, nm, xd, pets, noClan
      assertTrue(ModStrip.listed(true, false, 0, false, true, false, false, false, false, false));
      assertFalse(ModStrip.listed(true, false, 0, false, false, true, true, true, true, false));
      assertTrue(ModStrip.listed(false, false, 1, false, false, false, true, false, false, false));
      assertFalse(ModStrip.listed(false, false, 2, false, true, true, true, false, true, false));
      assertFalse("pet", ModStrip.listed(false, true, 0, false, true, true, true, true, false, false));
      assertFalse("our clan hidden", ModStrip.listed(false, false, 0, true, true, true, true, true, true, true));
   }
}
