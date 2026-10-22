package org.microemu.app;

import org.microemu.app.ui.Message;

public final class MainPlatformRequestRunnable implements Runnable {
   public String url;

   @Override
   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.url);
   }

   public MainPlatformRequestRunnable(MainEmulatorContext context, String requestUrl) {
      this.url = requestUrl;
   }
}
