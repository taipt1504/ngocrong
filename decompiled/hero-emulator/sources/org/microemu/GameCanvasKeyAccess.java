package org.microemu;

import javax.microedition.lcdui.game.GameCanvas;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/GameCanvasKeyAccess.class */
public interface GameCanvasKeyAccess {
    boolean suppressedKeyEvents(GameCanvas gameCanvas);

    void initBuffer();

    void recordKeyPressed(GameCanvas gameCanvas, int i);

    void setActualKeyState(GameCanvas gameCanvas, int i);

    void recordKeyReleased(GameCanvas gameCanvas, int i);
}
