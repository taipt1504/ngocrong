package org.microemu.app.ui.swing;

import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Screen;
import javax.swing.SwingUtilities;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEInputMethod;

public final class SwingDisplayComponentMouseListener extends MouseAdapter {
   public final SwingDisplayComponent displayComponent;

   /**
    * A right click: one key code carrying the point (the game's UiKeys opens the item menu under it at once, as a tap
    * would after its wait), never a tap, so it neither moves the character nor counts towards a double tap. MIDP has no
    * second button; the code sits far below every key code the game knows. RightClickTest pins the formula, which
    * UiKeys.rightClick decodes.
    */
   public static final int RIGHT_CLICK = -0x10000000;

   public static int rightClickCode(int x, int y) {
      return RIGHT_CLICK - ((Math.max(0, Math.min(x, 0xFFF)) << 12) | Math.max(0, Math.min(y, 0xFFF)));
   }

   @Override
   public final void mouseReleased(MouseEvent event) {
      if (SwingUtilities.isRightMouseButton(event)) {
         return; // the press sent the right click
      }

      Point point = this.displayComponent.translateToGameCoords(event.getX(), event.getY());
      int i = point.x;
      int j = point.y;
      Device device = this.displayComponent.getSlotDevice() != null ? this.displayComponent.getSlotDevice() : DeviceFactory.getDevice();
      DisplayAccess displayaccess = this.displayComponent.getSlotDisplayAccess();
      if (displayaccess == null) {
         MIDletAccess midletaccess = MIDletBridge.getMIDletAccess();
         if (midletaccess != null) {
            displayaccess = midletaccess.getDisplayAccess();
         }
      }

      if (device != null) {
         DeviceFactory.setThreadDevice(device);
         J2SEInputMethod j2seinputmethod = (J2SEInputMethod)device.getInputMethod();
         boolean flag = device.getDeviceDisplay().isFullScreenMode();
         if (device.hasPointerEvents()) {
            if (!flag) {
               if (SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent) != null
                  && SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).isPressed()) {
                  SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).setPressed(false);
                  Rectangle rectangle;
                  if ((rectangle = SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).getPaintable()) != null) {
                     this.displayComponent.repaintRequest(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
                     if (rectangle.contains(i, j) && displayaccess != null) {
                        Displayable displayable = displayaccess.getCurrent();
                        Command command;
                        if ((command = SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).getCommand()) != null) {
                           if (command.equals(CommandManager.CMD_MENU)) {
                              CommandManager.getInstance().commandAction(command);
                           } else {
                              try {
                                 displayaccess.commandAction(command, displayable);
                              } catch (Throwable throwable) {
                                 throw new RuntimeException(throwable);
                              }
                           }
                        } else if (displayable != null && displayable instanceof Screen) {
                           if (SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).getName().equals("up")) {
                              displayaccess.keyPressed(SwingDisplayComponent.callGetDevice(this.displayComponent, ButtonName.UP).getKeyCode());
                           } else if (SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).getName().equals("down")) {
                              displayaccess.keyPressed(SwingDisplayComponent.callGetDevice(this.displayComponent, ButtonName.DOWN).getKeyCode());
                           }
                        }
                     }
                  }
               }

               SwingDisplayComponent.setInitialPressedSoftButton(this.displayComponent, (SoftButton)null);
               return;
            }

            Point point1 = SwingDisplayComponent.deviceCoordinate(device.getDeviceDisplay(), point);
            if (displayaccess != null) {
               displayaccess.pointerReleased(point1.x, point1.y);
            } else if (j2seinputmethod != null) {
               j2seinputmethod.pointerReleased(point1.x, point1.y);
            }
         }
      }
   }

   @Override
   public final void mousePressed(MouseEvent event) {
      if (SwingDisplayComponent.getDeviceComponent(this.displayComponent) != null) {
         SwingDisplayComponent.getDeviceComponent(this.displayComponent).requestFocus();
      }

      Point point = this.displayComponent.translateToGameCoords(event.getX(), event.getY());
      int i = point.x;
      int j = point.y;
      SwingDisplayComponent.setPressedPoint(this.displayComponent, point);
      Device device = this.displayComponent.getSlotDevice() != null ? this.displayComponent.getSlotDevice() : DeviceFactory.getDevice();
      DisplayAccess displayaccess = this.displayComponent.getSlotDisplayAccess();
      if (displayaccess == null) {
         MIDletAccess midletaccess = MIDletBridge.getMIDletAccess();
         if (midletaccess != null) {
            displayaccess = midletaccess.getDisplayAccess();
         }
      }

      if (device != null) {
         DeviceFactory.setThreadDevice(device);
         if (SwingUtilities.isRightMouseButton(event)) {
            if (displayaccess != null && device.hasPointerEvents()) {
               Point point1 = SwingDisplayComponent.deviceCoordinate(device.getDeviceDisplay(), point);
               displayaccess.keyPressed(rightClickCode(point1.x, point1.y));
            }
         } else if (SwingUtilities.isMiddleMouseButton(event)) {
            if (SwingDisplayComponent.getDeviceComponent(this.displayComponent) != null) {
               KeyEvent keyevent = new KeyEvent(SwingDisplayComponent.getDeviceComponent(this.displayComponent), 0, System.currentTimeMillis(), 0, 10, '\uffff');
               SwingDisplayComponent.getDeviceComponent(this.displayComponent).keyPressed(keyevent);
               SwingDisplayComponent.getDeviceComponent(this.displayComponent).keyReleased(keyevent);
            }
         } else {
            J2SEInputMethod j2seinputmethod = (J2SEInputMethod)device.getInputMethod();
            boolean flag = device.getDeviceDisplay().isFullScreenMode();
            if (device.hasPointerEvents()) {
               if (!flag) {
                  Iterator iterator = device.getSoftButtons().iterator();

                  while (iterator.hasNext()) {
                     SoftButton softbutton;
                     Rectangle rectangle;
                     if ((softbutton = (SoftButton)iterator.next()).isVisible() && (rectangle = softbutton.getPaintable()) != null && rectangle.contains(i, j)) {
                        SwingDisplayComponent.setInitialPressedSoftButton(this.displayComponent, softbutton);
                        softbutton.setPressed(true);
                        this.displayComponent.repaintRequest(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
                        return;
                     }
                  }
               }

               Point point1 = SwingDisplayComponent.deviceCoordinate(device.getDeviceDisplay(), point);
               if (displayaccess != null) {
                  displayaccess.pointerPressed(point1.x, point1.y);
               } else if (j2seinputmethod != null) {
                  j2seinputmethod.pointerPressed(point1.x, point1.y);
               }
            }
         }
      }
   }

   public SwingDisplayComponentMouseListener(SwingDisplayComponent component) {
      this.displayComponent = component;
   }
}
