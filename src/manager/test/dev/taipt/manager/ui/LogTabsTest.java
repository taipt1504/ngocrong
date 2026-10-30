package dev.taipt.manager.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;

public class LogTabsTest {
    private static Account account(String id, String label) {
        return new Account(id, label, "u", "p", "s", 0, "", "", "", false);
    }

    @Test
    public void anAccountLineOpensItsOwnTabAndAWarningMarksItUntilOpened() {
        LogTabs t = new LogTabs();
        t.append("10:00:00", ManagerLog.Level.INFO, null, "manager");
        assertEquals(1, t.getTabCount());
        Account a = account("a1", "Một");
        t.append("10:00:01", ManagerLog.Level.INFO, a, "vào game");
        t.append("10:00:02", ManagerLog.Level.WARN, a, "mất kết nối");
        t.append("10:00:03", ManagerLog.Level.INFO, account("a2", "Hai"), "thoát");
        assertEquals(3, t.getTabCount());
        assertTrue(t.getTitleAt(1).startsWith("Một") && t.getTitleAt(1).endsWith("●"));
        assertEquals("Hai", t.getTitleAt(2));
        t.showAccount("a1");
        assertEquals("Một", t.getTitleAt(1));
    }
}
