package javax.microedition.media;

import java.io.InputStream;
import org.microemu.MIDletBridge;
import org.microemu.midp.media.audio.MidiAudioPlayer;
import org.microemu.midp.media.audio.PCTone;
import org.microemu.midp.media.audio.SampledAudioPlayer;

public final class Manager {
   public static final String TONE_DEVICE_LOCATOR = "device://tone";
   public static final PCTone pcTone = new PCTone();

   public static synchronized void playTone(int frequency, int time, int volume) {
      pcTone.play(frequency, time, volume);
   }

   public static Player createPlayer(String locator) {
      return null;
   }

   public static Player createPlayer(InputStream stream, String type) {
      if (type.equals("audio/x-wav") || type.equals("audio/basic") || type.equals("audio/mpeg")) {
         SampledAudioPlayer sampledaudioplayer;
         (sampledaudioplayer = new SampledAudioPlayer()).open(stream, type);
         MIDletBridge.addMediaPlayer(sampledaudioplayer);
         return sampledaudioplayer;
      } else if (type.equals("audio/midi")) {
         MidiAudioPlayer midiaudioplayer;
         (midiaudioplayer = new MidiAudioPlayer()).open(stream);
         MIDletBridge.addMediaPlayer(midiaudioplayer);
         return midiaudioplayer;
      } else {
         return null;
      }
   }

   public static String[] getSupportedProtocols(String content_type) {
      return new String[0];
   }

   public static String[] getSupportedContentTypes(String protocol) {
      return new String[0];
   }
}
