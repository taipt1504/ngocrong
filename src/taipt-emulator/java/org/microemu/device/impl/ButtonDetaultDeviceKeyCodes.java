package org.microemu.device.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public abstract class ButtonDetaultDeviceKeyCodes {
   public static Map codes = new HashMap();
   public static Map gameActions = new HashMap();

   public static int getKeyCode(ButtonName name) {
      Integer integer;
      return (integer = (Integer)codes.get(name)) != null ? integer : 0;
   }

   static {
      code(ButtonName.SOFT1, -6);
      code(ButtonName.SOFT2, -7);
      code(ButtonName.SELECT, -5, 8);
      code(ButtonName.UP, -1, 1);
      code(ButtonName.DOWN, -2, 6);
      code(ButtonName.LEFT, -3, 2);
      code(ButtonName.RIGHT, -4, 5);
      code(ButtonName.BACK_SPACE, -8);
      code(ButtonName.KEY_NUM0, 48);
      code(ButtonName.KEY_NUM1, 49, 9);
      code(ButtonName.KEY_NUM2, 50);
      code(ButtonName.KEY_NUM3, 51, 10);
      code(ButtonName.KEY_NUM4, 52);
      code(ButtonName.KEY_NUM5, 53);
      code(ButtonName.KEY_NUM6, 54);
      code(ButtonName.KEY_NUM7, 55, 11);
      code(ButtonName.KEY_NUM8, 56);
      code(ButtonName.KEY_NUM9, 57, 12);
      code(ButtonName.KEY_STAR, 42);
      code(ButtonName.KEY_POUND, 35);
   }

   public static int getGameAction(ButtonName name) {
      Integer integer;
      return (integer = (Integer)gameActions.get(name)) != null ? integer : 0;
   }

   public static ButtonName getButtonNameByGameAction(int gameAction) {
      Integer integer = gameAction;
      if (gameActions.containsValue(integer)) {
         Iterator iterator = gameActions.entrySet().iterator();

         while (iterator.hasNext()) {
            Entry entry;
            if ((entry = (Entry)iterator.next()).getValue().equals(integer)) {
               return (ButtonName)entry.getKey();
            }
         }
      }

      throw new IllegalArgumentException("Illegal action " + gameAction);
   }

   public static void code(ButtonName name, int code) {
      codes.put(name, code);
   }

   public static void code(ButtonName name, int code, int gameAction) {
      code(name, code);
      gameActions.put(name, gameAction);
   }
}
