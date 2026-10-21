package emu;

import javax.microedition.lcdui.Display;

public final class DisplayAccessorPointerPressedRunnable implements Runnable {
   public DisplayDisplayAccessor accessor;
   public int x;
   public int y;

   @Override
   public final void run() {
      Display.access$000(this.accessor.outerDisplay).pointerPressed(this.x, this.y);
   }

   public DisplayAccessorPointerPressedRunnable(DisplayDisplayAccessor displayAccessor, int pointerX, int pointerY) {
      this.accessor = displayAccessor;
      this.x = pointerX;
      this.y = pointerY;
   }
}
