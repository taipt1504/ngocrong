package nro.hook.item;

import java.util.Hashtable;

import nro.GameCanvas;
import nro.hook.core.Travel;
import nro.hook.core.Body;
import nro.hook.core.Values;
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
 * no more (no reply in STEP_TIMEOUT_MS) or something fails; then closes the chest and stays at home. Game thread only.
 */
public final class StashTrip {
   private static final String LOCK = "stash";
   private static final int CHEST = 3;
   private static final long STEP_TIMEOUT_MS = 6000L;
   private static final long MOVE_GAP_MS = 700L;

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

   public static void start(String itemIds) {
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
      if (step.equals("IDLE")) {
         return;
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (TaiptMod.isMeDead() || GameScr.gI().mobCapcha != null) {
         end("need:chết hoặc captcha");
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
               if (now - lastMoveAt > STEP_TIMEOUT_MS) end(result(bag) + " (rương không nhận thêm)");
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

         end(result(bag));
      }
   }

   /** "ok:N/M": N items moved to the chest out of M in the bag (the server may merge or reorder stacks). */
   private static String result(Item[] bag) {
      return "ok:" + Math.max(0, countAtOpen - countWanted(bag)) + "/" + countAtOpen;
   }

   private static int countWanted(Item[] bag) {
      int n = 0;
      for (int i = 0; bag != null && i < bag.length; i++) {
         if (bag[i] != null && wanted(bag[i])) n += Math.max(1, bag[i].quantity);
      }

      return n;
   }

   private static boolean wanted(Item it) {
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
      step = "IDLE";
      state = result;
      Body.release(LOCK);
   }
}
