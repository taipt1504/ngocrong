package org.microemu.device.impl.ui;

import java.util.Vector;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.DisplayableUI;

public class DisplayableImplUI implements DisplayableUI {
   public Vector commands = new Vector();
   public Displayable displayable;

   public DisplayableImplUI(Displayable target) {
      this.displayable = target;
   }

   @Override
   public void addCommandUI(CommandUI cmd) {
      for (int i = 0; i < this.commands.size(); i++) {
         if (cmd == (CommandUI)this.commands.elementAt(i)) {
            return;
         }
      }

      boolean flag = false;

      for (int j = 0; j < this.commands.size(); j++) {
         if (cmd.getCommand().getPriority() < ((CommandUI)this.commands.elementAt(j)).getCommand().getPriority()) {
            this.commands.insertElementAt(cmd, j);
            flag = true;
            break;
         }
      }

      if (!flag) {
         this.commands.addElement(cmd);
      }

      if (this.displayable.isShown()) {
         this.updateCommands();
      }
   }

   @Override
   public Vector getCommandsUI() {
      return this.commands;
   }

   @Override
   public void hideNotify() {
   }

   @Override
   public void removeCommandUI(CommandUI cmd) {
      this.commands.removeElement(cmd);
      if (this.displayable.isShown()) {
         this.updateCommands();
      }
   }

   @Override
   public void showNotify() {
      this.updateCommands();
   }

   public void updateCommands() {
      Device device = DeviceFactory.getDevice();

      try {
         if (this.displayable != null && this.displayable.getDevice() != null) {
            DeviceFactory.setThreadDevice(this.displayable.getDevice());
         }

         CommandManager.getInstance().updateCommands(this.getCommandsUI());
      } finally {
         DeviceFactory.setThreadDevice(device);
      }

      MIDletAccess midletaccess;
      DisplayAccess displayaccess;
      if ((midletaccess = MIDletBridge.getMIDletAccess()) != null && (displayaccess = midletaccess.getDisplayAccess()) != null) {
         displayaccess.repaint();
      }
   }

   @Override
   public void invalidate() {
   }

   @Override
   public void setCommandListener(CommandListener l) {
   }
}
