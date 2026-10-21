package org.microemu.app.util;

import java.io.IOException;
import java.io.InputStream;

public class MIDletResourceInputStream extends InputStream {
   public InputStream is;

   @Override
   public int read(byte[] b) throws IOException {
      int i = 0;

      int j;
      do {
         if ((j = this.is.read(b, i, b.length - i)) != -1) {
            if ((i += j) == b.length) {
               return i;
            }
         } else if (i != 0) {
            return i;
         }
      } while (j != -1);

      return -1;
   }

   public MIDletResourceInputStream(InputStream inputStream) {
      this.is = inputStream;
   }

   @Override
   public int read() throws IOException {
      return this.is.read();
   }

   @Override
   public int available() throws IOException {
      return this.is.available();
   }
}
