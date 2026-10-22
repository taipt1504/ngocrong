package dev.taipt.manager.store;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class ModRmsTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private static File put(File dir, String name, String content) throws Exception {
        dir.mkdirs();
        File f = new File(dir, name);
        Files.write(f.toPath(), content.getBytes("UTF-8"));
        return f;
    }

    @Test
    public void allowlist() {
        assertTrue(ModRms.synced("vjlistSkillsAuto.rs"));
        assertTrue(ModRms.synced("Setup_AutoPlay.rs"));
        assertTrue(ModRms.synced("vjSpeedChar.rs"));
        assertFalse(ModRms.synced("Setup_Controller.rs"));
        assertFalse(ModRms.synced("BG_Image.rs"));
        assertFalse(ModRms.synced("vjNR_skill.rs"));
        assertFalse(ModRms.synced("vjx114.rs"));
        assertFalse(ModRms.synced("vjacc.rs"));
        assertFalse(ModRms.synced("vjsvselect.rs"));
        assertTrue(ModRms.wiped("Setup_Controller.rs"));
    }

    @Test
    public void saveMovesOnlyModRecordsAndKeepsGameData() throws Exception {
        File slot = tmp.newFolder("slot_2");
        File suite = new File(slot, "suite-Game");
        put(suite, "Setup_AutoPlay.rs", "A");
        put(suite, "vjlistSkillsAuto.rs", "S");
        put(suite, "Setup_Controller.rs", "firebase");
        put(suite, "vjNR_skill.rs", "game");
        Path acc = tmp.getRoot().toPath().resolve("acc/rms");
        put(acc.toFile(), "Setup_Old.rs", "stale");

        ModRms.saveToAccount(slot, acc);

        assertTrue(Files.exists(acc.resolve("Setup_AutoPlay.rs")));
        assertTrue(Files.exists(acc.resolve("vjlistSkillsAuto.rs")));
        assertFalse(Files.exists(acc.resolve("Setup_Controller.rs")));
        assertFalse(Files.exists(acc.resolve("Setup_Old.rs")));
        assertFalse(new File(suite, "Setup_AutoPlay.rs").exists());
        assertFalse(new File(suite, "Setup_Controller.rs").exists());
        assertTrue(new File(suite, "vjNR_skill.rs").exists());
    }

    @Test
    public void restoreReplacesTheSlotsModRecordsWithTheAccounts() throws Exception {
        File slot = tmp.newFolder("slot_1");
        File suite = new File(slot, "suite-Game");
        put(suite, "Setup_AutoPlay.rs", "previous account");
        put(suite, "vjNR_map.rs", "game");
        Path acc = tmp.getRoot().toPath().resolve("acc/rms");
        put(acc.toFile(), "Setup_AutoPlay.rs", "mine");

        ModRms.restoreToSlot(acc, slot, "Game");

        assertArrayEquals("mine".getBytes("UTF-8"), Files.readAllBytes(new File(suite, "Setup_AutoPlay.rs").toPath()));
        assertTrue(new File(suite, "vjNR_map.rs").exists());
    }

    @Test
    public void restoreForANewAccountLeavesDefaults() throws Exception {
        File slot = tmp.newFolder("slot_3");
        File suite = new File(slot, "suite-Game");
        put(suite, "vjSpeedChar.rs", "8");
        ModRms.restoreToSlot(tmp.getRoot().toPath().resolve("none"), slot, "Game");
        assertFalse(new File(suite, "vjSpeedChar.rs").exists());
    }

    @Test
    public void restoreCreatesTheSuiteFolderOnAFreshSlot() throws Exception {
        File slot = tmp.newFolder("slot_4");
        Path acc = tmp.getRoot().toPath().resolve("acc/rms");
        put(acc.toFile(), "Setup_Xmap.rs", "x");
        ModRms.restoreToSlot(acc, slot, "Dragonboy250 v3.5");
        assertTrue(new File(slot, "suite-Dragonboy250 v3.5/Setup_Xmap.rs").exists());
    }
}
