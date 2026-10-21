package org.microemu.log;

import java.io.PrintStream;

public class StdOutAppender implements LoggerAppender {
   public static boolean enabled = true;

   public static String formatLocation(StackTraceElement ste) {
      return ste == null ? "" : ste.getClassName() + "." + ste.getMethodName() + "(" + ste.getFileName() + ":" + ste.getLineNumber() + ")";
   }

   @Override
   public void append(LoggingEvent event) {
      if (enabled) {
         PrintStream printstream = System.out;
         if (event.getLevel() == 4) {
            printstream = System.err;
         }

         String s = "";
         if (event.hasData()) {
            s = " [" + event.getFormatedData() + "]";
         }

         String s1;
         if ((s1 = formatLocation(event.getLocation())).length() > 0) {
            s1 = "\n\t  " + s1;
         }

         printstream.println(event.getMessage() + s + s1);
         if (event.getThrowable() != null) {
            event.getThrowable().printStackTrace(printstream);
         }
      }
   }
}
