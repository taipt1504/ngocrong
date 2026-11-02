package nro.mod.auto;

import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.screen.GameScr;
import nro.util.NinjaUtil;
import nro.util.Res;

public class KeepTarget {
   public static Char target;
   public static boolean autoTargetByName;

   public static void paintTargetLine(mGraphics g, Char targetChar) {
      g.cachedTextures.setColor(255, 255, 0);
      g.cachedTextures.drawLine(Char.myCharz().cx - GameScr.cmx, Char.myCharz().cy - GameScr.cmy, targetChar.cx - GameScr.cmx, targetChar.cy - GameScr.cmy);
   }

   public static Char findLiveCharInMap(Char targetChar) {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(i);
         if (c0 != null && c0.equals(targetChar) && c0.cHP > 0L) {
            return c0;
         }
      }

      return null;
   }

   public static void update() {
      if (autoTargetByName && !nro.hook.combat.BossAttack.focusStandsAside()) { // Tàn sát, Săn boss sự kiện: their focus, not ours
         Char c0 = null;
         int i = 1000;
         int j = 10000;
         String[] astring = NinjaUtil.split(TaiptMod.bossNames, ";");

         for (int k = 0; k < GameScr.vCharInMap.size(); k++) {
            Char c1 = (Char)GameScr.vCharInMap.elementAt(k);
            if (c1 != null && BossInfo.isBossChar(c1) && c1.cHP > 0L) {
               int l = -1;
               String s = c1.cName.toLowerCase();

               for (int i1 = 0; i1 < astring.length; i1++) {
                  String t = astring[i1].trim().toLowerCase(); // an empty entry matches nothing (BossInfo.isWatchedBoss)
                  if (t.length() > 0 && s.indexOf(t) != -1) {
                     l = i1;
                     break;
                  }
               }

               if (l != -1) {
                  int j1 = Res.distance(Char.myCharz().cx, Char.myCharz().cy, c1.cx, c1.cy);
                  if (l < i) {
                     i = l;
                     j = j1;
                     c0 = c1;
                  } else if (l == i && j1 < j) {
                     j = j1;
                     c0 = c1;
                  }
               }
            }
         }

         if (c0 != null) {
            target = c0;
         } else if (target != null && BossInfo.isBossChar(target)) {
            target = null;
         }
      } else if (target != null && BossInfo.isBossChar(target)) {
         target = null;
      }

      if (target != null) {
         if (findLiveCharInMap(target) == null) {
            if (!autoTargetByName) {
               GameScr.info1.addInfo("Đã huỷ giữ mục tiêu do không thấy " + target.cName + " trong map", 0);
            }

            target = null;
            return;
         }

         if (Char.myCharz().charFocus != target && GameCanvas.gameTick % 10 == 0) {
            clearMyFocus();
            Char.myCharz().charFocus = target;
         }
      }
   }

   public static void clearMyFocus() {
      Char.myCharz().charFocus = null;
      Char.myCharz().mobFocus = null;
      Char.myCharz().npcFocus = null;
      Char.myCharz().itemFocus = null;
   }
}
