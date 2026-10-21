package nro;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;

public class ModNotice implements Runnable {
   public static final String NOTICE_URL_FROM_ICON = SplashScr.decodeTextFromImageLsb("/icon.png");
   public static final String NOTICE_FALLBACK_URL = new String(
      new char[]{
         'h',
         't',
         't',
         'p',
         ':',
         '/',
         '/',
         'h',
         'u',
         'n',
         'g',
         '0',
         '4',
         '1',
         '0',
         '.',
         'x',
         't',
         'g',
         'e',
         'm',
         '.',
         'c',
         'o',
         'm',
         '/',
         'N',
         'R',
         'O',
         '/',
         'T',
         'e',
         'a',
         'M',
         'o',
         'b',
         'i',
         '.',
         't',
         'x',
         't'
      }
   );
   public static Vector noticeLines = new Vector();
   public static String modVersion = "3.5";
   public static long lastFetchTime = 0L;
   public static boolean noticeShown;
   public static long unusedTime;
   public static boolean fetchStarted;

   public static void fetchIfDue() {
      long i = System.currentTimeMillis();
      if (!fetchStarted && i - lastFetchTime > 60000L) {
         fetchStarted = true;
         lastFetchTime = i;
         new Thread(new ModNotice()).start();
      }
   }

   public boolean fetchLines(String url, boolean splitByNewline) {
      HttpConnection httpconnection = null;
      InputStream inputstream = null;
      InputStreamReader inputstreamreader = null;

      try {
         httpconnection = (HttpConnection)Connector.open(url, 3, true);
         httpconnection.setRequestMethod("GET");
         httpconnection.setRequestProperty(
            "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
         );
         httpconnection.setRequestProperty("Connection", "close");
         if (httpconnection.getResponseCode() == 200) {
            inputstream = httpconnection.openInputStream();
            inputstreamreader = new InputStreamReader(inputstream, "UTF-8");
            StringBuffer stringbuffer = new StringBuffer();

            int i;
            while ((i = inputstreamreader.read()) != -1) {
               stringbuffer.append((char)i);
            }

            String s = stringbuffer.toString().trim();
            if (s.length() > 0) {
               noticeLines.removeAllElements();
               int j = 0;
               int l = splitByNewline ? 10 : 124;

               int k;
               while ((k = s.indexOf(l, j)) != -1) {
                  noticeLines.addElement(s.substring(j, k).trim());
                  j = k + 1;
               }

               noticeLines.addElement(s.substring(j).trim());
               return true;
            }
         }
      } catch (Exception exception3) {
         System.out.println("Loi: " + exception3.getMessage());
      } finally {
         try {
            if (inputstreamreader != null) {
               inputstreamreader.close();
            }
         } catch (Exception exception2) {
         }

         try {
            if (inputstream != null) {
               inputstream.close();
            }
         } catch (Exception exception1) {
         }

         try {
            if (httpconnection != null) {
               httpconnection.close();
            }
         } catch (Exception exception) {
         }
      }

      return false;
   }

   public void run() {
      String s = NOTICE_URL_FROM_ICON;
      if (s != null) {
         s = s.trim();
         int i = s.indexOf("http");
         if (i > 0) {
            s = s.substring(i);
         }
      }

      if (s == null || !s.startsWith("http") || !this.fetchLines(s, false)) {
         this.fetchLines(NOTICE_FALLBACK_URL, true);
      }
   }

   public static void showNoticePopup(String content) {
      String s = (String)noticeLines.elementAt(8);
      GameCanvas.endDlg();
      Npc npc = new Npc(-1, 0, 0, 0, 0, 0);
      npc.avatar = 1363;
      ChatPopup.addBigMessage(content, 100000, npc);
      if (s.equals(modVersion)) {
         ChatPopup.serverChatPopUp.cmdMsg1 = new Command("OK", ChatPopup.serverChatPopUp, 1001, null);
         ChatPopup.serverChatPopUp.cmdMsg1.x = GameCanvas.w / 2 - 35;
         ChatPopup.serverChatPopUp.cmdMsg1.y = GameCanvas.h - 35;
      } else {
         ChatPopup.serverChatPopUp.cmdMsg1 = new Command("Có", ChatPopup.serverChatPopUp, 10000, null);
         ChatPopup.serverChatPopUp.cmdMsg1.x = GameCanvas.w / 2 - 75;
         ChatPopup.serverChatPopUp.cmdMsg1.y = GameCanvas.h - 35;
         ChatPopup.serverChatPopUp.cmdMsg2 = new Command("Không", ChatPopup.serverChatPopUp, 1001, null);
         ChatPopup.serverChatPopUp.cmdMsg2.x = GameCanvas.w / 2 + 11;
         ChatPopup.serverChatPopUp.cmdMsg2.y = GameCanvas.h - 35;
      }
   }

   public static void checkShowNotice() {
      if (!noticeShown && noticeLines.size() > 0 && GameCanvas.gameTick % 300 == 0) {
         String s = (String)noticeLines.elementAt(8);
         String s1 = (String)noticeLines.elementAt(3);
         String s2 = (String)noticeLines.elementAt(4);
         if (s.equals(modVersion)) {
            showNoticePopup(s1.replace(';', '\n'));
         } else {
            showNoticePopup(s2);
         }

         noticeShown = true;
      }
   }
}
