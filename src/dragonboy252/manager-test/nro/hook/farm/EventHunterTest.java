package nro.hook.farm;

import static org.junit.Assert.assertEquals;

import java.util.Hashtable;
import java.util.Vector;

import org.junit.Test;

public class EventHunterTest {
   @Test
   public void onlyServerBossesWithAnEventNameAreTargets() {
      assertEquals(0, EventHunter.typeOf("Bí ma 47", -1000000609, 5));
      assertEquals(1, EventHunter.typeOf("Ma trơi 41", -1000000597, 5));
      assertEquals(2, EventHunter.typeOf("Zombie 160", -1000000433, 5));
      assertEquals(-1, EventHunter.typeOf("Xương khô 17", -1000000547, 5)); // not one of this event's bosses
      assertEquals(0, EventHunter.typeOf("BÍ MA 3", -5, 5)); // case-insensitive
      assertEquals(-1, EventHunter.typeOf("Bí ma 47", 12345, 5)); // a player, even with the name
      assertEquals(-1, EventHunter.typeOf("Bí ma 47", -1000000609, 0)); // not attackable by all
      assertEquals(-1, EventHunter.typeOf("Raiti", -1000002673, 5)); // another boss
      assertEquals(-1, EventHunter.typeOf(null, -1, 5));
   }

   @Test
   public void zonesWhereABossWasSeenComeFirstThenTheListOrder() {
      int[] zones = {0, 1, 2, 3, 4};
      Vector hot = new Vector();
      hot.addElement(new Integer(3));
      Hashtable done = new Hashtable();
      assertEquals(3, EventHunter.nextZone(zones, null, null, 0, hot, done, 0));
      done.put(new Integer(3), Boolean.TRUE);
      assertEquals(1, EventHunter.nextZone(zones, null, null, 0, hot, done, 0)); // not the current one
   }

   @Test
   public void skipsFullVisitedAndLowZones() {
      int[] zones = {0, 1, 2, 3};
      int[] num = {1, 1, 12, 1};
      int[] max = {12, 12, 12, 12}; // zone 2 full
      Hashtable done = new Hashtable();
      done.put(new Integer(3), Boolean.TRUE);
      assertEquals(-1, EventHunter.nextZone(zones, num, max, 1, null, done, 2)); // Zombie: zone 2 and up only
      assertEquals(0, EventHunter.nextZone(zones, num, max, 1, null, done, 0));
      assertEquals(-1, EventHunter.nextZone(null, null, null, 0, null, done, 0));
   }

   @Test
   public void mapsOfTheChosenBossesEachOnce() {
      // default: Zombie only
      assertEquals("37,29,42", join(EventHunter.maps()));
      EventHunter.set("evbima", "1");
      EventHunter.set("evmatroi", "1"); // needs a Túi Đựng Ngọc: left out until the bag check finds one
      assertEquals("37,29,33,42", join(EventHunter.maps()));
      EventHunter.set("evbima", "0");
      EventHunter.set("evmatroi", "0");
   }

   private static String join(int[] a) {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < a.length; i++) b.append(i > 0 ? "," : "").append(a[i]);
      return b.toString();
   }

   @Test
   public void aFarTeleportGoesInHopsTheServerKeeps() {
      assertEquals(1098, FarmEngine.hop(1248, 50)); // 1 200 px away: one hop of 150
      assertEquals(150, FarmEngine.hop(100, 150)); // close: straight onto it
      assertEquals(360, FarmEngine.hop(360, 360));
      assertEquals(-20 + 150, FarmEngine.hop(-20, 900));
   }
}
