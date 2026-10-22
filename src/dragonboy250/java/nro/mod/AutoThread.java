package nro.mod;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.AutoChat;
import nro.mod.auto.AutoDropFilteredItems;
import nro.mod.auto.AutoExitOnPetPower;
import nro.mod.auto.AutoFlag;
import nro.mod.auto.AutoHealNamek;
import nro.mod.auto.AutoMasterBean;
import nro.mod.auto.AutoOnOff;
import nro.mod.auto.AutoPetBean;
import nro.mod.auto.AutoReconnect;
import nro.mod.auto.AutoSkillExecutor;
import nro.mod.auto.AutoSwitchTarget;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.AvoidBoss;
import nro.mod.auto.BossZoneScanner;
import nro.mod.auto.LockPlayer;
import nro.mod.auto.PetHelper;
import nro.model.Char;
import nro.model.Item;
import nro.net.Service;
import nro.screen.GameScr;

public class AutoThread implements Runnable {
   public static volatile boolean running;
   public static AutoThread instance;
   public Thread thread;

   public boolean canRun() {
      return GameCanvas.currentScreen != GameCanvas.serverScr
         && GameCanvas.currentScreen != GameCanvas.serverScreen
         && GameCanvas.currentScreen != GameCanvas.loginScr
         && !TaiptMod.isMeDead();
   }

   public void start() {
      if (this.thread == null || !this.thread.isAlive()) {
         running = true;
         (this.thread = new Thread(this)).start();
      }
   }

   public void run() {
      while (running) {
         long i = System.currentTimeMillis();

         try {
            if (this.canRun()) {
               Char.myCharz().cspeed = TaiptMod.charSpeed;
               FirebaseRemoteControl.startIfDue();
               AutoOnOff.updateAutoOff();
               AutoChat.update();
               PetHelper.updateAttackOnPetCall();
               AutoFlag.update();
               AutoExitOnPetPower.update();
               AvoidBoss.update();
               BossZoneScanner.update();
               PetHelper.updateLockPosition();
               AutoMasterBean.update();
               AutoPetBean.update();
               AutoSkillExecutor.updateAutoTtnl();
               AutoSkillExecutor.updateAutoSkill();
               AutoAttack.updateAutoAttack();
               AutoSwitchTarget.update();
               AutoHealNamek.update();
               AutoAttack.updateAttackBoss();

               if (AutoReconnect.isReturnZone && AutoReconnect.lastMapId == TileMap.mapID && AutoReconnect.lastZoneId != TileMap.zoneID) {
                  Service.gI().requestChangeZone(AutoReconnect.lastZoneId);
               }

               if (TaiptMod.autoOpenMysteryCapsule && System.currentTimeMillis() - TaiptMod.lastOpenCapsuleTime >= 300L) {
                  int k = Item.findBagIndexByTemplateId((short)380);
                  if (k != -1) {
                     AutoUseBuffItems.useItemAtIndex(k);
                     TaiptMod.lastOpenCapsuleTime = System.currentTimeMillis();
                  } else {
                     TaiptMod.autoOpenMysteryCapsule = false;
                     GameScr.info1.addInfo("Hết capsule kì bí rồi", 0);
                  }
               }

               if (LagChecker.enabled) {
                  LagChecker.update();
               }

               if (TaiptMod.filterItemEnabled && TaiptMod.filterItemAction == 1) {
                  AutoDropFilteredItems.useListedBagItems();
               }
            }
            LockPlayer.update();
         } catch (Exception exception1) {
            GameScr.info1.addInfo("Lỗi Auto: " + exception1.getMessage(), 0);
            exception1.printStackTrace();
         }

         long l = System.currentTimeMillis() - i;
         long j = 100L - l;

         try {
            Thread.sleep(j > 0L ? j : 10L);
         } catch (InterruptedException interruptedexception) {
         }
      }
   }

   public static AutoThread gI() {
      if (instance == null) {
         instance = new AutoThread();
      }

      return instance;
   }

   public void stop() {
      running = false;
   }
}
