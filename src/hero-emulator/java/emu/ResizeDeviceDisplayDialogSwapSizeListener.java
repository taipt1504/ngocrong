package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;

public final class ResizeDeviceDisplayDialogSwapSizeListener implements ActionListener {
   public final ResizeDeviceDisplayDialog dialog;

   @Override
   public final void actionPerformed(ActionEvent e) {
      String s = ResizeDeviceDisplayDialog.getWidthField(this.dialog).getText();
      ResizeDeviceDisplayDialog.getWidthField(this.dialog).setText(ResizeDeviceDisplayDialog.getHeightField(this.dialog).getText());
      ResizeDeviceDisplayDialog.getHeightField(this.dialog).setText(s);
   }

   public ResizeDeviceDisplayDialogSwapSizeListener(ResizeDeviceDisplayDialog resizeDialog) {
      this.dialog = resizeDialog;
   }
}
