package dev.taipt.manager.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Arrays;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import dev.taipt.manager.Settings;
import dev.taipt.manager.account.Account;

public class ManagerStoreTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private Path dir() {
        return tmp.getRoot().toPath().resolve("manager");
    }

    @Test
    public void emptyStoreHasNoAccountsAndDefaultSettings() throws Exception {
        ManagerStore s = new ManagerStore(dir());
        assertTrue(s.loadAccounts().isEmpty());
        Settings d = s.loadSettings();
        assertEquals(10000, d.loginGapMs);
        assertTrue(d.stopOnError);
        assertEquals(2, d.ipWarnLimit);
    }

    @Test
    public void accountsRoundTripInOrderWithUnicodeAndSpecialCharacters() throws Exception {
        ManagerStore s = new ManagerStore(dir());
        List<Account> in = Arrays.asList(
            new Account(null, "Acc chính", "user_one", "p=a:s s#\\!", "Vũ trụ 4", 1, "", "đệ tử"),
            new Account(null, "", "user_two", "x", "Võ đài liên vũ trụ", 0, "px1", null));
        s.saveAccounts(in);

        List<Account> out = new ManagerStore(dir()).loadAccounts();
        assertEquals(in, out);
        assertEquals("user_two", out.get(1).label); // empty label falls back to the username
    }

    @Test
    public void settingsRoundTrip() throws Exception {
        ManagerStore s = new ManagerStore(dir());
        s.saveSettings(new Settings("/x/game.jar", 15000, false, 3));
        Settings out = new ManagerStore(dir()).loadSettings();
        assertEquals("/x/game.jar", out.gameJar);
        assertEquals(15000, out.loginGapMs);
        assertFalse(out.stopOnError);
        assertEquals(3, out.ipWarnLimit);
        assertFalse(out.statsOn); // Ghi thống kê chơi: off unless turned on
        assertEquals(30, out.statsDays);
        s.saveSettings(new Settings("", 15, false, 3, 1500, 3000, 2, 10, true, 90));
        Settings on = new ManagerStore(dir()).loadSettings();
        assertTrue(on.statsOn);
        assertEquals(90, on.statsDays);
    }

    @Test
    public void filesArePrivateAndNoTempFileIsLeft() throws Exception {
        ManagerStore s = new ManagerStore(dir());
        s.saveAccounts(Arrays.asList(new Account(null, "a", "u", "p", "Vũ trụ 1", 0, "", "")));
        s.saveAccounts(Arrays.asList(new Account(null, "b", "u2", "p2", "Vũ trụ 1", 0, "", "")));
        assertEquals("rwx------", PosixFilePermissions.toString(Files.getPosixFilePermissions(dir())));
        assertEquals("rw-------",
            PosixFilePermissions.toString(Files.getPosixFilePermissions(dir().resolve("accounts.properties"))));
        assertFalse(Files.exists(dir().resolve("accounts.properties.tmp")));
        assertEquals(1, s.loadAccounts().size());
    }

    @Test
    public void existingDirectoryIsTightenedTo0700() throws Exception {
        Files.createDirectories(dir());
        Files.setPosixFilePermissions(dir(), PosixFilePermissions.fromString("rwxr-xr-x"));
        new ManagerStore(dir()).saveSettings(Settings.DEFAULT);
        assertEquals("rwx------", PosixFilePermissions.toString(Files.getPosixFilePermissions(dir())));
    }

    @org.junit.Test
    public void groupHistoryKeepsTheLastTenSavedVersionsNewestFirst() throws Exception {
        java.nio.file.Path dir = java.nio.file.Files.createTempDirectory("nro-history");
        try {
            ManagerStore store = new ManagerStore(dir);
            for (int i = 0; i < 12; i++) {
                store.addVersion("g1", java.util.Collections.singletonMap("tg", String.valueOf(40 + i)), 1000L + i);
            }
            store.addVersion("g1", java.util.Collections.singletonMap("tg", "51"), 9999L); // same as the newest: kept once
            store.addVersion("g2", java.util.Collections.singletonMap("anquai", "1"), 5L);
            java.util.List<ManagerStore.Version> v = store.loadVersions("g1");
            org.junit.Assert.assertEquals(ManagerStore.HISTORY, v.size());
            org.junit.Assert.assertEquals("51", v.get(0).values.get("tg"));
            org.junit.Assert.assertEquals(1011L, v.get(0).at);
            org.junit.Assert.assertEquals("42", v.get(9).values.get("tg"));
            org.junit.Assert.assertEquals(1, store.loadVersions("g2").size());
            org.junit.Assert.assertTrue(store.loadVersions("none").isEmpty());
        } finally {
            try (java.util.stream.Stream<java.nio.file.Path> w = java.nio.file.Files.walk(dir)) {
                w.sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
            }
        }
    }

    /** settings.properties saved before the ms units: loginGapSec (seconds) is read as ms. */
    @Test
    public void anOldLoginGapInSecondsIsReadAsMs() throws Exception {
        Path d = dir();
        java.nio.file.Files.createDirectories(d);
        java.nio.file.Files.write(d.resolve("settings.properties"), "loginGapSec=12\n".getBytes("UTF-8"));
        assertEquals(12000, new ManagerStore(d).loadSettings().loginGapMs);
    }

    /** beta 13: an older settings file dials at least every 5 000 ms and at most 2 slots at once. */
    @Test
    public void anOldFileDialsSlowerAndFewer() throws Exception {
        Path d = dir();
        java.nio.file.Files.createDirectories(d);
        java.nio.file.Files.write(d.resolve("settings.properties"), "dialMs=1500\nmaxDialing=5\n".getBytes("UTF-8"));
        Settings s = new ManagerStore(d).loadSettings();
        assertEquals(5000, s.dialMs);
        assertEquals(2, s.maxDialing);
        new ManagerStore(d).saveSettings(new Settings("", 10000, true, 2, 2000, 3000, 4, 10));
        Settings again = new ManagerStore(d).loadSettings();
        assertEquals("saved by this version: as set", 2000, again.dialMs);
        assertEquals(4, again.maxDialing);
    }
}
