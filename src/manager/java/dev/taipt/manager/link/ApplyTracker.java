package dev.taipt.manager.link;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.LongSupplier;

/**
 * The last "Lưu và áp dụng" (or "Tiếp tục") batch per account (docs/design/control-manager.md 2.4, 3.4): sent,
 * waiting for the game, applied (with warnings or errors), unconfirmed after 3 s in game, stopped, link broken. The
 * Swing thread starts a batch, manager-cmd marks what it sent, manager-core feeds the acks; every method locks.
 */
public final class ApplyTracker {
    public enum State {
        SENDING("đang áp"),
        WAIT_GAME("chờ vào game"),
        OK("đã áp"),
        WARN("thiếu điều kiện"),
        ERROR("lỗi"),
        UNCONFIRMED("chưa xác nhận"),
        STOPPED("đang dừng"),
        BROKEN("liên kết hỏng");

        public final String label;

        State(String label) {
            this.label = label;
        }
    }

    static final long UNCONFIRMED_NS = 3_000_000_000L;

    private static final class Entry {
        State state;
        long ver;
        long ackNanos;
    }

    private final LongSupplier clock;
    private final Map<String, Entry> entries = new LinkedHashMap<>();
    private long t0;
    private long lastAck;

    public ApplyTracker() {
        this(System::nanoTime);
    }

    ApplyTracker(LongSupplier clock) {
        this.clock = clock;
    }

    /** A new batch for these accounts; stopped ones are only reported. */
    public synchronized void begin(long t0Nanos, Collection<String> accounts, Collection<String> stopped) {
        entries.clear();
        t0 = t0Nanos;
        lastAck = 0;
        for (String id : accounts) {
            entries.put(id, entry(State.SENDING, 0));
        }
        for (String id : stopped) {
            entries.put(id, entry(State.STOPPED, 0));
        }
    }

    /** manager-cmd wrote version ver into the account's register; inGame false: applied on entering the game. */
    public synchronized void sent(String account, long ver, boolean inGame) {
        Entry e = entries.get(account);
        if (e == null || e.state == State.STOPPED) return;
        e.ver = ver;
        e.state = inGame ? State.SENDING : State.WAIT_GAME;
    }

    /** Not running: the group goes in at its next login; not part of this batch. */
    public synchronized void skip(String account) {
        entries.remove(account);
    }

    public synchronized void broken(String account) {
        Entry e = entries.get(account);
        if (e != null) e.state = State.BROKEN;
    }

    /** The game acknowledged version ver with ModControl's results ("k=ok;k=need:..."). @return it was this batch's */
    public synchronized boolean acked(String account, long ver, String results) {
        Entry e = entries.get(account);
        // only the first ack of this batch counts: a later stop or relogin write must not rewrite it or its time
        if (e == null || e.ver == 0 || ver < e.ver || e.state != State.SENDING && e.state != State.WAIT_GAME) return false;
        e.state = results.contains("=err:") ? State.ERROR : results.contains("=need:") ? State.WARN : State.OK;
        e.ackNanos = clock.getAsLong();
        lastAck = Math.max(lastAck, e.ackNanos);
        return true;
    }

    public synchronized State state(String account) {
        Entry e = entries.get(account);
        if (e == null) return null;
        return e.state == State.SENDING && clock.getAsLong() - t0 > UNCONFIRMED_NS ? State.UNCONFIRMED : e.state;
    }

    /** "Đã áp 8/8 slot · 120 ms", "Đã áp 6/8 · 2 chờ vào game", ...; "" before any batch. */
    public synchronized String summary() {
        if (entries.isEmpty()) return "";
        int ok = 0;
        int total = 0;
        Map<State, Integer> other = new LinkedHashMap<>();
        for (String id : entries.keySet()) {
            State s = state(id);
            if (s == State.STOPPED) {
                other.merge(s, 1, Integer::sum);
                continue;
            }
            total++;
            if (s == State.OK || s == State.WARN) ok++;
            if (s != State.OK) other.merge(s, 1, Integer::sum);
        }
        StringBuilder b = new StringBuilder();
        boolean sending = other.containsKey(State.SENDING);
        b.append(sending ? "Đang áp… " : "Đã áp ").append(ok).append('/').append(total).append(" slot");
        if (!sending && ok == total && total > 0 && lastAck > 0) b.append(" · ").append((lastAck - t0) / 1_000_000).append(" ms");
        for (Map.Entry<State, Integer> e : other.entrySet()) {
            if (e.getKey() != State.SENDING) b.append(" · ").append(e.getValue()).append(' ').append(e.getKey().label);
        }
        return b.toString();
    }

    private static Entry entry(State s, long ver) {
        Entry e = new Entry();
        e.state = s;
        e.ver = ver;
        return e;
    }
}
