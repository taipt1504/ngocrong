package org.microemu.microedition.io;

import emu.cK968;
import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.microedition.Implementation;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/microedition/io/PushRegistryImpl.class */
public class PushRegistryImpl implements Implementation, PushRegistryDelegate {
    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public String[] listConnections(boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new String[((cK968.K[11] + 249) ^ 885) - 790947335];
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public String getMIDlet(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public void registerConnection(String str, String str2, String str3) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public boolean unregisterConnection(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public long registerAlarm(String str, long j) throws ConnectionNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            throw new ConnectionNotFoundException();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public String getFilter(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
