package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

import nro.GameCanvas;
import nro.gfx.mGraphics;

/**
 * HUD pieces painted from GameCanvas.paint (docs/design/client-ui.md 3.2). Phase 1: the FPS counter, moved out of
 * (0, 0), where it covered the character frame and its touch area, to the bottom right above the touch bar, and
 * painted only in the diagnostic mode (uidebug). Off, it costs one boolean read a frame.
 */
public final class Hud {
   private static int shownFps = -1;
   private static String fpsText = "";

   private Hud() {
   }

   /** GameCanvas.paint, in place of the stock FPS block. */
   public static void paintDebug(mGraphics g) {
      if (!UiFlags.debug) {
         return;
      }

      Graphics mg = g.cachedTextures;
      mg.translate(-mg.getTranslateX(), -mg.getTranslateY());
      mg.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      renderDebug(mg, GameCanvas.fps, GameCanvas.w, GameCanvas.h, GameCanvas.lowGraphic);
   }

   /** The diagnostic line for a screen of w x h; the text is built again only when the number changes. */
   public static void renderDebug(Graphics g, int fps, int w, int h, boolean low) {
      if (fps != shownFps) {
         shownFps = fps;
         fpsText = fps + " fps";
      }

      int tw = UiText.width(fpsText, UiText.SMALL) + 2 * UiTheme.SP2;
      int th = UiText.height(UiText.SMALL) + UiTheme.SP1;
      int[] r = UiLayout.debugLine(w, h, tw, th);
      UiTheme.fillSurface(g, r[0], r[1], r[2], r[3]);
      int color = fps < 20 ? UiTheme.DANGER : fps < 40 ? UiTheme.WARN : UiTheme.OK;
      UiText.draw(g, fpsText, r[0] + UiTheme.SP2, r[1] + 1, Graphics.TOP | Graphics.LEFT, UiText.SMALL, color, low ? -1 : UiTheme.SHADOW);
   }
}
