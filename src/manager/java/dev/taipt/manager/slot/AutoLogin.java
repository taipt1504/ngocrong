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
    /**
     * The server sent no answer at all to a login ("Quá 45 s chưa vào game.": no wrong password, no overload, no kick).
     * Vũ trụ 4, 2026-11-01: 188 logins in 4 hours at a flat ~77 s, states cycling login and server list. Such a login
     * waits longer each time and stops after MAX_SILENT in a row; the count only resets in game or on a login by hand.
     */
    private static final long[] SILENT_PAUSE_MS = {45_000L, 120_000L, 300_000L, 600_000L, 1_200_000L, 1_800_000L};
    /** Logins in a row without an answer before auto login stops for the account (about 40 minutes). */
    static final int MAX_SILENT = 6;
    /** The account's status after MAX_SILENT logins without an answer. */
    static final String SILENT_STOP = "Server không trả lời đăng nhập — đã dừng tự đăng nhập; bấm Đăng nhập để thử lại.";
    /** In game this long without a drop: the next drop starts the backoff again from the first pause. */
    static final long STABLE_MS = 10 * 60_000L;

    /** Reasons that are never retried, matched against the reason in lower case without accents. */
    private static final Pattern STOP = Pattern.compile("\\b(mat khau|password|khong ton tai|khong chinh xac"
        + "|sai tai khoan|sai thong tin|khoa|bi cam|banned|noi khac|nguoi khac dang nhap|khong tim thay file game|proxy"
        + "|het slot|managerhook)\\b");
    /**
     * Stops where one more login may get the account or the IP locked: "Đăng nhập sai thông tin nhiều lần" (Vũ trụ 15,
     * 2026-11-04 08:33, after a drop; auto login went on to 2/500 and more), "tạm khoá", "bị khoá".
     */
    private static final Pattern LOCKOUT = Pattern.compile("\\b(sai thong tin|khoa|bi cam|banned)\\b");
    /** Added to the account's status when a LOCKOUT reason stops auto login. */
    static final String LOCKOUT_STOP = "Đã dừng tự đăng nhập để không bị khoá tài khoản hay IP; chờ rồi bấm Đăng nhập.";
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

    /** Whether the reason warns of a lock: auto login stops and says why ({@link #LOCKOUT_STOP}). */
    static boolean lockout(String reason) {
        return LOCKOUT.matcher(fold(reason)).find();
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

    /** Whether the login ended with no answer from the server (the 45 s time-out while the connection held). */
    static boolean silent(String reason) {
        String r = fold(reason);
        return r.startsWith("qua ") && r.contains("chua vao game");
    }

    /** Pause after the {@code n}-th login in a row with no answer (1 = first): 45 s, 2, 5, 10, 20, then 30 min. */
    static long silentDelayMs(int n) {
        return SILENT_PAUSE_MS[Math.max(0, Math.min(n, SILENT_PAUSE_MS.length) - 1)];
    }

    /** Whether auto login stops after {@code n} logins in a row with no answer. */
    static boolean silentGiveUp(int n) {
        return n >= MAX_SILENT;
    }

    /** Lower case, accents and đ removed: server texts come with and without diacritics. */
    static String fold(String s) {
        String n = Normalizer.normalize(s == null ? "" : s, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        return n.replace('đ', 'd').replace('Đ', 'D').toLowerCase(Locale.ROOT);
    }
}
