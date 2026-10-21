package emu;

import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

public final class TextFieldInputMethodListener implements InputMethodListener {
   public final TextField textField;

   @Override
   public final int getConstraints() {
      return this.textField.getConstraints();
   }

   @Override
   public final void inputMethodTextChanged(InputMethodEvent event) {
      this.textField.setCaretVisible(false);
      this.textField.setString(event.getText(), event.getCaret());
      this.textField.repaint();
      if (this.textField.owner instanceof Form) {
         ((Form)this.textField.owner).fireItemStateListener();
      }
   }

   public TextFieldInputMethodListener(TextField field) {
      this.textField = field;
   }

   @Override
   public final void caretPositionChanged(InputMethodEvent event) {
      this.textField.setCaretPosition(event.getCaret());
      this.textField.setCaretVisible(true);
      this.textField.repaint();
   }

   @Override
   public final String getText() {
      return this.textField.getString();
   }

   @Override
   public final int getCaretPosition() {
      return this.textField.getCaretPosition();
   }
}
