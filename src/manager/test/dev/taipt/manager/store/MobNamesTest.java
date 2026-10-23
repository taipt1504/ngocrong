package dev.taipt.manager.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.nio.file.Path;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class MobNamesTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    @Test
    public void learnsMobKindsByMapAndKeepsThemAcrossRuns() throws Exception {
        Path dir = tmp.getRoot().toPath();
        MobNames.init(dir);
        MobNames.learn("94|60=Xên con cấp 3;61=Xên con cấp  4");
        MobNames.learn("not a list");
        assertEquals("Xên con cấp 3 (60)", MobNames.describe("60"));
        assertEquals("mọi quái", MobNames.describe(""));

        MobNames.init(dir); // a new manager run reads mobs.properties
        assertTrue(MobNames.byMap().containsKey(94));
        assertEquals(2, MobNames.byMap().get(94).size());
        assertEquals("Xên con cấp 3 (60), 99", MobNames.describe("60,99"));
    }
}
