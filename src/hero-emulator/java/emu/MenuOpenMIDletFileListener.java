package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.util.IOUtils;

public final class MenuOpenMIDletFileListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (Main.getFileChooser(this.main) == null) {
         ExtensionFileFilter extensionfilefilter;
         (extensionfilefilter = new ExtensionFileFilter("MIDlet files")).addExtension("jad");
         extensionfilefilter.addExtension("jar");
         Main.setFileChooser(this.main, new JFileChooser());
         Main.getFileChooser(this.main).setFileFilter(extensionfilefilter);
         Main.getFileChooser(this.main).setDialogTitle("Open MIDlet File...");
         Main.getFileChooser(this.main).setCurrentDirectory(new File(Config.getRecentDirectory("recentJadDirectory")));
      }

      if (Main.getFileChooser(this.main).showOpenDialog(this.main) == 0) {
         Config.setRecentDirectory("recentJadDirectory", Main.getFileChooser(this.main).getCurrentDirectory().getAbsolutePath());
         if (this.main.multiScreenPanel != null) {
            this.main.multiScreenPanel.loadGameToActive(Main.getFileChooser(this.main).getSelectedFile());
         } else {
            Common.openMIDletUrlAsync(IOUtils.getCanonicalFileURL(Main.getFileChooser(this.main).getSelectedFile()));
         }

         if (Main.getRecordStoreManagerDialog(this.main) != null) {
            Main.getRecordStoreManagerDialog(this.main).refresh();
         }
      }
   }

   public MenuOpenMIDletFileListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
