package dev.taipt.manager.ui.shell;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Search without diacritics (docs/design/control-manager.md 3.3): NFD, marks dropped, "đ" and "Đ" (which NFD keeps)
 * turned into "d", lower case. "dang nhap tk 2" finds "Đăng nhập TK 2".
 */
public final class Fold {
    private static final Pattern MARKS = Pattern.compile("\\p{M}+");

    private Fold() {
    }

    public static String fold(String s) {
        if (s == null || s.isEmpty()) return "";
        String n = MARKS.matcher(Normalizer.normalize(s, Normalizer.Form.NFD)).replaceAll("");
        return n.replace('đ', 'd').replace('Đ', 'd').toLowerCase(Locale.ROOT);
    }

    /** The query's words, folded; empty for a blank query. */
    public static String[] words(String query) {
        String q = fold(query).trim();
        return q.isEmpty() ? new String[0] : q.split("\\s+");
    }

    /** Every word of the query appears in the text (folded both sides); a blank query matches everything. */
    public static boolean matches(String query, String text) {
        String t = fold(text);
        for (String w : words(query)) {
            if (!t.contains(w)) return false;
        }
        return true;
    }

    /**
     * How well the query matches a title and extra keywords: -1 when a word is missing, else more for words found at
     * the start of a title word, in the title rather than the keywords, and a title that starts with the query.
     */
    public static int score(String query, String title, String keywords) {
        String[] ws = words(query);
        String t = fold(title);
        String k = fold(keywords);
        int score = 0;
        for (String w : ws) {
            int at = wordStart(t, w);
            if (at >= 0) score += 4;
            else if (t.contains(w)) score += 2;
            else if (wordStart(k, w) >= 0) score += 1;
            else if (!k.contains(w)) return -1;
        }
        if (ws.length > 0 && t.startsWith(String.join(" ", ws))) score += 3;
        if (ws.length > 0 && t.equals(String.join(" ", ws))) score += 3;
        return score;
    }

    /** Index where w starts a word of t, or -1. */
    static int wordStart(String t, String w) {
        int from = 0;
        while (true) {
            int i = t.indexOf(w, from);
            if (i < 0) return -1;
            if (i == 0 || !Character.isLetterOrDigit(t.charAt(i - 1))) {
                int end = i + w.length();
                // a number must be the whole number: "2" does not start "12", nor is it "2" of "25" when typed whole
                if (!Character.isDigit(w.charAt(w.length() - 1)) || end == t.length() || !Character.isDigit(t.charAt(end))) {
                    return i;
                }
            }
            from = i + 1;
        }
    }
}
