package org.microemu.midp.media.audio;

import emu.SampledAudioRunnable;
import java.util.EmptyStackException;
import java.util.Stack;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;

public class PCToneRunnablePoolFactory {
   public static Stack pcToneRunnableStack = new Stack();

   public static synchronized void push(SampledAudioRunnable runnable) {
      pcToneRunnableStack.push(runnable);
   }

   public static synchronized SampledAudioRunnable getInstance(
      SourceDataLine sourceDataLine, AudioInputStream audioInputStream, AudioFormat audioFormat, int size
   ) {
      try {
         SampledAudioRunnable sampledaudiorunnable;
         (sampledaudiorunnable = (SampledAudioRunnable)pcToneRunnableStack.pop()).setSourceDataLine(sourceDataLine);
         sampledaudiorunnable.setAudioInputStream(audioInputStream);
         sampledaudiorunnable.setAudioFormat(audioFormat);
         return sampledaudiorunnable;
      } catch (EmptyStackException emptystackexception) {
         return new SampledAudioRunnable(sourceDataLine, audioInputStream, audioFormat, size);
      }
   }
}
