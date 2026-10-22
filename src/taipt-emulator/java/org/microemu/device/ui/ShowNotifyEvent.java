package org.microemu.device.ui;

public final class ShowNotifyEvent extends DispatchEvent {
   public Runnable runnable;

   @Override
   public final void run() {
      this.runnable.run();
   }

   public ShowNotifyEvent(EventDispatcher eventDispatcher, Runnable runnable2) {
      super(eventDispatcher);
      this.runnable = runnable2;
   }
}
