package org.microemu.app.util;

import java.util.TimerTask;

public abstract class MIDletTimerTask extends TimerTask {
   public long time = -1L;
   public boolean oneTimeTaskExcecuted = false;
   public MIDletTimer timer;
   public long period;

   @Override
   public long scheduledExecutionTime() {
      return this.time;
   }

   @Override
   public boolean cancel() {
      if (this.timer == null) {
         return false;
      }

      synchronized (this.timer.tasks) {
         if (this.time == -1L) {
            return false;
         }

         if (this.oneTimeTaskExcecuted) {
            return false;
         }

         this.timer.tasks.remove(this);
         return true;
      }
   }
}
