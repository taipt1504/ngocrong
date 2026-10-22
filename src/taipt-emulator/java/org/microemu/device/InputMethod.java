package org.microemu.device;

public abstract class InputMethod {
   public static final int INPUT_NONE = 0;
   public static final int INPUT_ABC_LOWER = 3;
   public static final int INPUT_123 = 1;
   public static final int INPUT_ABC_UPPER = 2;
   public int inputMode = 0;
   public InputMethodListener inputMethodListener = null;
   public int maxSize;

   public void setInputMethodListener(InputMethodListener l) {
      this.inputMethodListener = l;
      switch (l.getConstraints() & 65535) {
         case 0:
         case 1:
         case 4:
            this.setInputMode(3);
            return;
         case 2:
         case 3:
         case 5:
            this.setInputMode(1);
      }
   }

   public void setMaxSize(int newMaxSize) {
      this.maxSize = newMaxSize;
   }

   public int getInputMode() {
      return this.inputMode;
   }

   public void setInputMode(int mode) {
      this.inputMode = mode;
   }

   public InputMethodListener getInputMethodListener() {
      return this.inputMethodListener;
   }

   public abstract void dispose();

   public void removeInputMethodListener(InputMethodListener l) {
      if (l == this.inputMethodListener) {
         this.inputMethodListener = null;
         this.setInputMode(0);
      }
   }

   public abstract String getKeyName(int keyCode);

   public abstract int getKeyCode(int gameAction) throws Throwable;

   public static boolean validate(String text, int constraints) {
      switch (constraints & 65535) {
         case 0:
         case 1:
         case 3:
         case 4:
         default:
            break;
         case 2:
            if (text != null && text.length() > 0 && !text.equals("-")) {
               try {
                  Integer.parseInt(text);
               } catch (NumberFormatException numberformatexception1) {
                  return false;
               }
            }
            break;
         case 5:
            if (text != null && text.length() > 0 && !text.equals("-")) {
               try {
                  Double.valueOf(text);
               } catch (NumberFormatException numberformatexception) {
                  return false;
               }
            }
      }

      return true;
   }

   public abstract int getGameAction(int keyCode);
}
