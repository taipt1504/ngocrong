package javax.microedition.lcdui;

import java.util.Vector;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.DisplayableUI;

public abstract class Displayable {
   public static long timeClick = 0L;
   public static boolean enableAutoSleep = false;
   public Device device = DeviceFactory.getDevice();
   public Display currentDisplay = null;
   public int width = -1;
   public int height = -1;
   public boolean fullScreenMode = false;
   public CommandListener listener = null;
   public String title;
   public DisplayableUI ui;
   public int viewPortHeight;
   public Ticker ticker;
   public int viewPortY;

   public void pointerPressed(int x, int y) {
   }

   public Device getDevice() {
      return this.device;
   }

   public void keyRepeated(int keyCode) throws Throwable {
   }

   public void pointerDragged(int x, int y) {
   }

   public final void hideNotify(Display d) {
      this.ui.hideNotify();
      this.hideNotify();
   }

   public void removeCommand(Command cmd) {
      this.ui.removeCommandUI(cmd.ui);
   }

   public void showNotify() {
   }

   public final void showNotify(Display d) {
      this.currentDisplay = d;
      this.viewPortY = 0;
      StringComponent stringcomponent = new StringComponent(this.getTitle());
      this.viewPortHeight = this.getHeight() - stringcomponent.getHeight() - 1;
      if (this.ticker != null) {
         this.viewPortHeight = this.viewPortHeight - this.ticker.getHeight();
      }

      int i;
      if (this.fullScreenMode) {
         i = this.device.getDeviceDisplay().getFullWidth();
      } else {
         i = this.device.getDeviceDisplay().getWidth();
      }

      int j;
      if (this.fullScreenMode) {
         j = this.device.getDeviceDisplay().getFullHeight();
      } else {
         j = this.device.getDeviceDisplay().getHeight();
      }

      if (this.width != i || this.height != j) {
         this.sizeChanged(d);
      }

      this.showNotify();
      this.ui.showNotify();
   }

   public abstract void paint(Graphics g);

   public void pointerReleased(int x, int y) throws Throwable {
   }

   public void keyPressed(int keyCode) throws Throwable {
   }

   public void setUI(DisplayableUI displayableUI) {
      this.ui = displayableUI;
   }

   public Vector getCommands() {
      Vector vector = new Vector();
      Vector vector1 = this.ui.getCommandsUI();

      for (int i = 0; i < vector1.size(); i++) {
         vector.addElement(((CommandUI)vector1.elementAt(i)).getCommand());
      }

      return vector;
   }

   public String getTitle() {
      return this.title;
   }

   public void setTitle(String s) {
      this.title = s;
      this.ui.invalidate();
   }

   public void addCommand(Command cmd) {
      this.ui.addCommandUI(cmd.ui);
   }

   public void repaint(int x, int y, int repaintWidth, int repaintHeight) {
      if (this.currentDisplay != null) {
         this.currentDisplay.repaint(this, x, y, repaintWidth, repaintHeight);
      }
   }

   public void setTicker(Ticker newTicker) {
      this.ticker = newTicker;
      this.repaint();
   }

   public boolean isShown() {
      return this.currentDisplay == null ? false : this.currentDisplay.isShown(this);
   }

   public void setCommandListener(CommandListener l) {
      this.listener = l;
      this.ui.setCommandListener(l);
   }

   public Displayable(String screenTitle) {
      this.title = screenTitle;
      timeClick = System.currentTimeMillis();
   }

   public void sizeChanged(int w, int h) {
   }

   public CommandListener getCommandListener() {
      return this.listener;
   }

   public int getHeight() {
      if (this.height == -1) {
         if (this.fullScreenMode) {
            this.height = this.device.getDeviceDisplay().getFullHeight();
         } else {
            this.height = this.device.getDeviceDisplay().getHeight();
         }
      }

      return this.height;
   }

   public void keyReleased(int keyCode) {
   }

   public Ticker getTicker() {
      return this.ticker;
   }

   public int getWidth() {
      if (this.width == -1) {
         if (this.fullScreenMode) {
            this.width = this.device.getDeviceDisplay().getFullWidth();
         } else {
            this.width = this.device.getDeviceDisplay().getWidth();
         }
      }

      return this.width;
   }

   public void repaint() {
      if (this.currentDisplay != null) {
         // Idle sleep is Main.autoSleepTimer's (Swing thread) alone: toggling here, from every tab's game thread,
         // woke a sleeping window up again (and raced the timer); the game must keep painting while asleep anyway.
         this.repaint(0, 0, this.getWidth(), this.getHeight());
      }
   }

   public final void sizeChanged(Display d) {
      this.width = -1;
      this.height = -1;
      this.sizeChanged(this.getWidth(), this.getHeight());
   }

   public void hideNotify() {
   }
}
