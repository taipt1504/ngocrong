package dev.taipt.manager;

/** Manager settings. Immutable. */
public final class Settings {
    public static final Settings DEFAULT = new Settings("", 10, true, 2);

    /** Game jar loaded into a slot; "" means the jar the emulator was started with. */
    public final String gameJar;
    /** Pause between two accounts in "log in all". */
    public final int loginGapSec;
    /** Stop "log in all" when one account fails. */
    public final boolean stopOnError;
    /** Warn when more accounts than this would share the machine's IP. */
    public final int ipWarnLimit;

    public Settings(String gameJar, int loginGapSec, boolean stopOnError, int ipWarnLimit) {
        this.gameJar = gameJar != null ? gameJar : "";
        this.loginGapSec = Math.max(3, loginGapSec);
        this.stopOnError = stopOnError;
        this.ipWarnLimit = Math.max(1, ipWarnLimit);
    }
}
