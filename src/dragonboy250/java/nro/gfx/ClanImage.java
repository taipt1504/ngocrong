package nro.gfx;

import nro.net.Service;
import nro.util.MyHashTable;
import nro.util.MyVector;

public final class ClanImage {
   public static MyVector vClanImage = new MyVector("vClanImage");
   public static MyHashTable idImages = new MyHashTable("h id images");
   public int luong;
   public int xu;
   public int ID;
   public short[] idImage;
   public String name;

   public static ClanImage getClanImage(short id) {
      for (int i = 0; i < vClanImage.size(); i++) {
         ClanImage clanimage;
         if ((clanimage = (ClanImage)vClanImage.elementAt(i)).ID == id) {
            return clanimage;
         }
      }

      return null;
   }

   public static boolean isExistClanImage(int id) {
      for (int i = 0; i < vClanImage.size(); i++) {
         if (((ClanImage)vClanImage.elementAt(i)).ID == id) {
            return true;
         }
      }

      return false;
   }

   public static void getClanImage(ClanImage cm) {
      Service.gI().clanImage((byte)cm.ID);
      vClanImage.addElement(cm);
   }
}
