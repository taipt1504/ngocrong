package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.EmulatorSlotPanel;

public final class MainExitMIDletListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (this.main.multiScreenPanel != null && this.main.multiScreenPanel.getActiveSlot() != null) {
         this.main.multiScreenPanel.getActiveSlot().destroyCurrentMidlet();
         this.main.multiScreenPanel.getActiveSlot().setState(EmulatorSlotPanel.State.EMPTY);
      } else {
         this.main.common.startLauncher(MIDletBridge.getMIDletContext());
      }
   }

   public MainExitMIDletListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
