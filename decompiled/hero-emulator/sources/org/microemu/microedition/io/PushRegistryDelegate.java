package org.microemu.microedition.io;

import javax.microedition.io.ConnectionNotFoundException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/microedition/io/PushRegistryDelegate.class */
public interface PushRegistryDelegate {
    long registerAlarm(String str, long j) throws ConnectionNotFoundException;

    String getMIDlet(String str);

    boolean unregisterConnection(String str);

    String getFilter(String str);

    void registerConnection(String str, String str2, String str3);

    String[] listConnections(boolean z);
}
