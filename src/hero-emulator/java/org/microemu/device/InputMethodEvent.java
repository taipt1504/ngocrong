package org.microemu.device;

public class InputMethodEvent {
   public static final int INPUT_METHOD_TEXT_CHANGED = 2;
   public static final int CARET_POSITION_CHANGED = 1;
   public int caret;
   public String text;

   public int getCaret() {
      return this.caret;
   }

   public String getText() {
      return this.text;
   }

   public InputMethodEvent(int type, int caretPosition, String inputText) {
      this.caret = caretPosition;
      this.text = inputText;
   }
}
