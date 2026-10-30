package nro.util;

import java.io.InputStream;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import nro.screen.ServerListScreen;

public final class Rms {
   public static String rmsResVersion = "ResVersion";
   public static String rmsClientType = "clienttype";
   public static String rmsLastZoomLevel = "lastZoomlevel";
   public static String rmsUserAo = "userAo";
   public static String rmsAcc = "acc";
   public static String rmsPass = "pass";
   public static String rmsCheck = "check";

   public static void saveRMSInt(String file, int x) {
      try {
         saveRMS(file, new byte[]{(byte)x});
      } catch (Exception exception) {
      }
   }

   public static String loadRMSString(String fileName) {
      byte[] abyte;
      if ((abyte = loadRMS(fileName)) == null) {
         return null;
      }

      try {
         return new String(abyte, "UTF-8");
      } catch (Exception exception) {
         return new String(abyte);
      }
   }

   public static int loadRMSInt(String file) {
      byte[] abyte;
      return (abyte = loadRMS(file)) == null ? -1 : abyte[0];
   }

   public static byte[] loadRMS(String filename) {
      try {
         RecordStore recordstore;
         byte[] abyte = (recordstore = RecordStore.openRecordStore("vj" + filename, false)).getRecord(1);
         recordstore.closeRecordStore();
         return abyte;
      } catch (Exception exception) {
         return null;
      }
   }

   public static void saveRMSString(String filename, String data) {
      try {
         saveRMS(filename, data.getBytes("UTF-8"));
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void DeleteStorage(String path) {
      for (int i = 0; i < RecordStore.listRecordStores().length; i++) {
         if (RecordStore.listRecordStores().equals(path)) {
            try {
               RecordStore.deleteRecordStore(path);
            } catch (RecordStoreNotFoundException recordstorenotfoundexception) {
               recordstorenotfoundexception.printStackTrace();
            } catch (RecordStoreException recordstoreexception) {
               recordstoreexception.printStackTrace();
            }
         }
      }
   }

   public static void clearAll() {
      Res.outz("CLEAR ALL");

      try {
         String[] astring;
         if ((astring = RecordStore.listRecordStores()) != null) {
            for (int i = 0; i < astring.length; i++) {
               if (astring[i] != null
                  && astring[i] != "2.5.2"
                  && astring[i] != ServerListScreen.rmsSvSelect
                  && astring[i] != rmsAcc
                  && astring[i] != rmsPass
                  && astring[i] != rmsCheck) {
                  RecordStore.deleteRecordStore(astring[i]);
               }
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static String loadResourceText(String fileName) {
      InputStream inputstream = getResourceStream("/".concat(fileName));

      try {
         byte[] abyte = new byte[inputstream.available()];
         inputstream.read(abyte);
         fileName = new String(abyte, "UTF-8");
      } catch (Exception exception) {
         fileName = "";
      }

      return fileName;
   }

   public static void saveRMS(String filename, byte[] data) {
      try {
         RecordStore recordstore;
         if ((recordstore = RecordStore.openRecordStore("vj" + filename, true)).getNumRecords() > 0) {
            recordstore.setRecord(1, data, 0, data.length);
         } else {
            recordstore.addRecord(data, 0, data.length);
         }

         recordstore.closeRecordStore();
      } catch (Exception exception) {
         Res.outz("bi loi save -------------------------" + filename);
      }
   }

   public static InputStream getResourceStream(String path) {
      return "".getClass().getResourceAsStream(path);
   }
}
