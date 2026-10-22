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
}
