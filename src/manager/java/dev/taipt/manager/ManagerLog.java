package dev.taipt.manager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Manager event log: shown in the window and mirrored to stdout. Never log passwords. */
public final class ManagerLog {
    public enum Level { INFO, OK, WARN, ERROR }

    public interface Listener {
        void onLog(String time, Level level, String text);
    }

    private static final List<Listener> LISTENERS = new CopyOnWriteArrayList<>();

    private ManagerLog() {
    }

    public static void addListener(Listener l) {
        LISTENERS.add(l);
    }

    public static void log(Level level, String text) {
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        System.out.println("[manager " + time + "] " + level + " " + text);
        for (Listener l : LISTENERS) {
            l.onLog(time, level, text);
        }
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
