package nro.model;

import nro.util.mResources;

public final class Member {
   public short headIcon = -1;
   public int id;
   public int receive_donate;
   public int curClanPoint;
   public short head;
   public int clanPoint;
   public short leg;
   public String name;
   public int donate;
   public byte role;
   public String powerPoint;
   public String joinTime;
   public short body;

   public static String getRole(int r) {
      if (r == 0) {
         return mResources.clan_leader;
      } else if (r == 1) {
         return mResources.clan_coleader;
      } else {
         return r == 2 ? mResources.member : "";
      }
   }
}
