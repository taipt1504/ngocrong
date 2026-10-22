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

public class BuffDauSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream byteIn;
   public static DataInputStream dataIn;
   public static ChoiceGroup choiceMasterBuff;
   public static ChoiceGroup choicePetBuff;
   public static ByteArrayOutputStream byteOut;
   public static DataOutputStream dataOut;
   public Form form = new Form("Thiết Lập");
   public TextField tfMasterHp;
   public TextField tfMasterKi;
   public TextField tfBuffDelay;
   public TextField tfPetHp;
   public TextField tfPetKi;
   public TextField tfPetStamina;
   public Command cmdSave;
   public Command cmdCancel;

   public void commandAction(Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         TaiptMod.masterBeanMode = (byte)(choiceMasterBuff.isSelected(0) ? 0 : (choiceMasterBuff.isSelected(1) ? 1 : 2));
         TaiptMod.masterBeanHp = Integer.parseInt(this.tfMasterHp.getString().trim());
         TaiptMod.masterBeanKi = Integer.parseInt(this.tfMasterKi.getString().trim());
         TaiptMod.masterBeanDelay = Integer.parseInt(this.tfBuffDelay.getString().trim());
         TaiptMod.petBeanMode = (byte)(choicePetBuff.isSelected(0) ? 0 : 1);
         TaiptMod.petBeanHp = Integer.parseInt(this.tfPetHp.getString().trim());
         TaiptMod.petBeanKi = Integer.parseInt(this.tfPetKi.getString().trim());
         TaiptMod.petBeanStamina = Integer.parseInt(this.tfPetStamina.getString().trim());

         try {
            byteOut = new ByteArrayOutputStream();
            (dataOut = new DataOutputStream(byteOut)).writeByte(TaiptMod.masterBeanMode);
            dataOut.writeInt(TaiptMod.masterBeanHp);
            dataOut.writeInt(TaiptMod.masterBeanKi);
            dataOut.writeInt(TaiptMod.masterBeanDelay);
            dataOut.writeByte(TaiptMod.petBeanMode);
            dataOut.writeInt(TaiptMod.petBeanHp);
            dataOut.writeInt(TaiptMod.petBeanKi);
            dataOut.writeInt(TaiptMod.petBeanStamina);
            dataOut.flush();
            dataOut.close();
            byteOut.flush();
            recordStore = RecordStore.openRecordStore("Setup_Char", true);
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

      if (cmd == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      TaiptMod.masterBeanMode = 0;
      TaiptMod.masterBeanHp = 1000;
      TaiptMod.masterBeanKi = 1000;
      TaiptMod.masterBeanDelay = 1000;
      TaiptMod.petBeanMode = 1;
      TaiptMod.petBeanHp = 1000;
      TaiptMod.petBeanKi = 1000;
      TaiptMod.petBeanStamina = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_Char", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            TaiptMod.masterBeanMode = dataIn.readByte();
            TaiptMod.masterBeanHp = dataIn.readInt();
            TaiptMod.masterBeanKi = dataIn.readInt();
            TaiptMod.masterBeanDelay = dataIn.readInt();
            TaiptMod.petBeanMode = dataIn.readByte();
            TaiptMod.petBeanHp = dataIn.readInt();
            TaiptMod.petBeanKi = dataIn.readInt();
            TaiptMod.petBeanStamina = dataIn.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public BuffDauSetupForm() {
      this.form.append("• Buff Đậu Sư Phụ");
      this.form.append(choiceMasterBuff = new ChoiceGroup(null, 1, new String[]{"Tắt", "Theo Chỉ Số", "Theo Thời Gian"}, new Image[3]));
      this.form.append(this.tfMasterHp = new TextField("Chỉ số HP sư phụ:", String.valueOf(TaiptMod.masterBeanHp), 500, 2));
      this.form.append(this.tfMasterKi = new TextField("Chỉ số KI sư phụ:", String.valueOf(TaiptMod.masterBeanKi), 500, 2));
      this.form.append(this.tfBuffDelay = new TextField("Buff đậu sau X millis:", String.valueOf(TaiptMod.masterBeanDelay), 500, 2));
      this.form.append("• Buff Đậu Đệ Tử");
      this.form.append(choicePetBuff = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfPetHp = new TextField("Chỉ số HP đệ tử:", String.valueOf(TaiptMod.petBeanHp), 500, 2));
      this.form.append(this.tfPetKi = new TextField("Chỉ số KI đệ tử:", String.valueOf(TaiptMod.petBeanKi), 500, 2));
      this.form.append(this.tfPetStamina = new TextField("Chỉ số TL đệ tử:", String.valueOf(TaiptMod.petBeanStamina), 2, 2));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      choiceMasterBuff.setSelectedIndex(TaiptMod.masterBeanMode, true);
      choicePetBuff.setSelectedIndex(TaiptMod.petBeanMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }
}
