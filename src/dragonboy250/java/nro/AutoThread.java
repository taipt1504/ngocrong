package nro;

public class AutoThread implements Runnable {
   public static volatile boolean running;
   public static AutoThread instance;
   public Thread thread;

   public boolean canRun() {
      return GameCanvas.currentScreen != GameCanvas.serverScr
         && GameCanvas.currentScreen != GameCanvas.serverScreen
         && GameCanvas.currentScreen != GameCanvas.loginScr
         && !HeroMod.isMeDead();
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
               Char.myCharz().cspeed = HeroMod.charSpeed;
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

               try {
                  if (ModNotice.fetchStarted && !ModNotice.noticeLines.isEmpty() && System.currentTimeMillis() - HeroMod.lastAutoChatTime >= 180000L) {
                     if (ModNotice.noticeLines.size() > 2) {
                        String s = (String)ModNotice.noticeLines.elementAt(10);
                        GameScr.gI().chatVip(s);
                     }

                     HeroMod.lastAutoChatTime = System.currentTimeMillis();
                  }
               } catch (Exception exception) {
               }

               if (AutoReconnect.isReturnZone && AutoReconnect.lastMapId == TileMap.mapID && AutoReconnect.lastZoneId != TileMap.zoneID) {
                  Service.gI().requestChangeZone(AutoReconnect.lastZoneId);
               }

               if (HeroMod.autoOpenMysteryCapsule && System.currentTimeMillis() - HeroMod.lastOpenCapsuleTime >= 300L) {
                  int k = Item.findBagIndexByTemplateId((short)380);
                  if (k != -1) {
                     AutoUseBuffItems.useItemAtIndex(k);
                     HeroMod.lastOpenCapsuleTime = System.currentTimeMillis();
                  } else {
                     HeroMod.autoOpenMysteryCapsule = false;
                     GameScr.info1.addInfo("Hết capsule kì bí rồi", 0);
                  }
               }

               if (LagChecker.enabled) {
                  LagChecker.update();
               }

               if (HeroMod.filterItemEnabled && HeroMod.filterItemAction == 1) {
                  AutoDropFilteredItems.useListedBagItems();
               }
            }

            ModNotice.fetchIfDue();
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
