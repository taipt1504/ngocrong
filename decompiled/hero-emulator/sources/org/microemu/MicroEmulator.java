package org.microemu;

import java.io.InputStream;
import org.microemu.app.launcher.Launcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/MicroEmulator.class */
public interface MicroEmulator {
    Launcher getLauncher();

    void destroyMIDletContext(MIDletContext mIDletContext);

    RecordStoreManager getRecordStoreManager();

    void notifyDestroyed(MIDletContext mIDletContext);

    boolean platformRequest(String str);

    int checkPermission(String str);

    String getAppProperty(String str);

    InputStream getResourceAsStream(String str);
}
