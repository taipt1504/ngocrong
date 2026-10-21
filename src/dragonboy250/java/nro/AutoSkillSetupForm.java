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

public class AutoSkillSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup ttnlModeChoice;
   public static ChoiceGroup namekReviveModeChoice;
   public static ByteArrayOutputStream baos;
   public static DataOutputStream dos;
   public Form form;
   public TextField ttnlPercentField;
   public TextField namekRevivePercentField;
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public final void show() {
      ttnlModeChoice.setSelectedIndex(HeroMod.ttnlMode, true);
      namekReviveModeChoice.setSelectedIndex(HeroMod.namekReviveMode, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public AutoSkillSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Tái Tạo Năng Lượng");
      this.form.append(ttnlModeChoice = new ChoiceGroup(null, 1, new String[]{"Theo Thời Gian Hồi Chiêu", "Theo %HP, %MP"}, new Image[2]));
      this.form.append(this.ttnlPercentField = new TextField("%HP, %MP tái tạo năng lượng:", String.valueOf(HeroMod.ttnlHpMpPercent), 5000, 2));
      this.form.append("• Tự Hồi Sinh Namek");
      this.form.append(namekReviveModeChoice = new ChoiceGroup(null, 1, new String[]{"Theo Thời Gian Hồi Chiêu", "Theo %HP, %MP"}, new Image[2]));
      this.form.append(this.namekRevivePercentField = new TextField("%HP, %MP tự hồi sinh Namek:", String.valueOf(HeroMod.namekReviveHpMpPercent), 5000, 2));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public void commandAction(javax.microedition.lcdui.Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         HeroMod.ttnlMode = (byte)(ttnlModeChoice.isSelected(0) ? 0 : 1);
         HeroMod.ttnlHpMpPercent = Integer.parseInt(this.ttnlPercentField.getString().trim());
         HeroMod.namekReviveMode = (byte)(namekReviveModeChoice.isSelected(0) ? 0 : 1);
         HeroMod.namekReviveHpMpPercent = Integer.parseInt(this.namekRevivePercentField.getString().trim());

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(HeroMod.ttnlMode);
            dos.writeInt(HeroMod.ttnlHpMpPercent);
            dos.writeByte(HeroMod.namekReviveMode);
            dos.writeInt(HeroMod.namekReviveHpMpPercent);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("Setup_AutoSkill", true);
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

   static {
      HeroMod.ttnlMode = 0;
      HeroMod.ttnlHpMpPercent = 50;
      HeroMod.namekReviveHpMpPercent = 50;
      HeroMod.namekReviveMode = 0;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoSkill", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.ttnlMode = dis.readByte();
            HeroMod.ttnlHpMpPercent = dis.readInt();
            HeroMod.namekReviveMode = dis.readByte();
            HeroMod.namekReviveHpMpPercent = dis.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
