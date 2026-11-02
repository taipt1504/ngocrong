package dev.taipt.manager.link;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.Test;
import org.microemu.app.ui.swing.SlotBadge;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.SlotInfo;

/** The emulator's slot strip (client-ui.md 3.5.2, control-manager.md 3.9): alias only, never a login name. */
public class BadgesTest {
    private static Account account(String label, String user) {
        return new Account("id1", label, user, "pw", "s1", 0, "", "");
    }

    @Test
    public void onlyTheAliasTheUserGaveAndSlotNInPrivacyMode() {
        assertEquals("Farm 1", Badges.alias(account("Farm 1", "user1"), 3, false));
        assertEquals("privacy mode", "Slot 3", Badges.alias(account("Farm 1", "user1"), 3, true));
        assertEquals("no label: Account falls back to the login, which must not show", "Slot 3",
            Badges.alias(account("", "user1"), 3, false));
        assertEquals("Slot 2", Badges.alias(null, 2, false));
    }

    @Test
    public void statesMapToTheStripsFour() {
        assertEquals(SlotBadge.State.IN_GAME, Badges.state(AccountSession.State.IN_GAME));
        assertEquals(SlotBadge.State.LOGGING_IN, Badges.state(AccountSession.State.LOADING));
        assertEquals(SlotBadge.State.LOGGING_IN, Badges.state(AccountSession.State.WAITING));
        assertEquals(SlotBadge.State.DISCONNECTED, Badges.state(AccountSession.State.DISCONNECTED));
        assertEquals(SlotBadge.State.ERROR, Badges.state(AccountSession.State.FAILED));
        assertEquals(SlotBadge.State.IDLE, Badges.state(AccountSession.State.IDLE));
    }

    @Test
    public void hpAndAlertsInGame() {
        Map<String, String> fast = new HashMap<>();
        fast.put("screen", "IN_GAME");
        fast.put("mapId", "5");
        fast.put("zone", "2");
        fast.put("me.hp", "230/1000");
        fast.put("captcha", "true");
        SlotInfo info = new SlotInfo(4, SlotInfo.Emu.RUNNING, fast, new HashMap<>());
        SlotBadge b = Badges.of(account("Săn boss", "u"), AccountSession.State.IN_GAME, info, 4, false);
        assertEquals("Săn boss", b.alias);
        assertTrue(b.place, b.place.endsWith(" K2"));
        assertEquals(23, b.hpPct);
        assertTrue("low HP", b.has(SlotBadge.LOW_HP));
        assertEquals(info.captcha, b.has(SlotBadge.CAPTCHA));
        SlotBadge out = Badges.of(account("Săn boss", "u"), AccountSession.State.LOGGING_IN, info, 4, false);
        assertEquals("not in game: no place, HP or alerts", "", out.place);
        assertEquals(-1, out.hpPct);
        assertEquals(0, out.alerts);
    }

    @Test
    public void hpParsing() {
        Map<String, String> m = new HashMap<>();
        assertEquals(-1, Badges.hpPct(m));
        m.put("me.hp", "50/200");
        assertEquals(25, Badges.hpPct(m));
        m.put("me.hp", "5/0");
        assertEquals(-1, Badges.hpPct(m));
        m.put("me.hp", "x/y");
        assertEquals(-1, Badges.hpPct(m));
        m.put("me.hp", "300/200");
        assertEquals(100, Badges.hpPct(m));
    }
}
