package javax.microedition.lcdui;

import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;

public abstract class Canvas extends Displayable {
   public static final int FIRE = 8;
   public static final int KEY_NUM0 = 48;
   public static final int GAME_D = 12;
   public static final int KEY_NUM2 = 50;
   public static final int KEY_STAR = 42;
   public static final int KEY_NUM8 = 56;
   public static final int KEY_NUM9 = 57;
   public static final int DOWN = 6;
   public static final int KEY_NUM4 = 52;
   public static final int KEY_NUM5 = 53;
   public static final int GAME_B = 10;
   public static final int UP = 1;
   public static final int GAME_C = 11;
   public static final int GAME_A = 9;
   public static final int KEY_NUM6 = 54;
   public static final int KEY_NUM7 = 55;
   public static final int KEY_POUND = 35;
   public static final int KEY_NUM1 = 49;
   public static final int LEFT = 2;
   public static final int RIGHT = 5;
   public static final int KEY_NUM3 = 51;

   public void setFullScreenMode(boolean mode) {
      if (this.fullScreenMode != mode) {
         this.fullScreenMode = mode;
         if (this instanceof GameCanvas) {
            this.width = -1;
            this.height = -1;
            MIDletBridge.getGameCanvasKeyAccess((GameCanvas)this).initBuffer();
         }

         if (this.currentDisplay != null) {
            this.sizeChanged(this.currentDisplay);
         }
      }
   }

   public boolean hasPointerMotionEvents() {
      return this.device.hasPointerMotionEvents();
   }

   @Override
   public void sizeChanged(int w, int h) {
   }

   @Override
   public void pointerPressed(int x, int y) {
   }

   @Override
   public void keyPressed(int keyCode) {
   }

   public boolean hasPointerEvents() {
      return this.device.hasPointerEvents();
   }

   @Override
   public void pointerReleased(int x, int y) {
   }

   public Canvas() {
      super((String)null);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createCanvasUI(this));
   }

   public int getGameAction(int keyCode) {
      return Display.getGameAction(keyCode);
   }

   public boolean hasRepeatEvents() {
      return this.device.hasRepeatEvents();
   }

   @Override
   public void keyReleased(int keyCode) {
   }

   public final void serviceRepaints() {
      if (this.currentDisplay != null) {
         this.currentDisplay.serviceRepaints();
      }
   }

   public boolean isDoubleBuffered() {
      return true;
   }

   public String getKeyName(int keyCode) {
      return Display.getKeyName(keyCode);
   }

   @Override
   public void showNotify() {
   }

   public int getKeyCode(int gameAction) throws Throwable {
      return Display.getKeyCode(gameAction);
   }

   @Override
   public abstract void paint(Graphics g);

   @Override
   public void pointerDragged(int x, int y) {
   }

   @Override
   public final void repaint() {
      super.repaint();
   }

   @Override
   public final void repaint(int x, int y, int w, int h) {
      super.repaint(x, y, w, h);
   }

   @Override
   public void keyRepeated(int keyCode) {
   }

   @Override
   public void hideNotify() {
   }
}
