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
import javax.microedition.rms.RecordStore;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.mod.TaiptMod;
import nro.screen.GameScr;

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
   public Command cmdSave;
   public Command cmdCancel;

   public void commandAction(Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         TaiptMod.kaiokenMode = (byte)cgMode.getSelectedIndex();
         TaiptMod.kaiokenTargetMode = (byte)cgMoveTarget.getSelectedIndex();
         TaiptMod.kaiokenMoveType = (byte)cgMoveType.getSelectedIndex();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.kaiokenMode);
            dos.writeByte(TaiptMod.kaiokenTargetMode);
            dos.writeByte(TaiptMod.kaiokenMoveType);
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

         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   public final void show() {
      cgMode.setSelectedIndex(TaiptMod.kaiokenMode, true);
      cgMoveTarget.setSelectedIndex(TaiptMod.kaiokenTargetMode, true);
      cgMoveType.setSelectedIndex(TaiptMod.kaiokenMoveType, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   static {
      TaiptMod.kaiokenMode = 0;
      TaiptMod.kaiokenTargetMode = 0;
      TaiptMod.kaiokenMoveType = 0;

      try {
         rms = RecordStore.openRecordStore("Setup_AutoKaioken", true);
         if (rms.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(rms.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.kaiokenMode = dis.readByte();
            TaiptMod.kaiokenTargetMode = dis.readByte();
            TaiptMod.kaiokenMoveType = dis.readByte();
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
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }
}
