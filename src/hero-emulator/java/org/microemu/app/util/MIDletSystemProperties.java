package org.microemu.app.util;

import emu.MIDletSystemPropertiesGetPropertyAction;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.Map.Entry;
import org.microemu.device.Device;
import org.microemu.log.Logger;

public class MIDletSystemProperties {
   public static boolean applyToJavaSystemProperties = true;
   public static final Map props = new HashMap();
   public static final Map permissions = new HashMap();
   public static boolean wanrOnce = true;
   public static boolean initialized = false;
   public static Map systemPropertiesPreserve;
   public static List systemPropertiesDevice;
   public static AccessControlContext acc;

   public static void initContext() {
      acc = AccessController.getContext();
   }

   public static String getSystemPropertySecure(String key) {
      try {
         return (String) (AccessController.doPrivileged(new MIDletSystemPropertiesGetPropertyAction(key), acc));
      } catch (Throwable throwable) {
         return null;
      }
   }

   public static void setProperties(Map properties) {
      initOnce();
      Iterator iterator = properties.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         setProperty((String)(entry = (Entry)iterator.next()).getKey(), (String)entry.getValue());
      }
   }

   public static int getPermission(String permission) {
      Integer integer;
      return (integer = (Integer)permissions.get(permission)) == null ? -1 : integer;
   }

   public static void setPermission(String permission, int value) {
      permissions.put(permission, value);
   }

   public static String clearProperty(String key) {
      if (applyToJavaSystemProperties) {
         try {
            System.getProperties().remove(key);
         } catch (SecurityException securityexception) {
            if (wanrOnce) {
               wanrOnce = false;
               Logger.error("Cannot update Java System.Properties", securityexception);
            }
         }
      }

      return (String)props.remove(key);
   }

   public static String getSystemProperty(String key) {
      try {
         return acc != null ? getSystemPropertySecure(key) : System.getProperty(key);
      } catch (SecurityException securityexception) {
         return null;
      }
   }

   public static String setProperty(String key, String value) {
      initOnce();
      if (applyToJavaSystemProperties) {
         try {
            if (value == null) {
               System.getProperties().remove(key);
            } else {
               System.setProperty(key, value);
            }
         } catch (SecurityException securityexception) {
            if (wanrOnce) {
               wanrOnce = false;
               Logger.error("Cannot update Java System.Properties", securityexception);
               Logger.debug("Continue ME2 operations with no updates to system Properties");
            }
         }
      }

      return (String) (props.put(key, value));
   }

   public static void initOnce() {
      if (!initialized) {
         initialized = true;
         setProperty("microedition.platform", "MicroEmulator");
         setProperty("microedition.encoding", getSystemProperty("file.encoding"));
      }
   }

   public static Set getPropertiesSet() {
      initOnce();
      return props.entrySet();
   }

   public static void setDevice(Device newDevice) {
      initOnce();
      if (systemPropertiesDevice != null) {
         Iterator iterator = systemPropertiesDevice.iterator();

         while (iterator.hasNext()) {
            clearProperty((String)iterator.next());
         }
      }

      if (systemPropertiesPreserve != null) {
         Iterator iterator1 = systemPropertiesPreserve.entrySet().iterator();

         while (iterator1.hasNext()) {
            Entry entry;
            setProperty((String)(entry = (Entry)iterator1.next()).getKey(), (String)entry.getValue());
         }
      }

      systemPropertiesDevice = new Vector();
      systemPropertiesPreserve = new HashMap();
      Iterator iterator2 = newDevice.getSystemProperties().entrySet().iterator();

      while (iterator2.hasNext()) {
         Entry entry1;
         String s = (String)(entry1 = (Entry)iterator2.next()).getKey();
         if (props.containsKey(s)) {
            systemPropertiesPreserve.put(s, props.get(s));
         } else {
            systemPropertiesDevice.add(s);
         }

         setProperty(s, (String)entry1.getValue());
      }
   }

   public static String getProperty(String key) {
      initOnce();
      if (props.containsKey(key)) {
         return (String)props.get(key);
      }

      String s = key.equals("microedition.locale") ? Locale.getDefault().getLanguage() : null;
      String s1 = s;
      if (s != null) {
         return s1;
      }

      try {
         return getSystemProperty(key);
      } catch (SecurityException securityexception) {
         return null;
      }
   }
}
