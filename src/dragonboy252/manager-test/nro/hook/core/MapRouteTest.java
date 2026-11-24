package nro.hook.core;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Hashtable;

import org.junit.Test;

public class MapRouteTest {
   /** Two-way chain a-b-c-... */
   private static void chain(Hashtable g, int... maps) {
      for (int i = 0; i + 1 < maps.length; i++) {
         link(g, maps[i], maps[i + 1]);
         link(g, maps[i + 1], maps[i]);
      }
   }

   private static void link(Hashtable g, int from, int to) {
      int[] old = (int[])g.get(new Integer(from));
      int[] n = old == null ? new int[1] : new int[old.length + 1];
      if (old != null) System.arraycopy(old, 0, n, 0, old.length);
      n[n.length - 1] = to;
      g.put(new Integer(from), n);
   }

   private static Hashtable earth() {
      Hashtable g = new Hashtable();
      chain(g, 21, 0, 1, 2, 3, 4, 5, 6);
      chain(g, 2, 24);
      chain(g, 5, 29, 28, 27);
      return g;
   }

   @Test
   public void walksTheFewestMaps() {
      MapRoute.Plan p = MapRoute.route(earth(), 21, 29, false, new int[0], 1);
      assertArrayEquals(new int[]{21, 0, 1, 2, 3, 4, 5, 29}, p.maps);
      assertFalse(p.capsule);
   }

   @Test
   public void takesTheShortcutBranch() {
      Hashtable g = earth();
      chain(g, 0, 24); // a shortcut that skips 1 and 2
      assertArrayEquals(new int[]{21, 0, 24}, MapRoute.route(g, 21, 24, false, new int[0], 1).maps);
   }

   @Test
   public void capsuleWhenItSavesHops() {
      MapRoute.Plan p = MapRoute.route(earth(), 21, 29, false, new int[]{24, 5}, 1);
      assertTrue(p.capsule);
      assertArrayEquals(new int[]{21, 5, 29}, p.maps);
   }

   @Test
   public void consumedCapsuleOnlyWhenTheSavingCoversItsCost() {
      // walking 21 -> 3 is 4 hops; capsule to 5 then back to 3 is 1 + 2; with cost 4 it is not worth it
      assertFalse(MapRoute.route(earth(), 21, 3, false, new int[]{5}, 4).capsule);
      assertTrue(MapRoute.route(earth(), 21, 3, false, new int[]{5}, 1).capsule);
   }

   @Test
   public void capsuleStraightToTheTarget() {
      MapRoute.Plan p = MapRoute.route(earth(), 21, 24, false, new int[]{24}, 1);
      assertArrayEquals(new int[]{21, 24}, p.maps);
      assertTrue(p.capsule);
   }

   @Test
   public void coldPlanetOnlyWhenAllowedOrAnEnd() {
      Hashtable g = new Hashtable();
      chain(g, 1, 106, 2);
      chain(g, 1, 3, 4, 5, 2);
      assertArrayEquals(new int[]{1, 3, 4, 5, 2}, MapRoute.route(g, 1, 2, false, new int[0], 1).maps);
      assertArrayEquals(new int[]{1, 106, 2}, MapRoute.route(g, 1, 2, true, new int[0], 1).maps);
      assertArrayEquals(new int[]{1, 106}, MapRoute.route(g, 1, 106, false, new int[0], 1).maps);
   }

   @Test
   public void noFutureStationHopRightAfterTheTimeMachine() {
      Hashtable g = new Hashtable();
      link(g, 27, 102);
      link(g, 102, 24);
      link(g, 102, 103);
      link(g, 103, 24);
      assertArrayEquals(new int[]{27, 102, 103, 24}, MapRoute.route(g, 27, 24, false, new int[0], 1).maps);
   }

   @Test
   public void noRoute() {
      Hashtable g = earth();
      assertNull(MapRoute.route(g, 21, 999, false, new int[0], 1));
      assertEquals(-1, MapRoute.hops(g, 21, 999, false));
      assertEquals(0, MapRoute.hops(g, 21, 21, false));
   }

   /** A map the main task has not opened (or the server refused) is never crossed nor reached (user 2026-11-07). */
   @Test
   public void aBlockedMapIsNeitherCrossedNorReached() {
      java.util.Hashtable g = new java.util.Hashtable();
      g.put(new Integer(1), new int[] {97, 3});
      g.put(new Integer(97), new int[] {2});
      g.put(new Integer(3), new int[] {4});
      g.put(new Integer(4), new int[] {2});
      java.util.Hashtable blocked = new java.util.Hashtable();
      assertArrayEquals(new int[] {1, 97, 2}, MapRoute.route(g, 1, 2, false, new int[0], 1, blocked).maps);
      blocked.put(new Integer(97), Boolean.TRUE);
      assertArrayEquals("around Thành phố phía bắc", new int[] {1, 3, 4, 2}, MapRoute.route(g, 1, 2, false, new int[0], 1, blocked).maps);
      assertNull(MapRoute.route(g, 1, 97, false, new int[0], 1, blocked));
      assertEquals(-1, MapRoute.hops(g, 1, 97, false, blocked));
      assertNull("no capsule landing on it", MapRoute.route(g, 1, 97, false, new int[] {97}, 1, blocked));
   }

   /** The server's refusal right after our hop: "chưa thể" blocks at once, "không thể" only the second time. */
   @Test
   public void aRefusalAfterOurHopIsLearnt() {
      assertEquals(2, Travel.refusal("Bạn chưa thể đến khu vực này", 800L));
      assertEquals(1, Travel.refusal("Không thể đến khu vực này", 800L));
      assertEquals(0, Travel.refusal("Bạn chưa thể đến khu vực này", 6000L));
      assertEquals(0, Travel.refusal("Boss xuất hiện", 800L));
      assertTrue(Travel.blocked(20).containsKey(new Integer(97)));
      assertFalse(Travel.blocked(30).containsKey(new Integer(97)));
   }

   /** An exit MoveCore gave up on is tried with a fresh leg three times in that map before the trip reports "kẹt". */
   @Test
   public void aStuckExitIsTriedAgainThreeTimes() {
      assertTrue(Travel.retryStuck(0));
      assertTrue(Travel.retryStuck(2));
      assertFalse(Travel.retryStuck(3));
   }

   /**
    * Thần điện (45): NPC 19's option 3 goes to Hành tinh Kaio (48) only; the way down to Tháp Karin (46), and from there
    * to Rừng Karin (47), is a walk to (100, 576) (MOD DP 250 AutoMap). Up stays the exits.
    */
   @Test
   public void thanDienGoesDownOnFootAndKaioByTheNpc() {
      java.util.Vector from45 = (java.util.Vector)MapLinks.mapLinks.get(new Integer(45));
      int down = 0, kaio = 0;
      for (int i = 0; i < from45.size(); i++) {
         MapStep st = (MapStep)from45.elementAt(i);
         if (st.mapId == 46) {
            down++;
            assertEquals(100, st.pointX);
            assertEquals(576, st.pointY);
            assertEquals(-1, st.npcId);
         }
         if (st.mapId == 48) {
            kaio++;
            assertEquals(19, st.npcId);
         }
      }
      assertEquals(1, down);
      assertEquals(1, kaio);
      java.util.Vector from46 = (java.util.Vector)MapLinks.mapLinks.get(new Integer(46));
      boolean up = false, toKarin = false;
      for (int i = 0; i < from46.size(); i++) {
         MapStep st = (MapStep)from46.elementAt(i);
         up |= st.mapId == 45 && st.pointX < 0;
         toKarin |= st.mapId == 47 && st.pointX == 100;
      }
      assertTrue(up && toKarin);
   }

   /** NPC options are picked by text, the last match from the bottom, spaces and line breaks ignored (MOD DP 250). */
   @Test
   public void npcOptionsArePickedByText() {
      String[] opts = {MapStep.norm("Đến Kaio"), MapStep.norm("Go to Kaio")};
      assertEquals(2, MapStep.pickByText(new String[] {"Nói chuyện", "Mua", "Đến\nKaio"}, opts));
      assertEquals(-1, MapStep.pickByText(new String[] {"Nói chuyện", "Về thần điện"}, opts));
      assertEquals(2, MapStep.pickByText(new String[] {"Go to Kaio", "x", "đến kaio"}, opts));
   }

   /** Event invitations are refused so they do not block the way; any other menu is left alone. */
   @Test
   public void eventInvitationsAreRefused() {
      assertEquals(1, Travel.eventRefuse(new String[] {"Nhận kẹo", "Từ chối nhận kẹo"}));
      assertEquals(0, Travel.eventRefuse(new String[] {"Merry Christmas"}));
      assertEquals(-1, Travel.eventRefuse(new String[] {"Nói chuyện", "Đóng"}));
   }

   /** A hanging map load asks the template again each second, then the zone again after 10 asks. */
   @Test
   public void aHangingMapLoadIsRetried() {
      assertEquals(MapChange.LOAD_NONE, MapChange.loadRetry(-1L, 0L, 0, 5000L));
      assertEquals(MapChange.LOAD_NONE, MapChange.loadRetry(0L, 0L, 0, 900L));
      assertEquals(MapChange.LOAD_TEMPLATE, MapChange.loadRetry(0L, 0L, 0, 1000L));
      assertEquals(MapChange.LOAD_NONE, MapChange.loadRetry(0L, 4500L, 3, 5000L));
      assertEquals(MapChange.LOAD_REJOIN, MapChange.loadRetry(0L, 9000L, 10, 10000L));
   }

   /** MOD DP 250's links: Bill and Ngục tù, Khí Ga, Khiêu chiến Boss, 52 to 181 and back. */
   @Test
   public void theLinksFromModDp250AreThere() {
      int[][] want = {{50, 154}, {154, 155}, {155, 154}, {154, 50}, {155, 166}, {0, 149}, {149, 147}, {153, 165},
         {52, 181}, {181, 52}, {160, 161}, {173, 174}};
      for (int i = 0; i < want.length; i++) {
         assertTrue(want[i][0] + ">" + want[i][1], MapLinks.stepTo(want[i][0], want[i][1]) != null);
      }
      assertTrue(MapLinks.stepTo(50, 154).texts != null);
   }
}
