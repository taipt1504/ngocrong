package org.microemu.device.j2se;

import emu.J2SEDeviceUIFactory;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.ui.UIFactory;

public class J2SEDevice extends DeviceImpl {
   public UIFactory ui = new J2SEDeviceUIFactory(this);

   @Override
   public UIFactory getUIFactory() {
      return this.ui;
   }
}
