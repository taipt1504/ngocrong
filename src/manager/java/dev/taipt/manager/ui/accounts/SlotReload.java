package dev.taipt.manager.ui.accounts;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * "Nạp lại slot" of the broken link band (control-manager.md 3.7): the account is logged out, and logged in again once
 * its session is idle (a new slot, a new class loader, a new link). Nothing waits: the window asks due() on each
 * refresh. An account still not idle after LIMIT_MS is given up (the user logs it in by hand). Swing thread.
 */
public final class SlotReload {
    public static final long LIMIT_MS = 30_000L;
    private final Map<String, Long> pending = new LinkedHashMap<>();

    public void start(Collection<String> accountIds, long now) {
        for (String id : accountIds) pending.put(id, now);
    }

    public boolean pending(String accountId) {
        return pending.containsKey(accountId);
    }

    /** @return the accounts to log in now (idle), removed from the list with those past LIMIT_MS */
    public List<String> due(Predicate<String> idle, long now) {
        List<String> out = new ArrayList<>();
        pending.entrySet().removeIf(e -> {
            if (idle.test(e.getKey())) {
                out.add(e.getKey());
                return true;
            }
            return now - e.getValue() > LIMIT_MS;
        });
        return out;
    }
}
