package org.microemu.device.ui;

public abstract class DispatchEvent implements Runnable {
   public DispatchEvent next = null;

   public DispatchEvent(EventDispatcher eventDispatcher) {
   }
}
