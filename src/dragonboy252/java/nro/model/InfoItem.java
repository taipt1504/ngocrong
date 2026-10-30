package nro.model;

public class InfoItem {
   public int speed;
   public String s;
   public boolean isChatServer;
   public boolean isOnline;
   public Char charInfo;
   public int maxTime;
   public int timeCount;
   public long last;
   public long curr;

   public InfoItem(String text) {
      this.speed = 70;
      this.s = text;
      this.speed = 20;
   }

   public InfoItem() {
   }
}
