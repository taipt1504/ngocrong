package org.microemu.app;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JCheckBoxMenuItem;

public final class MainScaledDisplayCloseListener extends WindowAdapter {
   public JCheckBoxMenuItem menuItem;

   @Override
   public final void windowClosing(WindowEvent event) {
      this.menuItem.setSelected(false);
   }

   public MainScaledDisplayCloseListener(MenuScaledDisplayListener displayListener, JCheckBoxMenuItem checkBoxItem) {
      this.menuItem = checkBoxItem;
   }
}
