package emu;

import org.microemu.device.ui.DispatchEvent;
import org.microemu.device.ui.EventDispatcher;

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
