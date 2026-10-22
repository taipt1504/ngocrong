package org.microemu.device.j2se;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.Shape;
import org.microemu.device.impl.SoftButton;

public class J2SESoftButton extends J2SEButton implements SoftButton {
   public static int LEFT = 1;
   public static int RIGHT = 2;
   public static Class class$org$microemu$device$j2se$J2SESoftButton;
   public static Class class$javax$microedition$lcdui$Command;
   public Vector commandTypes = new Vector();
   public Command command = null;
   public int type;
   public Rectangle paintable;
   public boolean visible;
   public boolean pressed;
   public Font font;
   public int alignment;
   public Image normalImage;
   public Image pressedImage;

   @Override
   public boolean preferredCommandType(Command cmd) {
      Enumeration enumeration = this.commandTypes.elements();

      while (enumeration.hasMoreElements()) {
         if (cmd.getCommandType() == (Integer)enumeration.nextElement()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public Command getCommand() {
      return this.command;
   }

   @Override
   public void setPaintable(Rectangle paintableArea) {
      this.paintable = paintableArea;
   }

   public J2SESoftButton(
      int skinVersion,
      String buttonName,
      Shape buttonShape,
      int buttonKeyCode,
      String keyboardKeyNames,
      Rectangle paintableArea,
      String alignmentName,
      Vector commandNames,
      Font buttonFont
   ) {
      super(skinVersion, buttonName, buttonShape, buttonKeyCode, keyboardKeyNames, (String)null, new Hashtable(), false);
      this.type = 1;
      this.paintable = paintableArea;
      this.visible = true;
      this.pressed = false;
      this.font = buttonFont;
      if (alignmentName != null) {
         try {
            this.alignment = (class$org$microemu$device$j2se$J2SESoftButton == null
                  ? (class$org$microemu$device$j2se$J2SESoftButton = class$("org.microemu.device.j2se.J2SESoftButton"))
                  : class$org$microemu$device$j2se$J2SESoftButton)
               .getField(alignmentName)
               .getInt(null);
         } catch (Throwable throwable1) {
            System.err.println(throwable1);
         }
      }

      Enumeration enumeration = commandNames.elements();

      while (enumeration.hasMoreElements()) {
         buttonName = (String)enumeration.nextElement();

         try {
            this.addCommandType(
               (class$javax$microedition$lcdui$Command == null
                     ? (class$javax$microedition$lcdui$Command = class$("javax.microedition.lcdui.Command"))
                     : class$javax$microedition$lcdui$Command)
                  .getField(buttonName)
                  .getInt(null)
            );
         } catch (Exception exception) {
            System.err.println("a3" + exception);
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }
      }
   }

   @Override
   public int getType() {
      return this.type;
   }

   public static Class class$(String str) throws Throwable {
      try {
         return Class.forName(str);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public void paint(Graphics g) {
      if (this.visible && this.paintable != null) {
         java.awt.Shape shape = g.getClip();
         g.setClip(this.paintable.x, this.paintable.y, this.paintable.width, this.paintable.height);
         if (this.type != 1) {
            if (this.type == 2) {
               if (this.pressed) {
                  g.drawImage(((J2SEImmutableImage)this.pressedImage).getImage(), this.paintable.x, this.paintable.y, (ImageObserver)null);
               } else {
                  g.drawImage(((J2SEImmutableImage)this.normalImage).getImage(), this.paintable.x, this.paintable.y, (ImageObserver)null);
               }
            }
         } else {
            Device device = DeviceFactory.getDevice();
            J2SEDeviceDisplay j2sedevicedisplay = device != null && device.getDeviceDisplay() instanceof J2SEDeviceDisplay
               ? (J2SEDeviceDisplay)device.getDeviceDisplay()
               : null;
            if (j2sedevicedisplay != null && j2sedevicedisplay.isResizable()) {
               if (this.pressed) {
                  g.setColor(new Color(215, 220, 230));
               } else {
                  g.setColor(new Color(244, 245, 248));
               }

               g.fillRect(this.paintable.x, this.paintable.y, this.paintable.width, this.paintable.height);
               synchronized (this) {
                  if (this.command != null) {
                     g.setFont(new java.awt.Font("SansSerif", 1, 12));
                     FontMetrics fontmetrics = g.getFontMetrics();
                     int l = fontmetrics.stringWidth(this.command.getLabel());
                     int j;
                     if (this.alignment == RIGHT) {
                        j = this.paintable.width - l - 12;
                     } else {
                        j = 12;
                     }

                     int k = this.paintable.y + (this.paintable.height + fontmetrics.getAscent() - fontmetrics.getDescent()) / 2;
                     if (this.pressed) {
                        g.setColor(new Color(0, 102, 204));
                     } else {
                        g.setColor(new Color(30, 35, 45));
                     }

                     g.drawString(this.command.getLabel(), this.paintable.x + j, k);
                  }
               }
            } else {
               int i = 0;
               if (j2sedevicedisplay != null) {
                  if (this.pressed) {
                     g.setColor(j2sedevicedisplay.foregroundColor);
                  } else {
                     g.setColor(j2sedevicedisplay.backgroundColor);
                  }
               }

               g.fillRect(this.paintable.x, this.paintable.y, this.paintable.width, this.paintable.height);
               synchronized (this) {
                  if (this.command != null) {
                     if (this.font != null && device != null) {
                        J2SEFont j2sefont = (J2SEFont)((J2SEFontManager)device.getFontManager()).getFont(this.font);
                        g.setFont(j2sefont.getFont());
                     }

                     FontMetrics fontmetrics1 = g.getFontMetrics();
                     if (this.alignment == RIGHT) {
                        i = this.paintable.width - fontmetrics1.stringWidth(this.command.getLabel()) - 1;
                     }

                     if (j2sedevicedisplay != null) {
                        if (this.pressed) {
                           g.setColor(j2sedevicedisplay.backgroundColor);
                        } else {
                           g.setColor(j2sedevicedisplay.foregroundColor);
                        }
                     }

                     g.drawString(this.command.getLabel(), this.paintable.x + i, this.paintable.y + this.paintable.height - fontmetrics1.getDescent());
                  }
               }
            }
         }

         g.setClip(shape);
      }
   }

   @Override
   public void setCommand(Command cmd) {
      synchronized (this) {
         this.command = cmd;
      }
   }

   public J2SESoftButton(int skinVersion, String buttonName, Rectangle paintableArea, Image normalImg, Image pressedImg) {
      super(skinVersion, buttonName, (Shape)null, Integer.MIN_VALUE, (String)null, (String)null, (Hashtable)null, false);
      this.type = 2;
      this.paintable = paintableArea;
      this.normalImage = normalImg;
      this.pressedImage = pressedImg;
      this.visible = true;
      this.pressed = false;
   }

   @Override
   public void setPressed(boolean state) {
      this.pressed = state;
   }

   public void addCommandType(int commandType) {
      this.commandTypes.addElement(commandType);
   }

   @Override
   public boolean isVisible() {
      return this.visible;
   }

   @Override
   public boolean isPressed() {
      return this.pressed;
   }

   @Override
   public Rectangle getPaintable() {
      return this.paintable;
   }

   @Override
   public void setVisible(boolean state) {
      this.visible = state;
   }
}
