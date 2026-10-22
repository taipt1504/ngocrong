package org.microemu.midp.media.audio;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;

public class SampledAudioPlayback {
   public byte[] buffer;
   public AudioInputStream audioInputStream;
   public SourceDataLine sourceDataLine;
   public AudioFormat audioFormat;

   public AudioInputStream getAudioInputStream() {
      return this.audioInputStream;
   }

   public void setSourceDataLine(SourceDataLine line) {
      this.sourceDataLine = line;
   }

   public AudioFormat getAudioFormat() {
      return this.audioFormat;
   }

   public void setAudioFormat(AudioFormat format) {
      this.audioFormat = format;
   }

   public void setAudioInputStream(AudioInputStream stream) {
      this.audioInputStream = stream;
   }

   public SampledAudioPlayback(SourceDataLine line, AudioInputStream stream, AudioFormat format, int bufferSize) {
      this.buffer = new byte[bufferSize];
      this.setSourceDataLine(line);
      this.setAudioInputStream(stream);
      this.setAudioFormat(format);
   }

   public SourceDataLine getSourceDataLine() {
      return this.sourceDataLine;
   }
}
