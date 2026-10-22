package org.microemu.device;

public interface InputMethodListener {
   String getText();

   void caretPositionChanged(InputMethodEvent event);

   void inputMethodTextChanged(InputMethodEvent event);

   int getConstraints();

   int getCaretPosition();
}
