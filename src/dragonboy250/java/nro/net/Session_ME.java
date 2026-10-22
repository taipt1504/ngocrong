package nro.net;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import nro.screen.ServerListScreen;
import nro.util.mSystem;

public final class Session_ME implements ISession {
   public static Session_ME instance = new Session_ME();
   public static Session_ME instance2 = new Session_ME();
   public static boolean isCancel;
   public static int sendMessageCount;
   public boolean isMainSession = true;
   public final Sender sender = new Sender(this);
   public byte[] key = null;
   public String strRecvByteCount = "";
   public long lastTimeConn = 0L;
   public Thread collectorThread;
   public byte curR;
   public int recvByteCount;
   public boolean connecting;
   public boolean getKeyComplete;
   public DataInputStream dis;
   public Thread sendThread;
   public DataOutputStream dos;
   public byte curW;
   public IMessageHandler messageHandler;
   public Thread initThread;
   public boolean connected;
   public int sendByteCount;
   public long timeConnected;
   public mSocket sc;

   public final void connect(String host, int port) {
      System.out.println(">>connect: " + host + ":" + port);
      if (!this.connected && !this.connecting && mSystem.currentTimeMillis() >= this.lastTimeConn) {
         this.lastTimeConn = mSystem.currentTimeMillis() + 50L;
         if (this.isMainSession) {
            ServerListScreen.flagServer = -1;
         }

         this.getKeyComplete = false;
         this.cleanNetwork();
         this.initThread = new Thread(new NetworkInit(this, host, port));
         this.initThread.start();
      }
   }

   public static Session_ME gI() {
      return instance;
   }

   public static Sender accessSender(Session_ME session) {
      return session.sender;
   }

   public static mSocket accessSocket(Session_ME session) {
      return session.sc;
   }

   public final void clearSendingMessage() {
      Sender.getSendingMessage(this.sender).removeAllElements();
   }

   public byte writeKey(byte value) {
      byte[] abyte = this.key;
      byte b0 = this.curW;
      this.curW = (byte)(b0 + 1);
      value = (byte)(abyte[b0] & 0xFF ^ value & 0xFF);
      if (this.curW >= this.key.length) {
         this.curW = (byte)(this.curW % this.key.length);
      }

      return value;
   }

   public static void accessDoSendMessage(Session_ME session, Message msg) {
      session.doSendMessage(msg);
   }

   public static void accessCleanNetwork(Session_ME session) {
      session.cleanNetwork();
   }

   public final void close() {
      this.cleanNetwork();
   }

   public synchronized void doSendMessage(Message msg) {
      System.out.println("DO SEND MSG: " + msg.command);
      byte[] abyte = msg.getData();

      try {
         if (this.getKeyComplete) {
            byte b0 = this.writeKey(msg.command);
            this.dos.writeByte(b0);
         } else {
            this.dos.writeByte(msg.command);
         }

         if (abyte != null) {
            int i = abyte.length;
            if (this.getKeyComplete) {
               byte b1 = this.writeKey((byte)(i >> 8));
               this.dos.writeByte(b1);
               byte b2 = this.writeKey((byte)i);
               this.dos.writeByte(b2);
            } else {
               this.dos.writeShort(i);
            }

            if (this.getKeyComplete) {
               for (int j = 0; j < abyte.length; j++) {
                  abyte[j] = this.writeKey(abyte[j]);
               }
            }

            this.dos.write(abyte);
            this.sendByteCount += 5 + abyte.length;
         } else {
            this.dos.writeShort(0);
            this.sendByteCount += 5;
         }

         this.dos.flush();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public final void sendMessage(Message message) {
      sendMessageCount++;
      this.sender.addMessage(message);
      System.out.println("SEND MSG: " + message.command);
   }

   public static byte readKey(Session_ME session, byte value) {
      Session_ME session_me = session;
      byte[] abyte = session.key;
      byte b0 = session_me.curR;
      session_me.curR = (byte)(b0 + 1);
      value = (byte)(abyte[b0] & 0xFF ^ value & 0xFF);
      if (session_me.curR >= session_me.key.length) {
         session_me.curR = (byte)(session_me.curR % session_me.key.length);
      }

      return value;
   }

   public final boolean isConnected() {
      return this.connected && this.sc != null && this.sc.sc != null && this.dis != null;
   }

   public static Session_ME gI2() {
      return instance2;
   }

   public final void setHandler(IMessageHandler msgHandler) {
      this.messageHandler = msgHandler;
   }

   public static void accessSetSocket(Session_ME session, mSocket socket) {
      session.sc = socket;
   }

   public void cleanNetwork() {
      this.key = null;
      this.curR = 0;
      this.curW = 0;

      try {
         this.connected = false;
         this.connecting = false;
         if (this.sc != null && this.sc.sc != null) {
            this.sc.close();
         }

         this.sc = null;
         if (this.dos != null) {
            this.dos.close();
         }

         this.dos = null;
         if (this.dis != null) {
            this.dis.close();
         }

         this.dis = null;
         if (this.sendThread != null) {
            this.sendThread.interrupt();
         }

         this.sendThread = null;
         if (this.collectorThread != null) {
            this.collectorThread.interrupt();
         }

         this.collectorThread = null;
         if (this.isMainSession) {
            ServerListScreen.flagServer = 0;
         }

         System.gc();
         Controller.isGetClientInfo = false;
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void accessSetDos(Session_ME session, DataOutputStream outputStream) {
      session.dos = outputStream;
   }
}
