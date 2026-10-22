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

public class AutoPickSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream byteIn;
   public static DataInputStream dataIn;
   public static ChoiceGroup moveTypeChoice;
   public static ChoiceGroup pickModeChoice;
   public static ByteArrayOutputStream byteOut;
   public static DataOutputStream dataOut;
   public Form form;
   public TextField pickItemIdsField;
   public TextField ignoreItemIdsField;
   public Command cmdSave;
   public Command cmdCancel;

   static {
      TaiptMod.autoPickMoveType = 0;
      TaiptMod.autoPickMode = 0;
      TaiptMod.pickItemIds = "76;188;189;190";
      TaiptMod.ignoreItemIds = "342;343;344;345";

      try {
         recordStore = RecordStore.openRecordStore("Setup_PickItem", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            TaiptMod.autoPickMoveType = dataIn.readByte();
            TaiptMod.autoPickMode = dataIn.readByte();
            TaiptMod.pickItemIds = dataIn.readUTF();
            TaiptMod.ignoreItemIds = dataIn.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public final void show() {
      moveTypeChoice.setSelectedIndex(TaiptMod.autoPickMoveType, true);
      pickModeChoice.setSelectedIndex(TaiptMod.autoPickMode, true);
      this.pickItemIdsField.setString(TaiptMod.pickItemIds);
      this.ignoreItemIdsField.setString(TaiptMod.ignoreItemIds);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public AutoPickSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto Nhặt");
      this.form.append(moveTypeChoice = new ChoiceGroup(null, 1, new String[]{"Chạy Bộ", "Dịch Chuyển", "A*"}, new Image[3]));
      this.form.append("• Chế Độ Nhặt");
      this.form.append(pickModeChoice = new ChoiceGroup(null, 1, new String[]{"Tất Cả", "ID Item"}, new Image[2]));
      this.form.append(this.pickItemIdsField = new TextField("ID item nhặt:", TaiptMod.pickItemIds, 5000, 0));
      this.form.append(this.ignoreItemIdsField = new TextField("ID item không nhặt:", TaiptMod.ignoreItemIds, 5000, 0));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public void commandAction(Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         TaiptMod.autoPickMoveType = (byte)moveTypeChoice.getSelectedIndex();
         TaiptMod.autoPickMode = (byte)pickModeChoice.getSelectedIndex();
         TaiptMod.pickItemIds = this.pickItemIdsField.getString().trim();
         TaiptMod.ignoreItemIds = this.ignoreItemIdsField.getString().trim();
         save();
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   public static void save() {
      try {
         byteOut = new ByteArrayOutputStream();
         (dataOut = new DataOutputStream(byteOut)).writeByte(TaiptMod.autoPickMoveType);
         dataOut.writeByte(TaiptMod.autoPickMode);
         dataOut.writeUTF(TaiptMod.pickItemIds);
         dataOut.writeUTF(TaiptMod.ignoreItemIds);
         dataOut.flush();
         dataOut.close();
         byteOut.flush();
         recordStore = RecordStore.openRecordStore("Setup_PickItem", true);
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
   }
}
