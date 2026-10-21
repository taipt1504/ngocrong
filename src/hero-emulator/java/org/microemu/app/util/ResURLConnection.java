package org.microemu.app.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Hashtable;

public class ResURLConnection extends URLConnection {
   public Hashtable entries;

   public ResURLConnection(URL resourceUrl, Hashtable resourceEntries) {
      super(resourceUrl);
      this.entries = resourceEntries;
   }

   @Override
   public void connect() {
   }

   @Override
   public InputStream getInputStream() throws IOException {
      String s;
      int i;
      if ((i = (s = this.url.toString()).indexOf("res:")) == -1) {
         throw new IOException();
      } else {
         s = s.substring(i + 4);
         byte[] abyte;
         if ((abyte = (byte[])this.entries.get(s)) == null) {
            throw new IOException();
         } else {
            return new ByteArrayInputStream(abyte);
         }
      }
   }
}
