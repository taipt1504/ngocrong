package dev.taipt.manager.stats;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import dev.taipt.manager.slot.SlotInfo;
import dev.taipt.manager.store.BossKills;
import dev.taipt.manager.store.PickHistory;

/**
 * "Ghi thống kê chơi" (docs/design/stats-dashboard.md 3): turns each in-game account's snapshot into minute rows.
 * SlotController calls sample() once per 1 s timer tick for every account in game (manager-core); the hook's
 * counters are cumulative, so the row takes their increments: a counter that went down started over (an owner
 * restarted, a new game load) and counts from 0, a counter that vanished (its owner turned off) counts from 0 when it
 * comes back, the first sample of an account only sets the baseline. Levels (TN, power, gold, gems) count only what
 * they gained, gold and gems also what they lost, never as a reset (spending TN lowers it). Gauges (players, alive
 * mobs, fps) are summed times the interval. An interval longer than GAP_MS (the machine slept, the manager stalled) adds
 * no time. A finished minute goes to the sink at once; nothing is written while the setting is off. Never stores a
 * player's name: players are counted, zone.attackedby is not read. manager-core only, except setOn.
 */
public final class StatsRecorder {
    /** Where finished rows and events go (StatsStore through manager-io; a list in tests). */
    public interface Sink {
        void rows(String accountId, List<StatRow> rows);

        void events(String accountId, List<StatEvent> events);
    }

    static final long GAP_MS = 120_000L;

    /** Snapshot counters: metric ← key ("farm.landed" read from SlotInfo.farm "landed", and so on). */
    private static final String[][] COUNTERS = {
        {"landed", "farm.landed"}, {"atk", "bench.pkt.54"}, {"wasted", "farm.wasted"}, {"wLow", "farm.wastedLow"},
        {"wCont", "farm.wastedContested"}, {"kills", "farm.kills"}, {"lastHits", "farm.lastHits"},
        {"deaths", "bench.deaths"}, {"zoneCh", "bench.zoneChanges"}, {"pullBacks", "farm.resets"},
        {"hops", "farm.hops"}, {"picks", "bench.pick.got"}, {"beans", "spend.bean"},
        {"bFound", "event.found"}, {"evLast", "event.lastHits"}, {"evDrops", "event.drops"},
        {"evKills", "event.kills"},
    };
    /** TimeBudget buckets of both attack owners (farm.t.*, event.t.*) → time columns. */
    private static final String[][] BUDGET = {
        {"RESPAWN_WAIT", "tRespawn"}, {"TRAVEL", "tTravel"}, {"ATTACK_READY", "tAttack"}, {"COOLDOWN_WAIT", "tCooldown"},
        {"PICK", "tPick"}, {"ZONE_HOP", "tHop"}, {"PREEMPTED", "tOther"}, {"STALL", "tOther"}, {"RECOVER", "tRecover"},
    };

    private final Sink sink;
    private final Map<String, Track> tracks = new HashMap<>();
    private volatile boolean on;

    public StatsRecorder(Sink sink) {
        this.sink = sink;
    }

    /** The setting changed (any thread); turning off drops the open minutes at the next call. */
    public void setOn(boolean v) {
        on = v;
    }

    public boolean on() {
        return on;
    }

    private static final class Track {
        long openMinute = -1;
        final Map<String, StatRow> open = new LinkedHashMap<>();
        final Map<String, Long> prev = new HashMap<>();
        final List<StatEvent> events = new ArrayList<>();
        long lastAt;
        /** Logins before the minute's first sample: counted in that row, with its labels. */
        int pendingLogins;
        /** A sample set the baseline already (the first one only does that). */
        boolean sampled;
        long benchSec = -1;
        long tn = -1, sm = -1, gold = -1, gem = -1;
        /** Labels of the last sample, for what arrives between samples (a kill, a disconnect). */
        int map = -1, zone = -1;
        String feature = StatRow.IDLE, variant = "-";
    }

    /** One timer sample of an account in game. */
    public void sample(String accountId, SlotInfo s, long now) {
        if (!checkOn()) return;
        Track t = track(accountId);
        boolean first = !t.sampled;
        t.sampled = true;
        long minute = now - Math.floorMod(now, 60_000L);
        if (t.openMinute != minute) close(accountId, t);
        t.openMinute = minute;
        t.map = s.mapId;
        t.zone = s.zone;
        t.feature = feature(s);
        t.variant = StatRow.clean(s.bench.get("combat.variant"), "-");
        StatRow r = row(t, minute);
        r.v[StatRow.LOGINS] += t.pendingLogins;
        t.pendingLogins = 0;
        long dt = first || t.lastAt == 0 ? 0 : now - t.lastAt;
        if (dt < 0 || dt > GAP_MS) dt = 0;
        t.lastAt = now;

        long sec = num(s.bench.get("sec"), -1);
        boolean newLoad = sec >= 0 && t.benchSec >= 0 && sec < t.benchSec;
        if (sec >= 0) t.benchSec = sec;
        if (newLoad) {
            for (Map.Entry<String, Long> e : t.prev.entrySet()) e.setValue(0L); // a new game counts from 0
            t.tn = t.sm = t.gold = t.gem = -1;
        }
        long deathsBefore = r.v[StatRow.DEATHS];
        for (String[] c : COUNTERS) {
            long cur = c[0].equals("evKills") ? eventKills(s.event.get("kills")) : num(value(s, c[1]), -1);
            r.v[StatRow.index(c[0])] += step(t, c[1], cur, first);
        }
        for (String[] b : BUDGET) {
            for (String owner : new String[] {"farm", "event"}) {
                String key = owner + ".t." + b[0];
                r.v[StatRow.index(b[1])] += step(t, key, num(value(s, key), -1), first);
            }
        }
        long deaths = Math.min(20, r.v[StatRow.DEATHS] - deathsBefore);
        for (int i = 0; i < deaths; i++) t.events.add(new StatEvent(now, StatEvent.DEATH, t.map, t.zone, 0, ""));

        long tn = num(s.stats.get("me.tn"), -1);
        if (tn >= 0 && t.tn >= 0 && tn > t.tn) r.v[StatRow.TN] += tn - t.tn;
        if (tn >= 0) t.tn = tn;
        long sm = num(s.bench.get("power"), -1);
        if (sm >= 0 && t.sm >= 0 && sm > t.sm) r.v[StatRow.SM] += sm - t.sm;
        if (sm >= 0) t.sm = sm;
        long gold = num(s.stats.get("me.gold"), -1);
        if (gold >= 0 && t.gold >= 0) r.v[gold > t.gold ? StatRow.GOLD_IN : StatRow.GOLD_OUT] += Math.abs(gold - t.gold);
        if (gold >= 0) t.gold = gold;
        long gem = num(s.stats.get("me.gem"), -1);
        if (gem >= 0 && t.gem >= 0) r.v[gem > t.gem ? StatRow.GEM_IN : StatRow.GEM_OUT] += Math.abs(gem - t.gem);
        if (gem >= 0) t.gem = gem;

        r.v[StatRow.MS] += dt;
        r.v[StatRow.PLAYER_MS] += dt * Math.max(0, num(s.bench.get("players"), 0));
        r.v[StatRow.MOB_MS] += dt * aliveMobs(s.bench.get("mobs"));
        r.v[StatRow.FPS_MS] += dt * Math.max(0, num(s.bench.get("fps"), 0));
        flushEvents(accountId, t);
    }

    /** The increment of a cumulative counter (rules in the class comment); cur -1 when the key is absent. */
    private static long step(Track t, String key, long cur, boolean first) {
        Long prev = t.prev.get(key);
        if (cur < 0) {
            if (prev != null) t.prev.put(key, 0L); // the owner stopped: it starts from 0 when it comes back
            return 0;
        }
        t.prev.put(key, cur);
        if (prev == null) return first ? 0 : cur;
        return cur >= prev ? cur - prev : cur;
    }

    /** Logged in (or back in after a drop: relogin). */
    public void login(String accountId, long now, boolean relogin, int map, int zone) {
        if (!checkOn()) return;
        Track t = track(accountId);
        if (t.sampled && t.openMinute >= 0) row(t, t.openMinute).v[StatRow.LOGINS]++;
        else t.pendingLogins++; // the labels (map, feature) come with the first sample
        t.events.add(new StatEvent(now, relogin ? StatEvent.RELOGIN : StatEvent.LOGIN, map, zone, 0, ""));
        flushEvents(accountId, t);
    }

    /** The game lost its connection (IN_GAME → DISCONNECTED). */
    public void disconnect(String accountId, long now) {
        if (!checkOn()) return;
        Track t = track(accountId);
        (t.openMinute >= 0 ? row(t, t.openMinute) : pending(t, now)).v[StatRow.DISC]++;
        t.events.add(new StatEvent(now, StatEvent.DISCONNECT, t.map, t.zone, 0, ""));
        close(accountId, t);
        t.lastAt = 0; // no time across the drop
    }

    /** The session ended (logout, slot closed): the open minute is written, the next login starts a new baseline. */
    public void leave(String accountId, long now) {
        Track t = tracks.remove(accountId);
        if (t == null || !on) return;
        t.events.add(new StatEvent(now, StatEvent.LOGOUT, t.map, t.zone, 0, ""));
        close(accountId, t);
    }

    /** Boss kills the history already parsed (store.BossKills.newKills): counted in the open minute. */
    public void kills(String accountId, List<BossKills.Kill> kills, long now) {
        if (kills.isEmpty() || !checkOn()) return;
        Track t = track(accountId);
        StatRow r = t.openMinute >= 0 ? row(t, t.openMinute) : pending(t, now);
        for (BossKills.Kill k : kills) {
            r.v[StatRow.B_KILLED]++;
            if (k.ours) r.v[StatRow.B_OWN]++;
            t.events.add(new StatEvent(k.at, StatEvent.BOSS, k.map, k.zone, !k.known ? -1 : k.ours ? 1 : 0, k.boss));
        }
        flushEvents(accountId, t);
    }

    /** Picks the history already parsed (store.PickHistory.newPicks): one event each, for the drops table. */
    public void picks(String accountId, List<PickHistory.Pick> picks) {
        if (picks.isEmpty() || !checkOn()) return;
        Track t = track(accountId);
        for (PickHistory.Pick p : picks) {
            t.events.add(new StatEvent(p.at, StatEvent.PICK, p.map, -1, p.quantity, String.valueOf(p.item)));
        }
        flushEvents(accountId, t);
    }

    /** The 1 s timer: writes the minutes that are over (also for accounts that stopped sampling). */
    public void tick(long now) {
        if (!checkOn()) return;
        long minute = now - Math.floorMod(now, 60_000L);
        for (Map.Entry<String, Track> e : tracks.entrySet()) {
            Track t = e.getValue();
            if (t.openMinute >= 0 && t.openMinute < minute) {
                close(e.getKey(), t);
                t.openMinute = -1;
            }
        }
    }

    /** Writes every open minute (window close, before StoreWriter.flush). */
    public void flushAll() {
        if (!on) return;
        for (Map.Entry<String, Track> e : tracks.entrySet()) close(e.getKey(), e.getValue());
    }

    /** Accounts with a baseline (tests). */
    int tracked() {
        return tracks.size();
    }

    private boolean checkOn() {
        if (!on && !tracks.isEmpty()) tracks.clear(); // turned off: nothing open is written
        return on;
    }

    private Track track(String accountId) {
        Track t = tracks.get(accountId);
        if (t == null) {
            t = new Track();
            tracks.put(accountId, t);
        }
        return t;
    }

    /** A row for something that came before the first sample of a minute. */
    private StatRow pending(Track t, long now) {
        t.openMinute = now - Math.floorMod(now, 60_000L);
        return row(t, t.openMinute);
    }

    private static StatRow row(Track t, long minute) {
        StatRow probe = new StatRow(minute, t.map, t.zone, t.feature, t.variant);
        StatRow r = t.open.get(probe.key());
        if (r == null) {
            r = probe;
            t.open.put(r.key(), r);
        }
        return r;
    }

    private void close(String accountId, Track t) {
        List<StatRow> rows = new ArrayList<>();
        for (StatRow r : t.open.values()) {
            if (!r.empty()) rows.add(r);
        }
        t.open.clear();
        if (!rows.isEmpty()) sink.rows(accountId, Collections.unmodifiableList(rows));
        flushEvents(accountId, t);
    }

    private void flushEvents(String accountId, Track t) {
        if (t.events.isEmpty()) return;
        List<StatEvent> ev = new ArrayList<>(t.events);
        t.events.clear();
        sink.events(accountId, Collections.unmodifiableList(ev));
    }

    /** The attack owner that reports: the event hunter, Tàn sát, Auto boss, else idle. */
    static String feature(SlotInfo s) {
        String ev = s.event.get("state");
        if (ev != null && !ev.isEmpty() && !"off".equals(ev)) return StatRow.EVENT;
        if (s.farm.containsKey("state")) return StatRow.FARM;
        if ("1".equals(s.mod.get("akb")) || "1".equals(s.mod.get("bosshunt"))) return StatRow.BOSS;
        return StatRow.IDLE;
    }

    private static String value(SlotInfo s, String key) {
        int dot = key.indexOf('.');
        String family = key.substring(0, dot);
        String k = key.substring(dot + 1);
        switch (family) {
            case "farm": return s.farm.get(k);
            case "event": return s.event.get(k);
            case "bench": return s.bench.get(k);
            case "spend": return s.spend.get(k);
            default: return null;
        }
    }

    /** "Bí ma:3,Ma trơi:1" → 4; -1 when the hunter does not report. */
    static long eventKills(String v) {
        if (v == null) return -1;
        long n = 0;
        for (String part : v.split(",")) {
            int c = part.lastIndexOf(':');
            if (c > 0) n += Math.max(0, num(part.substring(c + 1), 0));
        }
        return n;
    }

    /** "alive/total" → alive. */
    static long aliveMobs(String v) {
        if (v == null) return 0;
        int c = v.indexOf('/');
        return Math.max(0, num(c >= 0 ? v.substring(0, c) : v, 0));
    }

    static long num(String v, long dflt) {
        if (v == null) return dflt;
        try {
            return Long.parseLong(v.trim());
        } catch (NumberFormatException e) {
            return dflt;
        }
    }
}
