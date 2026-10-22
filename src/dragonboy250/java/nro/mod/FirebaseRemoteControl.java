package nro.mod;

import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import nro.map.TileMap;
import nro.model.Char;

public class FirebaseRemoteControl implements Runnable {
   public static long lastStartTime = 0L;
   public static boolean running = false;

   public static void startIfDue() {
      long i = System.currentTimeMillis();
      if (!running && i - lastStartTime > 60000L) {
         running = true;
         lastStartTime = i;
         new Thread(new FirebaseRemoteControl()).start();
      }
   }

   public static void pollChatCommand() {
      HttpConnection httpconnection = null;
      InputStream inputstream = null;

      try {
         Char c0 = Char.myCharz();
         if (c0 != null && c0.cName != null) {
            String s = TaiptMod.firebaseUrl + "/users/" + TaiptMod.firebaseUserId + "/chars/" + c0.cName + "/chat_cmd.json";
            httpconnection = (HttpConnection)Connector.open(s);
            httpconnection.setRequestMethod("GET");
            httpconnection.setRequestProperty(
               "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
            );
            httpconnection.setRequestProperty("Connection", "close");
            if (httpconnection.getResponseCode() == 200) {
               inputstream = httpconnection.openInputStream();
               StringBuffer stringbuffer = new StringBuffer();

               int i;
               while ((i = inputstream.read()) != -1) {
                  stringbuffer.append((char)i);
               }

               String s1 = stringbuffer.toString().trim();
               if (s1.length() > 0 && !s1.equals("null")) {
                  int j = s1.indexOf("\"text\":\"") + 8;
                  int k = s1.indexOf("\"", j);
                  if (j > 7 && k > j) {
                     String s2 = s1.substring(j, k).toLowerCase().trim();
                     TaiptMod.getInstance().handleChatCommand(s2);
                     deleteRemote(s);
                  }

                  return;
               }
            }

            return;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         return;
      } finally {
         closeQuietly(inputstream, null, httpconnection);
      }
   }

   public static void closeQuietly(InputStream in, OutputStream out, HttpConnection conn) {
      try {
         if (in != null) {
            in.close();
         }
      } catch (Exception exception2) {
      }

      try {
         if (out != null) {
            out.close();
         }
      } catch (Exception exception1) {
      }

      try {
         if (conn != null) {
            conn.close();
         }
      } catch (Exception exception) {
      }
   }

   /** Only talk to a database the user configured: an https:// URL and a user id. */
   static boolean isConfigured() {
      return TaiptMod.firebaseUrl != null && TaiptMod.firebaseUrl.startsWith("https://") && TaiptMod.firebaseUserId != null && TaiptMod.firebaseUserId.length() > 0;
   }

   public void run() {
      while (running) {
         try {
            if (TaiptMod.remoteControlMode == 0 && isConfigured()) {
               uploadCharStatus();
               pollChatCommand();
               Thread.sleep(5000L);
            } else {
               Thread.sleep(2000L);
            }
         } catch (InterruptedException interruptedexception) {
            running = false;
         } catch (Exception exception1) {
            try {
               Thread.sleep(10000L);
            } catch (Exception exception) {
            }
         }
      }
   }

   public static void deleteRemote(String url) {
      HttpConnection httpconnection = null;

      try {
         httpconnection = (HttpConnection)Connector.open(url);
         httpconnection.setRequestMethod("POST");
         httpconnection.setRequestProperty("X-HTTP-Method-Override", "DELETE");
         httpconnection.getResponseCode();
      } catch (Exception exception) {
      } finally {
         closeQuietly(null, null, httpconnection);
      }
   }

   public static void uploadCharStatus() {
      HttpConnection httpconnection = null;
      OutputStream outputstream = null;

      try {
         Char c0 = Char.myCharz();
         if (c0 != null && c0.cName != null) {
            String s = TaiptMod.firebaseUrl + "/users/" + TaiptMod.firebaseUserId + "/chars/" + c0.cName + ".json";
            httpconnection = (HttpConnection)Connector.open(s);
            httpconnection.setRequestMethod("POST");
            httpconnection.setRequestProperty(
               "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
            );
            httpconnection.setRequestProperty("Connection", "close");
            httpconnection.setRequestProperty("Content-Type", "application/json");
            httpconnection.setRequestProperty("X-HTTP-Method-Override", "PATCH");
            String s1 = "{\"sm\":"
               + c0.cPower
               + ",\"tn\":"
               + c0.cTiemNang
               + ",\"hp\":"
               + c0.cHP
               + ",\"mp\":"
               + c0.cMP
               + ",\"sd\":"
               + c0.cDamFull
               + ",\"map\":\""
               + (TileMap.mapName != null ? TileMap.mapName : "Khong xac dinh")
               + "\",\"khu\":"
               + TileMap.zoneID
               + ",\"last_update\":"
               + System.currentTimeMillis() / 1000L
               + "}";
            outputstream = httpconnection.openOutputStream();
            outputstream.write(s1.getBytes("UTF-8"));
            outputstream.flush();
            httpconnection.getResponseCode();
            return;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         return;
      } finally {
         closeQuietly(null, outputstream, httpconnection);
      }
   }
}
