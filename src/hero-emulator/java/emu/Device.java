package emu;

import java.io.IOException;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.ui.UIFactory;

public final class Device extends DeviceImpl {
   @Override
   public final UIFactory getUIFactory() {
      return null;
   }

   public final void initDevice(DeviceEntryEmulatorContext entryContext) throws IOException {
      super.init(entryContext);
   }
}
