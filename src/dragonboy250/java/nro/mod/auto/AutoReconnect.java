package nro.mod.auto;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.model.Char;
import nro.net.Session_ME;
import nro.screen.LoginScr;
import nro.screen.ServerListScreen;

public class AutoReconnect {
   public static int delayLogin = 30000;
   public static int waitCount;
   public static int lastZoneId;
   public static boolean isReturnZone;
   public static boolean isAutoReconnect;
   public static int lastMapId;

   public static void resetToLogin() {
      if (GameCanvas.loginScr == null) {
         GameCanvas.loginScr = new LoginScr();
      }

      GameCanvas.resetToLoginScr();
      Session_ME.gI().close();
      Session_ME.gI2().clearSendingMessage();
      Session_ME.gI().clearSendingMessage();
      Char.ischangingMap = false;
      Char.isLoadingMap = false;
      LoginScr.isContinueToLogin = false;
      ServerListScreen.waitToLogin = false;
      LoginScr.timeLogin = 0;
   }

   public static boolean updateLastZone() {
      if (lastMapId == TileMap.mapID && lastZoneId == TileMap.zoneID) {
         return false;
      }

      lastMapId = TileMap.mapID;
      lastZoneId = TileMap.zoneID;
      return true;
   }

   public static void relogin() {
      if (GameCanvas.loginScr == null) {
         GameCanvas.loginScr = new LoginScr();
      }

      GameCanvas.loginScr.switchToMe();
      GameCanvas.loginScr.doLogin();
   }
}
