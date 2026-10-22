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

public class ProxySetupForm implements CommandListener {
   public static RecordStore recordStore;
   public static ByteArrayInputStream bais;
   public static DataInputStream dis;
   public static ChoiceGroup cgProxyType;
   public static DataOutputStream dos;
   public static ByteArrayOutputStream baos;
   public Form form;
   public TextField tfHost;
   public TextField tfPort;
   public TextField tfUser;
   public TextField tfPassword;
   public Command cmdSave;
   public Command cmdCancel;

   public ProxySetupForm() {
      (this.form = new Form("Thiết Lập")).append(" • Proxy");
      this.form.append(cgProxyType = new ChoiceGroup(null, 1, new String[]{"Tắt", "HTTP", "SOCK5"}, new Image[3]));
      this.form.append(this.tfHost = new TextField("IP:", TaiptMod.proxyHost, 5000, 0));
      this.form.append(this.tfPort = new TextField("PORT:", String.valueOf(TaiptMod.proxyPort), 5000, 0));
      this.form.append(this.tfUser = new TextField("USER:", TaiptMod.proxyUser, 5000, 0));
      this.form.append(this.tfPassword = new TextField("PASSWORD:", TaiptMod.proxyPassword, 5000, 0));
      this.form.addCommand(this.cmdSave = new Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      cgProxyType.setSelectedIndex(TaiptMod.proxyType, true);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(this.form);
   }

   public void commandAction(Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         TaiptMod.proxyType = (byte)(cgProxyType.isSelected(0) ? 0 : (cgProxyType.isSelected(1) ? 1 : 2));
         TaiptMod.proxyHost = this.tfHost.getString().trim();
         TaiptMod.proxyPort = Integer.parseInt(this.tfPort.getString().trim());
         TaiptMod.proxyUser = this.tfUser.getString().trim();
         TaiptMod.proxyPassword = this.tfPassword.getString().trim();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(TaiptMod.proxyType);
            dos.writeUTF(TaiptMod.proxyHost);
            dos.writeInt(TaiptMod.proxyPort);
            dos.writeUTF(TaiptMod.proxyUser);
            dos.writeUTF(TaiptMod.proxyPassword);
            dos.flush();
            dos.close();
            baos.flush();
            recordStore = RecordStore.openRecordStore("Setup_Proxy", true);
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
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      TaiptMod.proxyType = 0;
      TaiptMod.proxyHost = "";
      TaiptMod.proxyPort = 0;
      TaiptMod.proxyUser = "";
      TaiptMod.proxyPassword = "";

      try {
         recordStore = RecordStore.openRecordStore("Setup_Proxy", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            TaiptMod.proxyType = dis.readByte();
            TaiptMod.proxyHost = dis.readUTF();
            TaiptMod.proxyPort = dis.readInt();
            TaiptMod.proxyUser = dis.readUTF();
            TaiptMod.proxyPassword = dis.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
