package org.microemu;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.DisplayDisplayAccessor;

public final class DisplayAccessorPointerReleasedRunnable implements Runnable {
   public DisplayDisplayAccessor accessor;
   public int x;
   public int y;

   public DisplayAccessorPointerReleasedRunnable(DisplayDisplayAccessor displayAccessor, int pointerX, int pointerY) {
      this.accessor = displayAccessor;
      this.x = pointerX;
      this.y = pointerY;
   }

   @Override
   public final void run() {
      try {
         Display.access$000(this.accessor.outerDisplay).pointerReleased(this.x, this.y);
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }
}
