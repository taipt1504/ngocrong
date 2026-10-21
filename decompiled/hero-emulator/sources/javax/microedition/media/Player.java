package javax.microedition.media;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/media/Player.class */
public interface Player extends Controllable {
    public static final /* synthetic */ long TIME_UNKNOWN = -1;
    public static final /* synthetic */ int UNREALIZED = 100;
    public static final /* synthetic */ int REALIZED = 200;
    public static final /* synthetic */ int CLOSED = 0;
    public static final /* synthetic */ int STARTED = 400;
    public static final /* synthetic */ int PREFETCHED = 300;

    void deallocate();

    void start();

    void close();

    long getMediaTime();

    void setLoopCount(int i);

    long getDuration();

    void addPlayerListener(PlayerListener playerListener);

    void realize();

    String getContentType();

    void removePlayerListener(PlayerListener playerListener);

    void prefetch();

    long setMediaTime(long j);

    int getState();

    void stop();
}
