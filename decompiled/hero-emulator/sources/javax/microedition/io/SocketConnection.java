package javax.microedition.io;

import java.io.IOException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/SocketConnection.class */
public interface SocketConnection extends StreamConnection {
    public static final /* synthetic */ byte RCVBUF = 3;
    public static final /* synthetic */ byte DELAY = 0;
    public static final /* synthetic */ byte SNDBUF = 4;
    public static final /* synthetic */ byte LINGER = 1;
    public static final /* synthetic */ byte KEEPALIVE = 2;

    int getLocalPort() throws IOException;

    void setSocketOption(byte b, int i) throws IOException;

    int getSocketOption(byte b) throws IOException;

    String getLocalAddress() throws IOException;

    int getPort() throws IOException;

    String getAddress() throws IOException;
}
