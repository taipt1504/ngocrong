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
   public Command cmdSave;
   public Command cmdCancel;

   public final void show() {
      ttnlModeChoice.setSelectedIndex(TaiptMod.ttnlMode, true);
      namekReviveModeChoice.setSelectedIndex(TaiptMod.namekReviveMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public AutoSkillSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Tái Tạo Năng Lượng");
      this.form.append(ttnlModeChoice = new ChoiceGroup(null, 1, new String[]{"Theo Thời Gian Hồi Chiêu", "Theo %HP, %MP"}, new Image[2]));
      this.form.append(this.ttnlPercentField = new TextField("%HP, %MP tái tạo năng lượng:", String.valueOf(TaiptMod.ttnlHpMpPercent), 5000, 2));
      this.form.append("• Tự Hồi Sinh Namek");
      this.form.append(namekReviveModeChoice = new ChoiceGroup(null, 1, new String[]{"Theo Thời Gian Hồi Chiêu", "Theo %HP, %MP"}, new Image[2]));
      this.form.append(this.namekRevivePercentField = new TextField("%HP, %MP tự hồi sinh Namek:", String.valueOf(TaiptMod.namekReviveHpMpPercent), 5000, 2));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.ttnlMode = (byte)(ttnlModeChoice.isSelected(0) ? 0 : 1);
         TaiptMod.ttnlHpMpPercent = Integer.parseInt(this.ttnlPercentField.getString().trim());
         TaiptMod.namekReviveMode = (byte)(namekReviveModeChoice.isSelected(0) ? 0 : 1);
         TaiptMod.namekReviveHpMpPercent = Integer.parseInt(this.namekRevivePercentField.getString().trim());

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.ttnlMode);
            dos.writeInt(TaiptMod.ttnlHpMpPercent);
            dos.writeByte(TaiptMod.namekReviveMode);
            dos.writeInt(TaiptMod.namekReviveHpMpPercent);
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

         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      TaiptMod.ttnlMode = 0;
      TaiptMod.ttnlHpMpPercent = 50;
      TaiptMod.namekReviveHpMpPercent = 50;
      TaiptMod.namekReviveMode = 0;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoSkill", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.ttnlMode = dis.readByte();
            TaiptMod.ttnlHpMpPercent = dis.readInt();
            TaiptMod.namekReviveMode = dis.readByte();
            TaiptMod.namekReviveHpMpPercent = dis.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
