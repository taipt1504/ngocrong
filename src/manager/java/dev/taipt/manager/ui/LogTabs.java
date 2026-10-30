package dev.taipt.manager.ui;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;

/**
 * The log, one tab for everything and one per account that has logged something (opened on its first line). A tab not
 * in view that gets a warning or error shows a dot until it is opened. Swing thread only.
 */
final class LogTabs extends JTabbedPane {
    private static final int MAX_LINES = 500;
    private static final String DOT = " ●";

    private final JTextArea all = area();
    private final Map<String, JTextArea> byAccount = new HashMap<>();

    LogTabs() {
        setTabLayoutPolicy(SCROLL_TAB_LAYOUT);
        putClientProperty("JTabbedPane.tabType", "card");
        putClientProperty("JTabbedPane.tabHeight", 26);
        addTab("Tất cả", new JScrollPane(all));
        addChangeListener(e -> {
            int i = getSelectedIndex();
            if (i >= 0 && getTitleAt(i).endsWith(DOT)) {
                setTitleAt(i, getTitleAt(i).substring(0, getTitleAt(i).length() - DOT.length()));
            }
        });
    }

    void append(String time, ManagerLog.Level level, Account account, String text) {
        String mark = level == ManagerLog.Level.ERROR ? "[lỗi] " : level == ManagerLog.Level.WARN ? "[!] " : "";
        add(all, time + "  " + mark + (account != null ? account.label + ": " : "") + text);
        if (account == null) return;
        JTextArea a = byAccount.get(account.id);
        if (a == null) {
            a = area();
            byAccount.put(account.id, a);
            addTab(account.label, new JScrollPane(a));
        }
        add(a, time + "  " + mark + text);
        int i = indexOfComponent(a.getParent().getParent());
        if (i >= 0 && i != getSelectedIndex() && !mark.isEmpty() && !getTitleAt(i).endsWith(DOT)) {
            setTitleAt(i, getTitleAt(i) + DOT);
        }
    }

    /** Brings an account's log to the front, when it has one. */
    void showAccount(String accountId) {
        JTextArea a = byAccount.get(accountId);
        if (a != null) setSelectedComponent(a.getParent().getParent());
    }

    private static JTextArea area() {
        JTextArea t = new JTextArea();
        t.setEditable(false);
        t.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        t.setLineWrap(true);
        t.setMargin(new java.awt.Insets(Theme.S1, Theme.S2, Theme.S1, Theme.S2));
        return t;
    }

    private static void add(JTextArea t, String line) {
        t.append(line + "\n");
        int extra = t.getLineCount() - MAX_LINES;
        if (extra > 0) {
            try {
                t.replaceRange("", 0, t.getLineEndOffset(extra - 1));
            } catch (javax.swing.text.BadLocationException ignored) {
            }
        }
        t.setCaretPosition(t.getDocument().getLength());
    }
}
