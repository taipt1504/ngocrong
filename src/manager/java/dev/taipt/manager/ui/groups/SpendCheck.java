package dev.taipt.manager.ui.groups;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import dev.taipt.manager.mod.ModCatalog;

/**
 * The one check every path that can turn a spending feature on goes through (docs/design/control-manager.md 3.3,
 * MODS.md 5.1): save, save and apply, assigning accounts to a group, restoring a saved version, undo then save, Tiếp
 * tục, importing a config. It asks only when something new would spend: a SPENDS key going from off to on, or an
 * account joining a group that has one on. Values outside the game's mechanics (MODS.md 2.9) are asked once per value:
 * only those that differ from what the group already saved. Pure.
 */
public final class SpendCheck {
    /** What to ask; empty lists mean no question. Immutable. */
    public static final class Ask {
        /** Spending features (labels) that would start spending. */
        public final List<String> spends;
        /** Accounts (labels) that would spend: the members when a key turns on, the joining ones otherwise. */
        public final List<String> accounts;
        /** "Label = value (mechanics)" of new values outside the mechanics. */
        public final List<String> outside;

        Ask(List<String> spends, List<String> accounts, List<String> outside) {
            this.spends = spends;
            this.accounts = accounts;
            this.outside = outside;
        }

        public boolean needed() {
            return !spends.isEmpty() || !outside.isEmpty();
        }
    }

    private SpendCheck() {
    }

    /** SPENDS features on in after and not in before (labels, catalog order). */
    public static List<String> turnedOn(Map<String, String> before, Map<String, String> after) {
        List<String> out = new ArrayList<>();
        for (ModCatalog.Feature f : ModCatalog.all()) {
            if (f.tier == ModCatalog.Tier.SPENDS && "1".equals(after.get(f.key)) && !"1".equals(before.get(f.key))
                && !out.contains(f.label)) {
                out.add(f.label);
            }
        }
        return out;
    }

    /** SPENDS features on in a group. */
    public static List<String> on(Map<String, String> values) {
        return turnedOn(java.util.Collections.<String, String>emptyMap(), values);
    }

    /**
     * A save of a group.
     * @param members labels of every member after the save
     * @param joining labels of the members that were not in the group before
     */
    public static Ask save(Map<String, String> saved, Map<String, String> edited, Collection<String> members,
                           Collection<String> joining) {
        List<String> newly = turnedOn(saved, edited);
        List<String> spends = new ArrayList<>(newly);
        List<String> accounts = new ArrayList<>();
        if (!newly.isEmpty()) {
            accounts.addAll(members);
            for (String s : on(edited)) if (!spends.contains(s)) spends.add(s);
        } else if (!joining.isEmpty()) {
            List<String> already = on(edited);
            if (!already.isEmpty()) {
                spends.addAll(already);
                accounts.addAll(joining);
            }
        }
        List<String> outside = new ArrayList<>();
        for (ModCatalog.Feature f : ModCatalog.all()) {
            String v = edited.get(f.key);
            if (v == null || f.check(v) != null || !f.outsideMechanics(v)) continue;
            if (v.equals(saved.get(f.key))) continue; // confirmed with the last save
            outside.add(f.label + " = " + v + " (" + f.mechanics + ")");
        }
        return new Ask(spends, accounts, outside);
    }

    /** Accounts assigned to a group outside the group editor (Tài khoản → Gán nhóm). */
    public static Ask assign(Map<String, String> group, Collection<String> joining) {
        List<String> spends = joining.isEmpty() ? new ArrayList<String>() : on(group);
        return new Ask(spends, spends.isEmpty() ? new ArrayList<String>() : new ArrayList<>(joining),
            new ArrayList<String>());
    }
}
