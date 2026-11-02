package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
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

   /** TileMap and Char do not load headless (J2ME classes): the jump is checked in the source. */
   @Test
   public void underTdltAFarTeleportIsOneJumpOntoThePoint() throws IOException {
      String farm = read("manager/nro/hook/farm/FarmEngine.java");
      int from = farm.indexOf("public static void teleportToward(Char me, int x, int y, long now)");
      assertTrue(from >= 0);
      String body = farm.substring(farm.indexOf("{", from) + 1, farm.indexOf("\n   }\n", from)).trim();
      assertEquals("straight onto the point, whatever the distance", "teleportTo(me, x, y, now);", body);
      String hunter = read("manager/nro/hook/farm/EventHunter.java");
      assertEquals("one teleport onto the boss, no hop branch", 1, count(hunter, "FarmEngine.teleportTo("));
      assertEquals(0, count(hunter, "teleportToward("));
      assertEquals(400L, FarmEngine.TELE_GAP_MS); // the gap between teleports stays
      assertFalse(FarmEngine.teleportDue(FarmEngine.lastTeleport + 399L));
      assertTrue(FarmEngine.teleportDue(FarmEngine.lastTeleport + 400L));
   }

   @Test
   public void noHopChainLeftAndThePullBackStillBacksOff() throws IOException {
      String farm = read("manager/nro/hook/farm/FarmEngine.java");
      assertFalse(farm.contains("HOP_PX"));
      assertFalse(farm.contains("static int hop("));
      String hunter = read("manager/nro/hook/farm/EventHunter.java");
      int from = hunter.indexOf("private static void quickHit(");
      String body = hunter.substring(from, hunter.indexOf("\n   }\n", from));
      int reset = body.indexOf("me.statusMe == FarmEngine.ST_RESET");
      assertTrue("the pull-back is checked before any teleport", reset >= 0 && reset < body.indexOf("teleportTo("));
      assertTrue(body.contains("now - resetAt < RESET_BACKOFF_MS"));
      assertTrue(body.contains("resets >= RESET_GIVE_UP"));
      String akb = read("manager/nro/hook/combat/BossAttack.java");
      from = akb.indexOf("private static void quickHit(");
      body = akb.substring(from, akb.indexOf("\n   }\n", from));
      reset = body.indexOf("me.statusMe == FarmEngine.ST_RESET");
      assertTrue(reset >= 0 && reset < body.indexOf("teleportToward("));
      assertTrue(body.contains("now - resetAt < RESET_BACKOFF_MS"));
   }

   /** Run E2: 0 drops picked, the escape after a Zombie kill left at once. Our last hit: the drop first, then leave. */
   @Test
   public void ourKillOfACreatureThatBlowsUpIsPickedBeforeTheZoneIsLeft() {
      long k = 10000L;
      assertEquals("the drop item has not come yet", EventHunter.AK_WAIT, EventHunter.afterKill(k + 200L, k, false, false, false));
      assertEquals(EventHunter.AK_PICK, EventHunter.afterKill(k + 300L, k, true, false, false));
      assertEquals("a pick in progress goes on", EventHunter.AK_PICK, EventHunter.afterKill(k + 3000L, k, false, true, false));
      assertEquals("nothing came", EventHunter.AK_LEAVE, EventHunter.afterKill(k + EventHunter.ITEM_WAIT_MS, k, false, false, false));
      assertEquals("the window is over", EventHunter.AK_LEAVE, EventHunter.afterKill(k + EventHunter.PICK_WINDOW_MS, k, true, true, false));
      assertEquals("hurt: the blast, leave now", EventHunter.AK_LEAVE, EventHunter.afterKill(k + 100L, k, true, true, true));
   }

   @Test
   public void onlyOurLastHitWaitsForTheDropAndTheWindowComesBeforeTheZoneChange() throws IOException {
      String hunter = read("manager/nro/hook/farm/EventHunter.java");
      int kill = hunter.indexOf("if (EXPLODES[targetType]) {");
      String body = hunter.substring(kill, hunter.indexOf("drop();", kill));
      assertTrue(body.indexOf("if (rates.lastDropOurs())") < body.indexOf("escape(c.cx)"));
      int hunt = hunter.indexOf("private static void hunt(long now)");
      String h = hunter.substring(hunt, hunter.indexOf("\n   }\n", hunt));
      assertTrue("the window before the zone change owns the frame", h.indexOf("ownLoot(me, now)") < h.indexOf("ZoneKeeper.busy()"));
      assertTrue(hunter.contains("h.put(\"event.ownSeen\""));
   }

   private static int count(String s, String what) {
      int n = 0;
      for (int i = s.indexOf(what); i >= 0; i = s.indexOf(what, i + 1)) n++;
      return n;
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
