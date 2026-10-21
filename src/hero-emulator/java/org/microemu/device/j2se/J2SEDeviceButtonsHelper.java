package org.microemu.device.j2se;

import emu.J2SEDeviceButtonsHelper_DeviceInformation;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.log.Logger;

public class J2SEDeviceButtonsHelper {
   public static Map devices = new WeakHashMap();
   public static Class class$org$microemu$device$j2se$J2SEDeviceButtonsHelper;

   public static J2SEDeviceButtonsHelper_DeviceInformation getDeviceInformation() throws Throwable {
      Device device = DeviceFactory.getDevice();
      synchronized (class$org$microemu$device$j2se$J2SEDeviceButtonsHelper == null
         ? (class$org$microemu$device$j2se$J2SEDeviceButtonsHelper = class$("org.microemu.device.j2se.J2SEDeviceButtonsHelper"))
         : class$org$microemu$device$j2se$J2SEDeviceButtonsHelper) {
         J2SEDeviceButtonsHelper_DeviceInformation j2sedevicebuttonshelper_deviceinformation;
         if ((j2sedevicebuttonshelper_deviceinformation = (J2SEDeviceButtonsHelper_DeviceInformation)devices.get(device)) == null) {
            j2sedevicebuttonshelper_deviceinformation = new J2SEDeviceButtonsHelper_DeviceInformation((byte)0);
            boolean flag = false;
            Enumeration enumeration = device.getButtons().elements();

            while (enumeration.hasMoreElements()) {
               J2SEButton j2sebutton;
               int[] aint = (j2sebutton = (J2SEButton)enumeration.nextElement()).getKeyboardKeyCodes();

               for (int i = 0; i < aint.length; i++) {
                  j2sedevicebuttonshelper_deviceinformation.keyboardKeyCodes.put(new Integer(aint[i]), j2sebutton);
               }

               char[] achar = j2sebutton.getKeyboardCharCodes();

               for (int j = 0; j < achar.length; j++) {
                  j2sedevicebuttonshelper_deviceinformation.keyboardCharCodes.put(new Integer(achar[j]), j2sebutton);
               }

               j2sedevicebuttonshelper_deviceinformation.functions.put(j2sebutton.getFunctionalName(), j2sebutton);
               if (j2sebutton.isModeChange()) {
                  flag = true;
               }
            }

            if (!flag) {
               J2SEButton j2sebutton1;
               if ((j2sebutton1 = (J2SEButton)j2sedevicebuttonshelper_deviceinformation.functions.get(ButtonName.KEY_POUND)) != null) {
                  j2sebutton1.modeChange = true;
               } else {
                  Logger.warn("Device has no ModeChange and POUND buttons");
               }
            }

            if (j2sedevicebuttonshelper_deviceinformation.functions.get(ButtonName.DELETE) == null) {
               device.getButtons().add(new J2SEButton(ButtonName.DELETE));
            }

            if (j2sedevicebuttonshelper_deviceinformation.functions.get(ButtonName.BACK_SPACE) == null) {
               device.getButtons().add(new J2SEButton(ButtonName.BACK_SPACE));
            }

            j2sedevicebuttonshelper_deviceinformation = j2sedevicebuttonshelper_deviceinformation;
         }

         return j2sedevicebuttonshelper_deviceinformation;
      }
   }

   public static SoftButton getSoftButton(MouseEvent ev) {
      Iterator iterator = DeviceFactory.getDevice().getSoftButtons().iterator();

      while (iterator.hasNext()) {
         SoftButton softbutton;
         Rectangle rectangle;
         if ((softbutton = (SoftButton)iterator.next()).isVisible()
            && (rectangle = softbutton.getPaintable()) != null
            && rectangle.contains(ev.getX(), ev.getY())) {
            return softbutton;
         }
      }

      return null;
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static J2SEButton getButton(ButtonName functionalName) throws Throwable {
      return (J2SEButton)getDeviceInformation().functions.get(functionalName);
   }

   public static J2SEButton getSkinButton(MouseEvent ev) {
      Enumeration enumeration = DeviceFactory.getDevice().getButtons().elements();

      while (enumeration.hasMoreElements()) {
         J2SEButton j2sebutton;
         if ((j2sebutton = (J2SEButton)enumeration.nextElement()).getShape() != null && j2sebutton.getShape().contains(ev.getX(), ev.getY())) {
            return j2sebutton;
         }
      }

      return null;
   }

   public static J2SEButton getButton(KeyEvent ev) throws Throwable {
      J2SEDeviceButtonsHelper_DeviceInformation j2sedevicebuttonshelper_deviceinformation;
      J2SEButton j2sebutton;
      return (j2sebutton = (J2SEButton)(j2sedevicebuttonshelper_deviceinformation = getDeviceInformation()).keyboardCharCodes.get(new Integer(ev.getKeyChar())))
            != null
         ? j2sebutton
         : (J2SEButton)j2sedevicebuttonshelper_deviceinformation.keyboardKeyCodes.get(new Integer(ev.getKeyCode()));
   }
}
