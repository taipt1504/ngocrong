package emu;

import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public class DateCanvas extends Canvas {
   public Calendar cal = Calendar.getInstance();
   public int selected;
   public int month;
   public int day;
   public int year;

   @Override
   public synchronized void keyPressed(int keyCode) {
      if ((keyCode = this.getGameAction(keyCode)) == 2 && this.selected > 0) {
         this.selected--;
      } else if (keyCode == 5 && this.selected < 2) {
         this.selected++;
      } else {
         if (keyCode == 1) {
            Calendar calendar1 = Calendar.getInstance();
            switch (this.selected) {
               case 0:
                  calendar1.set(1, this.year);
                  calendar1.set(2, this.month);
                  calendar1.set(5, this.day);
                  calendar1.set(11, 1);
                  calendar1.setTime(calendar1.getTime());
                  calendar1.add(5, 1);
                  if (calendar1.get(2) == this.month) {
                     this.day++;
                  } else {
                     this.day = 1;
                  }
                  break;
               case 1:
                  if (this.month == 11) {
                     this.month = 0;
                  } else {
                     this.month++;
                  }

                  calendar1.set(1, this.year);
                  calendar1.set(2, this.month);
                  calendar1.set(5, 28);
                  calendar1.set(11, 1);
                  calendar1.setTime(calendar1.getTime());
                  calendar1.add(5, 4);
                  keyCode = 28 + (4 - calendar1.get(5));
                  if (this.day > keyCode) {
                     this.day = keyCode;
                  }
                  break;
               case 2:
                  if (this.year < 5000) {
                     this.year++;
                     if (this.day == 29 && this.month == 1) {
                        this.day = 28;
                     }
                  }
            }

            this.repaint();
            return;
         }

         if (keyCode != 6) {
            return;
         }

         Calendar calendar = Calendar.getInstance();
         switch (this.selected) {
            case 0:
               if (this.day > 1) {
                  this.day--;
               } else {
                  calendar.set(1, this.year);
                  calendar.set(2, this.month);
                  calendar.set(5, 28);
                  calendar.set(11, 1);
                  calendar.setTime(calendar.getTime());
                  calendar.add(5, 4);
                  keyCode = 28 + (4 - calendar.get(5));
                  this.day = keyCode;
               }
               break;
            case 1:
               if (this.month == 0) {
                  this.month = 11;
               } else {
                  this.month--;
               }

               calendar.set(1, this.year);
               calendar.set(2, this.month);
               calendar.set(5, 28);
               calendar.set(11, 1);
               calendar.setTime(calendar.getTime());
               calendar.add(5, 1);
               keyCode = 28 + (4 - calendar.get(5));
               if (this.day > keyCode) {
                  this.day = keyCode;
               }
               break;
            case 2:
               if (this.year > 1000) {
                  this.year--;
                  if (this.day == 29 && this.month == 1) {
                     this.day = 28;
                  }
               }
         }
      }

      this.repaint();
   }

   public final void setTime(Date date) {
      this.cal.setTime(date);
      this.year = this.cal.get(1);
      this.month = this.cal.get(2);
      this.day = this.cal.get(5);
      this.repaint();
   }

   @Override
   public void paint(Graphics g) {
      int i = this.getWidth();
      int j = this.getHeight();
      g.setColor(16777215);
      g.fillRect(0, 0, i, j);
      Font font = Font.getFont(32, 1, 0);
      String s = Integer.toString(this.day);
      if (this.day < 10) {
         s = "0" + s;
      }

      String s1 = Integer.toString(this.month + 1);
      if (this.month + 1 < 10) {
         s1 = "0" + s1;
      }

      String s2 = Integer.toString(this.year);
      String s3 = "/";
      j = j - font.getHeight() >>> 1;
      int k = font.stringWidth(s);
      int l = font.stringWidth(s1);
      int i1 = font.stringWidth(s2);
      int j1 = font.stringWidth(s3);
      int k1 = k + l + i1 + (j1 << 1);
      int l1;
      int i2;
      int k2;
      int l2;
      j1 += i2 = (l1 = (l2 = (k2 = i - k1 >>> 1) + k) + j1) + l;
      g.setColor(0);
      g.setFont(font);
      g.drawString(s3, l2, j, 20);
      g.drawString(s3, i2, j, 20);
      int j2;
      if (this.selected == 0) {
         j2 = 0;
         k1 = 16777215;
      } else {
         j2 = 16777215;
         k1 = 0;
      }

      g.setColor(j2);
      g.fillRect(k2, j, k, font.getHeight());
      g.setColor(k1);
      g.drawString(s, k2, j, 20);
      if (this.selected == 1) {
         j2 = 0;
         k1 = 16777215;
      } else {
         j2 = 16777215;
         k1 = 0;
      }

      g.setColor(j2);
      g.fillRect(l1, j, l, font.getHeight());
      g.setColor(k1);
      g.drawString(s1, l1, j, 20);
      if (this.selected == 2) {
         j2 = 0;
         k1 = 16777215;
      } else {
         j2 = 16777215;
         k1 = 0;
      }

      g.setColor(j2);
      g.fillRect(j1, j, i1, font.getHeight());
      g.setColor(k1);
      g.drawString(s2, j1, j, 20);
   }
}
