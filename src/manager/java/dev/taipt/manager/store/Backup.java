package dev.taipt.manager.store;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.microemu.app.util.ProxyInfo;

import dev.taipt.manager.Settings;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModProfile;

/**
 * The whole manager config in one JSON file, to move it to another machine or keep a copy (docs/control-manager/
 * features/config-backup.md): accounts, mod groups, settings, proxies, and the other files of the manager folder
 * (each account's mod settings, capsule list, map and skill names) as base64.
 *
 * Restoring replaces the current config; the files it replaces are first copied to backup/<time>/ in the folder.
 */
public final class Backup {
    static final String FORMAT = "taiptdev-manager";
    static final int VERSION = 1;
    /** Kept by the store itself, or not worth carrying over. */
    private static final List<String> NOT_FILES = java.util.Arrays.asList(
        "accounts.properties", "settings.properties", "profiles.properties", ManagerStore.DRAFT);

    /** What a backup file holds. */
    public static final class Contents {
        public final List<Account> accounts;
        public final List<ModProfile> profiles;
        public final Settings settings;
        public final List<ProxyInfo> proxies;
        /** Path relative to the manager folder ("/" separated) -> bytes. */
        public final Map<String, byte[]> files;
        public final boolean passwords;

        Contents(List<Account> accounts, List<ModProfile> profiles, Settings settings, List<ProxyInfo> proxies,
                 Map<String, byte[]> files, boolean passwords) {
            this.accounts = accounts;
            this.profiles = profiles;
            this.settings = settings;
            this.proxies = proxies;
            this.files = files;
            this.passwords = passwords;
        }
    }

    private Backup() {
    }

    /** @param withPasswords false writes empty account and proxy passwords */
    public static String export(ManagerStore store, Path dir, List<ProxyInfo> proxies, boolean withPasswords)
        throws IOException {
        Map<String, Object> root = new LinkedHashMap<>();
        root.put("format", FORMAT);
        root.put("version", (long) VERSION);
        root.put("exported", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ").format(new Date()));
        root.put("passwords", withPasswords);

        Settings st = store.loadSettings();
        Map<String, Object> s = new LinkedHashMap<>();
        s.put("gameJar", st.gameJar);
        s.put("loginGapMs", (long) st.loginGapMs);
        s.put("stopOnError", st.stopOnError);
        s.put("ipWarnLimit", (long) st.ipWarnLimit);
        s.put("dialMs", (long) st.dialMs);
        s.put("keyWaitMs", (long) st.keyWaitMs);
        s.put("maxDialing", (long) st.maxDialing);
        s.put("maxSlots", (long) st.maxSlots);
        s.put("statsOn", st.statsOn);
        s.put("statsDays", (long) st.statsDays);
        root.put("settings", s);

        List<Object> groups = new ArrayList<>();
        for (ModProfile p : store.loadProfiles()) {
            Map<String, Object> g = new LinkedHashMap<>();
            g.put("id", p.id);
            g.put("name", p.name);
            g.put("values", new LinkedHashMap<String, Object>(p.values));
            groups.add(g);
        }
        root.put("groups", groups);

        List<Object> accounts = new ArrayList<>();
        for (Account a : store.loadAccounts()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", a.id);
            m.put("label", a.label);
            m.put("username", a.username);
            m.put("password", withPasswords ? a.password : "");
            m.put("server", a.server);
            m.put("slot", (long) a.preferredSlot);
            m.put("proxy", a.proxyId);
            m.put("note", a.note);
            m.put("group", a.profileId);
            accounts.add(m);
        }
        root.put("accounts", accounts);

        List<Object> px = new ArrayList<>();
        for (ProxyInfo p : proxies) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", p.getId());
            m.put("name", nz(p.getName()));
            m.put("type", p.getType().name());
            m.put("host", nz(p.getHost()));
            m.put("port", (long) p.getPort());
            m.put("username", nz(p.getUsername()));
            m.put("password", withPasswords ? nz(p.getPassword()) : "");
            m.put("enabled", p.isEnabled());
            px.add(m);
        }
        root.put("proxies", px);

        Map<String, Object> files = new LinkedHashMap<>();
        for (Map.Entry<String, Path> e : otherFiles(dir).entrySet()) {
            files.put(e.getKey(), Base64.getEncoder().encodeToString(Files.readAllBytes(e.getValue())));
        }
        root.put("files", files);
        return Json.write(root);
    }

    /** @throws IllegalArgumentException when the text is not a backup of this manager */
    public static Contents parse(String text) {
        Object o = Json.parse(text);
        if (!(o instanceof Map) || !FORMAT.equals(((Map<?, ?>) o).get("format"))) {
            throw new IllegalArgumentException("không phải file cấu hình của Control Manager");
        }
        Map<?, ?> root = (Map<?, ?>) o;
        if (num(root.get("version"), 0) > VERSION) {
            throw new IllegalArgumentException("file từ bản Control Manager mới hơn (version " + root.get("version") + ")");
        }

        Settings d = Settings.DEFAULT;
        Map<?, ?> s = map(root.get("settings"));
        Settings settings = new Settings(str(s.get("gameJar")), s.get("loginGapMs") != null ? num(s.get("loginGapMs"), d.loginGapMs)
            : s.get("loginGapSec") != null ? num(s.get("loginGapSec"), 0) * 1000 : d.loginGapMs,
            bool(s.get("stopOnError"), d.stopOnError), num(s.get("ipWarnLimit"), d.ipWarnLimit),
            num(s.get("dialMs"), d.dialMs), num(s.get("keyWaitMs"), d.keyWaitMs), num(s.get("maxDialing"), d.maxDialing),
            num(s.get("maxSlots"), d.maxSlots), bool(s.get("statsOn"), d.statsOn), num(s.get("statsDays"), d.statsDays));

        List<ModProfile> profiles = new ArrayList<>();
        for (Object g : list(root.get("groups"))) {
            Map<?, ?> m = map(g);
            Map<String, String> values = new LinkedHashMap<>();
            for (Map.Entry<?, ?> e : map(m.get("values")).entrySet()) {
                values.put(String.valueOf(e.getKey()), str(e.getValue()));
            }
            profiles.add(new ModProfile(str(m.get("id")), str(m.get("name")), ManagerStore.migrate(values)));
        }

        List<Account> accounts = new ArrayList<>();
        for (Object a : list(root.get("accounts"))) {
            Map<?, ?> m = map(a);
            if (str(m.get("username")).trim().isEmpty()) continue;
            accounts.add(new Account(str(m.get("id")), str(m.get("label")), str(m.get("username")),
                str(m.get("password")), str(m.get("server")), num(m.get("slot"), 0), str(m.get("proxy")),
                str(m.get("note")), str(m.get("group"))));
        }

        List<ProxyInfo> proxies = new ArrayList<>();
        for (Object p : list(root.get("proxies"))) {
            Map<?, ?> m = map(p);
            if (str(m.get("id")).isEmpty()) continue;
            ProxyInfo x = new ProxyInfo();
            x.setId(str(m.get("id")));
            x.setName(str(m.get("name")));
            try {
                x.setType(ProxyInfo.Type.valueOf(str(m.get("type"))));
            } catch (IllegalArgumentException e) {
                x.setType(ProxyInfo.Type.HTTP);
            }
            x.setHost(str(m.get("host")));
            x.setPort(num(m.get("port"), 8080));
            x.setUsername(str(m.get("username")));
            x.setPassword(str(m.get("password")));
            x.setEnabled(bool(m.get("enabled"), true));
            proxies.add(x);
        }

        Map<String, byte[]> files = new LinkedHashMap<>();
        for (Map.Entry<?, ?> e : map(root.get("files")).entrySet()) {
            String path = String.valueOf(e.getKey());
            if (!safePath(path)) {
                throw new IllegalArgumentException("đường dẫn file không hợp lệ: " + path);
            }
            try {
                files.put(path, Base64.getDecoder().decode(str(e.getValue())));
            } catch (IllegalArgumentException x) {
                throw new IllegalArgumentException("file " + path + " hỏng (base64)");
            }
        }
        return new Contents(accounts, profiles, settings, proxies, files, bool(root.get("passwords"), true));
    }

    /**
     * Replaces the config in {@code dir} with {@code c}. Kept from the current config: the game jar when the
     * backup's does not exist here, and an account's or proxy's password when the backup has none.
     *
     * @return the folder the replaced files were copied to, or null when there was nothing to copy
     */
    public static Path restore(Contents c, ManagerStore store, Path dir, List<ProxyInfo> currentProxies)
        throws IOException {
        List<Account> before = store.loadAccounts();
        Settings beforeSettings = store.loadSettings();
        Path saved = saveCurrent(dir);

        List<Account> accounts = new ArrayList<>();
        for (Account a : c.accounts) {
            String pw = a.password;
            if (pw.isEmpty()) {
                for (Account b : before) {
                    if (b.id.equals(a.id)) pw = b.password;
                }
            }
            accounts.add(new Account(a.id, a.label, a.username, pw, a.server, a.preferredSlot, a.proxyId, a.note,
                a.profileId));
        }
        for (ProxyInfo p : c.proxies) {
            if (nz(p.getPassword()).isEmpty()) {
                for (ProxyInfo q : currentProxies) {
                    if (q.getId().equals(p.getId())) p.setPassword(q.getPassword());
                }
            }
        }
        Settings s = c.settings;
        if (s.gameJar.isEmpty() || !Files.isRegularFile(java.nio.file.Paths.get(s.gameJar))) {
            s = new Settings(beforeSettings.gameJar, s.loginGapMs, s.stopOnError, s.ipWarnLimit, s.dialMs, s.keyWaitMs,
                s.maxDialing, s.maxSlots, s.statsOn, s.statsDays);
        }

        deleteAccountFiles(dir.resolve("accounts")); // per-account files come only from the backup (play statistics stay)
        store.saveAccounts(accounts);
        store.saveProfiles(c.profiles);
        store.saveSettings(s);
        store.clearDraft();
        for (Map.Entry<String, byte[]> e : c.files.entrySet()) {
            store.writeFile(e.getKey(), e.getValue());
        }
        return saved;
    }

    /** Copies the current files (not older backups) to backup/<time>/. */
    private static Path saveCurrent(Path dir) throws IOException {
        Map<String, Path> all = otherFiles(dir);
        for (String n : NOT_FILES) {
            Path f = dir.resolve(n);
            if (Files.isRegularFile(f)) all.put(n, f);
        }
        if (all.isEmpty()) return null;
        Path to = dir.resolve("backup").resolve(new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date()));
        for (Map.Entry<String, Path> e : all.entrySet()) {
            Path t = to.resolve(e.getKey());
            Files.createDirectories(t.getParent());
            Files.copy(e.getValue(), t, StandardCopyOption.REPLACE_EXISTING);
        }
        return to;
    }

    /** Files of the manager folder other than the store's own, older backups and temp files. */
    private static Map<String, Path> otherFiles(Path dir) throws IOException {
        Map<String, Path> out = new LinkedHashMap<>();
        if (!Files.isDirectory(dir)) return out;
        try (Stream<Path> walk = Files.walk(dir)) {
            for (Path f : walk.filter(Files::isRegularFile).sorted().collect(Collectors.toList())) {
                String rel = dir.relativize(f).toString().replace('\\', '/');
                if (NOT_FILES.contains(rel) || rel.startsWith("backup/") || rel.endsWith(".tmp") || stats(rel)) continue;
                out.put(rel, f);
            }
        }
        return out;
    }

    /** A plain relative path inside the folder: no "..", no absolute path, not a file the store writes itself. */
    static boolean safePath(String p) {
        if (p.isEmpty() || p.startsWith("/") || p.indexOf('\\') >= 0 || p.indexOf(':') >= 0) return false;
        for (String part : p.split("/", -1)) {
            if (part.isEmpty() || part.equals(".") || part.equals("..")) return false;
        }
        return !NOT_FILES.contains(p) && !p.startsWith("backup/") && !p.endsWith(".tmp");
    }

    /**
     * The play statistics (accounts/<id>/stats/, docs/design/stats-dashboard.md 4) are this machine's history, megabytes
     * a month for an account that farms all day: never in an export, never wiped by an import.
     */
    static boolean stats(String rel) {
        return rel.startsWith("accounts/") && rel.indexOf("/stats/", "accounts/".length()) > 0;
    }

    /** Everything under accounts/ except each account's stats/ folder. */
    private static void deleteAccountFiles(Path accounts) throws IOException {
        if (!Files.exists(accounts)) return;
        try (Stream<Path> walk = Files.walk(accounts)) {
            for (Path p : walk.sorted(Comparator.reverseOrder()).collect(Collectors.toList())) {
                String rel = "accounts/" + accounts.relativize(p).toString().replace('\\', '/');
                if (stats(rel) || rel.endsWith("/stats") || p.equals(accounts)) continue;
                if (Files.isDirectory(p)) {
                    try (Stream<Path> left = Files.list(p)) {
                        if (left.findAny().isPresent()) continue; // still holds a stats folder
                    }
                }
                Files.delete(p);
            }
        }
    }

    private static void deleteTree(Path d) throws IOException {
        if (!Files.exists(d)) return;
        try (Stream<Path> walk = Files.walk(d)) {
            for (Path p : walk.sorted(Comparator.reverseOrder()).collect(Collectors.toList())) {
                Files.delete(p);
            }
        }
    }

    private static Map<?, ?> map(Object o) {
        return o instanceof Map ? (Map<?, ?>) o : new LinkedHashMap<>();
    }

    private static List<?> list(Object o) {
        return o instanceof List ? (List<?>) o : new ArrayList<>();
    }

    private static String str(Object o) {
        return o == null ? "" : String.valueOf(o);
    }

    private static String nz(String s) {
        return s != null ? s : "";
    }

    private static int num(Object o, int dflt) {
        return o instanceof Number ? ((Number) o).intValue() : dflt;
    }

    private static boolean bool(Object o, boolean dflt) {
        return o instanceof Boolean ? (Boolean) o : dflt;
    }
}
