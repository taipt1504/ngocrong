package org.microemu.device.j2se;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Shape;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.util.HashMap;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.DisplayGraphics;
import org.microemu.device.MutableImage;

public class J2SEDisplayGraphics extends Graphics implements DisplayGraphics {
   public static HashMap colorCache = new HashMap();
   public int color = 0;
   public Font currentFont = Font.getDefaultFont();
   public java.awt.image.RGBImageFilter filter = null;
   public Graphics2D g;
   public MutableImage image;
   public Rectangle clip;

   @Override
   public void drawImage(Image img, int x, int y, int anchor) {
      int i = x;
      int j = y;
      if (anchor == 0) {
         anchor = 20;
      }

      if ((anchor & 8) != 0) {
         i = x - img.getWidth();
      } else if ((anchor & 1) != 0) {
         i = x - img.getWidth() / 2;
      }

      if ((anchor & 32) != 0) {
         j = y - img.getHeight();
      } else if ((anchor & 2) != 0) {
         j = y - img.getHeight() / 2;
      }

      if (img.isMutable()) {
         this.g.drawImage(((J2SEMutableImage)img).getImage(), i, j, (ImageObserver)null);
      } else {
         this.g.drawImage(((J2SEImmutableImage)img).getImage(), i, j, (ImageObserver)null);
      }
   }

   @Override
   public MutableImage getImage() {
      return this.image;
   }

   @Override
   public void drawRGB(int[] rgbData, int offset, int scanlength, int x, int y, int width, int height, boolean processAlpha) {
      if (rgbData == null) {
         throw new NullPointerException();
      }

      if (width != 0 && height != 0) {
         int i = rgbData.length;
         if (width < 0
            || height < 0
            || offset < 0
            || offset >= i
            || scanlength < 0 && scanlength * (height - 1) < 0
            || scanlength >= 0 && scanlength * (height - 1) + width - 1 >= i) {
            throw new ArrayIndexOutOfBoundsException();
         }

         if (this.isScaled()) {
            this.drawRGBScaled(rgbData, offset, scanlength, x, y, width, height, processAlpha);
            return;
         }

         BufferedImage bufferedimage = (BufferedImage)((J2SEMutableImage)this.image).getImage();
         if (processAlpha) {
            bufferedimage.setRGB(x, y, width, height, rgbData, offset, scanlength);
         } else {
            int[] aint = new int[width * height];

            for (int j = 0; j < height; j++) {
               for (int k = 0; k < width; k++) {
                  aint[j * width + k] = rgbData[offset + k] | 0xFF000000;
               }

               offset += scanlength;
            }

            bufferedimage.setRGB(x, y, width, height, aint, 0, width);
         }
      }
   }

   /** Drawn under the emulator's render scale (client-ui.md 4.5): pixel paths then work in logical units. */
   public boolean isScaled() {
      AffineTransform affinetransform = this.g.getTransform();
      return affinetransform.getScaleX() != 1.0 || affinetransform.getScaleY() != 1.0;
   }

   /**
    * drawRGB under a render scale: the same pixels as setRGB at (x, y) of the logical screen (no translation, no clip,
    * replacing, as the unscaled path does), each one covering a block of scale x scale real pixels.
    */
   public void drawRGBScaled(int[] rgbData, int offset, int scanlength, int x, int y, int width, int height, boolean processAlpha) {
      BufferedImage bufferedimage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
      int[] aint = new int[width * height];

      for (int j = 0; j < height; j++) {
         for (int k = 0; k < width; k++) {
            int i = rgbData[offset + k];
            aint[j * width + k] = processAlpha ? i : i | 0xFF000000;
         }

         offset += scanlength;
      }

      bufferedimage.setRGB(0, 0, width, height, aint, 0, width);
      AffineTransform affinetransform = this.g.getTransform();
      Shape shape = this.g.getClip();
      Composite composite = this.g.getComposite();
      this.g.setTransform(AffineTransform.getScaleInstance(affinetransform.getScaleX(), affinetransform.getScaleY()));
      this.g.setClip(null);
      this.g.setComposite(AlphaComposite.Src);
      this.g.drawImage(bufferedimage, x, y, (ImageObserver)null);
      this.g.setComposite(composite);
      this.g.setTransform(affinetransform);
      this.g.setClip(shape);
   }

   @Override
   public int getClipY() {
      return this.clip.y;
   }

   @Override
   public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
      this.g.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
   }

   @Override
   public void drawString(String str, int x, int y, int anchor) {
      int i = x;
      int j = y;
      if (anchor == 0) {
         anchor = 20;
      }

      if ((anchor & 16) != 0) {
         j = y + this.g.getFontMetrics().getAscent();
      } else if ((anchor & 32) != 0) {
         j = y - this.g.getFontMetrics().getDescent();
      }

      if ((anchor & 1) != 0) {
         i = x - this.g.getFontMetrics().stringWidth(str) / 2;
      } else if ((anchor & 8) != 0) {
         i = x - this.g.getFontMetrics().stringWidth(str);
      }

      this.g.drawString(str, i, j);
      if ((this.currentFont.getStyle() & 4) != 0) {
         this.g.drawLine(i, j + 1, i + this.g.getFontMetrics().stringWidth(str), j + 1);
      }
   }

   @Override
   public void translate(int x, int y) {
      super.translate(x, y);
      this.g.translate(x, y);
      Rectangle rectangle = this.clip;
      rectangle.x -= x;
      rectangle = this.clip;
      rectangle.y -= y;
   }

   @Override
   public Font getFont() {
      return this.currentFont;
   }

   @Override
   public int getClipWidth() {
      return this.clip.width;
   }

   @Override
   public void drawRect(int x, int y, int width, int height) {
      this.drawLine(x, y, x + width, y);
      this.drawLine(x + width, y, x + width, y + height);
      this.drawLine(x + width, y + height, x, y + height);
      this.drawLine(x, y + height, x, y);
   }

   public J2SEDisplayGraphics(Graphics2D graphics, MutableImage mutableImage) {
      this.g = graphics;
      this.image = mutableImage;
      this.clip = graphics.getClipBounds();
      Device device;
      J2SEFontManager j2sefontmanager;
      J2SEFont j2sefont = (J2SEFont)(j2sefontmanager = (J2SEFontManager)(device = DeviceFactory.getDevice()).getFontManager()).getFont(this.currentFont);
      this.g.setFont(j2sefont.getFont());
      // fractional advances: the bundled UI font's narrow space rounds to almost nothing at small sizes otherwise
      this.g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
      if (j2sefontmanager.getAntialiasing()) {
         this.g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      } else {
         this.g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
      }

      J2SEDeviceDisplay j2sedevicedisplay;
      if ((j2sedevicedisplay = (J2SEDeviceDisplay)device.getDeviceDisplay()).isColor()) {
         if (j2sedevicedisplay.backgroundColor.getRed() != 255
            || j2sedevicedisplay.backgroundColor.getGreen() != 255
            || j2sedevicedisplay.backgroundColor.getBlue() != 255
            || j2sedevicedisplay.foregroundColor.getRed() != 0
            || j2sedevicedisplay.foregroundColor.getGreen() != 0
            || j2sedevicedisplay.foregroundColor.getBlue() != 0) {
            this.filter = new RGBImageFilter();
            return;
         }
      } else {
         if (j2sedevicedisplay.numColors() == 2) {
            this.filter = new BWImageFilter();
            return;
         }

         this.filter = new GrayImageFilter();
      }
   }

   @Override
   public void copyArea(int x_src, int y_src, int width, int height, int x_dest, int y_dest, int anchor) {
      if (width > 0 && height > 0) {
         boolean flag = false;
         if ((anchor & 127) != anchor || (anchor & 64) != 0) {
            flag = true;
         }

         label56: {
            if ((anchor & 16) != 0) {
               if ((anchor & 34) == 0) {
                  break label56;
               }
            } else if ((anchor & 32) != 0) {
               if ((anchor & 2) == 0) {
                  y_dest -= height - 1;
                  break label56;
               }
            } else if ((anchor & 2) != 0) {
               y_dest -= height - 1 >>> 1;
               break label56;
            }

            flag = true;
         }

         label48: {
            if ((anchor & 4) != 0) {
               if ((anchor & 9) == 0) {
                  break label48;
               }
            } else if ((anchor & 8) != 0) {
               if ((anchor & 1) == 0) {
                  x_dest -= width;
                  break label48;
               }
            } else if ((anchor & 1) != 0) {
               x_dest -= width - 1 >>> 1;
               break label48;
            }

            flag = true;
         }

         if (flag) {
            throw new IllegalArgumentException("Bad Anchor");
         }

         if (this.isScaled()) {
            // in real pixels with no transform: the clip stays where it is on the device
            AffineTransform affinetransform = this.g.getTransform();
            double d0 = affinetransform.getScaleX();
            double d1 = affinetransform.getScaleY();
            Graphics2D graphics2d = (Graphics2D)this.g.create();
            graphics2d.setTransform(new AffineTransform());
            graphics2d.copyArea(
               (int)Math.round(affinetransform.getTranslateX() + x_src * d0),
               (int)Math.round(affinetransform.getTranslateY() + y_src * d1),
               (int)Math.round(width * d0),
               (int)Math.round(height * d1),
               (int)Math.round((x_dest - x_src) * d0),
               (int)Math.round((y_dest - y_src) * d1)
            );
            graphics2d.dispose();
            return;
         }

         this.g.copyArea(x_src, y_src, width, height, x_dest - x_src, y_dest - y_src);
      }
   }

   @Override
   public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
      this.g.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
   }

   @Override
   public void fillRect(int x, int y, int width, int height) {
      this.g.fillRect(x, y, width, height);
   }

   @Override
   public int getClipHeight() {
      return this.clip.height;
   }

   @Override
   public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
      int[] aint = new int[3];
      int[] aint1 = new int[3];
      aint[0] = x1;
      aint[1] = x2;
      aint[2] = x3;
      aint1[0] = y1;
      aint1[1] = y2;
      aint1[2] = y3;
      this.g.fillPolygon(aint, aint1, 3);
   }

   @Override
   public void setColor(int RGB) {
      this.color = RGB;
      Color colorx;
      if ((colorx = (Color)colorCache.get(RGB)) == null) {
         if (this.filter != null) {
            colorx = new Color(this.filter.filterRGB(0, 0, this.color));
         } else {
            colorx = new Color(RGB);
         }

         colorCache.put(RGB, colorx);
      }

      this.g.setColor(colorx);
   }

   @Override
   public void drawRegion(Image src, int x_src, int y_src, int width, int height, int transform, int x_dst, int y_dst, int anchor) {
      if (x_src + width > src.getWidth() || y_src + height > src.getHeight() || width < 0 || height < 0 || x_src < 0 || y_src < 0) {
         throw new IllegalArgumentException("Area out of Image");
      }

      if (src.isMutable() && src.getGraphics() == this) {
         throw new IllegalArgumentException("Image is source and target");
      }

      java.awt.Image imagex;
      if (src.isMutable()) {
         imagex = ((J2SEMutableImage)src).getImage();
      } else {
         imagex = ((J2SEImmutableImage)src).getImage();
      }

      AffineTransform affinetransform = new AffineTransform();
      int i = width;
      int j = height;
      switch (transform) {
         case 0:
            break;
         case 1:
            affinetransform.translate(width, 0.0);
            affinetransform.scale(-1.0, 1.0);
            affinetransform.translate(width, height);
            affinetransform.rotate(Math.PI);
            break;
         case 2:
            affinetransform.translate(width, 0.0);
            affinetransform.scale(-1.0, 1.0);
            break;
         case 3:
            affinetransform.translate(width, height);
            affinetransform.rotate(Math.PI);
            break;
         case 4:
            affinetransform.rotate(Math.PI * 3.0 / 2.0);
            affinetransform.scale(-1.0, 1.0);
            i = height;
            j = width;
            break;
         case 5:
            affinetransform.translate(height, 0.0);
            affinetransform.rotate(Math.PI / 2);
            i = height;
            j = width;
            break;
         case 6:
            affinetransform.translate(0.0, width);
            affinetransform.rotate(Math.PI * 3.0 / 2.0);
            i = height;
            j = width;
            break;
         case 7:
            affinetransform.translate(height, 0.0);
            affinetransform.rotate(Math.PI / 2);
            affinetransform.translate(width, 0.0);
            affinetransform.scale(-1.0, 1.0);
            i = height;
            j = width;
            break;
         default:
            throw new IllegalArgumentException("Bad transform");
      }

      boolean flag = false;
      if (anchor == 0) {
         anchor = 20;
      }

      if ((anchor & 127) != anchor || (anchor & 64) != 0) {
         flag = true;
      }

      label95: {
         if ((anchor & 16) != 0) {
            if ((anchor & 34) == 0) {
               break label95;
            }
         } else if ((anchor & 32) != 0) {
            if ((anchor & 2) == 0) {
               y_dst -= j - 1;
               break label95;
            }
         } else if ((anchor & 2) != 0) {
            y_dst -= j - 1 >>> 1;
            break label95;
         }

         flag = true;
      }

      label87: {
         if ((anchor & 4) != 0) {
            if ((anchor & 9) == 0) {
               break label87;
            }
         } else if ((anchor & 8) != 0) {
            if ((anchor & 1) == 0) {
               x_dst -= i - 1;
               break label87;
            }
         } else if ((anchor & 1) != 0) {
            x_dst -= i - 1 >>> 1;
            break label87;
         }

         flag = true;
      }

      if (flag) {
         throw new IllegalArgumentException("Bad Anchor");
      }

      AffineTransform affinetransform1 = this.g.getTransform();
      this.g.translate(x_dst, y_dst);
      this.g.transform(affinetransform);
      this.g.drawImage(imagex, 0, 0, width, height, x_src, y_src, x_src + width, y_src + height, (ImageObserver)null);
      this.g.setTransform(affinetransform1);
   }

   @Override
   public void setClip(int x, int y, int width, int height) {
      this.g.setClip(x, y, width, height);
      this.clip.x = x;
      this.clip.y = y;
      this.clip.width = width;
      this.clip.height = height;
   }

   public Graphics2D getGraphics() {
      return this.g;
   }

   @Override
   public void setFont(Font font) {
      this.currentFont = font;
      J2SEFont j2sefont = (J2SEFont)((J2SEFontManager)DeviceFactory.getDevice().getFontManager()).getFont(this.currentFont);
      this.g.setFont(j2sefont.getFont());
   }

   @Override
   public void clipRect(int x, int y, int width, int height) {
      this.g.clipRect(x, y, width, height);
      this.clip = this.g.getClipBounds();
   }

   @Override
   public int getColor() {
      return this.color;
   }

   @Override
   public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
      this.g.drawArc(x, y, width, height, startAngle, arcAngle);
   }

   @Override
   public void drawLine(int x1, int y1, int x2, int y2) {
      this.g.drawLine(x1, y1, x2, y2);
   }

   @Override
   public int getClipX() {
      return this.clip.x;
   }

   @Override
   public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
      this.g.fillArc(x, y, width, height, startAngle, arcAngle);
   }
}
