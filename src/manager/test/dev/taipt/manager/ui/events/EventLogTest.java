package dev.taipt.manager.ui.events;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import dev.taipt.manager.ManagerLog;

/** Nhật ký's list and filters (replaces LogTabsTest). */
public class EventLogTest {
    private static EventLog sample() {
        EventLog l = new EventLog();
        l.append("10:00:00", ManagerLog.Level.INFO, null, null, "Mở Control Manager");
        l.append("10:00:01", ManagerLog.Level.INFO, "a1", "TK 1", "Vào game");
        l.append("10:00:02", ManagerLog.Level.WARN, "a1", "TK 1", "Mất kết nối");
        l.append("10:00:03", ManagerLog.Level.ERROR, "a2", "TK 2", "Sai mật khẩu");
        return l;
    }

    @Test
    public void filtersByAccountLevelAndWordsWithoutDiacritics() {
        EventLog l = sample();
        assertEquals(4, l.filter(EventLog.Filter.ALL).size());
        assertEquals(2, l.filter(new EventLog.Filter("a1", 0, "")).size());
        assertEquals(2, l.filter(new EventLog.Filter("", 1, "")).size());
        assertEquals(1, l.filter(new EventLog.Filter("", 2, "")).size());
        assertEquals("Mất kết nối", l.filter(new EventLog.Filter("", 0, "mat ket noi")).get(0).text);
        assertEquals(1, l.filter(new EventLog.Filter("", 0, "tk 2")).size()); // the account label counts
    }

    @Test
    public void keepsTheLastLinesAndTellsListenersWhatFellOff() {
        EventLog l = new EventLog();
        int[] dropped = {0};
        l.addListener((e, d) -> dropped[0] += d);
        for (int i = 0; i < EventLog.MAX + 5; i++) l.append("t", ManagerLog.Level.INFO, null, null, "line " + i);
        assertEquals(EventLog.MAX, l.size());
        assertEquals(5, dropped[0]);
        assertEquals("line 5", l.all().get(0).text);
    }

    @Test
    public void panelsFollowTheirFilter() {
        EventLog l = sample();
        EventsPanel full = new EventsPanel(l, false);
        EventsPanel one = new EventsPanel(l, true);
        assertEquals(4, full.rowCount());
        assertEquals(0, one.rowCount()); // no account yet
        one.setAccount("a1");
        assertEquals(2, one.rowCount());
        l.append("10:00:04", ManagerLog.Level.OK, "a1", "TK 1", "Đã áp");
        l.append("10:00:05", ManagerLog.Level.OK, "a2", "TK 2", "Đã áp");
        assertEquals(3, one.rowCount());
        assertEquals(6, full.rowCount());
    }
}
