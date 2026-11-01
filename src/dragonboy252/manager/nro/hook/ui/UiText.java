package nro.hook.ui;

import java.util.Hashtable;

import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/**
 * Text of the new UI only (docs/design/client-ui.md 3.1.3): the vector path, MIDP Font and drawString, which the
 * emulator draws with an AWT font under its render scale, so it stays sharp at every scale. Three semantic sizes, no
 * pixel sizes at the call sites. The stock bitmap mFont calls are not touched.
 * The game cannot see the emulator's render scale, so this path is used at every scale (the doc's bitmap path at
 * scale 1 needs a channel from the emulator; deferred).
 */
public final class UiText {
   public static final int SMALL = 0;
   public static final int BODY = 1;
   public static final int TITLE = 2;
   private static final int CACHE_MAX = 256;
   private static final Font[] fonts = new Font[3];
   /** per size: text -> Integer width; cleared when full (labels repeat, so it rarely fills) */
   private static final Hashtable[] widths = {new Hashtable(), new Hashtable(), new Hashtable()};

   private UiText() {
   }

   public static Font font(int size) {
      Font f = fonts[size];
      if (f == null) {
         int midp = size == SMALL ? Font.SIZE_SMALL : size == BODY ? Font.SIZE_MEDIUM : Font.SIZE_LARGE;
         f = Font.getFont(Font.FACE_PROPORTIONAL, size == TITLE ? Font.STYLE_BOLD : Font.STYLE_PLAIN, midp);
         fonts[size] = f;
      }

      return f;
   }

   public static int height(int size) {
      return font(size).getHeight();
   }

   public static int width(String s, int size) {
      Hashtable t = widths[size];
      Integer w = (Integer)t.get(s);
      if (w == null) {
         if (t.size() >= CACHE_MAX) {
            t.clear();
         }

         w = new Integer(font(size).stringWidth(s));
         t.put(s, w);
      }

      return w.intValue();
   }

   /** Draws s at (x, y) with a MIDP anchor; a 1 px shadow first when shadow >= 0. The Graphics font is put back. */
   public static void draw(Graphics g, String s, int x, int y, int anchor, int size, int color, int shadow) {
      Font old = g.getFont();
      g.setFont(font(size));
      if (shadow >= 0) {
         g.setColor(shadow);
         g.drawString(s, x + 1, y + 1, anchor);
      }

      g.setColor(color);
      g.drawString(s, x, y, anchor);
      g.setFont(old);
   }
}
