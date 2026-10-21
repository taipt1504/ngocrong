package emu;

import javax.microedition.lcdui.TextBox;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

public final class TextBoxInputMethodListener implements InputMethodListener {
   public final TextBox textBox;

   @Override
   public final String getText() {
      return this.textBox.getString();
   }

   @Override
   public final void inputMethodTextChanged(InputMethodEvent event) {
      this.textBox.tf.setCaretVisible(false);
      this.textBox.tf.setString(event.getText(), event.getCaret());
      this.textBox.repaint();
   }

   @Override
   public final int getCaretPosition() {
      return this.textBox.getCaretPosition();
   }

   @Override
   public final void caretPositionChanged(InputMethodEvent event) {
      this.textBox.setCaretPosition(event.getCaret());
      this.textBox.tf.setCaretVisible(true);
      this.textBox.repaint();
   }

   @Override
   public final int getConstraints() {
      return this.textBox.getConstraints();
   }

   public TextBoxInputMethodListener(TextBox targetTextBox) {
      this.textBox = targetTextBox;
   }
}
