package org.microemu.midp.media.audio;

import org.microemu.midp.media.TimeBase;

public final class SystemTimeBase implements TimeBase {
   public static long startTime = System.currentTimeMillis();

   @Override
   public final long getTime() {
      return System.currentTimeMillis() - startTime;
   }
}
