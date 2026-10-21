package org.microemu.microedition.io;

import emu.cK968;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connection;
import javax.microedition.io.InputConnection;
import javax.microedition.io.OutputConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/microedition/io/ConnectorAdapter.class */
public abstract class ConnectorAdapter implements ConnectorDelegate {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.microemu.microedition.io.ConnectorDelegate
    public Connection open(String llIIlllIlIlIII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return open(llIIlllIlIlIII, ((cK968.K[11] + 249) ^ 885) - 790947332, cK968.K[4] ^ 903688166);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.ConnectorDelegate
    public InputStream openInputStream(String llIIlllIIIllIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((InputConnection) open(llIIlllIIIllIl)).openInputStream();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    @Override // org.microemu.microedition.io.ConnectorDelegate
    public Connection open(String llIIlllIlIIIIl, int llIIlllIlIIIII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return open(llIIlllIlIIIIl, llIIlllIlIIIII, ((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.ConnectorDelegate
    public DataInputStream openDataInputStream(String llIIlllIIllIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((InputConnection) open(llIIlllIIllIIl)).openDataInputStream();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.ConnectorDelegate
    public abstract Connection open(String str, int i, boolean z) throws IOException;

    @Override // org.microemu.microedition.io.ConnectorDelegate
    public DataOutputStream openDataOutputStream(String llIIlllIIlIIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((OutputConnection) open(llIIlllIIlIIll)).openDataOutputStream();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.ConnectorDelegate
    public OutputStream openOutputStream(String llIIlllIIIIlll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((OutputConnection) open(llIIlllIIIIlll)).openOutputStream();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
