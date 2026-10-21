package emu;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.microedition.lcdui.Command;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;
import org.microemu.device.j2se.J2SEInputMethod;

public final class SwingDeviceComponentMouseListener extends MouseAdapter {
   public final SwingDeviceComponent deviceComponent;

   @Override
   public final void mousePressed(MouseEvent event) {
      this.deviceComponent.requestFocus();
      SwingDeviceComponent.setMouseButtonDown(this.deviceComponent, true);
      SwingDeviceComponent.setPressedX(this.deviceComponent, event.getX());
      SwingDeviceComponent.setPressedY(this.deviceComponent, event.getY());
      SwingDeviceComponentMouseRepeatedTimerTask.stop();
      if (MIDletBridge.getCurrentMIDlet() != null) {
         org.microemu.device.Device device;
         J2SEInputMethod j2seinputmethod = (J2SEInputMethod)(device = DeviceFactory.getDevice()).getInputMethod();
         boolean flag = device.getDeviceDisplay().isFullScreenMode();
         this.deviceComponent.pressedButton = J2SEDeviceButtonsHelper.getSkinButton(event);
         if (this.deviceComponent.pressedButton != null) {
            if (this.deviceComponent.pressedButton instanceof SoftButton && !flag) {
               Command command;
               if ((command = ((SoftButton)this.deviceComponent.pressedButton).getCommand()) != null) {
                  MIDletAccess midletaccess;
                  if ((midletaccess = MIDletBridge.getMIDletAccess()) == null) {
                     return;
                  }

                  DisplayAccess displayaccess;
                  if ((displayaccess = midletaccess.getDisplayAccess()) == null) {
                     return;
                  }

                  if (command.equals(CommandManager.CMD_MENU)) {
                     CommandManager.getInstance().commandAction(command);
                  } else {
                     try {
                        displayaccess.commandAction(command, displayaccess.getCurrent());
                     } catch (Throwable throwable1) {
                        throw new RuntimeException(throwable1);
                     }
                  }
               }
            } else {
               try {
                  j2seinputmethod.buttonPressed(this.deviceComponent.pressedButton, '\u0000');
               } catch (Throwable throwable) {
                  throw new RuntimeException(throwable);
               }

               SwingDeviceComponentMouseRepeatedTimerTask.schedule(this.deviceComponent, this.deviceComponent.pressedButton, j2seinputmethod);
            }

            SwingDeviceComponent.callA(this.deviceComponent, this.deviceComponent.pressedButton.getShape().getBounds());
         }
      }
   }

   public SwingDeviceComponentMouseListener(SwingDeviceComponent component) {
      this.deviceComponent = component;
   }

   @Override
   public final void mouseReleased(MouseEvent event) {
      SwingDeviceComponent.setMouseButtonDown(this.deviceComponent, false);
      SwingDeviceComponentMouseRepeatedTimerTask.stop();
      if (this.deviceComponent.pressedButton != null && MIDletBridge.getCurrentMIDlet() != null) {
         J2SEInputMethod j2seinputmethod = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod();
         J2SEButton j2sebutton;
         if ((j2sebutton = J2SEDeviceButtonsHelper.getSkinButton(event)) != null) {
            j2seinputmethod.buttonReleased(j2sebutton, '\u0000');
         }

         this.deviceComponent.pressedButton = null;
         if (j2sebutton != null) {
            SwingDeviceComponent.callA(this.deviceComponent, j2sebutton.getShape().getBounds());
         } else {
            this.deviceComponent.repaint();
         }
      }
   }
}
