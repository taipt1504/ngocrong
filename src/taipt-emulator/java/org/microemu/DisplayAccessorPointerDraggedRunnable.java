package org.microemu;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.DisplayDisplayAccessor;

public final class DisplayAccessorPointerDraggedRunnable implements Runnable {
   public DisplayDisplayAccessor accessor;
   public int x;
   public int y;

   public DisplayAccessorPointerDraggedRunnable(DisplayDisplayAccessor displayAccessor, int pointerX, int pointerY) {
      this.accessor = displayAccessor;
      this.x = pointerX;
      this.y = pointerY;
   }

   @Override
   public final void run() {
      Display.access$000(this.accessor.outerDisplay).pointerDragged(this.x, this.y);
   }
}
