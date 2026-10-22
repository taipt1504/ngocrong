package org.microemu.app.util;

import java.io.OutputStream;
import org.microemu.log.Logger;

public class MIDletOutputStreamRedirectorOutputStream2Log extends OutputStream {
   public StringBuffer buffer = new StringBuffer();
   public boolean isErrorStream;

   @Override
   public void write(int b) {
      if (b != 10 && b != 13) {
         this.buffer.append((char)b);
      } else if (this.buffer.length() > 0) {
         if (this.isErrorStream) {
            Logger.error(this.buffer.toString());
         } else {
            Logger.info(this.buffer.toString());
         }

         this.buffer = new StringBuffer();
         return;
      }
   }

   @Override
   public void flush() {
      if (this.buffer.length() > 0) {
         this.write(10);
      }
   }

   public MIDletOutputStreamRedirectorOutputStream2Log(boolean errorStream) {
      this.isErrorStream = errorStream;
   }
}
