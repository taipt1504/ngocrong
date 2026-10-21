package emu;

import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public class TimeCanvas extends Canvas {
   public Calendar cal = Calendar.getInstance();
   public int selected;
   public int minutes;
   public int hours;

   @Override
   public void paint(Graphics g) {
      int i = this.getWidth();
      int j = this.getHeight();
      g.setColor(16777215);
      g.fillRect(0, 0, i, j);
      Font font = Font.getFont(32, 1, 0);
      String s = Integer.toString(this.hours);
      if (this.hours < 10) {
         s = "0" + s;
      }

      String s1 = Integer.toString(this.minutes);
      if (this.minutes < 10) {
         s1 = "0" + s1;
      }

      String s2 = " : ";
      j = j - font.getHeight() >>> 1;
      int k = font.stringWidth(s);
      int l = font.stringWidth(s1);
      int i1 = font.stringWidth(s2);
      int j1 = k + l + i1;
      int l1;
      j1 = l1 = i - j1 >>> 1;
      i1 += i = l1 + k;
      g.setColor(0);
      g.setFont(font);
      g.drawString(s2, i, j, 20);
      int k1;
      if (this.selected == 0) {
         i = 0;
         k1 = 16777215;
      } else {
         i = 16777215;
         k1 = 0;
      }

      g.setColor(i);
      g.fillRect(j1, j, k, font.getHeight());
      g.setColor(k1);
      g.drawString(s, j1, j, 20);
      if (this.selected == 1) {
         i = 0;
         k1 = 16777215;
      } else {
         i = 16777215;
         k1 = 0;
      }

      g.setColor(i);
      g.fillRect(i1, j, l, font.getHeight());
      g.setColor(k1);
      g.drawString(s1, i1, j, 20);
   }

   @Override
   public synchronized void keyPressed(int keyCode) {
      if ((keyCode = this.getGameAction(keyCode)) == 2 && this.selected > 0) {
         this.selected--;
      } else if (keyCode == 5 && this.selected <= 0) {
         this.selected++;
      } else {
         if (keyCode == 1) {
            switch (this.selected) {
               case 0:
                  this.hours++;
                  if (this.hours > 23) {
                     this.hours = 0;
                  }
                  break;
               case 1:
                  this.minutes++;
                  if (this.minutes > 59) {
                     this.minutes = 0;
                  }
            }

            this.repaint();
            return;
         }

         if (keyCode != 6) {
            return;
         }

         switch (this.selected) {
            case 0:
               this.hours--;
               if (this.hours < 0) {
                  this.hours = 23;
               }
               break;
            case 1:
               this.minutes--;
               if (this.minutes < 0) {
                  this.minutes = 59;
               }
         }
      }

      this.repaint();
   }

   public final void setTime(Date date) {
      this.cal.setTime(date);
      this.hours = this.cal.get(11);
      this.minutes = this.cal.get(12);
      this.repaint();
   }
}
