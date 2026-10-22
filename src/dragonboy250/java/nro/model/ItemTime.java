package nro.model;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.screen.GameScr;

public final class ItemTime {
   public int second = 0;
   public int per = 100;
   public short idIcon;
   public int minute;
   public int time;
   public int coutTime;
   public long last;
   public long curr;
   public boolean isEquivalence;
   public boolean dontClear;
   public boolean isText;
   public String text;

   public static boolean isExistMessage(int id) {
      for (int i = 0; i < GameScr.textTime.size(); i++) {
         if (((ItemTime)GameScr.textTime.elementAt(i)).idIcon == id) {
            return true;
         }
      }

      return false;
   }

   public final void initTime(int seconds, boolean isTextMode) {
      this.minute = seconds / 60;
      this.second = seconds % 60;
      this.time = seconds;
      this.coutTime = seconds;
      this.isText = false;
      this.curr = this.last = System.currentTimeMillis();
   }

   public static ItemTime getMessageById(int id) {
      for (int i = 0; i < GameScr.textTime.size(); i++) {
         ItemTime itemtime;
         if ((itemtime = (ItemTime)GameScr.textTime.elementAt(i)).idIcon == id) {
            return itemtime;
         }
      }

      return null;
   }

   public final void paintText(mGraphics g, int x, int y) {
      if (this.isEquivalence) {
         if (Char.myCharz() != null) {
            x = GameCanvas.w / 2 - 40;
            y = GameCanvas.h - 80;
            g.setColor(8421504);
            g.fillRect(x, y, 80, 2);
            g.setColor(16777215);
            if (this.per > 0) {
               g.fillRect(x, y, 80 * this.per / 100, 2);
               return;
            }
         }
      } else {
         String s = this.minute + "'";
         if (this.minute <= 0) {
            s = this.second + "s";
         }

         if (this.minute < 0) {
            s = "";
         }

         if (this.dontClear) {
            s = "";
         }

         mFont.tahoma_7b_white.drawString(g, this.text + " " + s, x, y, 0, mFont.tahoma_7b_dark);
      }
   }

   public ItemTime(short iconId, int seconds) {
      this.idIcon = iconId;
      this.minute = seconds / 60;
      this.second = seconds % 60;
      this.time = seconds;
      this.coutTime = seconds;
      this.curr = this.last = System.currentTimeMillis();
      this.isEquivalence = iconId == 14;
   }

   public static boolean isExistItem(int id) {
      for (int i = 0; i < Char.vItemTime.size(); i++) {
         if (((ItemTime)Char.vItemTime.elementAt(i)).idIcon == id) {
            return true;
         }
      }

      return false;
   }

   public ItemTime() {
   }

   public final void initTimeText(byte id, String str, int seconds) {
      if (seconds == -1) {
         this.dontClear = true;
      } else {
         this.dontClear = false;
      }

      this.isText = true;
      this.minute = seconds / 60;
      this.second = seconds % 60;
      this.idIcon = id;
      this.time = seconds;
      this.coutTime = seconds;
      this.text = str;
      this.curr = this.last = System.currentTimeMillis();
      this.isEquivalence = this.idIcon == 14;
   }

   public static ItemTime getItemById(int id) {
      for (int i = 0; i < Char.vItemTime.size(); i++) {
         ItemTime itemtime;
         if ((itemtime = (ItemTime)Char.vItemTime.elementAt(i)).idIcon == id) {
            return itemtime;
         }
      }

      return null;
   }

   public final void update() {
      this.curr = System.currentTimeMillis();
      if (this.curr - this.last >= 1000L) {
         this.last = System.currentTimeMillis();
         this.second--;
         this.coutTime--;
         if (this.second <= 0) {
            this.second = 60;
            this.minute--;
         }

         if (this.time > 0) {
            this.per = this.coutTime * 100 / this.time;
         }
      }

      if (this.minute < 0 && !this.isText) {
         Char.vItemTime.removeElement(this);
      }

      if (this.minute < 0 && this.isText && !this.dontClear) {
         GameScr.textTime.removeElement(this);
      }
   }
}
