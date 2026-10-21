package org.microemu.cldc.socket;

import emu.cK968;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.UnknownHostException;
import javax.microedition.io.StreamConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/socket/ServerSocketConnection.class */
public class ServerSocketConnection implements javax.microedition.io.ServerSocketConnection {
    public /* synthetic */ ServerSocket a;

    public ServerSocketConnection(int lIlllIlIIlllII) throws IOException {
        this.a = new ServerSocket(lIlllIlIIlllII);
    }

    @Override // javax.microedition.io.ServerSocketConnection
    public String getLocalAddress() throws UnknownHostException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return InetAddress.getLocalHost().getHostAddress();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.close();
        }
    }

    @Override // javax.microedition.io.ServerSocketConnection
    public int getLocalPort() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getLocalPort();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.StreamConnectionNotifier
    public StreamConnection acceptAndOpen() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new SocketConnection(this.a.accept());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
