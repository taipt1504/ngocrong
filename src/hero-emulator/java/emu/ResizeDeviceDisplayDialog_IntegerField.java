package emu;

import javax.swing.JTextField;
import javax.swing.text.Document;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;

public final class ResizeDeviceDisplayDialog_IntegerField extends JTextField {
   public int minValue = 1;
   public int maxValue = 9999;

   public static int getMaxValue(ResizeDeviceDisplayDialog_IntegerField field) {
      return field.maxValue;
   }

   @Override
   public final Document createDefaultModel() {
      return new ResizeDeviceDisplayDialogIntegerFieldIntegerDocument(this);
   }

   public ResizeDeviceDisplayDialog_IntegerField(ResizeDeviceDisplayDialog dialog, int columns, int min, int max) {
      super(5);
   }

   public static int getMinValue(ResizeDeviceDisplayDialog_IntegerField field) {
      return field.minValue;
   }
}
