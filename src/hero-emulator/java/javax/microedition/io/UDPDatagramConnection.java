package javax.microedition.io;

import java.net.UnknownHostException;

public interface UDPDatagramConnection extends DatagramConnection {
   int getLocalPort();

   String getLocalAddress() throws UnknownHostException;
}
