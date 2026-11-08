package dev.taipt.manager.slot;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.junit.Test;

/**
 * DoD: the manager tells each in-game event once: a captcha (and brings the slot forward), a routine spend as info,
 * no stamina, strangers entering the map (at most one line a minute, never our own characters), each boss in the map.
 */
public class SlotAlertsTest {
    private final List<String> lines = new ArrayList<>();
    private int captchas;
    private final SlotAlerts alerts = new SlotAlerts();
    private final SlotAlerts.Sink sink = new SlotAlerts.Sink() {
        public void error(String text) {
            lines.add("E " + text);
        }

        public void warn(String text) {
            lines.add("W " + text);
        }

        public void info(String text) {
            lines.add("I " + text);
        }

        public void captcha() {
            captchas++;
        }

        public String label(String key) {
            return "L:" + key;
        }
    };

    private void poll(boolean captcha, Map<String, String> spend, int stamina, String map, List<String> players,
        List<String> bosses, long now) {
        alerts.check(2, captcha, spend, stamina, true, map, players, bosses, new HashSet<>(Collections.singletonList("me")),
            now, sink);
    }

    private static final Map<String, String> NONE = Collections.emptyMap();
    private static final List<String> NOBODY = Collections.emptyList();

    @Test
    public void aCaptchaIsToldOnceWhileItStays() {
        poll(true, NONE, 10, "A", NOBODY, NOBODY, 0);
        poll(true, NONE, 10, "A", NOBODY, NOBODY, 1);
        assertEquals(1, captchas);
        assertTrue(lines.get(0).startsWith("E (slot 2) CAPTCHA"));
        poll(false, NONE, 10, "A", NOBODY, NOBODY, 2);
        poll(true, NONE, 10, "A", NOBODY, NOBODY, 3);
        assertEquals(2, captchas);
    }

    @Test
    public void aSpendCountThatGrowsIsInfo() {
        Map<String, String> spend = new HashMap<>();
        spend.put("hoisinh", "1");
        poll(false, spend, 10, "A", NOBODY, NOBODY, 0);
        assertTrue("the first count is the baseline", lines.isEmpty());
        spend.put("hoisinh", "2");
        poll(false, spend, 10, "A", NOBODY, NOBODY, 1);
        assertEquals(Collections.singletonList("I (slot 2) L:hoisinh — lần thứ 2 trong phiên."), lines);
    }

    @Test
    public void noStaminaIsToldOnce() {
        poll(false, NONE, 0, "A", NOBODY, NOBODY, 0);
        poll(false, NONE, 0, "A", NOBODY, NOBODY, 1);
        assertEquals(Collections.singletonList("W (slot 2) hết thể lực, không đánh được."), lines);
    }

    @Test
    public void strangersAreOneLineAMinuteAndNeverOurOwn() {
        poll(false, NONE, 10, "A", Arrays.asList("x"), NOBODY, 0);
        assertTrue("who was there on arrival is not news", lines.isEmpty());
        poll(false, NONE, 10, "A", Arrays.asList("x", "a", "b", "c", "d", "me"), NOBODY, 60_000);
        assertEquals(Collections.singletonList("W (slot 2) 4 người lạ vào map A: a, b, c…."), lines);
        poll(false, NONE, 10, "A", Arrays.asList("x", "a", "b", "c", "d", "e"), NOBODY, 70_000);
        assertEquals("within the minute: held", 1, lines.size());
        poll(false, NONE, 10, "A", Arrays.asList("x", "a", "b", "c", "d", "e"), NOBODY, 120_000);
        assertEquals("W (slot 2) 1 người lạ vào map A: e.", lines.get(1));
    }

    @Test
    public void eachBossIsToldOncePerMap() {
        poll(false, NONE, 10, "A", NOBODY, Arrays.asList("Broly"), 0);
        poll(false, NONE, 10, "A", NOBODY, Arrays.asList("Broly"), 1);
        poll(false, NONE, 10, "B", NOBODY, Arrays.asList("Broly"), 2);
        assertEquals(Arrays.asList("W (slot 2) boss trong map A: Broly.", "W (slot 2) boss trong map B: Broly."), lines);
    }

    @Test
    public void aDiagnosisAndAnEventWarningAreToldOnceEach() {
        assertEquals(Collections.singletonList("Chẩn đoán màn hình (slot 2): trắng"), alerts.events(2, "1|trắng", ""));
        assertTrue(alerts.events(2, "1|trắng", "").isEmpty());
        assertEquals("a new seq is a new diagnosis", 1, alerts.events(2, "2|trắng", "").size());
        assertEquals(Collections.singletonList("Săn boss sự kiện: thiếu túi."), alerts.events(2, "2|trắng", "thiếu túi"));
        assertTrue(alerts.events(2, "2|trắng", "thiếu túi").isEmpty());
        assertTrue("cleared: nothing to tell", alerts.events(2, "2|trắng", "").isEmpty());
    }
}
