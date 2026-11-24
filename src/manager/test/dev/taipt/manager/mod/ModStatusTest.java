package dev.taipt.manager.mod;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class ModStatusTest {
    private static Map<String, String> map(String... kv) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i < kv.length; i += 2) m.put(kv[i], kv[i + 1]);
        return m;
    }

    @Test
    public void allMatching() {
        Set<String> matched = new HashSet<>();
        ModStatus s = ModStatus.compute(map("dbq", "1", "tg", "60"), map("dbq", "1", "tg", "60"), "dbq=ok;tg=ok",
            new HashMap<>(), matched);
        assertEquals(ModStatus.State.OK, s.state);
        assertEquals(2, matched.size());
    }

    @Test
    public void missingItemIsNeedNotChanged() {
        ModStatus s = ModStatus.compute(map("petx2", "1"), map("petx2", "0"), "petx2=need:item 1628", new HashMap<>(),
            new HashSet<>());
        assertEquals(ModStatus.State.NEED, s.state);
        assertEquals(1, s.details.size());
        assertTrue(s.details.get(0).contains("item 1628"));
    }

    @Test
    public void buffSchedulerNeedShows() {
        ModStatus s = ModStatus.compute(map("itemusems", "379:300000"), map("itemusems", "379:300000"), "itemusems=ok",
            map("379", "need:item 379"), new HashSet<>());
        assertEquals(ModStatus.State.NEED, s.state);
        assertTrue(s.details.get(0).contains("item 379"));
    }

    @Test
    public void changedInGame() {
        Set<String> matched = new HashSet<>();
        ModStatus.compute(map("anquai", "1"), map("anquai", "1"), "anquai=ok", new HashMap<>(), matched);
        ModStatus s = ModStatus.compute(map("anquai", "1"), map("anquai", "0"), "anquai=ok", new HashMap<>(), matched);
        assertEquals(ModStatus.State.CHANGED, s.state);
    }

    @Test
    public void selfOffFeatureThatNeverMatchedIsAChange() {
        ModStatus s = ModStatus.compute(map("dbq", "1"), map("dbq", "0"), "dbq=ok", new HashMap<>(), new HashSet<>());
        assertEquals(ModStatus.State.CHANGED, s.state);
    }

    @Test
    public void aListWrittenWithSpacesIsTheSameValue() {
        ModStatus s = ModStatus.compute(map("dropids", "225,226,702"), map("dropids", "225, 226, 702"), "dropids=ok",
            new HashMap<>(), new HashSet<>());
        assertEquals(ModStatus.State.OK, s.state);
        assertTrue(ModStatus.same("1", "1"));
        assertFalse(ModStatus.same("225, 226", "225,227"));
    }
}
