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
import nro.mod.auto.CustomBackground;
import nro.screen.GameScr;

public class BackgroundSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup cgOnOff;
   public static ByteArrayOutputStream baos;
   public static DataOutputStream dos;
   public Form form;
   public TextField tfImagePath;
   public Command cmdSave;
   public Command cmdCancel;

   public BackgroundSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• BackGround");
      this.form.append(cgOnOff = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfImagePath = new TextField("Đường dẫn hình ảnh:", TaiptMod.backgroundImagePath, 5000, 0));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      cgOnOff.setSelectedIndex(TaiptMod.backgroundMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.backgroundMode = (byte)(cgOnOff.isSelected(0) ? 0 : 1);
         TaiptMod.backgroundImagePath = this.tfImagePath.getString().trim();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.backgroundMode);
            dos.writeUTF(TaiptMod.backgroundImagePath);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("BG_Image", true);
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
         CustomBackground.loadImage();
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      TaiptMod.backgroundMode = 1;
      TaiptMod.backgroundImagePath = "";

      try {
         recordStore = RecordStore.openRecordStore("BG_Image", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.backgroundMode = dis.readByte();
            TaiptMod.backgroundImagePath = dis.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
