package javax.microedition.lcdui;

import emu.AlertDefaultCommandListener;
import emu.ImageStringItem;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.AlertUI;

public class Alert extends Screen {
   public static final int FOREVER = -2;
   public static final Command DISMISS_COMMAND = new Command("OK", 4, 0);
   public static CommandListener defaultListener = new AlertDefaultCommandListener();
   public static Displayable nextDisplayable;
   public ImageStringItem alertContent;
   public Gauge indicator;
   public AlertType type;
   public int time;

   public void setString(String str) {
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidAlertUI")) {
         ((AlertUI)this.ui).setString(str);
      }

      if (this.alertContent == null) {
         this.alertContent = new ImageStringItem((String)null, (Image)null, str);
      }

      this.alertContent.setText(str);
      this.repaint();
   }

   public int getDefaultTimeout() {
      return -2;
   }

   @Override
   public void addCommand(Command cmd) {
      if (cmd != DISMISS_COMMAND) {
         super.addCommand(cmd);
         super.removeCommand(DISMISS_COMMAND);
      }
   }

   public Gauge getIndicator() {
      return this.indicator;
   }

   public void setTimeout(int timeout) {
      if (timeout != -2 && timeout <= 0) {
         throw new IllegalArgumentException();
      }

      if (timeout != -2 && this.getCommands().size() > 1) {
         timeout = -2;
      }

      this.time = timeout;
   }

   @Override
   public void setCommandListener(CommandListener l) {
      if (l == null) {
         l = defaultListener;
      }

      super.setCommandListener(l);
   }

   public int getContentHeight() {
      return this.alertContent.getHeight();
   }

   @Override
   public void removeCommand(Command cmd) {
      if (cmd != DISMISS_COMMAND) {
         super.removeCommand(cmd);
         if (this.getCommands().size() == 0) {
            super.addCommand(DISMISS_COMMAND);
         }
      }
   }

   @Override
   public int paintContent(Graphics g) {
      return this.alertContent.paint(g);
   }

   public void setType(AlertType alertType) {
      this.type = alertType;
      this.repaint();
   }

   public String getString() {
      return this.alertContent.stringComponent.text;
   }

   public AlertType getType() {
      return this.type;
   }

   public void setIndicator(Gauge gauge) {
      if (gauge == null) {
         if (this.indicator != null) {
            this.indicator.setOwner((Screen)null);
         }

         this.indicator = null;
         this.repaint();
      } else {
         if (gauge.getLayout() != 0
            || gauge.getLabel() != null
            || gauge.prefHeight != -1
            || gauge.prefWidth != -1
            || gauge.commandListener != null
            || gauge.isInteractive()
            || gauge.getOwner() != null
            || !gauge.commands.isEmpty()) {
            throw new IllegalArgumentException("This gauge cannot emu.be added to an Alert");
         }

         gauge.setOwner(this);
         this.indicator = gauge;
         this.repaint();
      }
   }

   public Image getImage() {
      return this.alertContent.img;
   }

   public void setImage(Image img) {
      if (this.alertContent == null) {
         this.alertContent = new ImageStringItem((String)null, img, (String)null);
      }

      if (img != null && img.isMutable()) {
         img = Image.createImage(img);
      }

      this.alertContent.setImage(img);
      this.repaint();
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom) {
      Font font = Font.getDefaultFont();
      if (gameKeyCode == 1 && top != 0) {
         return -font.getHeight();
      } else {
         return gameKeyCode == 6 && bottom < this.getContentHeight() ? font.getHeight() : 0;
      }
   }

   public Alert(String alertTitle) {
      this(alertTitle, (String)null, (Image)null, (AlertType)null);
   }

   public int getTimeout() {
      return this.time;
   }

   public Alert(String alertTitle, String alertText, Image alertImage, AlertType alertType) {
      super(alertTitle);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createAlertUI(this));
      this.setTimeout(this.getDefaultTimeout());
      this.setString(alertText);
      this.setImage(alertImage);
      this.setType(alertType);
      super.addCommand(DISMISS_COMMAND);
      super.setCommandListener(defaultListener);
   }

   @Override
   public void showNotify() {
      super.showNotify();
      this.viewPortY = 0;
   }
}
