package org.microemu.device.ui;

public final class PointerEvent extends DispatchEvent {
   public static final short POINTER_PRESSED = 0;
   public static final short POINTER_RELEASED = 1;
   public static final short POINTER_DRAGGED = 2;
   public Runnable runnable;
   public short type;
   public int x;
   public int y;

   public static int getY(PointerEvent pointerEvent5) {
      return pointerEvent5.y;
   }

   public PointerEvent(EventDispatcher eventDispatcher, Runnable runnable2, short value3, int value4, int value5) {
      super(eventDispatcher);
      this.runnable = runnable2;
      this.type = value3;
      this.x = value4;
      this.y = value5;
   }

   public static short getType(PointerEvent pointerEvent4) {
      return pointerEvent4.type;
   }

   public static int setX(PointerEvent pointerEvent3, int value2) {
      return pointerEvent3.x = value2;
   }

   public static int setY(PointerEvent pointerEvent2, int value) {
      return pointerEvent2.y = value;
   }

   @Override
   public final void run() {
      this.runnable.run();
   }

   public static int getX(PointerEvent pointerEvent) {
      return pointerEvent.x;
   }
}
