package org.microemu.device.j2se;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import org.microemu.log.Logger;

public class J2SETrueTypeFont implements J2SEFont {
   public static final Graphics2D graphics = (Graphics2D)new BufferedImage(1, 1, 2).getGraphics();
   public URL url;
   public String style;
   public int size;
   public boolean antialiasing;
   public boolean initialized;
   public FontMetrics fontMetrics;

   @Override
   public int charsWidth(char[] ch, int offset, int length) {
      this.checkInitialized();
      return this.fontMetrics.charsWidth(ch, offset, length);
   }

   @Override
   public int getHeight() {
      this.checkInitialized();
      return this.fontMetrics.getHeight();
   }

   public J2SETrueTypeFont(URL fontUrl, String fontStyle, int fontSize, boolean antialias) {
      this.url = fontUrl;
      this.style = fontStyle.toLowerCase();
      this.size = fontSize;
      this.antialiasing = antialias;
      this.initialized = false;
   }

   @Override
   public int stringWidth(String str) {
      this.checkInitialized();
      return this.fontMetrics.stringWidth(str);
   }

   public synchronized void checkInitialized() {
      if (!this.initialized) {
         byte b0 = 0;
         if (this.style.indexOf("plain") != -1) {
            b0 = 0;
         }

         if (this.style.indexOf("bold") != -1) {
            b0 = 1;
         }

         if (this.style.indexOf("italic") != -1) {
            b0 |= 2;
         }

         this.style.indexOf("underlined");
         if (this.antialiasing) {
            graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         } else {
            graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
         }

         try {
            Font font = Font.createFont(0, this.url.openStream());
            this.fontMetrics = graphics.getFontMetrics(font.deriveFont(b0, this.size));
            this.initialized = true;
            return;
         } catch (FontFormatException fontformatexception) {
            Logger.error(fontformatexception);
            return;
         } catch (IOException ioexception) {
            Logger.error(ioexception);
         }
      }
   }

   @Override
   public Font getFont() {
      this.checkInitialized();
      return this.fontMetrics.getFont();
   }

   @Override
   public int getBaselinePosition() {
      this.checkInitialized();
      return this.fontMetrics.getAscent();
   }

   @Override
   public void setAntialiasing(boolean enabled) {
      if (this.antialiasing != enabled) {
         this.antialiasing = enabled;
         this.initialized = false;
      }
   }

   @Override
   public int charWidth(char ch) {
      this.checkInitialized();
      return this.fontMetrics.charWidth(ch);
   }
}
