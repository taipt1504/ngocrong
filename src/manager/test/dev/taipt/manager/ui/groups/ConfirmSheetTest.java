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

    /** Turning a feature on is the player's confirmation (MODS.md 0.7, 2026-11-06): no key asks "Tiêu ngọc" any more. */
    @Test
    public void noFeatureAsksToSpend() {
        for (ModCatalog.Feature f : ModCatalog.all()) assertFalse(f.key, f.tier == ModCatalog.Tier.SPENDS);
        Map<String, String> on = m("drop", "1", "chodau", "1", "hoisinh", "1");
        assertFalse(SpendCheck.save(m(), on, Arrays.asList("TK 1"), NONE).needed());
        assertFalse(SpendCheck.save(on, on, Arrays.asList("TK 1", "TK 2"), Arrays.asList("TK 2")).needed());
        assertFalse(SpendCheck.assign(on, Arrays.asList("TK 4")).needed());
        assertTrue(SpendCheck.turnedOn(m(), on).isEmpty());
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
