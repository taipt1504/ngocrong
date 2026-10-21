package javax.microedition.io;

import java.io.IOException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/StreamConnectionNotifier.class */
public interface StreamConnectionNotifier extends Connection {
    StreamConnection acceptAndOpen() throws IOException;
}
