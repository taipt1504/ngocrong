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
import nro.model.Npc;
import nro.ui.Command;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Map travel (auto map, sell and TDLT trips, walk back): the shortest route over the mod's Xmap links (MapRoute), one
 * step at a time through the mod's step executor (into the exit by MoveCore: a teleport or the stock walk, as mapmove
 * says, then the stock map change; NPC menus), with flying
 * capsules (docs/control-manager/features/auto-map.md):
 * - each kind only when the player allows it ("Phương tiện" of Auto map); special before normal before walking:
 *   capsule 194 (special, unlimited) when there is one, else capsule 193 (normal, used up), each a hop of cost 1, so a
 *   capsule is taken whenever its landing shortens the walk (docs/control-manager/enhance-plan.md 4b);
 * - the landing maps are only known after a capsule was opened; until then a 194 is opened when the walk is long.
 * The mod's own Xmap planner stays off (XMap.isRunning false), so it never opens capsules on its own. Game thread only.
 */
public final class Travel {
   /** Capsule use, bits: special (194) allowed, normal (193) allowed. */
   public static final int CAPSULE_SPECIAL = 1;
   public static final int CAPSULE_NORMAL = 2;

   private static final long TIMEOUT_MS = 180000L;
   /** A capsule list that does not show up in this long: walk instead, no capsule for the rest of the trip. */
   private static final long CAPSULE_WAIT_MS = 5000L;
   /** Without a known landing list, a special capsule is opened to learn it when the walk has this many hops. */
   private static final int LEARN_HOPS = 4;
   private static final int SPECIAL = 194;
   private static final int NORMAL = 193;
   /** The gate NPC is looked for this long after entering 27/28/29 before trying the next of those maps. */
   private static final long NPC_WAIT_MS = 2500L;
   /**
    * The way to the future: Ca Đíc (72; Ca Lích, 38, in older data and in the mod's table) in one of 27 Rừng Bamboo,
    * 28 Rừng dương xỉ, 29 Nam Kamê; his menu has the option that goes there.
    */
   private static final short[] FUTURE_GATES = {72, 38};
   private static final long MENU_WAIT_MS = 4000L;
   /**
    * Still in the same map after this long (and again each time it passes): MoveCore recovers the leg now (jump,
    * climb, other approach, then a teleport when mapmove allows), as the stuck check of a walk would.
    */
   static final long STUCK_MS = 12000L;
   /**
    * A map change the client still waits for (Char.ischangingMap, no map load running) this long has hung: the stock
    * lock is cleared, as the client's own Menu.closeAll does, and the step runs again (docs/control-manager/features/
    * movement.md, WAIT_MAP). Run E1 of bench-2026-11-02.md: 180 s in Nam Kamê with no charMove, no step, MoveCore never
    * stuck (busy), then "quá thời gian"; the flag that held it is inferred, bench.trip shows it from now on.
    */
   static final long CHANGE_WAIT_MS = 20000L;
   private static final boolean TRACE = "true".equals(System.getProperty("nro.farmtrace"));

   private static int capsuleMode = CAPSULE_SPECIAL | CAPSULE_NORMAL;
   /** Landing maps of the last capsule list (map ids). */
   private static int[] capsuleMaps = new int[0];

   private static int target = -1;
   private static long startedAt;
   private static long nextStepAt;
   private static boolean capsuleBlocked;
   private static long capsuleOpenedAt;
   private static int[] lastRoute = new int[0];
   private static boolean lastRouteCapsule;
   /** The game's own TDLT auto-play (GameScr.isAutoPlay) as it was before the trip; held off while travelling. */
   private static boolean autoPlayWas;
   private static boolean autoPlayHeld;
   private static long gateAskedAt;
   /** Maps of 27..29 looked in without finding the gate on this trip (bit per map). */
   private static int gateLooked;
   private static String gateMenu = "";
   private static int mapSeen = -1;
   private static long mapSeenSince;
   private static long escalatedAt;
   /** Since when the client waits for a map change (-1 not), the hung ones cleared, what the trip waits for now. */
   private static long changingSince = -1L;
   private static int unlocks;
   private static String waitFor = "";

   private Travel() {
   }

   /** From the manager: the capsules allowed (bits) and the landing maps known from earlier. */
   public static void configure(int mode, int[] knownCapsuleMaps) {
      capsuleMode = mode & (CAPSULE_SPECIAL | CAPSULE_NORMAL);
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

      if (Body.takenAbove(Body.TRIP)) {
         waitFor = "home";
         return "go"; // eating the chicken at home first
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
         MoveCore.reset();
         gateLooked = 0;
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

      // under TDLT the game's auto-play teleports to a mob every 20 frames and pulls us away from the exit
      if (!autoPlayHeld) {
         autoPlayWas = GameScr.isAutoPlay;
         autoPlayHeld = true;
      }

      GameScr.isAutoPlay = false;
      if (capsuleOpenedAt > 0L) {
         waitFor = "capsule";
         pickCapsuleLanding(mapId, now);
         return "go";
      }

      boolean changing = Char.ischangingMap && !Char.isLoadingMap;
      if (!changing) {
         changingSince = -1L;
      } else if (changingSince < 0L) {
         changingSince = now;
      }

      if (changeHung(now, changingSince, Char.isLoadingMap)) {
         unlock(now);
      }

      if (Char.isLoadingMap || Char.ischangingMap || TaiptMod.isMeDead() || now < nextStepAt) {
         waitFor = Char.isLoadingMap ? "load" : Char.ischangingMap ? "change" : TaiptMod.isMeDead() ? "dead" : "pace";
         return "go";
      }

      waitFor = "step";

      if (TileMap.mapID != mapSeen) {
         mapSeen = TileMap.mapID;
         mapSeenSince = now;
         escalatedAt = now;
      }

      if (overdue(now, mapSeenSince, escalatedAt)) {
         escalatedAt = now;
         MoveCore.escalate(now);
      }

      nextStepAt = now + Math.max(500L, TaiptMod.xmapDelay);
      step(mapId, now);
      if (MoveCore.stuck()) {
         stop();
         return "need:kẹt địa hình ở map " + TileMap.mapID + ", không tới được cổng"
            + (MoveCore.mode == MoveCore.WALK ? " (có thể chọn Di chuyển: Dịch chuyển)" : "");
      }

      if (gateLooked == 7) {
         stop();
         return "need:không thấy Ca Lích ở 27, 28, 29: nhân vật có thể chưa mở được đường tới tương lai";
      }

      return "go";
   }

   /** The client has waited CHANGE_WAIT_MS for a map change (since: -1 not waiting) and no map load runs. */
   static boolean changeHung(long now, long since, boolean loading) {
      return since >= 0L && !loading && now - since >= CHANGE_WAIT_MS;
   }

   /** The stock clear of a hung map change (Menu.closeAll's part of it): keys, the wait dialog, the flag. */
   private static void unlock(long now) {
      if (TRACE) System.out.println("[trip] " + now + " unlock m" + TileMap.mapID + " z" + TileMap.zoneID + " after "
         + (now - changingSince) + " ms");
      Char.ischangingMap = false;
      Char.isLockKey = false;
      nro.ui.InfoDlg.hide();
      changingSince = -1L;
      unlocks++;
      MoveCore.reset();
      nextStepAt = 0L;
   }

   /**
    * Bench: "94 change 23s u1 1:120,168 p0 j0 r0 cm1 lm0 lk1 s1": the target, what the trip waits for (and how long
    * a map change has been waited for), the hung changes cleared, MoveCore's leg; then always (a freeze outside a trip,
    * as E1's under the event hunter, shows too) ischangingMap, isLoadingMap, isLockKey, statusMe.
    */
   static String diag(long now) {
      String flags = "cm" + (Char.ischangingMap ? 1 : 0) + " lm" + (Char.isLoadingMap ? 1 : 0) + " lk"
         + (Char.isLockKey ? 1 : 0) + " s" + Char.myCharz().statusMe;
      if (target < 0) {
         return flags;
      }

      return target + " " + waitFor + (changingSince >= 0L ? " " + (now - changingSince) / 1000L + "s" : "") + " u" + unlocks
         + " " + MoveCore.text() + " " + flags;
   }

   /** STUCK_MS in one map, and STUCK_MS since the last recovery it asked for. */
   static boolean overdue(long now, long inMapSince, long lastEscalated) {
      return now - inMapSince >= STUCK_MS && now - lastEscalated >= STUCK_MS;
   }

   public static void stop() {
      target = -1;
      changingSince = -1L;
      waitFor = "";
      MoveCore.reset();
      capsuleOpenedAt = 0L;
      if (autoPlayHeld) {
         autoPlayHeld = false;
         GameScr.isAutoPlay = autoPlayWas;
      }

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

   /** The gate NPC's last menu, "72: a | b" (Bench). */
   static String gateMenu() {
      return gateMenu;
   }

   public static void report(Hashtable h) {
      h.put("travel.route", routeText());
      h.put("travel.capsule", Values.ids(capsuleMaps));
      h.put("travel.capsuleBag", SPECIAL + ":" + bagCount(SPECIAL) + "," + NORMAL + ":" + bagCount(NORMAL) + ",mode:"
         + capsuleMode + (capsuleBlocked ? ",blocked" : ""));

   }

   private static void step(int mapId, long now) {
      Char me = Char.myCharz();
      int here = TileMap.mapID;
      if (XMap.isFutureMap(mapId) && (here == 27 || here == 28 || here == 29)) {
         // the future is only reached through the gate NPC, who is in one of 27..29: ask him, or look in the next
         // map (the mod's rule). Elsewhere the route already leads to these maps.
         Npc gate = null;
         for (int i = 0; i < FUTURE_GATES.length && gate == null; i++) {
            gate = GameScr.findNPCInMap(FUTURE_GATES[i]);
         }

         if (gate != null) {
            askGate(gate, now);
         } else if (now - mapSeenSince >= NPC_WAIT_MS) {
            // the server only sends him to characters who have opened the way (seen: task 24 had none of 27..29)
            gateLooked |= 1 << here - 27;
            if (gateLooked != 7) {
               go(here != 28 ? 28 : (gateLooked & 4) == 0 ? 29 : 27); // 27 - 28 - 29 in a row
            }
         }

         return;
      }

      MapRoute.Plan p = plan(mapId, true);
      if (p == null) {
         return;
      }

      boolean learn = !p.capsule && shouldLearn(p);
      if (p.capsule || learn) {
         int item = capsuleItem(); // a planned hop or opening one to learn the landing list (shouldLearn)
         if (item > 0) {
            GameCanvas.panel.mapNames = null;
            Service.gI().useItem((byte)0, (byte)1, (byte)-1, (short)item);
            capsuleOpenedAt = now;
            return;
         }
      }

      go(p.maps[1]);
   }

   /** Opens the gate NPC's menu (next to him, as a player would) and picks the option that goes to the future. */
   private static void askGate(Npc gate, long now) {
      int id = gate.template.npcTemplateId;
      if (GameCanvas.menu.showMenu && GameCanvas.menu.menuItems != null && gateAskedAt > 0L) {
         StringBuffer seen = new StringBuffer();
         int pick = -1;
         for (int i = 0; i < GameCanvas.menu.menuItems.size(); i++) {
            Command c = (Command)GameCanvas.menu.menuItems.elementAt(i);
            String t = c.caption != null ? c.caption.replace('\n', ' ') : "";
            seen.append(i > 0 ? " | " : "").append(t);
            if (pick < 0 && t.toLowerCase().indexOf("tương lai") >= 0) {
               pick = i;
            }
         }

         gateMenu = id + ": " + seen;
         GameCanvas.menu.showMenu = false;
         gateAskedAt = 0L;
         if (pick >= 0) {
            Service.gI().confirmMenu((short)id, (byte)pick);
            nextStepAt = now + 3000L;
         } else {
            nextStepAt = now + 30000L; // no such option: the snapshot shows the menu; try again later
         }

         return;
      }

      if (gateAskedAt > 0L && now - gateAskedAt < MENU_WAIT_MS) {
         return;
      }

      Char me = Char.myCharz();
      // up to him by MoveCore (mapmove: a teleport beside him, or the stock walk); the walk's end sends our place
      int r = MoveCore.go(gate.cx + (me.cx < gate.cx ? -25 : 25), gate.cy, 15, now);
      if (r != MoveCore.ARRIVED && Math.abs(me.cx - gate.cx) > 40 || me.currentMovePoint != null) {
         return;
      }

      Char.myCharz().npcFocus = gate; // the server's menu is shown for the focused NPC
      Service.gI().openMenu(id);
      gateAskedAt = now;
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

   /**
    * The landing list is unknown and the walk is long: open a capsule to see it. A normal one (193, "Gói 10 viên
    * Capsule") only when normal capsules are allowed: the list then picks the best landing, or is closed when walking
    * is as short.
    */
   private static boolean shouldLearn(MapRoute.Plan p) {
      return capsuleMaps.length == 0 && !capsuleBlocked && capsuleMode != 0 && p.hops() >= LEARN_HOPS
         && capsuleItem() > 0;
   }

   /** The capsule to open: special if allowed and in the bag, else normal if allowed and in the bag. */
   private static int capsuleItem() {
      if (capsuleBlocked) {
         return 0;
      }

      if ((capsuleMode & CAPSULE_SPECIAL) != 0 && bagCount(SPECIAL) > 0) {
         return SPECIAL;
      }

      return (capsuleMode & CAPSULE_NORMAL) != 0 && bagCount(NORMAL) > 0 ? NORMAL : 0;
   }

   /**
    * The route from here; with a capsule hop (cost 1) when one is allowed and in the bag.
    */
   private static MapRoute.Plan plan(int mapId, boolean withCapsule) {
      Hashtable links = links();
      boolean cold = Char.myCharz().taskMaint.taskId > 30;
      int[] caps = new int[0];
      if (withCapsule && capsuleItem() > 0) {
         caps = capsuleMaps;
      }

      MapRoute.Plan p = MapRoute.route(links, TileMap.mapID, mapId, cold, caps, 1);
      if (p != null) {
         lastRoute = p.maps;
         lastRouteCapsule = p.capsule;
      }

      return p;
   }

   /**
    * One step toward the next map: into the exit by MoveCore (XmapStep.process), then the stock map change; NPC steps
    * open the menu.
    */
   private static void go(int next) {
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
         || mapId >= 92 && mapId <= 103 && taskId <= 24 // Vũ trụ 15: task 24 has no Ca Lích, task 25 has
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
