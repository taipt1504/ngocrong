package nro.mod.auto;

import nro.GameCanvas;
import nro.screen.CrackBallScr;

public final class AutoCrackBallTask implements Runnable {
   public CrackBallScr crackBallScr;
   public int step;
   public boolean isFinished;

   public AutoCrackBallTask(CrackBallScr screen) {
      this.crackBallScr = screen;
      this.step = 0;
      this.isFinished = false;
   }

   public final void run() {
      try {
         while (CrackBallScr.isAutoCrackBall) {
            if (GameCanvas.currentScreen != CrackBallScr.instance) {
               return;
            }

            this.crackBallScr.indexSkillSelect = 2;

            while (this.step < 7 && this.crackBallScr.step != 5) {
               CrackBallScr.accessSelectBall(this.crackBallScr, this.step);
               this.step++;
               Thread.sleep(300L);
            }

            if (this.step == 7) {
               Thread.sleep(800L);
               CrackBallScr.accessCrack(CrackBallScr.getInstance());
               Thread.sleep(4000L);
               if (CrackBallScr.isStopAutoCrack) {
                  this.crackBallScr.stopAutoCrack();
                  Thread.yield();
                  return;
               }

               if (this.crackBallScr.step == 5) {
                  CrackBallScr.accessCrack(CrackBallScr.getInstance());
                  this.step = 0;
               }

               Thread.sleep(1000L);
            }

            if (this.crackBallScr.step == 5 && this.step == 0 && !this.isFinished) {
               this.isFinished = true;
               CrackBallScr.accessCrack(CrackBallScr.getInstance());
            }
         }
      } catch (Exception exception) {
      }
   }
}
