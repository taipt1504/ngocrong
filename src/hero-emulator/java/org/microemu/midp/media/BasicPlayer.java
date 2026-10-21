package org.microemu.midp.media;

import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;

public abstract class BasicPlayer implements Player {
   public static String CONTROL_TYPE = "ToneControl";
   public int state;
   public TimeBase timeBase;
   public int loopCount;
   public Vector listenersVector;

   public synchronized void setState(int newState) {
      this.state = newState;
   }

   @Override
   public synchronized void start() {
      this.setState(400);
   }

   @Override
   public void deallocate() {
   }

   public synchronized void setTimeBase(TimeBase master) {
      this.timeBase = master;
   }

   @Override
   public synchronized void setLoopCount(int count) {
      this.loopCount = count;
   }

   @Override
   public synchronized void addPlayerListener(PlayerListener playerListener) {
      this.getListenersVector().add(playerListener);
   }

   @Override
   public int getState() {
      return this.state;
   }

   public int getLoopCount() {
      return this.loopCount;
   }

   @Override
   public synchronized long setMediaTime(long now) {
      return 0L;
   }

   @Override
   public synchronized void stop() {
      this.setState(300);
   }

   @Override
   public long getDuration() {
      return 0L;
   }

   public synchronized void setListenersVector(Vector listeners) {
      this.listenersVector = listeners;
   }

   @Override
   public void prefetch() {
   }

   public TimeBase getTimeBase() {
      return this.timeBase;
   }

   @Override
   public long getMediaTime() {
      return 0L;
   }

   public BasicPlayer() {
      this.setListenersVector(new Vector());
      this.setLoopCount(0);
      this.setState(100);
   }

   public Vector getListenersVector() {
      return this.listenersVector;
   }

   @Override
   public void realize() {
   }

   @Override
   public void removePlayerListener(PlayerListener playerListener) {
      Enumeration enumeration = this.getListenersVector().elements();

      while (enumeration.hasMoreElements()) {
         PlayerListener playerlistener;
         if ((playerlistener = (PlayerListener)enumeration.nextElement()) == playerListener) {
            this.getListenersVector().remove(playerlistener);
            return;
         }
      }
   }
}
