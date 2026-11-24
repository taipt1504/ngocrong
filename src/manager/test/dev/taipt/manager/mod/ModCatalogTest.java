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
                 java.nio.file.Files.walk(java.nio.file.Paths.get("../dragonboy252/manager/nro/hook"))) {
            for (java.nio.file.Path f : (Iterable<java.nio.file.Path>) files.filter(x -> x.toString().endsWith(".java"))::iterator) {
                String src = new String(java.nio.file.Files.readAllBytes(f), "UTF-8");
                int at = src.indexOf("KEYS = {");
                if (at < 0) continue;
                java.util.regex.Matcher m = key.matcher(src.substring(at, src.indexOf("};", at)));
                while (m.find()) hook.add(m.group(1));
            }
        }
        assertEquals(hook, new java.util.TreeSet<>(ModCatalog.hookKeys()));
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
        v.put("dbq", "1");
        v.put("itemusems", "381:10000, 382:5000");
        v.put("kok", "1");
        v.put("speed", "4");
        v.put("autologin", "1"); // the manager's own: never sent
        assertEquals(Arrays.asList("speed", "4", "itemusems", "381:10000,382:5000", "dbq", "1", "kok", "1"),
            ModCatalog.applyArgs(v));
    }

    @Test
    public void unmanagedKeysAreNotSentAndInvalidValuesAreDropped() {
        Map<String, String> v = new LinkedHashMap<>();
        v.put("speed", "99");
        v.put("dbq", "yes");
        v.put("nope", "1");
        v.put("tg", "60");
        assertEquals(Arrays.asList("tg", "60"), ModCatalog.applyArgs(v));
    }

    @Test
    public void checksAndMechanics() {
        ModCatalog.Feature speed = ModCatalog.get("speed");
        assertNull(speed.check("4"));
        assertNull(speed.check("0")); // the server's speed
        assertNotNull(speed.check("9"));
        assertEquals("8", speed.def); // MOD DP 250 runs at 8
        assertFalse(speed.outsideMechanics("0"));
        assertFalse(speed.outsideMechanics("4"));
        assertTrue(speed.outsideMechanics("8"));
        assertTrue(ModCatalog.get("tg").outsideMechanics("80"));
    }

    @Test
    public void profilesRoundTripKeepingCatalogOrder() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("m");
        ManagerStore s = new ManagerStore(dir);
        Map<String, String> v = new LinkedHashMap<>();
        v.put("dbq", "1");
        v.put("itemusems", "379:300000");
        v.put("speed", "4");
        ModProfile a = new ModProfile(null, "Dò capsule", v);
        ModProfile b = new ModProfile(null, "Farm", new LinkedHashMap<>());
        s.saveProfiles(Arrays.asList(a, b));
        List<ModProfile> out = new ManagerStore(dir).loadProfiles();
        assertEquals(Arrays.asList(a, b), out);
        assertEquals(Arrays.asList("speed", "itemusems", "dbq"), new java.util.ArrayList<>(out.get(0).values.keySet()));
    }

    /**
     * The groups and cards of FEATURES.md 2.0 (X34): 14 groups; "Cho đệ ăn đậu khi đệ xin", "Tự bật cờ khi không bị
     * đánh" and "Đổi trạng thái đệ theo sức mạnh" merged into Đậu thần, Cờ khi bị đánh and Trạng thái đệ; TDLT split
     * from "Item cho đệ" into Auto item.
     */
    @Test
    public void groupsAndCardsAreTheRequestedOnes() {
        String[][] want = {
            {"Auto luyện tập", "Tàn sát", "Ngưỡng HP quái cần tấn công", "Tự đánh", "Tự động đổi khu khi hết quái",
                "Chỉ định quái để đánh", "Đánh siêu quái", "Đóng băng quái", "Tự hồi sinh bằng ngọc", "Go back", "Skill auto luyện tập"},
            {"Auto skill", "Đóng băng skill", "Skill được chọn"},
            {"Auto map", "Map đích", "Phương tiện", "Tốc chạy"},
            {"Auto boss", "Boss cần auto đánh", "Rà boss", "Đi săn boss được thông báo", "Skill săn boss"},
            {"Auto nhặt", "Item cần auto nhặt", "Item auto bỏ qua không nhặt", "Item auto bỏ trong hành trang",
            "Cất đồ vào rương khi đầy túi"},
            {"Auto đậu thần", "Đậu thần"},
            {"Cấu hình đồ hoạ", "Đồ hoạ", "Nền", "Mod Skin"},
            {"Cấu hình hiển thị", "Bảng thông tin", "Danh sách trong khu", "Thông báo boss"},
            {"Auto item", "Item dùng tự động", "Sử dụng nhanh, Bán nhanh", "TDLT (tự động luyện tập)"},
            {"Auto cộng chỉ số", "Auto cộng chỉ số"},
            {"Auto up đệ", "Đánh quái khi đệ gọi", "Chống mất kết nối", "Up đệ Kaioken", "Cờ khi bị đánh", "Item x2 TNSM đệ tử",
                "Tự tách hợp thể", "Tự hợp thể", "Tự buff Namếc", "Hợp thể theo HP, theo thời gian", "Trạng thái đệ"},
            {"Auto login", "Auto login", "Tự thoát game"},
            {"Auto chat", "Auto chat"},
            {"Lịch sử nhặt", "Ghi lịch sử nhặt"},
            {"Săn boss sự kiện", "Săn boss Halloween", "Boss cần săn"}};
        java.util.List<String> groups = new java.util.ArrayList<>();
        java.util.List<String> cards = new java.util.ArrayList<>();
        for (String[] g : want) {
            groups.add(g[0]);
            for (int i = 1; i < g.length; i++) cards.add(g[0] + " / " + g[i]);
        }
        assertEquals(groups, ModCatalog.CATEGORIES);
        java.util.List<String> got = new java.util.ArrayList<>();
        for (ModCatalog.Component c : ModCatalog.components()) got.add(c.category + " / " + c.title);
        assertEquals(cards, got);
    }

    /** Merged cards keep their keys (FEATURES.md 2.16): only the card holding a key changes, with the receiving main switch. */
    @Test
    public void mergedCardsHoldTheirKeysUnderTheReceivingSwitch() {
        Map<String, ModCatalog.Component> byKey = new java.util.HashMap<>();
        for (ModCatalog.Component c : ModCatalog.components()) {
            for (String k : c.keys) byKey.put(k, c);
        }
        assertEquals("eatbean", byKey.get("petbean").mainKey);
        assertEquals("flagoff", byKey.get("flagon").mainKey);
        assertEquals("flagoff", byKey.get("flagonms").mainKey);
        assertNull(byKey.get("petgoal").mainKey);
        assertEquals(byKey.get("petmode"), byKey.get("petgoalmode"));
        assertEquals("Auto item", byKey.get("tdlt").category);
        assertEquals("tdlt", byKey.get("tdlt").mainKey);
        assertEquals("petx2", byKey.get("petx2").mainKey);
        assertEquals(50, ModCatalog.components().size());
        for (ModCatalog.Feature f : ModCatalog.all()) {
            if (!f.managerOnly) assertEquals(f.key, byKey.get(f.key).category, f.section);
        }
    }

    @Test
    public void oldGroupValuesAreMigrated() {
        Map<String, String> v = new LinkedHashMap<>();
        v.put("td", "40");
        v.put("sz", "1");
        v.put("kts", "300");
        v.put("farm", "1");
        Map<String, String> out = ManagerStore.migrate(v);
        assertEquals("60", out.get("tg"));
        assertEquals("1", out.get("gb"));
        assertFalse(out.containsKey("td") || out.containsKey("sz") || out.containsKey("kts"));
        assertEquals("1", out.get("farm"));
        v.clear();
        v.put("ttnl", "1");
        v.put("ahsnm", "1");
        v.put("autoskill1", "17");
        out = ManagerStore.migrate(v);
        assertEquals("8,7", out.get("autoskill0"));
        assertEquals("17,8,7", out.get("autoskill1"));
        assertFalse(out.containsKey("ttnl") || out.containsKey("ahsnm"));
        v.clear();
        v.put("acn", "1");
        v.put("acn.buf", "10");
        v.put("amd", "1");
        v.put("abh", "0");
        v.put("itemlist", "385-2760");
        v.put("cskb", "1");
        out = ManagerStore.migrate(v);
        assertEquals("379:300000,381:10000,385:5000,380:0", out.get("itemusems"));
        assertFalse(out.containsKey("itemuse"));
        assertFalse(out.containsKey("acn") || out.containsKey("acn.buf") || out.containsKey("abh") || out.containsKey("cskb"));
        v.clear();
        v.put("atc", "1");
        v.put("atcmode", "1");
        v.put("atctext", "a | b");
        v.put("atcdelay", "40000");
        out = ManagerStore.migrate(v);
        assertEquals("world chat moves to the world channel", "1", out.get("atcw"));
        assertEquals("0", out.get("atc"));
        assertEquals("a | b", out.get("atcwtext"));
        assertEquals("40000", out.get("atcwdelay"));
        assertFalse(out.containsKey("atcmode"));
        v.clear();
        v.put("xdh", "1");
        out = ManagerStore.migrate(v);
        assertEquals("Xoá đồ hoạ is the lowest graphics level", "5", out.get("gfx"));
        assertFalse(out.containsKey("xdh"));
    }

    /**
     * Groups saved before "0 = tốc server" (FEATURES.md 2.16): a stored 1..8 was the player's choice and stays one;
     * a group without the key leaves the game on the server's speed (the key is not sent).
     */
    @Test
    public void storedSpeedStaysTheChoiceAndAMissingOneStaysUnmanaged() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("s");
        java.nio.file.Files.createDirectories(dir);
        java.nio.file.Files.write(dir.resolve("profiles.properties"), ("count=2\n"
            + "profile.0.id=g1\nprofile.0.name=Farm\nprofile.0.value.speed=4\nprofile.0.value.dbq=1\n"
            + "profile.1.id=g2\nprofile.1.name=Treo\nprofile.1.value.dbq=1\n").getBytes("UTF-8"));
        ManagerStore s = new ManagerStore(dir);
        List<ModProfile> in = s.loadProfiles();
        assertEquals("4", in.get(0).values.get("speed"));
        assertFalse(in.get(1).values.containsKey("speed"));
        s.saveProfiles(in);
        List<ModProfile> out = new ManagerStore(dir).loadProfiles();
        assertEquals(in, out);
        assertEquals(Arrays.asList("speed", "4", "dbq", "1"), ModCatalog.applyArgs(out.get(0).values));
        assertEquals(Arrays.asList("dbq", "1"), ModCatalog.applyArgs(out.get(1).values));
    }

    /**
     * A profiles file saved before P1.8 (FEATURES.md 2.16): Go back's 3 becomes 1, view1 + bossnotice become the enum,
     * the keys of merged cards keep their values, and the converted file is written back once.
     */
    @Test
    public void profilesSavedBeforeTheCardChangesAreConverted() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("p18");
        java.nio.file.Files.createDirectories(dir);
        java.nio.file.Files.write(dir.resolve("profiles.properties"), ("count=4\n"
            + "profile.0.id=g1\nprofile.0.name=Farm\nprofile.0.value.gb=3\nprofile.0.value.farmhop=1\n"
            + "profile.0.value.view1=1\nprofile.0.value.bossnotice=1\nprofile.0.value.petbean=1\n"
            + "profile.0.value.flagon=1\nprofile.0.value.flagonmin=15\nprofile.0.value.tdlt=1\nprofile.0.value.petx2=0\n"
            + "profile.0.value.petgoal=50\nprofile.0.value.petgoalmode=2\n"
            + "profile.1.id=g2\nprofile.1.name=Treo\nprofile.1.value.gb=2\nprofile.1.value.view1=1\n"
            + "profile.1.value.bossnotice=0\n"
            + "profile.2.id=g3\nprofile.2.name=Tat\nprofile.2.value.view1=0\nprofile.2.value.bossnotice=1\n"
            + "profile.3.id=g4\nprofile.3.name=Moi\nprofile.3.value.bossnotice=1\nprofile.3.value.dbq=1\n").getBytes("UTF-8"));
        List<ModProfile> in = new ManagerStore(dir).loadProfiles();
        Map<String, String> farm = in.get(0).values;
        assertEquals("1", farm.get("gb"));
        assertEquals("2", farm.get("view1"));
        assertFalse(farm.containsKey("bossnotice"));
        String[][] kept = {{"farmhop", "1"}, {"petbean", "1"}, {"flagon", "1"}, {"flagonms", "900000"}, {"tdlt", "1"},
            {"petx2", "0"}, {"petgoal", "50"}, {"petgoalmode", "2"}};
        for (String[] k : kept) assertEquals(k[0], k[1], farm.get(k[0]));
        assertEquals("2", in.get(1).values.get("gb"));
        assertEquals("1", in.get(1).values.get("view1"));
        assertEquals("0", in.get(2).values.get("view1"));
        assertFalse(in.get(3).values.containsKey("view1"));
        for (ModProfile m : in) assertFalse(m.name, m.values.containsKey("bossnotice"));
        String file = new String(java.nio.file.Files.readAllBytes(dir.resolve("profiles.properties")), "UTF-8");
        assertFalse(file.contains("bossnotice"));
        assertFalse(file.contains("gb=3"));
        assertEquals(in, new ManagerStore(dir).loadProfiles());
        List<String> args = ModCatalog.applyArgs(farm);
        assertEquals("1", args.get(args.indexOf("gb") + 1));
        assertEquals("2", args.get(args.indexOf("view1") + 1));
        assertNotNull(ModCatalog.get("gb").check("3"));
    }

    @Test
    public void aSavedDraftIsConvertedToo() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("d");
        ManagerStore s = new ManagerStore(dir);
        Map<String, String> v = new LinkedHashMap<>();
        v.put("gb", "3");
        v.put("view1", "1");
        v.put("bossnotice", "1");
        s.saveDraft(new ManagerStore.Draft("g1", v, Arrays.asList("a1")));
        ManagerStore.Draft d = new ManagerStore(dir).loadDraft();
        assertEquals("1", d.values.get("gb"));
        assertEquals("2", d.values.get("view1"));
        assertFalse(d.values.containsKey("bossnotice"));
    }

    /** Thông báo boss: one enum on view1 (FEATURES.md 2.8, X20), the old bossnotice folded in (2.16). */
    @Test
    public void bossNoticeIsOneEnumOnView1() {
        ModCatalog.Feature view1 = ModCatalog.get("view1");
        assertEquals(ModCatalog.Type.ENUM, view1.type);
        assertEquals("0", view1.def);
        assertNull(view1.check("2"));
        assertNotNull(view1.check("3"));
        assertNull(ModCatalog.get("bossnotice"));
        String[][] cases = {{"1", "1", "2"}, {"1", "0", "1"}, {"0", "1", "0"}, {"0", "0", "0"}, {null, "1", null}};
        for (String[] c : cases) {
            Map<String, String> v = new LinkedHashMap<>();
            if (c[0] != null) v.put("view1", c[0]);
            v.put("bossnotice", c[1]);
            Map<String, String> out = ManagerStore.migrate(v);
            assertEquals(java.util.Arrays.toString(c), c[2], out.get("view1"));
            assertFalse(out.containsKey("bossnotice"));
        }
    }

    @Test
    public void autoChatGapsUnderTheFloorAreRaisedToIt() {
        Map<String, String> v = new LinkedHashMap<>();
        v.put("atcdelay", "1000");
        assertEquals("5000", ManagerStore.migrate(v).get("atcdelay"));
        v.put("atcmode", "1");
        v.put("atcdelay", "6000");
        assertEquals("30000", ManagerStore.migrate(v).get("atcdelay"));
        v.put("atcdelay", "60000");
        assertEquals("60000", ManagerStore.migrate(v).get("atcdelay"));
        v.put("atcmode", "0");
        v.put("atcdelay", "6000");
        assertEquals("6000", ManagerStore.migrate(v).get("atcdelay"));
        assertNotNull(ModCatalog.get("atcdelay").check("4999"));
    }

    @Test
    public void theOldCapsuleSettingMovesIntoTheGroupsOnce() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("c");
        ManagerStore s = new ManagerStore(dir);
        s.saveProfiles(Arrays.asList(new ModProfile("g1", "A", new LinkedHashMap<>())));
        java.nio.file.Files.write(dir.resolve("settings.properties"), "capsuleMode=2\ncapsuleSaveHops=3\n".getBytes("UTF-8"));
        assertEquals("1", s.loadProfiles().get(0).values.get("mapcs193"));
        assertFalse(new String(java.nio.file.Files.readAllBytes(dir.resolve("settings.properties")), "UTF-8").contains("capsule"));
        assertEquals("1", new ManagerStore(dir).loadProfiles().get(0).values.get("mapcs193"));
    }

    @Test
    public void accountProfileIdRoundTrips() throws Exception {
        Path dir = tmp.getRoot().toPath().resolve("m");
        ManagerStore s = new ManagerStore(dir);
        Account a = new Account(null, "A", "u", "p", "Vũ trụ 4", 0, "", "").withProfile("g1");
        s.saveAccounts(Arrays.asList(a));
        assertEquals("g1", new ManagerStore(dir).loadAccounts().get(0).profileId);
    }

    /** docs/design/control-manager.md 2.4: the manager's stop keys are the hook's StopSwitch.KEYS, in the catalog. */
    @Test
    public void stopKeysMatchTheHooksStopSwitch() throws Exception {
        String src = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(
            "../dragonboy252/manager/nro/hook/control/StopSwitch.java")), "UTF-8");
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("KEYS = \\{([^}]*)\\}").matcher(src);
        assertTrue(m.find());
        java.util.List<String> hook = new java.util.ArrayList<>();
        java.util.regex.Matcher k = java.util.regex.Pattern.compile("\"([a-z0-9]+)\"").matcher(m.group(1));
        while (k.find()) hook.add(k.group(1));
        assertEquals(hook, ModCatalog.STOP_KEYS);
        for (String key : ModCatalog.STOP_KEYS) {
            assertTrue(key + " in the catalog", ModCatalog.get(key) != null && !ModCatalog.get(key).managerOnly);
        }
    }

    /** Every time setting is in ms (2026-11-05): Auto item's buffers (seconds) and the flag's wait (minutes) move over. */
    @Test
    public void timeSettingsMoveToMilliseconds() {
        Map<String, String> v = new LinkedHashMap<>();
        v.put("itemuse", "379:300, 381:10, 380");
        v.put("flagonmin", "15");
        Map<String, String> out = ManagerStore.migrate(v);
        assertEquals("379:300000,381:10000,380:5000", out.get("itemusems"));
        assertEquals("900000", out.get("flagonms"));
        assertFalse(out.containsKey("itemuse") || out.containsKey("flagonmin"));
        v.clear();
        v.put("itemusems", "381:2500");
        v.put("itemuse", "381:10");
        assertEquals("a saved ms value wins", "381:2500", ManagerStore.migrate(v).get("itemusems"));
        assertEquals("6200", ModCatalog.get("farmhopdead").def);
        assertNull(ModCatalog.get("farmhopevery").check("1800000"));
    }
}
