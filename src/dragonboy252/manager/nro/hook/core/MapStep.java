package nro.hook.core;

import nro.map.TileMap;
import nro.map.Waypoint;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.PopUp;

/**
 * One step out of a map (moved from the mod's XmapStep, FEATURES.md P1.7): into an exit by MoveCore, then the stock map
 * change; or an NPC's menu choices. Game thread only.
 */
public final class MapStep {
   public int mapId;
   public long lastMenuTime;
   public int npcId;
   public int[] menuSelects;
   public int waypointDir;
   public int menuIndex = 0;
   /**
    * NPC steps by text (MOD DP 250 AutoMap.ciq): the option of each menu the NPC shows is the last one whose caption,
    * normalized (norm), is one of these, in Vietnamese, English or Indonesian; null: by position (menuSelects).
    */
   public String[] texts;
   /** When our menu request or pick went out (texts steps). */
   private long textAt;
   /** Menus of this NPC in a row without our option (texts steps): Travel drops the link at MISSES_TO_DROP. */
   public int misses;
   static final int MISSES_TO_DROP = 3;
   /** A step that walks to a point instead of an exit (pointX >= 0): the way down from Thần điện and Tháp Karin. */
   public int pointX = -1;
   public int pointY = -1;

   public Waypoint findWaypoint() {
      return this.findWaypoint(0);
   }

   public MapStep(int targetMapId, int targetNpcId, int[] selects) {
      this(targetMapId, targetNpcId, selects, 0);
   }

   public String getPopupText(PopUp popup) {
      StringBuffer stringbuffer = new StringBuffer();

      for (int i = 0; i < popup.says.length; i++) {
         stringbuffer.append(popup.says[i]).append(" ");
      }

      return stringbuffer.toString().trim();
   }

   public Waypoint findWaypoint(int dir) {
      String s = this.getMapName().toLowerCase().trim();
      Waypoint waypoint = null;
      Waypoint waypoint1 = null;

      for (int i = 0; i < TileMap.vGo.size(); i++) {
         Waypoint waypoint2 = (Waypoint)TileMap.vGo.elementAt(i);
         String s1 = this.getPopupText(waypoint2.popup).toLowerCase().trim();
         boolean flag = s.equals(s1) || s1.indexOf(s) != -1 || s.indexOf(s1) != -1;
         boolean flag1 = dir == 0
            || dir == 1 && waypoint2.maxX < 60
            || dir == 2 && waypoint2.maxX > TileMap.pxw - 60
            || dir == 3 && waypoint2.maxX >= 60 && waypoint2.maxX <= TileMap.pxw - 60;
         if (flag && flag1) {
            return waypoint2;
         }

         if (flag && waypoint == null) {
            waypoint = waypoint2;
         }

         if (flag1 && waypoint1 == null) {
            waypoint1 = waypoint2;
         }
      }

      return waypoint != null ? waypoint : waypoint1;
   }

   /** A step to toMapId by walking to (x, y), where the map has no exit of its own (MOD DP 250 AutoMap.cir). */
   public static MapStep toPoint(int toMapId, int x, int y) {
      MapStep s = new MapStep(toMapId, -1, null, 0);
      s.pointX = x;
      s.pointY = y;
      return s;
   }

   /** A step through an NPC's menus picked by text. */
   public static MapStep byText(int toMapId, int npcId, String[] options) {
      MapStep s = new MapStep(toMapId, npcId, new int[0], 0);
      s.texts = new String[options.length];
      for (int i = 0; i < options.length; i++) s.texts[i] = norm(options[i]);
      return s;
   }

   /** A caption as compared: no line breaks, no spaces, lower case (DP fk.chp). Pure. */
   static String norm(String caption) {
      if (caption == null) return "";
      StringBuffer b = new StringBuffer();
      String t = caption.toLowerCase();
      for (int i = 0; i < t.length(); i++) {
         char c = t.charAt(i);
         if (c != '\n' && c != '\r' && c != '\b' && c != ' ') b.append(c);
      }

      return b.toString();
   }

   /** The last caption (from the end, as DP) that is one of the normalized texts; -1 none. Pure. */
   static int pickByText(String[] captions, String[] normTexts) {
      for (int i = captions.length - 1; i >= 0; i--) {
         String c = norm(captions[i]);
         for (int k = 0; k < normTexts.length; k++) {
            if (c.equals(normTexts[k])) return i;
         }
      }

      return -1;
   }

   /** Texts step: open the NPC's menu (beside him), then pick by text in each menu he shows. */
   private void processText(long now) {
      nro.ui.Menu m = nro.GameCanvas.menu;
      if (m != null && m.showMenu && m.menuItems != null && this.textAt > 0L && now - this.textAt < 6000L) {
         String[] caps = new String[m.menuItems.size()];
         for (int i = 0; i < caps.length; i++) {
            nro.ui.Command c = (nro.ui.Command)m.menuItems.elementAt(i);
            caps[i] = c != null ? c.caption : null;
         }

         int pick = pickByText(caps, this.texts);
         StringBuffer seen = new StringBuffer();
         for (int i = 0; i < caps.length; i++) seen.append(i > 0 ? " | " : "").append(caps[i] != null ? caps[i].replace('\n', ' ') : "");
         System.out.println("[travel] " + now + " npc " + this.npcId + " menu: " + seen + " -> " + pick);
         m.showMenu = false;
         if (pick >= 0) {
            Service.gI().confirmMenu((short)this.npcId, (byte)pick); // the next menu, if any, is picked the same way
            this.textAt = now;
            this.misses = 0;
         } else {
            this.textAt = now - 4000L; // not this menu: ask again in 2 s
            this.misses++; // seen on Vũ trụ 15: NPC 19 in Thần điện (Mr.PôPô) had no "Đến Kaio"
         }

         return;
      }

      if (this.textAt > 0L && now - this.textAt < 6000L) {
         return; // the menu is on its way
      }

      nro.model.Npc npc = GameScr.findNPCInMap((short)this.npcId);
      if (npc == null) {
         return; // Travel drops the link when he stays away (Travel.NPC_WAIT_MS)
      }

      Char me = Char.myCharz();
      if (Math.abs(me.cx - npc.cx) > 60 && MoveCore.go(npc.cx + (me.cx < npc.cx ? -25 : 25), npc.cy, 15, now) == MoveCore.MOVING) {
         return;
      }

      me.npcFocus = npc;
      Service.gI().openMenu(this.npcId);
      this.textAt = now;
   }

   public void process() {
      if (this.texts != null) {
         processText(System.currentTimeMillis());
      } else if (this.pointX >= 0) {
         MoveCore.go(this.pointX, this.pointY, 12, System.currentTimeMillis()); // the stock map change follows there
      } else if (this.menuSelects == null && this.npcId == -1) {
         Waypoint waypoint = this.findWaypoint(this.waypointDir);
         // into the exit by MoveCore (mapmove: one teleport onto its ground, or the stock walk with the stuck
         // recovery); inside it the stock map change starts by itself (Char.isInWaypoint). Then, and for doors, the
         // player's tap on the exit's name: the stock walk there and the stock map change on arrival (the door's
         // end-of-walk command). Tapped again only once the walk has ended, so the tap's one stock charMove does not
         // repeat on our clock. A stuck leg is left to the caller (Travel reports it) and to the stock tap.
         if (waypoint != null && waypoint.popup != null) {
            int[] p = inside(waypoint);
            int r = MoveCore.go(p[0], p[1], 12, System.currentTimeMillis());
            if (r == MoveCore.MOVING) {
               return;
            }

            if (waypoint.popup.timeDelay == 0 && Char.myCharz().currentMovePoint == null) {
               waypoint.popup.doClick(1);
            }
         }
      } else if (this.npcId != -1 && this.menuSelects != null && System.currentTimeMillis() - this.lastMenuTime >= 500L) {
         if (this.menuIndex == 0) {
            Service.gI().openMenu(this.npcId);
         }

         if (this.menuIndex < this.menuSelects.length) {
            Service.gI().confirmMenu((short)this.npcId, (byte)this.menuSelects[this.menuIndex]);
            GameScr.info1.addInfo("Select menu: " + this.menuSelects[this.menuIndex], 0);
            this.menuIndex++;
            this.lastMenuTime = System.currentTimeMillis();
         } else {
            this.menuIndex = 0;
            this.lastMenuTime = System.currentTimeMillis() + 2000L;
         }
      }
   }

   /**
    * The point to stand on inside an exit: 5 px in from the map's edge for side exits (as the mod's old teleport), the
    * middle for the others; at its bottom (the ground under it is MoveCore's).
    */
   static int[] inside(Waypoint w) {
      int x = w.maxX < 60 ? w.maxX - 5 : w.minX > TileMap.pxw - 60 ? w.minX + 5 : (w.minX + w.maxX) / 2;
      return new int[]{Math.max(w.minX, Math.min(w.maxX, x)), w.maxY};
   }

   public MapStep(int targetMapId, int targetNpcId, int[] selects, int dir) {
      this.mapId = targetMapId;
      this.npcId = targetNpcId;
      this.menuSelects = selects;
      this.waypointDir = dir;
   }

   public String getMapName() {
      return TileMap.mapNames[this.mapId];
   }

}
