package dev.taipt.manager.mod;

import static org.junit.Assert.assertEquals;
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
        ModStatus s = ModStatus.compute(map("ttnl", "1", "tg", "60"), map("ttnl", "1", "tg", "60"), "ttnl=ok;tg=ok",
            new HashMap<>(), matched);
        assertEquals(ModStatus.State.OK, s.state);
        assertEquals(2, matched.size());
    }

    @Test
    public void missingItemIsNeedNotChanged() {
        ModStatus s = ModStatus.compute(map("cskb", "1"), map("cskb", "0"), "cskb=need:item 380", new HashMap<>(),
            new HashSet<>());
        assertEquals(ModStatus.State.NEED, s.state);
        assertEquals(1, s.details.size());
        assertTrue(s.details.get(0).contains("item 380"));
    }

    @Test
    public void buffSchedulerNeedShows() {
        ModStatus s = ModStatus.compute(map("amd.buf", "5", "amd", "1"), map("amd", "1"), "amd.buf=ok;amd=ok",
            map("amd", "need:item 379"), new HashSet<>());
        assertEquals(ModStatus.State.NEED, s.state);
        assertTrue(s.details.get(0).contains("item 379"));
    }

    @Test
    public void selfOffAfterMatchingIsNotAChange() {
        Set<String> matched = new HashSet<>();
        ModStatus.compute(map("cskb", "1"), map("cskb", "1"), "cskb=ok", new HashMap<>(), matched);
        ModStatus s = ModStatus.compute(map("cskb", "1"), map("cskb", "0"), "cskb=ok", new HashMap<>(), matched);
        assertEquals(ModStatus.State.SELF_OFF, s.state);
    }

    @Test
    public void changedInGame() {
        Set<String> matched = new HashSet<>();
        ModStatus.compute(map("xdh", "1"), map("xdh", "1"), "xdh=ok", new HashMap<>(), matched);
        ModStatus s = ModStatus.compute(map("xdh", "1"), map("xdh", "0"), "xdh=ok", new HashMap<>(), matched);
        assertEquals(ModStatus.State.CHANGED, s.state);
    }

    @Test
    public void selfOffFeatureThatNeverMatchedIsAChange() {
        ModStatus s = ModStatus.compute(map("ttnl", "1"), map("ttnl", "0"), "ttnl=ok", new HashMap<>(), new HashSet<>());
        assertEquals(ModStatus.State.CHANGED, s.state);
    }
}
