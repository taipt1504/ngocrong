package nro.model;

public final class SkillTemplate {
   public int maxPoint;
   public int iconId;
   public String name;
   public int manaUseType;
   public byte id;
   public String damInfo;
   public String[] description;
   public int type;
   public Skill[] skills;

   public final boolean isUseAlone() {
      return this.type == 3;
   }

   public final boolean isSkillSpec() {
      return this.type == 4;
   }

   public final boolean isBuffToPlayer() {
      return this.type == 2;
   }
}
