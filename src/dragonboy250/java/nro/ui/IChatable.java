package nro.ui;

public interface IChatable {
   void onChatFromMe(String text, String to);

   void onCancelChat();
}
