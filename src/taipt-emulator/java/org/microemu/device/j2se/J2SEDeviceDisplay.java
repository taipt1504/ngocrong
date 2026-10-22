package org.microemu.device.j2se;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.MediaTracker;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.FilteredImageSource;
import java.awt.image.ImageObserver;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import org.microemu.DisplayAccess;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.app.util.IOUtils;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.impl.Button;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.PositionedImage;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;

public class J2SEDeviceDisplay implements DeviceDisplayImpl {
   public static final int SOFT_BAR_HEIGHT = 26;
   public EmulatorContext context;
   public PositionedImage modeAbcLowerImage;
   public PositionedImage mode123Image;
   public Color backgroundColor;
   public Rectangle displayPaintable;
   public Color foregroundColor;
   public int numAlphaLevels;
   public boolean resizable;
   public PositionedImage modeAbcUpperImage;
   public int numColors;
   public Rectangle displayRectangle;
   public boolean isColor;

   public void paintDisplayable(Graphics g, int x, int y, int width, int height) {
      DisplayAccess displayaccess = null;
      if (this.context != null && this.context.getDisplayComponent() instanceof SwingDisplayComponent) {
         displayaccess = ((SwingDisplayComponent)this.context.getDisplayComponent()).getSlotDisplayAccess();
      }

      MIDletAccess midletaccess;
      if (displayaccess == null && (midletaccess = MIDletBridge.getMIDletAccess()) != null) {
         displayaccess = midletaccess.getDisplayAccess();
      }

      Displayable displayable;
      if (displayaccess != null && (displayable = displayaccess.getCurrent()) != null) {
         g.setColor(this.foregroundColor);
         Shape shape = g.getClip();
         if (!(displayable instanceof Canvas)
            || ((Canvas)displayable).getWidth() != this.displayRectangle.width
            || ((Canvas)displayable).getHeight() != this.displayRectangle.height) {
            g.translate(this.displayPaintable.x, this.displayPaintable.y);
         }

         g.setClip(x, y, width, height);
         Font font = g.getFont();
         displayaccess.paint(new J2SEDisplayGraphics((Graphics2D)g, this.getDisplayImage()));
         g.setFont(font);
         if (!(displayable instanceof Canvas)
            || ((Canvas)displayable).getWidth() != this.displayRectangle.width
            || ((Canvas)displayable).getHeight() != this.displayRectangle.height) {
            g.translate(-this.displayPaintable.x, -this.displayPaintable.y);
         }

         g.setClip(shape);
      }
   }

   @Override
   public Image createImage(Image image, int x, int y, int width, int height, int transform) {
      if (image == null) {
         throw new NullPointerException();
      }

      if (x + width <= image.getWidth() && y + height <= image.getHeight() && width > 0 && height > 0 && x >= 0 && y >= 0) {
         int[] aint = new int[height * width];
         int[] aint1 = new int[height * width];
         if (image instanceof J2SEImmutableImage) {
            ((J2SEImmutableImage)image).getRGB(aint, 0, width, x, y, width, height);
         } else {
            ((J2SEMutableImage)image).getRGB(aint, 0, width, x, y, width, height);
         }

         int i;
         switch (transform) {
            case 0:
               y = 0;
               i = 1;
               x = 0;
               break;
            case 1:
               y = (height - 1) * width;
               i = 1;
               x = -(width << 1);
               break;
            case 2:
               y = width - 1;
               i = -1;
               x = width << 1;
               break;
            case 3:
               y = height * width - 1;
               i = -1;
               x = 0;
               break;
            case 4:
               y = 0;
               i = width;
               x = -(height * width) + 1;
               width = height;
               height = i;
               break;
            case 5:
               y = (height - 1) * width;
               i = -width;
               x = height * width + 1;
               transform = width;
               width = height;
               height = transform;
               break;
            case 6:
               y = width - 1;
               i = width;
               x = -(height * width) - 1;
               width = height;
               height = i;
               break;
            case 7:
               y = height * width - 1;
               i = -width;
               x = y;
               transform = width;
               width = height;
               height = transform;
               break;
            default:
               throw new IllegalArgumentException("Bad transform");
         }

         transform = 0;
         int j = 0;

         while (transform < height) {
            for (int k = 0; k < width; j++) {
               aint1[j] = aint[y];
               k++;
               y += i;
            }

            transform++;
            y += x;
         }

         return this.createRGBImage(aint1, width, height, true);
      } else {
         throw new IllegalArgumentException("Area out of Image");
      }
   }

   @Override
   public int getFullHeight() {
      return this.displayRectangle.height;
   }

   public Rectangle getDisplayPaintable() {
      return this.displayPaintable;
   }

   @Override
   public int numAlphaLevels() {
      return this.numAlphaLevels;
   }

   @Override
   public void setForegroundColor(org.microemu.device.impl.Color color) {
      this.foregroundColor = new Color(color.getRGB());
   }

   @Override
   public void setMode123Image(PositionedImage object) {
      this.mode123Image = object;
   }

   public org.microemu.device.impl.Color getForegroundColor() {
      return new org.microemu.device.impl.Color(this.foregroundColor.getRGB());
   }

   @Override
   public void setResizable(boolean state) {
      this.resizable = state;
   }

   @Override
   public void setNumAlphaLevels(int i) {
      this.numAlphaLevels = i;
   }

   public void paintControls(Graphics g) {
      Device device = null;
      if (this.context != null && this.context.getDisplayComponent() instanceof SwingDisplayComponent) {
         device = ((SwingDisplayComponent)this.context.getDisplayComponent()).getSlotDevice();
      }

      if (device == null) {
         device = DeviceFactory.getDevice();
      }

      if (device != null) {
         if (this.isResizable()) {
            if (this.displayRectangle != null && this.displayPaintable != null && this.displayRectangle.height > this.displayPaintable.height) {
               int k = this.displayPaintable.height;
               int l = this.displayRectangle.height - this.displayPaintable.height;
               int j = this.displayRectangle.width;
               this.updateSoftButtonBounds();
               g.setColor(new Color(244, 245, 248));
               g.fillRect(0, k, j, l);
               g.setColor(new Color(215, 218, 224));
               g.drawLine(0, k, j, k);
               DisplayAccess displayaccess = null;
               if (this.context != null && this.context.getDisplayComponent() instanceof SwingDisplayComponent) {
                  displayaccess = ((SwingDisplayComponent)this.context.getDisplayComponent()).getSlotDisplayAccess();
               }

               if (displayaccess == null) {
                  MIDletAccess midletaccess = MIDletBridge.getMIDletAccess();
                  if (midletaccess != null) {
                     displayaccess = midletaccess.getDisplayAccess();
                  }
               }

               if (displayaccess != null && displayaccess.getCurrent() != null) {
                  Displayable displayable = displayaccess.getCurrent();
                  boolean flag = false;
                  Enumeration enumeration1 = device.getSoftButtons().elements();

                  while (enumeration1.hasMoreElements()) {
                     SoftButton softbutton = (SoftButton)enumeration1.nextElement();
                     if (softbutton.getType() == 1 && softbutton.getCommand() != null) {
                        flag = true;
                        break;
                     }
                  }

                  if (!flag && displayable.ui != null && displayable.ui.getCommandsUI() != null && displayable.ui.getCommandsUI().size() > 0) {
                     CommandManager.getInstance().updateCommands(displayable.ui.getCommandsUI());
                  }
               }

               Enumeration enumeration2 = device.getSoftButtons().elements();

               while (enumeration2.hasMoreElements()) {
                  SoftButton softbutton1 = (SoftButton)enumeration2.nextElement();
                  if (softbutton1.getType() == 1) {
                     ((J2SESoftButton)softbutton1).paint(g);
                  }
               }
            }
         } else {
            g.setColor(this.backgroundColor);
            g.fillRect(0, 0, this.displayRectangle.width, this.displayPaintable.y);
            g.fillRect(0, this.displayPaintable.y, this.displayPaintable.x, this.displayPaintable.height);
            g.fillRect(
               this.displayPaintable.x + this.displayPaintable.width,
               this.displayPaintable.y,
               this.displayRectangle.width - this.displayPaintable.x - this.displayPaintable.width,
               this.displayPaintable.height
            );
            g.fillRect(
               0,
               this.displayPaintable.y + this.displayPaintable.height,
               this.displayRectangle.width,
               this.displayRectangle.height - this.displayPaintable.y - this.displayPaintable.height
            );
            g.setColor(this.foregroundColor);
            Enumeration enumeration = device.getSoftButtons().elements();

            while (enumeration.hasMoreElements()) {
               ((J2SESoftButton)enumeration.nextElement()).paint(g);
            }

            int i;
            if ((i = device.getInputMethod().getInputMode()) == 1) {
               g.drawImage(
                  ((J2SEImmutableImage)this.mode123Image.getImage()).getImage(),
                  this.mode123Image.getRectangle().x,
                  this.mode123Image.getRectangle().y,
                  (ImageObserver)null
               );
            } else if (i == 2) {
               g.drawImage(
                  ((J2SEImmutableImage)this.modeAbcUpperImage.getImage()).getImage(),
                  this.modeAbcUpperImage.getRectangle().x,
                  this.modeAbcUpperImage.getRectangle().y,
                  (ImageObserver)null
               );
            } else if (i == 3) {
               g.drawImage(
                  ((J2SEImmutableImage)this.modeAbcLowerImage.getImage()).getImage(),
                  this.modeAbcLowerImage.getRectangle().x,
                  this.modeAbcLowerImage.getRectangle().y,
                  (ImageObserver)null
               );
            }
         }
      }
   }

   @Override
   public Image createRGBImage(int[] rgb, int width, int height, boolean processAlpha) {
      if (rgb == null) {
         throw new NullPointerException();
      }

      if (width > 0 && height > 0) {
         BufferedImage bufferedimage = new BufferedImage(width, height, 2);
         if (!processAlpha) {
            int i;
            int[] aint = new int[i = rgb.length];

            for (int j = 0; j < i; j++) {
               aint[j] = rgb[j] | 0xFF000000;
            }

            rgb = aint;
         }

         bufferedimage.setRGB(0, 0, width, height, rgb, 0, width);
         java.awt.image.RGBImageFilter rgbimagefilter = null;
         if (this.isColor()) {
            if (this.backgroundColor.getRed() != 255
               || this.backgroundColor.getGreen() != 255
               || this.backgroundColor.getBlue() != 255
               || this.foregroundColor.getRed() != 0
               || this.foregroundColor.getGreen() != 0
               || this.foregroundColor.getBlue() != 0) {
               rgbimagefilter = new RGBImageFilter();
            }
         } else if (this.numColors() == 2) {
            rgbimagefilter = new BWImageFilter();
         } else {
            rgbimagefilter = new GrayImageFilter();
         }

         if (rgbimagefilter != null) {
            FilteredImageSource filteredimagesource = new FilteredImageSource(bufferedimage.getSource(), rgbimagefilter);
            return new J2SEImmutableImage(Toolkit.getDefaultToolkit().createImage(filteredimagesource));
         } else {
            return new J2SEImmutableImage(bufferedimage);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public org.microemu.device.impl.Color getBackgroundColor() {
      return new org.microemu.device.impl.Color(this.backgroundColor.getRGB());
   }

   @Override
   public int getFullWidth() {
      return this.displayRectangle.width;
   }

   @Override
   public MutableImage getDisplayImage() {
      return this.context.getDisplayComponent().getDisplayImage();
   }

   public void updateSoftButtonBounds() {
      if (this.displayRectangle != null) {
         int i = this.displayRectangle.width;
         int j = this.displayRectangle.height;
         int k = this.displayPaintable != null && j > this.displayPaintable.height ? j - this.displayPaintable.height : 26;
         int l = j - k;
         int i1 = i / 2;
         Device device = null;
         if (this.context != null && this.context.getDisplayComponent() instanceof SwingDisplayComponent) {
            device = ((SwingDisplayComponent)this.context.getDisplayComponent()).getSlotDevice();
         }

         if (device == null) {
            device = DeviceFactory.getDevice();
         }

         if (device != null && device.getSoftButtons() != null) {
            Enumeration enumeration = device.getSoftButtons().elements();

            while (enumeration.hasMoreElements()) {
               SoftButton softbutton = (SoftButton)enumeration.nextElement();
               if (softbutton.getType() == 1) {
                  if ("SOFT1".equalsIgnoreCase(softbutton.getName())) {
                     softbutton.setPaintable(new Rectangle(0, l, i1, k));
                  } else if ("SOFT2".equalsIgnoreCase(softbutton.getName())) {
                     softbutton.setPaintable(new Rectangle(i1, l, i - i1, k));
                  }
               }
            }
         }
      }
   }

   @Override
   public void repaint(int x, int y, int width, int height) {
      this.context.getDisplayComponent().repaintRequest(x, y, width, height);
   }

   @Override
   public Image createImage(InputStream is) throws IOException {
      if (is == null) {
         throw new IOException();
      } else {
         return this.getImage(is);
      }
   }

   @Override
   public void setNumColors(int i) {
      this.numColors = i;
   }

   @Override
   public int getHeight() {
      return this.displayPaintable.height;
   }

   @Override
   public int getWidth() {
      return this.displayPaintable.width;
   }

   @Override
   public void setModeAbcUpperImage(PositionedImage object) {
      this.modeAbcUpperImage = object;
   }

   @Override
   public SoftButton createSoftButton(
      int skinVersion,
      String name,
      org.microemu.device.impl.Shape shape,
      int keyCode,
      String keyboardKeys,
      Rectangle paintable,
      String alignmentName,
      Vector commands,
      javax.microedition.lcdui.Font font
   ) {
      return new J2SESoftButton(skinVersion, name, shape, keyCode, keyboardKeys, paintable, alignmentName, commands, font);
   }

   @Override
   public void setBackgroundColor(org.microemu.device.impl.Color color) {
      this.backgroundColor = new Color(color.getRGB());
   }

   @Override
   public Image createImage(int width, int height) {
      if (width > 0 && height > 0) {
         return new J2SEMutableImage(width, height);
      } else {
         throw new IllegalArgumentException();
      }
   }

   @Override
   public void setDisplayRectangle(Rectangle rectangle) {
      this.displayRectangle = rectangle;
      if (this.isResizable() && rectangle != null) {
         int i = rectangle.height > 76 ? rectangle.height - 26 : rectangle.height;
         this.displayPaintable = new Rectangle(0, 0, rectangle.width, i);
         this.updateSoftButtonBounds();
      }
   }

   @Override
   public Image createImage(byte[] imageData, int imageOffset, int imageLength) throws IOException {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(imageData, imageOffset, imageLength);
      return this.getImage(bytearrayinputstream);
   }

   @Override
   public void setIsColor(boolean b) {
      this.isColor = b;
   }

   @Override
   public boolean isFullScreenMode() {
      if (this.context != null && this.context.getDisplayComponent() instanceof SwingDisplayComponent) {
         DisplayAccess displayaccess = ((SwingDisplayComponent)this.context.getDisplayComponent()).getSlotDisplayAccess();
         if (displayaccess != null) {
            return displayaccess.isFullScreenMode();
         }
      }

      MIDletAccess midletaccess;
      if ((midletaccess = MIDletBridge.getMIDletAccess()) == null) {
         return false;
      }

      DisplayAccess displayaccess1;
      return (displayaccess1 = midletaccess.getDisplayAccess()) == null ? false : displayaccess1.isFullScreenMode();
   }

   @Override
   public void setScrollDown(boolean state) {
      Enumeration enumeration = DeviceFactory.getDevice().getSoftButtons().elements();

      while (enumeration.hasMoreElements()) {
         SoftButton softbutton;
         if ((softbutton = (SoftButton)enumeration.nextElement()).getType() == 2 && softbutton.getName().equals("down")) {
            softbutton.setVisible(state);
         }
      }
   }

   @Override
   public boolean isResizable() {
      return this.resizable;
   }

   public Rectangle getDisplayRectangle() {
      return this.displayRectangle;
   }

   public Image getImage(String str) throws IOException {
      InputStream inputstream = null;
      if (this.context != null) {
         inputstream = this.context.getResourceAsStream(str);
      }

      if (inputstream == null) {
         Object object;
         if ((object = MIDletBridge.getCurrentMIDlet()) == null) {
            object = this.getClass();
         }

         inputstream = object instanceof Class ? ((Class)object).getResourceAsStream(str) : object.getClass().getResourceAsStream(str);
      }

      if (inputstream == null) {
         throw new IOException(str + " could not emu.be found.");
      }

      Image image;
      try {
         image = this.getImage(inputstream);
      } finally {
         IOUtils.closeQuietly(inputstream);
      }

      return image;
   }

   @Override
   public Image createSystemImage(URL url) throws IOException {
      java.awt.Image image = Toolkit.getDefaultToolkit().createImage(url);
      MediaTracker mediatracker;
      (mediatracker = new MediaTracker(new java.awt.Canvas())).addImage(image, 0);

      try {
         mediatracker.waitForID(0);
      } catch (InterruptedException interruptedexception) {
      }

      if (mediatracker.isErrorID(0)) {
         throw new IOException();
      } else {
         return new J2SEImmutableImage(image);
      }
   }

   public Image getImage(InputStream is) throws IOException {
      byte[] abyte = new byte[1024];
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      int i;
      while ((i = is.read(abyte)) != -1) {
         bytearrayoutputstream.write(abyte, 0, i);
      }

      java.awt.Image image = Toolkit.getDefaultToolkit().createImage(bytearrayoutputstream.toByteArray());
      java.awt.image.RGBImageFilter rgbimagefilter = null;
      if (this.isColor()) {
         if (this.backgroundColor.getRed() != 255
            || this.backgroundColor.getGreen() != 255
            || this.backgroundColor.getBlue() != 255
            || this.foregroundColor.getRed() != 0
            || this.foregroundColor.getGreen() != 0
            || this.foregroundColor.getBlue() != 0) {
            rgbimagefilter = new RGBImageFilter();
         }
      } else if (this.numColors() == 2) {
         rgbimagefilter = new BWImageFilter();
      } else {
         rgbimagefilter = new GrayImageFilter();
      }

      if (rgbimagefilter != null) {
         FilteredImageSource filteredimagesource = new FilteredImageSource(image.getSource(), rgbimagefilter);
         image = Toolkit.getDefaultToolkit().createImage(filteredimagesource);
      } else {
         image = image;
      }

      MediaTracker mediatracker;
      (mediatracker = new MediaTracker(new java.awt.Canvas())).addImage(image, 0);

      try {
         mediatracker.waitForID(0);
      } catch (InterruptedException interruptedexception) {
      }

      if (mediatracker.isErrorID(0)) {
         throw new IOException();
      } else {
         return new J2SEImmutableImage(image);
      }
   }

   @Override
   public SoftButton createSoftButton(int skinVersion, String name, Rectangle paintable, Image normalImage, Image pressedImage) {
      return new J2SESoftButton(skinVersion, name, paintable, normalImage, pressedImage);
   }

   @Override
   public void setScrollUp(boolean state) {
      Enumeration enumeration = DeviceFactory.getDevice().getSoftButtons().elements();

      while (enumeration.hasMoreElements()) {
         SoftButton softbutton;
         if ((softbutton = (SoftButton)enumeration.nextElement()).getType() == 2 && softbutton.getName().equals("up")) {
            softbutton.setVisible(state);
         }
      }
   }

   @Override
   public boolean isColor() {
      return this.isColor;
   }

   @Override
   public void setModeAbcLowerImage(PositionedImage object) {
      this.modeAbcLowerImage = object;
   }

   @Override
   public int numColors() {
      return this.numColors;
   }

   public J2SEDeviceDisplay(EmulatorContext emulatorContext) {
      this.context = emulatorContext;
   }

   @Override
   public Image createImage(String name) throws IOException {
      return this.getImage(name);
   }

   @Override
   public void setDisplayPaintable(Rectangle rectangle) {
      if (this.isResizable() && this.displayRectangle != null) {
         int i = this.displayRectangle.height > 76 ? this.displayRectangle.height - 26 : this.displayRectangle.height;
         this.displayPaintable = new Rectangle(0, 0, this.displayRectangle.width, i);
         this.updateSoftButtonBounds();
      } else {
         this.displayPaintable = rectangle;
      }
   }

   @Override
   public Image createImage(Image source) {
      return source.isMutable() ? new J2SEImmutableImage((J2SEMutableImage)source) : source;
   }

   @Override
   public Button createButton(
      int skinVersion,
      String name,
      org.microemu.device.impl.Shape shape,
      int keyCode,
      String keyboardKeys,
      String keyboardChars,
      Hashtable inputToChars,
      boolean modeChange
   ) {
      return new J2SEButton(skinVersion, name, shape, keyCode, keyboardKeys, keyboardChars, inputToChars, modeChange);
   }
}
