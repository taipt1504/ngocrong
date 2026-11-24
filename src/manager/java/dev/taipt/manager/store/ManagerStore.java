package dev.taipt.manager.store;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.Settings;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.mod.ModProfile;

/**
 * Accounts and settings on disk, outside the repo (Config.getConfigPath()/manager).
 *
 * Passwords are stored in plain text (DESIGN.md section 6), the same as the game's own RMS, so the files are
 * created 0600 in a 0700 directory and replaced atomically through a temp file.
 */
public final class ManagerStore {
    private static final String ACCOUNTS = "accounts.properties";
    private static final String SETTINGS = "settings.properties";
    private static final String PROFILES = "profiles.properties";
    /** The mod group being edited and not saved yet (ModGroupsPanel), so a quit does not lose it. */
    static final String DRAFT = "draft.properties";
    /** The last HISTORY saved versions of each group (docs/design/control-manager.md 3.3, "Khôi phục bản trước"). */
    static final String GROUP_HISTORY = "group-history.properties";
    public static final int HISTORY = 10;

    /** One saved version of a group. Immutable. */
    public static final class Version {
        /** When it was saved (ms). */
        public final long at;
        public final Map<String, String> values;

        public Version(long at, Map<String, String> values) {
            this.at = at;
            this.values = Collections.unmodifiableMap(new LinkedHashMap<>(values));
        }
    }

    /** Unsaved edits of one mod group: its values and members. */
    public static final class Draft {
        public final String profileId;
        public final Map<String, String> values;
        public final List<String> memberIds;

        public Draft(String profileId, Map<String, String> values, List<String> memberIds) {
            this.profileId = profileId;
            this.values = values;
            this.memberIds = memberIds;
        }
    }

    private final Path dir;

    public ManagerStore(Path dir) {
        this.dir = dir;
    }

    public synchronized List<Account> loadAccounts() throws IOException {
        Properties p = read(ACCOUNTS);
        int n = Integer.parseInt(p.getProperty("count", "0"));
        List<Account> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String k = "account." + i + ".";
            list.add(new Account(p.getProperty(k + "id"), p.getProperty(k + "label"), p.getProperty(k + "username", ""),
                p.getProperty(k + "password", ""), p.getProperty(k + "server", ""),
                Integer.parseInt(p.getProperty(k + "slot", "0")), p.getProperty(k + "proxy"), p.getProperty(k + "note"),
                p.getProperty(k + "profile")));
        }
        return Collections.unmodifiableList(list);
    }

    public synchronized void saveAccounts(List<Account> accounts) throws IOException {
        Properties p = new Properties();
        p.setProperty("count", String.valueOf(accounts.size()));
        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);
            String k = "account." + i + ".";
            p.setProperty(k + "id", a.id);
            p.setProperty(k + "label", a.label);
            p.setProperty(k + "username", a.username);
            p.setProperty(k + "password", a.password);
            p.setProperty(k + "server", a.server);
            p.setProperty(k + "slot", String.valueOf(a.preferredSlot));
            p.setProperty(k + "proxy", a.proxyId);
            p.setProperty(k + "note", a.note);
            p.setProperty(k + "profile", a.profileId);
        }
        write(ACCOUNTS, p);
    }

    public synchronized List<ModProfile> loadProfiles() throws IOException {
        Properties p = read(PROFILES);
        int n = Integer.parseInt(p.getProperty("count", "0"));
        List<ModProfile> list = new ArrayList<>();
        boolean migrated = false;
        for (int i = 0; i < n; i++) {
            String k = "profile." + i + ".";
            Map<String, String> values = new LinkedHashMap<>();
            String prefix = k + "value.";
            for (String name : p.stringPropertyNames()) {
                if (name.startsWith(prefix)) {
                    values.put(name.substring(prefix.length()), p.getProperty(name));
                }
            }
            Map<String, String> now = migrate(values);
            ModProfile m = new ModProfile(p.getProperty(k + "id"), p.getProperty(k + "name"),
                sortByCatalog(new LinkedHashMap<>(now)));
            if (!now.equals(values)) {
                migrated = true;
                ManagerLog.info("Nhóm mod \"" + m.name + "\": chuyển cài đặt cũ (" + changes(values, now) + ").");
            }
            list.add(m);
        }
        if (migrated) {
            saveProfiles(list); // FEATURES.md 2.16: converted once, then written back
        }
        Properties settings = read(SETTINGS);
        String capsule = settings.getProperty("capsuleMode");
        if (capsule != null) {
            // the old manager-wide capsule choice (0 none, 1 special, 2 both) becomes each group's "Phương tiện" once
            List<ModProfile> moved = new ArrayList<>();
            for (ModProfile m : list) {
                Map<String, String> v = new LinkedHashMap<>(m.values);
                if ("0".equals(capsule.trim())) v.putIfAbsent("mapcs194", "0");
                if ("2".equals(capsule.trim())) v.putIfAbsent("mapcs193", "1");
                moved.add(new ModProfile(m.id, m.name, sortByCatalog(v)));
            }
            list = moved;
            saveProfiles(list);
            settings.remove("capsuleMode");
            settings.remove("capsuleSaveHops");
            write(SETTINGS, settings);
        }
        return Collections.unmodifiableList(list);
    }

    public synchronized void saveProfiles(List<ModProfile> profiles) throws IOException {
        Properties p = new Properties();
        p.setProperty("count", String.valueOf(profiles.size()));
        for (int i = 0; i < profiles.size(); i++) {
            ModProfile m = profiles.get(i);
            String k = "profile." + i + ".";
            p.setProperty(k + "id", m.id);
            p.setProperty(k + "name", m.name);
            for (Map.Entry<String, String> e : m.values.entrySet()) {
                p.setProperty(k + "value." + e.getKey(), e.getValue());
            }
        }
        write(PROFILES, p);
    }

    /** Keys of the features removed when the mod groups were rebuilt (enhance-plan.md 1). */
    private static final String[] REMOVED = {"sz", "checklag", "ahs", "ahsmax", "sell", "sellids", "sellfree", "sellmax",
        "tdltbuy", "tdltmin", "tdltrefill", "tdltmax", "gsm", "gsmname", "onoff", "offat", "onat", "farmrest", "kts", "nb",
        "keep", "keepnames", "switch", "xmapdelay", "kokmode", "koktarget", "kokmove", "kokmobs", "pickmode", "pickmove",
        "x", "sb", "bosszone", "bosshp", "bossmode", "fb", "petcallhit", "kvt", "dropfree", "dropmax", "td", "ttnlmode",
        "ttnlpct", "ahsnmmode", "ahsnmpct", "ttnl", "ahsnm", "petgoalm", "porata", "cflag", "donatereserve", "donatemax", "beanmax", "atcmode", "xdh"};

    /**
     * Values saved before the mod groups were rebuilt (docs/control-manager/enhance-plan.md 1): "Độ dài khung hình"
     * is the same game value as "Tốc game" (tg = 100 - td); "về khu cũ sau khi mất kết nối" is now part of Go back.
     * Removed features are dropped (a key unknown for another reason, from a newer catalog, is kept).
     */
    public static Map<String, String> migrate(Map<String, String> values) {
        Map<String, String> v = new LinkedHashMap<>(values);
        for (String k : REMOVED) {
            if (!k.equals("td") && !k.equals("sz") && !k.equals("ttnl") && !k.equals("ahsnm")
                && !k.equals("atcmode") && !k.equals("xdh")) {
                v.remove(k);
                v.remove(k + ".buf");
            }
        }
        String td = v.remove("td");
        if (td != null && !v.containsKey("tg")) {
            try {
                v.put("tg", String.valueOf(100 - Math.max(0, Math.min(100, Integer.parseInt(td.trim())))));
            } catch (NumberFormatException ignored) {
                // an unreadable value is dropped like any removed key
            }
        }
        if ("1".equals(v.remove("sz")) && !v.containsKey("gb")) {
            v.put("gb", "1");
        }
        // the old buff switches, "id-icon" list, capsule and grape switches are entries of Auto item's list now
        StringBuilder use = new StringBuilder(v.getOrDefault("itemuse", ""));
        String[][] buffs = {{"amd", "379"}, {"acn", "381"}, {"abh", "382"}, {"abk", "383"}, {"agx", "384"}, {"aad", "385"},
            {"akt", "764"}};
        for (String[] b : buffs) {
            String on = v.remove(b[0]);
            String buf = v.remove(b[0] + ".buf");
            if ("1".equals(on)) {
                use.append(use.length() > 0 ? "," : "").append(b[1]).append(':')
                    .append(buf != null ? buf.trim() : b[0].equals("amd") ? "300" : "5");
            }
        }
        for (String pair : v.getOrDefault("itemlist", "").split(",")) {
            int dash = pair.indexOf('-');
            String id = (dash < 0 ? pair : pair.substring(0, dash)).trim();
            if (id.matches("\\d+")) use.append(use.length() > 0 ? "," : "").append(id).append(":5");
        }
        v.remove("itemlist");
        if ("1".equals(v.remove("cskb"))) use.append(use.length() > 0 ? "," : "").append("380:0");
        if ("1".equals(v.remove("anho"))) use.append(use.length() > 0 ? "," : "").append("211:0,212:0");
        if (use.length() > 0) v.put("itemuse", use.toString());
        // Go back's "map only" (3) is gone: the mod sees Tự đổi khu, Rà boss, Săn boss sự kiện itself (FEATURES.md 2.16)
        if ("3".equals(v.get("gb"))) {
            v.put("gb", "1");
        }
        // Thông báo boss is one enum on view1 (FEATURES.md 2.16): 1 + "only listed" (bossnotice) becomes 2
        String onlyListed = v.remove("bossnotice");
        if ("1".equals(onlyListed) && "1".equals(v.get("view1"))) {
            v.put("view1", "2");
        }
        // Auto chat's lowest gap (FEATURES.md 2.16, E25): 5 s for map chat, 30 s for the world channel
        String delay = v.get("atcdelay");
        if (delay != null) {
            int floor = "1".equals(v.get("atcmode")) ? 30000 : 5000;
            try {
                if (Integer.parseInt(delay.trim()) < floor) v.put("atcdelay", String.valueOf(floor));
            } catch (NumberFormatException ignored) {
                // an unreadable value is dropped when applied, like any invalid value
            }
        }
        // the mod's TTNL and Namek heal are skills of "Skill được chọn" now (skills a planet does not have are skipped)
        boolean ttnl = "1".equals(v.remove("ttnl"));
        boolean heal = "1".equals(v.remove("ahsnm"));
        if (ttnl || heal) {
            for (int i = 0; i < 3; i++) {
                String old = v.getOrDefault("autoskill" + i, "").trim();
                String add = (ttnl ? "8" : "") + (ttnl && heal ? "," : "") + (heal ? "7" : "");
                v.put("autoskill" + i, old.isEmpty() ? add : old + "," + add);
            }
        }
        // every time setting is in ms (user's rule, 2026-11-05): Auto item's buffers were seconds, the flag's wait minutes
        String items = v.remove("itemuse");
        if (items != null && !v.containsKey("itemusems")) {
            StringBuilder ms = new StringBuilder();
            for (String part : items.split(",")) {
                String t = part.trim();
                if (t.isEmpty()) continue;
                int colon = t.indexOf(':');
                String id = (colon < 0 ? t : t.substring(0, colon)).trim();
                String buf = colon < 0 ? "5" : t.substring(colon + 1).trim();
                try {
                    ms.append(ms.length() > 0 ? "," : "").append(id).append(':').append(Long.parseLong(buf) * 1000L);
                } catch (NumberFormatException ignored) {
                    // a malformed entry is dropped, as the hook skips it
                }
            }
            v.put("itemusems", ms.toString());
        }
        // Auto chat as MOD DP 250 (2026-11-24): one channel chosen by atcmode became two channels at once
        if ("1".equals(v.remove("atcmode")) && !v.containsKey("atcw")) {
            v.put("atcw", v.getOrDefault("atc", "0"));
            v.put("atc", "0");
            if (v.containsKey("atctext")) v.put("atcwtext", v.get("atctext"));
            if (v.containsKey("atcdelay")) v.put("atcwdelay", v.get("atcdelay"));
        }
        // Xoá đồ hoạ became MOD DP 250's six graphics levels (2026-11-24): on is the lowest level
        if ("1".equals(v.remove("xdh")) && !v.containsKey("gfx")) {
            v.put("gfx", "5");
        }
        String flagMin = v.remove("flagonmin");
        if (flagMin != null && !v.containsKey("flagonms")) {
            try {
                v.put("flagonms", String.valueOf(Long.parseLong(flagMin.trim()) * 60000L));
            } catch (NumberFormatException ignored) {
                // an unreadable value is dropped: the default applies
            }
        }
        return v;
    }

    /** What migrate changed, for the log: "a 1 → 2", "b bỏ", "c = 1". */
    static String changes(Map<String, String> before, Map<String, String> after) {
        List<String> out = new ArrayList<>();
        for (Map.Entry<String, String> e : before.entrySet()) {
            String now = after.get(e.getKey());
            if (now == null) {
                out.add(e.getKey() + " bỏ");
            } else if (!now.equals(e.getValue())) {
                out.add(e.getKey() + " " + e.getValue() + " → " + now);
            }
        }
        for (Map.Entry<String, String> e : after.entrySet()) {
            if (!before.containsKey(e.getKey())) out.add(e.getKey() + " = " + e.getValue());
        }
        return String.join(", ", out);
    }

    /** Properties forget order; keep the catalog's (apply) order so the files and the UI read the same way. */
    private static Map<String, String> sortByCatalog(Map<String, String> values) {
        Map<String, String> out = new LinkedHashMap<>();
        for (ModCatalog.Feature f : ModCatalog.all()) {
            if (values.containsKey(f.key)) {
                out.put(f.key, values.remove(f.key));
            }
        }
        out.putAll(values); // keys from a newer catalog are kept, not lost
        return out;
    }

    /** Adds a group's values as saved now on top of its history, keeping the last HISTORY (same values: no new entry). */
    public synchronized void addVersion(String profileId, Map<String, String> values, long at) throws IOException {
        List<Version> list = new ArrayList<>(loadVersions(profileId));
        if (!list.isEmpty() && list.get(0).values.equals(values)) return;
        list.add(0, new Version(at, values));
        while (list.size() > HISTORY) list.remove(list.size() - 1);
        Properties p = read(GROUP_HISTORY);
        String base = profileId + ".";
        for (String name : new ArrayList<>(p.stringPropertyNames())) {
            if (name.startsWith(base)) p.remove(name);
        }
        p.setProperty(base + "count", String.valueOf(list.size()));
        for (int i = 0; i < list.size(); i++) {
            Version v = list.get(i);
            p.setProperty(base + i + ".at", String.valueOf(v.at));
            for (Map.Entry<String, String> e : v.values.entrySet()) p.setProperty(base + i + ".value." + e.getKey(), e.getValue());
        }
        write(GROUP_HISTORY, p);
    }

    /** A group's saved versions, newest first; values converted like the groups (FEATURES.md 2.16). */
    public synchronized List<Version> loadVersions(String profileId) throws IOException {
        Properties p = read(GROUP_HISTORY);
        String base = profileId + ".";
        int n = Integer.parseInt(p.getProperty(base + "count", "0"));
        List<Version> out = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String prefix = base + i + ".value.";
            Map<String, String> values = new LinkedHashMap<>();
            for (String name : p.stringPropertyNames()) {
                if (name.startsWith(prefix)) values.put(name.substring(prefix.length()), p.getProperty(name));
            }
            long at = Long.parseLong(p.getProperty(base + i + ".at", "0"));
            out.add(new Version(at, sortByCatalog(migrate(values))));
        }
        return out;
    }

    public synchronized void saveDraft(Draft d) throws IOException {
        Properties p = new Properties();
        p.setProperty("profile", d.profileId);
        p.setProperty("members", String.join(",", d.memberIds));
        for (Map.Entry<String, String> e : d.values.entrySet()) {
            p.setProperty("value." + e.getKey(), e.getValue());
        }
        write(DRAFT, p);
    }

    /** @return the unsaved group edits of the last run, or null */
    public synchronized Draft loadDraft() throws IOException {
        Properties p = read(DRAFT);
        String id = p.getProperty("profile", "");
        if (id.isEmpty()) return null;
        Map<String, String> values = new LinkedHashMap<>();
        for (String name : p.stringPropertyNames()) {
            if (name.startsWith("value.")) values.put(name.substring(6), p.getProperty(name));
        }
        List<String> members = new ArrayList<>();
        for (String m : p.getProperty("members", "").split(",")) {
            if (!m.isEmpty()) members.add(m);
        }
        return new Draft(id, sortByCatalog(migrate(values)), members);
    }

    public synchronized void clearDraft() throws IOException {
        Files.deleteIfExists(dir.resolve(DRAFT));
    }

    /** Writes a file under the folder (Backup restore), private like the others. */
    synchronized void writeFile(String relative, byte[] data) throws IOException {
        ensurePrivateDir();
        Path f = dir.resolve(relative).normalize();
        if (!f.startsWith(dir.normalize())) throw new IOException("ngoài thư mục manager: " + relative);
        Files.createDirectories(f.getParent());
        Path tmp = f.resolveSibling(f.getFileName() + ".tmp");
        Files.deleteIfExists(tmp);
        createPrivateFile(tmp);
        Files.write(tmp, data);
        Files.move(tmp, f, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    /** Removes the account's own data (mod settings kept per account, MODS.md 4.3). */
    public synchronized void deleteAccountData(String accountId) {
        Path d = dir.resolve("accounts").resolve(accountId);
        try (java.util.stream.Stream<Path> walk = Files.walk(d)) {
            walk.sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        } catch (IOException ignored) {
            // nothing saved for this account
        }
    }

    public synchronized Settings loadSettings() throws IOException {
        Properties p = read(SETTINGS);
        Settings d = Settings.DEFAULT;
        return new Settings(p.getProperty("gameJar", d.gameJar),
            loginGapMs(p, d),
            Boolean.parseBoolean(p.getProperty("stopOnError", String.valueOf(d.stopOnError))),
            Integer.parseInt(p.getProperty("ipWarnLimit", String.valueOf(d.ipWarnLimit))),
            dialMs(p, d),
            Integer.parseInt(p.getProperty("keyWaitMs", String.valueOf(d.keyWaitMs))),
            maxDialing(p, d),
            Integer.parseInt(p.getProperty("maxSlots", String.valueOf(d.maxSlots))),
            Boolean.parseBoolean(p.getProperty("statsOn", String.valueOf(d.statsOn))),
            Integer.parseInt(p.getProperty("statsDays", String.valueOf(d.statsDays))));
    }

    /**
     * Settings saved before version 2 (beta 13) had dialMs 1500 and up to 10 slots dialling at once: with an unlimited
     * auto login that was 1-2 new connections a second to one server from 5 tabs, likely what got a user's IP refused
     * (2026-11-06, every tab "Máy chủ tắt hoặc mất sóng"). Those files are raised to at least 5 000 ms and at most 2.
     */
    static final int SETTINGS_VERSION = 2;

    static int dialMs(Properties p, Settings d) {
        int v = Integer.parseInt(p.getProperty("dialMs", String.valueOf(d.dialMs)));
        return version(p) < SETTINGS_VERSION ? Math.max(5000, v) : v;
    }

    static int maxDialing(Properties p, Settings d) {
        int v = Integer.parseInt(p.getProperty("maxDialing", String.valueOf(d.maxDialing)));
        return version(p) < SETTINGS_VERSION ? Math.min(2, v) : v;
    }

    private static int version(Properties p) {
        try {
            return Integer.parseInt(p.getProperty("settingsVersion", "1").trim());
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    /** The login gap in ms; a file saved before the ms units holds loginGapSec (seconds). */
    static int loginGapMs(Properties p, Settings d) {
        String ms = p.getProperty("loginGapMs");
        if (ms != null) return Integer.parseInt(ms.trim());
        String sec = p.getProperty("loginGapSec");
        return sec != null ? Integer.parseInt(sec.trim()) * 1000 : d.loginGapMs;
    }

    public synchronized void saveSettings(Settings s) throws IOException {
        Properties p = new Properties();
        p.setProperty("gameJar", s.gameJar);
        p.setProperty("loginGapMs", String.valueOf(s.loginGapMs));
        p.setProperty("stopOnError", String.valueOf(s.stopOnError));
        p.setProperty("ipWarnLimit", String.valueOf(s.ipWarnLimit));
        p.setProperty("dialMs", String.valueOf(s.dialMs));
        p.setProperty("keyWaitMs", String.valueOf(s.keyWaitMs));
        p.setProperty("maxDialing", String.valueOf(s.maxDialing));
        p.setProperty("maxSlots", String.valueOf(s.maxSlots));
        p.setProperty("statsOn", String.valueOf(s.statsOn));
        p.setProperty("statsDays", String.valueOf(s.statsDays));
        p.setProperty("settingsVersion", String.valueOf(SETTINGS_VERSION));
        write(SETTINGS, p);
    }

    private Properties read(String name) throws IOException {
        Properties p = new Properties();
        Path f = dir.resolve(name);
        if (Files.exists(f)) {
            try (Reader r = Files.newBufferedReader(f, StandardCharsets.UTF_8)) {
                p.load(r);
            }
        }
        return p;
    }

    private void write(String name, Properties p) throws IOException {
        ensurePrivateDir();
        Path tmp = dir.resolve(name + ".tmp");
        Files.deleteIfExists(tmp);
        createPrivateFile(tmp);
        try (Writer w = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
            p.store(w, "Control Manager - contains passwords, keep private");
        }
        Files.move(tmp, dir.resolve(name), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    private void ensurePrivateDir() throws IOException {
        try {
            Files.createDirectories(dir, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
            Files.setPosixFilePermissions(dir, PosixFilePermissions.fromString("rwx------"));
        } catch (UnsupportedOperationException e) {
            Files.createDirectories(dir); // not a POSIX file system (Windows): rely on the user profile's ACL
        }
    }

    private static void createPrivateFile(Path f) throws IOException {
        try {
            Files.createFile(f, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
        } catch (UnsupportedOperationException e) {
            Files.createFile(f);
        }
    }
}
