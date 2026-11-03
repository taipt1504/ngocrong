package dev.taipt.manager.ui.events;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

public class ZoneAlertsTest {
    private static Map<String, String> zone(String by, String at, String boss, String left) {
        Map<String, String> m = new HashMap<>();
        if (!by.isEmpty()) {
            m.put("attackedby", by);
            m.put("attackedat", at);
        }
        if (!boss.isEmpty()) {
            m.put("dodged", boss);
            m.put("dodgedat", left);
        }
        return m;
    }

    @Test
    public void firstReportIsOldNews() {
        ZoneAlerts z = new ZoneAlerts();
        assertTrue(z.check("a", zone("Kẻ lạ", "100", "Thỏ đại ca", "90"), false).isEmpty());
        assertTrue("same values again: nothing new", z.check("a", zone("Kẻ lạ", "100", "Thỏ đại ca", "90"), false).isEmpty());
        assertTrue(z.attackers().contains("Kẻ lạ"));
    }

    @Test
    public void attackShowsTheNameOnlyWithPrivacyOff() {
        ZoneAlerts z = new ZoneAlerts();
        z.check("a", zone("", "", "", ""), false);
        List<ZoneAlerts.Alert> l = z.check("a", zone("Kẻ lạ", "200", "", ""), false);
        assertEquals(1, l.size());
        assertTrue(l.get(0).attack);
        assertEquals("bị người chơi Kẻ lạ đánh, đã rời khu.", l.get(0).text);
        l = z.check("a", zone("Kẻ lạ", "300", "", ""), true);
        assertEquals("bị một người chơi đánh, đã rời khu.", l.get(0).text);
    }

    @Test
    public void dodgeSaysWhetherItLeft() {
        ZoneAlerts z = new ZoneAlerts();
        z.check("a", zone("", "", "", ""), false);
        assertEquals("rời khu vì boss lạ Thỏ đại ca.", z.check("a", zone("", "", "Thỏ đại ca", "10"), false).get(0).text);
        String stay = "Thỏ đại ca (ở lại: đã rời 3 lần trong 10 phút)";
        assertEquals("boss lạ " + stay + ".", z.check("a", zone("", "", stay, "20"), false).get(0).text);
        assertTrue("another account is seeded on its own", z.check("b", zone("", "", "X", "30"), false).isEmpty());
    }
}
