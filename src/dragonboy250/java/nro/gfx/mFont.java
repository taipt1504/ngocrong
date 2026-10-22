package nro.gfx;

import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.FireWorkMn;
import nro.util.MyVector;
import nro.util.mSystem;

public final class mFont {
   public static String str = " 0123456789+-*='_?.,<>/[]{}!@#$%^&*():aáàảãạâấầẩẫậăắằẳẵặbcdđeéèẻẽẹêếềểễệfghiíìỉĩịjklmnoóòỏõọôốồổỗộơớờởỡợpqrstuúùủũụưứừửữựvxyýỳỷỹỵzwAÁÀẢÃẠĂẰẮẲẴẶÂẤẦẨẪẬBCDĐEÉÈẺẼẸÊẾỀỂỄỆFGHIÍÌỈĨỊJKLMNOÓÒỎÕỌÔỐỒỔỖỘƠỚỜỞỠỢPQRSTUÚÙỦŨỤƯỨỪỬỮỰVXYÝỲỶỸỴZW";
   public static mFont tahoma_7b_red = new mFont(str, "/myfont/tahoma_7b_red.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_blue = new mFont(str, "/myfont/tahoma_7b_blue.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_white = new mFont(str, "/myfont/tahoma_7b_white.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_yellow = new mFont(str, "/myfont/tahoma_7b_yellow.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_yellowSmall = new mFont(str, "/myfont/tahoma_7b_yellow.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_dark = new mFont(str, "/myfont/tahoma_7b_brown.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_green2 = new mFont(str, "/myfont/tahoma_7b_green2.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_green = new mFont(str, "/myfont/tahoma_7b_green.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_focus = new mFont(str, "/myfont/tahoma_7b_focus.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7b_unfocus = new mFont(str, "/myfont/tahoma_7b_unfocus.png", "/myfont/tahoma_7b", 0);
   public static mFont tahoma_7 = new mFont(str, "/myfont/tahoma_7.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_blue1 = new mFont(str, "/myfont/tahoma_7_blue1.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_green2 = new mFont(str, "/myfont/tahoma_7_green2.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_yellow = new mFont(str, "/myfont/tahoma_7_yellow.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_grey = new mFont(str, "/myfont/tahoma_7_grey.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_red = new mFont(str, "/myfont/tahoma_7_red.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_blue = new mFont(str, "/myfont/tahoma_7_blue.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_green = new mFont(str, "/myfont/tahoma_7_green.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_7_white = new mFont(str, "/myfont/tahoma_7_white.png", "/myfont/tahoma_7", 0);
   public static mFont tahoma_8b = new mFont(str, "/myfont/tahoma_8b.png", "/myfont/tahoma_8b", -1);
   public static mFont number_yellow = new mFont(" 0123456789+-", "/myfont/number_yellow.png", "/myfont/number", 0);
   public static mFont number_red = new mFont(" 0123456789+-", "/myfont/number_red.png", "/myfont/number", 0);
   public static mFont number_green = new mFont(" 0123456789+-", "/myfont/number_green.png", "/myfont/number", 0);
   public static mFont number_gray = new mFont(" 0123456789+-", "/myfont/number_gray.png", "/myfont/number", 0);
   public static mFont number_orange = new mFont(" 0123456789+-", "/myfont/number_orange.png", "/myfont/number", 0);
   public static mFont bigNumber_red = number_red;
   public static mFont bigNumber_While = tahoma_7b_white;
   public static mFont bigNumber_yellow = number_yellow;
   public static mFont bigNumber_green = number_green;
   public static mFont bigNumber_orange = number_orange;
   public static mFont bigNumber_blue = tahoma_7_blue1;
   public static mFont nameFontRed = tahoma_7_red;
   public static mFont nameFontYellow = tahoma_7_yellow;
   public static mFont nameFontGreen = tahoma_7_green;
   public static mFont tahoma_7_greySmall = tahoma_7_grey;
   public static mFont tahoma_7_yellowSmall = tahoma_7_yellow;
   public static mFont tahoma_7b_green2Small = tahoma_7b_green2;
   public static mFont tahoma_7_whiteSmall = tahoma_7_white;
   public static mFont tahoma_7b_greenSmall = tahoma_7b_green;
   public static mFont tahoma_7_blue1Small = tahoma_7_blue1;
   public String strFont;
   public int space;
   public String pathImage;
   public Image imgFont;
   public int[][] fImages;
   public int height;

   public final void drawStringBd(mGraphics g, String st, int x, int y, int align, mFont font) {
      this.drawString(g, st, x, y, align, font);
   }

   public final void drawString(mGraphics g, String st, int x, int y, int align, mFont font) {
      int i = st.length();
      if (align == 0) {
         align = x;
      } else if (align == 1) {
         align = x - this.getWidth(st);
      } else {
         align = x - (this.getWidth(st) >> 1);
      }

      for (int j = 0; j < i; j++) {
         if ((x = this.strFont.indexOf(st.charAt(j))) == -1) {
            x = 0;
         }

         if (x >= 0) {
            if (!GameCanvas.lowGraphic) {
               g.drawRegion(font.imgFont, this.fImages[x][0], this.fImages[x][1], this.fImages[x][2], this.fImages[x][3], 0, align + 1, y, 20);
               g.drawRegion(font.imgFont, this.fImages[x][0], this.fImages[x][1], this.fImages[x][2], this.fImages[x][3], 0, align, y + 1, 20);
            }

            g.drawRegion(this.imgFont, this.fImages[x][0], this.fImages[x][1], this.fImages[x][2], this.fImages[x][3], 0, align, y, 20);
         }

         align += this.fImages[x][2] + this.space;
      }
   }

   public final int getWidth() {
      return this.height;
   }

   public final String[] splitFontArray(String src, int lineWidth) {
      MyVector myvector = new MyVector("vLine");
      String s = "";

      for (int i = 0; i < src.length(); i++) {
         if (src.charAt(i) != '\n' && src.charAt(i) != '\b') {
            s = s + src.charAt(i);
            if (this.getWidth(s) > lineWidth) {
               int j = s.length() - 1;

               while (j >= 0 && s.charAt(j) != ' ') {
                  j--;
               }

               if (j < 0) {
                  j = s.length() - 1;
               }

               myvector.addElement(s.substring(0, j));
               i = i - (s.length() - j) + 1;
               s = "";
            }

            if (i == src.length() - 1 && !s.trim().equals("")) {
               myvector.addElement(s);
            }
         } else {
            myvector.addElement(s);
            s = "";
         }
      }

      MyVector myvector1 = myvector;
      String[] astring = new String[myvector.size()];

      for (int k = 0; k < myvector1.size(); k++) {
         astring[k] = myvector1.elementAt(k).toString();
      }

      return astring;
   }

   public mFont(String fontChars, String imagePath, String dataPath, int charSpace) {
      try {
         this.strFont = fontChars;
         this.space = charSpace;
         this.pathImage = imagePath;
         Object object = null;
         this.imgFont = mSystem.load(this.pathImage);

         try {
            DataInputStream datainputstream = new DataInputStream(FireWorkMn.loadResourceStream(dataPath));
            this.fImages = new int[datainputstream.readShort()][];

            for (int i = 0; i < this.fImages.length; i++) {
               this.fImages[i] = new int[4];
               this.fImages[i][0] = datainputstream.readShort();
               this.fImages[i][1] = datainputstream.readShort();
               this.fImages[i][2] = datainputstream.readShort();
               this.fImages[i][3] = datainputstream.readShort();
               int j = this.fImages[i][3];
               this.height = j;
            }
         } catch (Exception exception) {
            try {
               ((DataInputStream)object).close();
            } catch (IOException ioexception) {
               ioexception.printStackTrace();
            }
         }
      } catch (Exception exception1) {
         exception1.printStackTrace();
         System.out.println("paht data:" + imagePath);
      }
   }

   public final int getWidth(String s) {
      int i = 0;

      for (int j = 0; j < s.length(); j++) {
         int k;
         if ((k = this.strFont.indexOf(s.charAt(j))) == -1) {
            k = 0;
         }

         i += this.fImages[k][2] + this.space;
      }

      return i;
   }

   public final void drawStringCenter(mGraphics g, String st, int x, int y, int align) {
      this.drawString(g, st, x, y, 2);
   }

   public final void drawString(mGraphics g, String st, int x, int y, int align) {
      int i = st.length();
      if (align == 0) {
         align = x;
      } else if (align == 1) {
         align = x - this.getWidth(st);
      } else {
         align = x - (this.getWidth(st) >> 1);
      }

      for (int j = 0; j < i; j++) {
         if ((x = this.strFont.indexOf(st.charAt(j))) == -1) {
            x = 0;
         }

         if (x >= 0) {
            g.drawRegion(this.imgFont, this.fImages[x][0], this.fImages[x][1], this.fImages[x][2], this.fImages[x][3], 0, align, y, 20);
         }

         align += this.fImages[x][2] + this.space;
      }
   }
}
