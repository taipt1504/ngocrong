package nro.mod;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.AutoChat;
import nro.mod.auto.AutoFlag;
import nro.mod.auto.AutoHealNamek;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoSkillExecutor;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.AvoidBoss;
import nro.mod.auto.BossZoneScanner;
import nro.mod.auto.GoBack;
import nro.mod.auto.HideObjects;
import nro.mod.auto.KeepTarget;
import nro.mod.auto.LockPlayer;
import nro.mod.auto.PetHelper;
import nro.mod.auto.ReduceGraphics;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.model.Item;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.NinjaUtil;
import nro.util.Rms;

public class TaiptMod {
   public static int tanSatRange = -1;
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
   public static int namekReviveHpMpPercent = 50;
   public static boolean autoRevive;
   public static String autoChatContent = "";
   public static String backgroundImagePath = "";
   public static byte quickCapsuleMode = 1;
   public static byte backgroundMode = 1;
   public static TaiptMod instance;
   public static int tanSatCenterY;
   public static byte autoChatType;
   public static byte bossZoneOrder;
   public static int tanSatCenterX;
   public static byte autoPickMode;
   public static byte attackBossMode;
   public static int autoChatDelay = 6000;
   public static String ignoreItemIds = "342;343;344;345";
   public static String bossNames = "";
   public static byte ttnlMode;
   public static int bossHpLimit = 1;
   public static byte kaiokenTargetMode;
   public static byte namekReviveMode;
   public static String pickItemIds = "76;188;189;190";
   public static byte kaiokenMode;
   public static byte filterBossNoticeMode = 1;
   public static int ttnlHpMpPercent = 50;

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
         String s1 = Rms.loadRMSString("RangeTanSat");
         if (s1 != null) {
            tanSatRange = Integer.parseInt(s1);
         }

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

         if (AutoPick.isAutoPick && !isMeDead() && TileMap.mapID != Char.myCharz().cgender + 21 && GameCanvas.gameTick % 10 == 0) {
            AutoPick.update();
         }
      }

      if (GoBack.isEnabled && GameCanvas.gameTick % 30 == 0) {
         GoBack.update();
      }

      nro.ManagerHook.periodicRequests();

      if (HideObjects.hideChar && GameCanvas.gameTick % 5 == 0) {
         HideObjects.clearOtherChars();
      }

      if (autoRevive && isMeDead() && Char.myCharz().checkLuong() >= 1 && GameCanvas.gameTick % 20 == 0) {
         Service.gI().wakeUpFromDead();
      }

   }
}
