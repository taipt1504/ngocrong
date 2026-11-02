package nro.hook.ui;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * Minimap and zone line (docs/design/client-ui.md 3.2.3): the map's solid tiles scaled down once per map into an
 * ARGB image (kept until the tiles change), then per frame the waypoints, mobs, chars, bosses and us as dots. Under
 * it the map name, [id], zone and, after a zone change request of this client, "~Ns" until the 5 s gap
 * (ZoneKeeper) ends: an estimate shown for information, it blocks and sends nothing. No zone head count: that needs
 * openUIZone (R2).
 */
public final class HudMinimap {
   static final int MOB = 0xE07050;
   static final int CHAR = 0x6FB7FF;
   static final int GATE = 0xFFC83D;
   static final int ME = 0xFFFFFF;
   private static Image image;
   private static int imageVersion = -1;
   private static int imageBoxW;
   private static int imageBoxH;
   /** the image's size and offset in the box */
   private static int iw;
   private static int ih;

   private HudMinimap() {
   }

   /** The image of the solid tiles fitted into a box of bw x bh, keeping the map's aspect; null when there is no map. */
   static Image tilesImage(int bw, int bh) {
      if (image != null && imageVersion == HudData.tilesVersion && imageBoxW == bw && imageBoxH == bh) {
         return image;
      }

      imageVersion = HudData.tilesVersion;
      imageBoxW = bw;
      imageBoxH = bh;
      image = null;
      int[] t = HudData.tiles;
      int tw = HudData.tilesW;
      int th = HudData.tilesH;
      if (t == null || tw <= 0 || th <= 0 || t.length < tw * th || bw <= 0 || bh <= 0) {
         iw = bw;
         ih = bh;
         return null;
      }

      int[] size = fit(tw, th, bw, bh);
      iw = size[0];
      ih = size[1];
      int[] px = new int[iw * ih];
      for (int y = 0; y < ih; y++) {
         int ty = y * th / ih;
         for (int x = 0; x < iw; x++) {
            px[y * iw + x] = t[ty * tw + x * tw / iw] != 0 ? UiTheme.GROUND_ARGB : 0;
         }
      }

      image = Image.createRGBImage(px, iw, ih, true);
      return image;
   }

   /** The largest w x h of the aspect tw : th within bw x bh, at least 1 x 1. */
   static int[] fit(int tw, int th, int bw, int bh) {
      int w = bw;
      int h = (int)((long)th * bw / tw);
      if (h > bh) {
         h = bh;
         w = (int)((long)tw * bh / th);
      }

      return new int[] {Math.max(1, w), Math.max(1, h)};
   }

   public static void render(Graphics g, int[] r, boolean low) {
      UiTheme.fillSurface(g, r[0], r[1], r[2], r[3]);
      Image img = tilesImage(r[2] - 2, r[3] - 2);
      int ox = r[0] + 1 + (r[2] - 2 - iw) / 2;
      int oy = r[1] + 1 + (r[3] - 2 - ih) / 2;
      if (img != null) {
         g.drawImage(img, ox, oy, Graphics.TOP | Graphics.LEFT);
      }

      int pw = HudData.mapPxW;
      int ph = HudData.mapPxH;
      if (pw > 0 && ph > 0) {
         g.setClip(r[0], r[1], r[2], r[3]);
         for (int pass = 0; pass < 2; pass++) { // bosses and us over the rest
            for (int i = 0; i < HudData.dots; i++) {
               int k = HudData.dotKind[i];
               boolean top = k == HudData.DOT_BOSS || k == HudData.DOT_ME;
               if (top != (pass == 1)) {
                  continue;
               }

               int x = ox + (int)((long)HudData.dotX[i] * iw / pw);
               int y = oy + (int)((long)HudData.dotY[i] * ih / ph);
               dot(g, k, x, y);
            }
         }
      }

      g.setColor(UiTheme.BORDER);
      g.setClip(0, 0, 4096, 4096);
      g.drawRect(r[0], r[1], r[2] - 1, r[3] - 1);
   }

   private static void dot(Graphics g, int kind, int x, int y) {
      switch (kind) {
         case HudData.DOT_GATE:
            g.setColor(GATE);
            g.fillRect(x - 1, y - 3, 2, 4);
            break;
         case HudData.DOT_BOSS:
            g.setColor(UiTheme.BOSS);
            g.fillRect(x - 2, y - 2, 4, 4);
            break;
         case HudData.DOT_ME:
            g.setColor(UiTheme.SHADOW);
            g.fillRect(x - 2, y - 2, 5, 5);
            g.setColor(ME);
            g.fillRect(x - 1, y - 1, 3, 3);
            break;
         case HudData.DOT_CHAR:
            g.setColor(CHAR);
            g.fillRect(x - 1, y - 1, 2, 2);
            break;
         default:
            g.setColor(MOB);
            g.fillRect(x - 1, y - 1, 2, 2);
      }
   }

   /** The zone line, right-aligned at the zone rectangle's right edge, as wide as its text (at most the rectangle). */
   public static void renderZone(Graphics g, int[] r, int lh, boolean low) {
      HudData.texts();
      String s = HudData.zoneText;
      int tw = Math.min(r[2], UiText.width(s, UiText.SMALL) + 2 * UiTheme.SP2);
      tw = Math.min(r[2], (tw + UiTheme.SP3 - 1) / UiTheme.SP3 * UiTheme.SP3);
      int x = r[0] + r[2] - tw;
      UiTheme.fillSurface(g, x, r[1], tw, r[3]);
      g.setClip(x, r[1], tw, r[3]);
      UiText.draw(g, s, x + tw - UiTheme.SP2, r[1] + 1, Graphics.TOP | Graphics.RIGHT, UiText.SMALL,
         HudData.zoneWaitMs > 0L ? UiTheme.WARN : UiTheme.TEXT, -1);
      g.setClip(0, 0, 4096, 4096);
   }
}
