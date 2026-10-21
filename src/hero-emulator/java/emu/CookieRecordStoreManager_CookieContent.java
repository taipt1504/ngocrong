package emu;

import org.microemu.applet.CookieRecordStoreManager;

public final class CookieRecordStoreManager_CookieContent {
   public String[] parts;

   public CookieRecordStoreManager_CookieContent(CookieRecordStoreManager manager, char[] content) {
      this.parts = new String[content.length / 3072 + 1];
      System.out.println("CookieContent(before): " + this.parts.length);
      int i = 0;

      for (int j = 0; j < this.parts.length; j++) {
         int k = 3072;
         if (i + 3072 > content.length) {
            k = content.length - i;
         }

         System.out.println("CookieContent: " + j + "," + i + "," + k);
         this.parts[j] = new String(content, i, k);
         i += k;
      }
   }

   public final void setPart(int index, String part) {
      if (this.parts == null) {
         this.parts = new String[index + 1];
      } else if (this.parts.length <= index) {
         String[] astring = new String[index + 1];
         System.arraycopy(this.parts, 0, astring, 0, this.parts.length);
         this.parts = astring;
      }

      System.out.println("setPart: " + index + "," + this.parts.length);
      this.parts[index] = part;
   }

   public final String[] getParts() {
      System.out.println("getParts: " + this.parts);
      return this.parts;
   }

   public CookieRecordStoreManager_CookieContent(CookieRecordStoreManager manager) {
   }
}
