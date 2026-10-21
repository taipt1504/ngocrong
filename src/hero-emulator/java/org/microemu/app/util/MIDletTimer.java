package org.microemu.app.util;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.WeakHashMap;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.log.Logger;

public class MIDletTimer extends Timer implements Runnable {
   public static Map midlets = new WeakHashMap();
   public String name;
   public List tasks;
   public boolean cancelled;
   public MIDletThread thread;
   public MIDletContext midletContext;

   public MIDletTimer() throws Throwable {
      StackTraceElement[] astacktraceelement = new Throwable().getStackTrace();
      this.name = astacktraceelement[1].getClassName() + "." + astacktraceelement[1].getMethodName();
      this.tasks = new ArrayList();
      this.cancelled = false;
      this.thread = new MIDletThread(this);
      this.thread.start();
   }

   public static void contextDestroyed(MIDletContext destroyedContext) {
      Map map;
      if (destroyedContext != null && (map = (Map)midlets.get(destroyedContext)) != null) {
         Iterator iterator = map.keySet().iterator();

         while (iterator.hasNext()) {
            Object object;
            if ((object = iterator.next()) != null) {
               if (object instanceof MIDletTimer) {
                  MIDletTimer midlettimer = (MIDletTimer)object;
                  Logger.warn("MIDlet timer created from [" + midlettimer.name + "] still running");
                  midlettimer.cancelled = true;
               } else {
                  Logger.debug("unrecognized Object [" + object.getClass().getName() + "]");
               }
            }
         }

         midlets.remove(destroyedContext);
      }
   }

   public void scheduleTask(TimerTask task, long time, long period) {
      synchronized (this.tasks) {
         ((MIDletTimerTask)task).timer = this;
         ((MIDletTimerTask)task).time = time;
         ((MIDletTimerTask)task).period = period;
         this.tasks.add(task);
         this.tasks.notify();
      }
   }

   @Override
   public void cancel() {
      Map map;
      if (this.midletContext != null && (map = (Map)midlets.get(this.midletContext)) != null) {
         map.remove(this);
      }

      this.cancelled = true;
   }

   public static void register(MIDletTimer timer) {
      if (timer.midletContext == null) {
         timer.midletContext = MIDletBridge.getMIDletContext();
      }

      if (timer.midletContext == null) {
         Logger.error("Creating Timer with no MIDlet context", new Throwable());
      } else {
         Map map;
         if ((map = (Map)midlets.get(timer.midletContext)) == null) {
            map = new HashMap();
            midlets.put(timer.midletContext, map);
         }

         map.put(timer, timer.midletContext);
      }
   }

   @Override
   public void schedule(TimerTask task, long delay) {
      register(this);
      this.scheduleTask(task, System.currentTimeMillis() + delay, -1L);
   }

   @Override
   public void run() {
      while (!this.cancelled) {
         MIDletTimerTask midlettimertask = null;
         long i = Long.MAX_VALUE;
         synchronized (this.tasks) {
            Iterator iterator = this.tasks.iterator();

            while (iterator.hasNext()) {
               MIDletTimerTask midlettimertask1;
               if ((midlettimertask1 = (MIDletTimerTask)iterator.next()).time > System.currentTimeMillis()) {
                  if (midlettimertask1.time < i) {
                     i = midlettimertask1.time;
                  }
               } else if (midlettimertask == null) {
                  midlettimertask = midlettimertask1;
               } else if (midlettimertask1.time < midlettimertask.time) {
                  if (midlettimertask.time < i) {
                     i = midlettimertask.time;
                  }

                  midlettimertask = midlettimertask1;
               } else if (midlettimertask1.time < i) {
                  i = midlettimertask1.time;
               }
            }

            if (midlettimertask != null) {
               if (midlettimertask.period > 0L) {
                  midlettimertask.oneTimeTaskExcecuted = true;
               }

               this.tasks.remove(midlettimertask);
            }
         }

         if (midlettimertask != null) {
            try {
               midlettimertask.run();
               synchronized (this.tasks) {
                  if (midlettimertask.period > 0L) {
                     midlettimertask.time = System.currentTimeMillis() + midlettimertask.period;
                     this.tasks.add(midlettimertask);
                     if (midlettimertask.time < i) {
                        i = midlettimertask.time;
                     }
                  }
               }
            } catch (Throwable throwable) {
               Logger.debug("MIDletTimerTask throws", throwable);
            }
         }

         synchronized (this.tasks) {
            try {
               if (i == Long.MAX_VALUE) {
                  this.tasks.wait();
               } else {
                  long j;
                  if ((j = i - System.currentTimeMillis()) > 0L) {
                     this.tasks.wait(j);
                  }
               }
            } catch (InterruptedException interruptedexception) {
            }
         }
      }
   }

   @Override
   public void schedule(TimerTask task, Date firstTime, long period) {
      register(this);
      this.scheduleTask(task, firstTime.getTime(), period);
   }

   @Override
   public void schedule(TimerTask task, long delay, long period) {
      register(this);
      this.scheduleTask(task, System.currentTimeMillis() + delay, period);
   }

   @Override
   public void scheduleAtFixedRate(TimerTask task, Date firstTime, long period) {
      register(this);
      this.scheduleTask(task, firstTime.getTime(), period);
   }

   @Override
   public void schedule(TimerTask task, Date time) {
      register(this);
      this.scheduleTask(task, time.getTime(), -1L);
   }

   @Override
   public void scheduleAtFixedRate(TimerTask task, long delay, long period) {
      register(this);
      this.scheduleTask(task, System.currentTimeMillis() + delay, period);
   }
}
