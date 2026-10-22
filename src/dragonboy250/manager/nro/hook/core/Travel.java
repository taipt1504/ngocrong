package nro.hook.core;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.xmap.XMap;
import nro.mod.xmap.XmapStep;
import nro.model.Char;
import nro.model.Item;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Map travel (auto map, sell and TDLT trips, walk back): the shortest route over the mod's Xmap links (MapRoute), one
 * step at a time through the mod's step executor (teleport to the exit, NPC menus), with flying
 * capsules (docs/control-manager/features/auto-map.md):
 * - capsule 194 (special, unlimited) is a hop of cost 1;
 * - capsule 193 (normal, used up) only when allowed and the known landing maps save at least normalSaveHops;
 * - the landing maps are only known after a capsule was opened; until then a 194 is opened when the walk is long.
 * The mod's own Xmap planner stays off (XMap.isRunning false), so it never opens capsules on its own. Game thread only.
 */
public final class Travel {
   /** Capsule use: none, special (194) only, special or normal (193). */
   public static final int CAPSULE_NONE = 0;
   public static final int CAPSULE_SPECIAL = 1;
   public static final int CAPSULE_ANY = 2;

   private static final long TIMEOUT_MS = 180000L;
   /** A capsule list that does not show up in this long: walk instead, no capsule for the rest of the trip. */
   private static final long CAPSULE_WAIT_MS = 5000L;
   /** Without a known landing list, a special capsule is opened to learn it when the walk has this many hops. */
   private static final int LEARN_HOPS = 4;
   private static final int SPECIAL = 194;
   private static final int NORMAL = 193;
   /** Still in the same map after this long: walk to the exit with the mod's path finder instead of its popup click. */
   private static final long STUCK_MS = 12000L;

   private static int capsuleMode = CAPSULE_SPECIAL;
   private static int normalSaveHops = 4;
   /** Landing maps of the last capsule list (map ids). */
   private static int[] capsuleMaps = new int[0];

   private static int target = -1;
   private static long startedAt;
   private static long nextStepAt;
   private static boolean capsuleBlocked;
   private static long capsuleOpenedAt;
   private static int[] lastRoute = new int[0];
   private static int stepMap = -1;
   private static long stepMapSince;
   private static boolean lastRouteCapsule;

   private Travel() {
   }

   /** From the manager: capsule mode, the saving a normal capsule needs, and the landing maps known from earlier. */
   public static void configure(int mode, int saveHops, int[] knownCapsuleMaps) {
      capsuleMode = Math.max(CAPSULE_NONE, Math.min(CAPSULE_ANY, mode));
      normalSaveHops = Math.max(1, saveHops);
      if (knownCapsuleMaps != null && knownCapsuleMaps.length > 0) {
         capsuleMaps = knownCapsuleMaps;
      }
   }

   /** @return "ok" when in the map, "go" while travelling, or "need:<why>" */
   public static String to(int mapId) {
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (TileMap.mapID == mapId && !Char.isLoadingMap) {
         stop();
         return "ok";
      }

      if (target != mapId) {
         String locked = locked(mapId, me.taskMaint.taskId);
         if (locked != null) {
            return "need:" + locked;
         }

         if (plan(mapId, false) == null) {
            return "need:không có đường tới map " + mapId;
         }

         target = mapId;
         startedAt = now;
         nextStepAt = 0L;
         capsuleBlocked = false;
         capsuleOpenedAt = 0L;
      }

      if (now - startedAt > TIMEOUT_MS) {
         stop();
         return "need:quá thời gian đi tới map " + mapId;
      }

      if (XMap.isRunning) {
         XMap.finish(); // one planner: ours
      }

      if (capsuleOpenedAt > 0L) {
         pickCapsuleLanding(mapId, now);
         return "go";
      }

      if (Char.isLoadingMap || Char.ischangingMap || TaiptMod.isMeDead() || now < nextStepAt) {
         return "go";
      }

      nextStepAt = now + Math.max(500L, TaiptMod.xmapDelay);
      step(mapId, now);
      return "go";
   }

   public static void stop() {
      target = -1;
      capsuleOpenedAt = 0L;
      if (XMap.isRunning) {
         XMap.finish();
      }
   }

   /** "21>0>1>2" of the current route, "*" before a capsule hop; "" when not travelling. */
   public static String routeText() {
      if (target < 0) {
         return "";
      }

      StringBuffer b = new StringBuffer();
      for (int i = 0; i < lastRoute.length; i++) {
         b.append(i == 0 ? "" : i == 1 && lastRouteCapsule ? ">*" : ">").append(lastRoute[i]);
      }

      return b.toString();
   }

   public static void report(Hashtable h) {
      h.put("travel.route", routeText());
      h.put("travel.capsule", Values.ids(capsuleMaps));
   }

   private static void step(int mapId, long now) {
      Char me = Char.myCharz();
      int here = TileMap.mapID;
      if (XMap.isFutureMap(mapId) && !XMap.isFutureMap(here) && GameScr.findNPCInMap((short)38) == null) {
         // the future is reached through the time machine NPC of maps 27..29 (the mod's own rule)
         go(here == 27 || here == 29 ? 28 : here == 28 ? (me.cx < TileMap.pxw / 2 ? 29 : 27) : 27);
         return;
      }

      MapRoute.Plan p = plan(mapId, true);
      if (p == null) {
         return;
      }

      if (p.capsule || shouldLearn(p)) {
         int item = capsuleItem(p.capsule);
         if (item > 0) {
            GameCanvas.panel.mapNames = null;
            Service.gI().useItem((byte)0, (byte)1, (byte)-1, (short)item);
            capsuleOpenedAt = now;
            return;
         }
      }

      go(p.maps[1]);
   }

   /** The capsule list is open: fly to its best landing map, or close it when walking is as short. */
   private static void pickCapsuleLanding(int mapId, long now) {
      String[] names = GameCanvas.panel.mapNames;
      if (names == null) {
         if (now - capsuleOpenedAt > CAPSULE_WAIT_MS) {
            capsuleOpenedAt = 0L;
            capsuleBlocked = true;
         }

         return;
      }

      capsuleOpenedAt = 0L;
      int[] ids = new int[names.length];
      for (int i = 0; i < names.length; i++) {
         ids[i] = mapIdByName(names[i]);
      }

      learn(ids);
      Hashtable links = links();
      boolean cold = Char.myCharz().taskMaint.taskId > 30;
      int walk = MapRoute.hops(links, TileMap.mapID, mapId, cold);
      int best = -1;
      int bestHops = walk < 0 ? Integer.MAX_VALUE : walk;
      for (int i = 0; i < ids.length; i++) {
         if (ids[i] < 0 || ids[i] == TileMap.mapID) {
            continue;
         }

         int h = MapRoute.hops(links, ids[i], mapId, cold);
         if (h >= 0 && 1 + h < bestHops) {
            bestHops = 1 + h;
            best = i;
         }
      }

      if (best >= 0) {
         Service.gI().requestMapSelect(best);
      } else {
         GameCanvas.panel.hide();
         capsuleBlocked = true; // nothing better than walking from here
      }
   }

   private static void learn(int[] ids) {
      int n = 0;
      for (int i = 0; i < ids.length; i++) {
         if (ids[i] >= 0) n++;
      }

      int[] known = new int[n];
      n = 0;
      for (int i = 0; i < ids.length; i++) {
         if (ids[i] >= 0) known[n++] = ids[i];
      }

      if (known.length > 0) {
         capsuleMaps = known;
      }
   }

   private static boolean shouldLearn(MapRoute.Plan p) {
      return capsuleMaps.length == 0 && !capsuleBlocked && capsuleMode != CAPSULE_NONE && p.hops() >= LEARN_HOPS
         && bagCount(SPECIAL) > 0;
   }

   /** The capsule to open: special if there is one; normal only for a planned hop and when allowed. */
   private static int capsuleItem(boolean planned) {
      if (capsuleBlocked || capsuleMode == CAPSULE_NONE) {
         return 0;
      }

      if (bagCount(SPECIAL) > 0) {
         return SPECIAL;
      }

      return planned && capsuleMode == CAPSULE_ANY && bagCount(NORMAL) > 0 ? NORMAL : 0;
   }

   /**
    * The route from here; with capsule hops when usable now: cost 1 for a special capsule, normalSaveHops for a
    * normal one (so it is only taken when it saves that many hops).
    */
   private static MapRoute.Plan plan(int mapId, boolean withCapsule) {
      Hashtable links = links();
      boolean cold = Char.myCharz().taskMaint.taskId > 30;
      int[] caps = new int[0];
      int cost = 1;
      if (withCapsule && !capsuleBlocked && capsuleMode != CAPSULE_NONE) {
         if (bagCount(SPECIAL) > 0) {
            caps = capsuleMaps;
         } else if (capsuleMode == CAPSULE_ANY && bagCount(NORMAL) > 0) {
            caps = capsuleMaps;
            cost = normalSaveHops;
         }
      }

      MapRoute.Plan p = MapRoute.route(links, TileMap.mapID, mapId, cold, caps, cost);
      if (p != null) {
         lastRoute = p.maps;
         lastRouteCapsule = p.capsule;
      }

      return p;
   }

   /**
    * One step toward the next map: first the mod's teleport to the exit and change map (move type 1, what its J/K/L
    * keys do); if that leaves us in the same map for STUCK_MS (no exit found, or the server pulls us back), the mod's
    * path walk to the exit (move type 2). NPC steps open the menu either way.
    */
   private static void go(int next) {
      long now = System.currentTimeMillis();
      if (stepMap != TileMap.mapID) {
         stepMap = TileMap.mapID;
         stepMapSince = now;
      }

      TaiptMod.xmapMoveType = (byte)(now - stepMapSince < STUCK_MS ? 1 : 2);
      XMap.goToNextMap(next);
   }

   /** The mod's links as map id -> reachable map ids, with its per-planet return link from map 84. */
   private static Hashtable links() {
      Integer m84 = new Integer(84);
      Vector back = new Vector();
      back.addElement(new XmapStep(24 + Char.myCharz().cgender, 10, new int[]{Char.myCharz().cgender}));
      XMap.mapLinks.put(m84, back); // what XMap.moveTowardMap sets before each step
      Hashtable out = new Hashtable();
      for (Enumeration e = XMap.mapLinks.keys(); e.hasMoreElements(); ) {
         Integer k = (Integer)e.nextElement();
         Vector v = (Vector)XMap.mapLinks.get(k);
         int[] n = new int[v.size()];
         for (int i = 0; i < n.length; i++) {
            n[i] = ((XmapStep)v.elementAt(i)).mapId;
         }

         out.put(k, n);
      }

      return out;
   }

   /** Why the map cannot be reached yet (task progress, as the mod checks), or null. */
   static String locked(int mapId, int taskId) {
      if ((mapId == 84 || mapId == 104) && taskId <= 15
         || mapId >= 92 && mapId <= 103 && taskId <= 21
         || mapId >= 105 && mapId <= 110 && taskId <= 24
         || mapId >= 131 && mapId <= 133 && taskId <= 21) {
         return "map " + mapId + " cần làm nhiệm vụ trước";
      }

      return null;
   }

   private static int mapIdByName(String name) {
      if (name == null || TileMap.mapNames == null) {
         return -1;
      }

      String n = name.trim();
      for (int i = 0; i < TileMap.mapNames.length; i++) {
         if (n.equals(TileMap.mapNames[i])) return i;
      }

      for (int i = 0; i < TileMap.mapNames.length; i++) {
         if (TileMap.mapNames[i] != null && TileMap.mapNames[i].length() > 0 && n.indexOf(TileMap.mapNames[i]) >= 0) {
            return i;
         }
      }

      return -1;
   }

   private static int bagCount(int templateId) {
      Item[] bag = Char.myCharz().arrItemBag;
      int n = 0;
      for (int i = 0; bag != null && i < bag.length; i++) {
         if (bag[i] != null && bag[i].template.id == templateId) n += Math.max(1, bag[i].quantity);
      }

      return n;
   }
}
