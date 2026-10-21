package org.microemu.log;

import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import java.util.Map.Entry;
import org.microemu.app.util.IOUtils;

public class Logger {
   public static Class class$org$microemu$log$Logger;
   public static final String FQCN;
   public static final Set fqcnSet;
   public static final Set logFunctionsSet;
   public static boolean java13;
   public static boolean locationEnabled;
   public static List loggerAppenders;

   public static void debug(String message, String v1, String v2) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null, new LoggerDataWrapper(v1, v2));
      }
   }

   public static void addAppender(LoggerAppender newAppender) {
      loggerAppenders.add(newAppender);
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static void debug(String message, long v) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null, new LoggerDataWrapper(v));
      }
   }

   public static void callAppenders(LoggingEvent event) {
      Iterator iterator = loggerAppenders.iterator();

      while (iterator.hasNext()) {
         ((LoggerAppender)iterator.next()).append(event);
      }
   }

   public static void error(Object message) {
      if (isErrorEnabled()) {
         write(4, "error " + message, (Throwable)null);
      }
   }

   public static void debug(Throwable t) {
      if (isDebugEnabled()) {
         write(1, "error", t);
      }
   }

   public static StackTraceElement getLocation() {
      if (!java13 && locationEnabled) {
         try {
            StackTraceElement[] astacktraceelement = new Throwable().getStackTrace();
            boolean flag = false;

            for (int i = 0; i < astacktraceelement.length - 1; i++) {
               if (fqcnSet.contains(astacktraceelement[i].getClassName())) {
                  flag = false;
                  String s;
                  if (!(s = astacktraceelement[i + 1].getClassName()).startsWith("java.") && !s.startsWith("sun.") && !fqcnSet.contains(s)) {
                     if (!logFunctionsSet.contains(astacktraceelement[i + 1].getMethodName())) {
                        if (s.startsWith("$Proxy")) {
                           return astacktraceelement[i + 2];
                        }

                        return astacktraceelement[i + 1];
                     }

                     flag = true;
                  }
               } else if (flag && !logFunctionsSet.contains(astacktraceelement[i].getMethodName())) {
                  return astacktraceelement[i];
               }
            }

            return astacktraceelement[astacktraceelement.length - 1];
         } catch (Throwable throwable) {
            java13 = true;
            return null;
         }
      } else {
         return null;
      }
   }

   public static void error(String message, String v) {
      if (isErrorEnabled()) {
         write(4, "error " + message, (Throwable)null, v);
      }
   }

   public static void error(String message, String v, Throwable t) {
      if (isErrorEnabled()) {
         write(4, "error " + message, t, v);
      }
   }

   public static void warn(String message) {
      if (isErrorEnabled()) {
         write(3, message, (Throwable)null);
      }
   }

   public static void debug(String message) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null);
      }
   }

   public static void info(String message, String data) {
      if (isErrorEnabled()) {
         write(2, message, (Throwable)null, data);
      }
   }

   public static void debug(String message, String v) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null, v);
      }
   }

   public static void error(String message, long v) {
      if (isErrorEnabled()) {
         write(4, "error " + message, (Throwable)null, new LoggerDataWrapper(v));
      }
   }

   public static void addLogOrigin(Class origin) {
      fqcnSet.add(origin.getName());
   }

   public static void removeAllAppenders() {
      loggerAppenders.clear();
   }

   public static void write(int level, String message, Throwable throwable) {
      while (message != null && message.endsWith("\n")) {
         message = message.substring(0, message.length() - 1);
      }

      callAppenders(new LoggingEvent(level, message, getLocation(), throwable));
   }

   public static void removeAppender(LoggerAppender appender) {
      loggerAppenders.remove(appender);
   }

   public static void write(int level, String message, Throwable throwable, Object data) {
      callAppenders(new LoggingEvent(level, message, getLocation(), throwable, data));
   }

   public static boolean isErrorEnabled() {
      return true;
   }

   public static boolean isLocationEnabled() {
      return locationEnabled;
   }

   public static void info(String message) {
      if (isErrorEnabled()) {
         write(2, message, (Throwable)null);
      }
   }

   public static void debug(String message, long v1, long v2) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null, new LoggerDataWrapper(v1, v2));
      }
   }

   public static void error(String message, Throwable t) {
      if (isErrorEnabled()) {
         write(4, "error " + message + " " + t.toString(), t);
      }
   }

   public static void threadDumpToFile() {
      SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd_HH-mm-ss");
      FileWriter filewriter = null;
      boolean flag = false;

      label102: {
         try {
            flag = true;
            File file1 = new File("ThreadDump-" + simpledateformat.format(new Date()) + ".log");
            filewriter = new FileWriter(file1);
            Iterator iterator = Thread.getAllStackTraces().entrySet().iterator();

            while (iterator.hasNext()) {
               Entry entry;
               Thread thread = (Thread)(entry = (Entry)iterator.next()).getKey();
               filewriter.write(
                  "Thread= "
                     + thread.getName()
                     + " "
                     + (thread.isDaemon() ? "daemon" : "")
                     + " prio="
                     + thread.getPriority()
                     + "id="
                     + thread.getId()
                     + " "
                     + thread.getState()
               );
               filewriter.write("\n");
               StackTraceElement[] astacktraceelement = (StackTraceElement[])entry.getValue();

               for (int i = 0; i < astacktraceelement.length; i++) {
                  filewriter.write("\t");
                  filewriter.write(astacktraceelement[i].toString());
                  filewriter.write("\n");
               }

               filewriter.write("---------------------------------\n");
            }

            filewriter.close();
            filewriter = null;
            info("Full ThreadDump created " + file1.getAbsolutePath());
            flag = false;
            break label102;
         } catch (Throwable throwable) {
            flag = false;
         } finally {
            if (flag) {
               IOUtils.closeQuietly(filewriter);
            }
         }

         IOUtils.closeQuietly(filewriter);
         return;
      }

      IOUtils.closeQuietly((Writer)null);
   }

   public static void debug(String message, Throwable t) {
      if (isDebugEnabled()) {
         write(1, message, t);
      }
   }

   public static void debugClassLoader(String message, Object obj) {
      if (obj == null) {
         write(1, message + " no class, no object", (Throwable)null, null);
      } else {
         StringBuffer stringbuffer;
         (stringbuffer = new StringBuffer()).append(message).append(" ");
         Class oclass;
         if (obj instanceof Class) {
            oclass = (Class)obj;
            stringbuffer.append("class ");
         } else {
            oclass = obj.getClass();
            stringbuffer.append("instance ");
         }

         stringbuffer.append(oclass.getName() + " loaded emu.by ");
         if (oclass.getClassLoader() != null) {
            stringbuffer.append(oclass.getClassLoader().hashCode());
            stringbuffer.append(" ");
            stringbuffer.append(oclass.getClassLoader().getClass().getName());
         } else {
            stringbuffer.append("system");
         }

         write(1, stringbuffer.toString(), (Throwable)null, null);
      }
   }

   public static void setLocationEnabled(boolean state) {
      locationEnabled = state;
   }

   public static void debug0x(String message, long v) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null, new LoggerDataWrapper("0x" + Long.toHexString(v)));
      }
   }

   public static void error(Throwable t) {
      if (isErrorEnabled()) {
         write(4, "error " + t.toString(), t);
      }
   }

   static {
      try {
         FQCN = (class$org$microemu$log$Logger == null ? (class$org$microemu$log$Logger = class$("org.microemu.log.Logger")) : class$org$microemu$log$Logger)
            .getName();
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }

      fqcnSet = new HashSet();
      logFunctionsSet = new HashSet();
      java13 = false;
      locationEnabled = true;
      loggerAppenders = new Vector();
      fqcnSet.add(FQCN);
      addAppender(new StdOutAppender());
      logFunctionsSet.add("debug");
      logFunctionsSet.add("log");
      logFunctionsSet.add("error");
      logFunctionsSet.add("fatal");
      logFunctionsSet.add("info");
      logFunctionsSet.add("warn");
   }

   public static void debug(String message, boolean v) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null, new LoggerDataWrapper(v));
      }
   }

   public static void debug(String message, Object o) {
      if (isDebugEnabled()) {
         write(1, message, (Throwable)null, new LoggerDataWrapper(o));
      }
   }

   public static boolean isDebugEnabled() {
      return true;
   }

   public static void threadDumpToConsole() {
      try {
         StringBuffer stringbuffer = new StringBuffer("Full ThreadDump\n");
         Iterator iterator = Thread.getAllStackTraces().entrySet().iterator();

         while (iterator.hasNext()) {
            Entry entry;
            Thread thread = (Thread)(entry = (Entry)iterator.next()).getKey();
            stringbuffer.append(
               "Thread= "
                  + thread.getName()
                  + " "
                  + (thread.isDaemon() ? "daemon" : "")
                  + " prio="
                  + thread.getPriority()
                  + "id="
                  + thread.getId()
                  + " "
                  + thread.getState()
            );
            stringbuffer.append("\n");
            StackTraceElement[] astacktraceelement = (StackTraceElement[])entry.getValue();

            for (int i = 0; i < astacktraceelement.length; i++) {
               stringbuffer.append("\t");
               stringbuffer.append(astacktraceelement[i].toString());
               stringbuffer.append("\n");
            }

            stringbuffer.append("---------------------------------\n");
         }

         info(stringbuffer.toString());
      } catch (Throwable throwable) {
      }
   }

   public static void info(Object message) {
      if (isErrorEnabled()) {
         write(2, "" + message, (Throwable)null);
      }
   }

   public static void error(String message) {
      if (isErrorEnabled()) {
         write(4, "error " + message, (Throwable)null);
      }
   }
}
