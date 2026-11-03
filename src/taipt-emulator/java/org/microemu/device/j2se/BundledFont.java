package org.microemu.device.j2se;

import java.awt.Font;
import java.io.InputStream;

/**
 * The font of the new UI's text (docs/design/client-ui.md 3.1.3, 3.4.2): Be Vietnam Pro, Regular and Bold, OFL 1.1,
 * shipped unmodified in org/microemu/fonts with its licence (OFL.txt), from github.com/google/fonts at commit
 * c13390277dfb1fcc7415d84ef7ef9cfc1e52f8c1 (ofl/bevietnampro). The device files name it for the proportional face,
 * the one UiText asks for; the stock game draws its own bitmap fonts and never sees it. Each file is read once per
 * JVM; when it cannot be read, get returns null and the caller uses the system font.
 */
public final class BundledFont {
   public static final String NAME = "Be Vietnam Pro";
   static String dir = "/org/microemu/fonts/";
   private static Font regular;
   private static Font bold;
   private static boolean regularTried;
   private static boolean boldTried;

   private BundledFont() {
   }

   /** The bundled face at an AWT style and size, or null when name is not NAME or the file cannot be read. */
   public static Font get(String name, int style, int size) {
      if (!NAME.equals(name)) {
         return null;
      }

      Font base = base((style & Font.BOLD) != 0);
      return base == null ? null : base.deriveFont(style & Font.ITALIC, (float)size); // bold is its own file, never synthetic
   }

   /** The system font standing in for name: the logical SansSerif for the bundled face, else name itself. */
   public static Font system(String name, int style, int size) {
      return new Font(NAME.equals(name) ? "SansSerif" : name, style, size);
   }

   private static synchronized Font base(boolean isBold) {
      if (isBold) {
         if (!boldTried) {
            boldTried = true;
            bold = load("BeVietnamPro-Bold.ttf");
         }

         return bold;
      }

      if (!regularTried) {
         regularTried = true;
         regular = load("BeVietnamPro-Regular.ttf");
      }

      return regular;
   }

   private static Font load(String file) {
      InputStream in = null;
      try {
         in = BundledFont.class.getResourceAsStream(dir + file);
         return in == null ? null : Font.createFont(Font.TRUETYPE_FONT, in);
      } catch (Exception e) {
         return null;
      } finally {
         if (in != null) {
            try {
               in.close();
            } catch (Exception e) {
               // nothing to do
            }
         }
      }
   }

   /** Tests: forget what was loaded, read from another resource directory. */
   static synchronized void reset(String resourceDir) {
      dir = resourceDir;
      regular = bold = null;
      regularTried = boldTried = false;
   }
}
