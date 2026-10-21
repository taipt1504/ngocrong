package javax.microedition.io;

import java.net.UnknownHostException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/UDPDatagramConnection.class */
public interface UDPDatagramConnection extends DatagramConnection {
    int getLocalPort();

    String getLocalAddress() throws UnknownHostException;
}
