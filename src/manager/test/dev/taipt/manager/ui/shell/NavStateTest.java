package dev.taipt.manager.ui.shell;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class NavStateTest {
    @Test
    public void startsOnTheSavedPageOrOverview() {
        assertEquals(NavState.GROUPS, new NavState("groups").page());
        assertEquals(NavState.OVERVIEW, new NavState("tab-that-no-longer-exists").page());
        assertEquals(NavState.OVERVIEW, new NavState(null).page());
    }

    @Test
    public void indexShortcutsSelectInRailOrderAndFireOnlyOnChange() {
        NavState n = new NavState("");
        int[] fired = {0};
        n.addListener(() -> fired[0]++);
        n.selectIndex(4);
        assertEquals(NavState.EVENTS, n.page());
        n.selectIndex(4);
        n.selectIndex(9);
        n.select("nowhere");
        assertEquals(1, fired[0]);
        assertEquals(3, n.index());
        assertEquals("Nhật ký", NavState.title(n.page()));
        n.selectIndex(5);
        assertEquals(NavState.STATS, n.page()); // Thống kê before Cài đặt, which is ⌘/Ctrl+6
        n.selectIndex(6);
        assertEquals(NavState.SETTINGS, n.page());
    }

    @Test
    public void theDrawerLivesOnOverviewAndAccountsAndFollowsTheSelection() {
        NavState n = new NavState(NavState.SETTINGS);
        n.follow("a1"); // closed: selection does not open it
        assertEquals("", n.drawerAccount());
        n.openDrawer("a1");
        assertEquals(NavState.OVERVIEW, n.page()); // no drawer on Cài đặt: moved
        assertTrue(n.drawerVisible());
        n.select(NavState.ACCOUNTS);
        assertTrue(n.drawerVisible());
        n.follow("a2");
        assertEquals("a2", n.drawerAccount());
        n.select(NavState.GROUPS);
        assertFalse(n.drawerVisible()); // hidden, still open
        n.select(NavState.OVERVIEW);
        assertTrue(n.drawerVisible());
        n.closeDrawer();
        assertFalse(n.drawerVisible());
    }
}
