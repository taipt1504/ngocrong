package org.microemu.device.j2se;

import java.util.Hashtable;
import java.util.StringTokenizer;
import org.microemu.device.impl.Button;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Shape;

public class J2SEButton implements Button {
   public static Class class$java$awt$event$KeyEvent;
   public int keyCode;
   public int[] keyboardKeys;
   public String name;
   public boolean modeChange;
   public Hashtable inputToChars;
   public String keyboardCharCodes;
   public ButtonName functionalName;
   public Shape shape;

   public boolean isChar(char c, int inputMode) {
      if (this.inputToChars == null) {
         return false;
      }

      c = Character.toLowerCase(c);
      char[] achar;
      if ((achar = this.getChars(inputMode)) != null) {
         for (int i = 0; i < achar.length; i++) {
            if (c == Character.toLowerCase(achar[i])) {
               return true;
            }
         }
      }

      return false;
   }

   public static int parseKeyboardKey(String keyName) {
      int i;
      try {
         i = (class$java$awt$event$KeyEvent == null ? (class$java$awt$event$KeyEvent = class$("java.awt.event.KeyEvent")) : class$java$awt$event$KeyEvent)
            .getField(keyName)
            .getInt(null);
      } catch (Throwable throwable) {
         try {
            i = Integer.parseInt(keyName);
         } catch (NumberFormatException numberformatexception) {
            i = -1;
         }
      }

      return i;
   }

   public int[] getKeyboardKeyCodes() {
      return this.keyboardKeys;
   }

   public J2SEButton(ButtonName buttonName) {
      this(20002, buttonName.getName(), (Shape)null, Integer.MIN_VALUE, (String)null, (String)null, (Hashtable)null, false);
   }

   public String getName() {
      return this.name;
   }

   public boolean isModeChange() {
      return this.modeChange;
   }

   public ButtonName getFunctionalName() {
      return this.functionalName;
   }

   public char[] getKeyboardCharCodes() {
      return this.keyboardCharCodes == null ? new char[0] : this.keyboardCharCodes.toCharArray();
   }

   public int getKeyboardKey() {
      return this.keyboardKeys.length == 0 ? 0 : this.keyboardKeys[0];
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public char[] getChars(int inputMode) {
      char[] achar = null;
      switch (inputMode) {
         case 1:
            achar = (char[])this.inputToChars.get("123");
            break;
         case 2:
            achar = (char[])this.inputToChars.get("ABC");
            break;
         case 3:
            achar = (char[])this.inputToChars.get("abc");
      }

      if (achar == null) {
         achar = (char[])this.inputToChars.get("common");
      }

      if (achar == null) {
         achar = new char[0];
      }

      return achar;
   }

   public int getKeyCode() {
      return this.keyCode;
   }

   public J2SEButton(
      int skinVersion,
      String buttonName,
      Shape buttonShape,
      int code,
      String keyboardKeyNames,
      String keyboardChars,
      Hashtable inputCharsMap,
      boolean isModeChange
   ) {
      this.name = buttonName;
      this.shape = buttonShape;
      if (skinVersion >= 20002) {
         this.functionalName = ButtonName.getButtonName(buttonName);
      } else {
         this.functionalName = J2SEButtonDefaultKeyCodes.getBackwardCompatibleName(parseKeyboardKey(keyboardKeyNames));
         if (this.functionalName == null) {
            this.functionalName = ButtonName.getButtonName(buttonName);
         }
      }

      J2SEButton j2sebutton;
      boolean flag;
      if (skinVersion >= 20002) {
         j2sebutton = this;
         flag = isModeChange;
      } else {
         j2sebutton = this;
         flag = this.functionalName == ButtonName.KEY_POUND;
      }

      j2sebutton.modeChange = flag;
      if (code == Integer.MIN_VALUE) {
         this.keyCode = ButtonDetaultDeviceKeyCodes.getKeyCode(this.functionalName);
      } else {
         this.keyCode = code;
      }

      if (keyboardKeyNames != null) {
         StringTokenizer stringtokenizer = new StringTokenizer(keyboardKeyNames, " ");

         while (stringtokenizer.hasMoreTokens()) {
            int i;
            if ((i = parseKeyboardKey(stringtokenizer.nextToken())) != -1) {
               if (this.keyboardKeys == null) {
                  this.keyboardKeys = new int[1];
               } else {
                  int[] aint = new int[this.keyboardKeys.length + 1];
                  System.arraycopy(this.keyboardKeys, 0, aint, 0, this.keyboardKeys.length);
                  this.keyboardKeys = aint;
               }

               this.keyboardKeys[this.keyboardKeys.length - 1] = i;
            }
         }
      }

      if (this.keyboardKeys == null || this.keyboardKeys.length == 0) {
         this.keyboardKeys = J2SEButtonDefaultKeyCodes.getKeyCodes(this.functionalName);
      }

      if (keyboardChars != null) {
         this.keyboardCharCodes = keyboardChars;
      } else {
         this.keyboardCharCodes = J2SEButtonDefaultKeyCodes.getCharCodes(this.functionalName);
      }

      this.inputToChars = inputCharsMap;
   }

   public Shape getShape() {
      return this.shape;
   }
}
