package nro.util;

import java.io.DataInputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import nro.gfx.mFont;
import nro.net.Message;
import nro.ui.Panel;

public class NinjaUtil {
   public int index;
   public String[] subNames;
   public short taskId;
   public String[] details;
   public short[] counts;
   public String[] contentInfo;
   public String[] names;
   public short count;

   public static String getTime(int timeRemainS) {
      int i = 0;
      if (timeRemainS > 60) {
         i = timeRemainS / 60;
         timeRemainS %= 60;
      }

      int j = 0;
      if (i > 60) {
         j = i / 60;
         i %= 60;
      }

      int k = 0;
      if (j > 24) {
         k = j / 24;
         j %= 24;
      }

      String s = "";
      if (k > 0) {
         s = s + k;
         s = s + "d";
         s = s + j + "h";
      } else if (j > 0) {
         s = s + j;
         s = s + "h";
         s = s + i + "'";
      } else {
         if (i > 9) {
            s = s + i;
         } else {
            s = s + "0" + i;
         }

         s = s + ":";
         if (timeRemainS > 9) {
            s = s + timeRemainS;
         } else {
            s = s + "0" + timeRemainS;
         }
      }

      return s;
   }

   public static String getDate(int second) {
      long i = second * 1000L;
      Calendar calendar;
      (calendar = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone("GMT+7"));
      calendar.setTime(new Date(i));
      int j = calendar.get(11);
      calendar.get(12);
      int k = calendar.get(5);
      int l = calendar.get(2) + 1;
      int i1 = calendar.get(1);
      return k + "/" + l + "/" + i1 + " " + j + "h";
   }

   public static byte[] readByteArray(DataInputStream msg) {
      try {
         byte[] abyte = new byte[msg.readInt()];
         msg.read(abyte);
         return abyte;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public static String getTimeAgo(int timeRemainS) {
      int i = 0;
      if (timeRemainS > 60) {
         i = timeRemainS / 60;
      }

      timeRemainS = 0;
      if (i > 60) {
         timeRemainS = i / 60;
         i %= 60;
      }

      int j = 0;
      if (timeRemainS > 24) {
         j = timeRemainS / 24;
         timeRemainS %= 24;
      }

      String s = "";
      if (j > 0) {
         s = s + j;
         s = s + "d";
         s = s + timeRemainS + "h";
      } else if (timeRemainS > 0) {
         s = s + timeRemainS;
         s = s + "h";
         s = s + i + "'";
      } else {
         if (i == 0) {
            i = 1;
         }

         s = s + i;
         s = s + "ph";
      }

      return s;
   }

   public NinjaUtil() {
   }

   public static String getMoneys(long m) {
      String s = "";
      long i = m / 1000L + 1L;

      for (int j = 0; j < i; j++) {
         if (m < 1000L) {
            s = m + s;
            break;
         }

         long k;
         if ((k = m % 1000L) == 0L) {
            s = ".000" + s;
         } else if (k < 10L) {
            s = ".00" + k + s;
         } else if (k < 100L) {
            s = ".0" + k + s;
         } else {
            s = "." + k + s;
         }

         m /= 1000L;
      }

      return s;
   }

   public NinjaUtil(short id, byte stepIndex, String name, String detail, String[] subNameList, short[] countList, short countValue, String[] contents) {
      this.taskId = id;
      this.index = stepIndex;
      this.names = mFont.tahoma_7b_green2.splitFontArray(name, Panel.WIDTH_PANEL - 20);
      this.details = mFont.tahoma_7.splitFontArray(detail, Panel.WIDTH_PANEL - 20);
      this.subNames = subNameList;
      this.counts = countList;
      this.count = countValue;
      this.contentInfo = contents;
   }

   public static String[] split(String original, String separator) {
      MyVector myvector = new MyVector("");
      if (!original.endsWith(separator)) {
         original = original + separator;
      }

      int i = 0;

      for (int j = original.indexOf(separator); j != -1; j = original.indexOf(separator, i)) {
         myvector.addElement(original.substring(i, j));
         i = j + separator.length();
      }

      String[] astring = new String[myvector.size()];
      myvector.copyInto(astring);
      return astring;
   }

   public static String replace(String text, String regex, String replacement) {
      StringBuffer stringbuffer = new StringBuffer();

      int i;
      while ((i = text.indexOf(regex)) != -1) {
         stringbuffer.append(text.substring(0, i) + replacement);
         text = text.substring(i + regex.length());
      }

      stringbuffer.append(text);
      return stringbuffer.toString();
   }

   public static byte[] readByteArray(Message msg) {
      try {
         int i;
         if ((i = msg.reader().readInt()) > 1) {
            byte[] abyte = new byte[i];
            msg.reader().read(abyte);
            return abyte;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      return null;
   }
}
