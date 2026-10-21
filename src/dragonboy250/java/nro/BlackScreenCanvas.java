package nro;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;

public class BlackScreenCanvas extends Canvas {
   public static boolean isShowing;
   public String message;
   public long savedDelay;

   public final void keyPressed(int keyCode) {
      GameCanvas.lastTimePress = System.currentTimeMillis();
      HeroMod.gameSpeedDelay = this.savedDelay;
      isShowing = false;
      Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
   }

   public final void keyRepeated(int keyCode) {
   }

   public void paint(Graphics gx) {
      gx.setColor(0, 0, 0);
      gx.fillRect(0, 0, GameCanvas.w * mGraphics.zoomLevel, GameCanvas.h * mGraphics.zoomLevel);
      gx.setColor(255, 255, 255);
      gx.drawString(this.message, GameCanvas.w * mGraphics.zoomLevel / 2, GameCanvas.h * mGraphics.zoomLevel / 2, 3);
   }

   public BlackScreenCanvas(String text) {
      this.message = text;
      this.setFullScreenMode(true);
   }

   public final void show() {
      isShowing = true;
      this.savedDelay = HeroMod.gameSpeedDelay;
      HeroMod.gameSpeedDelay = 100L;
      Display.getDisplay(hero69.instance).setCurrent(this);
   }

   public final void keyReleased(int keyCode) {
   }
}
