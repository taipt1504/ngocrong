package nro.hook.item;

import java.util.Hashtable;

import nro.GameCanvas;
import nro.hook.core.Travel;
import nro.hook.core.Body;
import nro.hook.core.GoBackTask;
import nro.hook.core.MoveCore;
import nro.hook.core.Values;
import nro.hook.core.ZoneCore;
import nro.map.TileMap;
import nro.map.MovePoint;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.Npc;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.Menu;
import nro.ui.Panel;

/**
 * "Cất vào rương" from the manager (command {"stash", "380,..."}): walk home (map 21 + planet), open the chest (NPC 3
 * "Rương đồ") as a player taps it, and move every bag stack of the listed items into the chest with the panel's own
 * "Cất" request (GET_ITEM BAG_BOX, Panel.java:5394), one per server reply. Stops when nothing is left, the chest takes
 * no more (no reply in STEP_TIMEOUT_MS) or something fails; then closes the chest and stays at home.
 *
 * Cất đồ vào rương khi đầy túi (stashfull, FEATURES.md 2.5, C9; off by default): while an attack owner (Tàn sát, akb,
 * the event hunter) wants the body, the bag has FREE_AT_MOST free slots or fewer and holds an item worth keeping
 * (ItemGuard.isValuable: stars, a set, +N; never an item that is worn, the bag holds none), the same trip runs by
 * itself as a trip (Body.TRIP, above the attack owners, below HomeHeal): home, the chest, every valuable bag slot into
 * it, then back to the map, the zone (asked only: a feature that picks the zone itself keeps its own, ZoneCore) and the
 * spot it left. Nothing is ever sold or dropped. A chest that takes no more stops it for the session (reported); a trip
 * that moved nothing waits EMPTY_RETRY_MS before the next. Game thread only.
 */
public final class StashTrip {
   private static final String LOCK = "stash";
   private static final int CHEST = 3;
   private static final long STEP_TIMEOUT_MS = 6000L;
   private static final long MOVE_GAP_MS = 700L;

   /** stashfull: the key, and the bag's free slots that start a trip. */
   public static final String[] KEYS = {"stashfull"};
   static final int FREE_AT_MOST = 2;
   /** The bag is looked at this often; a trip that moved nothing waits this long before the next. */
   static final long CHECK_MS = 5000L;
   static final long EMPTY_RETRY_MS = 600000L;

   /** stashfull on. */
   private static boolean auto;
   /** This trip came from stashfull: valuable slots (not ids), and the way back. */
   private static boolean autoTrip;
   /** This automatic trip moves beans (BeanKeeper's Cho đậu with an empty chest), not valuables. */
   private static boolean beanTrip;
   /** On a bean trip: the bean template whose stacks stay in the bag (for Tự ăn đậu), -1 none. */
   private static int keepBean = -1;
   /** The chest took no more on an automatic trip: no automatic trip for the rest of the session. */
   private static boolean chestFull;
   private static long checkedAt;
   private static long retryAt;
   private static int fromMap = -1;
   private static int fromZone = -1;
   private static int fromX;
   private static int fromY;
   private static boolean zoneAsked;

   private static int[] ids = new int[0];
   private static String step = "IDLE";
   private static long stepAt;
   private static String state = "";
   private static int pendingIndex = -1;
   private static int pendingQty;
   private static long lastMoveAt;
   /** Items of the listed ids in the bag when the chest opened: the result is how many left the bag. */
   private static int countAtOpen = -1;

   private StashTrip() {
   }

   public static String get(String key) {
      return Values.bool(auto);
   }

   /** stashfull: off ends an automatic trip under way (Dừng tất cả too) and clears the session's "chest full". */
   public static String set(String key, String value) {
      auto = Values.on(value);
      if (!auto) {
         chestFull = false;
         if (autoTrip && !step.equals("IDLE")) {
            end("dừng");
         }
      }

      return "ok";
   }

   /**
    * Whether an automatic trip starts now. Pure.
    * @param busy a trip or HomeHeal holds the body, dead, loading a map, captcha, or a trip of ours runs
    */
   static boolean due(boolean on, boolean chestFull, int free, int valuable, boolean fighting, boolean busy, long now,
      long retryAt) {
      return on && !chestFull && free <= FREE_AT_MOST && valuable > 0 && fighting && !busy && now >= retryAt;
   }

   private static void autoCheck(long now) {
      if (!auto || now - checkedAt < CHECK_MS) {
         return;
      }

      checkedAt = now;
      Char me = Char.myCharz();
      // a running Go back gives way and goes on after this trip, which brings us back itself (GoBackTask.takeTrip)
      boolean busy = TaiptMod.isMeDead() || Char.isLoadingMap || Char.ischangingMap || GameScr.gI().mobCapcha != null
         || !GoBackTask.tripFree() || Body.busyAt(Body.HOME);
      if (!due(auto, chestFull, Item.getEmptyBagSlotCount(), countValuable(me.arrItemBag), Body.attackOwnerAbove(Body.AK),
         busy, now, retryAt) || !GoBackTask.takeTrip(LOCK)) {
         return;
      }

      autoTrip = true;
      pendingIndex = -1;
      fromMap = TileMap.mapID;
      fromZone = TileMap.zoneID;
      fromX = me.cx;
      fromY = me.cy;
      zoneAsked = false;
      go("TRAVEL");
      state = "túi đầy: về nhà cất đồ";
   }

   /**
    * Cho đậu (BeanKeeper): the chest has no bean left to give, so carry the bag's beans into it, the same automatic
    * trip as stashfull (home, the chest, every bean stack, back to the map, zone and spot). keep: a bean template whose
    * stacks stay in the bag, -1 none. Returns whether the trip started.
    */
   public static boolean beans(int keep) {
      Char me = Char.myCharz();
      if (!step.equals("IDLE") || TaiptMod.isMeDead() || Char.isLoadingMap || Char.ischangingMap
         || GameScr.gI().mobCapcha != null || Body.busyAt(Body.HOME) || !GoBackTask.takeTrip(LOCK)) {
         return false;
      }

      autoTrip = true;
      beanTrip = true;
      keepBean = keep;
      pendingIndex = -1;
      fromMap = TileMap.mapID;
      fromZone = TileMap.zoneID;
      fromX = me.cx;
      fromY = me.cy;
      zoneAsked = false;
      go("TRAVEL");
      state = "cho đậu: về nhà cất đậu vào rương";
      return true;
   }

   /** No trip of ours runs. */
   public static boolean idle() {
      return step.equals("IDLE");
   }

   public static void start(String itemIds) {
      if (!step.equals("IDLE")) {
         state = "need:đang cất đồ";
         return;
      }

      autoTrip = false;
      ids = Values.parseIds(itemIds);
      pendingIndex = -1;
      if (ids.length == 0) {
         state = "need:không có id item";
         return;
      }

      if (!Body.claim(LOCK, Body.TRIP)) {
         state = "need:đang bận " + Body.ownerAt(Body.TRIP);
         return;
      }

      go("TRAVEL");
      state = "go";
   }

   public static String state() {
      return state;
   }

   public static void report(Hashtable h) {
      h.put("stash", state);
   }

   public static void tick() {
      long now = System.currentTimeMillis();
      if (step.equals("IDLE")) {
         autoCheck(now);
         return;
      }

      Char me = Char.myCharz();
      if (TaiptMod.isMeDead() || GameScr.gI().mobCapcha != null) {
         end("need:chết hoặc captcha");
         return;
      }

      if (step.startsWith("BACK")) {
         back(me, now);
         return;
      }

      if (step.equals("TRAVEL")) {
         String r = Travel.to(21 + me.cgender);
         if (r.equals("ok")) {
            go("APPROACH");
         } else if (r.startsWith("need:")) {
            end(r);
         }

         return;
      }

      if (step.equals("APPROACH")) {
         Npc chest = findNpc(CHEST);
         if (chest == null) {
            if (now - stepAt > STEP_TIMEOUT_MS) end("need:không thấy rương ở nhà");
            return;
         }

         if (Math.abs(me.cx - chest.cx) >= 40 || me.currentMovePoint != null) { // the walk's end sends our place
            if (me.currentMovePoint == null) {
               me.currentMovePoint = new MovePoint(chest.cx + (me.cx < chest.cx ? -25 : 25), chest.cy);
            }

            if (now - stepAt > 30000L) end("need:không tới được rương");
            return;
         }

         me.npcFocus = chest;
         Service.gI().openMenu(CHEST);
         go("OPEN");
         return;
      }

      if (step.equals("OPEN")) {
         if (boxOpen()) {
            countAtOpen = countWanted(me.arrItemBag);
            go("MOVE");
            return;
         }

         Menu m = GameCanvas.menu;
         if (m != null && m.showMenu && m.menuItems != null) {
            // the chest may ask first ("Mở rương" ...): take the option that opens it
            for (int i = 0; i < m.menuItems.size(); i++) {
               Command c = (Command)m.menuItems.elementAt(i);
               String t = c.caption != null ? c.caption.toLowerCase() : "";
               if (t.indexOf("rương") >= 0 || t.indexOf("mở") >= 0) {
                  m.menuSelectedItem = i;
                  c.performAction();
                  stepAt = now;
                  return;
               }
            }

            end("need:menu rương không có mục mở rương");
            return;
         }

         if (now - stepAt > STEP_TIMEOUT_MS) end("need:rương không mở");
         return;
      }

      if (step.equals("MOVE")) {
         Item[] bag = me.arrItemBag;
         if (pendingIndex >= 0) {
            Item it = bag != null && pendingIndex < bag.length ? bag[pendingIndex] : null;
            boolean done = it == null || !wanted(it) || it.quantity != pendingQty;
            if (!done) {
               if (now - lastMoveAt > STEP_TIMEOUT_MS) {
                  if (autoTrip && !beanTrip) {
                     chestFull = true; // no automatic trip again this session
                  }

                  moved(result(bag) + " (rương không nhận thêm)");
               }

               return;
            }

            pendingIndex = -1;
         }

         if (now - lastMoveAt < MOVE_GAP_MS) {
            return;
         }

         for (int i = 0; bag != null && i < bag.length; i++) {
            if (bag[i] != null && wanted(bag[i])) {
               pendingIndex = i;
               pendingQty = bag[i].quantity;
               lastMoveAt = now;
               Service.gI().getItem(Panel.BAG_BOX, (byte)i); // the panel's "Cất" on this bag slot
               state = "cất ô " + i;
               return;
            }
         }

         moved(result(bag));
      }
   }

   /** The moves are over: a manual trip stays at home; an automatic one goes back to where it left. */
   private static void moved(String result) {
      if (!autoTrip) {
         end(result);
         return;
      }

      if (GameCanvas.panel != null && GameCanvas.panel.isShow) {
         GameCanvas.panel.hide();
      }

      if (result.startsWith("ok:0/") && !beanTrip) {
         retryAt = System.currentTimeMillis() + EMPTY_RETRY_MS; // nothing went in: not again at once
      }

      state = chestFull ? "need:rương đầy, không cất tự động nữa trong lần vào game này (" + result + ")" : result;
      Travel.stop();
      go("BACK_MAP");
   }

   /** The way back of an automatic trip: the map (Travel), the zone (asked, ZoneCore), the spot (MoveCore). */
   private static void back(Char me, long now) {
      if (step.equals("BACK_MAP")) {
         String r = Travel.to(fromMap);
         if (r.equals("ok")) {
            go("BACK_ZONE");
         } else if (r.startsWith("need:")) {
            end(r);
         }
      } else if (step.equals("BACK_ZONE")) {
         if (TileMap.zoneID == fromZone || zoneAsked && !ZoneCore.busy()) {
            go("BACK_SPOT"); // there, or the zone would not take us: the spot in this one
         } else if (!zoneAsked && !ZoneCore.busy()) {
            zoneAsked = true;
            ZoneCore.join(fromZone, ZoneCore.ASK);
         }
      } else if (TileMap.mapID != fromMap || MoveCore.go(fromX, fromY, 24, now) != MoveCore.MOVING) {
         MoveCore.reset();
         end(state);
      }
   }

   /** "ok:N/M": N items moved to the chest out of M in the bag (the server may merge or reorder stacks). */
   private static String result(Item[] bag) {
      return "ok:" + Math.max(0, countAtOpen - countWanted(bag)) + "/" + countAtOpen;
   }

   private static int countValuable(Item[] bag) {
      int n = 0;
      for (int i = 0; bag != null && i < bag.length; i++) {
         if (bag[i] != null && ItemGuard.isValuable(bag[i])) n++;
      }

      return n;
   }

   private static int countWanted(Item[] bag) {
      int n = 0;
      for (int i = 0; bag != null && i < bag.length; i++) {
         if (bag[i] != null && wanted(bag[i])) n += Math.max(1, bag[i].quantity);
      }

      return n;
   }

   private static boolean wanted(Item it) {
      if (beanTrip) {
         return it.template != null && it.template.type == 6 && it.template.id != keepBean;
      }

      if (autoTrip) {
         return ItemGuard.isValuable(it);
      }

      return it.template != null && contains(ids, it.template.id);
   }

   private static boolean contains(int[] a, int v) {
      for (int i = 0; i < a.length; i++) {
         if (a[i] == v) return true;
      }

      return false;
   }

   private static boolean boxOpen() {
      return GameCanvas.panel != null && GameCanvas.panel.isShow && GameCanvas.panel.type == 2; // Panel.setTypeBox
   }

   private static Npc findNpc(int templateId) {
      for (int i = 0; i < GameScr.vNpc.size(); i++) {
         Npc n = (Npc)GameScr.vNpc.elementAt(i);
         if (n.template != null && n.template.npcTemplateId == templateId) return n;
      }

      return null;
   }

   private static void go(String s) {
      step = s;
      stepAt = System.currentTimeMillis();
   }

   private static void end(String result) {
      if (GameCanvas.panel != null && GameCanvas.panel.isShow) {
         GameCanvas.panel.hide();
      }

      Travel.stop();
      MoveCore.reset();
      if (autoTrip && result.startsWith("need:")) {
         retryAt = System.currentTimeMillis() + EMPTY_RETRY_MS; // a trip that failed is not tried again at once
      }

      step = "IDLE";
      state = result;
      autoTrip = false;
      beanTrip = false;
      Body.release(LOCK);
      GoBackTask.unhold(LOCK);
   }
}
