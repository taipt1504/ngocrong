package org.microemu.device.impl;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public final class ButtonName {
   public static Map altNames = new HashMap();
   public static final ButtonName SOFT1 = new ButtonName();
   public static final ButtonName SOFT2 = new ButtonName();
   public static final ButtonName SOFT3 = new ButtonName();
   public static final ButtonName SELECT = new ButtonName("SEL");
   public static final ButtonName UP = new ButtonName("U");
   public static final ButtonName DOWN = new ButtonName("D");
   public static final ButtonName LEFT = new ButtonName("L");
   public static final ButtonName RIGHT = new ButtonName("R");
   public static final ButtonName BACK_SPACE = new ButtonName();
   public static final ButtonName DELETE = new ButtonName();
   public static final ButtonName KEY_NUM0 = new ButtonName("0");
   public static final ButtonName KEY_NUM1 = new ButtonName("1");
   public static final ButtonName KEY_NUM2 = new ButtonName("2");
   public static final ButtonName KEY_NUM3 = new ButtonName("3");
   public static final ButtonName KEY_NUM4 = new ButtonName("4");
   public static final ButtonName KEY_NUM5 = new ButtonName("5");
   public static final ButtonName KEY_NUM6 = new ButtonName("6");
   public static final ButtonName KEY_NUM7 = new ButtonName("7");
   public static final ButtonName KEY_NUM8 = new ButtonName("8");
   public static final ButtonName KEY_NUM9 = new ButtonName("9");
   public static final ButtonName KEY_STAR = new ButtonName(new String[]{"*", "STAR", "ASTERISK"});
   public static final ButtonName KEY_POUND = new ButtonName(new String[]{"#", "POUND"});
   public static Class class$org$microemu$device$impl$ButtonName;
   public String name = "n/a";

   @Override
   public final String toString() {
      return this.name;
   }

   static {
      Field[] object = null;

      try {
         object = (class$org$microemu$device$impl$ButtonName == null
               ? (class$org$microemu$device$impl$ButtonName = class$("org.microemu.device.impl.ButtonName"))
               : class$org$microemu$device$impl$ButtonName)
            .getDeclaredFields();
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }

      for (int i = 0; i < object.length; i++) {
         try {
            if (object[i].getType()
               == (
                  class$org$microemu$device$impl$ButtonName == null
                     ? (class$org$microemu$device$impl$ButtonName = class$("org.microemu.device.impl.ButtonName"))
                     : class$org$microemu$device$impl$ButtonName
               )) {
               try {
                  ((ButtonName)object[i].get(null)).name = object[i].getName();
               } catch (IllegalAccessException illegalaccessexception) {
               }
            }
         } catch (Throwable throwable1) {
            throw new RuntimeException(throwable1);
         }
      }
   }

   public final String getName() {
      return this.name;
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public ButtonName(String[] names) {
      for (int i = 0; i < names.length; i++) {
         altNames.put(names[i], this);
      }
   }

   public ButtonName(String altName) {
      altNames.put(altName, this);
   }

   public ButtonName() {
   }

   public static ButtonName getButtonName(String functionName) {
      String s = functionName.toUpperCase();

      try {
         Field field;
         if ((field = (class$org$microemu$device$impl$ButtonName == null
                     ? (class$org$microemu$device$impl$ButtonName = class$("org.microemu.device.impl.ButtonName"))
                     : class$org$microemu$device$impl$ButtonName)
                  .getField(s))
               .getType()
            == (
               class$org$microemu$device$impl$ButtonName == null
                  ? (class$org$microemu$device$impl$ButtonName = class$("org.microemu.device.impl.ButtonName"))
                  : class$org$microemu$device$impl$ButtonName
            )) {
            return (ButtonName)field.get(null);
         }
      } catch (NoSuchFieldException nosuchfieldexception) {
      } catch (Throwable throwable) {
      }

      ButtonName buttonname;
      if ((buttonname = (ButtonName)altNames.get(s)) == null) {
         (buttonname = new ButtonName()).name = functionName;
      }

      return buttonname;
   }
}
