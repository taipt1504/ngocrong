package nro.mod.form;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.mod.TaiptMod;
import nro.screen.GameScr;

public class RemoteControlSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup cgOnOff;
   public static ByteArrayOutputStream baos;
   public static DataOutputStream dos;
   public Form form;
   public TextField tfFirebaseUrl;
   public TextField tfUserId;
   public Command cmdSave;
   public Command cmdCancel;

   public final void show() {
      cgOnOff.setSelectedIndex(TaiptMod.remoteControlMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   static {
      TaiptMod.remoteControlMode = 1;
      // no default endpoint: the user must enter their own Firebase database
      TaiptMod.firebaseUrl = "";
      TaiptMod.firebaseUserId = "";

      try {
         recordStore = RecordStore.openRecordStore("Setup_Controller", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.remoteControlMode = dis.readByte();
            TaiptMod.firebaseUrl = dis.readUTF();
            TaiptMod.firebaseUserId = dis.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public RemoteControlSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Điều Khiển Từ Xa");
      this.form.append(cgOnOff = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfFirebaseUrl = new TextField("FIREBASE URL:", TaiptMod.firebaseUrl, 5000, 0));
      this.form.append(this.tfUserId = new TextField("UserID:", TaiptMod.firebaseUserId, 5000, 0));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.remoteControlMode = (byte)(cgOnOff.isSelected(0) ? 0 : 1);
         TaiptMod.firebaseUrl = this.tfFirebaseUrl.getString().trim();
         TaiptMod.firebaseUserId = this.tfUserId.getString().trim();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.remoteControlMode);
            dos.writeUTF(TaiptMod.firebaseUrl);
            dos.writeUTF(TaiptMod.firebaseUserId);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("Setup_Controller", true);
            byte[] abyte = baos.toByteArray();
            baos.close();
            if (recordStore.getNumRecords() == 0) {
               recordStore.addRecord(abyte, 0, abyte.length);
            } else {
               recordStore.setRecord(1, abyte, 0, abyte.length);
            }

            recordStore.closeRecordStore();
         } catch (Exception exception) {
         }

         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }
}
