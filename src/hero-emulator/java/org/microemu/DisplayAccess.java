package org.microemu;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import org.microemu.device.ui.DisplayableUI;

public interface DisplayAccess {
   void sizeChanged();

   void setCurrent(Displayable d);

   void keyPressed(int keyCode);

   void paint(Graphics g);

   void serviceRepaints();

   void keyRepeated(int keyCode);

   void clean();

   DisplayableUI getCurrentUI();

   void pointerReleased(int x, int y);

   void keyReleased(int keyCode);

   void pointerDragged(int x, int y);

   boolean isFullScreenMode();

   Displayable getCurrent();

   void repaint();

   void commandAction(Command c, Displayable d) throws Throwable;

   Display getDisplay();

   void pointerPressed(int x, int y);
}
