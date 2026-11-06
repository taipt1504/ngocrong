package dev.taipt.manager.store;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.jar.Manifest;

/**
 * Keeps the mod's saved settings with the account, not the slot (MODS.md 4.3, option b).
 *
 * The mod saves its settings in the slot's RMS (slot_N/suite-* /*.rs) and reads them once at start-up. When a slot
 * closes, the mod records are copied to the account's folder and removed from the slot; before a slot loads the game
 * for an account, that account's records are copied in. Only the mod records listed here are touched, never the
 * game's own data (vjNR*, vjx*, images), and only while the slot is empty.
 */
public final class ModRms {
    private static final Set<String> SYNCED = new HashSet<>(Arrays.asList(
        "vjHotKey", "vjreduceGraphic", "vjRemoveChar", "vjRemoveMob", "vjRemoveItem", "vjSuperEff", "vjBombQCKK",
        "vjFusion", "vjTDHS", "vjPaintBoss", "vjPaintChar", "vjInfoChar", "vjInfoPet", "vjInfoUp", "vjCheckInfo",
        "vjRangeTanSat", "vjDistanceAutoPick", "vjSpeedChar", "vjSpeedGame", "vjColorBG", "vjPowerPet",
        "vjDelayXmap", "vjDelayLogin", "vjItemConfig", "vjlistSkillsAuto"));
    /** Never carried between accounts: leftover store of the removed Firebase remote control, dead proxy/server forms, a background file path. */
    private static final Set<String> WIPED = new HashSet<>(Arrays.asList(
        "Setup_Controller", "Setup_Proxy", "List_Server", "BG_Image"));

    private ModRms() {
    }

    static boolean synced(String fileName) {
        if (!fileName.endsWith(".rs")) {
            return false;
        }
        String stem = fileName.substring(0, fileName.length() - 3);
        return !WIPED.contains(stem) && (SYNCED.contains(stem) || stem.startsWith("Setup_"));
    }

    static boolean wiped(String fileName) {
        return fileName.endsWith(".rs") && WIPED.contains(fileName.substring(0, fileName.length() - 3));
    }

    /** Slot closed: move the slot's mod records into the account's folder (replacing what was there). */
    public static void saveToAccount(File slotDir, Path accountDir) throws IOException {
        Files.createDirectories(accountDir);
        File[] old = accountDir.toFile().listFiles();
        if (old != null) {
            for (File f : old) {
                if (synced(f.getName())) {
                    Files.delete(f.toPath());
                }
            }
        }
        for (File suite : suites(slotDir)) {
            for (File f : files(suite)) {
                if (synced(f.getName())) {
                    Files.copy(f.toPath(), accountDir.resolve(f.getName()), StandardCopyOption.REPLACE_EXISTING);
                }
            }
        }
        clearSlot(slotDir);
    }

    /** Before loading the game for an account: clear the slot's mod records and copy the account's in. */
    public static void restoreToSlot(Path accountDir, File slotDir, String suiteName) throws IOException {
        clearSlot(slotDir);
        File[] mine = accountDir.toFile().listFiles();
        if (mine == null || mine.length == 0) {
            return;
        }
        File suite = new File(slotDir, "suite-" + suiteName);
        Files.createDirectories(suite.toPath());
        for (File f : mine) {
            if (synced(f.getName())) {
                Files.copy(f.toPath(), new File(suite, f.getName()).toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }

    static void clearSlot(File slotDir) throws IOException {
        for (File suite : suites(slotDir)) {
            for (File f : files(suite)) {
                if (synced(f.getName()) || wiped(f.getName())) {
                    Files.delete(f.toPath());
                }
            }
        }
    }

    /** The RMS suite folder name the emulator uses for a jar: MIDlet-Name, else the file name without ".jar". */
    /** The game's cached server list (names, addresses, ports), ServerListScreen.rmsServerList. */
    static final String SERVER_LIST = "vjNRlink3.rs";

    /**
     * A slot whose game has no cached server list gets the newest one of the other slots (same suite). Without it the
     * game falls back to the list built into the client (ServerListScreen.javaVN), whose Vũ trụ 15 address is stale
     * (210.211.109.199; the live one, 103.77.167.154, comes only from a connected server's EXTRA_LINK or
     * messageNotLogin), so a fresh slot never reached Vũ trụ 15 (user report 2026-11-06: tab 5 failed every login,
     * other tabs got in; after beta.11 wiped the cache, every tab failed). Returns whether one was copied.
     */
    public static boolean seedServerList(File configDir, File slotDir, String suiteName) throws IOException {
        File target = new File(new File(slotDir, "suite-" + suiteName), SERVER_LIST);
        if (target.isFile()) {
            return false;
        }
        File best = null;
        File[] slots = configDir.listFiles();
        if (slots != null) {
            for (File d : slots) {
                if (!d.isDirectory() || !d.getName().startsWith("slot_") || d.equals(slotDir)) continue;
                File f = new File(new File(d, "suite-" + suiteName), SERVER_LIST);
                if (f.isFile() && f.length() > 0 && (best == null || f.lastModified() > best.lastModified())) best = f;
            }
        }
        if (best == null) {
            return false;
        }
        Files.createDirectories(target.getParentFile().toPath());
        Files.copy(best.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        return true;
    }

    public static String suiteName(File jar) {
        try (JarFile j = new JarFile(jar)) {
            Manifest m = j.getManifest();
            String n = m != null ? m.getMainAttributes().getValue("MIDlet-Name") : null;
            if (n != null && !n.trim().isEmpty()) {
                return n;
            }
        } catch (IOException ignored) {
            // fall back to the file name, as the emulator does
        }
        return jar.getName().replace(".jar", "");
    }

    private static File[] suites(File slotDir) {
        File[] s = slotDir.listFiles(f -> f.isDirectory() && f.getName().startsWith("suite-"));
        return s != null ? s : new File[0];
    }

    private static File[] files(File dir) {
        File[] f = dir.listFiles(File::isFile);
        return f != null ? f : new File[0];
    }
}
