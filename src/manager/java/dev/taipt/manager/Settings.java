package dev.taipt.manager;

/** Manager settings. Immutable. */
public final class Settings {
    /** Upper bound of maxSlots: past this the emulator tabs and the 1 s poll get too crowded to use. */
    public static final int MAX_SLOTS_LIMIT = 40;
    public static final Settings DEFAULT = new Settings("", 10, true, 2, 1500, 3000, 2, 2, 3, 10);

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
    /** Auto map: 0 no capsule, 1 special capsule (194) only, 2 also normal capsules (193, used up). */
    public final int capsuleMode;
    /** Auto map: a normal capsule only when it saves at least this many maps. */
    public final int capsuleSaveHops;
    /** Slots (game instances) open at once; each needs heap, see docs/control-manager/jvm.md. */
    public final int maxSlots;

    public Settings(String gameJar, int loginGapSec, boolean stopOnError, int ipWarnLimit) {
        this(gameJar, loginGapSec, stopOnError, ipWarnLimit, 1500, 3000, 2, 2, 3, 10);
    }

    public Settings(String gameJar, int loginGapSec, boolean stopOnError, int ipWarnLimit, int dialMs, int keyWaitMs,
                    int maxDialing, int capsuleMode, int capsuleSaveHops, int maxSlots) {
        this.gameJar = gameJar != null ? gameJar : "";
        this.loginGapSec = Math.max(3, loginGapSec);
        this.stopOnError = stopOnError;
        this.ipWarnLimit = Math.max(1, ipWarnLimit);
        this.dialMs = Math.max(1000, dialMs);
        this.keyWaitMs = Math.max(1000, keyWaitMs);
        this.maxDialing = Math.max(1, maxDialing);
        this.capsuleMode = Math.max(0, Math.min(2, capsuleMode));
        this.capsuleSaveHops = Math.max(1, capsuleSaveHops);
        this.maxSlots = Math.max(1, Math.min(MAX_SLOTS_LIMIT, maxSlots));
    }

    public Settings withLogin(int newLoginGapSec, boolean newStopOnError) {
        return new Settings(gameJar, newLoginGapSec, newStopOnError, ipWarnLimit, dialMs, keyWaitMs, maxDialing,
            capsuleMode, capsuleSaveHops, maxSlots);
    }

    public Settings withCapsule(int newMode) {
        return new Settings(gameJar, loginGapSec, stopOnError, ipWarnLimit, dialMs, keyWaitMs, maxDialing, newMode,
            capsuleSaveHops, maxSlots);
    }
}
