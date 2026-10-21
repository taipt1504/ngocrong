package org.microemu.app.util;

import emu.Device;
import emu.DeviceEntryEmulatorContext;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import org.microemu.EmulatorContext;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.log.Logger;

public class DeviceEntry {
   public String descriptorLocation;
   public boolean defaultDevice;
   public boolean canRemove;
   public String fileName;
   public EmulatorContext emulatorContext;
   public String name;
   public String className;

   public DeviceEntry(String deviceName, String deviceFileName, String descriptorPath, boolean isDefault) {
      this(deviceName, deviceFileName, descriptorPath, isDefault, true);
   }

   public String getName() {
      return this.name;
   }

   public DeviceEntry(String deviceName, String deviceFileName, boolean isDefault, String deviceClassName, EmulatorContext context) {
      this(deviceName, deviceFileName, (String)null, isDefault, true);
      this.className = deviceClassName;
      this.emulatorContext = context;
   }

   public void setDefaultDevice(boolean b) {
      this.defaultDevice = b;
   }

   public DeviceEntry(String deviceName, String deviceFileName, String descriptorPath, boolean isDefault, boolean removable) {
      this.name = deviceName;
      this.fileName = deviceFileName;
      this.descriptorLocation = descriptorPath;
      this.defaultDevice = isDefault;
      this.canRemove = removable;
   }

   public String getFileName() {
      return this.fileName;
   }

   @Override
   public String toString() {
      return this.defaultDevice ? this.name + " (default)" : this.name;
   }

   public boolean canRemove() {
      return this.canRemove;
   }

   public boolean isDefaultDevice() {
      return this.defaultDevice;
   }

   public String getDescriptorLocation() {
      if (this.descriptorLocation == null) {
         URL[] aurl = new URL[1];

         try {
            aurl[0] = new File(Config.getConfigPath(), this.fileName).toURI().toURL();
            ClassLoader classloader = Common.createExtensionsClassLoader(aurl);
            Device device = (Device)Class.forName(this.className, true, classloader).newInstance();
            DeviceEntryEmulatorContext deviceentryemulatorcontext = new DeviceEntryEmulatorContext(this.emulatorContext);
            device.initDevice(deviceentryemulatorcontext);
            this.descriptorLocation = device.getDescriptorLocation();
         } catch (MalformedURLException malformedurlexception) {
            Logger.error(malformedurlexception);
         } catch (ClassNotFoundException classnotfoundexception) {
            Logger.error(classnotfoundexception);
         } catch (InstantiationException instantiationexception) {
            Logger.error(instantiationexception);
         } catch (IllegalAccessException illegalaccessexception) {
            Logger.error(illegalaccessexception);
         } catch (IOException ioexception) {
            throw new RuntimeException(ioexception);
         }
      }

      return this.descriptorLocation;
   }

   public boolean equals(DeviceEntry test) {
      return test == null ? false : test.getDescriptorLocation().equals(this.getDescriptorLocation());
   }

   public void setFileName(String newFileName) {
      this.fileName = newFileName;
   }
}
