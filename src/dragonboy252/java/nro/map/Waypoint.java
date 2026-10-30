package nro.map;

import nro.GameCanvas;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.InfoDlg;
import nro.ui.PopUp;
import nro.util.Res;

public final class Waypoint implements IActionListener {
   public short minX;
   public short minY;
   public short maxX;
   public short maxY;
   public boolean isEnter;
   public boolean isOffline;
   public PopUp popup;

   public final void perform(int idAction, Object p) {
      switch (idAction) {
         case 1:
            idAction = (this.minX + this.maxX) / 2;
            int i = this.maxY;
            if (this.maxY > this.minY + 24) {
               i = (this.minY + this.maxY) / 2;
            }

            GameScr.gI().auto = 0;
            Char.myCharz().currentMovePoint = new MovePoint(idAction, i);
            Char.myCharz().cdir = Char.myCharz().cx - Char.myCharz().currentMovePoint.xEnd > 0 ? -1 : 1;
            Service.gI().charMove();
            return;
         case 2:
            GameScr.gI().auto = 0;
            if (Char.myCharz().isInEnterOfflinePoint() != null) {
               Service.gI().charMove();
               InfoDlg.showWait();
               Service.gI().getMapOffline();
               Char.ischangingMap = true;
               return;
            } else if (Char.myCharz().isInEnterOnlinePoint() != null) {
               Service.gI().charMove();
               Service.gI().requestChangeMap();
               Char.isLockKey = true;
               Char.ischangingMap = true;
               GameCanvas.clearKeyHold();
               GameCanvas.clearKeyPressed();
               InfoDlg.showWait();
               return;
            } else {
               idAction = (this.minX + this.maxX) / 2;
               short short1 = this.maxY;
               Char.myCharz().currentMovePoint = new MovePoint(idAction, short1);
               Char.myCharz().cdir = Char.myCharz().cx - Char.myCharz().currentMovePoint.xEnd > 0 ? -1 : 1;
               Char.myCharz().endMovePointCommand = new Command((String)null, this, 2, null);
            }
      }
   }

   public Waypoint(short left, short top, short right, short bottom, boolean isEnterPoint, boolean isOfflinePoint, String popupText) {
      this.minX = left;
      this.minY = top;
      this.maxX = right;
      this.maxY = bottom;
      popupText = Res.changeString(popupText);
      this.isEnter = isEnterPoint;
      this.isOffline = isOfflinePoint;
      if ((TileMap.mapID != 21 && TileMap.mapID != 22 && TileMap.mapID != 23 || this.minX < 0 || this.minX > 24)
         && (
            (TileMap.mapID != 0 || Char.myCharz().cgender == 0)
                  && (TileMap.mapID != 7 || Char.myCharz().cgender == 1)
                  && (TileMap.mapID != 14 || Char.myCharz().cgender == 2)
               || !isOfflinePoint
         )) {
         if (!TileMap.isInAirMap() && TileMap.mapID != 47) {
            if (!isEnterPoint && !isOfflinePoint) {
               this.popup = new PopUp(popupText, left, top - 24);
               this.popup.command = new Command((String)null, this, 1, this);
               this.popup.isWayPoint = true;
               this.popup.isPaint = false;
               PopUp.addPopUp(this.popup);
            } else {
               if (TileMap.isTrainingMap()) {
                  this.popup = new PopUp(popupText, left, top - 16);
               } else {
                  left = (short)(left + (right - left) / 2);
                  this.popup = new PopUp(popupText, left, top - (top != 0 ? 16 : -32));
               }

               this.popup.command = new Command((String)null, this, 2, this);
               this.popup.isWayPoint = true;
               this.popup.isPaint = false;
               PopUp.addPopUp(this.popup);
            }

            TileMap.vGo.addElement(this);
         } else if (top <= 150 || !TileMap.isInAirMap()) {
            this.popup = new PopUp(popupText, left + (right - left) / 2, bottom - (left > 100 ? 24 : 48));
            this.popup.command = new Command((String)null, this, 1, this);
            this.popup.isWayPoint = true;
            this.popup.isPaint = false;
            PopUp.addPopUp(this.popup);
            TileMap.vGo.addElement(this);
         }
      }
   }
}
