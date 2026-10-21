package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.util.AppletProducer;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;

public final class MainSaveForWebListener implements ActionListener {
   public Main main;

   public MainSaveForWebListener(Main mainFrame) {
      this.main = mainFrame;
   }

   public boolean allowOverride(File file) {
      return !file.exists() || JOptionPane.showConfirmDialog(this.main, "Override the file:" + file + "?", "Question?", 0, 3) != 1;
   }

   @Override
   public final void actionPerformed(ActionEvent e) {
      if (Main.getSaveForWebChooser(this.main) == null) {
         ExtensionFileFilter extensionfilefilter;
         (extensionfilefilter = new ExtensionFileFilter("HTML files")).addExtension("html");
         Main.setSaveForWebChooser(this.main, new JFileChooser());
         Main.getSaveForWebChooser(this.main).setFileFilter(extensionfilefilter);
         Main.getSaveForWebChooser(this.main).setDialogTitle("Save for Web...");
         Main.getSaveForWebChooser(this.main).setCurrentDirectory(new File(Config.getRecentDirectory("recentSaveForWebDirectory")));
      }

      if (Main.getSaveForWebChooser(this.main).showSaveDialog(this.main) == 0) {
         Config.setRecentDirectory("recentSaveForWebDirectory", Main.getSaveForWebChooser(this.main).getCurrentDirectory().getAbsolutePath());
         File file6 = Main.getSaveForWebChooser(this.main).getSelectedFile().getParentFile();
         String s;
         if (!(s = Main.getSaveForWebChooser(this.main).getSelectedFile().getName()).toLowerCase().endsWith(".html") && s.indexOf(46) == -1) {
            s = s + ".html";
         }

         String s1 = MIDletClassLoader.getClassResourceName(this.getClass().getName());
         String s2;
         int i = (s2 = this.getClass().getClassLoader().getResource(s1).getPath()).indexOf(58);
         s1 = s2.substring(i + 1, s2.length() - s1.length());
         File file1 = new File(new File(s1).getParent(), "lib");
         if (!(file1 = new File(file1, "microemu-javase-applet.jar")).exists()) {
            file1 = null;
         }

         if (file1 == null) {
            ExtensionFileFilter extensionfilefilter1;
            (extensionfilefilter1 = new ExtensionFileFilter("JAR packages")).addExtension("jar");
            JFileChooser jfilechooser;
            (jfilechooser = new JFileChooser()).setFileFilter(extensionfilefilter1);
            jfilechooser.setDialogTitle("Select MicroEmulator applet jar package...");
            jfilechooser.setCurrentDirectory(new File(Config.getRecentDirectory("recentAppletJarDirectory")));
            if (jfilechooser.showOpenDialog(this.main) != 0) {
               return;
            }

            Config.setRecentDirectory("recentAppletJarDirectory", jfilechooser.getCurrentDirectory().getAbsolutePath());
            file1 = jfilechooser.getSelectedFile();
         }

         Iterator iterator;
         if (!(iterator = this.main.common.jad.getMidletEntries().iterator()).hasNext()) {
            Message.error("MIDlet Suite has no entries");
            return;
         }

         JadMidletEntry jadmidletentry = (JadMidletEntry)iterator.next();
         String s3 = this.main.common.jad.getJarURL();
         DeviceEntry deviceentry;
         if ((deviceentry = this.main.selectDevicePanel.getSelectedDeviceEntry()) != null
            && deviceentry.getDescriptorLocation().equals("org/microemu/device/default/device.xml")) {
            deviceentry = null;
         }

         File file2 = new File(file6, s);
         if (!this.allowOverride(file2)) {
            return;
         }

         File file3 = new File(file6, "microemu-javase-applet.jar");
         if (!this.allowOverride(file3)) {
            return;
         }

         File file4 = new File(file6, s3.substring(s3.lastIndexOf("/") + 1));
         if (!this.allowOverride(file4)) {
            return;
         }

         File file5 = null;
         if (deviceentry != null && deviceentry.getFileName() != null) {
            file5 = new File(file6, deviceentry.getFileName());
            if (!this.allowOverride(file5)) {
               return;
            }
         }

         try {
            AppletProducer.createHtml(file2, (DeviceImpl)DeviceFactory.getDevice(), jadmidletentry.getClassName(), file4, file3, file5);
            AppletProducer.createMidlet(new URL(s3), file4);
            IOUtils.copyFile(file1, file3);
            if (deviceentry != null && deviceentry.getFileName() != null) {
               IOUtils.copyFile(new File(Config.getConfigPath(), deviceentry.getFileName()), file5);
            }

            return;
         } catch (IOException ioexception) {
            Logger.error(ioexception);
         }
      }
   }
}
