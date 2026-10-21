package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import javax.swing.JFileChooser;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.device.impl.DeviceImpl;

public final class SwingSelectDevicePanelAddListener implements ActionListener {
   public final SwingSelectDevicePanel this$0;
   public JFileChooser fileChooser;

   @Override
   public final void actionPerformed(ActionEvent e) {
      if (this.fileChooser == null) {
         this.fileChooser = new JFileChooser();
         ExtensionFileFilter extensionfilefilter;
         (extensionfilefilter = new ExtensionFileFilter("Device profile (*.jar, *.zip)")).addExtension("jar");
         extensionfilefilter.addExtension("zip");
         this.fileChooser.setFileFilter(extensionfilefilter);
      }

      if (this.fileChooser.showOpenDialog(this.this$0) == 0) {
         String s2 = null;
         URL[] aurl = new URL[1];
         ArrayList arraylist = new ArrayList();
         JarFile jarfile = null;
         boolean flag = false;

         label276: {
            try {
               flag = true;
               Manifest manifest;
               if ((manifest = (jarfile = new JarFile(this.fileChooser.getSelectedFile())).getManifest()) != null) {
                  s2 = manifest.getMainAttributes().getValue("Device-Name");
               }

               Enumeration enumeration = jarfile.entries();

               while (enumeration.hasMoreElements()) {
                  String s;
                  if (((s = ((JarEntry)enumeration.nextElement()).getName()).toLowerCase().endsWith(".xml") || s.toLowerCase().endsWith("device.txt"))
                     && !s.toLowerCase().startsWith("meta-inf")) {
                     arraylist.add(s);
                  }
               }

               aurl[0] = this.fileChooser.getSelectedFile().toURL();
               flag = false;
               break label276;
            } catch (IOException ioexception5) {
               Message.error("Error reading file: " + this.fileChooser.getSelectedFile().getName() + ", " + Message.getCauseMessage(ioexception5), ioexception5);
               flag = false;
            } finally {
               if (flag && jarfile != null) {
                  try {
                     jarfile.close();
                  } catch (IOException ioexception) {
                  }
               }
            }

            if (jarfile != null) {
               try {
                  jarfile.close();
                  return;
               } catch (IOException ioexception3) {
               }
            }

            return;
         }

         try {
            jarfile.close();
         } catch (IOException ioexception2) {
         }

         if (arraylist.size() == 0) {
            Message.error("Cannot find any device profile in file: " + this.fileChooser.getSelectedFile().getName());
         } else {
            if (arraylist.size() > 1) {
               s2 = null;
            }

            ClassLoader classloader = Common.createExtensionsClassLoader(aurl);
            HashMap hashmap = new HashMap();

            for (String s1 : (Iterable<String>) (Object) (arraylist)) {
               try {
                  hashmap.put(
                     s1,
                     DeviceImpl.create(
                        SwingSelectDevicePanel.getEmulatorContext(this.this$0),
                        classloader,
                        s1,
                        SwingSelectDevicePanel.class$org$microemu$device$j2se$J2SEDevice == null
                           ? (
                              SwingSelectDevicePanel.class$org$microemu$device$j2se$J2SEDevice = SwingSelectDevicePanel.class$(
                                 "org.microemu.device.j2se.J2SEDevice"
                              )
                           )
                           : SwingSelectDevicePanel.class$org$microemu$device$j2se$J2SEDevice
                     )
                  );
               } catch (IOException ioexception1) {
                  Message.error("Error parsing device profile, " + Message.getCauseMessage(ioexception1), ioexception1);
                  return;
               } catch (Throwable throwable) {
                  throw new RuntimeException(throwable);
               }
            }

            Enumeration enumeration1 = SwingSelectDevicePanel.getLsDevicesModel(this.this$0).elements();

            while (enumeration1.hasMoreElements()) {
               DeviceEntry deviceentry = (DeviceEntry)enumeration1.nextElement();
               if (hashmap.containsKey(deviceentry.getDescriptorLocation())) {
                  hashmap.remove(deviceentry.getDescriptorLocation());
               }
            }

            if (hashmap.size() == 0) {
               Message.info("Device profile already added");
            } else {
               try {
                  File file1;
                  if ((file1 = new File(Config.getConfigPath(), this.fileChooser.getSelectedFile().getName())).exists()) {
                     file1 = File.createTempFile("device", ".jar", Config.getConfigPath());
                  }

                  IOUtils.copyFile(this.fileChooser.getSelectedFile(), file1);
                  DeviceEntry deviceentry1 = null;

                  for (String s3 : (Iterable<String>) (Object) (hashmap.keySet())) {
                     org.microemu.device.Device device = (org.microemu.device.Device)hashmap.get(s3);
                     if (s2 != null) {
                        deviceentry1 = new DeviceEntry(s2, file1.getName(), s3, false);
                     } else {
                        deviceentry1 = new DeviceEntry(device.getName(), file1.getName(), s3, false);
                     }

                     SwingSelectDevicePanel.getLsDevicesModel(this.this$0).addElement(deviceentry1);
                     Config.addDeviceEntry(deviceentry1);
                  }

                  SwingSelectDevicePanel.getLsDevices(this.this$0).setSelectedValue(deviceentry1, true);
               } catch (IOException ioexception4) {
                  Message.error("Error adding device profile, " + Message.getCauseMessage(ioexception4), ioexception4);
               }
            }
         }
      }
   }

   public SwingSelectDevicePanelAddListener(SwingSelectDevicePanel panel) {
      this.this$0 = panel;
      this.fileChooser = null;
   }
}
