package org.microemu.app.util;

import org.microemu.app.ui.Message;

public final class AppletProducerPlatformRequestRunnable implements Runnable {
   public final String url;

   public AppletProducerPlatformRequestRunnable(AppletProducerEmulatorContext context, String requestUrl) {
      this.url = requestUrl;
   }

   @Override
   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.url);
   }
}
