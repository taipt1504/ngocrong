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

public class AutoOnOffSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream byteIn;
   public static DataInputStream dataIn;
   public static ChoiceGroup choiceAutoOnOff;
   public static ChoiceGroup choiceOffMode;
   public static ByteArrayOutputStream byteOut;
   public static DataOutputStream dataOut;
   public Form form;
   public TextField tfOffHour;
   public TextField tfOffMinute;
   public TextField tfOnHour;
   public TextField tfOnMinute;
   public Command cmdSave;
   public Command cmdCancel;

   public AutoOnOffSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto On-Off");
      this.form.append(choiceAutoOnOff = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append("• Chế Độ Off");
      this.form.append(choiceOffMode = new ChoiceGroup(null, 1, new String[]{"Theo Thời Gian", "Theo Thông Báo Bảo Trì"}, new Image[2]));
      this.form.append(this.tfOffHour = new TextField("Giờ off:", String.valueOf(TaiptMod.offHour), 2, 2));
      this.form.append(this.tfOffMinute = new TextField("Phút off:", String.valueOf(TaiptMod.offMinute), 2, 2));
      this.form.append(this.tfOnHour = new TextField("Giờ on", String.valueOf(TaiptMod.onHour), 2, 2));
      this.form.append(this.tfOnMinute = new TextField("Phút on:", String.valueOf(TaiptMod.onMinute), 2, 2));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      choiceAutoOnOff.setSelectedIndex(TaiptMod.autoOnOffMode, true);
      choiceOffMode.setSelectedIndex(TaiptMod.offMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.autoOnOffMode = (byte)(choiceAutoOnOff.isSelected(0) ? 0 : 1);
         TaiptMod.offMode = (byte)(choiceOffMode.isSelected(0) ? 0 : 1);
         TaiptMod.offHour = Integer.parseInt(this.tfOffHour.getString().trim());
         TaiptMod.offMinute = Integer.parseInt(this.tfOffMinute.getString().trim());
         TaiptMod.onHour = Integer.parseInt(this.tfOnHour.getString().trim());
         TaiptMod.onMinute = Integer.parseInt(this.tfOnMinute.getString().trim());

         try {
            byteOut = new ByteArrayOutputStream();
            (dataOut = new DataOutputStream(byteOut)).writeByte(TaiptMod.autoOnOffMode);
            dataOut.writeByte(TaiptMod.offMode);
            dataOut.writeInt(TaiptMod.offHour);
            dataOut.writeInt(TaiptMod.offMinute);
            dataOut.writeInt(TaiptMod.onHour);
            dataOut.writeInt(TaiptMod.onMinute);
            dataOut.flush();
            dataOut.close();
            byteOut.flush();
            recordStore = RecordStore.openRecordStore("Setup_AutoOnOff", true);
            byte[] abyte = byteOut.toByteArray();
            byteOut.close();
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

   static {
      TaiptMod.autoOnOffMode = 1;
      TaiptMod.offMode = 0;
      TaiptMod.offHour = 3;
      TaiptMod.offMinute = 0;
      TaiptMod.onHour = 3;
      TaiptMod.onMinute = 30;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoOnOff", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            TaiptMod.autoOnOffMode = dataIn.readByte();
            TaiptMod.offMode = dataIn.readByte();
            TaiptMod.offHour = dataIn.readInt();
            TaiptMod.offMinute = dataIn.readInt();
            TaiptMod.onHour = dataIn.readInt();
            TaiptMod.onMinute = dataIn.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
