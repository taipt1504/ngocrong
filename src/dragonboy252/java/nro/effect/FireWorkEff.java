package nro.effect;

import java.util.Random;
import java.util.Vector;
import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.net.Controller2;
import nro.util.Res;

public final class FireWorkEff {
   public static Random rd = new Random();
   public static Vector fireWorks = new Vector();
   public static int[] trailX = new int[3];
   public static int[] trailY = new int[3];
   public static boolean isFlying = false;
   public static long lastTime = 0L;
   public static long delay = 150L;
   public static int x0;
   public static int x;
   public static float g;
   public static int v0;
   public static int t;
   public static int y;
   public static int angle;
   public static int unusedTick;

   public static void paint(mGraphics graphics) {
      if (isFlying) {
         trailY[2] = trailY[1];
         trailX[2] = trailX[1];
         trailY[1] = trailY[0];
         trailX[1] = trailX[0];
         trailY[0] = y;
         trailX[0] = x;
         x = (int)(Math.cos(angle * Math.PI / 180.0) * v0 * t) + x0;
         y = (int)(v0 * Math.sin(angle * Math.PI / 180.0) * t - 0.0F * t * t / 2.0F);
         if (System.currentTimeMillis() - lastTime >= delay) {
            t++;
            lastTime = System.currentTimeMillis();
         }
      }

      if (t > 32 && isFlying) {
         isFlying = false;
         fireWorks.removeAllElements();
         fireWorks.addElement(new FireWorkMn(Res.random(50, GameCanvas.w - 50), Res.random(GameCanvas.h - 100, GameCanvas.h), 5, 72));
      }

      graphics.setColor(0);
      graphics.fillRect(0, 0, 0, 0);
      graphics.setColor(16711680);

      for (int i = 0; i < fireWorks.size(); i++) {
         FireWorkMn fireworkmn = (FireWorkMn)fireWorks.elementAt(i);
         mGraphics mgraphicsx = graphics;
         FireWorkMn fireworkmn1 = fireworkmn;

         for (int j = 0; j < fireworkmn1.fw.size(); j++) {
            Controller2 controller2;
            if ((controller2 = (Controller2)fireworkmn1.fw.elementAt(j)).fireworkY < -200) {
               fireworkmn1.fw.removeElementAt(j);
            }

            mGraphics mgraphicsx2 = mgraphicsx;
            Controller2 controller21 = controller2;
            Controller2.paintFireworkPoint(
               mgraphicsx2, controller2.fireworkScreenW - controller2.fireworkX, controller2.fireworkScreenH - controller2.fireworkY, controller2.fireworkColor
            );

            for (int k = 0; k < 2; k++) {
               Controller2.paintFireworkPoint(
                  mgraphicsx2,
                  controller21.fireworkScreenW - controller21.fireworkTrailX[k],
                  controller21.fireworkScreenH - controller21.fireworkTrailY[k],
                  controller21.fireworkColor
               );
            }

            if (controller21.fireworkActive && System.currentTimeMillis() - controller21.fireworkLastTime >= controller21.fireworkDelay) {
               controller21.fireworkTick++;
               controller21.fireworkLastTime = System.currentTimeMillis();
               controller21.fireworkTrailX[1] = controller21.fireworkTrailX[0];
               controller21.fireworkTrailY[1] = controller21.fireworkTrailY[0];
               controller21.fireworkTrailX[0] = controller21.fireworkX;
               controller21.fireworkTrailY[0] = controller21.fireworkY;
               controller21.fireworkX = (int)(Math.cos(controller21.fireworkAngle * Math.PI / 180.0) * controller21.fireworkSpeed * controller21.fireworkTick)
                  + controller21.fireworkX0;
               controller21.fireworkY = (int)(
                     controller21.fireworkSpeed * Math.sin(controller21.fireworkAngle * Math.PI / 180.0) * controller21.fireworkTick
                        - controller21.fireworkGravity * controller21.fireworkTick * controller21.fireworkTick / 2.0F
                  )
                  + controller21.fireworkY0;
            }
         }
      }

      if (!isFlying) {
         int l;
         if ((l = -(Math.abs(rd.nextInt() % 3) + 5)) == -5 && !isFlying) {
            x0 = 0;
            angle = 80;
            isFlying = true;
            launch();
            return;
         }

         if (l == -7 && !isFlying) {
            angle = 60;
            x0 = 0;
            isFlying = true;
            launch();
            return;
         }

         if (l == -6 && !isFlying) {
            angle = 120;
            x0 = 0;
            isFlying = true;
            launch();
         }
      }
   }

   public static void launch() {
      unusedTick = 0;
      v0 = 16;
      t = 0;
      g = 0.0F;

      for (int i = 0; i < 3; i++) {
         trailY[i] = 0;
         trailX[i] = x0;
      }

      isFlying = true;
   }
}
