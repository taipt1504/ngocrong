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
   public Command cmdSave;
   public Command cmdCancel;

   static {
      TaiptMod.porataMode = 0;
      TaiptMod.porataHpMpPercent = 50;
      TaiptMod.porataDelay = 15000;
      TaiptMod.petStatusAfterFusion = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoPorata", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.porataMode = dis.readByte();
            TaiptMod.porataHpMpPercent = dis.readInt();
            TaiptMod.porataDelay = dis.readInt();
            TaiptMod.petStatusAfterFusion = dis.readByte();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public final void show() {
      cgMode.setSelectedIndex(TaiptMod.porataMode, true);
      cgPetMode.setSelectedIndex(TaiptMod.petStatusAfterFusion, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public void commandAction(Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         TaiptMod.porataMode = (byte)(cgMode.isSelected(0) ? 0 : 1);
         TaiptMod.porataHpMpPercent = Integer.parseInt(this.tfHpMpPercent.getString().trim());
         TaiptMod.porataDelay = Integer.parseInt(this.tfDelayMillis.getString().trim());
         TaiptMod.petStatusAfterFusion = (byte)(cgPetMode.isSelected(0) ? 0 : (cgPetMode.isSelected(1) ? 1 : (cgPetMode.isSelected(2) ? 2 : 3)));

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.porataMode);
            dos.writeInt(TaiptMod.porataHpMpPercent);
            dos.writeInt(TaiptMod.porataDelay);
            dos.writeByte(TaiptMod.petStatusAfterFusion);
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

         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   public AutoPorataSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto Porata");
      this.form.append(cgMode = new ChoiceGroup(null, 1, new String[]{"Theo %HP, %MP", "Theo Thời Gian"}, new Image[2]));
      this.form.append(this.tfHpMpPercent = new TextField("%HP, %MP:", String.valueOf(TaiptMod.porataHpMpPercent), 5000, 2));
      this.form.append(this.tfDelayMillis = new TextField("Dùng Porata sau X millis:", String.valueOf(TaiptMod.porataDelay), 5000, 2));
      this.form.append("• Tách Hợp Thể Đệ Sẽ?");
      this.form.append(cgPetMode = new ChoiceGroup(null, 1, new String[]{"Đi Theo", "Bảo Vệ", "Tấn Công", "Về Nhà"}, new Image[4]));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }
}
