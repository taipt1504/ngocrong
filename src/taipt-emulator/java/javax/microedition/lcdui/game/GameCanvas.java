package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.GameCanvasKeyAccessImpl;
import org.microemu.MIDletBridge;

public abstract class GameCanvas extends Canvas {
   public static final int GAME_D_PRESSED = 4096;
   public static final int LEFT_PRESSED = 4;
   public static final int RIGHT_PRESSED = 32;
   public static final int GAME_B_PRESSED = 1024;
   public static final int DOWN_PRESSED = 64;
   public static final int GAME_C_PRESSED = 2048;
   public static final int GAME_A_PRESSED = 512;
   public static final int FIRE_PRESSED = 256;
   public static final int UP_PRESSED = 2;
   public boolean suppressKeyEvents;
   public Image offscreenBuffer;
   public int latchedKeyState;
   public int actualKeyState;

   public static int access$272(GameCanvas x0, int x1) {
      return x0.actualKeyState &= x1;
   }

   @Override
   public void paint(Graphics g) {
      g.drawImage(this.offscreenBuffer, 0, 0, 20);
   }

   public int getKeyStates() {
      synchronized (this) {
         int i = this.latchedKeyState;
         this.latchedKeyState = this.actualKeyState;
         return i;
      }
   }

   public static boolean access$000(GameCanvas x0) {
      return x0.suppressKeyEvents;
   }

   public void flushGraphics(int x, int y, int areaWidth, int areaHeight) {
      this.repaint(x, y, areaWidth, areaHeight);
      this.serviceRepaints();
   }

   public static int access$202(GameCanvas x0, int x1) {
      return x0.actualKeyState = x1;
   }

   public void flushGraphics() {
      this.repaint();
      this.serviceRepaints();
   }

   public Graphics getGraphics() {
      return this.offscreenBuffer.getGraphics();
   }

   public static int access$276(GameCanvas x0, int x1) {
      return x0.actualKeyState |= x1;
   }

   public GameCanvas(boolean suppressKeys) {
      MIDletBridge.registerGameCanvasKeyAccess(this, new GameCanvasKeyAccessImpl(this, (byte)0));
      this.suppressKeyEvents = suppressKeys;
      this.offscreenBuffer = Image.createImage(this.getWidth(), this.getHeight());
   }

   public static int access$176(GameCanvas x0, int x1) {
      return x0.latchedKeyState |= x1;
   }
}
