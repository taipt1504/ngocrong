package nro.gfx;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import nro.net.Service;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.Rms;

public final class ImageSource {
   public static MyVector vSource = new MyVector("");
   public static MyVector vRMS = new MyVector("");
   public String id;
   public byte version;

   public static void checkRMS() {
      MyVector myvector = new MyVector("");
      byte[] abyte;
      if ((abyte = Rms.loadRMS("ImageSource")) == null) {
         Service.gI().imageSource(myvector);
      } else {
         vRMS = new MyVector("");
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
         DataInputStream datainputstream = new DataInputStream(bytearrayinputstream);

         try {
            short short1;
            String[] astring = new String[short1 = datainputstream.readShort()];
            byte[] abyte1 = new byte[short1];

            for (int i = 0; i < short1; i++) {
               astring[i] = datainputstream.readUTF();
               abyte1[i] = datainputstream.readByte();
               vRMS.addElement(new ImageSource(astring[i], abyte1[i]));
            }

            datainputstream.close();
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }

         Res.outz("vS size= " + vSource.size() + " vRMS size= " + vRMS.size());
         Service.gI().imageSource(myvector);
      }
   }

   public ImageSource(String sourceId, byte sourceVersion) {
      this.id = sourceId;
      this.version = sourceVersion;
   }

   public static void saveRMS() {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);

      try {
         dataoutputstream.writeShort(vSource.size());

         for (int i = 0; i < vSource.size(); i++) {
            dataoutputstream.writeUTF(((ImageSource)vSource.elementAt(i)).id);
            dataoutputstream.writeByte(((ImageSource)vSource.elementAt(i)).version);
         }

         Rms.saveRMS("ImageSource", bytearrayoutputstream.toByteArray());
         dataoutputstream.close();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
