package org.microemu.midp.media.audio;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Vector;
import javax.microedition.media.Control;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioFormat.Encoding;
import javax.sound.sampled.DataLine.Info;
import javax.sound.sampled.LineEvent.Type;
import org.microemu.MIDletBridge;

public final class SampledAudioPlayer implements LineListener, Player {
   public static Class class$javax$sound$sampled$Clip;
   public AudioInputStream audioInputStream = null;
   public AudioInputStream decodedStream = null;
   public Clip clip = null;
   public Vector vListeners = null;
   public String strType = null;

   @Override
   public final long getDuration() {
      return 0L;
   }

   @Override
   public final int getState() {
      return 0;
   }

   @Override
   public final void stop() {
      if (this.clip != null) {
         this.clip.stop();
      }
   }

   @Override
   public final void update(LineEvent event) {
      if (event.getType().equals(Type.STOP)) {
         this.close();
         if (this.vListeners != null) {
            Iterator iterator = this.vListeners.iterator();

            while (iterator.hasNext()) {
               ((PlayerListener)iterator.next()).playerUpdate(this, "endOfMedia", null);
            }
         }
      }
   }

   @Override
   public final Control[] getControls() {
      return null;
   }

   @Override
   public final long getMediaTime() {
      return this.clip != null ? this.clip.getMicrosecondPosition() : 0L;
   }

   public static Class class$(String className) throws Throwable {
      try {
         return Class.forName(className);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public final boolean open(InputStream stream, String contentType) {
      this.strType = contentType;

      try {
         this.audioInputStream = AudioSystem.getAudioInputStream(new BufferedInputStream(stream));
         AudioFormat audioformat;
         if ((audioformat = this.audioInputStream.getFormat()).getEncoding() != Encoding.PCM_SIGNED) {
            audioformat = this.audioInputStream.getFormat();
            audioformat = new AudioFormat(
               Encoding.PCM_SIGNED,
               audioformat.getSampleRate(),
               16,
               audioformat.getChannels(),
               audioformat.getChannels() << 1,
               audioformat.getSampleRate(),
               false
            );
            this.decodedStream = AudioSystem.getAudioInputStream(audioformat, this.audioInputStream);
            int i = (int)this.decodedStream.getFrameLength();
            int j = audioformat.getFrameSize();
            Info info = new Info(
               class$javax$sound$sampled$Clip == null ? (class$javax$sound$sampled$Clip = class$("javax.sound.sampled.Clip")) : class$javax$sound$sampled$Clip,
               audioformat,
               i * j
            );
            this.clip = (Clip)AudioSystem.getLine(info);
            this.clip.open(this.decodedStream);
         } else {
            Info info1 = new Info(
               class$javax$sound$sampled$Clip == null ? (class$javax$sound$sampled$Clip = class$("javax.sound.sampled.Clip")) : class$javax$sound$sampled$Clip,
               audioformat,
               -1
            );
            this.clip = (Clip)AudioSystem.getLine(info1);
            this.clip.open(this.audioInputStream);
         }

         return true;
      } catch (UnsupportedAudioFileException unsupportedaudiofileexception) {
         unsupportedaudiofileexception.printStackTrace();
         return false;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return false;
      } catch (LineUnavailableException lineunavailableexception) {
         lineunavailableexception.printStackTrace();
         return false;
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   @Override
   public final void start() {
      if (this.clip != null) {
         this.clip.addLineListener(this);
         this.clip.start();
      }
   }

   @Override
   public final void addPlayerListener(PlayerListener playerListener) {
      if (this.vListeners == null) {
         this.vListeners = new Vector();
      }

      this.vListeners.add(playerListener);
   }

   @Override
   public final String getContentType() {
      return this.strType;
   }

   @Override
   public final void removePlayerListener(PlayerListener playerListener) {
      if (this.vListeners != null) {
         Iterator iterator = this.vListeners.iterator();

         PlayerListener playerlistener;
         do {
            if (!iterator.hasNext()) {
               return;
            }
         } while ((playerlistener = (PlayerListener)iterator.next()) != playerListener);

         this.vListeners.remove(playerlistener);
      }
   }

   @Override
   public final void prefetch() {
   }

   @Override
   public final void setLoopCount(int count) {
      if (this.clip != null) {
         this.clip.loop(count);
      }
   }

   @Override
   public final void close() {
      MIDletBridge.removeMediaPlayer(this);
      if (this.clip != null) {
         this.clip.flush();
         this.clip.close();
      }

      try {
         if (this.decodedStream != null) {
            this.decodedStream.close();
         }

         if (this.audioInputStream != null) {
            this.audioInputStream.close();
         }
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   @Override
   public final void deallocate() {
      if (this.clip != null) {
         this.clip.flush();
      }
   }

   @Override
   public final Control getControl(String controlType) {
      return null;
   }

   @Override
   public final void realize() {
   }

   @Override
   public final long setMediaTime(long now) {
      if (this.clip != null) {
         this.clip.setMicrosecondPosition(now);
      }

      return 0L;
   }
}
