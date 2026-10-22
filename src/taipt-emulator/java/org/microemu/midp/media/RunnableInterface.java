package org.microemu.midp.media;

public interface RunnableInterface extends Runnable {
   void setRunning(boolean isRunning);

   boolean isRunning();
}
