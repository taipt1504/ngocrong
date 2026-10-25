package nro.mod;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.AutoChat;
import nro.mod.auto.AutoExitOnPetPower;
import nro.mod.auto.AutoFlag;
import nro.mod.auto.AutoHealNamek;
import nro.mod.auto.AutoJoinZone;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoPean;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoReconnect;
import nro.mod.auto.AutoSellItems;
import nro.mod.auto.AutoSkillExecutor;
import nro.mod.auto.AutoSwitchTarget;
import nro.mod.auto.AutoTDLT;
import nro.mod.auto.AutoTanSat;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.AvoidBoss;
import nro.mod.auto.BossZoneScanner;
import nro.mod.auto.GoBack;
import nro.mod.auto.HideObjects;
import nro.mod.auto.KeepTarget;
import nro.mod.auto.LockPlayer;
import nro.mod.auto.PetHelper;
import nro.mod.auto.ReduceGraphics;
import nro.mod.form.AttackBossSetupForm;
import nro.mod.form.AutoChatSetupForm;
import nro.mod.form.AutoKaiokenSetupForm;
import nro.mod.form.AutoOnOffSetupForm;
import nro.mod.form.AutoPickSetupForm;
import nro.mod.form.AutoPorataSetupForm;
import nro.mod.form.AutoSkillSetupForm;
import nro.mod.form.AutoSwitchTargetSetupForm;
import nro.mod.form.AutoTDLTSetupForm;
import nro.mod.form.AutoTanSatSetupForm;
import nro.mod.form.BackgroundSetupForm;
import nro.mod.form.BuffDauSetupForm;
import nro.mod.form.FilterItemSetupForm;
import nro.mod.form.XmapSetupForm;
import nro.mod.xmap.AutoMove;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.model.Item;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.NinjaUtil;
import nro.util.Rms;

public class TaiptMod {
   public static AutoTDLTSetupForm tdltSettings = new AutoTDLTSetupForm();
   public static int tanSatRange = -1;
   public static boolean hotkeyEnabled = loadRmsBool("HotKey");
   public static int backgroundColor = -1;
   public static int charSpeed = 8;
   public static long gameSpeedDelay = 40L;
   /**
    * Đóng băng quái (key dbq): mobs stand on their spawn point on this client. Mob movement is client side only (no
    * mob move message; a miss snaps a mob back to xFirst), so this changes nothing on the server: the mobs still
    * attack. It keeps the screen and the farm's aim on where the server has them.
    */
   public static boolean freezeMobs;
   public static long xmapDelay = 1000L;
   public static XmapSetupForm xmapSettings = new XmapSetupForm();
   public static AutoChatSetupForm autoChatSettings = new AutoChatSetupForm();
   public static long maintenanceReconnectAt = -1L;
   public static BuffDauSetupForm buffBeanSettings = new BuffDauSetupForm();
   public static AutoTanSatSetupForm tanSatSettings = new AutoTanSatSetupForm();
   public static AutoPickSetupForm autoPickSettings = new AutoPickSetupForm();
   public static AutoPorataSetupForm porataSettings = new AutoPorataSetupForm();
   public static AutoSwitchTargetSetupForm switchTargetSettings = new AutoSwitchTargetSetupForm();
   public static AutoKaiokenSetupForm kaiokenSettings = new AutoKaiokenSetupForm();
   public static AutoSkillSetupForm ttnlSettings = new AutoSkillSetupForm();
   public static FilterItemSetupForm filterItemSettings = new FilterItemSetupForm();
   public static AttackBossSetupForm bossSettings = new AttackBossSetupForm();
   public static AutoOnOffSetupForm autoOnOffSettings = new AutoOnOffSetupForm();
   public static BackgroundSetupForm backgroundSettings = new BackgroundSetupForm();
   public static int autoPickDistance = 150;
   public static String noMobZoneList;
   public static long petPowerExitLimit;
   public static int masterBeanDelay;
   public static int namekReviveHpMpPercent;
   public static boolean unusedFlag;
   public static byte kaiokenMoveType;
   public static boolean autoRevive;
   public static String autoChatContent;
   public static String filterItemIds;
   public static int avoidSuperMobMode;
   public static byte tanSatMode;
   public static String backgroundImagePath;
   public static byte quickCapsuleMode;
   public static byte backgroundMode;
   public static byte autoPickMoveType;
   public static int petBeanStamina;
   public static TaiptMod instance;
   public static int tanSatCenterY;
   public static boolean autoOpenMysteryCapsule;
   public static byte autoChatType;
   public static byte bossZoneOrder;
   public static byte filterItemAction;
   public static int tdltTimes;
   public static int offHour;
   public static byte xmapMoveType;
   public static String lagZoneList;
   public static byte sellItemTrigger;
   public static int tanSatCenterX;
   public static byte autoPickMode;
   public static String mobHpRange;
   public static int onMinute;
   public static byte attackBossMode;
   public static int masterBeanKi;
   public static int autoChatDelay;
   public static int tdltMinutes;
   public static byte switchTargetMode;
   public static String ignoreItemIds;
   public static int onHour;
   public static int petBeanKi;
   public static long lastOpenCapsuleTime;
   public static int petStatusAfterFusion;
   public static byte petBeanMode;
   public static byte autoOnOffMode;
   public static byte tanSatMoveType;
   public static String bossNames;
   public static byte ttnlMode;
   public static int offMinute;
   public static byte porataMode;
   public static int bossHpLimit;
   public static byte changeZoneNoMobMode;
   public static long switchTargetDelay;
   public static byte changeZoneLagMode;
   public static byte kaiokenTargetMode;
   public static int porataDelay;
   public static byte namekReviveMode;
   public static String pickItemIds;
   public static byte kaiokenMode;
   public static int porataHpMpPercent;
   public static byte filterBossNoticeMode;
   public static int ttnlHpMpPercent;
   public static int petBeanHp;
   public static int sellAtFreeSlots;
   public static boolean filterItemEnabled;
   public static int masterBeanHp;
   public static byte masterBeanMode;
   public static byte offMode;

   public static int findGroundY(int x) {
      int i = 50;

      for (int j = 0; j < 30; j++) {
         i += 24;
         boolean flag = TileMap.tileTypeAt(x, i, 2);
         if (flag) {
            boolean flag1 = i % 24 != 0;
            if (flag1) {
               i -= i % 24;
            }

            return i;
         }
      }

      return -1;
   }

   public static TaiptMod getInstance() {
      if (instance == null) {
         instance = new TaiptMod();
         loadSettings();
         new AutoThread().start();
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

         if (Rms.loadRMSString("SpeedChar") != null) {
            charSpeed = Integer.parseInt(Rms.loadRMSString("SpeedChar"));
         }

         if (Rms.loadRMSString("SpeedGame") != null) {
            gameSpeedDelay = Long.parseLong(Rms.loadRMSString("SpeedGame"));
         }

         if (Rms.loadRMSString("ColorBG") != null) {
            backgroundColor = Integer.parseInt(Rms.loadRMSString("ColorBG"));
         }

         if (Rms.loadRMSString("PowerPet") != null) {
            petPowerExitLimit = Long.parseLong(Rms.loadRMSString("PowerPet"));
         }

         if (Rms.loadRMSString("DelayXmap") != null) {
            xmapDelay = Long.parseLong(Rms.loadRMSString("DelayXmap"));
         }

         if (Rms.loadRMSString("DelayLogin") != null) {
            AutoReconnect.delayLogin = Integer.parseInt(Rms.loadRMSString("DelayLogin"));
         }

         if (Rms.loadRMSString("ItemConfig") != null) {
            AutoUseBuffItems.itemConfigList = Rms.loadRMSString("ItemConfig");
         }

         AutoTanSat.loadAutoSkills();
      } catch (Exception exception) {
      }
   }

   public static boolean isNullOrEmpty(String str) {
      return str == null || str.length() == 0 || str == "";
   }

   public static boolean loadRmsBool(String key) {
      return Rms.loadRMSInt(key) == 1;
   }

   public static void teleportToX(int x) {
      teleportTo(x, findGroundY(x));
   }

   public void update() {
      AutoMove.update();
      XMap.update();
      AutoJoinZone.update();
      KeepTarget.update();
      AutoUseBuffItems.update();
      if (!AutoMove.isMoving
         && (AutoTanSat.isEnabled || XMap.isRunning || AutoKaioken.autoKaioken)
         && (Char.myCharz().statusMe == 2 || Char.myCharz().statusMe == 4 || Char.myCharz().statusMe == 10)) {
         int i = Char.myCharz().cx + Char.myCharz().cdir * 24;
         if (TileMap.tileTypeAtPixel(Char.myCharz().cx, Char.myCharz().cy - 24) == 0
            && TileMap.tileTypeAtPixel(i, Char.myCharz().cy - 24) > 0
            && TileMap.tileTypeAtPixel(i, Char.myCharz().cy - 24) < 14) {
            int j = 0;

            for (int k = 6; k < TileMap.tmh; k++) {
               if (TileMap.tileTypeAt(i / TileMap.size, k) != 0) {
                  j = k;
                  break;
               }
            }

            Char.myCharz().cx = i;
            Char.myCharz().cy = j * TileMap.size;
            Service.gI().charMove();
         }
      }

      if (!XMap.isRunning && !GoBack.isGoingBack && !AutoSellItems.isActive) {
         if (AutoTanSat.isEnabled && GameCanvas.gameTick % 20 == 0) {
            AutoTanSat.update();
         }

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

      if (AutoTDLT.isEnabled && GameCanvas.gameTick % 30 == 0) {
         AutoTDLT.update();
      }

      if (filterItemEnabled && filterItemAction == 0 && GameCanvas.gameTick % 40 == 0) {
         AutoSellItems.update();
      }

      nro.ManagerHook.periodicRequests();

      if (HideObjects.hideChar && GameCanvas.gameTick % 5 == 0) {
         HideObjects.clearOtherChars();
      }

      if (AutoPean.isAutoRequest) {
         AutoPean.autoRequest();
      }

      if (AutoPean.isAutoDonate && GameCanvas.gameTick % 20 == 0) {
         AutoPean.autoDonate();
      }

      if (AutoPean.isAutoHarvest) {
         AutoPean.autoHarvest();
      }

      if (autoRevive && isMeDead() && Char.myCharz().checkLuong() >= 1 && GameCanvas.gameTick % 20 == 0) {
         Service.gI().wakeUpFromDead();
      }

      if (AutoUseBuffItems.isAutoPorata && GameCanvas.gameTick % 10 == 0) {
         switch (petStatusAfterFusion) {
            case 0:
               if (Char.myPetz().petStatus != 0) {
                  Service.gI().petStatus((byte)0);
               }
               break;
            case 1:
               if (Char.myPetz().petStatus != 1) {
                  Service.gI().petStatus((byte)1);
               }
               break;
            case 2:
               if (Char.myPetz().petStatus != 2) {
                  Service.gI().petStatus((byte)2);
               }
               break;
            case 3:
               if (Char.myPetz().petStatus != 3) {
                  Service.gI().petStatus((byte)3);
               }
         }
      }
   }

   public static void teleportTo(int x, int y) {
      Char.myCharz().cx = x;
      Char.myCharz().cy = y;
      Service.gI().charMove();
      Char.myCharz().cx = x;
      Char.myCharz().cy = y + 1;
      Service.gI().charMove();
      Char.myCharz().cx = x;
      Char.myCharz().cy = y;
      Service.gI().charMove();
   }
}
