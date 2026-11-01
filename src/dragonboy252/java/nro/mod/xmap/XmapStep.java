package nro.mod.xmap;

import nro.map.TileMap;
import nro.map.Waypoint;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.PopUp;

public class XmapStep {
   public int mapId;
   public long lastMenuTime;
   public int npcId;
   public int[] menuSelects;
   public int waypointDir;
   public int menuIndex = 0;

   public Waypoint findWaypoint() {
      return this.findWaypoint(0);
   }

   public XmapStep(int targetMapId, int targetNpcId, int[] selects) {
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

   public void process() {
      if (this.menuSelects == null && this.npcId == -1) {
         Waypoint waypoint = this.findWaypoint(this.waypointDir);
         // the player's tap on the exit's name: the stock walk there and the stock map change on arrival
         // (Char.isInWaypoint, or the door's end-of-walk command); no teleport, no charMove of ours. Tapped again only
         // once the walk has ended, so the tap's one stock charMove does not repeat on our clock.
         if (waypoint != null && waypoint.popup != null && waypoint.popup.timeDelay == 0
            && Char.myCharz().currentMovePoint == null) {
            waypoint.popup.doClick(1);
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

   public XmapStep(int targetMapId, int targetNpcId, int[] selects, int dir) {
      this.mapId = targetMapId;
      this.npcId = targetNpcId;
      this.menuSelects = selects;
      this.waypointDir = dir;
   }

   public String getMapName() {
      return TileMap.mapNames[this.mapId];
   }

}
