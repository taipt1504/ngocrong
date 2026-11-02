package nro.hook.ui;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * Colour tokens and the spacing scale of the new UI (docs/design/client-ui.md 3.4.1, 3.1.4). No colour codes at the
 * call sites. MIDP fillRect has no alpha, so a translucent background is an ARGB image of the block's size, made
 * once per colour and size and kept in a small table looked up without allocating (the HUD fills several blocks a
 * frame).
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
   public static final int HP = 0xE5484D;
   public static final int HP_BG = 0x5A1E22;
   public static final int KI = 0x3E8EF7;
   public static final int KI_BG = 0x1C3460;
   public static final int EXP = 0xF2D04B;
   /** the delayed part of a bar (stock dHP / dMP), lighter than its background */
   public static final int LAG = 0xB0A080;
   /** minimap: solid tiles, at 80 % */
   public static final int GROUND_ARGB = 0xCC6E6450;
   /** a skill slot without the KI to use it: black at 50 % */
   public static final int DIM_ARGB = 0x80000000;

   /** Spacing scale in logical units: 2, 4, 8, 12, 16. */
   public static final int SP1 = 2;
   public static final int SP2 = 4;
   public static final int SP3 = 8;
   public static final int SP4 = 12;
   public static final int SP5 = 16;

   /** colour, width, height and image of each block made so far; replaced in turn when full */
   private static final int CACHE = 24;
   private static final int[] cacheArgb = new int[CACHE];
   private static final int[] cacheW = new int[CACHE];
   private static final int[] cacheH = new int[CACHE];
   private static final Image[] cacheImg = new Image[CACHE];
   private static int cacheNext;

   private UiTheme() {
   }

   /** Fills (x, y, w, h) with the surface colour at 80 %. */
   public static void fillSurface(Graphics g, int x, int y, int w, int h) {
      fill(g, SURFACE_ARGB, x, y, w, h);
   }

   /** Fills (x, y, w, h) with an ARGB colour; one image per colour and size, made once. */
   public static void fill(Graphics g, int argb, int x, int y, int w, int h) {
      if (w <= 0 || h <= 0) {
         return;
      }

      Image img = null;
      for (int i = 0; i < CACHE; i++) {
         if (cacheImg[i] != null && cacheW[i] == w && cacheH[i] == h && cacheArgb[i] == argb) {
            img = cacheImg[i];
            break;
         }
      }

      if (img == null) {
         int[] px = new int[w * h];
         for (int i = 0; i < px.length; i++) {
            px[i] = argb;
         }

         img = Image.createRGBImage(px, w, h, true);
         int at = cacheNext;
         cacheNext = (cacheNext + 1) % CACHE;
         cacheArgb[at] = argb;
         cacheW[at] = w;
         cacheH[at] = h;
         cacheImg[at] = img;
      }

      g.drawImage(img, x, y, Graphics.TOP | Graphics.LEFT);
   }
}
