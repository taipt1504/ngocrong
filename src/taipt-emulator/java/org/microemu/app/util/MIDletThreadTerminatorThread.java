package org.microemu.app.util;

import java.util.Map;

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
