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
   public javax.microedition.lcdui.Command cmdSave;
   public javax.microedition.lcdui.Command cmdCancel;

   public ProxySetupForm() {
      (this.form = new Form("Thiết Lập")).append(" • Proxy");
      this.form.append(cgProxyType = new ChoiceGroup(null, 1, new String[]{"Tắt", "HTTP", "SOCK5"}, new Image[3]));
      this.form.append(this.tfHost = new TextField("IP:", HeroMod.proxyHost, 5000, 0));
      this.form.append(this.tfPort = new TextField("PORT:", String.valueOf(HeroMod.proxyPort), 5000, 0));
      this.form.append(this.tfUser = new TextField("USER:", HeroMod.proxyUser, 5000, 0));
      this.form.append(this.tfPassword = new TextField("PASSWORD:", HeroMod.proxyPassword, 5000, 0));
      this.form.addCommand(this.cmdSave = new javax.microedition.lcdui.Command("Lưu", 4, 1));
      this.form.addCommand(this.cmdCancel = new javax.microedition.lcdui.Command("Hủy", 7, 1));
      this.form.setCommandListener(this);
   }

   public final void show() {
      cgProxyType.setSelectedIndex(HeroMod.proxyType, true);
      Display.getDisplay(hero69.instance).setCurrent(this.form);
   }

   public void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      if (cmd == this.cmdSave) {
         HeroMod.proxyType = (byte)(cgProxyType.isSelected(0) ? 0 : (cgProxyType.isSelected(1) ? 1 : 2));
         HeroMod.proxyHost = this.tfHost.getString().trim();
         HeroMod.proxyPort = Integer.parseInt(this.tfPort.getString().trim());
         HeroMod.proxyUser = this.tfUser.getString().trim();
         HeroMod.proxyPassword = this.tfPassword.getString().trim();

         try {
            baos = new ByteArrayOutputStream();
            (dos = new DataOutputStream(baos)).writeByte(HeroMod.proxyType);
            dos.writeUTF(HeroMod.proxyHost);
            dos.writeInt(HeroMod.proxyPort);
            dos.writeUTF(HeroMod.proxyUser);
            dos.writeUTF(HeroMod.proxyPassword);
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

         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }

      if (cmd == this.cmdCancel) {
         Display.getDisplay(hero69.instance).setCurrent(GameCanvas.instance);
      }
   }

   static {
      HeroMod.proxyType = 0;
      HeroMod.proxyHost = "";
      HeroMod.proxyPort = 0;
      HeroMod.proxyUser = "";
      HeroMod.proxyPassword = "";

      try {
         recordStore = RecordStore.openRecordStore("Setup_Proxy", true);
         if (recordStore.getNumRecords() != 0) {
            bais = new ByteArrayInputStream(recordStore.getRecord(1));
            dis = new DataInputStream(bais);
            HeroMod.proxyType = dis.readByte();
            HeroMod.proxyHost = dis.readUTF();
            HeroMod.proxyPort = dis.readInt();
            HeroMod.proxyUser = dis.readUTF();
            HeroMod.proxyPassword = dis.readUTF();
         }

         recordStore.closeRecordStore();
      } catch (Exception exception) {
      }
   }
}
