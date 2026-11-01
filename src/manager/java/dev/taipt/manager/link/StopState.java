package dev.taipt.manager.link;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * "Dừng tất cả" as the manager remembers it (docs/design/control-manager.md 2.4): the stopped accounts stay stopped
 * across a relogin (auto login would otherwise apply the group again and Tàn sát would run without the user asking)
 * until "Tiếp tục" clears them. Any thread.
 */
public final class StopState {
    private final Set<String> stopped = ConcurrentHashMap.newKeySet();
    private final Map<String, Boolean> acked = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();
    private volatile long current;

    /** Marks the accounts stopped. @return the stop id to write into each game */
    public long stop(Collection<String> accounts, Collection<String> running) {
        long id = ids.incrementAndGet();
        current = id;
        stopped.addAll(accounts);
        acked.clear();
        for (String a : running) acked.put(a, Boolean.FALSE);
        return id;
    }

    public long current() {
        return current;
    }

    public boolean isStopped(String account) {
        return stopped.contains(account);
    }

    public boolean any() {
        return !stopped.isEmpty();
    }

    /** The game of the account acknowledged stop id. @return it was the first ack of the current stop */
    public boolean acked(String account, long id) {
        return id >= current && current > 0 && Boolean.FALSE.equals(acked.replace(account, Boolean.TRUE));
    }

    /** Clears every stopped account ("Tiếp tục" only). @return the accounts that were stopped */
    public List<String> resume() {
        List<String> out = new ArrayList<>(stopped);
        stopped.clear();
        acked.clear();
        return out;
    }

    /** "Đã dừng 8/8" while a stop is on, else "". */
    public String summary() {
        if (stopped.isEmpty()) return "";
        int n = 0;
        for (Boolean b : acked.values()) {
            if (b) n++;
        }
        return "Đã dừng " + n + "/" + acked.size();
    }
}
