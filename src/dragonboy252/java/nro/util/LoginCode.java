package nro.util;

import java.io.IOException;
import java.io.InputStream;

/**
 * Build code of client 2.5.2 (class main/c of DragonBoy252.jar): the 32 hex digits after ':' in
 * /login_codes_generated.txt, sent first in the login message. Empty when the resource is missing or malformed.
 */
public final class LoginCode {
   private static String code = "";
   private static boolean loaded;

   private LoginCode() {
   }

   public static synchronized String get() {
      if (!loaded) {
         InputStream in = null;

         try {
            if ((in = LoginCode.class.getResourceAsStream("/login_codes_generated.txt")) != null) {
               StringBuffer line = new StringBuffer(96);

               int c;
               while ((c = in.read()) != -1) {
                  if (c != 13) {
                     if (c == 10) {
                        take(line.toString());
                        line.setLength(0);
                     } else if (c < 128) {
                        line.append((char)c);
                     }
                  }
               }

               if (line.length() > 0) {
                  take(line.toString());
               }
            }
         } catch (IOException e) {
            Res.err("Unable to read login_codes_generated.txt: " + e.toString());
         } finally {
            if (in != null) {
               try {
                  in.close();
               } catch (IOException e) {
               }
            }
         }

         loaded = true;
      }

      return code;
   }

   private static void take(String line) {
      int colon = line.indexOf(':');
      if (colon >= 0) {
         String s = line.substring(colon + 1).trim();
         if (s.length() != 32) {
            return;
         }

         for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if ((ch < '0' || ch > '9') && (ch < 'a' || ch > 'f') && (ch < 'A' || ch > 'F')) {
               return;
            }
         }

         code = s;
      }
   }
}
