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

public class FilterItemSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream byteIn;
   public static DataInputStream dataIn;
   public static ChoiceGroup choiceFilterAction;
   public static ChoiceGroup choiceSellWhen;
   public static DataOutputStream dataOut;
   public static ByteArrayOutputStream byteOut;
   public Form form;
   public TextField tfItemIds;
   public TextField tfFreeSlots;
   public Command cmdSave;
   public Command cmdCancel;

   public FilterItemSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Lọc Đồ");
      this.form.append(choiceFilterAction = new ChoiceGroup(null, 1, new String[]{"Bán Đồ", "Vứt Đồ"}, new Image[2]));
      this.form.append(this.tfItemIds = new TextField("ID item muốn bán hoặc vứt:", TaiptMod.filterItemIds, 5000, 0));
      this.form.append("• Bán Đồ Khi");
      this.form.append(choiceSellWhen = new ChoiceGroup(null, 1, new String[]{"Hành Trang Đầy", "Hành Trang Còn X Ô Trống"}, new Image[2]));
      this.form.append(this.tfFreeSlots = new TextField("Bán đồ khi hành trang còn X ô trống:", String.valueOf(TaiptMod.sellAtFreeSlots), 5000, 2));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      choiceFilterAction.setSelectedIndex(TaiptMod.filterItemAction, true);
      choiceSellWhen.setSelectedIndex(TaiptMod.sellItemTrigger, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   static {
      TaiptMod.filterItemAction = 0;
      TaiptMod.filterItemIds = "225";
      TaiptMod.sellItemTrigger = 0;
      TaiptMod.sellAtFreeSlots = 6;

      try {
         recordStore = RecordStore.openRecordStore("Setup_FilterItem", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            TaiptMod.filterItemAction = dataIn.readByte();
            TaiptMod.filterItemIds = dataIn.readUTF();
            TaiptMod.sellItemTrigger = dataIn.readByte();
            TaiptMod.sellAtFreeSlots = dataIn.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.filterItemAction = (byte)(choiceFilterAction.isSelected(0) ? 0 : 1);
         TaiptMod.filterItemIds = this.tfItemIds.getString().trim();
         TaiptMod.sellItemTrigger = (byte)(choiceSellWhen.isSelected(0) ? 0 : 1);
         TaiptMod.sellAtFreeSlots = Integer.parseInt(this.tfFreeSlots.getString().trim());

         try {
            byteOut = new ByteArrayOutputStream();
            (dataOut = new DataOutputStream(byteOut)).writeByte(TaiptMod.filterItemAction);
            dataOut.writeUTF(TaiptMod.filterItemIds);
            dataOut.writeByte(TaiptMod.sellItemTrigger);
            dataOut.writeInt(TaiptMod.sellAtFreeSlots);
            dataOut.flush();
            dataOut.close();
            byteOut.flush();
            recordStore = RecordStore.openRecordStore("Setup_FilterItem", true);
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

         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }
}
