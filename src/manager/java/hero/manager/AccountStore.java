package hero.manager;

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
import java.util.List;
import java.util.Properties;

/**
 * Accounts and settings on disk, outside the repo (Config.getConfigPath()/manager).
 *
 * Passwords are stored in plain text (DESIGN.md section 6), the same as the game's own RMS, so the files are
 * created 0600 in a 0700 directory and replaced atomically through a temp file.
 */
public final class AccountStore {
    private static final String ACCOUNTS = "accounts.properties";
    private static final String SETTINGS = "settings.properties";

    private final Path dir;

    public AccountStore(Path dir) {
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
                Integer.parseInt(p.getProperty(k + "slot", "0")), p.getProperty(k + "proxy"), p.getProperty(k + "note")));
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
        }
        write(ACCOUNTS, p);
    }

    public synchronized Settings loadSettings() throws IOException {
        Properties p = read(SETTINGS);
        Settings d = Settings.DEFAULT;
        return new Settings(p.getProperty("gameJar", d.gameJar),
            Integer.parseInt(p.getProperty("loginGapSec", String.valueOf(d.loginGapSec))),
            Boolean.parseBoolean(p.getProperty("stopOnError", String.valueOf(d.stopOnError))),
            Integer.parseInt(p.getProperty("ipWarnLimit", String.valueOf(d.ipWarnLimit))));
    }

    public synchronized void saveSettings(Settings s) throws IOException {
        Properties p = new Properties();
        p.setProperty("gameJar", s.gameJar);
        p.setProperty("loginGapSec", String.valueOf(s.loginGapSec));
        p.setProperty("stopOnError", String.valueOf(s.stopOnError));
        p.setProperty("ipWarnLimit", String.valueOf(s.ipWarnLimit));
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
