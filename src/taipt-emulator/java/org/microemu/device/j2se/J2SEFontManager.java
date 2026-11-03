package org.microemu.device.j2se;

import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.lcdui.Font;
import org.microemu.device.impl.FontManagerImpl;

public class J2SEFontManager implements FontManagerImpl {
   public static String FACE_SYSTEM_NAME = "SansSerif";
   public static String FACE_MONOSPACE_NAME = "Monospaced";
   public static String FACE_PROPORTIONAL_NAME = BundledFont.NAME;
   public static int SIZE_SMALL = 9;
   public static int SIZE_MEDIUM = 11;
   public static int SIZE_LARGE = 13;
   public Hashtable fonts = new Hashtable();
   public boolean antialiasing;

   @Override
   public int getHeight(Font f) {
      return this.getFont(f).getHeight();
   }

   @Override
   public org.microemu.device.impl.Font createSystemFont(String defName, String defStyle, int defSize, boolean antialias) {
      return new J2SESystemFont(defName, defStyle, defSize, antialias);
   }

   public boolean getAntialiasing() {
      return this.antialiasing;
   }

   @Override
   public void setFont(String face, String style, String size, org.microemu.device.impl.Font font) {
      byte b0 = 0;
      if (face.equalsIgnoreCase("system")) {
         b0 = 0;
      } else if (face.equalsIgnoreCase("monospace")) {
         b0 = 32;
      } else if (face.equalsIgnoreCase("proportional")) {
         b0 = 64;
      }

      if ((face = style.toLowerCase()).indexOf("plain") != -1) {
         b0 = b0;
      }

      if (face.indexOf("bold") != -1) {
         b0 |= 1;
      }

      if (face.indexOf("italic") != -1) {
         b0 |= 2;
      }

      if (face.indexOf("underlined") != -1) {
         b0 |= 4;
      }

      if (size.equalsIgnoreCase("small")) {
         b0 |= 8;
      } else if (size.equalsIgnoreCase("medium")) {
         b0 = b0;
      } else if (size.equalsIgnoreCase("large")) {
         b0 |= 16;
      }

      this.fonts.put(Integer.valueOf(b0), font);
   }

   public final org.microemu.device.impl.Font getFont(Font meFont) {
      int i = 0 | meFont.getFace() | meFont.getStyle() | meFont.getSize();
      org.microemu.device.impl.Font font;
      if ((font = (org.microemu.device.impl.Font)this.fonts.get(i)) == null) {
         String s = null;
         if (meFont.getFace() == 0) {
            s = FACE_SYSTEM_NAME;
         } else if (meFont.getFace() == 32) {
            s = FACE_MONOSPACE_NAME;
         } else if (meFont.getFace() == 64) {
            s = FACE_PROPORTIONAL_NAME;
         }

         String s1 = ",";
         meFont.getStyle();
         if ((meFont.getStyle() & 1) != 0) {
            s1 = s1 + "bold,";
         }

         if ((meFont.getStyle() & 2) != 0) {
            s1 = s1 + "italic,";
         }

         if ((meFont.getStyle() & 2) != 0) {
            s1 = s1 + "underlined,";
         }

         s1 = s1.substring(0, s1.length() - 1);
         int j = 0;
         if (meFont.getSize() == 8) {
            j = SIZE_SMALL;
         } else if (meFont.getSize() == 0) {
            j = SIZE_MEDIUM;
         } else if (meFont.getSize() == 16) {
            j = SIZE_LARGE;
         }

         font = new J2SESystemFont(s, s1, j, this.antialiasing);
         this.fonts.put(i, font);
      }

      return font;
   }

   @Override
   public int charWidth(Font f, char ch) {
      return this.getFont(f).charWidth(ch);
   }

   @Override
   public org.microemu.device.impl.Font createTrueTypeFont(URL defUrl, String defStyle, int defSize, boolean antialias) {
      return new J2SETrueTypeFont(defUrl, defStyle, defSize, antialias);
   }

   @Override
   public int charsWidth(Font f, char[] ch, int offset, int length) {
      return this.getFont(f).charsWidth(ch, offset, length);
   }

   @Override
   public int stringWidth(Font f, String str) {
      return this.getFont(f).stringWidth(str);
   }

   @Override
   public void setAntialiasing(boolean antialias) {
      this.antialiasing = antialias;
      Enumeration enumeration = this.fonts.elements();

      while (enumeration.hasMoreElements()) {
         ((J2SEFont)enumeration.nextElement()).setAntialiasing(antialias);
      }
   }

   @Override
   public int getBaselinePosition(Font f) {
      return this.getFont(f).getBaselinePosition();
   }

   @Override
   public void init() {
      this.fonts.clear();
   }
}
