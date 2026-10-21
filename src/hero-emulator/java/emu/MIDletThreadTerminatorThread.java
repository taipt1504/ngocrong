package emu;

import java.util.Map;
import org.microemu.app.util.MIDletThread;

public final class MIDletThreadTerminatorThread extends Thread {
   public final Map threads;

   public MIDletThreadTerminatorThread(String threadName, Map threadMap) {
      super(threadName);
      this.threads = threadMap;
   }

   @Override
   public final void run() {
      MIDletThread.terminateThreads(this.threads);
   }
}
