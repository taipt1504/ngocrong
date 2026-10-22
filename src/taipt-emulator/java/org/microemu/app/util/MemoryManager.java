package org.microemu.app.util;

import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import org.microemu.app.Main;

public class MemoryManager {
   public static MemoryManager instance;
   public boolean autoClean = false;
   public int thresholdMB = 150;
   public long intervalMs = 60000L;
   public long lastCleanTime = System.currentTimeMillis();
   public volatile boolean running = false;
   public final List listeners = new ArrayList();
   public Main main;
   public Thread monitorThread;

   public void setAutoClean(boolean enabled) {
      this.autoClean = enabled;
   }

   public static synchronized MemoryManager getInstance() {
      if (instance == null) {
         instance = new MemoryManager();
      }

      return instance;
   }

   public double getProcessCpu() {
      try {
         OperatingSystemMXBean operatingsystemmxbean = ManagementFactory.getOperatingSystemMXBean();
         if (operatingsystemmxbean instanceof com.sun.management.OperatingSystemMXBean) {
            double d0 = ((com.sun.management.OperatingSystemMXBean)operatingsystemmxbean).getProcessCpuLoad();
            if (d0 >= 0.0) {
               return d0 * 100.0;
            }
         }
      } catch (Throwable throwable) {
      }

      return 0.0;
   }

   public int getThresholdMB() {
      return this.thresholdMB;
   }

   public boolean isAutoClean() {
      return this.autoClean;
   }

   public synchronized long cleanMemory() {
      Runtime runtime = Runtime.getRuntime();
      long i = runtime.totalMemory() - runtime.freeMemory();
      if (this.main != null) {
         this.main.clearLogs();
      }

      System.gc();
      System.runFinalization();

      try {
         Thread.sleep(50L);
      } catch (InterruptedException interruptedexception) {
      }

      System.gc();
      this.lastCleanTime = System.currentTimeMillis();
      Runtime runtime1 = Runtime.getRuntime();
      long j = runtime1.totalMemory() - runtime1.freeMemory();
      long k = i - j;
      long l = k > 0L ? k / 1048576L : 0L;
      final double d0 = this.getProcessCpu();
      final long i1 = j / 1048576L;
      final long j1 = runtime1.totalMemory() / 1048576L;
      final long k1 = runtime1.maxMemory() / 1048576L;
      if (this.main != null) {
         SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
               if (MemoryManager.this.main != null) {
                  MemoryManager.this.main.updateTitleStatus(d0, i1, j1);
               }
            }
         });
      }

      synchronized (this.listeners) {
         for (int l1 = 0; l1 < this.listeners.size(); l1++) {
            final MemoryManager.MemoryListener memorymanager$memorylistener = (MemoryManager.MemoryListener)this.listeners.get(l1);
            SwingUtilities.invokeLater(new Runnable() {
               @Override
               public void run() {
                  memorymanager$memorylistener.onMemoryUpdate(d0, i1, j1, k1);
               }
            });
         }

         return l;
      }
   }

   public long getIntervalMs() {
      return this.intervalMs;
   }

   public synchronized void stop() {
      this.running = false;
      if (this.monitorThread != null) {
         this.monitorThread.interrupt();
         this.monitorThread = null;
      }
   }

   public void addListener(MemoryManager.MemoryListener listener) {
      synchronized (this.listeners) {
         if (!this.listeners.contains(listener)) {
            this.listeners.add(listener);
         }
      }
   }

   public void setThresholdMB(int threshold) {
      this.thresholdMB = threshold;
   }

   public void tick() {
      Runtime runtime = Runtime.getRuntime();
      long i = runtime.totalMemory();
      long j = runtime.freeMemory();
      final double d0 = this.getProcessCpu();
      final long k = (i - j) / 1048576L;
      final long l = i / 1048576L;
      final long i1 = runtime.maxMemory() / 1048576L;
      if (this.main != null) {
         SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
               if (MemoryManager.this.main != null) {
                  MemoryManager.this.main.updateTitleStatus(d0, k, l);
               }
            }
         });
      }

      synchronized (this.listeners) {
         for (int j1 = 0; j1 < this.listeners.size(); j1++) {
            final MemoryManager.MemoryListener memorymanager$memorylistener = (MemoryManager.MemoryListener)this.listeners.get(j1);
            SwingUtilities.invokeLater(new Runnable() {
               @Override
               public void run() {
                  memorymanager$memorylistener.onMemoryUpdate(d0, k, l, i1);
               }
            });
         }
      }

      if (this.autoClean) {
         long k1 = System.currentTimeMillis();
         boolean flag1 = this.intervalMs > 0L && k1 - this.lastCleanTime >= this.intervalMs;
         boolean flag = this.thresholdMB > 0 && k >= this.thresholdMB;
         if (flag1 || flag) {
            this.cleanMemory();
         }
      }
   }

   public synchronized void start(Main mainFrame) {
      this.main = mainFrame;
      if (!this.running) {
         this.running = true;
         this.getProcessCpu();
         this.monitorThread = new Thread(new Runnable() {
            @Override
            public void run() {
               while (MemoryManager.this.running) {
                  try {
                     Thread.sleep(1000L);
                  } catch (InterruptedException interruptedexception) {
                     break;
                  }

                  MemoryManager.this.tick();
               }
            }
         }, "MemoryMonitorThread");
         this.monitorThread.setDaemon(true);
         this.monitorThread.start();
      }
   }

   public void setIntervalMs(long interval) {
      this.intervalMs = interval;
   }

   public long getLastCleanTime() {
      return this.lastCleanTime;
   }

   public void removeListener(MemoryManager.MemoryListener listener) {
      synchronized (this.listeners) {
         this.listeners.remove(listener);
      }
   }

   public interface MemoryListener {
      void onMemoryUpdate(double cpuPercent, long usedMB, long allocatedMB, long maxMB);
   }
}
