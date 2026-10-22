package org.microemu.midp.media.audio;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Vector;
import javax.microedition.media.Control;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MetaEventListener;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.Sequence;
import javax.sound.midi.Sequencer;
import javax.sound.midi.Synthesizer;
import javax.sound.midi.Transmitter;
import org.microemu.MIDletBridge;

public final class MidiAudioPlayer implements Player, MetaEventListener {
   public Sequence sequence = null;
   public Sequencer sequencer = null;
   public Vector vListeners = null;
   public int iLoopCount = 1;
   public int state;

   @Override
   public final void start() {
      if (this.sequencer != null) {
         this.sequencer.addMetaEventListener(this);
         this.sequencer.start();
      }

      this.state = 400;
   }

   @Override
   public final int getState() {
      return this.state;
   }

   @Override
   public final void realize() {
      this.state = 200;
   }

   @Override
   public final long getDuration() {
      return 0L;
   }

   @Override
   public final void addPlayerListener(PlayerListener playerListener) {
      if (this.vListeners == null) {
         this.vListeners = new Vector();
      }

      this.vListeners.add(playerListener);
   }

   public final boolean open(InputStream inputStream) {
      try {
         this.sequencer = MidiSystem.getSequencer();
         this.sequencer.open();
         Synthesizer synthesizer;
         (synthesizer = MidiSystem.getSynthesizer()).open();
         Transmitter transmitter = this.sequencer.getTransmitter();
         Receiver receiver = synthesizer.getReceiver();
         transmitter.setReceiver(receiver);
         this.sequence = MidiSystem.getSequence(inputStream);
         this.sequencer.setSequence(this.sequence);
         this.state = 100;
      } catch (UnsatisfiedLinkError unsatisfiedlinkerror) {
         unsatisfiedlinkerror.printStackTrace();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      } catch (MidiUnavailableException midiunavailableexception) {
         midiunavailableexception.printStackTrace();
      } catch (InvalidMidiDataException invalidmididataexception) {
         invalidmididataexception.printStackTrace();
      }

      return false;
   }

   @Override
   public final String getContentType() {
      return "audio/midi";
   }

   @Override
   public final Control getControl(String controlType) {
      return controlType.equals("VolumeControl") ? new J2SEVolumeControl(this) : null;
   }

   @Override
   public final long setMediaTime(long now) {
      if (this.sequencer != null) {
         this.sequencer.setMicrosecondPosition(now);
      }

      return now;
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
   public final void deallocate() {
      this.state = 200;
   }

   @Override
   public final void close() {
      if (this.state != 0) {
         MIDletBridge.removeMediaPlayer(this);
         if (this.sequencer != null) {
            this.sequencer.close();
         }

         this.state = 0;
      }
   }

   @Override
   public final void meta(MetaMessage message) {
      if (message.getType() == 47) {
         if (this.iLoopCount > 0) {
            this.iLoopCount--;
         }

         if (this.iLoopCount > 0 || this.iLoopCount == -1) {
            this.sequencer.setMicrosecondPosition(0L);
            this.start();
            return;
         }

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
   public final void prefetch() {
      this.state = 300;
   }

   @Override
   public final Control[] getControls() {
      return null;
   }

   @Override
   public final void stop() {
      if (this.sequencer != null) {
         this.sequencer.stop();
      }

      this.state = 300;
   }

   @Override
   public final long getMediaTime() {
      return this.sequencer != null ? this.sequencer.getMicrosecondPosition() : 0L;
   }

   @Override
   public final void setLoopCount(int count) {
      this.iLoopCount = count;
   }
}
