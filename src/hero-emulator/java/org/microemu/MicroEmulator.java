package org.microemu;

import java.io.InputStream;
import org.microemu.app.launcher.Launcher;

public interface MicroEmulator {
   Launcher getLauncher();

   void destroyMIDletContext(MIDletContext midletContext);

   RecordStoreManager getRecordStoreManager();

   void notifyDestroyed(MIDletContext midletContext);

   boolean platformRequest(String url);

   int checkPermission(String permission);

   String getAppProperty(String key);

   InputStream getResourceAsStream(String name);
}
