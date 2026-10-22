package nro.model;

public final class Skill {
   public boolean paintCanNotUseSkill = false;
   public int manaUse;
   public SkillTemplate template;
   public short curExp;
   public short damage;
   public int dy;
   public long lastTimeUseThisSkill;
   public int point;
   public int coolDown;
   public long powRequire;
   public short skillId;
   public int dx;
   public String moreInfo;

   public final String strTimeReplay() {
      if (this.coolDown % 1000 == 0) {
         return String.valueOf(this.coolDown / 1000);
      }

      int i = this.coolDown % 1000;
      return this.coolDown / 1000 + "." + (i % 100 == 0 ? i / 100 : i / 10);
   }

   public final String strTimeRemain(long timeMs) {
      return timeMs / 1000L + "." + timeMs % 1000L / 100L;
   }
}
