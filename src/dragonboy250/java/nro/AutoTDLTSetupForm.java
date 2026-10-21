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

public class AutoTDLTSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static DataOutputStream dos;
   public static ByteArrayOutputStream baos;
   public Form form;
   public TextField tfMinutes;
   public TextField tfTimes;
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public void commandAction(javax.microedition.lcdui.Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         HeroMod.tdltMinutes = Integer.parseInt(this.tfMinutes.getString().trim());
         HeroMod.tdltTimes = Integer.parseInt(this.tfTimes.getString().trim());

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeInt(HeroMod.tdltMinutes);
            dos.writeByte(HeroMod.tdltTimes);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("Setup_AutoTDLT", true);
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

   public final void show() {
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public AutoTDLTSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto TDLT");
      this.form.append(this.tfMinutes = new TextField("Số phút", String.valueOf(HeroMod.tdltMinutes), 5000, 2));
      this.form.append(this.tfTimes = new TextField("Số lần:", String.valueOf(HeroMod.tdltTimes), 5000, 2));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   static {
      HeroMod.tdltMinutes = 60;
      HeroMod.tdltTimes = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoTDLT", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.tdltMinutes = dis.readInt();
            HeroMod.tdltTimes = dis.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
