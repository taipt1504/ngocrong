package org.microemu.device.j2se;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public class J2SESystemFont implements J2SEFont {
   public static final Graphics2D graphics = (Graphics2D)new BufferedImage(1, 1, 2).getGraphics();
   public String name;
   public String style;
   public int size;
   public boolean antialiasing;
   public boolean initialized;
   public FontMetrics fontMetrics;

   @Override
   public int getBaselinePosition() {
      this.checkInitialized();
      return this.fontMetrics.getAscent();
   }

   @Override
   public Font getFont() {
      this.checkInitialized();
      return this.fontMetrics.getFont();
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

         graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON); // as J2SEDisplayGraphics draws
         Font font = BundledFont.get(this.name, b0, this.size);
         this.fontMetrics = graphics.getFontMetrics(font != null ? font : BundledFont.system(this.name, b0, this.size));
         this.initialized = true;
      }
   }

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

   public J2SESystemFont(String fontName, String fontStyle, int fontSize, boolean antialiased) {
      this.name = fontName;
      this.style = fontStyle.toLowerCase();
      this.size = fontSize;
      this.antialiasing = antialiased;
      this.initialized = false;
   }

   @Override
   public int stringWidth(String str) {
      this.checkInitialized();
      return this.fontMetrics.stringWidth(str);
   }
}
