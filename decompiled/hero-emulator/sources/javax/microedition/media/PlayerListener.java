package javax.microedition.media;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/media/PlayerListener.class */
public interface PlayerListener {
    public static final /* synthetic */ String END_OF_MEDIA = "endOfMedia";
    public static final /* synthetic */ String ERROR = "error";
    public static final /* synthetic */ String STOPPED = "stopped";
    public static final /* synthetic */ String DEVICE_AVAILABLE = "deviceAvailable";
    public static final /* synthetic */ String CLOSED = "closed";
    public static final /* synthetic */ String VOLUME_CHANGED = "volumeChanged";
    public static final /* synthetic */ String STARTED = "started";
    public static final /* synthetic */ String DEVICE_UNAVAILABLE = "deviceUnavailable";
    public static final /* synthetic */ String DURATION_UPDATED = "durationUpdated";

    void playerUpdate(Player player, String str, Object obj);
}
