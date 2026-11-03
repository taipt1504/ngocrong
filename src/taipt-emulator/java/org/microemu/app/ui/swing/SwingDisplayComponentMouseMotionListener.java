package org.microemu.app.ui.swing;

import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Common;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.InputMethodImpl;
import org.microemu.device.impl.Rectangle;

public final class SwingDisplayComponentMouseMotionListener implements MouseMotionListener {
   public final SwingDisplayComponent displayComponent;

   public SwingDisplayComponentMouseMotionListener(SwingDisplayComponent component) {
      this.displayComponent = component;
   }

   @Override
   public final void mouseDragged(MouseEvent event) {
      if (javax.swing.SwingUtilities.isRightMouseButton(event) && !javax.swing.SwingUtilities.isLeftMouseButton(event)) {
         return; // a right click is no tap (SwingDisplayComponentMouseListener.rightClickCode): nothing to drag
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
         if (SwingDisplayComponent.getShowMouseCoordinates(this.displayComponent)) {
            StringBuffer stringbuffer = new StringBuffer();
            int k = i - SwingDisplayComponent.getPressedPoint(this.displayComponent).x;
            int l = j - SwingDisplayComponent.getPressedPoint(this.displayComponent).y;
            Point point1 = SwingDisplayComponent.deviceCoordinate(device.getDeviceDisplay(), SwingDisplayComponent.getPressedPoint(this.displayComponent));
            stringbuffer.append(point1.x).append(",").append(point1.y).append(" ").append(k).append("x").append(l);
            Common.setStatusBar(stringbuffer.toString());
         }

         InputMethodImpl inputmethodimpl = (InputMethodImpl)device.getInputMethod();
         boolean flag = device.getDeviceDisplay().isFullScreenMode();
         if (device.hasPointerMotionEvents()) {
            Rectangle rectangle;
            if (!flag
               && SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent) != null
               && (rectangle = SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).getPaintable()) != null) {
               if (rectangle.contains(i, j)) {
                  if (!SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).isPressed()) {
                     SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).setPressed(true);
                     this.displayComponent.repaintRequest(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
                  }
               } else if (SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).isPressed()) {
                  SwingDisplayComponent.getInitialPressedSoftButton(this.displayComponent).setPressed(false);
                  this.displayComponent.repaintRequest(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
               }
            }

            Point point2 = SwingDisplayComponent.deviceCoordinate(device.getDeviceDisplay(), point);
            if (displayaccess != null) {
               displayaccess.pointerDragged(point2.x, point2.y);
            } else if (inputmethodimpl != null) {
               inputmethodimpl.pointerDragged(point2.x, point2.y);
            }
         }
      }
   }

   @Override
   public final void mouseMoved(MouseEvent event) {
      if (SwingDisplayComponent.getShowMouseCoordinates(this.displayComponent)) {
         Point point = this.displayComponent.translateToGameCoords(event.getX(), event.getY());
         int i = point.x;
         int j = point.y;
         Device device = this.displayComponent.getSlotDevice() != null ? this.displayComponent.getSlotDevice() : DeviceFactory.getDevice();
         if (device != null) {
            StringBuffer stringbuffer = new StringBuffer();
            Point point1 = SwingDisplayComponent.deviceCoordinate(device.getDeviceDisplay(), new Point(i, j));
            stringbuffer.append(point1.x).append(",").append(point1.y);
            Common.setStatusBar(stringbuffer.toString());
         }
      }
   }
}
