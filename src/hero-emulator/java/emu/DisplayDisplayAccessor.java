package emu;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.ItemCommandListener;
import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.DisplayAccess;
import org.microemu.GameCanvasKeyAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.device.ui.DisplayableUI;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.PointerEvent;

public class DisplayDisplayAccessor implements DisplayAccess {
   public final Display outerDisplay;
   public Display display;

   @Override
   public boolean isFullScreenMode() {
      Displayable displayable;
      return (displayable = this.getCurrent()) instanceof Canvas ? ((Canvas)displayable).fullScreenMode : false;
   }

   @Override
   public void pointerPressed(int x, int y) {
      Displayable.timeClick = System.currentTimeMillis();
      if (Display.access$000(this.outerDisplay) != null) {
         EventDispatcher eventdispatcher = Display.access$100(this.outerDisplay);
         EventDispatcher eventdispatcher1 = Display.access$100(this.outerDisplay);
         eventdispatcher1.getClass();
         eventdispatcher.put(new PointerEvent(eventdispatcher1, new DisplayAccessorPointerPressedRunnable(this, x, y), (short)0, x, y));
      }
   }

   public DisplayDisplayAccessor(Display outer, Display targetDisplay) {
      this.outerDisplay = outer;
      this.display = targetDisplay;
   }

   @Override
   public Displayable getCurrent() {
      return this.getDisplay().getCurrent();
   }

   @Override
   public Display getDisplay() {
      return this.display;
   }

   @Override
   public void commandAction(Command c, Displayable d) throws Throwable {
      if (c.isRegularCommand()) {
         CommandListener commandlistener;
         if (d != null && (commandlistener = d.getCommandListener()) != null) {
            commandlistener.commandAction(c, d);
         }
      } else {
         ItemCommandListener itemcommandlistener;
         javax.microedition.lcdui.Item item;
         if ((itemcommandlistener = (item = c.getFocusedItem()).getItemCommandListener()) != null) {
            itemcommandlistener.commandAction(c.getOriginalCommand(), item);
         }
      }
   }

   @Override
   public void serviceRepaints() {
      this.getDisplay().serviceRepaints();
   }

   @Override
   public void sizeChanged() {
      if (Display.access$000(this.outerDisplay) != null) {
         if (Display.access$000(this.outerDisplay) instanceof GameCanvas) {
            Display.access$000(this.outerDisplay).width = -1;
            Display.access$000(this.outerDisplay).height = -1;
            MIDletBridge.getGameCanvasKeyAccess((GameCanvas)Display.access$000(this.outerDisplay)).initBuffer();
         }

         Display.access$000(this.outerDisplay).sizeChanged(this.outerDisplay);
      }
   }

   @Override
   public void clean() {
      if (Display.access$000(this.outerDisplay) != null) {
         Display.access$000(this.outerDisplay).hideNotify();
      }

      Display.access$100(this.outerDisplay).cancel();
      Display.access$200(this.outerDisplay).cancel();
   }

   @Override
   public void pointerDragged(int x, int y) {
      if (Display.access$000(this.outerDisplay) != null) {
         EventDispatcher eventdispatcher = Display.access$100(this.outerDisplay);
         EventDispatcher eventdispatcher1 = Display.access$100(this.outerDisplay);
         eventdispatcher1.getClass();
         eventdispatcher.put(new PointerEvent(eventdispatcher1, new DisplayAccessorPointerDraggedRunnable(this, x, y), (short)2, x, y));
      }
   }

   @Override
   public void pointerReleased(int x, int y) {
      if (Display.access$000(this.outerDisplay) != null) {
         EventDispatcher eventdispatcher = Display.access$100(this.outerDisplay);
         EventDispatcher eventdispatcher1 = Display.access$100(this.outerDisplay);
         eventdispatcher1.getClass();
         eventdispatcher.put(new PointerEvent(eventdispatcher1, new DisplayAccessorPointerReleasedRunnable(this, x, y), (short)1, x, y));
      }
   }

   public void processGameCanvasKeyEvent(GameCanvas c, int k, boolean press) {
      GameCanvasKeyAccess gamecanvaskeyaccess = MIDletBridge.getGameCanvasKeyAccess(c);
      int i = c.getGameAction(k);
      boolean flag = false;
      if (i != 0) {
         if (press) {
            gamecanvaskeyaccess.recordKeyPressed(c, i);
         } else {
            gamecanvaskeyaccess.recordKeyReleased(c, i);
         }

         flag = gamecanvaskeyaccess.suppressedKeyEvents(c);
      }

      if (!flag) {
         if (press) {
            Display.access$100(this.outerDisplay).put(new DisplayKeyEvent(this.outerDisplay, (short)0, k));
            return;
         }

         Display.access$100(this.outerDisplay).put(new DisplayKeyEvent(this.outerDisplay, (short)1, k));
      }
   }

   @Override
   public void keyRepeated(int keyCode) {
      Display.access$100(this.outerDisplay).put(new DisplayKeyEvent(this.outerDisplay, (short)2, keyCode));
   }

   @Override
   public void repaint() {
      Displayable displayable;
      if ((displayable = this.getCurrent()) != null) {
         this.getDisplay().repaint(displayable, 0, 0, displayable.getWidth(), displayable.getHeight());
      }
   }

   @Override
   public void keyReleased(int keyCode) {
      if (Display.access$000(this.outerDisplay) != null && Display.access$000(this.outerDisplay) instanceof GameCanvas) {
         this.processGameCanvasKeyEvent((GameCanvas)Display.access$000(this.outerDisplay), keyCode, false);
      } else {
         Display.access$100(this.outerDisplay).put(new DisplayKeyEvent(this.outerDisplay, (short)1, keyCode));
      }
   }

   @Override
   public DisplayableUI getCurrentUI() {
      Displayable displayable;
      return (displayable = this.getCurrent()) == null ? null : displayable.ui;
   }

   @Override
   public void keyPressed(int keyCode) {
      Displayable.timeClick = System.currentTimeMillis();
      if (keyCode == 92) {
         Main.toggleGlobalSleep();
      } else {
         if (Display.access$000(this.outerDisplay) != null && Display.access$000(this.outerDisplay) instanceof GameCanvas) {
            this.processGameCanvasKeyEvent((GameCanvas)Display.access$000(this.outerDisplay), keyCode, true);
         } else {
            Display.access$100(this.outerDisplay).put(new DisplayKeyEvent(this.outerDisplay, (short)0, keyCode));
         }
      }
   }

   @Override
   public void paint(Graphics g) {
      if (Display.access$000(this.outerDisplay) != null) {
         try {
            Display.access$000(this.outerDisplay).paint(g);
         } catch (Throwable throwable) {
            throwable.printStackTrace();
         }

         g.translate(-g.getTranslateX(), -g.getTranslateY());
      }
   }

   @Override
   public void setCurrent(Displayable d) {
      this.getDisplay().setCurrent(d);
   }
}
