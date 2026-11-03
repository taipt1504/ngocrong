package dev.taipt.manager;

/** Manager settings. Immutable. */
public final class Settings {
    /** Upper bound of maxSlots: past this the emulator tabs and the 1 s poll get too crowded to use. */
    public static final int MAX_SLOTS_LIMIT = 40;
    public static final Settings DEFAULT = new Settings("", 10, true, 2, 1500, 3000, 2, 10);
    /** Days of minute statistics kept (Thống kê); the hourly rollups stay. */
    public static final int STATS_DAYS_MIN = 3;
    public static final int STATS_DAYS_MAX = 365;

    /** Game jar loaded into a slot; "" means the jar the emulator was started with. */
    public final String gameJar;
    /** Pause between two accounts in "log in all". */
    public final int loginGapSec;
    /** Stop "log in all" when one account fails. */
    public final boolean stopOnError;
    /** Warn when more accounts than this would share the machine's IP. */
    public final int ipWarnLimit;
    /** Crowded server, auto login only: redial this long after a drop (the game alone waits 5 s). */
    public final int dialMs;
    /** Crowded server, auto login only: hang up a connection that got no key in this long and redial. */
    public final int keyWaitMs;
    /** Slots that may dial a crowded server at the same time; their dial rates add up on one IP. */
    public final int maxDialing;
    /** Slots (game instances) open at once; each needs heap, see docs/control-manager/jvm.md. */
    public final int maxSlots;
    /**
     * "Ghi thống kê chơi" (docs/design/stats-dashboard.md): the manager records each account's play figures by minute
     * under accounts/<id>/stats/. Off by default: nothing is written until the user turns it on.
     */
    public final boolean statsOn;
    /** Days the minute statistics are kept before only their hourly rollup remains. */
    public final int statsDays;

    public Settings(String gameJar, int loginGapSec, boolean stopOnError, int ipWarnLimit) {
        this(gameJar, loginGapSec, stopOnError, ipWarnLimit, 1500, 3000, 2, 10);
    }

    public Settings(String gameJar, int loginGapSec, boolean stopOnError, int ipWarnLimit, int dialMs, int keyWaitMs,
                    int maxDialing, int maxSlots) {
        this(gameJar, loginGapSec, stopOnError, ipWarnLimit, dialMs, keyWaitMs, maxDialing, maxSlots, false, 30);
    }

    public Settings(String gameJar, int loginGapSec, boolean stopOnError, int ipWarnLimit, int dialMs, int keyWaitMs,
                    int maxDialing, int maxSlots, boolean statsOn, int statsDays) {
        this.gameJar = gameJar != null ? gameJar : "";
        this.loginGapSec = Math.max(3, loginGapSec);
        this.stopOnError = stopOnError;
        this.ipWarnLimit = Math.max(1, ipWarnLimit);
        this.dialMs = Math.max(1000, dialMs);
        this.keyWaitMs = Math.max(1000, keyWaitMs);
        this.maxDialing = Math.max(1, maxDialing);
        this.maxSlots = Math.max(1, Math.min(MAX_SLOTS_LIMIT, maxSlots));
        this.statsOn = statsOn;
        this.statsDays = Math.max(STATS_DAYS_MIN, Math.min(STATS_DAYS_MAX, statsDays));
    }

    public Settings withLogin(int newLoginGapSec, boolean newStopOnError) {
        return new Settings(gameJar, newLoginGapSec, newStopOnError, ipWarnLimit, dialMs, keyWaitMs, maxDialing,
            maxSlots, statsOn, statsDays);
    }
}
