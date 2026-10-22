package nro.ui;

import nro.GameCanvas;
import nro.model.Char;
import nro.model.ItemMap;
import nro.model.Mob;
import nro.screen.GameScr;

public final class Hint {
   public static int type;
   public static int t;
   public static boolean isCloseMap;
   public static boolean paintFlare;
   public static int y;
   public static boolean isShow;
   public static boolean trans;
   public static int x;
   public static boolean isPaintArrow;
   public static boolean isViewPotential;
   public static boolean isCamera;
   public static boolean isViewMap;
   public static int handDirection;

   public static boolean isOnTask(int tastId, int index) {
      return Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId == tastId && Char.myCharz().taskMaint.index == 0;
   }

   public static void clickMob() {
      type = 1;
      if (GameCanvas.panel.isShow) {
         isShow = false;
      }

      boolean flag = false;

      for (int i = 0; i < GameScr.vMob.size(); i++) {
         if (((Mob)GameScr.vMob.elementAt(i)).isHintFocus) {
            flag = true;
            break;
         }
      }

      for (int j = 0; j < GameScr.vMob.size(); j++) {
         Mob mob;
         if ((mob = (Mob)GameScr.vMob.elementAt(j)).isHintFocus) {
            x = mob.x;
            y = mob.y + 5;
            isCamera = true;
            if (mob.status == 0) {
               mob.isHintFocus = false;
               return;
            }
            break;
         }

         if (!flag) {
            if (mob.status != 0) {
               mob.isHintFocus = true;
               return;
            }

            mob.isHintFocus = false;
         }
      }
   }

   public static void clickNpc() {
      if (GameCanvas.panel.isShow) {
         isShow = false;
      }

      if (GameScr.getNpcTask() != null) {
         x = GameScr.getNpcTask().cx;
         y = GameScr.getNpcTask().cy;
         handDirection = 0;
         isCamera = true;
         type = GameCanvas.isTouch ? 1 : 0;
      }
   }

   public static void clickPopup(int index) {
      if (!GameCanvas.panel.isShow && PopUp.vPopups.size() - 1 >= index) {
         PopUp popup;
         x = (popup = (PopUp)PopUp.vPopups.elementAt(index)).cx + popup.sayWidth / 2;
         y = popup.cy + 30;
         if (!popup.isHide && popup.isPaint) {
            isShow = true;
         } else {
            isShow = false;
         }

         type = 0;
         isCamera = true;
         handDirection = 0;
         if (!GameCanvas.isTouch) {
            isShow = false;
         }
      }
   }

   public static boolean clickItemMap() {
      if (GameCanvas.panel.isShow) {
         isShow = false;
      }

      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap itemmap;
         if ((itemmap = (ItemMap)GameScr.vItemMap.elementAt(i)).playerId == Char.myCharz().charID && itemmap.template.id == 73) {
            type = 1;
            x = itemmap.x;
            y = itemmap.y + 5;
            isCamera = true;
            return true;
         }
      }

      return false;
   }
}
