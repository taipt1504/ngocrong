package org.microemu.device.impl.ui;

import emu.CommandManagerMenuCommandListener;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.ui.CommandUI;

public class CommandManager {
   public static final Command CMD_MENU = new Command("Menu", 7, 0);
   public static final Command CMD_BACK = new Command("Back", 2, 0);
   public static final Command CMD_SELECT = new Command("Select", 4, 0);
   public static CommandManager instance = new CommandManager();
   public static Map slotManagers = new HashMap();
   public List menuList = null;
   public CommandListener menuCommandListener = new CommandManagerMenuCommandListener(this);
   public Displayable previous;
   public Vector menuCommands;

   public static Displayable getPrevious(CommandManager manager) {
      return manager.previous;
   }

   public static CommandManager getInstance() {
      Integer integer = MIDletBridge.getThreadSlotId();
      if (integer != null) {
         synchronized (slotManagers) {
            CommandManager commandmanager = (CommandManager)slotManagers.get(integer);
            if (commandmanager == null) {
               commandmanager = new CommandManager();
               slotManagers.put(integer, commandmanager);
            }

            return commandmanager;
         }
      } else {
         return instance;
      }
   }

   public void commandAction(Command command) {
      if (this.menuList == null) {
         this.lateInit();
      }

      this.previous = MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent();
      MIDletBridge.getMIDletAccess().getDisplayAccess().setCurrent(this.menuList);
   }

   public static void callB(CommandManager manager) {
      manager.lateInit();
   }

   public static List getMenuList(CommandManager manager) {
      return manager.menuList;
   }

   public static Command getCMD_SELECT() {
      return CMD_SELECT;
   }

   public static Vector getMenuCommands(CommandManager manager) {
      return manager.menuCommands;
   }

   public static void fillPossibleCommands(Vector buttons, Vector commandsTable) {
      for (int i = 0; i < commandsTable.size(); i++) {
         Enumeration enumeration = buttons.elements();

         while (enumeration.hasMoreElements()) {
            SoftButton softbutton;
            if ((softbutton = (SoftButton)enumeration.nextElement()).getType() == 1
               && softbutton.getCommand() == null
               && softbutton.preferredCommandType((Command)commandsTable.elementAt(i))) {
               softbutton.setCommand((Command)commandsTable.elementAt(i));
               commandsTable.removeElementAt(i);
               i--;
               break;
            }
         }
      }

      for (int j = 0; j < commandsTable.size(); j++) {
         Enumeration enumeration3 = buttons.elements();

         while (enumeration3.hasMoreElements()) {
            SoftButton softbutton3;
            if ((softbutton3 = (SoftButton)enumeration3.nextElement()).getType() == 1 && softbutton3.getCommand() == null) {
               softbutton3.setCommand((Command)commandsTable.elementAt(j));
               commandsTable.removeElementAt(j);
               j--;
               break;
            }
         }
      }

      Enumeration enumeration1 = buttons.elements();

      while (enumeration1.hasMoreElements()) {
         SoftButton softbutton1;
         if ((softbutton1 = (SoftButton)enumeration1.nextElement()).getType() == 1 && softbutton1.getPaintable() == null && softbutton1.getCommand() != null) {
            Enumeration enumeration2 = buttons.elements();

            while (enumeration2.hasMoreElements()) {
               SoftButton softbutton2;
               if ((softbutton2 = (SoftButton)enumeration2.nextElement()).getType() == 1
                  && softbutton2.getPaintable() != null
                  && softbutton2.getCommand() == null) {
                  softbutton2.setCommand(softbutton1.getCommand());
                  break;
               }
            }
         }
      }
   }

   public void updateCommands(Vector commands) {
      if (this.menuList == null) {
         this.lateInit();
      }

      Vector vector = DeviceFactory.getDevice().getSoftButtons();
      int i = 0;
      Enumeration enumeration = vector.elements();

      while (enumeration.hasMoreElements()) {
         SoftButton softbutton;
         if ((softbutton = (SoftButton)enumeration.nextElement()).getType() == 1) {
            softbutton.setCommand((Command)null);
            i++;
         }
      }

      if (commands != null) {
         Vector vector1 = new Vector();

         for (int j = 0; j < commands.size(); j++) {
            vector1.addElement(null);
         }

         enumeration = commands.elements();

         while (enumeration.hasMoreElements()) {
            Command command = ((CommandUI)enumeration.nextElement()).getCommand();

            for (int k = 0; k < vector1.size(); k++) {
               if (vector1.elementAt(k) == null) {
                  vector1.setElementAt(command, k);
                  break;
               }

               if (command.getPriority() < ((Command)vector1.elementAt(k)).getPriority()) {
                  for (int l = vector1.size() - 1; l > k; l--) {
                     if (vector1.elementAt(l - 1) != null) {
                        vector1.setElementAt(vector1.elementAt(l - 1), l);
                     }
                  }
               }
            }
         }

         if (vector1.size() <= i) {
            fillPossibleCommands(vector, vector1);
         } else {
            vector1.insertElementAt(CMD_MENU, 0);
            fillPossibleCommands(vector, vector1);

            while (this.menuList.size() > 0) {
               this.menuList.delete(0);
            }

            for (int i1 = 0; i1 < vector1.size(); i1++) {
               this.menuCommands = vector1;
               this.menuList.append(((Command)vector1.elementAt(i1)).getLabel(), (Image)null);
            }
         }
      }
   }

   public void lateInit() {
      this.menuList = new List("Menu", 3);
      this.menuList.addCommand(CMD_BACK);
      this.menuList.addCommand(CMD_SELECT);
      this.menuList.setCommandListener(this.menuCommandListener);
   }
}
