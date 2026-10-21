package org.microemu.device.j2se;

import emu.J2SEButtonDefaultKeyCodes_KeyInformation;
import java.util.HashMap;
import java.util.Map;
import org.microemu.device.impl.ButtonName;

public class J2SEButtonDefaultKeyCodes {
   public static Map codes = new HashMap();
   public static Map backwardCompatibleNames = new HashMap();

   public static ButtonName getBackwardCompatibleName(int keyboardKey) {
      return (ButtonName)backwardCompatibleNames.get(keyboardKey);
   }

   static {
      code(ButtonName.SOFT1, 112);
      code(ButtonName.SOFT2, 113);
      code(ButtonName.SELECT, 10);
      code(ButtonName.UP, 38, 224);
      code(ButtonName.DOWN, 40, 225);
      code(ButtonName.LEFT, 37, 226);
      code(ButtonName.RIGHT, 39, 227);
      code(ButtonName.BACK_SPACE, 8);
      code(ButtonName.DELETE, 12, 127);
      code(ButtonName.KEY_NUM0, 48, 96).charCodes = "0";
      code(ButtonName.KEY_NUM1, 49, 97).charCodes = "1";
      code(ButtonName.KEY_NUM2, 50, 98).charCodes = "2";
      code(ButtonName.KEY_NUM3, 51, 99).charCodes = "3";
      code(ButtonName.KEY_NUM4, 52, 100).charCodes = "4";
      code(ButtonName.KEY_NUM5, 53, 101).charCodes = "5";
      code(ButtonName.KEY_NUM6, 54, 102).charCodes = "6";
      code(ButtonName.KEY_NUM7, 55, 103).charCodes = "7";
      code(ButtonName.KEY_NUM8, 56, 104).charCodes = "8";
      code(ButtonName.KEY_NUM9, 57, 105).charCodes = "9";
      code(ButtonName.KEY_STAR, 106, 151).charCodes = "*";
      code(ButtonName.KEY_POUND, 31, 109).charCodes = "#";
   }

   public static J2SEButtonDefaultKeyCodes_KeyInformation code(ButtonName name, int code1, int code2) {
      J2SEButtonDefaultKeyCodes_KeyInformation j2sebuttondefaultkeycodes_keyinformation;
      (j2sebuttondefaultkeycodes_keyinformation = new J2SEButtonDefaultKeyCodes_KeyInformation((byte)0)).keyCodes = new int[]{code1, code2};
      codes.put(name, j2sebuttondefaultkeycodes_keyinformation);
      backwardCompatibleNames.put(code1, name);
      return j2sebuttondefaultkeycodes_keyinformation;
   }

   public static String getCharCodes(ButtonName name) {
      J2SEButtonDefaultKeyCodes_KeyInformation j2sebuttondefaultkeycodes_keyinformation;
      return (j2sebuttondefaultkeycodes_keyinformation = (J2SEButtonDefaultKeyCodes_KeyInformation)codes.get(name)) == null
         ? ""
         : j2sebuttondefaultkeycodes_keyinformation.charCodes;
   }

   public static int[] getKeyCodes(ButtonName name) {
      J2SEButtonDefaultKeyCodes_KeyInformation j2sebuttondefaultkeycodes_keyinformation;
      return (j2sebuttondefaultkeycodes_keyinformation = (J2SEButtonDefaultKeyCodes_KeyInformation)codes.get(name)) == null
         ? new int[0]
         : j2sebuttondefaultkeycodes_keyinformation.keyCodes;
   }

   public static J2SEButtonDefaultKeyCodes_KeyInformation code(ButtonName name, int code) {
      J2SEButtonDefaultKeyCodes_KeyInformation j2sebuttondefaultkeycodes_keyinformation;
      (j2sebuttondefaultkeycodes_keyinformation = new J2SEButtonDefaultKeyCodes_KeyInformation((byte)0)).keyCodes = new int[]{code};
      codes.put(name, j2sebuttondefaultkeycodes_keyinformation);
      backwardCompatibleNames.put(code, name);
      return j2sebuttondefaultkeycodes_keyinformation;
   }
}
