package dev.taipt.manager.store;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.nio.file.Files;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class ServerListSeedTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private File list(File config, String slot, byte[] data, long at) throws Exception {
        File f = new File(new File(new File(config, slot), "suite-DragonBoy"), ModRms.SERVER_LIST);
        Files.createDirectories(f.getParentFile().toPath());
        Files.write(f.toPath(), data);
        f.setLastModified(at);
        return f;
    }

    @Test
    public void aSlotWithoutTheServerListGetsTheNewestOne() throws Exception {
        File config = tmp.getRoot();
        list(config, "slot_1", new byte[] {1}, 1000000L);
        list(config, "slot_2", new byte[] {2}, 2000000L);
        File fresh = new File(config, "slot_5");
        assertTrue(ModRms.seedServerList(config, fresh, "DragonBoy"));
        assertArrayEquals(new byte[] {2}, Files.readAllBytes(new File(new File(fresh, "suite-DragonBoy"), ModRms.SERVER_LIST).toPath()));
        assertFalse("has one now: kept", ModRms.seedServerList(config, fresh, "DragonBoy"));
    }

    @Test
    public void nothingToCopyFromLeavesTheSlotAsItIs() throws Exception {
        assertFalse(ModRms.seedServerList(tmp.getRoot(), new File(tmp.getRoot(), "slot_1"), "DragonBoy"));
    }
}
