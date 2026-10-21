package org.microemu.device.ui;

import org.microemu.device.DeviceFactory;

public final class PaintEvent extends DispatchEvent {
   public int x = -1;
   public int y = -1;
   public int width = -1;
   public int height = -1;

   public final void merge(PaintEvent event) {
      int i = this.x + this.width;
      int j = this.y + this.height;
      this.x = Math.min(this.x, event.x);
      i = Math.max(i, event.x + event.width);
      this.y = Math.min(this.y, event.y);
      j = Math.max(j, event.y + event.height);
      this.width = i - this.x;
      this.height = j - this.y;
   }

   public PaintEvent(EventDispatcher eventDispatcher, int value, int value2, int value3, int value4) {
      super(eventDispatcher);
      this.x = value;
      this.y = value2;
      this.width = value3;
      this.height = value4;
   }

   @Override
   public final void run() {
      DeviceFactory.getDevice().getDeviceDisplay().repaint(this.x, this.y, this.width, this.height);
   }
}
