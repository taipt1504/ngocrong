package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.ui.swing.ExtensionFileFilter;

public final class MainStartCaptureListener implements ActionListener {
   public final Main main;

   public MainStartCaptureListener(Main mainFrame) {
      this.main = mainFrame;
   }

   @Override
   public final void actionPerformed(ActionEvent e) {
      if (Main.getCaptureFileChooser(this.main) == null) {
         ExtensionFileFilter extensionfilefilter;
         (extensionfilefilter = new ExtensionFileFilter("GIF files")).addExtension("gif");
         Main.setCaptureFileChooser(this.main, new JFileChooser());
         Main.getCaptureFileChooser(this.main).setFileFilter(extensionfilefilter);
         Main.getCaptureFileChooser(this.main).setDialogTitle("Capture to GIF File...");
         Main.getCaptureFileChooser(this.main).setCurrentDirectory(new File(Config.getRecentDirectory("recentCaptureDirectory")));
      }

      if (Main.getCaptureFileChooser(this.main).showSaveDialog(this.main) == 0) {
         Config.setRecentDirectory("recentCaptureDirectory", Main.getCaptureFileChooser(this.main).getCurrentDirectory().getAbsolutePath());
         String s;
         if (!(s = Main.getCaptureFileChooser(this.main).getSelectedFile().getName()).toLowerCase().endsWith(".gif") && s.indexOf(46) == -1) {
            s = s + ".gif";
         }

         File file1 = new File(Main.getCaptureFileChooser(this.main).getSelectedFile().getParentFile(), s);
         if (file1.exists() && JOptionPane.showConfirmDialog(this.main, "Override the file:" + file1 + "?", "Question?", 0, 3) == 1) {
            return;
         }

         Main.setEncoder(this.main, new AnimatedGifEncoder());
         Main.getEncoder(this.main).start(file1.getAbsolutePath());
         Main.getMenuStartCapture(this.main).setEnabled(false);
         Main.getMenuStopCapture(this.main).setEnabled(true);
         this.main.getActiveDisplayComponent().addDisplayRepaintListener(new MainCaptureRepaintListener(this));
      }
   }
}
