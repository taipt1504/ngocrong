package org.microemu.midp.media.audio;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;
import org.microemu.midp.media.RunnableInterface;

public class SampledAudioRunnable extends SampledAudioPlayback implements RunnableInterface {
   public boolean running;

   @Override
   public void run() {
      try {
         this.setRunning(true);
         this.getSourceDataLine().open(this.getAudioFormat());
         this.getSourceDataLine().start();

         int i;
         while ((i = this.getAudioInputStream().read(this.buffer, 0, this.buffer.length)) != -1) {
            if (i > 0) {
               this.getSourceDataLine().write(this.buffer, 0, i);
            }
         }

         this.getSourceDataLine().drain();
         this.getSourceDataLine().stop();
         this.getSourceDataLine().close();
         this.setRunning(false);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public synchronized boolean isRunning() {
      return this.running;
   }

   public SampledAudioRunnable(SourceDataLine line, AudioInputStream inputStream, AudioFormat format, int bufferSize) {
      super(line, inputStream, format, bufferSize);
   }

   @Override
   public synchronized void setRunning(boolean isRunning) {
      this.running = isRunning;
   }
}
