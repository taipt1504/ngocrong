package nro;

public final class EffectPaint {
   public Char eChar;
   public int index;
   public boolean isFly;
   public Mob eMob;
   public EffectCharPaint effCharPaint;

   public final int getImgId() {
      return this.effCharPaint.arrEfInfo[this.index].idImg;
   }
}
