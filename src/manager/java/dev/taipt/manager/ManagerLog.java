package dev.taipt.manager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import dev.taipt.manager.account.Account;

/**
 * Manager event log: shown in the window and mirrored to stdout. A line about one account carries that account, so the
 * window can show each account's log on its own. Never log passwords.
 */
public final class ManagerLog {
    public enum Level { INFO, OK, WARN, ERROR }

    public interface Listener {
        /** @param account the account the line is about, or null for a manager-wide line; text has no label prefix */
        void onLog(String time, Level level, Account account, String text);
    }

    private static final List<Listener> LISTENERS = new CopyOnWriteArrayList<>();

    private ManagerLog() {
    }

    public static void addListener(Listener l) {
        LISTENERS.add(l);
    }

    public static void log(Level level, String text) {
        log(level, null, text);
    }

    public static void log(Level level, Account account, String text) {
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        System.out.println("[manager " + time + "] " + level + " " + (account != null ? account.label + ": " : "") + text);
        for (Listener l : LISTENERS) {
            l.onLog(time, level, account, text);
        }
    }

    public static void info(Account account, String text) {
        log(Level.INFO, account, text);
    }

    public static void ok(Account account, String text) {
        log(Level.OK, account, text);
    }

    public static void warn(Account account, String text) {
        log(Level.WARN, account, text);
    }

    public static void error(Account account, String text) {
        log(Level.ERROR, account, text);
    }

    public static void info(String text) {
        log(Level.INFO, text);
    }

    public static void ok(String text) {
        log(Level.OK, text);
    }

    public static void warn(String text) {
        log(Level.WARN, text);
    }

    public static void error(String text) {
        log(Level.ERROR, text);
    }
}
