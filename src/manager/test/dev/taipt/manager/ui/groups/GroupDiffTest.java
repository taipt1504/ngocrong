package dev.taipt.manager.ui.groups;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

/** The change list before a save (docs/design/control-manager.md 3.2 column 4). */
public class GroupDiffTest {
    private static Map<String, String> m(String... kv) {
        Map<String, String> out = new HashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) out.put(kv[i], kv[i + 1]);
        return out;
    }

    private static Set<String> s(String... v) {
        return new LinkedHashSet<>(Arrays.asList(v));
    }

    @Test
    public void listsEachChangedKeyInPlayerWords() {
        GroupDiff d = GroupDiff.of(m("farm", "0", "farmhpmax", "0", "anquai", "1"),
            m("farm", "1", "farmhpmax", "5000", "tg", "40"), s(), s());
        assertEquals(4, d.size());
        GroupDiff.Change farm = d.changes.get(indexOf(d, "farm"));
        assertEquals("tắt", farm.fromText);
        assertEquals("bật", farm.toText);
        assertEquals("Tàn sát", farm.card);
        GroupDiff.Change hp = d.changes.get(indexOf(d, "farmhpmax"));
        assertEquals("5 000", hp.toText);
        GroupDiff.Change gone = d.changes.get(indexOf(d, "anquai"));
        assertNull(gone.to);
        assertEquals("không quản lý", gone.toText);
        GroupDiff.Change added = d.changes.get(indexOf(d, "tg"));
        assertNull(added.from);
    }

    @Test
    public void flagsSpendingTurnedOnAndValuesOutOfRange() {
        GroupDiff d = GroupDiff.of(m("drop", "0"), m("drop", "1", "tg", "500"), s(), s());
        assertFalse("no feature spends with a question any more (MODS.md 0.7)", d.changes.get(indexOf(d, "drop")).spendsOn);
        assertEquals(1, d.errors());
        GroupDiff same = GroupDiff.of(m("drop", "1"), m("drop", "1"), s(), s());
        assertTrue(same.isEmpty());
    }

    @Test
    public void membersJoiningAndLeaving() {
        GroupDiff d = GroupDiff.of(m(), m(), s("a1", "a2"), s("a2", "a3"));
        assertEquals(Arrays.asList("a3"), d.joined);
        assertEquals(Arrays.asList("a1"), d.left);
        assertFalse(d.isEmpty());
    }

    private static int indexOf(GroupDiff d, String key) {
        for (int i = 0; i < d.changes.size(); i++) if (d.changes.get(i).key.equals(key)) return i;
        throw new AssertionError("no change for " + key);
    }
}
