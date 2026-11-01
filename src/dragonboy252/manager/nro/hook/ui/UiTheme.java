package nro.hook.ui;

import java.util.Hashtable;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * Colour tokens and the spacing scale of the new UI (docs/design/client-ui.md 3.4.1, 3.1.4). No colour codes at the
 * call sites. MIDP fillRect has no alpha, so a translucent background is an ARGB image of the block's size, made
 * once per size.
 */
public final class UiTheme {
   public static final int SURFACE = 0x1B1F2A;
   /** surface at 80 % */
   public static final int SURFACE_ARGB = 0xCC1B1F2A;
   public static final int BORDER = 0xC9A44C;
   public static final int TEXT = 0xF5F1E6;
   public static final int TEXT_DIM = 0xA8A190;
   public static final int ACCENT = 0xFFC83D;
   public static final int OK = 0x46A758;
   public static final int WARN = 0xF5A524;
   public static final int DANGER = 0xE5484D;
   public static final int BOSS = 0xB65CFF;
   public static final int SHADOW = 0x000000;

   /** Spacing scale in logical units: 2, 4, 8, 12, 16. */
   public static final int SP1 = 2;
   public static final int SP2 = 4;
   public static final int SP3 = 8;
   public static final int SP4 = 12;
   public static final int SP5 = 16;

   /** (w << 16 | h) -> the surface image of that size; a few sizes live at once (the status block, the FPS line) */
   private static final Hashtable surfaces = new Hashtable();
   private static final int SURFACES_MAX = 8;

   private UiTheme() {
   }

   /** Fills (x, y, w, h) with the surface colour at 80 %; one image per size, made once. */
   public static void fillSurface(Graphics g, int x, int y, int w, int h) {
      if (w <= 0 || h <= 0) {
         return;
      }

      Integer key = new Integer(w << 16 | h);
      Image img = (Image)surfaces.get(key);
      if (img == null) {
         if (surfaces.size() >= SURFACES_MAX) {
            surfaces.clear();
         }

         int[] px = new int[w * h];
         for (int i = 0; i < px.length; i++) {
            px[i] = SURFACE_ARGB;
         }

         img = Image.createRGBImage(px, w, h, true);
         surfaces.put(key, img);
      }

      g.drawImage(img, x, y, Graphics.TOP | Graphics.LEFT);
   }
}
