package org.microemu.midp.media.audio;

import emu.SampledAudioRunnable;
import java.io.ByteArrayInputStream;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.DataLine.Info;

public class PCTone {
   public static final AudioFormat audioFormat = new AudioFormat(16000.0F, 16, 1, true, true);
   public static Class class$javax$sound$sampled$SourceDataLine;
   public static final Info dataLineInfo;
   public final byte[] audioData = new byte[64000];

   public void play(double frequency, double duration, double volume) {
      try {
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(this.audioData);
         AudioInputStream audioinputstream = new AudioInputStream(bytearrayinputstream, audioFormat, 64000 / audioFormat.getFrameSize());
         SourceDataLine sourcedataline = (SourceDataLine)AudioSystem.getLine(dataLineInfo);
         int i = (int)(16000.0 * (duration / 1000.0) / 2.0);

         for (int j = 0; j < i; j++) {
            double d0 = j / 16000.0;
            Math.sin(frequency * (Math.PI * 2) * d0);
         }

         SampledAudioRunnable sampledaudiorunnable = PCToneRunnablePoolFactory.getInstance(sourcedataline, audioinputstream, audioFormat, 64000);
         new Thread(sampledaudiorunnable).start();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   static {
      try {
         dataLineInfo = new Info(
            class$javax$sound$sampled$SourceDataLine == null
               ? (class$javax$sound$sampled$SourceDataLine = class$("javax.sound.sampled.SourceDataLine"))
               : class$javax$sound$sampled$SourceDataLine,
            audioFormat
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
