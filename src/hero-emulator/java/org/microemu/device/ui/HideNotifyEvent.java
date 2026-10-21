package org.microemu.device.ui;

public final class HideNotifyEvent extends DispatchEvent {
   public Runnable runnable;

   public HideNotifyEvent(EventDispatcher eventDispatcher, Runnable runnable2) {
      super(eventDispatcher);
      this.runnable = runnable2;
   }

   @Override
   public final void run() {
      this.runnable.run();
   }
}
