package nro.util;

import java.util.Random;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.net.Service;

public final class Res {
   public static short[] sinz = new short[]{
      0,
      18,
      36,
      54,
      71,
      89,
      107,
      125,
      143,
      160,
      178,
      195,
      213,
      230,
      248,
      265,
      282,
      299,
      316,
      333,
      350,
      367,
      384,
      400,
      416,
      433,
      449,
      465,
      481,
      496,
      512,
      527,
      543,
      558,
      573,
      587,
      602,
      616,
      630,
      644,
      658,
      672,
      685,
      698,
      711,
      724,
      737,
      749,
      761,
      773,
      784,
      796,
      807,
      818,
      828,
      839,
      849,
      859,
      868,
      878,
      887,
      896,
      904,
      912,
      920,
      928,
      935,
      943,
      949,
      956,
      962,
      968,
      974,
      979,
      984,
      989,
      994,
      998,
      1002,
      1005,
      1008,
      1011,
      1014,
      1016,
      1018,
      1020,
      1022,
      1023,
      1023,
      1024,
      1024
   };
   public static Random r = new Random();
   public static boolean isIcon;
   public static short[] cosz;
   public static boolean isBig;
   public static int[] tanz;

   public static int pow(int base, int exponent) {
      exponent = 1;

      for (int i = 0; i < 2; i++) {
         exponent *= base;
      }

      return exponent;
   }

   public static final int sin(int a) {
      if ((a = fixangle(a)) >= 0 && a < 90) {
         return sinz[a];
      } else if (a >= 90 && a < 180) {
         return sinz[180 - a];
      } else {
         return a >= 180 && a < 270 ? -sinz[a - 180] : -sinz[360 - a];
      }
   }

   public static void paintOnScreenDebug(mGraphics g) {
      mFont.tahoma_7b_dark.drawString(g, "check Controller= " + Service.logController, 3, 55, 0);
      mFont.tahoma_7b_dark.drawString(g, "check Map= " + Service.logMap, 3, 75, 0);
   }

   public static int random_Am(int a, int b) {
      a += r.nextInt(b - a);
      int b0 = 2;
      if (r.nextInt(b0) == 0) {
         a = -a;
      }

      return a;
   }

   public static int random_Am_0(int a) {
      int i = 0;

      while (i == 0) {
         i = r.nextInt() % a;
      }

      return i;
   }

   public static int distance(int x1, int y1, int x2, int y2) {
      return sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
   }

   public static int random(int a) {
      return r.nextInt(a);
   }

   public static void init() {
      cosz = new short[91];
      tanz = new int[91];

      for (int i = 0; i <= 90; i++) {
         cosz[i] = sinz[90 - i];
         if (cosz[i] == 0) {
            tanz[i] = Integer.MAX_VALUE;
         } else {
            tanz[i] = (sinz[i] << 10) / cosz[i];
         }
      }
   }

   static {
      String[] astring = new String[]{
         "<color=#ff0000ff>[  LOG_CAT  ]</color>",
         "<color=#ff0000ff>[LOG_SESSION]</color>",
         "<color=#ffff00ff>[LOG_SESSION]</color>",
         "<color=#ff0000ff>[LOG_MOBILE ]</color>",
         ""
      };
      new MyVector("");
   }

   public static final int angle(int dx, int dy) {
      int k;
      if (dx == 0) {
         k = dy > 0 ? 90 : 270;
      } else {
         int i = Math.abs((dy << 10) / dx);
         int j = 0;

         while (true) {
            if (j <= 90) {
               if (tanz[j] < i) {
                  j++;
                  continue;
               }

               k = j;
            } else {
               k = 0;
            }

            i = k;
            if (dy >= 0 && dx < 0) {
               i = 180 - i;
            }

            if (dy < 0 && dx < 0) {
               i += 180;
            }

            if (dy >= 0 || dx < 0) {
               return i;
            }

            k = 360 - i;
            break;
         }
      }

      return k;
   }

   public static final int fixangle(int angle) {
      if (angle >= 360) {
         angle -= 360;
      }

      if (angle < 0) {
         angle += 360;
      }

      return angle;
   }

   public static boolean containsIgnoreCase(String str, String sub) {
      return str.toLowerCase().indexOf(sub.toLowerCase()) != -1;
   }

   public static void err(String s) {
   }

   public static int sqrt(int a) {
      if (a <= 0) {
         return 0;
      }

      int i = (a + 1) / 2;

      int j;
      do {
         j = i;
         i = i / 2 + a / (i * 2);
      } while (Math.abs(j - i) > 1);

      return i;
   }

   public static String changeString(String str) {
      if (mSystem.clientType != 7) {
         return str;
      }

      if (Char.myCharz() != null && Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId >= 10) {
         return str;
      }

      if (str.indexOf("Gohan") != -1) {
         str = replace(str, "Gohan", "Hango");
      }

      if (str.indexOf("Gôhan") != -1) {
         str = replace(str, "Gôhan", "Hango");
      }

      if (str.indexOf("Bunma") != -1) {
         str = replace(str, "Bunma", "Mabun");
      }

      if (str.indexOf("Bunman") != -1) {
         str = replace(str, "Bunman", "Mabun");
      }

      if (str.indexOf("Bun ma") != -1) {
         str = replace(str, "Bun ma", "Mabun");
      }

      if (str.indexOf("Đậu thần") != -1) {
         str = replace(str, "Đậu thần", "Cây thần");
      }

      if (str.indexOf("Mabu") != -1) {
         str = replace(str, "Mabu", "Buma");
      }

      if (str.indexOf("Ma bư") != -1) {
         str = replace(str, "Ma bư", "Buma");
      }

      if (str.indexOf("Xayda") != -1) {
         str = replace(str, "Xayda", "Dasay");
      }

      if (str.indexOf("Xay da") != -1) {
         str = replace(str, "Xay da", "Dasay");
      }

      if (str.indexOf("Namếc") != -1) {
         str = replace(str, "Namếc", "Mecda");
      }

      if (str.indexOf("Na mếc") != -1) {
         str = replace(str, "Na mếc", "Mecda");
      }

      if (str.indexOf("Namek") != -1) {
         str = replace(str, "Namek", "Mecda");
      }

      if (str.indexOf("Rồng thần") != -1) {
         str = replace(str, "Rồng thần", "Rồng đất");
      }

      if (str.indexOf("Kame") != -1) {
         str = replace(str, "Kame", "Meka");
      }

      if (str.indexOf("Vegeta") != -1) {
         str = replace(str, "Vegeta", "Tageve");
      }

      if (str.indexOf("Kakalot") != -1) {
         str = replace(str, "Kakalot", "Lotkaka");
      }

      if (str.indexOf("Broly") != -1) {
         str = replace(str, "Broly", "Lybro");
      }

      if (str.indexOf("Ngọc rồng") != -1) {
         str = replace(str, "Ngọc rồng", "Ngọc thần");
      }

      if (str.indexOf("ngọc rồng") != -1) {
         str = replace(str, "ngọc rồng", "Ngọc thần");
      }

      if (str.indexOf("Radic") != -1) {
         str = replace(str, "Radic", "Dicra");
      }

      if (str.indexOf("Ra dic") != -1) {
         str = replace(str, "Ra dic", "Dicra");
      }

      if (str.indexOf("Ra đíc") != -1) {
         str = replace(str, "Ra đíc", "Dicra");
      }

      if (str.indexOf("Cadic") != -1) {
         str = replace(str, "Cadic", "Dicca");
      }

      if (str.indexOf("Ca dic") != -1) {
         str = replace(str, "Ca dic", "Dicca");
      }

      if (str.indexOf("Ca đíc") != -1) {
         str = replace(str, "Ca đíc", "Dicca");
      }

      if (str.indexOf("Quy lão") != -1) {
         str = replace(str, "Quy lão", "Lão");
      }

      if (str.indexOf("quy lão") != -1) {
         str = replace(str, "quy lão", "lão");
      }

      if (str.indexOf("QuyLão") != -1) {
         str = replace(str, "Quy Lão", "Lão");
      }

      if (str.indexOf("Santa") != -1) {
         str = replace(str, "Santa", "Tasan");
      }

      if (str.indexOf("Hạt Mít") != -1) {
         str = replace(str, "Hạt Mít", "Hạt Dẻ");
      }

      if (str.indexOf("Hạt mít") != -1) {
         str = replace(str, "Hạt mít", "Hạt dẻ");
      }

      if (str.indexOf("Tàu bảy bảy") != -1) {
         str = replace(str, "Tàu bảy bảy", "Tàu tàu");
      }

      if (str.indexOf("Uron") != -1) {
         str = replace(str, "Uron", "Onru");
      }

      if (str.indexOf("U ron") != -1) {
         str = replace(str, "U ron", "Onru");
      }

      if (str.indexOf("Urôn") != -1) {
         str = replace(str, "Urôn", "Onru");
      }

      if (str.indexOf("Ngọc Rồng") != -1) {
         str = replace(str, "Ngọc Rồng", "Ngọc thần");
      }

      if (str.indexOf("Ngọc rồng") != -1) {
         str = replace(str, "Ngọc rồng", "Ngọc thần");
      }

      if (str.indexOf("Fide") != -1) {
         str = replace(str, "Fide", "Defi");
      }

      if (str.indexOf("Vegeta") != -1) {
         str = replace(str, "Vegeta", "Tageve");
      }

      if (str.indexOf("Moori") != -1) {
         str = replace(str, "Moori", "Rimoo");
      }

      if (str.indexOf("Aru") != -1) {
         str = replace(str, "Aru", "Ura");
      }

      if (str.indexOf("Kamejoko") != -1) {
         str = replace(str, "Kamejoko", "Kojomeka");
      }

      if (str.indexOf("kamejoko") != -1) {
         str = replace(str, "kamejoko", "kojomeka");
      }

      if (str.indexOf("Kame") != -1) {
         str = replace(str, "Kame", "Meka");
      }

      if (str.indexOf("kame") != -1) {
         str = replace(str, "kame", "meka");
      }

      if (str.indexOf("Masenko") != -1) {
         str = replace(str, "Masenko", "Kosenma");
      }

      if (str.indexOf("Thái Dương Hạ San") != -1) {
         str = replace(str, "Thái Dương Hạ San", "Hạ Dương");
      }

      if (str.indexOf("Solar flare") != -1) {
         str = replace(str, "Solar flare", "Solar");
      }

      if (str.indexOf("Quả cầu kênh khi") != -1) {
         str = replace(str, "Quả cầu kênh khi", "Quả cầu");
      }

      if (str.indexOf("Genki-Dama") != -1) {
         str = replace(str, "Genki-Dama", "Dama");
      }

      if (str.indexOf("Genki-Dama") != -1) {
         str = replace(str, "Genki-Dama", "Dama");
      }

      if (str.indexOf("Makankosappo") != -1) {
         str = replace(str, "Makankosappo", "Oppasoknakam");
      }

      return str;
   }

   public static int getDistance(int x, int y) {
      return sqrt(x * x + y * y);
   }

   public static void outz(String s) {
   }

   public static int random(int a, int b) {
      return a == b ? a : a + r.nextInt(b - a);
   }

   public static String formatNumber(long number) {
      String s;
      if (number >= 1000000000L) {
         String s1 = mResources.billion;
         long i = number % 1000000000L / 10000000L;
         long j = number / 1000000000L;
         String s2 = String.valueOf(j);
         if (i >= 10L) {
            if (i % 10L == 0L) {
               i /= 10L;
            }

            s = s2 + "," + i + s1;
         } else if (i > 0L) {
            s = s2 + ",0" + i + s1;
         } else {
            s = s2 + s1;
         }
      } else if (number >= 1000000L) {
         String s3 = mResources.million;
         long k = number % 1000000L / 10000L;
         long i1 = number / 1000000L;
         String s5 = String.valueOf(i1);
         if (k >= 10L) {
            if (k % 10L == 0L) {
               k /= 10L;
            }

            s = s5 + "," + k + s3;
         } else if (k > 0L) {
            s = s5 + ",0" + k + s3;
         } else {
            s = s5 + s3;
         }
      } else if (number >= 10000L) {
         String s4 = "k";
         long l = number % 1000L / 10L;
         long j1 = number / 1000L;
         String s6 = String.valueOf(j1);
         if (l >= 10L) {
            if (l % 10L == 0L) {
               l /= 10L;
            }

            s = s6 + "," + l + s4;
         } else if (l > 0L) {
            s = s6 + ",0" + l + s4;
         } else {
            s = s6 + s4;
         }
      } else {
         s = String.valueOf(number);
      }

      return s;
   }

   public static boolean inRect(int x1, int y1, int width, int height, int x2, int y2) {
      return x2 >= x1 && x2 <= x1 + width && y2 >= y1 && y2 <= y1 + height;
   }

   public static String replace(String _text, String _searchStr, String _replacementStr) {
      StringBuffer stringbuffer = new StringBuffer();
      int i = _text.indexOf(_searchStr);
      int j = 0;
      int k = _searchStr.length();

      while (i != -1) {
         stringbuffer.append(_text.substring(j, i)).append(_replacementStr);
         j = i + k;
         i = _text.indexOf(_searchStr, j);
      }

      stringbuffer.append(_text.substring(j, _text.length()));
      return stringbuffer.toString();
   }

   public static void updateCheckLog() {
      long i = mSystem.currentTimeMillis();
      if (Service.curCheckController - i > 5000L) {
         Service.gI().sendCheckController();
      }

      if (Service.curCheckMap - i > 5000L) {
         Service.gI().sendCheckMap();
      }
   }

   public static final int cos(int a) {
      if ((a = fixangle(a)) >= 0 && a < 90) {
         return cosz[a];
      } else if (a >= 90 && a < 180) {
         return -cosz[180 - a];
      } else {
         return a >= 180 && a < 270 ? -cosz[a - 180] : cosz[360 - a];
      }
   }

   public static int abs(int i) {
      return i > 0 ? i : -i;
   }

   public static String[] split(String original, String separator, int count) {
      int i;
      String[] astring;
      if ((i = original.indexOf(separator)) >= 0) {
         astring = split(original.substring(i + separator.length()), separator, count + 1);
      } else {
         astring = new String[count + 1];
         i = original.length();
      }

      astring[count] = original.substring(0, i);
      return astring;
   }

   public static String formatNumber2(long number) {
      String s;
      if (number >= 1000000000L) {
         String s1 = mResources.billion;
         long i = number % 1000000000L / 100000000L;
         long j = number / 1000000000L;
         String s2 = String.valueOf(j);
         if (i > 0L) {
            s = s2 + "," + i + s1;
         } else {
            s = s2 + s1;
         }
      } else if (number >= 1000000L) {
         String s3 = mResources.million;
         long k = number % 1000000L / 100000L;
         long l = number / 1000000L;
         String s4 = String.valueOf(l);
         if (k > 0L) {
            s = s4 + "," + k + s3;
         } else {
            s = s4 + s3;
         }
      } else {
         s = String.valueOf(number);
      }

      return s;
   }
}
