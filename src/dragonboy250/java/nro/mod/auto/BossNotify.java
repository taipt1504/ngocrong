package nro.mod.auto;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.screen.GameScr;
import nro.util.MyVector;

public class BossNotify {
   public static MyVector listBoss = new MyVector("ListBoss");

   public static void onServerChat(String chat) {
      if (chat.toLowerCase().trim().startsWith("boss")) {
         String[] astring = parseBossMessage(chat);
         String s = astring[0];
         if (TaiptMod.filterBossNoticeMode == 0) {
            if (BossInfo.isWatchedBoss(s)) {
               addBoss(astring);
            }
         } else if (TaiptMod.filterBossNoticeMode == 1) {
            addBoss(astring);
         }
      }
   }

   public static void addBoss(String[] bossInfo) {
      if (listBoss.size() >= 5) {
         listBoss.removeElementAt(0);
      }

      listBoss.addElement(new BossInfo(bossInfo[0], bossInfo[1], System.currentTimeMillis()));
   }

   public static void addBossFromMessage(String chat) {
      String[] astring = parseBossMessage(chat);
      listBoss.addElement(new BossInfo(astring[0], astring[1], System.currentTimeMillis()));
   }

   public static String formatElapsed(long elapsedMs) {
      long l;
      long i = (l = elapsedMs / 1000L) / 3600L;
      long j = l % 3660L / 60L;
      long k = l % 3600L % 60L;
      String s = "";
      String s1 = "";
      String s2 = "0";
      if (i > 0L) {
         s = i + ":";
      }

      if (j > 0L) {
         s1 = j + ":";
      }

      if (k > 0L) {
         s2 = k + "s";
      }

      return s + s1 + s2;
   }

   public static void paint(mGraphics g) {
      for (int i = 0; i < listBoss.size(); i++) {
         BossInfo bossinfo = (BossInfo)listBoss.elementAt(i);
         if (TileMap.mapName.equalsIgnoreCase(bossinfo.mapName.trim())) {
            mFont.tahoma_7_red
               .drawString(
                  g,
                  bossinfo.bossName + " - " + bossinfo.mapName + " - " + formatElapsed(System.currentTimeMillis() - bossinfo.time) + " trước",
                  GameCanvas.w - 2,
                  i * 10 + 50,
                  1,
                  mFont.tahoma_7_grey
               );
         } else {
            mFont.tahoma_7_yellow
               .drawString(
                  g,
                  bossinfo.bossName + " - " + bossinfo.mapName + " - " + formatElapsed(System.currentTimeMillis() - bossinfo.time) + " trước",
                  GameCanvas.w - 2,
                  i * 10 + 50,
                  1,
                  mFont.tahoma_7_grey
               );
         }
      }

      for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
         if (c0 != null && c0.cTypePk == 5 && c0.statusMe != 14) {
            g.cachedTextures.setColor(255, 0, 0);
            g.cachedTextures.drawLine(Char.myCharz().cx - GameScr.cmx, Char.myCharz().cy - GameScr.cmy, c0.cx - GameScr.cmx, c0.cy - GameScr.cmy);
         }
      }
   }

   public static String[] parseBossMessage(String chat) {
      String[] astring;
      if (chat.toLowerCase().startsWith("muncul di")) {
         astring = new String[]{"boss ", " muncul di ", "tda"};
      } else if (chat.toLowerCase().startsWith("appear")) {
         astring = new String[]{"boss ", " appear at ", "tda"};
      } else {
         astring = new String[]{"boss ", " vừa xuất hiện tại ", "tda"};
      }

      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(chat);
      stringbuffer.append(astring[2]);
      int i = (chat = stringbuffer.toString()).toLowerCase().indexOf(astring[0]);
      int j = chat.toLowerCase().indexOf(astring[1]);
      return new String[]{chat.substring(astring[0].length() + i, j), chat.substring(astring[1].length() + j, chat.toLowerCase().indexOf(astring[2]))};
   }

   public static void addBossNotice(String chat) {
      if (chat.toLowerCase().trim().startsWith("boss")) {
         if (listBoss.size() < 5) {
            addBossFromMessage(chat);
            return;
         }

         listBoss.removeElementAt(0);
         addBossFromMessage(chat);
      }
   }

   public static void updateTouch() {
      for (int i = 0; i < listBoss.size(); i++) {
         int j = GameCanvas.w - 150;
         int k = i * 10 + 50;
         short short1 = 150;
         byte b0 = 10;
         if (GameCanvas.isPointerHoldIn(j, k, 150, 10) && GameCanvas.isPointerJustRelease && GameCanvas.isPointerClick) {
            GameCanvas.isNewPointerPress = false;
            BossInfo bossinfo = (BossInfo)listBoss.elementAt(i);
            int l = findMapIdByName(bossinfo.mapName);
            if (l != -1) {
               GameScr.info1.addInfo("Xmap đến: " + bossinfo.mapName, 0);
               XMap.start(l);
            } else {
               GameScr.info1.addInfo("Không tìm thấy ID Map!", 0);
            }

            Char.myCharz().currentMovePoint = null;
            GameCanvas.clearAllPointerEvent();
            break;
         }
      }
   }

   public static int findMapIdByName(String mapName) {
      if (mapName != null && !mapName.equals("")) {
         String s = mapName.toLowerCase().trim();

         for (int i = 0; i < TileMap.mapNames.length; i++) {
            String s1 = TileMap.mapNames[i].toLowerCase();
            if (s1.equals(s) || s1.indexOf(s) != -1) {
               return i;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }
}
