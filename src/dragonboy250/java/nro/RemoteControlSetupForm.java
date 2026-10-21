package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;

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
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public final void show() {
      cgOnOff.setSelectedIndex(HeroMod.remoteControlMode, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   static {
      HeroMod.remoteControlMode = 1;
      // no default endpoint: the user must enter their own Firebase database
      HeroMod.firebaseUrl = "";
      HeroMod.firebaseUserId = "";

      try {
         recordStore = RecordStore.openRecordStore("Setup_Controller", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.remoteControlMode = dis.readByte();
            HeroMod.firebaseUrl = dis.readUTF();
            HeroMod.firebaseUserId = dis.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public RemoteControlSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Điều Khiển Từ Xa");
      this.form.append(cgOnOff = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfFirebaseUrl = new TextField("FIREBASE URL:", HeroMod.firebaseUrl, 5000, 0));
      this.form.append(this.tfUserId = new TextField("UserID:", HeroMod.firebaseUserId, 5000, 0));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public void commandAction(javax.microedition.lcdui.Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         HeroMod.remoteControlMode = (byte)(cgOnOff.isSelected(0) ? 0 : 1);
         HeroMod.firebaseUrl = this.tfFirebaseUrl.getString().trim();
         HeroMod.firebaseUserId = this.tfUserId.getString().trim();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(HeroMod.remoteControlMode);
            dos.writeUTF(HeroMod.firebaseUrl);
            dos.writeUTF(HeroMod.firebaseUserId);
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

         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }
}
