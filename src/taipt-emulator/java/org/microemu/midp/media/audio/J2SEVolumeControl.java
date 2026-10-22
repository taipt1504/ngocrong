package org.microemu.midp.media.audio;

import javax.microedition.media.control.VolumeControl;

public final class J2SEVolumeControl implements VolumeControl {
   public J2SEVolumeControl(MidiAudioPlayer player) {
   }

   @Override
   public final int getLevel() {
      return 0;
   }

   @Override
   public final int setLevel(int level) {
      return 0;
   }

   @Override
   public final boolean isMuted() {
      return false;
   }

   @Override
   public final void setMute(boolean mute) {
   }
}
