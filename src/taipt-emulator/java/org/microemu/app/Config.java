package org.microemu.app;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Vector;
import java.util.Map.Entry;
import javax.microedition.lcdui.Displayable;
import org.microemu.EmulatorContext;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.app.util.MRUList;
import org.microemu.app.util.MemoryManager;
import org.microemu.app.util.MidletURLReference;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.app.util.XMLElement;
import org.microemu.app.util.XMLParseException;
import org.microemu.device.impl.Rectangle;
import org.microemu.log.Logger;

public class Config {
   public static XMLElement configXml = new XMLElement();
   public static MRUList urlsMRU = new MRUList(MidletURLReference.class, "midlet");
   public static DeviceEntry defaultDevice;
   public static File meHome;
   public static DeviceEntry resizableDevice;
   public static EmulatorContext emulatorContext;
   public static String emulatorID;

   public static Rectangle getDeviceEntryDisplaySize(DeviceEntry entry) {
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("devices")) != null) {
         Enumeration enumeration = xmlelement.children.elements();

         while (enumeration.hasMoreElements()) {
            XMLElement xmlelement1;
            if ((xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("device")
               && xmlelement1.getChildString("descriptor", (String)null).equals(entry.getDescriptorLocation())
               && (xmlelement1 = xmlelement1.getChild("rectangle")) != null) {
               Rectangle rectangle;
               (rectangle = new Rectangle()).x = xmlelement1.getChildInteger("x", -1);
               rectangle.y = xmlelement1.getChildInteger("y", -1);
               rectangle.width = xmlelement1.getChildInteger("width", -1);
               rectangle.height = xmlelement1.getChildInteger("height", -1);
               return rectangle;
            }
         }
      }

      return null;
   }

   public static void setAutoSleepEnabled(boolean enabled) {
      XMLElement xmlelement = configXml.getChildOrNew("autoSleep");
      if (enabled) {
         xmlelement.setAttribute("enabled", "true");
      } else {
         xmlelement.setAttribute("enabled", "false");
      }

      saveConfig();
   }

   public static boolean isAutoSleepEnabled() {
      XMLElement xmlelement;
      return (xmlelement = configXml.getChild("autoSleep")) == null
         ? Displayable.enableAutoSleep
         : xmlelement.getBooleanAttribute("enabled", Displayable.enableAutoSleep);
   }

   public static void setTabCount(int tabCount) {
      if (tabCount < 1) {
         tabCount = 1;
      }

      XMLElement xmlelement = configXml.getChildOrNew("tabs");
      xmlelement.children.removeAllElements();
      xmlelement.attributes.clear();
      xmlelement.setAttribute("count", String.valueOf(tabCount));
      saveConfig();
   }

   public static File initMEHomePath() {
      try {
         File file1 = new File(System.getProperty("user.home") + "/.microemulator/");
         return emulatorID != null ? new File(file1, emulatorID) : file1;
      } catch (SecurityException securityexception) {
         Logger.error("Cannot access user.home", securityexception);
         return null;
      }
   }

   public static void loadConfigFile(String configFileName) {
      File file1 = new File(getConfigPath(), configFileName);
      if (file1.exists() && file1.length() != 0L) {
         FileInputStream fileinputstream = null;

         try {
            fileinputstream = new FileInputStream(file1);
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            byte[] abyte = new byte[4096];

            int i;
            while ((i = fileinputstream.read(abyte)) != -1) {
               bytearrayoutputstream.write(abyte, 0, i);
            }

            String s = new String(bytearrayoutputstream.toByteArray(), "UTF-8").trim();
            if (s.startsWith("\ufeff")) {
               s = s.substring(1).trim();
            }

            if (!s.isEmpty()) {
               XMLElement xmlelement = configXml = new XMLElement();
               xmlelement.parseFromReader(new StringReader(s), 1);
               return;
            }

            createDefaultConfigXml();
         } catch (XMLParseException | IOException xmlparseexception) {
            Logger.error(xmlparseexception);
            createDefaultConfigXml();
            return;
         } finally {
            IOUtils.closeQuietly(fileinputstream);
         }
      } else {
         createDefaultConfigXml();
      }
   }

   public static MRUList getUrlsMRU() {
      return urlsMRU;
   }

   public static void setWindow(String name, Rectangle window, boolean onStart) {
      XMLElement xmlelement = configXml.getChildOrNew("windows").getChildOrNew(name);
      if (onStart) {
         xmlelement.setAttribute("onstart", "true");
      } else {
         xmlelement.removeAttribute("onstart");
      }

      XMLElement xmlelement1 = xmlelement.getChildOrNew("x");
      String s = String.valueOf(window.x);
      xmlelement1.contents = s;
      xmlelement1 = xmlelement.getChildOrNew("y");
      s = String.valueOf(window.y);
      xmlelement1.contents = s;
      xmlelement1 = xmlelement.getChildOrNew("width");
      s = String.valueOf(window.width);
      xmlelement1.contents = s;
      xmlelement1 = xmlelement.getChildOrNew("height");
      s = String.valueOf(window.height);
      xmlelement1.contents = s;
      saveConfig();
   }

   public static void initSystemProperties() {
      Map map = null;
      Enumeration enumeration = configXml.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals("system-properties")) {
            map = new HashMap();
            Enumeration enumeration1 = xmlelement.children.elements();

            while (enumeration1.hasMoreElements()) {
               XMLElement xmlelement1;
               if ((xmlelement1 = (XMLElement)enumeration1.nextElement()).name.equals("system-property")) {
                  String s = "name";
                  String s1 = xmlelement1.getStringAttribute(s, (String)null);
                  s = "value";
                  map.put(s1, xmlelement1.getStringAttribute(s, (String)null));
               }
            }
         }
      }

      if (map == null) {
         (map = new Properties()).put("microedition.configuration", "CLDC-1.0");
         map.put("microedition.profiles", "MIDP-2.0");
         map.put("avetana.forceNativeLibrary", Boolean.TRUE.toString());
         XMLElement xmlelement3 = configXml.getChildOrNew("system-properties");

         for (Entry entry : (Iterable<Entry>) (Object) (map.entrySet())) {
            XMLElement xmlelement2;
            (xmlelement2 = xmlelement3.addChild("system-property")).setAttribute("value", (String)entry.getValue());
            xmlelement2.setAttribute("name", (String)entry.getKey());
         }

         saveConfig();
      }

      MIDletSystemProperties.setProperties(map);
   }

   public static void saveMemoryConfig() {
      XMLElement xmlelement = configXml.getChildOrNew("memory");
      xmlelement.children.removeAllElements();
      xmlelement.addChild("AUTOCLEAN", String.valueOf(MemoryManager.getInstance().isAutoClean()));
      xmlelement.addChild("THRESHOLD_MB", String.valueOf(MemoryManager.getInstance().getThresholdMB()));
      xmlelement.addChild("INTERVAL_MS", String.valueOf(MemoryManager.getInstance().getIntervalMs()));
      saveConfig();
   }

   public static void loadMemoryConfig() {
      XMLElement xmlelement = configXml.getChild("memory");
      if (xmlelement != null) {
         boolean flag = xmlelement.getChildString("AUTOCLEAN", "false").equalsIgnoreCase("true");
         int i = xmlelement.getChildInteger("THRESHOLD_MB", 150);
         String s = xmlelement.getChildString("INTERVAL_MS", "60000");
         long j = 60000L;

         try {
            j = Long.parseLong(s);
         } catch (NumberFormatException numberformatexception) {
         }

         MemoryManager.getInstance().setAutoClean(flag);
         MemoryManager.getInstance().setThresholdMB(i);
         MemoryManager.getInstance().setIntervalMs(j);
      }
   }

   public static String getTabViewMode() {
      XMLElement xmlelement = configXml.getChild("tabViewMode");
      return xmlelement != null && xmlelement.contents != null && !xmlelement.contents.trim().isEmpty() ? xmlelement.contents.trim().toUpperCase() : "TABBED";
   }

   public static String getRecordStoreManagerClassName() {
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("recordStoreManager")) == null) {
         return null;
      }

      String s = "class";
      return xmlelement.getStringAttribute(s, (String)null);
   }

   public static void createDefaultConfigXml() {
      XMLElement xmlelement = configXml = new XMLElement();
      String s = "config";
      xmlelement.name = s;
   }

   public static void addDeviceEntry(DeviceEntry entry) {
      Enumeration enumeration = getDeviceEntries().elements();

      while (enumeration.hasMoreElements()) {
         if (((DeviceEntry)enumeration.nextElement()).getDescriptorLocation().equals(entry.getDescriptorLocation())) {
            return;
         }
      }

      XMLElement xmlelement = configXml.getChildOrNew("devices").addChild("device");
      if (entry.isDefaultDevice()) {
         xmlelement.setAttribute("default", "true");
      }

      xmlelement.addChild("name", entry.getName());
      xmlelement.addChild("filename", entry.getFileName());
      xmlelement.addChild("descriptor", entry.getDescriptorLocation());
      saveConfig();
   }

   public static void saveConfig() {
      urlsMRU.save(configXml.getChildOrNew("files").getChildOrNew("recent"));
      File file1 = new File(getConfigPath(), "taiptdev_config.xml");
      getConfigPath().mkdirs();
      FileWriter filewriter = null;

      try {
         filewriter = new FileWriter(file1);
         configXml.write(filewriter);
         filewriter.close();
         return;
      } catch (IOException ioexception) {
         Logger.error(ioexception);
      } finally {
         IOUtils.closeQuietly(filewriter);
      }
   }

   public static Vector getDeviceEntries() {
      Vector vector = new Vector();
      if (defaultDevice == null) {
         defaultDevice = new DeviceEntry("Default device", (String)null, "org/microemu/device/default/device.xml", true, false);
      }

      defaultDevice.setDefaultDevice(true);
      vector.add(defaultDevice);
      if (resizableDevice == null) {
         addDeviceEntry(resizableDevice = new DeviceEntry("Resizable device", (String)null, "org/microemu/device/resizable/device.xml", true, false));
         addDeviceEntry(new DeviceEntry("TaiPT.DEV Gray", (String)null, "org/microemu/device/resizable/gray_device.xml", false, false));
         addDeviceEntry(new DeviceEntry("TaiPT.DEV Black", (String)null, "org/microemu/device/resizable/black_device.xml", false, false));
      }

      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("devices")) == null) {
         return vector;
      }

      Enumeration enumeration = xmlelement.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement1;
         if ((xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("device")) {
            boolean flag = false;
            String s = "default";
            if (xmlelement1.getStringAttribute(s, (String)null) != null) {
               s = "default";
               if (xmlelement1.getStringAttribute(s, (String)null).equals("true")) {
                  flag = true;
                  defaultDevice.setDefaultDevice(false);
               }
            }

            String s1 = xmlelement1.getChildString("name", (String)null);
            s = xmlelement1.getChildString("filename", (String)null);
            String s2 = xmlelement1.getChildString("class", (String)null);
            String s3;
            if ((s3 = xmlelement1.getChildString("descriptor", (String)null)) == null) {
               vector.add(new DeviceEntry(s1, s, flag, s2, emulatorContext));
            } else {
               vector.add(new DeviceEntry(s1, s, s3, flag));
            }
         }
      }

      return vector;
   }

   public static boolean isWindowOnStart(String name) {
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("windows")) == null) {
         return false;
      }

      XMLElement xmlelement1;
      return (xmlelement1 = xmlelement.getChild(name)) == null ? false : xmlelement1.getStringAttribute("onstart", "false").trim().toLowerCase().equals("true");
   }

   public static Map getExtensions() {
      HashMap hashmap = new HashMap();
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("extensions")) == null) {
         return hashmap;
      }

      Enumeration enumeration = xmlelement.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement1;
         String s;
         if ((xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("extension")
            && (s = xmlelement1.getChildString("className", (String)null)) != null) {
            HashMap hashmap1;
            (hashmap1 = new HashMap()).put("emulatorID", getEmulatorID());
            Enumeration enumeration1 = xmlelement1.children.elements();

            while (enumeration1.hasMoreElements()) {
               XMLElement xmlelement2;
               if ((xmlelement2 = (XMLElement)enumeration1.nextElement()).name.equals("properties")) {
                  Enumeration enumeration2 = xmlelement2.children.elements();

                  while (enumeration2.hasMoreElements()) {
                     XMLElement xmlelement3;
                     if ((xmlelement3 = (XMLElement)enumeration2.nextElement()).name.equals("property")) {
                        String s1 = "name";
                        String s2 = xmlelement3.getStringAttribute(s1, (String)null);
                        s1 = "value";
                        hashmap1.put(s2, xmlelement3.getStringAttribute(s1, (String)null));
                     }
                  }
               }
            }

            hashmap.put(s, hashmap1);
         }
      }

      return hashmap;
   }

   public static void setTabViewMode(String mode) {
      if (mode == null || mode.trim().isEmpty()) {
         mode = "TABBED";
      }

      XMLElement xmlelement = configXml.getChildOrNew("tabViewMode");
      xmlelement.contents = mode.trim().toUpperCase();
      saveConfig();
   }

   public static Rectangle getWindow(String name, Rectangle defaultWindow) {
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("windows")) == null) {
         return defaultWindow;
      }

      XMLElement xmlelement1;
      if ((xmlelement1 = xmlelement.getChild(name)) == null) {
         return defaultWindow;
      }

      Rectangle rectangle;
      (rectangle = new Rectangle()).x = xmlelement1.getChildInteger("x", defaultWindow.x);
      rectangle.y = xmlelement1.getChildInteger("y", defaultWindow.y);
      rectangle.width = xmlelement1.getChildInteger("width", defaultWindow.width);
      rectangle.height = xmlelement1.getChildInteger("height", defaultWindow.height);
      return rectangle;
   }

   public static void setRecordStoreManagerClassName(String className) {
      configXml.getChildOrNew("recordStoreManager").setAttribute("class", className);
      saveConfig();
   }

   public static void setRecentDirectory(String key, String recentJadDirectory) {
      configXml.getChildOrNew("files").getChildOrNew(key).contents = recentJadDirectory;
      saveConfig();
   }

   public static void setEmulatorID(String id) {
      emulatorID = id;
   }

   public static void changeDeviceEntry(DeviceEntry entry) {
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("devices")) != null) {
         Enumeration enumeration = xmlelement.children.elements();

         XMLElement xmlelement1;
         do {
            if (!enumeration.hasMoreElements()) {
               return;
            }
         } while (
            !(xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("device")
               || !xmlelement1.getChildString("descriptor", (String)null).equals(entry.getDescriptorLocation())
         );

         if (entry.isDefaultDevice()) {
            xmlelement1.setAttribute("default", "true");
         } else {
            xmlelement1.removeAttribute("default");
         }

         saveConfig();
      }
   }

   public static String getRecentDirectory(String key) {
      String s = ".";
      XMLElement xmlelement;
      return (xmlelement = configXml.getChild("files")) == null ? s : xmlelement.getChildString(key, s);
   }

   public static void removeDeviceEntry(DeviceEntry entry) {
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("devices")) != null) {
         Enumeration enumeration = xmlelement.children.elements();

         while (enumeration.hasMoreElements()) {
            XMLElement xmlelement1;
            if ((xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("device")) {
               String s;
               if ((s = xmlelement1.getChildString("descriptor", (String)null)) == null) {
                  xmlelement.removeChild(xmlelement1);
                  saveConfig();
               } else if (s.equals(entry.getDescriptorLocation())) {
                  xmlelement.removeChild(xmlelement1);
                  saveConfig();
                  return;
               }
            }
         }
      }
   }

   public static File getConfigPath() {
      if (meHome == null) {
         meHome = initMEHomePath();
      }

      return meHome;
   }

   public static void setDeviceEntryDisplaySize(DeviceEntry entry, Rectangle rect) {
      XMLElement xmlelement;
      if (entry != null && (xmlelement = configXml.getChild("devices")) != null) {
         Enumeration enumeration = xmlelement.children.elements();

         XMLElement xmlelement1;
         do {
            if (!enumeration.hasMoreElements()) {
               return;
            }
         } while (
            !(xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("device")
               || !xmlelement1.getChildString("descriptor", (String)null).equals(entry.getDescriptorLocation())
         );

         XMLElement xmlelement2;
         XMLElement xmlelement3 = (xmlelement2 = xmlelement1.getChildOrNew("rectangle")).getChildOrNew("x");
         String s = String.valueOf(rect.x);
         xmlelement3.contents = s;
         xmlelement3 = xmlelement2.getChildOrNew("y");
         s = String.valueOf(rect.y);
         xmlelement3.contents = s;
         xmlelement3 = xmlelement2.getChildOrNew("width");
         s = String.valueOf(rect.width);
         xmlelement3.contents = s;
         xmlelement3 = xmlelement2.getChildOrNew("height");
         s = String.valueOf(rect.height);
         xmlelement3.contents = s;
         saveConfig();
      }
   }

   public static void saveProxies() {
      XMLElement xmlelement = configXml.getChildOrNew("proxies");
      xmlelement.children.removeAllElements();

      for (ProxyInfo proxyinfo : (Iterable<ProxyInfo>) (Object) (ProxyManager.getInstance().getProxies())) {
         XMLElement xmlelement1 = xmlelement.addChild("proxy");
         xmlelement1.addChild("ID", proxyinfo.getId() != null ? proxyinfo.getId() : "");
         xmlelement1.addChild("NAME", proxyinfo.getName() != null ? proxyinfo.getName() : "");
         xmlelement1.addChild("TYPE", proxyinfo.getType().name());
         xmlelement1.addChild("HOST", proxyinfo.getHost() != null ? proxyinfo.getHost() : "");
         xmlelement1.addChild("PORT", String.valueOf(proxyinfo.getPort()));
         xmlelement1.addChild("USERNAME", proxyinfo.getUsername() != null ? proxyinfo.getUsername() : "");
         xmlelement1.addChild("PASSWORD", proxyinfo.getPassword() != null ? proxyinfo.getPassword() : "");
         xmlelement1.addChild("ENABLED", String.valueOf(proxyinfo.isEnabled()));
      }

      xmlelement = configXml.getChildOrNew("assignments");
      xmlelement.children.removeAllElements();

      for (Entry entry : (Iterable<Entry>) (Object) (ProxyManager.getInstance().getAssignments().entrySet())) {
         XMLElement xmlelement2 = xmlelement.addChild("assignment");
         xmlelement2.addChild("MIDLETID", (String)entry.getKey());
         xmlelement2.addChild("PROXYID", (String)entry.getValue());
      }

      saveConfig();
   }

   public static String getEmulatorID() {
      return emulatorID;
   }

   public static void loadProxies() {
      XMLElement xmlelement;
      if ((xmlelement = configXml.getChild("proxies")) != null) {
         ArrayList arraylist = new ArrayList();
         Enumeration enumeration = xmlelement.children.elements();

         while (enumeration.hasMoreElements()) {
            XMLElement xmlelement1;
            if ((xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("proxy")) {
               ProxyInfo proxyinfo = new ProxyInfo();
               proxyinfo.setId(xmlelement1.getChildString("ID", ""));
               proxyinfo.setName(xmlelement1.getChildString("NAME", ""));

               try {
                  String s = xmlelement1.getChildString("TYPE", "HTTP");
                  proxyinfo.setType(ProxyInfo.Type.valueOf(s));
               } catch (Exception exception) {
                  proxyinfo.setType(ProxyInfo.Type.HTTP);
               }

               proxyinfo.setHost(xmlelement1.getChildString("HOST", ""));
               proxyinfo.setPort(xmlelement1.getChildInteger("PORT", 8080));
               proxyinfo.setUsername(xmlelement1.getChildString("USERNAME", ""));
               proxyinfo.setPassword(xmlelement1.getChildString("PASSWORD", ""));
               proxyinfo.setEnabled(xmlelement1.getChildString("ENABLED", "true").equalsIgnoreCase("true"));
               if (!proxyinfo.getId().isEmpty()) {
                  arraylist.add(proxyinfo);
               }
            }
         }

         ProxyManager.getInstance().setProxies(arraylist);
      }

      XMLElement xmlelement2 = configXml.getChild("assignments");
      if (xmlelement2 != null) {
         HashMap hashmap = new HashMap();
         Enumeration enumeration1 = xmlelement2.children.elements();

         while (enumeration1.hasMoreElements()) {
            XMLElement xmlelement3;
            if ((xmlelement3 = (XMLElement)enumeration1.nextElement()).name.equals("assignment")) {
               String s2 = xmlelement3.getChildString("MIDLETID", "");
               String s1 = xmlelement3.getChildString("PROXYID", "");
               if (!s2.isEmpty()) {
                  hashmap.put(s2, s1);
               }
            }
         }

         ProxyManager.getInstance().setAssignments(hashmap);
      }
   }

   public static boolean isLogConsoleLocationEnabled() {
      XMLElement xmlelement;
      return (xmlelement = configXml.getChild("logConsole")) == null ? true : xmlelement.getBooleanAttribute("locationEnabled", true);
   }

   public static void setLogConsoleLocationEnabled(boolean state) {
      XMLElement xmlelement = configXml.getChildOrNew("logConsole");
      if (state) {
         xmlelement.setAttribute("locationEnabled", "true");
      } else {
         xmlelement.setAttribute("locationEnabled", "false");
      }

      saveConfig();
   }

   /** Config of builds before the TaiPT.DEV rename: rename the built-in skins and the auto-sleep element. */
   private static void migrateOldConfig() {
      XMLElement sleep = configXml.getChild("heroAutoSleep");
      if (sleep != null) {
         sleep.name = "autoSleep";
      }

      XMLElement devices = configXml.getChild("devices");
      if (devices == null) {
         return;
      }

      Enumeration enumeration = devices.children.elements();
      while (enumeration.hasMoreElements()) {
         XMLElement name = ((XMLElement)enumeration.nextElement()).getChild("name");
         if (name != null && name.contents != null && name.contents.startsWith("HungHero ")) {
            name.contents = "TaiPT.DEV " + name.contents.substring("HungHero ".length());
         }
      }
   }

   public static void loadConfig(DeviceEntry device, EmulatorContext context) {
      defaultDevice = device;
      emulatorContext = context;
      File file1 = new File(getConfigPath(), "taiptdev_config.xml");

      try {
         if (file1.exists()) {
            loadConfigFile("taiptdev_config.xml");
         } else if (new File(getConfigPath(), "hunghero_config2.xml").exists()) {
            loadConfigFile("hunghero_config2.xml");
            migrateOldConfig();
            saveConfig();
         } else {
            if (new File(getConfigPath(), "config.xml").exists()) {
               loadConfigFile("config.xml");
               Enumeration enumeration = getDeviceEntries().elements();

               while (enumeration.hasMoreElements()) {
                  DeviceEntry deviceentry;
                  if ((deviceentry = (DeviceEntry)enumeration.nextElement()).canRemove()) {
                     removeDeviceEntry(deviceentry);
                     File file2 = new File(getConfigPath(), deviceentry.getFileName());
                     File file3 = File.createTempFile("dev", ".jar", getConfigPath());
                     IOUtils.copyFile(file2, file3);
                     deviceentry.setFileName(file3.getName());
                     addDeviceEntry(deviceentry);
                  }
               }
            } else {
               createDefaultConfigXml();
            }

            if (resizableDevice == null) {
               getDeviceEntries();
            } else {
               saveConfig();
            }
         }
      } catch (IOException ioexception) {
         Logger.error(ioexception);
         createDefaultConfigXml();
      } finally {
         if (configXml == null) {
            createDefaultConfigXml();
         }
      }

      urlsMRU.read(configXml.getChildOrNew("files").getChildOrNew("recent"));
      initSystemProperties();
      loadProxies();
      loadMemoryConfig();
   }

   public static int getTabCount() {
      XMLElement xmlelement = configXml.getChild("tabs");
      if (xmlelement != null) {
         String s = xmlelement.getStringAttribute("count", null);
         if (s == null) {
            Enumeration enumeration = xmlelement.children.elements();

            while (enumeration.hasMoreElements()) {
               XMLElement xmlelement1 = (XMLElement)enumeration.nextElement();
               if ("count".equals(xmlelement1.name) && xmlelement1.contents != null && !xmlelement1.contents.trim().isEmpty()) {
                  s = xmlelement1.contents.trim();
               }
            }
         }

         if (s != null) {
            try {
               int i = Integer.parseInt(s);
               if (i < 1) {
                  i = 1;
               }

               return i;
            } catch (NumberFormatException numberformatexception) {
            }
         }
      }

      return 1;
   }
}
