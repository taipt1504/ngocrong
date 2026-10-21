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
import javax.microedition.rms.RecordStore;

public class AutoKaiokenSetupForm implements CommandListener {
   public static RecordStore rms;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup cgMode;
   public static ChoiceGroup cgMoveTarget;
   public static ChoiceGroup cgMoveType;
   public static ByteArrayOutputStream baos;
   public static DataOutputStream dos;
   public Form form;
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         HeroMod.kaiokenMode = (byte)cgMode.getSelectedIndex();
         HeroMod.kaiokenTargetMode = (byte)cgMoveTarget.getSelectedIndex();
         HeroMod.kaiokenMoveType = (byte)cgMoveType.getSelectedIndex();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(HeroMod.kaiokenMode);
            dos.writeByte(HeroMod.kaiokenTargetMode);
            dos.writeByte(HeroMod.kaiokenMoveType);
            dos.flush();
            dos.close();
            baos.flush();
            rms = RecordStore.openRecordStore("Setup_AutoKaioken", true);
            byte[] abyte = baos.toByteArray();
            baos.close();
            if (rms.getNumRecords() == 0) {
               rms.addRecord(abyte, 0, abyte.length);
            } else {
               rms.setRecord(1, abyte, 0, abyte.length);
            }

            rms.closeRecordStore();
         } catch (Exception exception) {
         }

         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   public final void show() {
      cgMode.setSelectedIndex(HeroMod.kaiokenMode, true);
      cgMoveTarget.setSelectedIndex(HeroMod.kaiokenTargetMode, true);
      cgMoveType.setSelectedIndex(HeroMod.kaiokenMoveType, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   static {
      HeroMod.kaiokenMode = 0;
      HeroMod.kaiokenTargetMode = 0;
      HeroMod.kaiokenMoveType = 0;

      try {
         rms = RecordStore.openRecordStore("Setup_AutoKaioken", true);
         if (rms.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(rms.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.kaiokenMode = dis.readByte();
            HeroMod.kaiokenTargetMode = dis.readByte();
            HeroMod.kaiokenMoveType = dis.readByte();
         }

         rms.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public AutoKaiokenSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto Kaioken");
      this.form.append(cgMode = new ChoiceGroup(null, 1, new String[]{"Nhảy Lên Xuống", "Di Chuyển Đến Quái"}, new Image[2]));
      this.form.append("• Di Chuyển Đến");
      this.form.append(cgMoveTarget = new ChoiceGroup(null, 1, new String[]{"Tất Cả Quái", "Quái Chỉ Định"}, new Image[2]));
      this.form.append("• Kiểu Di Chuyển");
      this.form.append(cgMoveType = new ChoiceGroup(null, 1, new String[]{"Chạy Bộ", "Dịch Chuyển", "A*"}, new Image[3]));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }
}
