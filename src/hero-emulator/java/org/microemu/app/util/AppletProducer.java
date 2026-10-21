package org.microemu.app.util;

import emu.AppletProducerEmulatorContext;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import org.microemu.app.classloader.ClassPreprocessor;
import org.microemu.app.classloader.ExtensionsClassLoader;
import org.microemu.app.classloader.InstrumentationConfig;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.log.Logger;

public class AppletProducer {
   public static Class class$org$microemu$app$util$AppletProducer;
   public static Class class$org$microemu$device$j2se$J2SEDevice;

   public static void createHtml(
      File htmlOutputFile, DeviceImpl device, String className, File midletOutputFile, File appletPackageOutputFile, File deviceOutputFile
   ) throws IOException {
      int i;
      int j;
      if (((DeviceDisplayImpl)device.getDeviceDisplay()).isResizable()) {
         i = device.getDeviceDisplay().getFullWidth();
         j = device.getDeviceDisplay().getFullHeight();
      } else {
         i = device.getNormalImage().getWidth();
         j = device.getNormalImage().getHeight();
      }

      FileWriter filewriter = null;

      try {
         (filewriter = new FileWriter(htmlOutputFile)).write("");
         filewriter.write("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">\n\n");
         filewriter.write("<html>\n");
         filewriter.write("\t<head>\n");
         filewriter.write("\t\t<title>MicroEmulator</title>\n");
         filewriter.write("\t</head>\n");
         filewriter.write("\t<body>\n");
         filewriter.write("\t\t<applet code=\"org.microemu.applet.Main\"\n");
         filewriter.write("\t\t\t\twidth=\"" + i + "\" height=\"" + j + "\"\n");
         filewriter.write("\t\t\t\tarchive=\"" + appletPackageOutputFile.getName() + ",");
         if (deviceOutputFile != null) {
            filewriter.write(deviceOutputFile.getName() + ",");
         }

         filewriter.write(midletOutputFile.getName() + "\">\n");
         filewriter.write("\t\t\t<param name=\"midlet\" value=\"" + className + "\">\n");
         if (device.getDescriptorLocation() != null) {
            filewriter.write("\t\t\t<param name=\"device\" value=\"" + device.getDescriptorLocation() + "\">\n");
         }

         filewriter.write("\t\t</applet>\n");
         filewriter.write("\t</body>\n");
         filewriter.write("</html>\n");
      } finally {
         IOUtils.closeQuietly(filewriter);
      }
   }

   public static void createMidlet(URL midletInputUrl, File midletOutputFile) {
      JarInputStream jarinputstream = null;
      JarInputStream jarinputstream1 = null;
      JarOutputStream jaroutputstream = null;
      InstrumentationConfig instrumentationconfig;
      (instrumentationconfig = new InstrumentationConfig()).setEnhanceThreadCreation(true);

      try {
         Manifest manifest;
         if ((manifest = (jarinputstream = new JarInputStream(midletInputUrl.openStream())).getManifest()) == null) {
            jaroutputstream = new JarOutputStream(new FileOutputStream(midletOutputFile));
         } else {
            jaroutputstream = new JarOutputStream(new FileOutputStream(midletOutputFile), manifest);
         }

         byte[] abyte = new byte[1024];

         JarEntry jarentry;
         while ((jarentry = jarinputstream.getNextJarEntry()) != null) {
            if (!jarentry.isDirectory()) {
               String s = jarentry.getName();
               int i = 0;
               int j = abyte.length;

               while ((j = jarinputstream.read(abyte, i, j)) > 0) {
                  i += j;
                  j = 1024;
                  if (i + 1024 > abyte.length) {
                     byte[] abyte1 = new byte[i + 1024];
                     System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
                     abyte = abyte1;
                  }
               }

               byte[] abyte2 = abyte;
               j = i;
               if (s.endsWith(".class")) {
                  j = (abyte2 = ClassPreprocessor.instrument(new ByteArrayInputStream(abyte, 0, i), instrumentationconfig)).length;
               }

               jaroutputstream.putNextEntry(new JarEntry(s));
               jaroutputstream.write(abyte2, 0, j);
            }
         }

         URL url;
         if ((
               url = (class$org$microemu$app$util$AppletProducer == null
                     ? (class$org$microemu$app$util$AppletProducer = class$("org.microemu.app.util.AppletProducer"))
                     : class$org$microemu$app$util$AppletProducer)
                  .getResource("/microemu-injected.jar")
            )
            == null) {
            Logger.error("Cannot find microemu-injected.jar resource in classpath");
            return;
         }

         jarinputstream1 = new JarInputStream(url.openStream());

         while ((jarentry = jarinputstream1.getNextJarEntry()) != null) {
            if (jarentry.getName().equals("org/microemu/Injected.class")) {
               jaroutputstream.putNextEntry(new JarEntry(jarentry.getName()));

               int k;
               while ((k = jarinputstream1.read(abyte)) > 0) {
                  jaroutputstream.write(abyte, 0, k);
               }
            }
         }
      } catch (FileNotFoundException filenotfoundexception) {
         throw new RuntimeException(filenotfoundexception);
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      } finally {
         IOUtils.closeQuietly(jarinputstream);
         IOUtils.closeQuietly(jarinputstream1);
         IOUtils.closeQuietly(jaroutputstream);
      }
   }

   public static void main(String[] args) {
      String s = null;
      File file1 = null;
      File file2 = null;
      File file3 = null;
      File file4 = null;
      File file5 = null;
      File file6 = null;
      File file7 = null;
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < args.length; i++) {
         arraylist.add(args[i]);
      }

      Iterator iterator = arraylist.iterator();

      while (iterator.hasNext()) {
         String s1 = (String)iterator.next();
         iterator.remove();
         if (s1.equals("--help") || s1.equals("-help")) {
            System.out
               .println(
                  "--midletClass {midlet class name} \n--appletInput {emulator applet jar input file} \n--deviceInput {device jar input file} \n--midletInput {midlet jar input file} \n--htmlOutput {html output file} \n--appletOutput {emulator applet jar output file} \n--deviceOutput {device jar output file} \n--midletOutput {midlet jar output file}"
               );
            System.exit(0);
         } else if (s1.equals("--midletClass")) {
            s = (String)iterator.next();
            iterator.remove();
         } else if (s1.equals("--appletInput")) {
            file1 = new File((String)iterator.next());
            iterator.remove();
         } else if (s1.equals("--deviceInput")) {
            file2 = new File((String)iterator.next());
            iterator.remove();
         } else if (s1.equals("--midletInput")) {
            file3 = new File((String)iterator.next());
            iterator.remove();
         } else if (s1.equals("--htmlOutput")) {
            file4 = new File((String)iterator.next());
            iterator.remove();
         } else if (s1.equals("--appletOutput")) {
            file5 = new File((String)iterator.next());
            iterator.remove();
         } else if (s1.equals("--deviceOutput")) {
            file6 = new File((String)iterator.next());
            iterator.remove();
         } else if (s1.equals("--midletOutput")) {
            file7 = new File((String)iterator.next());
            iterator.remove();
         }
      }

      if (s == null || file1 == null || file2 == null || file3 == null || file4 == null || file5 == null || file6 == null || file7 == null) {
         System.out
            .println(
               "--midletClass {midlet class name} \n--appletInput {emulator applet jar input file} \n--deviceInput {device jar input file} \n--midletInput {midlet jar input file} \n--htmlOutput {html output file} \n--appletOutput {emulator applet jar output file} \n--deviceOutput {device jar output file} \n--midletOutput {midlet jar output file}"
            );
         System.exit(0);
      }

      try {
         DeviceImpl deviceimpl = null;
         String s2 = null;
         Enumeration enumeration = new JarFile(file2).entries();

         while (enumeration.hasMoreElements()) {
            String s3;
            if (((s3 = ((JarEntry)enumeration.nextElement()).getName()).toLowerCase().endsWith(".xml") || s3.toLowerCase().endsWith("device.txt"))
               && !s3.toLowerCase().startsWith("meta-inf")) {
               s2 = s3;
               break;
            }
         }

         if (s2 != null) {
            AppletProducerEmulatorContext appletproduceremulatorcontext = new AppletProducerEmulatorContext();
            URL[] aurl;
            (aurl = new URL[1])[0] = file2.toURI().toURL();
            ExtensionsClassLoader extensionsclassloader = new ExtensionsClassLoader(aurl, aurl.getClass().getClassLoader());
            deviceimpl = DeviceImpl.create(
               appletproduceremulatorcontext,
               extensionsclassloader,
               s2,
               class$org$microemu$device$j2se$J2SEDevice == null
                  ? (class$org$microemu$device$j2se$J2SEDevice = class$("org.microemu.device.j2se.J2SEDevice"))
                  : class$org$microemu$device$j2se$J2SEDevice
            );
         }

         if (deviceimpl == null) {
            System.out.println("Error parsing device package: " + s2);
            System.exit(0);
         }

         createHtml(file4, deviceimpl, s, file7, file5, file6);
         createMidlet(file3.toURI().toURL(), file7);
         IOUtils.copyFile(file1, file5);
         IOUtils.copyFile(file2, file6);
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }

      System.exit(0);
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
