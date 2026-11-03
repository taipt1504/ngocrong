package dev.taipt.manager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;

import dev.taipt.manager.account.Account;

/**
 * Manager event log: shown in the window and mirrored to stdout. A line about one account carries that account, so the
 * window can show each account's log on its own. Never log passwords.
 *
 * The stdout copy is written by its own thread "manager-log", in order: a caller (often the Swing thread, saving a
 * group) never waits on a stdout that is redirected to a file on a slow disk or to a pipe nobody reads
 * (control-manager-bench.md, "ui.groups.save" up to 232 ms). When the queue is full a line is dropped from stdout
 * only (it still reaches the window); the queue is drained at exit.
 */
public final class ManagerLog {
    public enum Level { INFO, OK, WARN, ERROR }

    public interface Listener {
        /** @param account the account the line is about, or null for a manager-wide line; text has no label prefix */
        void onLog(String time, Level level, Account account, String text);
    }

    private static final List<Listener> LISTENERS = new CopyOnWriteArrayList<>();
    private static final BlockingQueue<String> OUT = new ArrayBlockingQueue<>(4096);
    private static final Thread WRITER = new Thread(ManagerLog::drain, "manager-log");

    static {
        WRITER.setDaemon(true);
        WRITER.start();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            for (String line; (line = OUT.poll()) != null; ) System.out.println(line);
            System.out.flush();
        }, "manager-log-flush"));
    }

    private static void drain() {
        try {
            while (true) System.out.println(OUT.take());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private ManagerLog() {
    }

    public static void addListener(Listener l) {
        LISTENERS.add(l);
    }

    /** A line for stdout only, written by manager-log in order with the log lines: the caller never waits on stdout. */
    public static void stdout(String line) {
        OUT.offer(line);
    }

    public static void log(Level level, String text) {
        log(level, null, text);
    }

    public static void log(Level level, Account account, String text) {
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        OUT.offer("[manager " + time + "] " + level + " " + (account != null ? account.label + ": " : "") + text);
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
