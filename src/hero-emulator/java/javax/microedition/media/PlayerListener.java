package javax.microedition.media;

public interface PlayerListener {
   String END_OF_MEDIA = "endOfMedia";
   String ERROR = "error";
   String STOPPED = "stopped";
   String DEVICE_AVAILABLE = "deviceAvailable";
   String CLOSED = "closed";
   String VOLUME_CHANGED = "volumeChanged";
   String STARTED = "started";
   String DEVICE_UNAVAILABLE = "deviceUnavailable";
   String DURATION_UPDATED = "durationUpdated";

   void playerUpdate(Player player, String str, Object obj);
}
