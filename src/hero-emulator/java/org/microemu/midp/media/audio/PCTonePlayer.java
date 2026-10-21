package org.microemu.midp.media.audio;

import emu.SystemTimeBase;
import javax.microedition.media.Control;
import javax.microedition.media.Manager;
import org.microemu.midp.media.BasicPlayer;
import org.microemu.midp.media.RunnableInterface;

public class PCTonePlayer extends BasicPlayer implements RunnableInterface {
   public PCToneControl pcToneControl;
   public ToneInfo toneInfo;
   public boolean running;
   public int sequenceIndex;

   @Override
   public void setRunning(boolean isRunning) {
      this.running = isRunning;
   }

   @Override
   public void run() {
      try {
         this.sequenceIndex = 0;
         this.toneInfo = new ToneInfo();
         this.setRunning(true);

         while (this.isRunning() && this.sequenceIndex < this.pcToneControl.sequence.length) {
            byte b0;
            if ((b0 = this.getNext()) == -2) {
               this.getNext();
            } else if (b0 == -8) {
               this.toneInfo.setVolume(this.getNext());
            } else if (b0 == -3) {
               b0 = this.getNext();
               double d0 = 240.0 / (0.015625 * b0);
               this.toneInfo.setLengthOfTime((int)d0 / 16);
            } else if (b0 == -1) {
               this.toneInfo.setSleepDelay(this.getNext());
               Thread.sleep(this.toneInfo.getSleepDelay());
            } else if (b0 == -7 || b0 == -5) {
               this.playBlock();
            }
         }

         super.stop();
      } catch (Exception exception) {
      }
   }

   @Override
   public Control getControl(String controlType) {
      return controlType.equals(CONTROL_TYPE) ? this.pcToneControl : null;
   }

   @Override
   public boolean isRunning() {
      return this.running;
   }

   @Override
   public void close() {
   }

   @Override
   public synchronized void start() {
      try {
         new Thread(this).start();
         super.start();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public PCTonePlayer() {
      try {
         this.pcToneControl = new PCToneControl();
         this.setTimeBase(new SystemTimeBase());
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void playBlock() throws InterruptedException {
      byte b0 = this.getNext();

      while (this.sequenceIndex < this.pcToneControl.sequence.length && (b0 = this.getNext()) != -6) {
         if (b0 == -1) {
            Thread.sleep(this.toneInfo.getSleepDelay());
         } else if (b0 == -7) {
            this.getNext();
         } else {
            double d0;
            double d1 = (d0 = b0 - 69) / 12.0;
            double d2 = 440.0 * Math.pow(2.0, d1);
            this.toneInfo.setFrequency((int)d2);
            Manager.playTone(this.toneInfo.getFrequency(), this.toneInfo.getLengthOfTime(), this.toneInfo.getVolume());
            Thread.sleep(this.toneInfo.getLengthOfTime() + 20);
         }
      }

      if (b0 == -6) {
         this.getNext();
      }
   }

   public byte getNext() {
      return this.pcToneControl.sequence[this.sequenceIndex++];
   }

   @Override
   public synchronized void stop() {
      try {
         this.setRunning(false);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public Control[] getControls() {
      return null;
   }

   @Override
   public String getContentType() {
      return null;
   }
}
