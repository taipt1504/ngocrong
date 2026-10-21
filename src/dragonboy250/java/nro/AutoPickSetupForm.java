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
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   static {
      HeroMod.autoPickMoveType = 0;
      HeroMod.autoPickMode = 0;
      HeroMod.pickItemIds = "76;188;189;190";
      HeroMod.ignoreItemIds = "342;343;344;345";

      try {
         recordStore = RecordStore.openRecordStore("Setup_PickItem", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            HeroMod.autoPickMoveType = dataIn.readByte();
            HeroMod.autoPickMode = dataIn.readByte();
            HeroMod.pickItemIds = dataIn.readUTF();
            HeroMod.ignoreItemIds = dataIn.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public final void show() {
      moveTypeChoice.setSelectedIndex(HeroMod.autoPickMoveType, true);
      pickModeChoice.setSelectedIndex(HeroMod.autoPickMode, true);
      this.pickItemIdsField.setString(HeroMod.pickItemIds);
      this.ignoreItemIdsField.setString(HeroMod.ignoreItemIds);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public AutoPickSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto Nhặt");
      this.form.append(moveTypeChoice = new ChoiceGroup(null, 1, new String[]{"Chạy Bộ", "Dịch Chuyển", "A*"}, new Image[3]));
      this.form.append("• Chế Độ Nhặt");
      this.form.append(pickModeChoice = new ChoiceGroup(null, 1, new String[]{"Tất Cả", "ID Item"}, new Image[2]));
      this.form.append(this.pickItemIdsField = new TextField("ID item nhặt:", HeroMod.pickItemIds, 5000, 0));
      this.form.append(this.ignoreItemIdsField = new TextField("ID item không nhặt:", HeroMod.ignoreItemIds, 5000, 0));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         HeroMod.autoPickMoveType = (byte)moveTypeChoice.getSelectedIndex();
         HeroMod.autoPickMode = (byte)pickModeChoice.getSelectedIndex();
         HeroMod.pickItemIds = this.pickItemIdsField.getString().trim();
         HeroMod.ignoreItemIds = this.ignoreItemIdsField.getString().trim();
         save();
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   public static void save() {
      try {
         byteOut = new ByteArrayOutputStream();
         (dataOut = new DataOutputStream(byteOut)).writeByte(HeroMod.autoPickMoveType);
         dataOut.writeByte(HeroMod.autoPickMode);
         dataOut.writeUTF(HeroMod.pickItemIds);
         dataOut.writeUTF(HeroMod.ignoreItemIds);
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
