package nro.hook.core;

import nro.GameCanvas;
import nro.map.MovePoint;
import nro.model.Char;
import nro.model.Npc;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.Menu;

/**
 * Getting into an NPC's shop the way a player does: travel to the map, walk up to the NPC, open its menu, tap the
 * option labelled "Cửa hàng", wait for the shop. One instance per trip; step() is called every tick on the game
 * thread and returns "go" while working, "ok" when the shop is open, or "need:<why>".
 */
public final class ShopVisit {
   private static final long STEP_TIMEOUT_MS = 6000L;

   private final int mapId;
   private final int npcId;
   private String step = "TRAVEL";
   private long stepAt = System.currentTimeMillis();

   public ShopVisit(int mapId, int npcId) {
      this.mapId = mapId;
      this.npcId = npcId;
   }

   public String step() {
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (step.equals("TRAVEL")) {
         String r = Travel.to(mapId);
         if (r.equals("ok")) {
            go("APPROACH", now);
            return "go";
         }

         return r;
      }

      if (step.equals("APPROACH")) {
         Npc npc = findNpc(npcId);
         if (npc == null) {
            return "need:không thấy NPC " + npcId;
         }

         if (Math.abs(me.cx - npc.cx) >= 40 || me.currentMovePoint != null) { // the walk's end sends our place
            if (me.currentMovePoint == null) {
               me.currentMovePoint = new MovePoint(npc.cx + (me.cx < npc.cx ? -25 : 25), npc.cy);
            }

            return now - stepAt > 30000L ? "need:không tới được NPC " + npcId : "go";
         }

         me.npcFocus = npc;
         Service.gI().openMenu(npcId);
         go("MENU", now);
         return "go";
      }

      if (step.equals("MENU")) {
         Menu m = GameCanvas.menu;
         if (m != null && m.showMenu && m.menuItems != null) {
            for (int i = 0; i < m.menuItems.size(); i++) {
               Command c = (Command)m.menuItems.elementAt(i);
               if (c.caption != null && c.caption.toLowerCase().indexOf("cửa hàng") >= 0) {
                  m.menuSelectedItem = i;
                  c.performAction(); // the player's tap on "Cửa hàng"
                  go("SHOP", now);
                  return "go";
               }
            }

            return "need:menu NPC " + npcId + " không có \"Cửa hàng\"";
         }

         return now - stepAt > STEP_TIMEOUT_MS ? "need:NPC " + npcId + " không mở menu" : "go";
      }

      if (GameCanvas.panel != null && GameCanvas.panel.isShow && GameCanvas.panel.typeShop == 0) {
         return "ok";
      }

      return now - stepAt > STEP_TIMEOUT_MS ? "need:shop không mở" : "go";
   }

   public static void close() {
      if (GameCanvas.panel != null && GameCanvas.panel.isShow) {
         GameCanvas.panel.hide();
      }
   }

   private void go(String s, long now) {
      step = s;
      stepAt = now;
   }

   static Npc findNpc(int templateId) {
      for (int i = 0; i < GameScr.vNpc.size(); i++) {
         Npc n = (Npc)GameScr.vNpc.elementAt(i);
         if (n.template != null && n.template.npcTemplateId == templateId) return n;
      }

      return null;
   }
}
