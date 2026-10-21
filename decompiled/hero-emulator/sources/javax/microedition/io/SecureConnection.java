package javax.microedition.io;

import java.io.IOException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/SecureConnection.class */
public interface SecureConnection extends SocketConnection {
    SecurityInfo getSecurityInfo() throws IOException;
}
