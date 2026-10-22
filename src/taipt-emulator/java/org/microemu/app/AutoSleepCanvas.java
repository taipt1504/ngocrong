package org.microemu.app;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import org.microemu.MIDletBridge;

public final class AutoSleepCanvas extends Canvas {
   public final Displayable previousDisplayable;

   @Override
   public final void keyPressed(int keyCode) {
      Displayable.timeClick = System.currentTimeMillis();
      Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this.previousDisplayable);
   }

   @Override
   public final void paint(Graphics g) {
      int i = this.getWidth();
      int j = this.getHeight();
      g.setColor(0);
      g.fillRect(0, 0, i, j);
      g.setColor(16777215);
      g.drawString("Ấn phím bất kì để trở lại game", i / 2, j / 2, 65);
   }

   @Override
   public final void pointerPressed(int x, int y) {
      Displayable.timeClick = System.currentTimeMillis();
      Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this.previousDisplayable);
   }

   public AutoSleepCanvas(Displayable backDisplayable) {
      this.previousDisplayable = backDisplayable;
      this.setFullScreenMode(true);
   }

   public final void show() {
      Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this);
   }
}
