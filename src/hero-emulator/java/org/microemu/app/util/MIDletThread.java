package org.microemu.app.util;

import emu.MIDletThreadTerminatorThread;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.log.Logger;
import org.microemu.util.ThreadUtils;

public class MIDletThread extends Thread {
   public static int graceTerminationPeriod = 5000;
   public static boolean terminator = false;
   public static Map midlets = new WeakHashMap();
   public static int threadInitNumber;
   public static Class class$org$microemu$app$util$MIDletThread;
   public String callLocation;

   @Override
   public void run() {
      try {
         super.run();
      } catch (Throwable throwable) {
         Logger.debug("MIDletThread throws", throwable);
      }
   }

   public static boolean hasRunningThreads(MIDletContext midletContext) {
      return terminator;
   }

   public MIDletThread() throws Throwable {
      super("MIDletThread-" + nextThreadNum());
      register(this);
   }

   public MIDletThread(Runnable runnable) throws Throwable {
      super(runnable, "MIDletThread-" + nextThreadNum());
      register(this);
   }

   public static void register(MIDletThread thread) throws Throwable {
      MIDletContext midletcontext;
      if ((midletcontext = MIDletBridge.getMIDletContext()) == null) {
         Logger.error("Creating thread with no MIDlet context", new Throwable());
      } else {
         thread.callLocation = ThreadUtils.getCallLocation(
            (class$org$microemu$app$util$MIDletThread == null
                  ? (class$org$microemu$app$util$MIDletThread = class$("org.microemu.app.util.MIDletThread"))
                  : class$org$microemu$app$util$MIDletThread)
               .getName()
         );
         Map map;
         if ((map = (Map)midlets.get(midletcontext)) == null) {
            map = new WeakHashMap();
            midlets.put(midletcontext, map);
         }

         map.put(thread, midletcontext);
      }
   }

   public static synchronized int nextThreadNum() {
      return threadInitNumber++;
   }

   public MIDletThread(String threadName) throws Throwable {
      super("MIDletThread-" + threadName);
      register(this);
   }

   public MIDletThread(Runnable runnable, String threadName) throws Throwable {
      super(runnable, "MIDletThread-" + threadName);
      register(this);
   }

   public static void contextDestroyed(MIDletContext midletContext) {
      if (midletContext != null) {
         Map map;
         if ((map = (Map)midlets.remove(midletContext)) != null && map.size() != 0) {
            terminator = true;
            new MIDletThreadTerminatorThread("MIDletThreadsTerminator", map).start();
         }

         MIDletTimer.contextDestroyed(midletContext);
      }
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static void terminateThreads(Map threads) {
      long i = System.currentTimeMillis() + graceTerminationPeriod;
      Iterator iterator = threads.keySet().iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) != null) {
            if (!(object instanceof MIDletThread)) {
               Logger.debug("unrecognized Object [" + object.getClass().getName() + "]");
            } else {
               MIDletThread midletthread;
               if ((midletthread = (MIDletThread)object).isAlive()) {
                  Logger.info("wait thread [" + midletthread.getName() + "] end");

                  while (i > System.currentTimeMillis() && midletthread.isAlive()) {
                     try {
                        midletthread.join(700L);
                     } catch (InterruptedException interruptedexception) {
                        break;
                     }
                  }

                  if (midletthread.isAlive()) {
                     Logger.warn("MIDlet thread [" + midletthread.getName() + "] still running" + ThreadUtils.getTreadStackTrace(midletthread));
                     if (midletthread.callLocation != null) {
                        Logger.info("this thread [" + midletthread.getName() + "] was created from " + midletthread.callLocation);
                     }

                     midletthread.interrupt();
                  }
               }
            }
         }
      }

      Logger.debug("all " + threads.size() + " thread(s) finished");
      terminator = false;
   }
}
