package org.microemu.app.util;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Hashtable;

public class ResURLStreamHandler extends URLStreamHandler {
   public Hashtable entries;

   @Override
   public URLConnection openConnection(URL url) {
      return new ResURLConnection(url, this.entries);
   }

   public ResURLStreamHandler(Hashtable resourceEntries) {
      this.entries = resourceEntries;
   }
}
