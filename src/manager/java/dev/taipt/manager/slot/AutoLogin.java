package dev.taipt.manager.slot;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * When an account with "Tự đăng nhập lại" on may be logged in again on its own, and after how long
 * (docs/control-manager/features/auto-login.md).
 *
 * A crowded server accepts the TCP connection but does not answer the key exchange; the game reconnects every ~5 s
 * on the server screen until one connection gets through (Vũ trụ 15: about 5 minutes). That waiting happens inside
 * one login attempt (BUSY_WAIT_MS). Everything else that ends an attempt (time-out, server message, dropped
 * connection, maintenance) is retried with a growing pause, except reasons that more attempts cannot fix or that
 * must not be fought: a wrong password, a locked account, someone else logging into the account, a setup error.
 */
public final class AutoLogin {
    /** One attempt waits this long for a crowded server before it counts as failed. */
    static final long BUSY_WAIT_MS = 20 * 60_000L;
    /** Pause before the first new attempt after a dropped in-game connection. */
    static final long RECONNECT_FIRST_MS = 20_000L;
    /**
     * Pause between attempts: the same 30 s every time (the user's choice, 2026-10-23: Vũ trụ 15 answers "Hệ thống
     * đang quá tải" for minutes and lets one through at some point; growing pauses only came in later).
     */
    private static final long RETRY_MS = 30_000L;
    /**
     * Pause after "Hệ thống đang quá tải": the server lets a login through when a place frees up, so trying more often
     * gets in sooner. It hangs up about 4 s after that answer and ignores a second login on the same connection
     * (Vũ trụ 15, 2026-10-25), so every try is a new connection. Each try is one login alert for the account (Telegram).
     */
    private static final long OVERLOAD_RETRY_MS = 5_000L;
    /** Maintenance usually lasts tens of minutes or more: never retry sooner than this. */
    private static final long MAINTENANCE_MS = 300_000L;
    /** Attempts in a row before giving up (about four hours at 30 s). */
    static final int MAX_RETRIES = 500;
    /** In game this long without a drop: the next drop starts the backoff again from the first pause. */
    static final long STABLE_MS = 10 * 60_000L;

    /** Reasons that are never retried, matched against the reason in lower case without accents. */
    private static final Pattern STOP = Pattern.compile("\\b(mat khau|password|khong ton tai|khong chinh xac"
        + "|sai tai khoan|khoa|bi cam|banned|noi khac|nguoi khac dang nhap|khong tim thay file game|proxy|het slot"
        + "|managerhook)\\b");
    /**
     * Treated like maintenance (retried every 5 min): the server list the game got may lack the account's server for a
     * while (2026-10-25 03:47, Vũ trụ 15 missing from a list of 22; the account was in game on it 20 minutes earlier).
     */
    private static final String[] MAINTENANCE = {"bao tri", "maintenance", "khong co trong danh sach server"};

    private AutoLogin() {
    }

    /** Whether a failure with this reason may be retried. */
    static boolean retryable(String reason) {
        return !STOP.matcher(fold(reason)).find();
    }

    /**
     * Pause before attempt number {@code retry} (1 = first retry).
     * @param dropped the account was in game and lost the connection (the first retry comes sooner)
     */
    static long delayMs(int retry, String reason, boolean dropped) {
        long d = dropped && retry <= 1 ? RECONNECT_FIRST_MS : RETRY_MS;
        String r = fold(reason);
        for (String s : MAINTENANCE) {
            if (r.contains(s)) {
                return Math.max(d, MAINTENANCE_MS);
            }
        }
        return r.contains("qua tai") ? OVERLOAD_RETRY_MS : d;
    }

    /** Lower case, accents and đ removed: server texts come with and without diacritics. */
    static String fold(String s) {
        String n = Normalizer.normalize(s == null ? "" : s, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        return n.replace('đ', 'd').replace('Đ', 'D').toLowerCase(Locale.ROOT);
    }
}
