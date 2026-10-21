package org.microemu.app;

import emu.HeadlessEmulatorContext;
import java.util.ArrayList;
import org.microemu.EmulatorContext;
import org.microemu.app.util.DeviceEntry;
import org.microemu.log.Logger;

public class Headless {
   public static Class class$org$microemu$device$j2se$J2SEDevice;
   public EmulatorContext context = new HeadlessEmulatorContext(this);
   public Common emulator = new Common(this.context);

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static void main(String[] args) throws Throwable {
      StringBuffer stringbuffer = new StringBuffer();
      ArrayList arraylist;
      (arraylist = new ArrayList()).add("--rms");
      arraylist.add("memory");

      for (int i = 0; i < args.length; i++) {
         arraylist.add(args[i]);
         if (stringbuffer.length() != 0) {
            stringbuffer.append(", ");
         }

         stringbuffer.append("[").append(args[i]).append("]");
      }

      if (args.length > 0) {
         Logger.debug("headless arguments", stringbuffer.toString());
      }

      Headless headless = new Headless();
      DeviceEntry deviceentry = new DeviceEntry("Default device", (String)null, "org/microemu/device/default/device.xml", true, false);
      headless.emulator
         .initParams(
            arraylist,
            deviceentry,
            class$org$microemu$device$j2se$J2SEDevice == null
               ? (class$org$microemu$device$j2se$J2SEDevice = class$("org.microemu.device.j2se.J2SEDevice"))
               : class$org$microemu$device$j2se$J2SEDevice
         );
      headless.emulator.initMIDlet(true);
   }

   public Headless() throws Throwable {
   }
}
