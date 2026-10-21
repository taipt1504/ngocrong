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

public class AutoChatSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream byteIn;
   public static DataInputStream dataIn;
   public static ChoiceGroup choiceChatType;
   public static ByteArrayOutputStream byteOut;
   public static DataOutputStream dataOut;
   public Form form;
   public TextField tfContent;
   public TextField tfDelay;
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public void commandAction(javax.microedition.lcdui.Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         HeroMod.autoChatType = (byte)(choiceChatType.isSelected(0) ? 0 : 1);
         HeroMod.autoChatContent = this.tfContent.getString().trim();
         HeroMod.autoChatDelay = Integer.parseInt(this.tfDelay.getString().trim());

         try {
            byteOut = new ByteArrayOutputStream();
            (dataOut = new DataOutputStream(byteOut)).writeByte(HeroMod.autoChatType);
            dataOut.writeUTF(HeroMod.autoChatContent);
            dataOut.writeInt(HeroMod.autoChatDelay);
            dataOut.flush();
            dataOut.close();
            byteOut.flush();
            recordStore = RecordStore.openRecordStore("Setup_AutoChat", true);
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

         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
         GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   public final void show() {
      choiceChatType.setSelectedIndex(HeroMod.autoChatType, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public AutoChatSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Auto Chat");
      this.form.append(choiceChatType = new ChoiceGroup(null, 1, new String[]{"Chat Công Cộng", "Chat Thế Giới"}, new Image[2]));
      this.form.append(this.tfContent = new TextField("Nội dung:", HeroMod.autoChatContent, 5000, 0));
      this.form.append(this.tfDelay = new TextField("Chat sau X millis:", String.valueOf(HeroMod.autoChatDelay), 500, 2));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   static {
      HeroMod.autoChatType = 0;
      HeroMod.autoChatContent = "Mod by Hùng Hero";
      HeroMod.autoChatDelay = 6000;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AutoChat", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            HeroMod.autoChatType = dataIn.readByte();
            HeroMod.autoChatContent = dataIn.readUTF();
            HeroMod.autoChatDelay = dataIn.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
