package nro.hook.ui;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.mod.ModInfoOverlay;
import nro.mod.auto.BossInfo;
import nro.mod.auto.BossNotify;

/**
 * MOD DP 250's boss notice overlay (BossNotice, docs/research/moddp250/04 section 4.1): tapping one of its lines goes to
 * that boss's map, through the manager's own trip (Auto map). The lines are BossNotify's (right-aligned at w - 2, 10 px
 * apart from y 50). Game thread only.
 */
public final class BossTap {
   private BossTap() {
   }

   /** The line under the tap: index, or -1. Pure. @param widths each line's text width */
   static int lineAt(int px, int py, int screenW, int[] widths) {
      for (int i = 0; i < widths.length; i++) {
         int top = i * 10 + 50;
         if (py >= top - 1 && py < top + 10 && px >= screenW - 2 - widths[i] && px <= screenW) {
            return i;
         }
      }

      return -1;
   }

   public static void tick() {
      if (!ModInfoOverlay.showBossNotice || !GameCanvas.isPointerJustRelease || BossNotify.listBoss.size() == 0
         || GameCanvas.menu != null && GameCanvas.menu.showMenu) {
         return;
      }

      long now = System.currentTimeMillis();
      int n = BossNotify.listBoss.size();
      int[] widths = new int[n];
      for (int i = 0; i < n; i++) {
         BossInfo b = (BossInfo)BossNotify.listBoss.elementAt(i);
         widths[i] = mFont.tahoma_7_yellow.getWidth(b.bossName + " - " + b.mapName + " - "
            + BossNotify.formatElapsed(now - b.time) + " trước");
      }

      int i = lineAt(GameCanvas.px, GameCanvas.py, GameCanvas.w, widths);
      if (i < 0) {
         return;
      }

      BossInfo b = (BossInfo)BossNotify.listBoss.elementAt(i);
      int map = nro.hook.farm.BossHunt.mapFor(b.mapName.trim(), nro.map.TileMap.mapNames);
      if (map < 0) {
         nro.screen.GameScr.info1.addInfo("Không tìm thấy map " + b.mapName, 0);
      } else {
         nro.ManagerHook.gotoMap(map);
         nro.screen.GameScr.info1.addInfo("Đi tới " + b.mapName, 0);
      }

      GameCanvas.isPointerJustRelease = false; // the tap is ours, not a walk
   }
}
