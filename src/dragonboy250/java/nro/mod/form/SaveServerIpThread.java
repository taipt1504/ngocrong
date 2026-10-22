package nro.mod.form;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.RecordStore;
import nro.GameCanvas;
import nro.mod.TaiptMod;

public class SaveServerIpThread extends Thread {
   public String serverName;
   public String host;
   public String port;

   public SaveServerIpThread(String name, String hostName, String portStr) {
      this.serverName = name;
      this.host = hostName;
      this.port = portStr;
   }

   public void run() {
      try {
         String s = this.serverName + ":" + this.host + ":" + this.port + ":0:0:0";
         TaiptMod.serverListData = AddServerForm.appendServerList(TaiptMod.serverListData, s);
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);
         dataoutputstream.writeUTF(TaiptMod.serverListData);
         byte[] abyte = bytearrayoutputstream.toByteArray();
         RecordStore recordstore = RecordStore.openRecordStore("List_Server", true);
         if (recordstore.getNumRecords() == 0) {
            recordstore.addRecord(abyte, 0, abyte.length);
         } else {
            recordstore.setRecord(1, abyte, 0, abyte.length);
         }

         recordstore.closeRecordStore();
         dataoutputstream.close();
         bytearrayoutputstream.close();
         GameCanvas.startExitDlg("Đổi IP thành công, vui lòng thoát game để tải lại dữ liệu");
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
