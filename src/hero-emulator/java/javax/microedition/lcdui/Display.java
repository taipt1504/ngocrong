package javax.microedition.lcdui;

import emu.DisplayAlertTimeout;
import emu.DisplayDisplayAccessor;
import emu.DisplayGaugePaintTask;
import emu.DisplayShowNotifyRunnable;
import emu.DisplayTickerPaintTask;
import emu.Display_RunnableWrapper;
import java.util.Timer;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.PaintEvent;
import org.microemu.device.ui.ShowNotifyEvent;

public class Display {
   public static final int COLOR_FOREGROUND = 1;
   public static final int LIST_ELEMENT = 1;
   public static final int CHOICE_GROUP_ELEMENT = 2;
   public static final int COLOR_HIGHLIGHTED_BORDER = 5;
   public static final int COLOR_BORDER = 4;
   public static final int COLOR_BACKGROUND = 0;
   public static final int ALERT = 3;
   public static final int COLOR_HIGHLIGHTED_BACKGROUND = 2;
   public static final int COLOR_HIGHLIGHTED_FOREGROUND = 3;
   public Displayable current = null;
   public DisplayDisplayAccessor accessor = null;
   public final Timer timer = new Timer();
   public EventDispatcher eventDispatcher;

   public void repaint(Displayable d, int x, int y, int width, int height) {
      if (this.current == d) {
         EventDispatcher eventdispatcher = this.eventDispatcher;
         EventDispatcher eventdispatcher1 = this.eventDispatcher;
         eventdispatcher1.getClass();
         eventdispatcher.put(new PaintEvent(eventdispatcher1, x, y, width, height));
      }
   }

   public void setCurrentItem(Item item) {
   }

   public int numColors() {
      return DeviceFactory.getDevice().getDeviceDisplay().numColors();
   }

   public boolean isShown(Displayable d) {
      return this.current != null && this.current == d;
   }

   public static Displayable access$002(Display x0, Displayable x1) {
      return x0.current = x1;
   }

   public static Timer access$200(Display display) {
      return display.timer;
   }

   public boolean flashBacklight(int duration) {
      return false;
   }

   public void setScrollUp(boolean state) {
      DeviceFactory.getDevice().getDeviceDisplay().setScrollUp(state);
   }

   public static Displayable access$000(Display x0) {
      return x0.current;
   }

   public int numAlphaLevels() {
      return DeviceFactory.getDevice().getDeviceDisplay().numAlphaLevels();
   }

   public int getBestImageHeight(int imageType) {
      return 0;
   }

   public void callSerially(Runnable runnable) {
      this.eventDispatcher.put(runnable);
   }

   public boolean isColor() {
      return DeviceFactory.getDevice().getDeviceDisplay().isColor();
   }

   public void setScrollDown(boolean state) {
      DeviceFactory.getDevice().getDeviceDisplay().setScrollDown(state);
   }

   public Displayable getCurrent() {
      return this.current;
   }

   public static Display getDisplay(MIDlet m) {
      Display display;
      if (MIDletBridge.getMIDletAccess(m).getDisplayAccess() == null) {
         display = new Display();
         MIDletBridge.getMIDletAccess(m).setDisplayAccess(display.accessor);
      } else {
         display = MIDletBridge.getMIDletAccess(m).getDisplayAccess().getDisplay();
      }

      return display;
   }

   public Display() {
      this.accessor = new DisplayDisplayAccessor(this, this);
      this.eventDispatcher = DeviceFactory.getDevice().getUIFactory().createEventDispatcher(this);
      this.timer.scheduleAtFixedRate(new Display_RunnableWrapper(this, new DisplayTickerPaintTask(this, (byte)0)), 0L, Ticker.PAINT_TIMEOUT);
      this.timer.scheduleAtFixedRate(new Display_RunnableWrapper(this, new DisplayGaugePaintTask(this, (byte)0)), 0L, Ticker.PAINT_TIMEOUT);
   }

   public int getBorderStyle(boolean highlighted) {
      return highlighted ? 1 : 0;
   }

   public void serviceRepaints() {
      if ("event-thread".equals(Thread.currentThread().getName())) {
         DeviceFactory.getDevice().getDeviceDisplay().repaint(0, 0, this.current.getWidth(), this.current.getHeight());
      } else {
         this.eventDispatcher.serviceRepaints();
      }
   }

   public void clearAlert() {
      this.setCurrent(Alert.nextDisplayable);
   }

   public void setCurrent(Displayable nextDisplayable) {
      if (nextDisplayable != null) {
         EventDispatcher eventdispatcher = this.eventDispatcher;
         EventDispatcher eventdispatcher1 = this.eventDispatcher;
         eventdispatcher1.getClass();
         eventdispatcher.put(new ShowNotifyEvent(eventdispatcher1, new DisplayShowNotifyRunnable(this, nextDisplayable)));
      }
   }

   public int getBestImageWidth(int imageType) {
      return 0;
   }

   public boolean vibrate(int duration) {
      return DeviceFactory.getDevice().vibrate(duration);
   }

   public void setCurrent(Alert alert, Displayable nextDisplayable) {
      Alert.nextDisplayable = nextDisplayable;
      this.current = alert;
      this.current.showNotify(this);
      this.current.repaint();
      if (alert.getTimeout() != -2) {
         DisplayAlertTimeout displayalerttimeout = new DisplayAlertTimeout(this, alert.getTimeout());
         new Thread(displayalerttimeout).start();
      }
   }

   public static int getKeyCode(int gameAction) throws Throwable {
      return DeviceFactory.getDevice().getInputMethod().getKeyCode(gameAction);
   }

   public static int getGameAction(int keyCode) {
      return DeviceFactory.getDevice().getInputMethod().getGameAction(keyCode);
   }

   public static String getKeyName(int keyCode) {
      return DeviceFactory.getDevice().getInputMethod().getKeyName(keyCode);
   }

   public static EventDispatcher access$100(Display x0) {
      return x0.eventDispatcher;
   }

   public int getColor(int colorSpecifier) {
      switch (colorSpecifier) {
         case 0:
         case 3:
         case 5:
            return 16777215;
         default:
            return 0;
      }
   }
}
