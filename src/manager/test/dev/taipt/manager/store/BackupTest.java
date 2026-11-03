package dev.taipt.manager.store;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.microemu.app.util.ProxyInfo;

import dev.taipt.manager.Settings;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModProfile;

public class BackupTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private static final byte[] RMS = {0, 1, 2, (byte) 0xff, 10, 13};

    private Path seed(String name) throws Exception {
        Path dir = tmp.getRoot().toPath().resolve(name);
        ManagerStore s = new ManagerStore(dir);
        Map<String, String> v = new LinkedHashMap<>();
        v.put("farmskill0", "Đấm \"Dragon\", 1\\2");
        v.put("tg", "40");
        ModProfile g = new ModProfile("g1", "Up đệ", v);
        s.saveProfiles(Collections.singletonList(g));
        s.saveAccounts(Arrays.asList(
            new Account("a1", "Acc chính", "user1", "p=a:s s#!", "Vũ trụ 4", 1, "px1", "đệ\ntử", "g1"),
            new Account("a2", "", "user2", "x", "Vũ trụ 15", 0, "", "", "")));
        s.saveSettings(new Settings("/no/such/game.jar", 15, false, 3, 2000, 4000, 1, 12));
        s.writeFile("accounts/a1/rms/Setup_Char.rs", RMS);
        s.writeFile("maps.properties", "maps=1|x".getBytes(StandardCharsets.UTF_8));
        return dir;
    }

    private static List<ProxyInfo> proxies(String password) {
        ProxyInfo p = new ProxyInfo();
        p.setId("px1");
        p.setName("Proxy 1");
        p.setType(ProxyInfo.Type.SOCKS5);
        p.setHost("10.0.0.1");
        p.setPort(1080);
        p.setUsername("u");
        p.setPassword(password);
        p.setEnabled(true);
        return Collections.singletonList(p);
    }

    @Test
    public void exportThenRestoreGivesTheSameConfigOnAnotherMachine() throws Exception {
        Path from = seed("from");
        String json = Backup.export(new ManagerStore(from), from, proxies("secret"), true);

        Path to = tmp.getRoot().toPath().resolve("to");
        ManagerStore target = new ManagerStore(to);
        Backup.Contents c = Backup.parse(json);
        assertNull(Backup.restore(c, target, to, Collections.<ProxyInfo>emptyList())); // nothing there to back up

        ManagerStore src = new ManagerStore(from);
        assertEquals(src.loadAccounts(), target.loadAccounts());
        assertEquals(src.loadProfiles(), target.loadProfiles());
        Settings s = target.loadSettings();
        assertEquals(2000, s.dialMs);
        assertEquals("", s.gameJar); // the backup's jar does not exist here: keep this machine's
        assertArrayEquals(RMS, Files.readAllBytes(to.resolve("accounts/a1/rms/Setup_Char.rs")));
        assertEquals("maps=1|x", new String(Files.readAllBytes(to.resolve("maps.properties")), StandardCharsets.UTF_8));
        assertEquals("secret", c.proxies.get(0).getPassword());
        assertEquals(ProxyInfo.Type.SOCKS5, c.proxies.get(0).getType());
    }

    @Test
    public void withoutPasswordsRestoreKeepsTheCurrentOnes() throws Exception {
        Path dir = seed("m");
        ManagerStore s = new ManagerStore(dir);
        String json = Backup.export(s, dir, proxies("secret"), false);
        assertFalse(json.contains("p=a:s s#!"));
        assertFalse(json.contains("secret"));

        Backup.Contents c = Backup.parse(json);
        Path saved = Backup.restore(c, s, dir, proxies("secret"));
        assertEquals("p=a:s s#!", s.loadAccounts().get(0).password);
        assertEquals("secret", c.proxies.get(0).getPassword());
        assertTrue(Files.isRegularFile(saved.resolve("accounts.properties")));
        assertTrue(Files.isRegularFile(saved.resolve("accounts/a1/rms/Setup_Char.rs")));
    }

    @Test
    public void restoreDropsAccountFilesNotInTheBackupAndTheDraft() throws Exception {
        Path dir = seed("m");
        ManagerStore s = new ManagerStore(dir);
        String json = Backup.export(s, dir, Collections.<ProxyInfo>emptyList(), true);
        s.writeFile("accounts/old/rms/Setup_X.rs", RMS);
        s.saveDraft(new ManagerStore.Draft("g1", new LinkedHashMap<String, String>(), Collections.<String>emptyList()));
        Backup.restore(Backup.parse(json), s, dir, Collections.<ProxyInfo>emptyList());
        assertFalse(Files.exists(dir.resolve("accounts/old")));
        assertNull(s.loadDraft());
        assertFalse(json.contains("backup/"));
    }

    @Test
    public void playStatisticsStayOnThisMachineAcrossExportAndImport() throws Exception {
        Path dir = seed("st");
        ManagerStore s = new ManagerStore(dir);
        s.writeFile("accounts/a1/stats/min-2026-11-01.tsv", "# nro-stats min v1\n".getBytes(StandardCharsets.UTF_8));
        String json = Backup.export(s, dir, Collections.<ProxyInfo>emptyList(), true);
        assertFalse(json.contains("stats/"));
        assertTrue(json.contains("accounts/a1/rms/"));
        s.writeFile("accounts/old/stats/min-2026-10-01.tsv", "x\n".getBytes(StandardCharsets.UTF_8));
        s.writeFile("accounts/old/rms/Setup_X.rs", RMS);
        Backup.restore(Backup.parse(json), s, dir, Collections.<ProxyInfo>emptyList());
        assertTrue(Files.exists(dir.resolve("accounts/a1/stats/min-2026-11-01.tsv")));
        assertTrue(Files.exists(dir.resolve("accounts/old/stats/min-2026-10-01.tsv")));
        assertFalse(Files.exists(dir.resolve("accounts/old/rms")));
        assertTrue(Files.exists(dir.resolve("accounts/a1/rms/Setup_Char.rs")));
    }

    @Test
    public void rejectsOtherFilesAndUnsafePaths() {
        for (String bad : new String[] {"{}", "[1]", "{\"format\":\"x\"}", "not json"}) {
            try {
                Backup.parse(bad);
                fail(bad);
            } catch (IllegalArgumentException expected) {
            }
        }
        for (String p : new String[] {"../x", "/etc/x", "a/../../x", "a\\b", "C:x", "accounts.properties",
            "backup/x", "a//b", ""}) {
            assertFalse(p, Backup.safePath(p));
        }
        assertTrue(Backup.safePath("accounts/a1/rms/Setup_Char.rs"));
        try {
            Backup.parse("{\"format\":\"taiptdev-manager\",\"version\":1,\"files\":{\"../evil\":\"AA==\"}}");
            fail();
        } catch (IllegalArgumentException expected) {
        }
    }

    @Test
    public void jsonRoundTripsEscapesAndUnicode() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("s", "a\"b\\c\nd\te\u0001 Vũ trụ");
        m.put("n", 12L);
        m.put("d", 1.5);
        m.put("b", true);
        m.put("z", null);
        m.put("l", Arrays.asList(1L, "x", Collections.emptyMap()));
        assertEquals(m, Json.parse(Json.write(m)));
        assertEquals("é", Json.parse("\"\\u00e9\""));
    }

    @Test
    public void draftRoundTrip() throws Exception {
        ManagerStore s = new ManagerStore(tmp.getRoot().toPath().resolve("m"));
        assertNull(s.loadDraft());
        Map<String, String> v = new LinkedHashMap<>();
        v.put("tg", "40");
        s.saveDraft(new ManagerStore.Draft("g1", v, Arrays.asList("a1", "a2")));
        ManagerStore.Draft d = s.loadDraft();
        assertEquals("g1", d.profileId);
        assertEquals(v, d.values);
        assertEquals(Arrays.asList("a1", "a2"), d.memberIds);
        s.clearDraft();
        assertNull(s.loadDraft());
    }
}
