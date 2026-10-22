package nro.model;

public final class PlayerData {
   public int playerID;
   public String name;
   public short head;
   public short body;
   public short leg;
   public long powpoint;

   public PlayerData(int charId, String charName, short headId, short bodyId, short legId, long power) {
      this.playerID = charId;
      this.name = charName;
      this.head = headId;
      this.body = bodyId;
      this.leg = legId;
      this.powpoint = power;
   }
}
