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

public class AttackBossSetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream byteIn;
   public static DataInputStream dataIn;
   public static ChoiceGroup choiceBossNoticeFilter;
   public static ChoiceGroup choiceZoneSearchOrder;
   public static ChoiceGroup choiceAttackBossMode;
   public static DataOutputStream dataOut;
   public static ByteArrayOutputStream byteOut;
   public Form form = new Form("Thiết Lập");
   public TextField tfBossName;
   public TextField tfBossHp;
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public final void show() {
      choiceBossNoticeFilter.setSelectedIndex(HeroMod.filterBossNoticeMode, true);
      choiceZoneSearchOrder.setSelectedIndex(HeroMod.bossZoneOrder, true);
      choiceAttackBossMode.setSelectedIndex(HeroMod.attackBossMode, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   static {
      HeroMod.filterBossNoticeMode = 1;
      HeroMod.attackBossMode = 0;
      HeroMod.bossZoneOrder = 0;
      HeroMod.bossNames = "super broly";
      HeroMod.bossHpLimit = 1;

      try {
         recordStore = RecordStore.openRecordStore("Setup_AttackBoss", true);
         if (recordStore.getNumRecords() != 0) {
            byteIn = new ByteArrayInputStream(recordStore.getRecord(1));
            dataIn = new DataInputStream(byteIn);
            HeroMod.filterBossNoticeMode = dataIn.readByte();
            HeroMod.bossZoneOrder = dataIn.readByte();
            HeroMod.attackBossMode = dataIn.readByte();
            HeroMod.bossNames = dataIn.readUTF();
            HeroMod.bossHpLimit = dataIn.readInt();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }

   public void commandAction(javax.microedition.lcdui.Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         HeroMod.filterBossNoticeMode = (byte)(choiceBossNoticeFilter.isSelected(0) ? 0 : 1);
         HeroMod.bossZoneOrder = (byte)(choiceZoneSearchOrder.isSelected(0) ? 0 : (choiceZoneSearchOrder.isSelected(1) ? 1 : 2));
         HeroMod.attackBossMode = (byte)(choiceAttackBossMode.isSelected(0) ? 0 : 1);
         HeroMod.bossNames = this.tfBossName.getString().trim();
         HeroMod.bossHpLimit = Integer.parseInt(this.tfBossHp.getString().trim());

         try {
            byteOut = new ByteArrayOutputStream();
            (dataOut = new DataOutputStream(byteOut)).writeByte(HeroMod.filterBossNoticeMode);
            dataOut.writeByte(HeroMod.bossZoneOrder);
            dataOut.writeByte(HeroMod.attackBossMode);
            dataOut.writeUTF(HeroMod.bossNames);
            dataOut.writeInt(HeroMod.bossHpLimit);
            dataOut.flush();
            dataOut.close();
            byteOut.flush();
            recordStore = RecordStore.openRecordStore("Setup_AttackBoss", true);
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

   public AttackBossSetupForm() {
      this.form.append("• Lọc Thông Báo Boss");
      this.form.append(choiceBossNoticeFilter = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append("• Chuyển Khu Tìm Boss");
      this.form.append(choiceZoneSearchOrder = new ChoiceGroup(null, 1, new String[]{"Từ Trên Xuống", "Từ Dưới Lên", "Ngẫu Nhiên"}, new Image[3]));
      this.form.append("• Tấn Công Boss");
      this.form.append(choiceAttackBossMode = new ChoiceGroup(null, 1, new String[]{"Tất Cả", "Theo Tên và HP"}, new Image[2]));
      this.form.append(this.tfBossName = new TextField("Tên boss:", HeroMod.bossNames, 5000, 0));
      this.form.append(this.tfBossHp = new TextField("HP boss:", String.valueOf(HeroMod.bossHpLimit), 500, 2));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }
}
