package nro.net;

import nro.util.Res;

public final class NetworkInit implements Runnable {
   public final Session_ME session;
   public final String host;
   public int port;

   public final void run() {
      Session_ME.isCancel = false;
      new Thread(new ConnectTimeoutTask(this)).start();
      this.session.connecting = true;
      this.session.connected = true;

      try {
         int i = this.port;
         String s = this.host;
         Session_ME.accessSetSocket(this.session, new mSocket(s, i));
         Session_ME.accessSetDos(this.session, Session_ME.accessSocket(this.session).getOutputStream());
         this.session.dis = Session_ME.accessSocket(this.session).getInputStream();
         this.session.sendThread = new Thread(Session_ME.accessSender(this.session));
         this.session.sendThread.start();
         this.session.collectorThread = new Thread(new MessageCollector(this.session));
         this.session.collectorThread.start();
         this.session.timeConnected = System.currentTimeMillis();
         Session_ME.accessDoSendMessage(this.session, new Message(Cmd.GET_SESSION_ID));
         Res.outz("=======================> gui message cmd = -27 to server");
         this.session.connecting = false;
         this.session.messageHandler.onConnectOK(this.session.isMainSession);
      } catch (Exception exception) {
         try {
            Thread.sleep(500L);
         } catch (InterruptedException interruptedexception) {
         }

         if (!Session_ME.isCancel && this.session.messageHandler != null) {
            this.session.close();
         }
      }
   }

   public NetworkInit(Session_ME sessionMe, String hostName, int portNumber) {
      this.session = sessionMe;
      this.host = hostName;
      this.port = portNumber;
   }
}
