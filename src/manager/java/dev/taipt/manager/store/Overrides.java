package dev.taipt.manager.store;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

/**
 * An account's own mod values over its mod group (MOD DP 250 "Lưu cho tài khoản"): settings changed in game (menu,
 * hotkeys, chat commands), kept in accounts/<id>/overrides.properties and applied after the group's values. "Bỏ ghi đè"
 * (DP's "Reload cài đặt") drops them. Backups carry the file with the account folder. Thread safe.
 */
public final class Overrides {
    private final Path accountsDir;
    private final Map<String, Map<String, String>> cache = new HashMap<>();

    public Overrides(Path accountsDir) {
        this.accountsDir = accountsDir;
    }

    public static Path file(Path accountsDir, String accountId) {
        return accountsDir.resolve(accountId).resolve("overrides.properties");
    }

    /** The account's own values (a copy), empty when none. */
    public synchronized Map<String, String> of(String accountId) {
        return new LinkedHashMap<>(load(accountId));
    }

    public synchronized void put(String accountId, String key, String value) throws IOException {
        Map<String, String> m = load(accountId);
        m.put(key, value);
        save(accountId, m);
    }

    public synchronized void clear(String accountId) throws IOException {
        cache.put(accountId, new LinkedHashMap<>());
        Files.deleteIfExists(file(accountsDir, accountId));
    }

    /** The group's values with this account's own values over them. Pure. */
    public static Map<String, String> merge(Map<String, String> group, Map<String, String> own) {
        if (own.isEmpty()) return group;
        Map<String, String> m = new LinkedHashMap<>(group);
        m.putAll(own);
        return Collections.unmodifiableMap(m);
    }

    /**
     * New edits of a snapshot's "seq|key|value" lines, after lastSeq, oldest first, as {key, value}.
     * @param last in: [last sequence seen]; out: the highest sequence now (a game reload starts again at 1)
     */
    public static List<String[]> newEdits(String lines, int[] last) {
        List<String[]> out = new ArrayList<>();
        if (lines == null || lines.isEmpty()) return out;
        int max = 0;
        List<String[]> rows = new ArrayList<>();
        for (String line : lines.split("\n")) {
            String[] p = line.split("\\|", 3);
            if (p.length < 3) continue;
            try {
                max = Math.max(max, Integer.parseInt(p[0]));
                rows.add(p);
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        if (max < last[0]) last[0] = 0;
        for (String[] p : rows) {
            if (Integer.parseInt(p[0]) > last[0]) out.add(new String[] {p[1], p[2]});
        }
        last[0] = Math.max(last[0], max);
        return out;
    }

    private Map<String, String> load(String accountId) {
        Map<String, String> m = cache.get(accountId);
        if (m != null) return m;
        m = new LinkedHashMap<>();
        Path f = file(accountsDir, accountId);
        if (Files.isRegularFile(f)) {
            Properties p = new Properties();
            try (InputStream in = Files.newInputStream(f)) {
                p.load(new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8));
            } catch (IOException ignored) {
                // unreadable: no own values
            }
            for (String k : new TreeMap<>(toMap(p)).keySet()) m.put(k, p.getProperty(k));
        }
        cache.put(accountId, m);
        return m;
    }

    private static Map<String, String> toMap(Properties p) {
        Map<String, String> m = new HashMap<>();
        for (String k : p.stringPropertyNames()) m.put(k, p.getProperty(k));
        return m;
    }

    private void save(String accountId, Map<String, String> m) throws IOException {
        Path f = file(accountsDir, accountId);
        Files.createDirectories(f.getParent());
        Properties p = new Properties();
        p.putAll(m);
        try (OutputStream out = Files.newOutputStream(f)) {
            p.store(new java.io.OutputStreamWriter(out, java.nio.charset.StandardCharsets.UTF_8), "mod values changed in game");
        }
    }
}
