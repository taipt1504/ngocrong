package dev.taipt.manager.ui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import dev.taipt.manager.account.Account;

/**
 * Privacy mode (FEATURES C26, P2.6; control-manager.md 3.1, 3.9): a manager setting, not a mod key. On, the tables,
 * the cards, the detail drawer, the log and the emulator's slot strips show "TK n" for an account (its place in the
 * list) and hide character and login names, so a screen share or a screenshot shows none of them. The stored data is
 * never changed: only what is drawn. Swing thread writes; any thread reads.
 */
public final class Privacy {
    static final String HIDDEN = "•••";
    private static volatile boolean on;
    /** secret text (label, login, character name) to what is shown instead, longest first */
    private static volatile Map<String, String> masks = Collections.emptyMap();
    private static volatile Map<String, String> labels = Collections.emptyMap();

    private Privacy() {
    }

    public static boolean on() {
        return on;
    }

    public static void setOn(boolean v) {
        on = v;
    }

    /** The accounts in list order and the character names seen in game: what scrub hides. */
    public static void learn(List<Account> accounts, Collection<String> charNames) {
        Map<String, String> m = new LinkedHashMap<>();
        Map<String, String> l = new LinkedHashMap<>();
        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);
            String tk = "TK " + (i + 1);
            l.put(a.id, tk);
            put(m, a.label, tk);
            put(m, a.username, tk);
        }
        for (String n : charNames) put(m, n, HIDDEN);
        List<String> keys = new ArrayList<>(m.keySet());
        keys.sort((x, y) -> y.length() - x.length()); // "Farm 10" before "Farm 1"
        Map<String, String> sorted = new LinkedHashMap<>();
        for (String k : keys) sorted.put(k, m.get(k));
        masks = Collections.unmodifiableMap(sorted);
        labels = Collections.unmodifiableMap(l);
    }

    private static void put(Map<String, String> m, String secret, String mask) {
        if (secret != null && secret.trim().length() >= 2 && !m.containsKey(secret)) m.put(secret, mask);
    }

    /** An account's name on screen: its label, or "TK n" in privacy mode. */
    public static String label(Account a) {
        if (!on || a == null) return a != null ? a.label : "";
        String tk = labels.get(a.id);
        return tk != null ? tk : "TK";
    }

    /** A login name on screen: hidden in privacy mode. */
    public static String login(String username) {
        return on ? HIDDEN : username;
    }

    /** A character name on screen: hidden in privacy mode. */
    public static String character(String name) {
        return on && name != null && !name.isEmpty() ? HIDDEN : name;
    }

    /** Any text (a log line, a tooltip) with the learned names masked in privacy mode. */
    public static String scrub(String text) {
        if (!on || text == null || text.isEmpty()) return text;
        String t = text;
        for (Map.Entry<String, String> e : masks.entrySet()) {
            if (t.contains(e.getKey())) t = t.replace(e.getKey(), e.getValue());
        }
        return t;
    }
}
