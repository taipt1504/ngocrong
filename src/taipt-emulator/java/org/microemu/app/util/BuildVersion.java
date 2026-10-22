package org.microemu.app.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class BuildVersion {
   public static Class class$org$microemu$app$util$BuildVersion;

   public static String getVersion() throws Throwable {
      InputStream inputstream;
      if ((
            inputstream = (class$org$microemu$app$util$BuildVersion == null
                  ? (class$org$microemu$app$util$BuildVersion = class$("org.microemu.app.util.BuildVersion"))
                  : class$org$microemu$app$util$BuildVersion)
               .getResourceAsStream("/META-INF/microemulator-build.version")
         )
         != null) {
         Properties properties = new Properties();

         try {
            properties.load(inputstream);
            String s;
            if ((s = properties.getProperty("build.version")) != null) {
               String s2;
               if ((s2 = properties.getProperty("build.buildNum")) != null) {
                  s = s + "." + s2;
               }

               return s;
            }
         } catch (IOException ioexception1) {
         } finally {
            IOUtils.closeQuietly(inputstream);
         }
      }

      InputStream inputstream1;
      if ((
            inputstream1 = (class$org$microemu$app$util$BuildVersion == null
                  ? (class$org$microemu$app$util$BuildVersion = class$("org.microemu.app.util.BuildVersion"))
                  : class$org$microemu$app$util$BuildVersion)
               .getResourceAsStream("/META-INF/maven/org.microemu/microemu-javase/pom.properties")
         )
         != null) {
         Properties properties1 = new Properties();

         try {
            properties1.load(inputstream1);
            String s1;
            if ((s1 = properties1.getProperty("version")) != null) {
               return s1;
            }
         } catch (IOException ioexception) {
         } finally {
            IOUtils.closeQuietly(inputstream1);
         }
      }

      return "n/a";
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
