package dev.taipt.manager.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

/** An account's own values (changed in game) over its group: kept, merged after the group, dropped by "Reload". */
public class OverridesTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    @Test
    public void ownValuesWinOverTheGroupAndSurviveARestart() throws Exception {
        Path dir = tmp.getRoot().toPath();
        Overrides o = new Overrides(dir);
        o.put("a1", "anquai", "1");
        Map<String, String> group = new LinkedHashMap<>();
        group.put("anquai", "0");
        group.put("farm", "1");
        Map<String, String> m = Overrides.merge(group, new Overrides(dir).of("a1"));
        assertEquals("1", m.get("anquai"));
        assertEquals("1", m.get("farm"));
        o.clear("a1");
        assertTrue(new Overrides(dir).of("a1").isEmpty());
    }

    @Test
    public void newEditsBySequence() {
        int[] last = {0};
        List<String[]> e = Overrides.newEdits("1|anquai|1\n2|@reset|", last);
        assertEquals(2, e.size());
        assertEquals("@reset", e.get(1)[0]);
        assertEquals(0, Overrides.newEdits("1|anquai|1\n2|@reset|", last).size());
        assertEquals("a reload of the game starts again at 1", 1, Overrides.newEdits("1|farm|0", last).size());
    }
}
