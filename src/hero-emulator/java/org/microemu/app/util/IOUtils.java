package org.microemu.app.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;

public class IOUtils {
   public static void closeQuietly(OutputStream output) {
      try {
         if (output != null) {
            output.close();
         }
      } catch (IOException ioexception) {
      }
   }

   public static void closeQuietly(Writer output) {
      try {
         if (output != null) {
            output.close();
         }
      } catch (IOException ioexception) {
      }
   }

   public static void copyFile(File src, File dst) {
      FileInputStream fileinputstream = null;

      try {
         copyToFile(fileinputstream = new FileInputStream(src), dst);
      } catch (FileNotFoundException filenotfoundexception) {
         throw new RuntimeException(filenotfoundexception);
      } finally {
         closeQuietly(fileinputstream);
      }
   }

   public static void closeQuietly(InputStream input) {
      try {
         if (input != null) {
            input.close();
         }
      } catch (IOException ioexception) {
      }
   }

   public static String getCanonicalFileURL(File file) {
      String s = file.getAbsoluteFile().getPath();
      if (File.separatorChar != '/') {
         s = s.replace(File.separatorChar, '/');
      }

      if (!s.startsWith("//")) {
         if (s.startsWith("/")) {
            s = "//" + s;
         } else {
            s = "///" + s;
         }
      }

      return "file:" + s;
   }

   public static String getCanonicalFileClassLoaderURL(File file) {
      String s = getCanonicalFileURL(file);
      if (file.isDirectory() && !s.endsWith("/")) {
         s = s + "/";
      }

      return s;
   }

   public static void copyToFile(InputStream is, File dst) throws FileNotFoundException {
      FileOutputStream fileoutputstream = null;

      try {
         fileoutputstream = new FileOutputStream(dst);
         byte[] abyte = new byte[1024];

         int i;
         while ((i = is.read(abyte)) != -1) {
            fileoutputstream.write(abyte, 0, i);
         }
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception);
      } finally {
         closeQuietly(fileoutputstream);
      }
   }
}
