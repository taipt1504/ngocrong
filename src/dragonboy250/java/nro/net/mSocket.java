package nro.net;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

public final class mSocket {
   public SocketConnection sc;

   public final DataInputStream getInputStream() {
      try {
         return this.sc.openDataInputStream();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return null;
      }
   }

   public final DataOutputStream getOutputStream() {
      try {
         return this.sc.openDataOutputStream();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return null;
      }
   }

   public final void close() {
      try {
         this.sc.close();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public mSocket(String host, int port) {
      try {
         this.sc = (SocketConnection)Connector.open("socket://" + host + ":" + port);
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }
}
