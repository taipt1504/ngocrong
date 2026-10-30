package nro.net;

public interface IMessageHandler {
   void onMessage(Message msg);

   void onDisconnected(boolean isMain1);

   void onConnectionFail(boolean isMain1);

   void onConnectOK(boolean isMain1);
}
