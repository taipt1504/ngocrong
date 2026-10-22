package org.microemu.app.ui.swing;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

public final class ResizeDeviceDisplayDialogIntegerFieldIntegerDocument extends PlainDocument {
   public final ResizeDeviceDisplayDialog_IntegerField integerField;

   @Override
   public final void insertString(int offset, String str, AttributeSet attributes) throws BadLocationException {
      if (str != null) {
         char[] achar = str.toCharArray();

         for (int i = 0; i < achar.length; i++) {
            if (!Character.isDigit(achar[i])) {
               return;
            }
         }

         String s = this.getText(0, this.getLength());
         super.insertString(offset, str, attributes);
         if ((offset = Integer.parseInt(this.getText(0, this.getLength()))) < ResizeDeviceDisplayDialog_IntegerField.getMinValue(this.integerField)
            | offset > ResizeDeviceDisplayDialog_IntegerField.getMaxValue(this.integerField)) {
            this.replace(0, this.getLength(), s, attributes);
         }
      }
   }

   public ResizeDeviceDisplayDialogIntegerFieldIntegerDocument(ResizeDeviceDisplayDialog_IntegerField field) {
      this.integerField = field;
   }
}
