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
         try {
            // MIDP: DELAY 0 turns Nagle's algorithm off. With it on, an attack written right after a move waited for
            // the move's ACK: attack-to-exp round trips spread from 69 ms (p10) to 238 ms (p90) on Vũ trụ 15
            this.sc.setSocketOption(SocketConnection.DELAY, 0);
         } catch (Exception exception) {
         }
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }
}
