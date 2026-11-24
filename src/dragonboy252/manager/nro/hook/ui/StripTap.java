package nro.hook.ui;

import nro.GameCanvas;
import nro.model.Char;
import nro.screen.GameScr;

/**
 * Taps on the mod's status block (ModStrip), as MOD DP 250's overlay lines: a boss notice line goes to that boss's map
 * through the manager's trip (Auto map); a line of the zone's chars selects that char and jumps to it (DP's
 * AutoMenu.cmn/cmo: focus, then a char move). Game thread only.
 */
public final class StripTap {
   private StripTap() {
   }

   /** {kind, value} of a line's action ("map:Rừng nấm", "char:-12"), or null. Pure. */
   static String[] parse(String action) {
      if (action == null) {
         return null;
      }

      int colon = action.indexOf(':');
      return colon > 0 ? new String[] {action.substring(0, colon), action.substring(colon + 1)} : null;
   }

   public static void tick() {
      if (!GameCanvas.isPointerJustRelease || GameCanvas.menu != null && GameCanvas.menu.showMenu) {
         return;
      }

      String[] a = parse(ModStrip.actionAt(GameCanvas.px, GameCanvas.py));
      if (a == null) {
         return;
      }

      GameCanvas.isPointerJustRelease = false; // the tap is ours, not a walk
      if (a[0].equals("map")) {
         int map = nro.hook.farm.BossHunt.mapFor(a[1], nro.map.TileMap.mapNames);
         if (map < 0) {
            GameScr.info1.addInfo("Không tìm thấy map " + a[1], 0);
         } else {
            nro.ManagerHook.gotoMap(map);
            GameScr.info1.addInfo("Đi tới " + a[1], 0);
         }
      } else if (a[0].equals("char")) {
         Char c = GameScr.findCharInMap(Integer.parseInt(a[1]));
         if (c != null) {
            Char.myCharz().charFocus = c;
            nro.hook.core.PickCore.teleportTo(c.cx, c.cy);
         }
      }
   }
}
