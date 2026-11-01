package dev.taipt.manager.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.Test;

/** docs/design/control-manager.md 2.8: one writer thread, debounced drafts, latest write wins, flush at exit. */
public class StoreWriterTest {
    @Test
    public void editsInARowWriteOnceWithTheLatestValue() throws Exception {
        StoreWriter w = new StoreWriter("test-io");
        List<String> written = Collections.synchronizedList(new ArrayList<>());
        for (int i = 0; i < 20; i++) {
            String v = "v" + i;
            w.submit("draft", 300, () -> written.add(v), null);
        }
        assertEquals(1, w.waiting());
        Thread.sleep(700);
        assertEquals(Collections.singletonList("v19"), written);
    }

    @Test
    public void flushRunsWhatWaitsAtOnce() {
        StoreWriter w = new StoreWriter("test-io");
        List<String> written = Collections.synchronizedList(new ArrayList<>());
        w.submit("a", 60_000, () -> written.add("a"), null);
        w.submit("b", 60_000, () -> written.add("b"), null);
        assertTrue(w.flush(2000));
        assertEquals(2, written.size());
        assertEquals(0, w.waiting());
    }

    @Test
    public void aFailedWriteReachesItsHandler() throws Exception {
        StoreWriter w = new StoreWriter("test-io");
        List<String> errors = Collections.synchronizedList(new ArrayList<>());
        w.submit("x", 0, () -> {
            throw new java.io.IOException("disk full");
        }, e -> errors.add(e.getMessage()));
        assertTrue(w.flush(2000));
        Thread.sleep(50);
        assertEquals(Collections.singletonList("disk full"), errors);
    }
}
