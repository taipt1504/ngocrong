package emu;

import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import org.microemu.device.DeviceFactory;

public class StringComponent {
   public int[] breaks = new int[4];
   public boolean invertPaint = false;
   public int width;
   public int widthDecreaser;
   public int numOfBreaks;
   public String text;

   public final int getCharPositionX(int charIndex) {
      synchronized (this) {
         if (this.numOfBreaks == -1) {
            this.updateBreaks();
         }

         int i = 0;
         Font font = Font.getDefaultFont();

         for (int j = 0; j < this.numOfBreaks && charIndex >= this.breaks[j]; j++) {
            i = this.breaks[j];
         }

         return font.substringWidth(this.text, i, charIndex - i);
      }
   }

   public final void setWidthDecreaser(int decreaser) {
      synchronized (this) {
         this.widthDecreaser = decreaser;
         this.numOfBreaks = -1;
      }
   }

   public void updateBreaks() {
      if (this.text != null) {
         this.width = DeviceFactory.getDevice().getDeviceDisplay().getWidth() - this.widthDecreaser;
         int i = 0;
         int j = 0;
         this.numOfBreaks = 0;
         Font font = Font.getDefaultFont();

         for (int k = 0; k < this.text.length(); k++) {
            if (this.text.charAt(k) == ' ') {
               j = k + 1;
            }

            if (this.text.charAt(k) == '\n') {
               this.insertBreak(k);
               j = 0;
               i = k + 1;
            } else if (font.substringWidth(this.text, i, k - i + 1) > this.width) {
               if (j != 0) {
                  this.insertBreak(j);
                  k = j;
                  i = j;
               } else {
                  this.insertBreak(k);
                  i = k + 1;
               }

               j = 0;
            }
         }
      }
   }

   public final int getCharPositionY(int charIndex) {
      int i = 0;
      synchronized (this) {
         if (this.numOfBreaks == -1) {
            this.updateBreaks();
         }

         Font font = Font.getDefaultFont();

         for (int j = 0; j < this.numOfBreaks && charIndex >= this.breaks[j]; j++) {
            i += font.getHeight();
         }

         return i;
      }
   }

   public static int getCharHeight() {
      return Font.getDefaultFont().getHeight();
   }

   public final int paint(Graphics g) {
      if (this.text == null) {
         return 0;
      }

      synchronized (this) {
         if (this.numOfBreaks == -1) {
            this.updateBreaks();
         }

         Font font = Font.getDefaultFont();
         int i = 0;
         int j = 0;

         for (int k = 0; k < this.numOfBreaks; k++) {
            if (this.invertPaint) {
               g.setGrayScale(0);
            } else {
               g.setGrayScale(255);
            }

            g.fillRect(0, i, this.width, font.getHeight());
            if (this.invertPaint) {
               g.setGrayScale(255);
            } else {
               g.setGrayScale(0);
            }

            g.drawSubstring(this.text, j, this.breaks[k] - j, 0, i, 0);
            j = this.breaks[k];
            i += font.getHeight();
         }

         if (j != this.text.length() || this.text.length() == 0) {
            if (this.invertPaint) {
               g.setGrayScale(0);
            } else {
               g.setGrayScale(255);
            }

            g.fillRect(0, i, this.width, font.getHeight());
            if (this.invertPaint) {
               g.setGrayScale(255);
            } else {
               g.setGrayScale(0);
            }

            String s = this.text;
            g.drawSubstring(s, j, s.length() - j, 0, i, 0);
            i += font.getHeight();
         }

         return i;
      }
   }

   public StringComponent(String initialText) {
      synchronized (this) {
         this.width = -1;
         this.widthDecreaser = 0;
         this.setText(initialText);
      }
   }

   public final int getHeight() {
      synchronized (this) {
         if (this.numOfBreaks == -1) {
            this.updateBreaks();
         }

         Font font = Font.getDefaultFont();
         if (this.text == null) {
            return 0;
         }

         if (this.numOfBreaks == 0) {
            return font.getHeight();
         }

         int i = this.numOfBreaks * font.getHeight();
         if (this.breaks[this.numOfBreaks - 1] != this.text.length() - 1 || this.text.charAt(this.text.length() - 1) != '\n') {
            i += font.getHeight();
         }

         return i;
      }
   }

   public final void invertPaint(boolean invert) {
      synchronized (this) {
         this.invertPaint = invert;
      }
   }

   public StringComponent() {
      this((String)null);
   }

   public void insertBreak(int position) {
      int i = 0;

      while (i < this.numOfBreaks && position >= this.breaks[i]) {
         i++;
      }

      if (this.numOfBreaks + 1 == this.breaks.length) {
         int[] aint = new int[this.breaks.length + 4];
         System.arraycopy(this.breaks, 0, aint, 0, this.numOfBreaks);
         this.breaks = aint;
      }

      int[] aint1 = this.breaks;
      System.arraycopy(aint1, i, aint1, i + 1, this.numOfBreaks - i);
      this.breaks[i] = position;
      this.numOfBreaks++;
   }

   public final void setText(String newText) {
      synchronized (this) {
         this.text = newText;
         this.numOfBreaks = -1;
      }
   }
}
