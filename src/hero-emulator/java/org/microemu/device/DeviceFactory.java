package org.microemu.device;

public class DeviceFactory {
   public static InheritableThreadLocal threadDevice = new InheritableThreadLocal();
   public static Device device;

   public static void setThreadDevice(Device newDevice) {
      threadDevice.set(newDevice);
   }

   public static void setDevice(Device newDevice) {
      if (device != null) {
         device.destroy();
      }

      newDevice.init();
      device = newDevice;
   }

   public static Device getDevice() {
      Device devicex = (Device)threadDevice.get();
      return devicex != null ? devicex : device;
   }
}
