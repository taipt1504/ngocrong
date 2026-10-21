package emu;

import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import org.microemu.app.Common;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;

public final class SwingDeviceComponentMouseMotionListener implements MouseMotionListener {
   public final SwingDeviceComponent deviceComponent;

   @Override
   public final void mouseDragged(MouseEvent e) {
      this.mouseMoved(e);
   }

   @Override
   public final void mouseMoved(MouseEvent e) {
      if (SwingDeviceComponent.getShowMouseCoordinates(this.deviceComponent)) {
         StringBuffer stringbuffer = new StringBuffer();
         if (SwingDeviceComponent.getMouseButtonDown(this.deviceComponent)) {
            int i = e.getX() - SwingDeviceComponent.getPressedX(this.deviceComponent);
            int j = e.getY() - SwingDeviceComponent.getPressedY(this.deviceComponent);
            stringbuffer.append(SwingDeviceComponent.getPressedX(this.deviceComponent))
               .append(",")
               .append(SwingDeviceComponent.getPressedY(this.deviceComponent))
               .append(" ")
               .append(i)
               .append("x")
               .append(j);
         } else {
            stringbuffer.append(e.getX()).append(",").append(e.getY());
         }

         Common.setStatusBar(stringbuffer.toString());
      }

      if (!SwingDeviceComponent.getMouseButtonDown(this.deviceComponent) || this.deviceComponent.pressedButton != null) {
         this.deviceComponent.prevOverButton = this.deviceComponent.overButton;
         this.deviceComponent.overButton = J2SEDeviceButtonsHelper.getSkinButton(e);
         if (this.deviceComponent.overButton != this.deviceComponent.prevOverButton) {
            if (this.deviceComponent.prevOverButton != null) {
               SwingDeviceComponentMouseRepeatedTimerTask.mouseReleased();
               this.deviceComponent.pressedButton = null;
               SwingDeviceComponent.callA(this.deviceComponent, this.deviceComponent.prevOverButton.getShape().getBounds());
            }

            if (this.deviceComponent.overButton != null) {
               SwingDeviceComponent.callA(this.deviceComponent, this.deviceComponent.overButton.getShape().getBounds());
               return;
            }
         } else if (this.deviceComponent.overButton == null) {
            SwingDeviceComponentMouseRepeatedTimerTask.mouseReleased();
            this.deviceComponent.pressedButton = null;
            if (this.deviceComponent.prevOverButton != null) {
               SwingDeviceComponent.callA(this.deviceComponent, this.deviceComponent.prevOverButton.getShape().getBounds());
            }
         }
      }
   }

   public SwingDeviceComponentMouseMotionListener(SwingDeviceComponent component) {
      this.deviceComponent = component;
   }
}
