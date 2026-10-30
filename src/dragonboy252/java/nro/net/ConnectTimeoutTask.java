package nro.net;

public final class ConnectTimeoutTask implements Runnable {
   public NetworkInit connector;

   public final void run() {
      try {
         Thread.sleep(20000L);
      } catch (InterruptedException interruptedexception) {
      }

      if (this.connector.session.connecting) {
         try {
            Session_ME.accessSocket(this.connector.session).close();
         } catch (Exception exception) {
         }

         Session_ME.isCancel = true;
         this.connector.session.connecting = false;
         this.connector.session.connected = false;
         this.connector.session.messageHandler.onConnectionFail(this.connector.session.isMainSession);
      }
   }

   public ConnectTimeoutTask(NetworkInit networkInit) {
      this.connector = networkInit;
   }
}
