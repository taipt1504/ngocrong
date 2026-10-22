package org.microemu.app;

import org.microemu.app.ui.Message;

public final class HeadlessPlatformRequestRunnable implements Runnable {
   public final String url;

   @Override
   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.url);
   }

   public HeadlessPlatformRequestRunnable(HeadlessEmulatorContext context, String requestUrl) {
      this.url = requestUrl;
   }
}
