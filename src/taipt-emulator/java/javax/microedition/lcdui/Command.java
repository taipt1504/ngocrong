package javax.microedition.lcdui;

import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;

public class Command {
   public static final int HELP = 5;
   public static final int STOP = 6;
   public static final int OK = 4;
   public static final int BACK = 2;
   public static final int CANCEL = 3;
   public static final int SCREEN = 1;
   public static final int EXIT = 7;
   public static final int ITEM = 8;
   public String label;
   public int commandType;
   public int priority;
   public CommandUI ui;
   public Command itemCommand;
   public Item focusedItem;
   public Command originalCommand;

   public String getLabel() {
      return this.label;
   }

   public boolean isRegularCommand() {
      return this.originalCommand == null;
   }

   public int getPriority() {
      return this.priority;
   }

   public Command getItemCommand(Item item) {
      if (!this.isRegularCommand()) {
         throw new IllegalStateException();
      }

      if (item == null) {
         throw new NullPointerException();
      }

      if (this.itemCommand == null) {
         this.itemCommand = new Command(this.getLabel(), 8, this.getPriority());
         this.itemCommand.originalCommand = this;
      }

      this.itemCommand.focusedItem = item;
      return this.itemCommand;
   }

   public Command(String shortLabel, int type, int commandPriority) {
      this.label = shortLabel;
      this.commandType = type;
      this.priority = commandPriority;
      this.ui = DeviceFactory.getDevice().getUIFactory().createCommandUI(this);
   }

   public Item getFocusedItem() {
      if (this.isRegularCommand()) {
         throw new IllegalStateException();
      } else {
         return this.focusedItem;
      }
   }

   public Command getOriginalCommand() {
      if (this.isRegularCommand()) {
         throw new IllegalStateException();
      } else {
         return this.originalCommand;
      }
   }

   public int getCommandType() {
      return this.commandType;
   }

   public String getLongLabel() {
      return this.label;
   }

   public void setImage(Image image) {
      this.ui.setImage(image);
   }

   public Command(String shortLabel, String longLabel, int type, int commandPriority) {
      this(shortLabel, type, commandPriority);
   }
}
