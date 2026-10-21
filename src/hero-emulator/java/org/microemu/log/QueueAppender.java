package org.microemu.log;

import java.util.LinkedList;
import java.util.List;

public class QueueAppender implements LoggerAppender {
   public List queue = new LinkedList();
   public int buferSize;

   public synchronized void clear() {
      this.queue.clear();
   }

   public LoggingEvent poll() {
      return this.queue.size() == 0 ? null : (LoggingEvent)this.queue.remove(0);
   }

   @Override
   public void append(LoggingEvent event) {
      this.queue.add(event);
      if (this.queue.size() > this.buferSize) {
         this.queue.remove(0);
      }
   }

   public QueueAppender(int bufferSize) {
      this.buferSize = bufferSize;
   }
}
