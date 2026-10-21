package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;

public class AddServerForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ByteArrayOutputStream baos;
   public static DataOutputStream dos;
   public Form form = new Form("Thêm Server");
   public TextField tfName = new TextField("NAME:", "", 50, 0);
   public TextField tfIp = new TextField("IP:", "", 100, 0);
   public TextField tfPort = new TextField("PORT:", "", 10, 2);
   public javax.microedition.lcdui.Command cmdAdd;
   public javax.microedition.lcdui.Command cmdExit;
   public TextField unusedTextField;
   public javax.microedition.lcdui.Command unusedCommand;

   public final void show() {
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   static {
      HeroMod.serverListData = "Vũ trụ 1:dragon1.teamobi.com:14445:0:0:0,0,0";

      try {
         recordStore = RecordStore.openRecordStore("List_Server", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.serverListData = dis.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      if (cmd == this.cmdAdd) {
         String s = this.tfName.getString().trim();
         String s1 = this.tfIp.getString().trim();
         String s2 = this.tfPort.getString().trim();
         if (s.length() > 0 && s1.length() > 0 && s2.length() > 0) {
            Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
            SaveServerIpThread saveserveripthread = new SaveServerIpThread(s, s1, s2);
            saveserveripthread.start();
         }
      }

      if (cmd == this.cmdExit) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   public static int lastIndexOf(String str, String sub) {
      int i = -1;
      int j = 0;

      while (true) {
         int k = str.indexOf(sub, j);
         if (k == -1) {
            return i;
         }

         i = k;
         j = k + 1;
      }
   }

   public static String normalizeServerList(String servers) {
      if (servers != null && servers.length() != 0) {
         StringBuffer stringbuffer = new StringBuffer();
         int i = 0;

         int j;
         while ((j = servers.indexOf(44, i)) != -1) {
            String s = servers.substring(i, j).trim();
            if (s.length() > 0) {
               if (stringbuffer.length() > 0) {
                  stringbuffer.append(",");
               }

               stringbuffer.append(s);
               if (!s.endsWith(":0:0:0")) {
                  stringbuffer.append(":0:0:0");
               }
            }

            i = j + 1;
         }

         String s1 = servers.substring(i).trim();
         if (s1.length() > 0) {
            if (stringbuffer.length() > 0) {
               stringbuffer.append(",");
            }

            stringbuffer.append(s1);
            if (!s1.endsWith(":0:0:0")) {
               stringbuffer.append(":0:0:0");
            }
         }

         return stringbuffer.toString();
      } else {
         return "";
      }
   }

   public static String appendServer(String serverList, String server) {
      String s = ",0,0";
      int i = lastIndexOf(serverList, s);
      if (i != -1) {
         String s1 = serverList.substring(0, i);
         return s1 + "," + server + s;
      } else {
         return serverList + "," + server;
      }
   }

   public static String appendServerList(String serverList, String newServers) {
      if (serverList != null && newServers != null && newServers.length() != 0) {
         String s = ",0,0";
         int i = lastIndexOf(serverList, s);
         String s1 = normalizeServerList(newServers);
         if (i == -1) {
            return serverList + "," + s1;
         }

         String s2 = serverList.substring(0, i);
         String s3 = !s2.endsWith(",") && !s1.startsWith(",") ? "," : "";
         return s2 + s3 + s1 + s;
      } else {
         return serverList;
      }
   }

   public static int findLastIndex(String str, String sub) {
      int i = -1;
      int j = 0;

      while (true) {
         int k = str.indexOf(sub, j);
         if (k == -1) {
            return i;
         }

         i = k;
         j = k + 1;
      }
   }

   public AddServerForm() {
      this.form.append(this.tfName);
      this.form.append(this.tfIp);
      this.form.append(this.tfPort);
      this.form.addCommand(this.cmdAdd = new javax.microedition.lcdui.Command("Thêm", 4, 1));
      this.form.addCommand(this.cmdExit = new javax.microedition.lcdui.Command("Thoát", 2, 1));
      this.form.setCommandListener(this);
   }
}
