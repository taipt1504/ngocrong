package javax.microedition.io;

import java.net.UnknownHostException;

public interface ServerSocketConnection extends StreamConnectionNotifier {
   int getLocalPort();

   String getLocalAddress() throws UnknownHostException;
}
