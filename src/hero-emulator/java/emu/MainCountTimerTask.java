package emu;

import java.util.TimerTask;
import org.microemu.app.Main;

public abstract class MainCountTimerTask extends TimerTask {
   public int counter;

   public MainCountTimerTask(Main mainFrame, int count) {
      this.counter = count;
   }
}
