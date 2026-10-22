package org.microemu.app.util;

import org.microemu.app.ui.Message;

public final class DeviceEntryPlatformRequestRunnable implements Runnable {
   public final String url;

   @Override
   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.url);
   }

   public DeviceEntryPlatformRequestRunnable(DeviceEntryEmulatorContext context, String requestUrl) {
      this.url = requestUrl;
   }
}
