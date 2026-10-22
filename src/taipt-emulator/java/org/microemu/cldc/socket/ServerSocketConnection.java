package org.microemu.cldc.socket;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.UnknownHostException;
import javax.microedition.io.StreamConnection;

public class ServerSocketConnection implements javax.microedition.io.ServerSocketConnection {
   public ServerSocket serverSocket;

   public ServerSocketConnection(int port) throws IOException {
      this.serverSocket = new ServerSocket(port);
   }

   @Override
   public String getLocalAddress() throws UnknownHostException {
      return InetAddress.getLocalHost().getHostAddress();
   }

   @Override
   public void close() throws IOException {
      this.serverSocket.close();
   }

   @Override
   public int getLocalPort() {
      return this.serverSocket.getLocalPort();
   }

   @Override
   public StreamConnection acceptAndOpen() throws IOException {
      return new SocketConnection(this.serverSocket.accept());
   }
}
