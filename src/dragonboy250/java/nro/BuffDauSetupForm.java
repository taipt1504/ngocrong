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
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         HeroMod.masterBeanMode = (byte)(choiceMasterBuff.isSelected(0) ? 0 : (choiceMasterBuff.isSelected(1) ? 1 : 2));
         HeroMod.masterBeanHp = Integer.parseInt(this.tfMasterHp.getString().trim());
         HeroMod.masterBeanKi = Integer.parseInt(this.tfMasterKi.getString().trim());
         HeroMod.masterBeanDelay = Integer.parseInt(this.tfBuffDelay.getString().trim());
         HeroMod.petBeanMode = (byte)(choicePetBuff.isSelected(0) ? 0 : 1);
         HeroMod.petBeanHp = Integer.parseInt(this.tfPetHp.getString().trim());
         HeroMod.petBeanKi = Integer.parseInt(this.tfPetKi.getString().trim());
         HeroMod.petBeanStamina = Integer.parseInt(this.tfPetStamina.getString().trim());

         try {
            byteOut = new ByteArrayOutputStream();
            (dataOut = new DataOutputStream(byteOut)).writeByte(HeroMod.masterBeanMode);
            dataOut.writeInt(HeroMod.masterBeanHp);
            dataOut.writeInt(HeroMod.masterBeanKi);
            dataOut.writeInt(HeroMod.masterBeanDelay);
            dataOut.writeByte(HeroMod.petBeanMode);
            dataOut.writeInt(HeroMod.petBeanHp);
            dataOut.writeInt(HeroMod.petBeanKi);
            dataOut.writeInt(HeroMod.petBeanStamina);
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

         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      HeroMod.masterBeanMode = 0;
      HeroMod.masterBeanHp = 1000;
      HeroMod.masterBeanKi = 1000;
      HeroMod.masterBeanDelay = 1000;
      HeroMod.petBeanMode = 1;
      HeroMod.petBeanHp = 1000;
      HeroMod.petBeanKi = 1000;
      HeroMod.petBeanStamina = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_Char", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            HeroMod.masterBeanMode = dataIn.readByte();
            HeroMod.masterBeanHp = dataIn.readInt();
            HeroMod.masterBeanKi = dataIn.readInt();
            HeroMod.masterBeanDelay = dataIn.readInt();
            HeroMod.petBeanMode = dataIn.readByte();
            HeroMod.petBeanHp = dataIn.readInt();
            HeroMod.petBeanKi = dataIn.readInt();
            HeroMod.petBeanStamina = dataIn.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public BuffDauSetupForm() {
      this.form.append("• Buff Đậu Sư Phụ");
      this.form.append(choiceMasterBuff = new ChoiceGroup(null, 1, new String[]{"Tắt", "Theo Chỉ Số", "Theo Thời Gian"}, new Image[3]));
      this.form.append(this.tfMasterHp = new TextField("Chỉ số HP sư phụ:", String.valueOf(HeroMod.masterBeanHp), 500, 2));
      this.form.append(this.tfMasterKi = new TextField("Chỉ số KI sư phụ:", String.valueOf(HeroMod.masterBeanKi), 500, 2));
      this.form.append(this.tfBuffDelay = new TextField("Buff đậu sau X millis:", String.valueOf(HeroMod.masterBeanDelay), 500, 2));
      this.form.append("• Buff Đậu Đệ Tử");
      this.form.append(choicePetBuff = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfPetHp = new TextField("Chỉ số HP đệ tử:", String.valueOf(HeroMod.petBeanHp), 500, 2));
      this.form.append(this.tfPetKi = new TextField("Chỉ số KI đệ tử:", String.valueOf(HeroMod.petBeanKi), 500, 2));
      this.form.append(this.tfPetStamina = new TextField("Chỉ số TL đệ tử:", String.valueOf(HeroMod.petBeanStamina), 2, 2));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      choiceMasterBuff.setSelectedIndex(HeroMod.masterBeanMode, true);
      choicePetBuff.setSelectedIndex(HeroMod.petBeanMode, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }
}
