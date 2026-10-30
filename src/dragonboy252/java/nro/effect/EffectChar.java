package nro.effect;

public final class EffectChar {
   public EffectTemplate template = null;
   public short param;

   public EffectChar(byte templateId, int timeStart, int timeLength, short effectParam) {
      this.param = effectParam;
   }
}
