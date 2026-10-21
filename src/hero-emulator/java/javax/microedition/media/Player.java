package javax.microedition.media;

public interface Player extends Controllable {
   int UNREALIZED = 100;
   int REALIZED = 200;
   int CLOSED = 0;
   int STARTED = 400;
   int PREFETCHED = 300;
   long TIME_UNKNOWN = -1L;

   void deallocate();

   void start();

   void close();

   long getMediaTime();

   void setLoopCount(int count);

   long getDuration();

   void addPlayerListener(PlayerListener playerListener);

   void realize();

   String getContentType();

   void removePlayerListener(PlayerListener playerListener);

   void prefetch();

   long setMediaTime(long now);

   int getState();

   void stop();
}
