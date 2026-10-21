package javax.microedition.io;

import java.io.IOException;

public interface SocketConnection extends StreamConnection {
   byte RCVBUF = 3;
   byte DELAY = 0;
   byte SNDBUF = 4;
   byte LINGER = 1;
   byte KEEPALIVE = 2;

   int getLocalPort() throws IOException;

   void setSocketOption(byte option, int value) throws IOException;

   int getSocketOption(byte option) throws IOException;

   String getLocalAddress() throws IOException;

   int getPort() throws IOException;

   String getAddress() throws IOException;
}
