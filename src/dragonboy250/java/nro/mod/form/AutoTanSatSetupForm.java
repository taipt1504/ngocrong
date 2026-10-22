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
   public Command cmdSave;
   public Command cmdCancel;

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
      this.form.append(this.tfHpRange = new TextField("HP min-max:", TaiptMod.mobHpRange, 500, 0));
      this.form.append("• Chuyển Khu Khi Lag Quái");
      this.form.append(cgChangeZoneOnLag = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfLagZones = new TextField("Danh sách khu:", TaiptMod.lagZoneList, 500, 0));
      this.form.append("• Chuyển Khu Khi Hết Quái");
      this.form.append(cgChangeZoneOnNoMob = new ChoiceGroup(null, 1, new String[]{"Bật", "Tắt"}, new Image[2]));
      this.form.append(this.tfNoMobZones = new TextField("Danh sách khu:", TaiptMod.noMobZoneList, 500, 0));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      cgMoveType.setSelectedIndex(TaiptMod.tanSatMoveType, true);
      cgKillMode.setSelectedIndex(TaiptMod.tanSatMode, true);
      cgAvoidSuperMob.setSelectedIndex(TaiptMod.avoidSuperMobMode, true);
      cgChangeZoneOnLag.setSelectedIndex(TaiptMod.changeZoneLagMode, true);
      cgChangeZoneOnNoMob.setSelectedIndex(TaiptMod.changeZoneNoMobMode, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public void commandAction(Command command, Displayable displayable) {
      if (command == this.cmdSave) {
         TaiptMod.tanSatMoveType = (byte)cgMoveType.getSelectedIndex();
         TaiptMod.tanSatMode = (byte)cgKillMode.getSelectedIndex();
         TaiptMod.avoidSuperMobMode = (byte)cgAvoidSuperMob.getSelectedIndex();
         TaiptMod.mobHpRange = this.tfHpRange.getString().trim();
         TaiptMod.changeZoneLagMode = (byte)cgChangeZoneOnLag.getSelectedIndex();
         TaiptMod.lagZoneList = this.tfLagZones.getString().trim();
         TaiptMod.changeZoneNoMobMode = (byte)cgChangeZoneOnNoMob.getSelectedIndex();
         TaiptMod.noMobZoneList = this.tfNoMobZones.getString().trim();

         try {
            baos = new ByteArrayOutputStream();
            dos = new DataOutputStream(baos);
            dos.writeByte(TaiptMod.tanSatMoveType);
            dos.writeByte(TaiptMod.tanSatMode);
            dos.writeByte(TaiptMod.avoidSuperMobMode);
            dos.writeUTF(TaiptMod.mobHpRange);
            dos.writeByte(TaiptMod.changeZoneLagMode);
            dos.writeUTF(TaiptMod.lagZoneList);
            dos.writeByte(TaiptMod.changeZoneNoMobMode);
            dos.writeUTF(TaiptMod.noMobZoneList);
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

         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }

      if (command == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      TaiptMod.tanSatMoveType = 0;
      TaiptMod.tanSatMode = 5;
      TaiptMod.changeZoneLagMode = 1;
      TaiptMod.lagZoneList = "-1";
      TaiptMod.changeZoneNoMobMode = 1;
      TaiptMod.noMobZoneList = "-1";
      TaiptMod.avoidSuperMobMode = 1;
      TaiptMod.mobHpRange = "100-200";

      try {
         rms = RecordStore.openRecordStore("Setup_AutoPlay", true);
         if (rms.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(rms.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.tanSatMoveType = dis.readByte();
            TaiptMod.tanSatMode = dis.readByte();
            TaiptMod.avoidSuperMobMode = dis.readByte();
            TaiptMod.mobHpRange = dis.readUTF();
            TaiptMod.changeZoneLagMode = dis.readByte();
            if (dis.available() > 0) {
               TaiptMod.lagZoneList = dis.readUTF();
            }

            TaiptMod.changeZoneNoMobMode = dis.readByte();
            if (dis.available() > 0) {
               TaiptMod.noMobZoneList = dis.readUTF();
            }
         }

         rms.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
