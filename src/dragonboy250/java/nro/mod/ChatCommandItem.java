package nro.mod;

public class ChatCommandItem {
   public String text;
   public String[] lines;

   public ChatCommandItem(String commandText, String[] commandLines) {
      this.text = commandText;
      this.lines = commandLines;
   }
}
