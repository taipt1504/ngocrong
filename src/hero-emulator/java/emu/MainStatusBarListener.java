package emu;

import java.awt.Dimension;
import java.awt.FontMetrics;
import org.microemu.app.Main;
import org.microemu.app.ui.StatusBarListener;

public final class MainStatusBarListener implements StatusBarListener {
   public Main main;

   @Override
   public final void statusBarChanged(String text) {
      FontMetrics fontmetrics = Main.getStatusBar(this.main).getFontMetrics(Main.getStatusBar(this.main).getFont());
      Main.getStatusBar(this.main).setPreferredSize(new Dimension(fontmetrics.stringWidth(text), fontmetrics.getHeight()));
      Main.getStatusBar(this.main).setText(text);
   }

   public MainStatusBarListener(Main mainApp) {
      this.main = mainApp;
   }
}
