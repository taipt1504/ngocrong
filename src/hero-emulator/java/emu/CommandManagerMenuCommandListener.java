package emu;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.List;
import org.microemu.MIDletBridge;
import org.microemu.device.impl.ui.CommandManager;

public final class CommandManagerMenuCommandListener implements CommandListener {
   public final CommandManager commandManager;

   public CommandManagerMenuCommandListener(CommandManager manager) {
      this.commandManager = manager;
   }

   @Override
   public final void commandAction(Command command, Displayable displayable) throws Throwable {
      if (CommandManager.getMenuList(this.commandManager) == null) {
         CommandManager.callB(this.commandManager);
      }

      MIDletBridge.getMIDletAccess().getDisplayAccess().setCurrent(CommandManager.getPrevious(this.commandManager));
      if (command == CommandManager.getCMD_SELECT() || command == List.SELECT_COMMAND) {
         MIDletBridge.getMIDletAccess()
            .getDisplayAccess()
            .commandAction(
               (Command)CommandManager.getMenuCommands(this.commandManager).elementAt(CommandManager.getMenuList(this.commandManager).getSelectedIndex()),
               CommandManager.getPrevious(this.commandManager)
            );
      }
   }
}
