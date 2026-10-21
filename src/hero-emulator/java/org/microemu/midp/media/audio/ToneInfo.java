package org.microemu.midp.media.audio;

public class ToneInfo {
   public int frequency;
   public int lengthOfTime;
   public int sleepDelay;
   public int volume;

   @Override
   public String toString() {
      return "Frequency: "
         + this.getFrequency()
         + " LengthOfTime: "
         + this.getLengthOfTime()
         + " SleepDelay: "
         + this.getSleepDelay()
         + " Volume: "
         + this.getVolume();
   }

   public int getSleepDelay() {
      return this.sleepDelay;
   }

   public void setLengthOfTime(int newLengthOfTime) {
      this.lengthOfTime = newLengthOfTime;
   }

   public ToneInfo() {
      this.setVolume(100);
   }

   public void setFrequency(int newFrequency) {
      this.frequency = newFrequency;
   }

   public void setSleepDelay(int newSleepDelay) {
      this.sleepDelay = newSleepDelay;
   }

   public int getFrequency() {
      return this.frequency;
   }

   public int getLengthOfTime() {
      return this.lengthOfTime;
   }

   public int getVolume() {
      return this.volume;
   }

   public void setVolume(int newVolume) {
      this.volume = newVolume;
   }
}
