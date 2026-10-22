package org.microemu;

import javax.microedition.lcdui.game.GameCanvas;

public interface GameCanvasKeyAccess {
   boolean suppressedKeyEvents(GameCanvas canvas);

   void initBuffer();

   void recordKeyPressed(GameCanvas canvas, int gameCode);

   void setActualKeyState(GameCanvas canvas, int keyState);

   void recordKeyReleased(GameCanvas canvas, int gameCode);
}
