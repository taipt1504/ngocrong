package nro.mod;

import nro.GameCanvas;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.GoBack;
import nro.mod.auto.KeepTarget;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.util.Rms;

public class TaiptMod {
   public static int backgroundColor = -1;
   /**
    * Tốc chạy (key speed): 0 uses the speed the server sends (ME_LOAD_POINT), 1..8 is the player's override, written
    * once whenever the server sets another value (ModControl.speedToWrite). Set by the Control Manager only.
    */
   public static int charSpeed;
   public static long gameSpeedDelay = 40L;
   /**
    * Đóng băng quái (key dbq): mobs stand on their spawn point on this client. Mob movement is client side only (no
    * mob move message; a miss snaps a mob back to xFirst), so this changes nothing on the server: the mobs still
    * attack. It keeps the screen and the farm's aim on where the server has them.
    */
   public static boolean freezeMobs;
   public static long xmapDelay = 1000L;
   public static int autoPickDistance = 150;
   public static String autoChatContent = "";
   public static String backgroundImagePath = "";
   public static byte quickCapsuleMode = 1;
   public static byte backgroundMode = 1;
   public static TaiptMod instance;
   public static byte autoChatType;
   public static int autoChatDelay = 6000;
   public static String bossNames = "";
   /** "Boss cần auto đánh": the listed bosses at any HP (BossAttack). */
   public static int bossHpLimit = Integer.MAX_VALUE;
   public static byte kaiokenTargetMode;
   public static byte kaiokenMode;
   public static byte filterBossNoticeMode = 1;

   public static TaiptMod getInstance() {
      if (instance == null) {
         instance = new TaiptMod();
         loadSettings();
      }

      return instance;
   }

   public static boolean isMeDead() {
      return Char.myCharz().statusMe == 14 || Char.myCharz().cHP <= 0L;
   }

   public static void loadSettings() {
      try {
         if (Rms.loadRMSString("DistanceAutoPick") != null) {
            autoPickDistance = Integer.parseInt(Rms.loadRMSString("DistanceAutoPick"));
         }

         if (Rms.loadRMSString("SpeedGame") != null) {
            gameSpeedDelay = Long.parseLong(Rms.loadRMSString("SpeedGame"));
         }

      } catch (Exception exception) {
      }
   }

   public static boolean isNullOrEmpty(String str) {
      return str == null || str.length() == 0 || str == "";
   }

   public static boolean loadRmsBool(String key) {
      return Rms.loadRMSInt(key) == 1;
   }

   public void update() {
      XMap.update();
      KeepTarget.update();
      AutoUseBuffItems.update();
      // no wall climb of ours (it teleported over walls with charMove): the stock walk to a move point jumps them

      if (!XMap.isRunning && !GoBack.isGoingBack) {
         if (AutoKaioken.autoKaioken && GameCanvas.gameTick % 20 == 0) {
            AutoKaioken.update();
         }
      }

      if (GoBack.isEnabled && GameCanvas.gameTick % 30 == 0) {
         GoBack.update();
      }

      nro.ManagerHook.periodicRequests();
   }
}
