package nro.hook.core;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.Npc;
import nro.ui.Command;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Map travel (auto map, sell and TDLT trips, Go back): the shortest route over the map links (MapLinks, MapRoute), one
 * step at a time (MapStep: into the exit by MoveCore, a teleport or the stock walk as mapmove says, then the stock map
 * change; NPC menus), with flying
 * capsules (docs/control-manager/features/auto-map.md):
 * - each kind only when the player allows it ("Phương tiện" of Auto map); special before normal before walking:
 *   capsule 194 (special, unlimited) when there is one, else capsule 193 (normal, used up), each a hop of cost 1, so a
 *   capsule is taken whenever its landing shortens the walk (docs/control-manager/enhance-plan.md 4b);
 * - the landing maps are only known after a capsule was opened; until then a 194 is opened when the walk is long.
 * The one map planner (the mod's XMap planner is gone, FEATURES.md P1.7). Game thread only.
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
   /** Between two steps in the same map (MOD DP 250 tries the step again after about 1 s). */
   static final long STEP_GAP_MS = 1000L;
   /** NPC links whose NPC did not show in NPC_WAIT_MS this session, "from>to" (MOD DP 250 removes them and replans). */
   private static final Hashtable deadLinks = new Hashtable();
   private static boolean noRoute;

   private static int capsuleMode = CAPSULE_SPECIAL | CAPSULE_NORMAL;
   /** Landing maps of the last capsule list (map ids). */
   private static int[] capsuleMaps = new int[0];

   private static int target = -1;
   /** Maps the server refused this session ("Bạn chưa thể đến khu vực này": the main task has not opened them). */
   private static final Hashtable refused = new Hashtable();
   /** Refusal weight per map (refusal), blocked at 2. */
   private static final Hashtable refusals = new Hashtable();
   private static int lastNext = -1;
   private static long lastGoAt;
   private static boolean wired;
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
   /**
    * Fresh legs tried after MoveCore gave up on an exit in this map. A stuck leg that a new one gets past: map 93 on
    * Vũ trụ 15 (2026-11-08) stopped a trip with "kẹt địa hình" that the next goto from the same spot walked through.
    */
   private static int stuckRetries;
   static final int STUCK_RETRIES = 3;
   private static long escalatedAt;
   /** What the trip waits for now. */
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
      wire();
      if (TileMap.mapID == mapId && !Char.isLoadingMap) {
         stop();
         return "ok";
      }

      if (Body.takenAbove(Body.TRIP)) {
         waitFor = "home";
         return "go"; // eating the chicken at home first
      }

      if (target != mapId) {
         String locked = refused.containsKey(new Integer(mapId)) ? "map " + mapId + " server chưa cho vào (nhiệm vụ)"
            : locked(mapId, me.taskMaint.taskId);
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

      // a map change waited for 20 s with no map loading is cleared (MapChange); the step then runs again. Run E1:
      // 180 s in Nam Kamê with no charMove, no step, MoveCore never stuck (busy), then "quá thời gian"
      if (MapChange.guard(now, "trip")) {
         MoveCore.reset();
         nextStepAt = 0L;
      }

      if (Char.isLoadingMap || Char.ischangingMap || TaiptMod.isMeDead() || now < nextStepAt) {
         waitFor = Char.isLoadingMap ? "load" : Char.ischangingMap ? "change" : TaiptMod.isMeDead() ? "dead" : "pace";
         return "go";
      }

      waitFor = "step";

      if (TileMap.mapID != mapSeen) {
         mapSeen = TileMap.mapID;
         mapSeenSince = now;
         stuckRetries = 0;
         escalatedAt = now;
         nextStepAt = now + TaiptMod.xmapDelay; // "Delay load map" after the map loaded (MOD DP 250: 1000 ms, min 100)
         return "go";
      }

      if (overdue(now, mapSeenSince, escalatedAt)) {
         escalatedAt = now;
         MoveCore.escalate(now);
      }

      nextStepAt = now + STEP_GAP_MS;
      noRoute = false;
      step(mapId, now);
      if (noRoute) {
         stop();
         return "need:không có đường tới map " + mapId;
      }

      if (MoveCore.stuck() && retryStuck(stuckRetries)) {
         stuckRetries++;
         MoveCore.reset(); // a new leg: its walk, jumps and recoveries start over
         nextStepAt = now + 1500L;
         return "go";
      }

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

   /**
    * Bench: "94 change 23s u1 1:120,168 p0 j0 r0 cm1 lm0 lk1 s1": the target, what the trip waits for (and how long
    * a map change has been waited for), the hung changes cleared, MoveCore's leg; then always (a freeze outside a trip,
    * as E1's under the event hunter, shows too) ischangingMap, isLoadingMap, isLockKey, statusMe. Outside a trip:
    * "change 23s u1 cm1 lm0 lk1 s1" (MapChange's wait and clears, of whichever mod looked).
    */
   static String diag(long now) {
      String flags = "cm" + (Char.ischangingMap ? 1 : 0) + " lm" + (Char.isLoadingMap ? 1 : 0) + " lk"
         + (Char.isLockKey ? 1 : 0) + " s" + Char.myCharz().statusMe;
      long waited = MapChange.waited(now);
      String change = (waited >= 0L ? " " + waited / 1000L + "s" : "") + " u" + MapChange.unlocks();
      if (target < 0) {
         return (waited >= 0L ? "change" + change : change.trim()) + " " + flags;
      }

      return target + " " + waitFor + change + " " + MoveCore.text() + " " + flags;
   }

   /** STUCK_MS in one map, and STUCK_MS since the last recovery it asked for. */
   static boolean overdue(long now, long inMapSince, long lastEscalated) {
      return now - inMapSince >= STUCK_MS && now - lastEscalated >= STUCK_MS;
   }

   public static void stop() {
      target = -1;
      waitFor = "";
      MoveCore.reset();
      capsuleOpenedAt = 0L;
      if (autoPlayHeld) {
         autoPlayHeld = false;
         GameScr.isAutoPlay = autoPlayWas;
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
      if (MapLinks.isFutureMap(mapId) && (here == 27 || here == 28 || here == 29)) {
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
         noRoute = true; // a link dropped on the way (no NPC, no option) left no other way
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

      MapStep st = MapLinks.stepTo(TileMap.mapID, p.maps[1]);
      if (st != null && st.misses >= MapStep.MISSES_TO_DROP) {
         st.misses = 0;
         deadLinks.put(TileMap.mapID + ">" + p.maps[1], Boolean.TRUE); // his menu has no such option for us
         System.out.println("[travel] " + now + " npc " + st.npcId + " has no option to " + p.maps[1] + ": link dropped");
         return;
      }

      if (st != null && st.npcId >= 0 && GameScr.findNPCInMap((short)st.npcId) == null) {
         if (now - mapSeenSince >= NPC_WAIT_MS) {
            deadLinks.put(TileMap.mapID + ">" + p.maps[1], Boolean.TRUE); // he is not here: another way
            System.out.println("[travel] " + now + " npc " + st.npcId + " missing in map " + TileMap.mapID + ": link to "
               + p.maps[1] + " dropped");
         }

         return;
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
      Hashtable blocked = blocked(Char.myCharz().taskMaint.taskId);
      int walk = MapRoute.hops(links, TileMap.mapID, mapId, cold, blocked);
      int best = -1;
      int bestHops = walk < 0 ? Integer.MAX_VALUE : walk;
      for (int i = 0; i < ids.length; i++) {
         if (ids[i] < 0 || ids[i] == TileMap.mapID) {
            continue;
         }

         int h = MapRoute.hops(links, ids[i], mapId, cold, blocked);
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

      MapRoute.Plan p = MapRoute.route(links, TileMap.mapID, mapId, cold, caps, 1, blocked(Char.myCharz().taskMaint.taskId));
      if (p != null) {
         lastRoute = p.maps;
         lastRouteCapsule = p.capsule;
      }

      return p;
   }

   /**
    * One step toward the next map: into the exit by MoveCore (MapStep.process), then the stock map change; NPC steps
    * open the menu.
    */
   private static void go(int next) {
      lastNext = next;
      lastGoAt = System.currentTimeMillis();
      MapLinks.goToNextMap(next);
   }

   /** Whether a leg MoveCore gave up on is tried again from a fresh start (STUCK_RETRIES per map). Pure. */
   static boolean retryStuck(int retries) {
      return retries < STUCK_RETRIES;
   }

   /**
    * The maps no route may cross for this main task: the ranges locked() knows, and the maps the server refused this
    * session. A map that is neither is tried; a refusal is learnt (wire) and the route is planned again around it.
    */
   static Hashtable blocked(int taskId) {
      Hashtable b = new Hashtable();
      for (int m = 0; m < 220; m++) {
         if (locked(m, taskId) != null) b.put(new Integer(m), Boolean.TRUE);
      }

      for (Enumeration e = refused.keys(); e.hasMoreElements();) {
         b.put(e.nextElement(), Boolean.TRUE);
      }

      return b;
   }

   /** The server's "chưa thể đến khu vực này" right after a hop of ours: that map is closed to this character. */
   private static void wire() {
      if (wired) {
         return;
      }

      wired = true;
      EventBus.listen(EventBus.SERVER_TEXT, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            int w = refusal(String.valueOf(e.obj), System.currentTimeMillis() - lastGoAt);
            if (w > 0 && lastNext >= 0) {
               Integer key = new Integer(lastNext);
               int n = (refusals.get(key) != null ? ((Integer)refusals.get(key)).intValue() : 0) + w;
               refusals.put(key, new Integer(n));
               if (n >= 2) refused.put(key, Boolean.TRUE);
               System.out.println("[travel] " + System.currentTimeMillis() + " server refused map " + lastNext + " (" + n + "): " + e.obj);
            }
         }
      });
   }

   /**
    * How much the server's text within 5 s of our hop says the map is closed to us: 2 for "chưa thể đến khu vực" (not
    * yet: the main task), 1 for "không thể đến khu vực" (also said when we did not stand in the exit), 0 otherwise. A
    * map is blocked at 2. Pure.
    */
   static int refusal(String text, long sinceHop) {
      String t = text.toLowerCase();
      if (sinceHop >= 5000L) return 0;
      if (t.indexOf("chưa thể đến khu vực") >= 0) return 2;
      return t.indexOf("thể đến khu vực") >= 0 ? 1 : 0;
   }

   /** The links as map id -> reachable map ids, with the per-planet return link from map 84. */
   private static Hashtable links() {
      Integer m84 = new Integer(84);
      Vector back = new Vector();
      // Siêu thị's NPC 10 offers only the way to the player's own planet ("Đến Namếc" alone for a Namek, seen
      // 2026-11-08): option 0. Picking option cgender left a Namek stuck in 84.
      back.addElement(new MapStep(24 + Char.myCharz().cgender, 10, new int[]{0}));
      MapLinks.mapLinks.put(m84, back); // the way back from 84 depends on the planet: set before each step
      Hashtable out = new Hashtable();
      for (Enumeration e = MapLinks.mapLinks.keys(); e.hasMoreElements(); ) {
         Integer k = (Integer)e.nextElement();
         Vector v = (Vector)MapLinks.mapLinks.get(k);
         int[] n = new int[v.size()];
         int c = 0;
         for (int i = 0; i < n.length; i++) {
            int to = ((MapStep)v.elementAt(i)).mapId;
            if (!deadLinks.containsKey(k + ">" + to)) n[c++] = to;
         }

         int[] kept = new int[c];
         System.arraycopy(n, 0, kept, 0, c);
         out.put(k, kept);
      }

      return out;
   }

   /** Khóa đổi map (maplock, MOD DP 250): the client does not change map by itself at an exit, except on our trips. */
   public static boolean mapLock;

   /** Whether the stock map change at an exit is held (maplock on and no trip of ours). */
   public static boolean mapLocked() {
      return mapLock && target < 0;
   }

   /** Event invitations that block the way (MOD DP 250 "Bỏ qua CMD sự kiện"), as normalized captions. */
   static final String[] EVENT_REFUSE = {"từchốinhậnkẹo", "refusecandy", "tolakpermen", "chúcmừnggiángsinh",
      "merrychristmas"};

   /** An event's NPC menu is open: its refusing option, else -1. Pure. */
   static int eventRefuse(String[] captions) {
      return MapStep.pickByText(captions, EVENT_REFUSE);
   }

   /** Every frame: answers an event invitation with its refusing option, as MOD DP 250 does. */
   public static void declineEvents() {
      nro.ui.Menu m = GameCanvas.menu;
      if (m == null || !m.showMenu || m.menuItems == null) return;
      String[] caps = new String[m.menuItems.size()];
      for (int i = 0; i < caps.length; i++) {
         Command c = (Command)m.menuItems.elementAt(i);
         caps[i] = c != null ? c.caption : null;
      }

      int pick = eventRefuse(caps);
      if (pick >= 0) {
         m.menuSelectedItem = pick;
         ((Command)m.menuItems.elementAt(pick)).performAction();
      }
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
