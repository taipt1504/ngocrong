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

public class XmapSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup cgXmapMode;
   public static ChoiceGroup cgQuickCapsule;
   public static ByteArrayOutputStream baos;
   public static DataOutputStream dos;
   public Form form = new Form("Thiết Lập");
   public Command cmdSave;
   public Command cmdCancel;

   public XmapSetupForm() {
      this.form.append("• Xmap");
      this.form.append(cgXmapMode = new ChoiceGroup(null, 1, new String[]{"Chạy Bộ", "Dịch Chuyển", "A*"}, new Image[3]));
      this.form.append("• Dùng Capsule Nhanh");
      this.form.append(cgQuickCapsule = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.xmapMoveType = (byte)cgXmapMode.getSelectedIndex();
         TaiptMod.quickCapsuleMode = (byte)cgQuickCapsule.getSelectedIndex();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.xmapMoveType);
            dos.writeByte(TaiptMod.quickCapsuleMode);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("Setup_Xmap", true);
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
      TaiptMod.xmapMoveType = 0;
      TaiptMod.quickCapsuleMode = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_Xmap", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.xmapMoveType = dis.readByte();
            TaiptMod.quickCapsuleMode = dis.readByte();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public final void show() {
      cgXmapMode.setSelectedIndex(TaiptMod.xmapMoveType, true);
      cgQuickCapsule.setSelectedIndex(TaiptMod.quickCapsuleMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }
}
