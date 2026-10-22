package org.microemu.app;

import java.util.TimerTask;

public abstract class MainCountTimerTask extends TimerTask {
   public int counter;

   public MainCountTimerTask(Main mainFrame, int count) {
      this.counter = count;
   }
}
