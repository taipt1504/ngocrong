package nro.mod.form;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.mod.TaiptMod;
import nro.screen.GameScr;

public class AutoTDLTSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static DataOutputStream dos;
   public static ByteArrayOutputStream baos;
   public Form form;
   public TextField tfMinutes;
   public TextField tfTimes;
   public Command cmdSave;
   public Command cmdCancel;

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.tdltMinutes = Integer.parseInt(this.tfMinutes.getString().trim());
         TaiptMod.tdltTimes = Integer.parseInt(this.tfTimes.getString().trim());

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeInt(TaiptMod.tdltMinutes);
            dos.writeByte(TaiptMod.tdltTimes);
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

         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   public final void show() {
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public AutoTDLTSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto TDLT");
      this.form.append(this.tfMinutes = new TextField("Số phút", String.valueOf(TaiptMod.tdltMinutes), 5000, 2));
      this.form.append(this.tfTimes = new TextField("Số lần:", String.valueOf(TaiptMod.tdltTimes), 5000, 2));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   static {
      TaiptMod.tdltMinutes = 60;
      TaiptMod.tdltTimes = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoTDLT", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.tdltMinutes = dis.readInt();
            TaiptMod.tdltTimes = dis.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
