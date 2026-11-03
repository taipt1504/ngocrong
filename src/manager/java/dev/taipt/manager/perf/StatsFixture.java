package dev.taipt.manager.perf;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import dev.taipt.manager.stats.StatEvent;
import dev.taipt.manager.stats.StatRow;
import dev.taipt.manager.stats.StatsStore;

/**
 * Made-up play statistics for looking at the Thống kê page offline (docs/design/stats-dashboard.md 6): days of minute
 * rows and events for fake accounts, written through StatsStore like the recorder's, then rolled up and trimmed as
 * maintenance would. Seeded, so two runs give the same pictures. Only for a throw-away home (PerfShots, tests).
 */
public final class StatsFixture {
    private static final int[] MAPS = {5, 12, 27, 105};
    private static final String[] BOSSES = {"Bí ma", "Ma trơi", "Dơi"};

    private StatsFixture() {
    }

    /** Writes `days` days up to today for each account id, with gaps (days not played) and two combat variants. */
    public static void write(Path accountsDir, List<String> accounts, LocalDate today, int days, ZoneId z, long seed)
        throws IOException {
        Random rnd = new Random(seed);
        for (int a = 0; a < accounts.size(); a++) {
            Path dir = StatsStore.dir(accountsDir, accounts.get(a));
            for (LocalDate d = today.minusDays(days - 1L); !d.isAfter(today); d = d.plusDays(1)) {
                if (rnd.nextInt(10) == 0) continue; // a day off
                List<StatRow> rows = new ArrayList<>();
                List<StatEvent> ev = new ArrayList<>();
                int sessions = 1 + rnd.nextInt(3);
                for (int s = 0; s < sessions; s++) {
                    int startHour = 6 + rnd.nextInt(16);
                    int minutes = 30 + rnd.nextInt(150);
                    long t0 = d.atTime(startHour, rnd.nextInt(60)).atZone(z).toInstant().toEpochMilli();
                    if (d.equals(today) && t0 + minutes * 60_000L > System.currentTimeMillis()) continue;
                    int map = MAPS[rnd.nextInt(MAPS.length)];
                    int zone = rnd.nextInt(8);
                    String feature = rnd.nextInt(5) == 0 ? StatRow.EVENT : rnd.nextInt(8) == 0 ? StatRow.IDLE : StatRow.FARM;
                    String variant = rnd.nextBoolean() ? "A" : "B";
                    double crowd = 1 + rnd.nextInt(6);
                    ev.add(new StatEvent(t0, s == 0 ? StatEvent.LOGIN : StatEvent.RELOGIN, map, zone, 0, ""));
                    for (int m = 0; m < minutes; m++) {
                        long t = t0 + m * 60_000L;
                        StatRow r = new StatRow(t, map, zone, feature, variant);
                        r.v[StatRow.MS] = 60_000;
                        if (m == 0) r.v[StatRow.LOGINS] = 1;
                        long mobs = Math.max(1, 9 - (long) crowd + rnd.nextInt(3));
                        r.v[StatRow.MOB_MS] = mobs * 60_000;
                        r.v[StatRow.PLAYER_MS] = (long) (crowd * 60_000);
                        r.v[StatRow.FPS_MS] = (25 + rnd.nextInt(6)) * 60_000L;
                        if (feature.equals(StatRow.FARM)) {
                            long atk = 40 + rnd.nextInt(20);
                            long landed = (long) (atk * ("A".equals(variant) ? 0.78 : 0.70) * (1 - crowd / 20));
                            r.v[StatRow.ATK] = atk;
                            r.v[StatRow.LANDED] = landed;
                            r.v[StatRow.WASTED] = atk - landed;
                            r.v[StatRow.W_LOW] = (atk - landed) / 2;
                            r.v[StatRow.W_CONT] = (long) ((atk - landed) * crowd / 10);
                            r.v[StatRow.KILLS] = landed / 4;
                            r.v[StatRow.LAST_HITS] = landed / 5;
                            r.v[StatRow.TN] = landed * (900 + map * 10L) + rnd.nextInt(500);
                            r.v[StatRow.SM] = r.v[StatRow.TN];
                            r.v[StatRow.T_ATTACK] = 21_000 + rnd.nextInt(6000);
                            r.v[StatRow.T_COOLDOWN] = 14_000 + rnd.nextInt(4000);
                            r.v[StatRow.T_RESPAWN] = 9_000 + (long) (crowd * 1500);
                            r.v[StatRow.T_TRAVEL] = 6_000 + rnd.nextInt(2000);
                            r.v[StatRow.T_PICK] = 3_000;
                            r.v[StatRow.T_HOP] = rnd.nextInt(20) == 0 ? 8_000 : 500;
                            r.v[StatRow.T_RECOVER] = rnd.nextInt(30) == 0 ? 5_000 : 0;
                            long used = 0;
                            for (int c = StatRow.T_FIRST; c <= StatRow.T_LAST; c++) used += r.v[c];
                            r.v[StatRow.T_OTHER] = Math.max(0, 60_000 - used);
                            r.v[StatRow.PICKS] = rnd.nextInt(3);
                            if (rnd.nextInt(6) == 0) {
                                ev.add(new StatEvent(t + 20_000, StatEvent.PICK, map, -1, 1 + rnd.nextInt(3),
                                    String.valueOf(new int[] {457, 380, 13, 76}[rnd.nextInt(4)])));
                            }
                        } else if (feature.equals(StatRow.EVENT)) {
                            r.v[StatRow.TN] = 2000 + rnd.nextInt(3000);
                            r.v[StatRow.T_HOP] = 18_000;
                            r.v[StatRow.T_TRAVEL] = 15_000;
                            r.v[StatRow.T_ATTACK] = 12_000;
                            r.v[StatRow.T_OTHER] = 15_000;
                            if (rnd.nextInt(12) == 0) {
                                r.v[StatRow.B_FOUND]++;
                                r.v[StatRow.EV_KILLS]++;
                                r.v[StatRow.B_KILLED]++;
                                boolean ours = rnd.nextInt(3) > 0;
                                if (ours) r.v[StatRow.B_OWN]++;
                                ev.add(new StatEvent(t + 30_000, StatEvent.BOSS, map, zone, ours ? 1 : 0,
                                    BOSSES[rnd.nextInt(BOSSES.length)]));
                            }
                        }
                        if (rnd.nextInt(400) == 0) {
                            r.v[StatRow.DEATHS]++;
                            ev.add(new StatEvent(t + 10_000, StatEvent.DEATH, map, zone, 0, ""));
                        }
                        if (rnd.nextInt(30) == 0) r.v[StatRow.ZONE_CH]++;
                        rows.add(r);
                    }
                    long end = t0 + minutes * 60_000L;
                    if (rnd.nextInt(4) == 0) {
                        rows.get(rows.size() - 1).v[StatRow.DISC]++;
                        ev.add(new StatEvent(end, StatEvent.DISCONNECT, map, zone, 0, ""));
                    } else {
                        ev.add(new StatEvent(end, StatEvent.LOGOUT, map, zone, 0, ""));
                    }
                }
                rows.sort((p, q) -> Long.compare(p.t, q.t));
                ev.sort((p, q) -> Long.compare(p.at, q.at));
                StatsStore.appendRows(dir, rows, z);
                StatsStore.appendEvents(dir, ev, z);
            }
            StatsStore.maintain(dir, today, 30, z);
        }
    }
}
