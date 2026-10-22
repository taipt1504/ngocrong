package nro.model;

import nro.util.Res;

public final class ItemTemplate {
   public short id;
   public byte type;
   public byte gender;
   public String name;
   public String description;
   public int strRequire;
   public short iconID;
   public short part;
   public boolean isUpToUp;

   public ItemTemplate(
      short templateId,
      byte itemType,
      byte itemGender,
      String itemName,
      String itemDescription,
      byte level,
      int powerRequire,
      short iconId,
      short partId,
      boolean upToUp
   ) {
      this.id = templateId;
      this.type = itemType;
      this.gender = itemGender;
      this.name = itemName;
      this.name = Res.changeString(this.name);
      this.description = itemDescription;
      this.description = Res.changeString(this.description);
      this.strRequire = powerRequire;
      this.iconID = iconId;
      this.part = partId;
      this.isUpToUp = upToUp;
   }
}
