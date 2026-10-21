package javax.microedition.lcdui;

import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;

public class Ticker {
   public static int PAINT_TIMEOUT = 250;
   public static int PAINT_MOVE = 5;
   public static int PAINT_GAP = 10;
   public Ticker instance = null;
   public int textPos = 0;
   public int resetTextPosTo = -1;
   public String text;

   public void setString(String str) {
      if (str == null) {
         throw new NullPointerException();
      }

      this.text = str;
   }

   public int paintContent(Graphics g) {
      Font font = Font.getDefaultFont();
      synchronized (this.instance) {
         int i = font.stringWidth(this.text) + PAINT_GAP;
         g.drawString(this.text, this.textPos, 0, 20);
         int j = this.textPos + i;

         for (DisplayAccess displayaccess = MIDletBridge.getMIDletAccess().getDisplayAccess(); j < displayaccess.getCurrent().getWidth(); j += i) {
            g.drawString(this.text, j, 0, 20);
         }

         if (this.textPos + i < 0) {
            this.resetTextPosTo = this.textPos + i;
         }
      }

      return font.getHeight();
   }

   public int getHeight() {
      return Font.getDefaultFont().getHeight();
   }

   public Ticker(String str) {
      if (str == null) {
         throw new NullPointerException();
      }

      this.instance = this;
      this.text = str;
   }

   public String getString() {
      return this.text;
   }
}
