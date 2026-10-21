package org.microemu.midp.media.audio;

import javax.microedition.media.control.ToneControl;

public class PCToneControl implements ToneControl {
   public byte[] sequence;

   @Override
   public void setSequence(byte[] toneSequence) {
      this.sequence = toneSequence;
   }

   public byte[] getSequence() {
      return this.sequence;
   }
}
