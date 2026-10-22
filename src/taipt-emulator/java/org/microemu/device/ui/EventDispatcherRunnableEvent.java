package org.microemu.device.ui;

public final class EventDispatcherRunnableEvent extends DispatchEvent {
   public Runnable runnable;

   public EventDispatcherRunnableEvent(EventDispatcher dispatcher, Runnable task) {
      super(dispatcher);
      this.runnable = task;
   }

   @Override
   public final void run() {
      this.runnable.run();
   }
}
