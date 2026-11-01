package nro.hook.ui;

import nro.GameCanvas;
import nro.model.Char;
import nro.net.Service;
import nro.ui.InfoDlg;
import nro.ui.Panel;

/**
 * Đổi khu sent at the tap (docs/design/client-ui.md 3.3.2): the stock client sends requestChangeZone (or
 * requestMapSelect) only once the zone panel has slid closed (Panel.moveCamera). The same block, with its checks, now
 * runs in Panel.doFireZone, and the panel slides closed meanwhile. Same packets in the same order; the send still
 * goes through Service.requestChangeZone, which stamps the 5 s zone gap (ZoneKeeper).
 */
public final class UiZone {
   private UiZone() {
   }

   /** Panel.doFireZone with a zone (or map) picked. */
   public static void fire(Panel p) {
      if (closing(p.isClose, p.cmtoX)) {
         return; // sent at the first tap and sliding closed: one send per open, as stock sends once at the close
      }

      if (!sendsNow(p == GameCanvas.panel, p.timeShow)) {
         // stock: hide() does nothing while the panel is still locked open, so the send waits for the close as before
         p.isChangeZone = true;
         GameCanvas.panel.hide();
         return;
      }

      Char me = Char.myCharz();
      if (me.cHP > 0L && me.statusMe != 14) { // moveCamera's checks, moved with its send
         InfoDlg.showWait();
         if (p.type == 3) {
            Service.gI().requestChangeZone(p.selected);
         } else if (p.type == 14) {
            Service.gI().requestMapSelect(p.selected);
         }
      }

      p.isChangeZone = true; // hide() then slides the panel closed, as stock, instead of going back to the main panel
      p.hide();
      p.isChangeZone = false; // sent: moveCamera does not send it a second time
   }

   /** A left panel already sliding closed: hide() was called (isClose) or moveCamera aims it off screen (cmtoX). */
   static boolean closing(boolean isClose, int cmtoX) {
      return isClose || cmtoX != 0;
   }

   /** Whether the tap sends now: the main panel (moveCamera's own) and no longer locked open, so hide() closes it. */
   static boolean sendsNow(boolean mainPanel, int timeShow) {
      return mainPanel && timeShow <= 0;
   }
}
