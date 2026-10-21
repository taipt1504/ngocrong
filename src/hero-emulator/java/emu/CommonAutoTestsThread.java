package emu;

import java.io.IOException;
import java.util.Iterator;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.app.Common;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.ui.Message;
import org.microemu.app.util.MIDletThread;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;

public final class CommonAutoTestsThread extends Thread {
   public final Common outerCommon;
   public final Common common;
   public final String urlString;
   public final boolean exitAtTheEnd;

   public CommonAutoTestsThread(Common outer, String threadName, Common target, String jadUrl, boolean exitWhenDone) {
      super(threadName);
      this.outerCommon = outer;
      this.common = target;
      this.urlString = jadUrl;
      this.exitAtTheEnd = exitWhenDone;
   }

   @Override
   public final void run() {
      boolean flag = true;

      while (true) {
         this.common.jad.clear();
         Logger.debug("AutoTests open jad", this.urlString);

         try {
            this.common.jad = Common.callB(this.urlString);
         } catch (IOException ioexception) {
            if (flag) {
               Logger.debug(ioexception);
            } else {
               Logger.debug("AutoTests no more tests");
            }
            break;
         }

         flag = false;
         Iterator iterator;
         if (!(iterator = this.common.jad.getMidletEntries().iterator()).hasNext()) {
            Message.error("MIDlet Suite has no entries");
            break;
         }

         String s = ((JadMidletEntry)iterator.next()).getClassName();
         boolean flag1 = true;

         while (true) {
            MIDletClassLoader midletclassloader = null;

            try {
               midletclassloader = Common.callB(this.outerCommon, true);
            } catch (Throwable throwable) {
               throw new RuntimeException(throwable);
            }

            String s1;
            if ((s1 = this.outerCommon.saveJar2TmpFile(this.urlString, flag1)) == null) {
               Logger.debug("AutoTests no new jar");
               break;
            }

            flag1 = false;

            Class oclass;
            try {
               this.outerCommon.loadJar(this.urlString, s1, midletclassloader);
               oclass = midletclassloader.loadClass(s);
            } catch (ClassNotFoundException classnotfoundexception) {
               Logger.debug(classnotfoundexception);
               break;
            }

            Logger.debug("AutoTests start class", s);
            MIDletContext midletcontext = Common.callA(this.outerCommon, oclass, MIDletBridge.getMIDletAccess());
            if (MIDletBridge.getMIDletContext() == midletcontext) {
               synchronized (Common.getDestroyNotify(this.outerCommon)) {
                  try {
                     Common.getDestroyNotify(this.outerCommon).wait();
                  } catch (InterruptedException interruptedexception) {
                     return;
                  }
               }
            }

            while (MIDletThread.hasRunningThreads(midletcontext)) {
               try {
                  Thread.sleep(100L);
               } catch (InterruptedException interruptedexception1) {
                  break;
               }
            }

            Logger.debug("AutoTests ends");
         }
      }

      if (this.exitAtTheEnd) {
         System.exit(0);
      }
   }
}
