package nro.model;

import nro.screen.GameScr;
import nro.util.NinjaUtil;

public final class ItemOption {
   public int param;
   public ItemOptionTemplate optionTemplate;
   public byte activeCard;

   public final String getOptionString() {
      return NinjaUtil.replace(this.optionTemplate.name, "#", String.valueOf(this.param));
   }

   public ItemOption(int optionTemplateId, int paramValue) {
      if (optionTemplateId == 22) {
         optionTemplateId = 6;
         paramValue *= 1000;
      }

      if (optionTemplateId == 23) {
         optionTemplateId = 7;
         paramValue *= 1000;
      }

      this.param = paramValue;
      this.optionTemplate = GameScr.gI().iOptionTemplates[optionTemplateId];
   }

   public ItemOption() {
   }
}
