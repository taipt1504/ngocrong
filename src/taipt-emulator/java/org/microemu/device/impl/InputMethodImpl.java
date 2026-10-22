package org.microemu.device.impl;

import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

public abstract class InputMethodImpl extends InputMethod implements Runnable {
   public Button lastButton = null;
   public int lastButtonCharIndex = -1;
   public boolean cancel = false;
   public Thread t = new Thread(this, "InputMethodThread");
   public boolean resetKey;

   @Override
   public void dispose() {
      this.cancel = true;
      synchronized (this) {
         this.notify();
      }
   }

   @Override
   public void run() {
      while (!this.cancel) {
         try {
            this.resetKey = true;
            synchronized (this) {
               this.wait(1500L);
            }
         } catch (InterruptedException interruptedexception) {
         }

         synchronized (this) {
            int i;
            if (this.resetKey
               && this.lastButton != null
               && this.inputMethodListener != null
               && (i = this.inputMethodListener.getCaretPosition() + 1) <= this.inputMethodListener.getText().length()) {
               this.lastButton = null;
               this.lastButtonCharIndex = -1;
               InputMethodEvent inputmethodevent = new InputMethodEvent(1, i, this.inputMethodListener.getText());
               this.inputMethodListener.caretPositionChanged(inputmethodevent);
            }
         }
      }
   }

   public void pointerPressed(int x, int y) {
      if (DeviceFactory.getDevice().hasPointerEvents()) {
         MIDletAccess midletaccess = MIDletBridge.getMIDletAccess();
         if (midletaccess != null) {
            DisplayAccess displayaccess = midletaccess.getDisplayAccess();
            if (displayaccess != null) {
               displayaccess.pointerPressed(x, y);
            }
         }
      }
   }

   public void pointerDragged(int x, int y) {
      if (DeviceFactory.getDevice().hasPointerMotionEvents()) {
         MIDletAccess midletaccess = MIDletBridge.getMIDletAccess();
         if (midletaccess != null) {
            DisplayAccess displayaccess = midletaccess.getDisplayAccess();
            if (displayaccess != null) {
               displayaccess.pointerDragged(x, y);
            }
         }
      }
   }

   @Override
   public void setInputMethodListener(InputMethodListener l) {
      super.setInputMethodListener(l);
      this.lastButton = null;
      this.lastButtonCharIndex = -1;
   }

   public char[] filterInputMode(char[] chars) {
      if (chars == null) {
         return new char[0];
      }

      int i = this.getInputMode();
      char[] achar = new char[chars.length];
      int j = 0;
      int k = 0;

      while (j < chars.length) {
         if (i == 2) {
            achar[k] = Character.toUpperCase(chars[j]);
            k++;
         } else if (i == 3) {
            achar[k] = Character.toLowerCase(chars[j]);
            k++;
         } else if (i == 1 && (Character.isDigit(chars[j]) || chars[j] == '-' || chars[j] == '.')) {
            achar[k] = chars[j];
            k++;
         }

         j++;
      }

      if (j != k) {
         chars = new char[k];
         System.arraycopy(achar, 0, chars, 0, k);
         achar = chars;
      }

      return achar;
   }

   public char[] filterConstraints(char[] chars) {
      char[] achar = new char[chars.length];
      int i = 0;
      int j = 0;

      while (i < chars.length) {
         label46: {
            switch (this.inputMethodListener.getConstraints() & 65535) {
               case 0:
                  achar[j] = chars[i];
                  j++;
               case 1:
               case 3:
               default:
                  break label46;
               case 2:
                  if (Character.isDigit(chars[i]) || chars[i] == '-') {
                     achar[j] = chars[i];
                     j++;
                  }
                  break label46;
               case 4:
                  if (chars[i] == '\n') {
                     break label46;
                  }
                  break;
               case 5:
                  if (!Character.isDigit(chars[i]) && chars[i] != '-' && chars[i] != '.') {
                     break label46;
                  }
            }

            achar[j] = chars[i];
            j++;
         }

         i++;
      }

      if (i != j) {
         chars = new char[j];
         System.arraycopy(achar, 0, chars, 0, j);
         achar = chars;
      }

      return achar;
   }

   public void pointerReleased(int x, int y) {
      if (DeviceFactory.getDevice().hasPointerEvents()) {
         MIDletAccess midletaccess = MIDletBridge.getMIDletAccess();
         if (midletaccess != null) {
            DisplayAccess displayaccess = midletaccess.getDisplayAccess();
            if (displayaccess != null) {
               displayaccess.pointerReleased(x, y);
            }
         }
      }
   }

   public InputMethodImpl() {
      this.t.setDaemon(true);
      this.t.start();
   }

   public void insertText(String str) {
      if (str.length() > 0) {
         int i = this.inputMethodListener.getCaretPosition();
         String s = "";
         synchronized (this) {
            if (this.lastButton != null) {
               i++;
               this.lastButton = null;
               this.lastButtonCharIndex = -1;
            }

            if (i > 0) {
               s = s + this.inputMethodListener.getText().substring(0, i);
            }

            s = s + str;
            if (i < this.inputMethodListener.getText().length()) {
               s = s + this.inputMethodListener.getText().substring(i);
            }

            i += str.length();
         }

         if (!validate(s, this.inputMethodListener.getConstraints())) {
            return;
         }

         InputMethodEvent inputmethodevent = new InputMethodEvent(2, i, s);
         this.inputMethodListener.inputMethodTextChanged(inputmethodevent);
         inputmethodevent = new InputMethodEvent(1, i, s);
         this.inputMethodListener.caretPositionChanged(inputmethodevent);
      }
   }
}
