package nro.effect;

import nro.gfx.mGraphics;
import nro.util.MyVector;

public final class EffectManager extends MyVector {
   public static EffectManager lowEffects = new EffectManager("low");
   public static EffectManager midEffects = new EffectManager("mid");
   public static EffectManager mid2Effects = new EffectManager("mid2");
   public static EffectManager hiEffects = new EffectManager("hi");

   public EffectManager(String vectorName) {
      super(vectorName);
   }

   public static void updateAllEffects() {
      hiEffects.updateAll();
      midEffects.updateAll();
      mid2Effects.updateAll();
      lowEffects.updateAll();
   }

   public final void paintAll(mGraphics g) {
      for (int i = 0; i < this.size(); i++) {
         Effect_End effect_end;
         if ((effect_end = (Effect_End)this.elementAt(i)) != null && !effect_end.isRemove) {
            ((Effect_End)this.elementAt(i)).paint(g);
         }
      }
   }

   public static void addMid2Effect(Effect_End eff) {
      mid2Effects.addElement(eff);
   }

   public void updateAll() {
      for (int i = this.size() - 1; i >= 0; i--) {
         Effect_End effect_end;
         if ((effect_end = (Effect_End)this.elementAt(i)) != null) {
            effect_end.update();
            if (effect_end.isRemove) {
               this.removeElementAt(i);
            }
         }
      }
   }

   public static void removeAllEffects() {
      hiEffects.removeAll();
      lowEffects.removeAll();
      midEffects.removeAll();
      mid2Effects.removeAll();
   }

   public void removeAll() {
      for (int i = this.size() - 1; i >= 0; i--) {
         Effect_End effect_end;
         if ((effect_end = (Effect_End)this.elementAt(i)) != null) {
            effect_end.isRemove = true;
            this.removeElementAt(i);
         }
      }
   }

   public static void addHiEffect(Effect_End eff) {
      hiEffects.addElement(eff);
   }

   public static void addMidEffect(Effect_End eff) {
      midEffects.addElement(eff);
   }

   public static void addLowEffect(Effect_End eff) {
      lowEffects.addElement(eff);
   }
}
