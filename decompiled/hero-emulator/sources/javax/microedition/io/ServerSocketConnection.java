package javax.microedition.io;

import java.net.UnknownHostException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/ServerSocketConnection.class */
public interface ServerSocketConnection extends StreamConnectionNotifier {
    int getLocalPort();

    String getLocalAddress() throws UnknownHostException;
}
