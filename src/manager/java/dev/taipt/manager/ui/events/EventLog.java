package dev.taipt.manager.ui.events;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.ui.shell.Fold;

/**
 * The manager's events in one list (docs/design/control-manager.md 3.1, replaces the per-account log tabs): the last
 * MAX lines of ManagerLog with their account and level, filtered by account, level and words typed without
 * diacritics. Swing thread only.
 */
public final class EventLog {
    public static final int MAX = 2000;

    /** One log line. Immutable. */
    public static final class Event {
        public final long seq;
        public final String time;
        public final ManagerLog.Level level;
        /** "" for a manager-wide line. */
        public final String accountId;
        public final String account;
        public final String text;

        Event(long seq, String time, ManagerLog.Level level, String accountId, String account, String text) {
            this.seq = seq;
            this.time = time;
            this.level = level;
            this.accountId = accountId;
            this.account = account;
            this.text = text;
        }
    }

    /** Which lines a view shows. Immutable. */
    public static final class Filter {
        public static final Filter ALL = new Filter("", 0, "");
        /** "" for every account. */
        public final String accountId;
        /** 0 every level, 1 warnings and errors, 2 errors only. */
        public final int level;
        public final String query;

        public Filter(String accountId, int level, String query) {
            this.accountId = accountId != null ? accountId : "";
            this.level = level;
            this.query = query != null ? query : "";
        }

        public boolean accepts(Event e) {
            if (!accountId.isEmpty() && !accountId.equals(e.accountId)) return false;
            if (level >= 1 && e.level != ManagerLog.Level.WARN && e.level != ManagerLog.Level.ERROR) return false;
            if (level >= 2 && e.level != ManagerLog.Level.ERROR) return false;
            return Fold.matches(query, e.account + " " + e.text);
        }
    }

    public interface Listener {
        /** A line was added; dropped is how many old lines fell off the front (0 or 1). */
        void added(Event e, int dropped);
    }

    private final List<Event> events = new ArrayList<>();
    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private long seq;

    public Event append(String time, ManagerLog.Level level, String accountId, String account, String text) {
        Event e = new Event(++seq, time, level, accountId != null ? accountId : "", account != null ? account : "", text);
        events.add(e);
        int dropped = 0;
        if (events.size() > MAX) {
            events.remove(0);
            dropped = 1;
        }
        for (Listener l : listeners) l.added(e, dropped);
        return e;
    }

    public List<Event> all() {
        return new ArrayList<>(events);
    }

    public List<Event> filter(Filter f) {
        List<Event> out = new ArrayList<>();
        for (Event e : events) {
            if (f.accepts(e)) out.add(e);
        }
        return out;
    }

    public int size() {
        return events.size();
    }

    public void addListener(Listener l) {
        listeners.add(l);
    }
}
