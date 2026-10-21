package emu;

import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.GameCanvasKeyAccess;

public final class GameCanvasKeyAccessImpl implements GameCanvasKeyAccess {
   public final GameCanvas gameCanvas;

   public GameCanvasKeyAccessImpl(GameCanvas canvas, byte syntheticMarker) {
      this(canvas);
   }

   @Override
   public final void recordKeyReleased(GameCanvas canvas, int gameCode) {
      int i = 1 << gameCode;
      GameCanvas.access$272(this.gameCanvas, ~i);
   }

   @Override
   public final boolean suppressedKeyEvents(GameCanvas canvas) {
      return GameCanvas.access$000(canvas);
   }

   @Override
   public final void setActualKeyState(GameCanvas canvas, int keyState) {
      GameCanvas.access$202(this.gameCanvas, keyState);
   }

   public GameCanvasKeyAccessImpl(GameCanvas canvas) {
      this.gameCanvas = canvas;
   }

   @Override
   public final void initBuffer() {
      this.gameCanvas.offscreenBuffer = Image.createImage(this.gameCanvas.getWidth(), this.gameCanvas.getHeight());
   }

   @Override
   public final void recordKeyPressed(GameCanvas canvas, int gameCode) {
      int i = 1 << gameCode;
      GameCanvas.access$176(this.gameCanvas, i);
      GameCanvas.access$276(this.gameCanvas, i);
   }
}
