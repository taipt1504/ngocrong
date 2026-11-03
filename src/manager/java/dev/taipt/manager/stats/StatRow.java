package dev.taipt.manager.stats;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * One bucket of play statistics (docs/design/stats-dashboard.md 2): its start (a minute, an hour or a day, epoch ms),
 * the labels it was played under (map, zone, feature, combat variant) and the sums of the metrics in NAMES. Rates are
 * never stored: TN/giờ is the sum of tn over the sum of ms, computed when read. Not thread-safe; a row handed to
 * another thread is no longer changed.
 */
public final class StatRow {
    /** Metric columns, in file order (the header names them, so a reader takes them by name). */
    public static final String[] NAMES = {
        "ms", "tn", "sm", "goldIn", "goldOut", "gemIn", "gemOut",
        "landed", "atk", "wasted", "wLow", "wCont", "kills", "lastHits", "deaths", "zoneCh", "pullBacks", "hops",
        "picks", "beans",
        "tRespawn", "tTravel", "tAttack", "tCooldown", "tPick", "tHop", "tOther", "tRecover",
        "bFound", "bKilled", "bOwn", "evKills", "evLast", "evDrops",
        "disc", "logins", "playerMs", "mobMs", "fpsMs"};

    public static final int MS = 0, TN = 1, SM = 2, GOLD_IN = 3, GOLD_OUT = 4, GEM_IN = 5, GEM_OUT = 6, LANDED = 7,
        ATK = 8, WASTED = 9, W_LOW = 10, W_CONT = 11, KILLS = 12, LAST_HITS = 13, DEATHS = 14, ZONE_CH = 15,
        PULL_BACKS = 16, HOPS = 17, PICKS = 18, BEANS = 19, T_RESPAWN = 20, T_TRAVEL = 21, T_ATTACK = 22,
        T_COOLDOWN = 23, T_PICK = 24, T_HOP = 25, T_OTHER = 26, T_RECOVER = 27, B_FOUND = 28, B_KILLED = 29,
        B_OWN = 30, EV_KILLS = 31, EV_LAST = 32, EV_DROPS = 33, DISC = 34, LOGINS = 35, PLAYER_MS = 36, MOB_MS = 37,
        FPS_MS = 38;
    /** The time budget columns (TimeBudget buckets; PREEMPTED and STALL folded into tOther). */
    public static final int T_FIRST = T_RESPAWN, T_LAST = T_RECOVER;

    /** Features a minute is played under (the attack owner that reported, else "idle"). */
    public static final String FARM = "farm", EVENT = "event", BOSS = "boss", IDLE = "idle";

    private static final Map<String, Integer> INDEX = new HashMap<>();
    static {
        for (int i = 0; i < NAMES.length; i++) INDEX.put(NAMES[i], i);
    }

    public final long t;
    public final int map;
    public final int zone;
    public final String feature;
    public final String variant;
    public final long[] v;

    public StatRow(long t, int map, int zone, String feature, String variant) {
        this(t, map, zone, feature, variant, new long[NAMES.length]);
    }

    StatRow(long t, int map, int zone, String feature, String variant, long[] v) {
        this.t = t;
        this.map = map;
        this.zone = zone;
        this.feature = clean(feature, IDLE);
        this.variant = clean(variant, "-");
        this.v = v;
    }

    /** The index of a metric name, -1 when unknown. */
    public static int index(String name) {
        Integer i = INDEX.get(name);
        return i != null ? i : -1;
    }

    /** Labels only (no time): rows with the same key add up. */
    public String key() {
        return map + "\t" + zone + "\t" + feature + "\t" + variant;
    }

    public void add(StatRow o) {
        for (int i = 0; i < v.length; i++) v[i] += o.v[i];
    }

    public boolean empty() {
        for (long x : v) {
            if (x != 0) return false;
        }
        return true;
    }

    /** A copy at another start, the same labels and sums. */
    public StatRow at(long start) {
        return new StatRow(start, map, zone, feature, variant, Arrays.copyOf(v, v.length));
    }

    /** A copy at another start with other labels (a sum over maps, features...). */
    public StatRow relabel(long start, int newMap, int newZone, String newFeature, String newVariant) {
        return new StatRow(start, newMap, newZone, newFeature, newVariant, Arrays.copyOf(v, v.length));
    }

    /** Hours in game. */
    public double hours() {
        return v[MS] / 3_600_000.0;
    }

    /** A sum per in-game hour, 0 without time. */
    public double perHour(int metric) {
        return v[MS] > 0 ? v[metric] * 3_600_000.0 / v[MS] : 0;
    }

    /** A sum per in-game minute, 0 without time. */
    public double perMinute(int metric) {
        return v[MS] > 0 ? v[metric] * 60_000.0 / v[MS] : 0;
    }

    /** The time average of a gauge (players, alive mobs, fps), 0 without time. */
    public double mean(int gaugeMs) {
        return v[MS] > 0 ? (double) v[gaugeMs] / v[MS] : 0;
    }

    /** a / b, 0 when b is 0. */
    public double ratio(int a, int b) {
        return v[b] != 0 ? (double) v[a] / v[b] : 0;
    }

    /** TN per alive-mob-minute (tools/bench/ctrace.py): tn over the minutes times the alive mobs. */
    public double tnPerMobMinute() {
        return v[MOB_MS] > 0 ? v[TN] * 60_000.0 / v[MOB_MS] : 0;
    }

    /** The column text of the file: no tab, no line break; empty as the default. */
    static String clean(String s, String dflt) {
        if (s == null || s.trim().isEmpty()) return dflt;
        return s.trim().replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }
}
