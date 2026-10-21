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

public class AutoTanSatSetupForm implements CommandListener {
   public static RecordStore rms;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup cgMoveType;
   public static ChoiceGroup cgKillMode;
   public static ChoiceGroup cgAvoidSuperMob;
   public static ChoiceGroup cgChangeZoneOnLag;
   public static ChoiceGroup cgChangeZoneOnNoMob;
   public static DataOutputStream dos;
   public static ByteArrayOutputStream baos;
   public Form form;
   public TextField tfHpRange;
   public TextField tfLagZones;
   public TextField tfNoMobZones;
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public AutoTanSatSetupForm() {
      (this.form = new Form("Thiết Lập")).append("• Đánh Quái");
      this.form.append(cgMoveType = new ChoiceGroup(null, 1, new String[]{"Chạy Bộ", "Dịch Chuyển", "A*"}, new Image[3]));
      this.form.append("• Chế Độ Tàn Sát");
      this.form
         .append(
            cgKillMode = new ChoiceGroup(
               null,
               1,
               new String[]{
                  "Chỉ đánh quái thường", "Chỉ đánh siêu quái", "Đánh quái theo vị trí", "Đánh quái theo tên", "Đánh quái hp min-max", "Đánh tất cả quái"
               },
               new Image[6]
            )
         );
      this.form.append("• Né siêu quái khi dùng chế độ tàn sát 3, 4, 5");
      this.form.append(cgAvoidSuperMob = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfHpRange = new TextField("HP min-max:", HeroMod.mobHpRange, 500, 0));
      this.form.append("• Chuyển Khu Khi Lag Quái");
      this.form.append(cgChangeZoneOnLag = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfLagZones = new TextField("Danh sách khu:", HeroMod.lagZoneList, 500, 0));
      this.form.append("• Chuyển Khu Khi Hết Quái");
      this.form.append(cgChangeZoneOnNoMob = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfNoMobZones = new TextField("Danh sách khu:", HeroMod.noMobZoneList, 500, 0));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      cgMoveType.setSelectedIndex(HeroMod.tanSatMoveType, true);
      cgKillMode.setSelectedIndex(HeroMod.tanSatMode, true);
      cgAvoidSuperMob.setSelectedIndex(HeroMod.avoidSuperMobMode, true);
      cgChangeZoneOnLag.setSelectedIndex(HeroMod.changeZoneLagMode, true);
      cgChangeZoneOnNoMob.setSelectedIndex(HeroMod.changeZoneNoMobMode, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public void commandAction(javax.microedition.lcdui.Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         HeroMod.tanSatMoveType = (byte)cgMoveType.getSelectedIndex();
         HeroMod.tanSatMode = (byte)cgKillMode.getSelectedIndex();
         HeroMod.avoidSuperMobMode = (byte)cgAvoidSuperMob.getSelectedIndex();
         HeroMod.mobHpRange = this.tfHpRange.getString().trim();
         HeroMod.changeZoneLagMode = (byte)cgChangeZoneOnLag.getSelectedIndex();
         HeroMod.lagZoneList = this.tfLagZones.getString().trim();
         HeroMod.changeZoneNoMobMode = (byte)cgChangeZoneOnNoMob.getSelectedIndex();
         HeroMod.noMobZoneList = this.tfNoMobZones.getString().trim();

         try {
            baos = new ByteArrayOutputStream();
            dos = new DataOutputStream(baos);
            dos.writeByte(HeroMod.tanSatMoveType);
            dos.writeByte(HeroMod.tanSatMode);
            dos.writeByte(HeroMod.avoidSuperMobMode);
            dos.writeUTF(HeroMod.mobHpRange);
            dos.writeByte(HeroMod.changeZoneLagMode);
            dos.writeUTF(HeroMod.lagZoneList);
            dos.writeByte(HeroMod.changeZoneNoMobMode);
            dos.writeUTF(HeroMod.noMobZoneList);
            dos.flush();
            byte[] abyte = baos.toByteArray();
            rms = RecordStore.openRecordStore("Setup_AutoPlay", true);
            if (rms.getNumRecords() == 0) {
               rms.addRecord(abyte, 0, abyte.length);
            } else {
               rms.setRecord(1, abyte, 0, abyte.length);
            }

            dos.close();
            baos.close();
            rms.closeRecordStore();
            GameScr.info1.addInfo("Lưu cài đặt thành công", 0);
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      HeroMod.tanSatMoveType = 0;
      HeroMod.tanSatMode = 5;
      HeroMod.changeZoneLagMode = 1;
      HeroMod.lagZoneList = "-1";
      HeroMod.changeZoneNoMobMode = 1;
      HeroMod.noMobZoneList = "-1";
      HeroMod.avoidSuperMobMode = 1;
      HeroMod.mobHpRange = "100-200";

      try {
         rms = RecordStore.openRecordStore("Setup_AutoPlay", true);
         if (rms.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(rms.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.tanSatMoveType = dis.readByte();
            HeroMod.tanSatMode = dis.readByte();
            HeroMod.avoidSuperMobMode = dis.readByte();
            HeroMod.mobHpRange = dis.readUTF();
            HeroMod.changeZoneLagMode = dis.readByte();
            if (dis.available() > 0) {
               HeroMod.lagZoneList = dis.readUTF();
            }

            HeroMod.changeZoneNoMobMode = dis.readByte();
            if (dis.available() > 0) {
               HeroMod.noMobZoneList = dis.readUTF();
            }
         }

         rms.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
