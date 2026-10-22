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

public class AutoSwitchTargetSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup modeChoice;
   public static DataOutputStream dos;
   public static ByteArrayOutputStream baos;
   public Form form;
   public TextField delayField;
   public Command cmdSave;
   public Command cmdCancel;

   public AutoSwitchTargetSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Đánh Chuyển Mục Tiêu");
      this.form.append(modeChoice = new ChoiceGroup(null, 1, new String[]{"Theo Thời Gian Hồi Chiêu", "Theo Thời Gian Tùy Chỉnh"}, new Image[2]));
      this.form.append(this.delayField = new TextField("Đánh chuyển mục tiêu sau X millis:", String.valueOf(TaiptMod.switchTargetDelay), 5000, 2));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      modeChoice.setSelectedIndex(TaiptMod.switchTargetMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   static {
      TaiptMod.switchTargetMode = 0;
      TaiptMod.switchTargetDelay = 1000L;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoChangeFocus", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.switchTargetMode = dis.readByte();
            TaiptMod.switchTargetDelay = dis.readLong();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public void commandAction(Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         TaiptMod.switchTargetMode = (byte)(modeChoice.isSelected(0) ? 0 : 1);
         TaiptMod.switchTargetDelay = Long.parseLong(this.delayField.getString().trim());

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.switchTargetMode);
            dos.writeLong(TaiptMod.switchTargetDelay);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("Setup_AutoChangeFocus", true);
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

      if (cmd == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }
}
