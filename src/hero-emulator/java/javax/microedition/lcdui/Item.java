package javax.microedition.lcdui;

import emu.StringComponent;
import java.util.Vector;
import org.microemu.device.DeviceFactory;

public abstract class Item {
   public static final int PLAIN = 0;
   public static final int BUTTON = 2;
   public static final int LAYOUT_2 = 16384;
   public static final int LAYOUT_NEWLINE_AFTER = 512;
   public static final int LAYOUT_VSHRINK = 4096;
   public static final int LAYOUT_CENTER = 3;
   public static final int LAYOUT_LEFT = 1;
   public static final int LAYOUT_EXPAND = 2048;
   public static final int LAYOUT_TOP = 16;
   public static final int LAYOUT_RIGHT = 2;
   public static final int LAYOUT_NEWLINE_BEFORE = 256;
   public static final int LAYOUT_SHRINK = 1024;
   public static final int LAYOUT_VEXPAND = 8192;
   public static final int LAYOUT_BOTTOM = 32;
   public static final int OUTOFITEM = Integer.MAX_VALUE;
   public static final int LAYOUT_DEFAULT = 0;
   public static final int LAYOUT_VCENTER = 48;
   public static final int HYPERLINK = 1;
   public Screen owner = null;
   public boolean focus = false;
   public StringComponent labelComponent;
   public Vector commands;
   public int prefHeight;
   public int prefWidth;
   public Command defaultCommand;
   public ItemCommandListener commandListener;
   public int layout;

   public void setFocus(boolean state) {
      this.focus = state;
   }

   public int getMaximumHeight() {
      return this.owner != null ? this.owner.getHeight() * 10 : DeviceFactory.getDevice().getDeviceDisplay().getHeight() * 10;
   }

   public boolean select() {
      if (this.defaultCommand != null && this.commandListener != null) {
         this.commandListener.commandAction(this.defaultCommand, this);
         return true;
      } else {
         return false;
      }
   }

   public void setLayout(int newLayout) {
      if ((newLayout & 1024) != 0 && (newLayout & 2048) != 0 || (newLayout & 4096) != 0 && (newLayout & 8192) != 0) {
         throw new IllegalArgumentException("Bad combination of layout policies");
      }

      this.layout = newLayout;
      this.repaint();
   }

   public ItemCommandListener getItemCommandListener() {
      return this.commandListener;
   }

   public void repaintOwner() {
      Screen screen;
      if ((screen = this.getOwner()) != null) {
         screen.repaint();
      }
   }

   public abstract int paint(Graphics g);

   public int getMaximumWidth() {
      return this.owner != null ? this.owner.getWidth() - 3 : DeviceFactory.getDevice().getDeviceDisplay().getWidth() - 3;
   }

   public void notifyStateChanged() {
      Screen screen;
      if ((screen = this.getOwner()) != null && screen instanceof Form) {
         Form form;
         (form = (Form)screen).fireItemStateListener(this);
      }
   }

   public Item(String label) {
      this.labelComponent = new StringComponent(label);
      this.commands = new Vector();
   }

   public int getHeight() {
      return this.labelComponent.getHeight();
   }

   public String getLabel() {
      return this.labelComponent.text;
   }

   public void setLabel(String label) {
      this.labelComponent.setText(label);
      this.repaint();
   }

   public int getLayout() {
      return this.layout;
   }

   public void repaint() {
      if (this.owner != null) {
         this.owner.repaint();
      }
   }

   public int getPreferredWidth() {
      int i = this.prefWidth;
      int j = this.getMinimumWidth();
      int k = this.getMaximumWidth();
      if (i == -1) {
         return k;
      }

      if (i < j) {
         i = j;
      } else if (i > k) {
         i = k;
      }

      return i;
   }

   public void setItemCommandListener(ItemCommandListener l) {
      this.commandListener = l;
   }

   public void keyPressed(int keyCode) {
   }

   public boolean hasFocus() {
      return this.focus;
   }

   public int getPreferredHeight() {
      int i = this.prefHeight;
      int j = this.getMinimumHeight();
      int k = this.getMaximumHeight();
      if (i == -1) {
         return j;
      }

      if (i < j) {
         i = j;
      } else if (i > k) {
         i = k;
      }

      return i;
   }

   public int getMinimumHeight() {
      return this.labelComponent != null ? this.labelComponent.getHeight() : 0;
   }

   public boolean isFocusable() {
      return false;
   }

   public void setOwner(Screen ownerScreen) {
      this.owner = ownerScreen;
      if (ownerScreen == null) {
         this.setFocus(false);
      }
   }

   public int traverse(int gameKeyCode, int top, int bottom, boolean action) {
      return 0;
   }

   public int getMinimumWidth() {
      return this.getMaximumWidth();
   }

   public void removeCommand(Command cmd) {
      this.commands.removeElement(cmd);
      if (this.defaultCommand == cmd) {
         this.defaultCommand = null;
      }

      this.repaintOwner();
   }

   public Screen getOwner() {
      return this.owner;
   }

   public void pointerPressed(int x, int y) {
   }

   public void setDefaultCommand(Command cmd) {
      this.defaultCommand = cmd;
      if (cmd != null) {
         if (this.commands.contains(cmd)) {
            this.addCommand(cmd);
         } else {
            this.repaintOwner();
         }
      } else {
         this.repaintOwner();
      }
   }

   public void setPreferredSize(int width, int height) {
      if (width >= -1 && height >= -1) {
         this.prefWidth = width;
         this.prefHeight = height;
         this.repaint();
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void paintContent(Graphics g) {
      this.labelComponent.paint(g);
   }

   public void addCommand(Command cmd) {
      if (cmd == null) {
         throw new NullPointerException();
      }

      if (!this.commands.contains(cmd)) {
         boolean flag = false;

         for (int i = 0; i < this.commands.size(); i++) {
            if (cmd.getPriority() < ((Command)this.commands.elementAt(i)).getPriority()) {
               this.commands.insertElementAt(cmd, i);
               flag = true;
               break;
            }
         }

         if (!flag) {
            this.commands.addElement(cmd);
         }

         this.repaintOwner();
      }
   }
}
