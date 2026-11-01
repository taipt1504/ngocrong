package dev.taipt.manager.ui.groups;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.store.ManagerStore;

/**
 * Every path that can turn a spending key on asks, nothing else does (docs/design/control-manager.md 3.3,
 * ConfirmSheetTest of 4.3): SpendCheck is the one function save, assign, restore, undo and Tiếp tục go through.
 */
public class ConfirmSheetTest {
    private static Map<String, String> m(String... kv) {
        Map<String, String> out = new HashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) out.put(kv[i], kv[i + 1]);
        return out;
    }

    private static final List<String> NONE = Collections.emptyList();

    @Test
    public void theSpendingKeysAreTheCatalogs() {
        int n = 0;
        for (ModCatalog.Feature f : ModCatalog.all()) if (f.tier == ModCatalog.Tier.SPENDS) n++;
        assertTrue("drop and chodau at least", n >= 2);
        assertEquals(Arrays.asList(ModCatalog.get("drop").label), SpendCheck.turnedOn(m("drop", "0"), m("drop", "1")));
    }

    @Test
    public void saveAsksOnlyWhenASpendingKeyTurnsOn() {
        SpendCheck.Ask on = SpendCheck.save(m("drop", "0"), m("drop", "1"), Arrays.asList("TK 1", "TK 2"), NONE);
        assertTrue(on.needed());
        assertEquals(Arrays.asList("TK 1", "TK 2"), on.accounts);
        // already on and saved: an unrelated edit does not ask again (the old dialog asked on every save)
        assertFalse(SpendCheck.save(m("drop", "1"), m("drop", "1", "anquai", "1"), Arrays.asList("TK 1"), NONE).needed());
        // turned off: no question
        assertFalse(SpendCheck.save(m("drop", "1"), m("drop", "0"), Arrays.asList("TK 1"), NONE).needed());
        // a key absent before (not managed) and on now counts as turning on
        assertTrue(SpendCheck.save(m(), m("chodau", "1"), Arrays.asList("TK 1"), NONE).needed());
    }

    @Test
    public void joiningAGroupThatSpendsAsksForTheNewMembersOnly() {
        SpendCheck.Ask a = SpendCheck.save(m("drop", "1"), m("drop", "1"), Arrays.asList("TK 1", "TK 3"),
            Arrays.asList("TK 3"));
        assertTrue(a.needed());
        assertEquals(Arrays.asList("TK 3"), a.accounts);
        assertTrue(SpendCheck.assign(m("chodau", "1"), Arrays.asList("TK 4")).needed());
        assertFalse(SpendCheck.assign(m("chodau", "0"), Arrays.asList("TK 4")).needed());
        assertFalse(SpendCheck.assign(m("chodau", "1"), NONE).needed());
    }

    @Test
    public void restoringOrUndoingIsASaveOfOldValuesAndAsksTheSame() {
        Map<String, String> saved = m("drop", "0");
        Map<String, String> version = m("drop", "1"); // a version of last week had it on
        assertTrue(SpendCheck.save(saved, version, Arrays.asList("TK 1"), NONE).needed());
        // Tiếp tục: the stop turned the keys off in the game, resuming turns the group's on again
        assertTrue(SpendCheck.turnedOn(Collections.<String, String>emptyMap(), m("drop", "1", "chodau", "0")).size() == 1);
    }

    @Test
    public void outsideMechanicsIsAskedOncePerValue() {
        SpendCheck.Ask first = SpendCheck.save(m("tg", "40"), m("tg", "80"), Arrays.asList("TK 1"), NONE);
        assertEquals(1, first.outside.size());
        assertTrue(first.spends.isEmpty());
        assertFalse(SpendCheck.save(m("tg", "80"), m("tg", "80", "anquai", "1"), Arrays.asList("TK 1"), NONE).needed());
        assertEquals(1, SpendCheck.save(m("tg", "80"), m("tg", "90"), Arrays.asList("TK 1"), NONE).outside.size());
    }

    @Test
    public void migratingOldGroupsNeverTurnsASpendingKeyOn() {
        Map<String, String> old = m("anquai", "1", "view1", "1", "bossnotice", "1", "gb", "3");
        assertTrue(SpendCheck.turnedOn(old, ManagerStore.migrate(old)).isEmpty());
    }
}
