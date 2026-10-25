package dev.taipt.manager.mod;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.store.ManagerStore;

public class ModCatalogTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    /** The game side (every "KEYS = {...}" in the hook's domain classes) and the catalog must list the same keys. */
    @Test
    public void catalogMatchesTheHookKeys() throws Exception {
        java.util.Set<String> hook = new java.util.TreeSet<>();
        java.util.regex.Pattern key = java.util.regex.Pattern.compile("\"([a-z0-9]+)\"");
        try (java.util.stream.Stream<java.nio.file.Path> files =
                 java.nio.file.Files.walk(java.nio.file.Paths.get("../dragonboy250/manager/nro/hook"))) {
            for (java.nio.file.Path f : (Iterable<java.nio.file.Path>) files.filter(x -> x.toString().endsWith(".java"))::iterator) {
                String src = new String(java.nio.file.Files.readAllBytes(f), "UTF-8");
                int at = src.indexOf("KEYS = {");
                if (at < 0) continue;
                java.util.regex.Matcher m = key.matcher(src.substring(at, src.indexOf("};", at)));
                while (m.find()) hook.add(m.group(1));
            }
        }
        assertEquals(hook, new java.util.TreeSet<>(ModCatalog.keys()));
    }

    @Test
    public void everyKeyIsInExactlyOneComponent() {
        java.util.Map<String, Integer> seen = new java.util.HashMap<>();
        for (ModCatalog.Component c : ModCatalog.components()) {
            assertTrue(c.category, ModCatalog.CATEGORIES.contains(c.category));
            if (c.mainKey != null) assertTrue(c.id, c.keys.contains(c.mainKey));
            for (String k : c.keys) {
                assertNotNull(k, ModCatalog.get(k));
                seen.merge(k, 1, Integer::sum);
            }
        }
        for (String k : ModCatalog.keys()) {
            assertEquals(k, Integer.valueOf(1), seen.get(k));
        }
    }

    @Test
    public void enumValuesAreChecked() {
        assertNull(ModCatalog.get("petmode").check("2"));
        assertNotNull(ModCatalog.get("petmode").check("7"));
    }

    @Test
    public void applyArgsFollowCatalogOrderParametersFirstAndBufferBeforeItsBuff() {
        Map<String, String> v = new LinkedHashMap<>();
        v.put("ttnl", "1");
        v.put("acn", "1");
        v.put("acn.buf", "10");
        v.put("kok", "1");
        v.put("kts", "300");
        assertEquals(Arrays.asList("kts", "300", "ttnl", "1", "kok", "1", "acn.buf", "10", "acn", "1"),
            ModCatalog.applyArgs(v));
    }

    @Test
    public void unmanagedKeysAreNotSentAndInvalidValuesAreDropped() {
        Map<String, String> v = new LinkedHashMap<>();
        v.put("speed", "99");
        v.put("ttnl", "yes");
        v.put("nope", "1");
        v.put("x", "120");
        assertEquals(Arrays.asList("x", "120"), ModCatalog.applyArgs(v));
    }

    @Test
    public void timedBuffGetsDefaultBufferWhenMissing() {
        Map<String, String> v = new LinkedHashMap<>();
        v.put("acn", "1");
        assertEquals(Arrays.asList("acn.buf", "5", "acn", "1"), ModCatalog.applyArgs(v));
        v.clear();
        v.put("amd", "1"); // the detector keeps working about 5 min after its icon ends
        assertEquals(Arrays.asList("amd.buf", "300", "amd", "1"), ModCatalog.applyArgs(v));
    }

    @Test
    public void checksAndMechanics() {
        ModCatalog.Feature speed = ModCatalog.get("speed");
        assertNull(speed.check("4"));
        assertNotNull(speed.check("0"));
        assertFalse(speed.outsideMechanics("4"));
        assertTrue(speed.outsideMechanics("8"));
        assertTrue(ModCatalog.get("td").outsideMechanics("20"));
        assertEquals("acn", ModCatalog.get("acn.buf").key);
    }

    @Test
    public void profilesRoundTripKeepingCatalogOrder() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("m");
        ManagerStore s = new ManagerStore(dir);
        Map<String, String> v = new LinkedHashMap<>();
        v.put("ttnl", "1");
        v.put("amd", "1");
        v.put("amd.buf", "7");
        v.put("kts", "300");
        ModProfile a = new ModProfile(null, "Dò capsule", v);
        ModProfile b = new ModProfile(null, "Farm", new LinkedHashMap<>());
        s.saveProfiles(Arrays.asList(a, b));
        List<ModProfile> out = new ManagerStore(dir).loadProfiles();
        assertEquals(Arrays.asList(a, b), out);
        assertEquals(Arrays.asList("kts", "ttnl", "amd.buf", "amd"), new java.util.ArrayList<>(out.get(0).values.keySet()));
    }

    @Test
    public void accountProfileIdRoundTrips() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("m");
        ManagerStore s = new ManagerStore(dir);
        Account a = new Account(null, "A", "u", "p", "Vũ trụ 4", 0, "", "").withProfile("g1");
        s.saveAccounts(Arrays.asList(a));
        assertEquals("g1", new ManagerStore(dir).loadAccounts().get(0).profileId);
    }
}
