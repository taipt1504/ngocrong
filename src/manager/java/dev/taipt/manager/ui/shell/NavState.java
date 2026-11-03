package dev.taipt.manager.ui.shell;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Which section the window shows (docs/design/control-manager.md 3.1) and whether the detail drawer is open, and for
 * which account. The drawer belongs to Tổng quan and Tài khoản; it stays open across them and hides elsewhere.
 * Swing thread only.
 */
public final class NavState {
    public static final String OVERVIEW = "overview";
    public static final String ACCOUNTS = "accounts";
    public static final String GROUPS = "groups";
    public static final String EVENTS = "events";
    public static final String STATS = "stats";
    public static final String SETTINGS = "settings";
    /** In rail order; ⌘/Ctrl+1…6. */
    public static final List<String> PAGES = Collections.unmodifiableList(Arrays.asList(OVERVIEW, ACCOUNTS, GROUPS,
        EVENTS, STATS, SETTINGS));
    public static final List<String> TITLES = Collections.unmodifiableList(Arrays.asList("Tổng quan", "Tài khoản",
        "Nhóm mod", "Nhật ký", "Thống kê", "Cài đặt"));

    private String page = OVERVIEW;
    private String drawerAccount = "";
    private final List<Runnable> listeners = new CopyOnWriteArrayList<>();

    /** Starts on a saved page, or Tổng quan when the name is unknown (an older ui.properties said "groups" too). */
    public NavState(String saved) {
        if (PAGES.contains(saved)) page = saved;
    }

    public String page() {
        return page;
    }

    public int index() {
        return PAGES.indexOf(page);
    }

    public static String title(String page) {
        int i = PAGES.indexOf(page);
        return i < 0 ? "" : TITLES.get(i);
    }

    public void select(String p) {
        if (!PAGES.contains(p) || p.equals(page)) return;
        page = p;
        fire();
    }

    /** ⌘/Ctrl+n, n from 1. */
    public void selectIndex(int n) {
        if (n >= 1 && n <= PAGES.size()) select(PAGES.get(n - 1));
    }

    /** Opens the drawer on an account; on a page without a drawer, moves to Tổng quan first. */
    public void openDrawer(String accountId) {
        boolean move = !drawerPage(page);
        if (accountId.equals(drawerAccount) && !move) return;
        drawerAccount = accountId;
        if (move) page = OVERVIEW;
        fire();
    }

    /** Follows the selection while the drawer is open; nothing when it is closed. */
    public void follow(String accountId) {
        if (!drawerAccount.isEmpty() && !accountId.isEmpty() && !accountId.equals(drawerAccount)) {
            drawerAccount = accountId;
            fire();
        }
    }

    public void closeDrawer() {
        if (drawerAccount.isEmpty()) return;
        drawerAccount = "";
        fire();
    }

    /** The account the drawer shows, "" when closed. */
    public String drawerAccount() {
        return drawerAccount;
    }

    public boolean drawerVisible() {
        return !drawerAccount.isEmpty() && drawerPage(page);
    }

    static boolean drawerPage(String p) {
        return OVERVIEW.equals(p) || ACCOUNTS.equals(p);
    }

    public void addListener(Runnable r) {
        listeners.add(r);
    }

    private void fire() {
        for (Runnable r : new ArrayList<>(listeners)) r.run();
    }
}
