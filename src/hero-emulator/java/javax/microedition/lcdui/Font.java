package javax.microedition.lcdui;

import java.util.Hashtable;
import org.microemu.device.DeviceFactory;

public final class Font {
   public static final int SIZE_SMALL = 8;
   public static final int FONT_STATIC_TEXT = 0;
   public static final int SIZE_LARGE = 16;
   public static final int STYLE_UNDERLINED = 4;
   public static final int FACE_SYSTEM = 0;
   public static final int STYLE_PLAIN = 0;
   public static final int STYLE_BOLD = 1;
   public static final int FONT_INPUT_TEXT = 1;
   public static final int STYLE_ITALIC = 2;
   public static final int SIZE_MEDIUM = 0;
   public static final int FACE_MONOSPACE = 32;
   public static final int FACE_PROPORTIONAL = 64;
   public static final Font DEFAULT_FONT = new Font(0, 0, 0);
   public static Font[] fontsBySpecifier = new Font[]{DEFAULT_FONT, DEFAULT_FONT};
   public static Hashtable fonts = new Hashtable();
   public int baselinePosition = -1;
   public int height = -1;
   public int face;
   public int style;
   public int size;

   public final int substringWidth(String str, int offset, int len) {
      return this.stringWidth(str.substring(offset, offset + len));
   }

   public final int getHeight() {
      if (this.height == -1) {
         this.height = DeviceFactory.getDevice().getFontManager().getHeight(this);
      }

      return this.height;
   }

   @Override
   public final int hashCode() {
      return this.style + this.size + this.face;
   }

   public final int charsWidth(char[] ch, int offset, int length) {
      return DeviceFactory.getDevice().getFontManager().charsWidth(this, ch, offset, length);
   }

   public final boolean isItalic() {
      return (this.style & 2) != 0;
   }

   public Font(int fontFace, int fontStyle, int fontSize) {
      if (fontFace != 0 && fontFace != 32 && fontFace != 64) {
         throw new IllegalArgumentException();
      }

      if (!this.isPlain() && !this.isBold() && !this.isItalic() && !this.isUnderlined()) {
         throw new IllegalArgumentException();
      }

      if (fontSize != 8 && fontSize != 0 && fontSize != 16) {
         throw new IllegalArgumentException();
      }

      this.face = fontFace;
      this.style = fontStyle;
      this.size = fontSize;
   }

   public final int getStyle() {
      return this.style;
   }

   public final boolean isBold() {
      return (this.style & 1) != 0;
   }

   public final int getBaselinePosition() {
      if (this.baselinePosition == -1) {
         this.baselinePosition = DeviceFactory.getDevice().getFontManager().getBaselinePosition(this);
      }

      return this.baselinePosition;
   }

   public static Font getDefaultFont() {
      return DEFAULT_FONT;
   }

   public final boolean isPlain() {
      return this.style == 0;
   }

   public final int getSize() {
      return this.size;
   }

   public final boolean isUnderlined() {
      return (this.style & 4) != 0;
   }

   public static Font getFont(int specifier) {
      if (specifier != 1 && specifier != 0) {
         throw new IllegalArgumentException("Bad specifier");
      } else {
         return fontsBySpecifier[specifier];
      }
   }

   public final int stringWidth(String str) {
      return DeviceFactory.getDevice().getFontManager().stringWidth(this, str);
   }

   public final int charWidth(char ch) {
      return DeviceFactory.getDevice().getFontManager().charWidth(this, ch);
   }

   public static Font getFont(int fontFace, int fontStyle, int fontSize) {
      Integer integer = new Integer(fontStyle + fontSize + fontFace);
      Font font;
      if ((font = (Font)fonts.get(integer)) == null) {
         font = new Font(fontFace, fontStyle, fontSize);
         fonts.put(integer, font);
      }

      return font;
   }

   public final int getFace() {
      return this.face;
   }
}
