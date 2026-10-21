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

public class AutoPorataSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup cgMode;
   public static ChoiceGroup cgPetMode;
   public static ByteArrayOutputStream baos;
   public static DataOutputStream dos;
   public Form form;
   public TextField tfHpMpPercent;
   public TextField tfDelayMillis;
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   static {
      HeroMod.porataMode = 0;
      HeroMod.porataHpMpPercent = 50;
      HeroMod.porataDelay = 15000;
      HeroMod.petStatusAfterFusion = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoPorata", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.porataMode = dis.readByte();
            HeroMod.porataHpMpPercent = dis.readInt();
            HeroMod.porataDelay = dis.readInt();
            HeroMod.petStatusAfterFusion = dis.readByte();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public final void show() {
      cgMode.setSelectedIndex(HeroMod.porataMode, true);
      cgPetMode.setSelectedIndex(HeroMod.petStatusAfterFusion, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         HeroMod.porataMode = (byte)(cgMode.isSelected(0) ? 0 : 1);
         HeroMod.porataHpMpPercent = Integer.parseInt(this.tfHpMpPercent.getString().trim());
         HeroMod.porataDelay = Integer.parseInt(this.tfDelayMillis.getString().trim());
         HeroMod.petStatusAfterFusion = (byte)(cgPetMode.isSelected(0) ? 0 : (cgPetMode.isSelected(1) ? 1 : (cgPetMode.isSelected(2) ? 2 : 3)));

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(HeroMod.porataMode);
            dos.writeInt(HeroMod.porataHpMpPercent);
            dos.writeInt(HeroMod.porataDelay);
            dos.writeByte(HeroMod.petStatusAfterFusion);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("Setup_AutoPorata", true);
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

      if (cmd == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   public AutoPorataSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto Porata");
      this.form.append(cgMode = new ChoiceGroup(null, 1, new String[]{"Theo %HP, %MP", "Theo Thời Gian"}, new Image[2]));
      this.form.append(this.tfHpMpPercent = new TextField("%HP, %MP:", String.valueOf(HeroMod.porataHpMpPercent), 5000, 2));
      this.form.append(this.tfDelayMillis = new TextField("Dùng Porata sau X millis:", String.valueOf(HeroMod.porataDelay), 5000, 2));
      this.form.append("• Tách Hợp Thể Đệ Sẽ?");
      this.form.append(cgPetMode = new ChoiceGroup(null, 1, new String[]{"Đi Theo", "Bảo Vệ", "Tấn Công", "Về Nhà"}, new Image[4]));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }
}
