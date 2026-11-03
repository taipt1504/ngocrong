package nro.net;

import java.io.DataInputStream;
import java.io.IOException;
import nro.GameCanvas;
import nro.TaiptMidlet;

public final class MessageCollector implements Runnable {
   public Session_ME session;
   /** This connection's stream: the thread reads only it and stops once the session has another (client 2.5.2). */
   private final DataInputStream in;

   public final void run() {
      try {
         while (this.session.isConnected() && this.session.dis == this.in) {
            MessageCollector messagecollector = this;
            int start = this.session.curR; // nettrace: key index at the frame's first byte
            byte b0 = this.in.readByte();
            if (this.session.getKeyComplete) {
               b0 = Session_ME.readKey(this.session, b0);
            }

            Message message;
            if (b0 != -32 && b0 != -66 && b0 != 11 && b0 != -67 && b0 != -74 && b0 != -87 && b0 != 66 && b0 != 12) {
               int k1;
               if (this.session.getKeyComplete) {
                  byte b1 = this.in.readByte();
                  byte b2 = this.in.readByte();
                  k1 = (Session_ME.readKey(this.session, b1) & 255) << 8 | Session_ME.readKey(this.session, b2) & 255;
               } else {
                  k1 = this.in.readUnsignedShort();
               }

               nro.hook.core.NetTrace.header(this.in, b0, k1, start, System.currentTimeMillis()); // Control Manager: nettrace

               byte[] abyte1 = new byte[k1];
               int l1 = 0;
               int i2 = 0;

               while (l1 != -1 && i2 < k1) {
                  if ((l1 = messagecollector.in.read(abyte1, i2, k1 - i2)) > 0) {
                     i2 += l1;
                     Session_ME session_me1 = messagecollector.session;
                     session_me1.recvByteCount += i2 + 5;
                     int k2 = Session_ME.gI().recvByteCount + Session_ME.gI().sendByteCount;
                     messagecollector.session.strRecvByteCount = k2 / 1024 + "." + k2 % 1024 / 102 + "Kb";
                  }
               }

               if (messagecollector.session.getKeyComplete) {
                  for (int j2 = 0; j2 < abyte1.length; j2++) {
                     abyte1[j2] = Session_ME.readKey(messagecollector.session, abyte1[j2]);
                  }
               }

               message = new Message(b0, abyte1);
            } else {
               messagecollector = this;
               int i = Session_ME.readKey(this.session, this.in.readByte()) + 128;
               int j = Session_ME.readKey(this.session, this.in.readByte()) + 128;
               int k;
               byte[] abyte = new byte[k = ((Session_ME.readKey(this.session, this.in.readByte()) + 128 << 8) + j << 8) + i];
               nro.hook.core.NetTrace.header(this.in, b0, k, start, System.currentTimeMillis()); // Control Manager: nettrace
               int l = 0;
               int i1 = 0;

               while (l != -1 && i1 < k) {
                  if ((l = messagecollector.in.read(abyte, i1, k - i1)) > 0) {
                     i1 += l;
                     Session_ME session_me = messagecollector.session;
                     session_me.recvByteCount += i1 + 5;
                     int j1 = Session_ME.gI().recvByteCount + Session_ME.gI().sendByteCount;
                     messagecollector.session.strRecvByteCount = j1 / 1024 + "." + j1 % 1024 / 102 + "Kb";
                  }
               }

               if (messagecollector.session.getKeyComplete) {
                  for (int l2 = 0; l2 < abyte.length; l2++) {
                     abyte[l2] = Session_ME.readKey(messagecollector.session, abyte[l2]);
                  }
               }

               message = new Message(b0, abyte);
            }

            Message message1 = message;
            nro.hook.core.NetTrace.body(this.session.curR); // Control Manager: nettrace
            if (message == null || this.session.dis != this.in) {
               break; // read after the session closed or connected again: not this connection's to handle
            }

            try {
               if (message1.command == -27) {
                  this.getKey(message1);
               } else {
                  this.session.messageHandler.onMessage(message1);
               }

               nro.hook.core.NetTrace.handled(message1.bais.available()); // Control Manager: nettrace
            } catch (Exception exception) {
               nro.hook.core.NetTrace.failed(message1.command, exception); // Control Manager: nettrace
               exception.printStackTrace();
            }
         }
      } catch (Exception exception1) {
      }

      if (this.session.connected && this.session.dis == this.in) { // a drop of this connection, not of the next one
         if (this.session.messageHandler != null) {
            if (System.currentTimeMillis() - this.session.timeConnected > 500L) {
               this.session.messageHandler.onDisconnected(this.session.isMainSession);
            } else {
               this.session.messageHandler.onConnectionFail(this.session.isMainSession);
            }
         }

         if (Session_ME.accessSocket(this.session) != null) {
            Session_ME.accessCleanNetwork(this.session);
         }
      }
   }

   public MessageCollector(Session_ME sessionMe) {
      this.session = sessionMe;
      this.in = sessionMe.dis;
   }

   public void getKey(Message msg) throws IOException {
      byte b0 = msg.reader().readByte();
      this.session.key = new byte[b0];

      for (int i = 0; i < b0; i++) {
         this.session.key[i] = msg.reader().readByte();
      }

      for (int j = 0; j < this.session.key.length - 1; j++) {
         byte[] abyte = this.session.key;
         abyte[j + 1] = (byte)(abyte[j + 1] ^ this.session.key[j]);
      }

      this.session.getKeyComplete = true;
      TaiptMidlet.IP2 = msg.reader().readUTF();
      TaiptMidlet.PORT2 = msg.reader().readInt();
      TaiptMidlet.isConnect2 = msg.reader().readByte() != 0;
      System.out.println("====> getKey " + this.session.getKeyComplete + " co nect 2 is " + TaiptMidlet.isConnect2);
      if (this.session.isMainSession && TaiptMidlet.isConnect2) {
         GameCanvas.connect2();
      }
   }
}
