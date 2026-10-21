package org.microemu;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import org.microemu.device.ui.DisplayableUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/DisplayAccess.class */
public interface DisplayAccess {
    void sizeChanged();

    void setCurrent(Displayable displayable);

    void keyPressed(int i);

    void paint(Graphics graphics);

    void serviceRepaints();

    void keyRepeated(int i);

    void clean();

    DisplayableUI getCurrentUI();

    void pointerReleased(int i, int i2);

    void keyReleased(int i);

    void pointerDragged(int i, int i2);

    boolean isFullScreenMode();

    Displayable getCurrent();

    void repaint();

    void commandAction(Command command, Displayable displayable) throws Throwable;

    Display getDisplay();

    void pointerPressed(int i, int i2);
}
