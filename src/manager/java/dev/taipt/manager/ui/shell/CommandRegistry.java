package dev.taipt.manager.ui.shell;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * The commands of the window (docs/design/control-manager.md 3.3): fixed ones added once, and providers asked on each
 * search for what changes (accounts, groups, feature cards). Swing thread only.
 */
public final class CommandRegistry {
    private final Map<String, Command> fixed = new LinkedHashMap<>();
    private final List<Supplier<List<Command>>> providers = new ArrayList<>();

    public Command add(Command c) {
        fixed.put(c.id, c);
        return c;
    }

    public void addProvider(Supplier<List<Command>> p) {
        providers.add(p);
    }

    public Command get(String id) {
        return fixed.get(id);
    }

    /** Runs a fixed command by id. @return whether it ran */
    public boolean run(String id) {
        Command c = fixed.get(id);
        return c != null && c.run();
    }

    public List<Command> fixed() {
        return new ArrayList<>(fixed.values());
    }

    public List<Command> all() {
        List<Command> out = new ArrayList<>(fixed.values());
        for (Supplier<List<Command>> p : providers) out.addAll(p.get());
        return out;
    }

    /**
     * Enabled commands matching every word of the query without diacritics, best first (ties keep registry order);
     * a blank query lists the fixed commands.
     */
    public List<Command> search(String query, int limit) {
        List<Command> source = Fold.words(query).length == 0 ? fixed() : all();
        List<int[]> hits = new ArrayList<>(); // {score, index}
        for (int i = 0; i < source.size(); i++) {
            Command c = source.get(i);
            int s = Fold.score(query, c.title, c.keywords + " " + c.group);
            if (s >= 0 && c.enabled()) hits.add(new int[] {s, i});
        }
        Collections.sort(hits, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
        List<Command> out = new ArrayList<>();
        for (int[] h : hits) {
            if (out.size() >= limit) break;
            out.add(source.get(h[1]));
        }
        return out;
    }
}
