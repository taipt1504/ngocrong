package dev.taipt.manager.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.util.Arrays;
import java.util.Collections;

import org.junit.After;
import org.junit.Test;

import dev.taipt.manager.account.Account;

/** Privacy mode (FEATURES C26, P2.6): what is drawn hides account, login and character names; the data stays. */
public class PrivacyTest {
    private final Account a1 = new Account("a", "Farm 1", "login1", "pw", "s", 0, "", "");
    private final Account a10 = new Account("b", "Farm 10", "login10", "pw", "s", 0, "", "");

    @After
    public void off() {
        Privacy.setOn(false);
    }

    @Test
    public void offShowsEverythingAsIs() {
        Privacy.learn(Arrays.asList(a1, a10), Collections.singleton("Goku123"));
        assertEquals("Farm 1", Privacy.label(a1));
        assertEquals("login1", Privacy.login("login1"));
        assertEquals("Goku123", Privacy.character("Goku123"));
        assertEquals("Farm 1 vào game (Goku123)", Privacy.scrub("Farm 1 vào game (Goku123)"));
    }

    @Test
    public void onHidesNamesEverywhere() {
        Privacy.learn(Arrays.asList(a1, a10), Collections.singleton("Goku123"));
        Privacy.setOn(true);
        assertEquals("TK 1", Privacy.label(a1));
        assertEquals("TK 2", Privacy.label(a10));
        assertEquals(Privacy.HIDDEN, Privacy.login("login1"));
        assertEquals(Privacy.HIDDEN, Privacy.character("Goku123"));
        assertEquals("", Privacy.character(""));
        assertEquals("longest first: Farm 10 is not Farm 1 + 0", "TK 2 vào game (" + Privacy.HIDDEN + "), TK 1 thoát",
            Privacy.scrub("Farm 10 vào game (Goku123), Farm 1 thoát"));
        assertEquals("TK 1 lỗi", Privacy.scrub("login1 lỗi"));
        assertFalse(Privacy.scrub("map 5").contains("TK"));
    }
}
