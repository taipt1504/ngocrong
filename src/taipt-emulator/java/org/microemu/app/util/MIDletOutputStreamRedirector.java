package org.microemu.app.util;

import java.io.PrintStream;
import org.microemu.log.Logger;

public class MIDletOutputStreamRedirector extends PrintStream {
   public static final PrintStream out = new MIDletOutputStreamRedirector(false);
   public static final PrintStream err = new MIDletOutputStreamRedirector(true);
   public static Class class$org$microemu$app$util$MIDletOutputStreamRedirector;
   public static Class class$org$microemu$app$util$MIDletOutputStreamRedirector$OutputStream2Log;
   public boolean isErrorStream;

   static {
      try {
         Logger.addLogOrigin(
            class$org$microemu$app$util$MIDletOutputStreamRedirector == null
               ? (class$org$microemu$app$util$MIDletOutputStreamRedirector = class$("org.microemu.app.util.MIDletOutputStreamRedirector"))
               : class$org$microemu$app$util$MIDletOutputStreamRedirector
         );
      } catch (Throwable throwable1) {
         throw new RuntimeException(throwable1);
      }

      try {
         Logger.addLogOrigin(
            class$org$microemu$app$util$MIDletOutputStreamRedirector$OutputStream2Log == null
               ? (
                  class$org$microemu$app$util$MIDletOutputStreamRedirector$OutputStream2Log = class$(
                     "org.microemu.app.util.MIDletOutputStreamRedirectorOutputStream2Log"
                  )
               )
               : class$org$microemu$app$util$MIDletOutputStreamRedirector$OutputStream2Log
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   @Override
   public void println(double x) {
      super.println(x);
   }

   @Override
   public void print(char c) {
      super.print(c);
   }

   @Override
   public void print(float f) {
      super.print(f);
   }

   @Override
   public void print(long l) {
      super.print(l);
   }

   @Override
   public void print(double d) {
      super.print(d);
   }

   @Override
   public void println(String x) {
      super.flush();
      if (this.isErrorStream) {
         Logger.error(x);
      } else {
         Logger.info(x);
      }
   }

   public MIDletOutputStreamRedirector(boolean errorStream) {
      super(new MIDletOutputStreamRedirectorOutputStream2Log(errorStream));
      this.isErrorStream = errorStream;
   }

   @Override
   public void println() {
      super.println();
   }

   @Override
   public void print(String s) {
      super.print(s);
   }

   @Override
   public void println(long x) {
      super.println(x);
   }

   @Override
   public void println(float x) {
      super.println(x);
   }

   @Override
   public void print(boolean b) {
      super.print(b);
   }

   @Override
   public void println(boolean x) {
      super.println(x);
   }

   @Override
   public void print(Object obj) {
      super.print(obj);
   }

   @Override
   public void write(int b) {
      super.write(b);
   }

   @Override
   public void write(byte[] buf, int off, int len) {
      super.write(buf, off, len);
   }

   @Override
   public void print(int i) {
      super.print(i);
   }

   @Override
   public void println(int x) {
      super.println(x);
   }

   @Override
   public void print(char[] s) {
      super.print(s);
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   @Override
   public void println(char[] x) {
      super.println(x);
   }

   @Override
   public void println(Object x) {
      super.flush();
      if (this.isErrorStream) {
         Logger.error(x);
      } else {
         Logger.info(x);
      }
   }

   @Override
   public void println(char x) {
      super.println(x);
   }
}
