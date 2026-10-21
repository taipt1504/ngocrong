package org.microemu.app.ui.swing;

import emu.ResizeDeviceDisplayDialogSwapSizeListener;
import emu.ResizeDeviceDisplayDialog_IntegerField;
import javax.swing.JButton;
import javax.swing.JLabel;

public class ResizeDeviceDisplayDialog extends SwingDialogPanel {
   public ResizeDeviceDisplayDialog_IntegerField widthField = new ResizeDeviceDisplayDialog_IntegerField(this, 5, 1, 9999);
   public ResizeDeviceDisplayDialog_IntegerField heightField = new ResizeDeviceDisplayDialog_IntegerField(this, 5, 1, 9999);

   public static ResizeDeviceDisplayDialog_IntegerField getHeightField(ResizeDeviceDisplayDialog dialog) {
      return dialog.heightField;
   }

   public void setDeviceDisplaySize(int width, int height) {
      this.widthField.setText("" + width);
      this.heightField.setText("" + height);
   }

   public int getDeviceDisplayHeight() {
      return Integer.parseInt(this.heightField.getText());
   }

   public ResizeDeviceDisplayDialog() {
      this.add(new JLabel("Width:"));
      this.add(this.widthField);
      this.add(new JLabel("Height:"));
      this.add(this.heightField);
      JButton jbutton;
      (jbutton = new JButton("Swap")).addActionListener(new ResizeDeviceDisplayDialogSwapSizeListener(this));
      this.add(jbutton);
   }

   public int getDeviceDisplayWidth() {
      return Integer.parseInt(this.widthField.getText());
   }

   public static ResizeDeviceDisplayDialog_IntegerField getWidthField(ResizeDeviceDisplayDialog dialog) {
      return dialog.widthField;
   }
}
