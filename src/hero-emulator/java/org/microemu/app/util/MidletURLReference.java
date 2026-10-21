package org.microemu.app.util;

import emu.XMLElement;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.StringTokenizer;
import java.util.Vector;
import org.microemu.log.Logger;

public class MidletURLReference implements XMLItem {
   public String name;
   public String url;

   public String getName() {
      return this.name;
   }

   @Override
   public boolean equals(Object obj) {
      return !(obj instanceof MidletURLReference) ? false : ((MidletURLReference)obj).url.equals(this.url);
   }

   public MidletURLReference() {
   }

   @Override
   public void save(XMLElement xml) {
      xml.children.removeAllElements();
      xml.addChild("name", this.name);
      xml.addChild("url", this.url);
   }

   @Override
   public String toString() {
      URL urlx;
      try {
         urlx = new URL(this.url);
      } catch (MalformedURLException malformedurlexception) {
         Logger.error(malformedurlexception);
         return this.url;
      }

      StringBuffer stringbuffer = new StringBuffer();
      String s;
      if (!(s = urlx.getProtocol()).equals("file") && !s.startsWith("http")) {
         stringbuffer.append(this.url);
      } else {
         stringbuffer.append(s).append("://");
         if (urlx.getHost() != null) {
            stringbuffer.append(urlx.getHost());
         }

         Vector vector = new Vector();
         StringTokenizer stringtokenizer = new StringTokenizer(urlx.getPath(), "/");

         while (stringtokenizer.hasMoreTokens()) {
            vector.add(stringtokenizer.nextToken());
         }

         if (vector.size() > 3) {
            stringbuffer.append("/");
            stringbuffer.append(vector.get(0));
            stringbuffer.append("/...").append("/");
            stringbuffer.append(vector.get(vector.size() - 2));
            stringbuffer.append("/");
            stringbuffer.append(vector.get(vector.size() - 1));
         } else {
            stringbuffer.append(urlx.getPath());
         }
      }

      if (this.name != null) {
         stringbuffer.append(" - ");
         stringbuffer.append(this.name);
      }

      return stringbuffer.toString();
   }

   @Override
   public void read(XMLElement xml) {
      this.name = xml.getChildString("name", "");
      this.url = xml.getChildString("url", "");
   }

   public String getUrl() {
      return this.url;
   }

   public MidletURLReference(String midletName, String midletUrl) {
      this.name = midletName;
      this.url = midletUrl;
   }
}
