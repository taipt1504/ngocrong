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
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public AutoOnOffSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto On-Off");
      this.form.append(choiceAutoOnOff = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append("• Chế Độ Off");
      this.form.append(choiceOffMode = new ChoiceGroup(null, 1, new String[]{"Theo Thời Gian", "Theo Thông Báo Bảo Trì"}, new Image[2]));
      this.form.append(this.tfOffHour = new TextField("Giờ off:", String.valueOf(HeroMod.offHour), 2, 2));
      this.form.append(this.tfOffMinute = new TextField("Phút off:", String.valueOf(HeroMod.offMinute), 2, 2));
      this.form.append(this.tfOnHour = new TextField("Giờ on", String.valueOf(HeroMod.onHour), 2, 2));
      this.form.append(this.tfOnMinute = new TextField("Phút on:", String.valueOf(HeroMod.onMinute), 2, 2));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      choiceAutoOnOff.setSelectedIndex(HeroMod.autoOnOffMode, true);
      choiceOffMode.setSelectedIndex(HeroMod.offMode, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public void commandAction(javax.microedition.lcdui.Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         HeroMod.autoOnOffMode = (byte)(choiceAutoOnOff.isSelected(0) ? 0 : 1);
         HeroMod.offMode = (byte)(choiceOffMode.isSelected(0) ? 0 : 1);
         HeroMod.offHour = Integer.parseInt(this.tfOffHour.getString().trim());
         HeroMod.offMinute = Integer.parseInt(this.tfOffMinute.getString().trim());
         HeroMod.onHour = Integer.parseInt(this.tfOnHour.getString().trim());
         HeroMod.onMinute = Integer.parseInt(this.tfOnMinute.getString().trim());

         try {
            byteOut = new ByteArrayOutputStream();
            (dataOut = new DataOutputStream(byteOut)).writeByte(HeroMod.autoOnOffMode);
            dataOut.writeByte(HeroMod.offMode);
            dataOut.writeInt(HeroMod.offHour);
            dataOut.writeInt(HeroMod.offMinute);
            dataOut.writeInt(HeroMod.onHour);
            dataOut.writeInt(HeroMod.onMinute);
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

         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      HeroMod.autoOnOffMode = 1;
      HeroMod.offMode = 0;
      HeroMod.offHour = 3;
      HeroMod.offMinute = 0;
      HeroMod.onHour = 3;
      HeroMod.onMinute = 30;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoOnOff", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            HeroMod.autoOnOffMode = dataIn.readByte();
            HeroMod.offMode = dataIn.readByte();
            HeroMod.offHour = dataIn.readInt();
            HeroMod.offMinute = dataIn.readInt();
            HeroMod.onHour = dataIn.readInt();
            HeroMod.onMinute = dataIn.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
