package dev.taipt.manager.stats;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import dev.taipt.manager.slot.SlotInfo;
import dev.taipt.manager.store.BossKills;

public class StatsRecorderTest {
    private final List<StatRow> rows = new ArrayList<>();
    private final List<StatEvent> events = new ArrayList<>();
    private final StatsRecorder rec = new StatsRecorder(new StatsRecorder.Sink() {
        @Override
        public void rows(String accountId, List<StatRow> r) {
            rows.addAll(r);
        }

        @Override
        public void events(String accountId, List<StatEvent> e) {
            events.addAll(e);
        }
    });

    private static final long T0 = 1_800_000_000_000L - Math.floorMod(1_800_000_000_000L, 60_000L); // a minute start

    private static Map<String, String> game(long sec, long landed, long tn) {
        Map<String, String> m = new HashMap<>();
        m.put("screen", "IN_GAME");
        m.put("connected", "true");
        m.put("mapId", "5");
        m.put("zone", "2");
        m.put("bench.sec", String.valueOf(sec));
        m.put("bench.players", "3");
        m.put("bench.mobs", "8/10");
        m.put("bench.fps", "30");
        m.put("bench.combat.variant", "A");
        m.put("farm.state", "attack:1");
        m.put("farm.landed", String.valueOf(landed));
        m.put("me.tn", String.valueOf(tn));
        return m;
    }

    private void sample(Map<String, String> m, long at) {
        rec.sample("a1", new SlotInfo(1, SlotInfo.Emu.RUNNING, m, null), at);
    }

    private static long sum(List<StatRow> rs, int metric) {
        long n = 0;
        for (StatRow r : rs) n += r.v[metric];
        return n;
    }

    @Test
    public void offRecordsNothing() {
        sample(game(1, 10, 100), T0);
        sample(game(2, 20, 200), T0 + 1000);
        rec.tick(T0 + 61_000);
        rec.flushAll();
        assertTrue(rows.isEmpty());
        assertEquals(0, rec.tracked());
    }

    @Test
    public void firstSampleIsABaselineThenIncrementsAndTimeAddUp() {
        rec.setOn(true);
        sample(game(100, 500, 10_000), T0); // a session that ran before the manager started: baseline only
        sample(game(101, 503, 10_050), T0 + 1000);
        sample(game(102, 507, 10_120), T0 + 2000);
        rec.tick(T0 + 60_000);
        assertEquals(1, rows.size());
        StatRow r = rows.get(0);
        assertEquals(7, r.v[StatRow.LANDED]);
        assertEquals(120, r.v[StatRow.TN]);
        assertEquals(2000, r.v[StatRow.MS]);
        assertEquals(3.0, r.mean(StatRow.PLAYER_MS), 1e-9);
        assertEquals(8.0, r.mean(StatRow.MOB_MS), 1e-9);
        assertEquals(StatRow.FARM, r.feature);
        assertEquals("A", r.variant);
        assertEquals(5, r.map);
        assertEquals(2, r.zone);
    }

    @Test
    public void aCounterThatWentDownStartedOverAndSpendingTnIsNoReset() {
        rec.setOn(true);
        sample(game(10, 100, 5000), T0);
        sample(game(11, 110, 5100), T0 + 1000); // +10 landed, +100 TN
        sample(game(12, 4, 3000), T0 + 2000); // the farm restarted (4 since), TN spent on stats: no gain, no reset
        sample(game(13, 6, 3040), T0 + 3000); // +2 landed, +40 TN
        rec.flushAll();
        assertEquals(10 + 4 + 2, sum(rows, StatRow.LANDED));
        assertEquals(140, sum(rows, StatRow.TN));
    }

    @Test
    public void aNewGameLoadCountsFromZeroAndAVanishedOwnerComesBackFromZero() {
        rec.setOn(true);
        sample(game(500, 100, 1000), T0);
        sample(game(501, 105, 1000), T0 + 1000); // +5
        Map<String, String> off = game(502, 0, 1000);
        off.remove("farm.landed");
        off.remove("farm.state");
        sample(off, T0 + 2000); // Tàn sát off: its keys are gone
        sample(game(503, 3, 1000), T0 + 3000); // on again: 3 since
        sample(game(2, 7, 1000), T0 + 4000); // relogin, bench.sec went back: a new game, 7 since
        rec.flushAll();
        assertEquals(5 + 3 + 7, sum(rows, StatRow.LANDED));
    }

    @Test
    public void aClockGapAddsNoTimeAndMinutesSplitByLabels() {
        rec.setOn(true);
        sample(game(1, 0, 0), T0);
        sample(game(2, 0, 0), T0 + 1000);
        Map<String, String> other = game(3, 0, 0);
        other.put("zone", "7");
        sample(other, T0 + 2000);
        sample(game(400, 0, 0), T0 + 2000 + StatsRecorder.GAP_MS + 60_000); // the machine slept
        rec.flushAll();
        assertEquals(2000, sum(rows, StatRow.MS));
        assertEquals(2, rows.size()); // zone 2 and zone 7 in the first minute; the late minute holds nothing
    }

    @Test
    public void eventsCarryDeathsDisconnectsLoginsAndBossKillsWithoutPlayers() {
        rec.setOn(true);
        Map<String, String> g = game(1, 0, 0);
        g.put("bench.deaths", "0");
        g.put("players", "SomePlayer");
        g.put("zone.attackedby", "SomePlayer");
        rec.login("a1", T0, false, 5, 2);
        sample(g, T0 + 100);
        Map<String, String> d = game(2, 0, 0);
        d.put("bench.deaths", "1");
        sample(d, T0 + 1100);
        rec.kills("a1", Arrays.asList(new BossKills.Kill(T0 + 1200, "Bí ma", 5, 2, true)), T0 + 1200);
        rec.disconnect("a1", T0 + 2000);
        rec.leave("a1", T0 + 3000);
        StringBuilder types = new StringBuilder();
        for (StatEvent e : events) {
            types.append(e.type);
            assertTrue(!e.detail.contains("SomePlayer"));
        }
        assertEquals("LXBDO", types.toString());
        assertEquals(1, sum(rows, StatRow.DEATHS));
        assertEquals(1, sum(rows, StatRow.B_KILLED));
        assertEquals(1, sum(rows, StatRow.B_OWN));
        assertEquals(1, sum(rows, StatRow.DISC));
        assertEquals(1, sum(rows, StatRow.LOGINS));
        assertEquals(0, rec.tracked());
    }

    @Test
    public void aLoginBeforeTheFirstSampleCountsInThatRowWithItsLabels() {
        rec.setOn(true);
        rec.login("a1", T0, false, 5, 2);
        sample(game(1, 0, 0), T0 + 100);
        sample(game(2, 0, 0), T0 + 1100);
        rec.flushAll();
        assertEquals(1, rows.size());
        assertEquals(1, rows.get(0).v[StatRow.LOGINS]);
        assertEquals(StatRow.FARM, rows.get(0).feature);
        assertEquals(5, rows.get(0).map);
    }

    @Test
    public void eventKillsAndAliveMobsParse() {
        assertEquals(4, StatsRecorder.eventKills("Bí ma:3,Ma trơi:1"));
        assertEquals(0, StatsRecorder.eventKills(""));
        assertEquals(-1, StatsRecorder.eventKills(null));
        assertEquals(8, StatsRecorder.aliveMobs("8/10"));
        assertEquals(0, StatsRecorder.aliveMobs(null));
    }

    @Test
    public void turningOffDropsWhatIsOpen() {
        rec.setOn(true);
        sample(game(1, 0, 0), T0);
        sample(game(2, 9, 0), T0 + 1000);
        rec.setOn(false);
        rec.tick(T0 + 120_000);
        rec.flushAll();
        assertTrue(rows.isEmpty());
    }
}
