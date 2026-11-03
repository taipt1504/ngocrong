package nro.hook.ui;

import nro.GameCanvas;
import nro.ui.ChatPopup;
import nro.ui.Panel;

/**
 * The detail of the selected row (item, skill, member: Panel.popUpDetailInit) in a column right of the panel
 * (docs/design/client-ui.md 3.3.1), with the new HUD: the stock popup sits over the panel's own list, above the menu,
 * and pushes the menu down when tall. When the screen has room right of a lone main panel on the left, the popup moves
 * there, top aligned, and the list and the menu stay clear. Position only: the popup, its text, its scroll and the
 * menu are the stock ones (its touch area follows its cx).
 */
public final class UiDetail {
   /** top of the column, as the stock popup's lowest top (popUpDetailInit keeps cy >= 10) */
   static final int TOP = 10;

   private UiDetail() {
   }

   /** x of the column right of the panel, -1 when the screen has no room for a popup sayWidth wide there. */
   static int column(int panelX, int panelW, int screenW, int sayWidth) {
      int x = panelX + panelW + UiTheme.SP2;
      return panelX == 0 && x + sayWidth + UiTheme.SP2 <= screenW ? x : -1;
   }

   /**
    * popUpDetailInit, in place of the stock top (menuY - ch): the column's top with the popup moved right of the
    * panel, or the stock top (hud = Gốc, two panels, a panel not on the left; with no room, after a vertical menu
    * dropped rows so the stock loop need not push it down).
    */
   public static int top(Panel p, ChatPopup popup, int stockTop) {
      try {
         if (!UiFlags.hud || p != GameCanvas.panel || GameCanvas.panel2 != null) {
            return stockTop;
         }

         int x = column(p.X, p.W, GameCanvas.w, popup.sayWidth);
         if (x < 0) {
            return UiMenuV.popupTop(GameCanvas.menu, popup.ch); // the stock place: a vertical menu drops rows first
         }

         popup.cx = x;
         return TOP;
      } catch (Throwable t) {
         return stockTop;
      }
   }
}
