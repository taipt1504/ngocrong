package org.microemu.app.classloader;

public class InstrumentationConfig {
   public boolean enhanceThreadCreation = false;
   public boolean enhanceCatchBlock = false;

   public void setEnhanceCatchBlock(boolean enabled) {
      this.enhanceCatchBlock = enabled;
   }

   public boolean isEnhanceThreadCreation() {
      return this.enhanceThreadCreation;
   }

   public void setEnhanceThreadCreation(boolean enabled) {
      this.enhanceThreadCreation = enabled;
   }

   public boolean isEnhanceCatchBlock() {
      return this.enhanceCatchBlock;
   }
}
