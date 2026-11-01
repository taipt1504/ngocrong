package dev.taipt.manager.ui.groups;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import dev.taipt.manager.mod.ModCatalog;

/**
 * What a save would change in a group (docs/design/control-manager.md 3.2 column 4, 3.4): one Change per key whose
 * value differs between the saved group and the working copy, in catalog order, with words a player reads ("tắt →
 * bật", "không quản lý → 5 000"), plus members joining or leaving. Pure; the panel only lists it.
 */
public final class GroupDiff {
    /** One changed key. Immutable. */
    public static final class Change {
        public final String key;
        /** Feature label ("Ngưỡng HP quái"), the key itself when unknown. */
        public final String label;
        /** The card's title, "" when unknown. */
        public final String card;
        /** null when the key was not managed. */
        public final String from;
        /** null when the key is no longer managed. */
        public final String to;
        public final String fromText;
        public final String toText;
        /** A spending key turned on (asks on save). */
        public final boolean spendsOn;
        /** The new value is out of the feature's range: save is blocked until fixed. */
        public final String error;

        Change(String key, String label, String card, String from, String to, String fromText, String toText,
               boolean spendsOn, String error) {
            this.key = key;
            this.label = label;
            this.card = card;
            this.from = from;
            this.to = to;
            this.fromText = fromText;
            this.toText = toText;
            this.spendsOn = spendsOn;
            this.error = error;
        }
    }

    public final List<Change> changes;
    public final List<String> joined;
    public final List<String> left;

    private GroupDiff(List<Change> changes, List<String> joined, List<String> left) {
        this.changes = Collections.unmodifiableList(changes);
        this.joined = Collections.unmodifiableList(joined);
        this.left = Collections.unmodifiableList(left);
    }

    public static GroupDiff of(Map<String, String> saved, Map<String, String> edited, Set<String> savedMembers,
                               Set<String> editedMembers) {
        List<Change> out = new ArrayList<>();
        Set<String> keys = new LinkedHashSet<>();
        for (ModCatalog.Feature f : ModCatalog.all()) keys.add(f.key);
        keys.addAll(saved.keySet());
        keys.addAll(edited.keySet());
        for (String k : keys) {
            String a = saved.get(k);
            String b = edited.get(k);
            if (a == null ? b == null : a.equals(b)) continue;
            ModCatalog.Feature f = ModCatalog.get(k);
            String error = f != null && b != null && !k.endsWith(".buf") ? f.check(b) : null;
            boolean spends = f != null && f.tier == ModCatalog.Tier.SPENDS && "1".equals(b) && !"1".equals(a);
            out.add(new Change(k, f != null ? f.label : k, card(k), a, b, text(f, a), text(f, b), spends, error));
        }
        List<String> joined = new ArrayList<>();
        for (String m : editedMembers) if (!savedMembers.contains(m)) joined.add(m);
        List<String> left = new ArrayList<>();
        for (String m : savedMembers) if (!editedMembers.contains(m)) left.add(m);
        return new GroupDiff(out, joined, left);
    }

    public boolean isEmpty() {
        return changes.isEmpty() && joined.isEmpty() && left.isEmpty();
    }

    public int size() {
        return changes.size() + joined.size() + left.size();
    }

    public int errors() {
        int n = 0;
        for (Change c : changes) if (c.error != null) n++;
        return n;
    }

    /** A value as a player reads it. */
    public static String text(ModCatalog.Feature f, String v) {
        if (v == null) return "không quản lý";
        if (f == null) return v.isEmpty() ? "(trống)" : v;
        switch (f.type) {
            case BOOL:
                return "1".equals(v) ? "bật" : "tắt";
            case ENUM:
                for (String o : f.options) {
                    int bar = o.indexOf('|');
                    if (bar > 0 && o.substring(0, bar).equals(v)) return o.substring(bar + 1);
                }
                return v;
            case INT:
                try {
                    return String.format(java.util.Locale.ROOT, "%,d", Long.parseLong(v.trim())).replace(',', ' ');
                } catch (NumberFormatException e) {
                    return v;
                }
            default:
                return v.isEmpty() ? "(trống)" : v.length() > 40 ? v.substring(0, 37) + "…" : v;
        }
    }

    static String card(String key) {
        for (ModCatalog.Component c : ModCatalog.components()) {
            if (c.keys.contains(key)) return c.title;
        }
        return "";
    }
}
