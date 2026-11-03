package dev.taipt.manager.stats;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.store.StoreWriter;

/**
 * The recorder, its files and its queries together (docs/design/stats-dashboard.md 3–5): the recorder lives on
 * manager-core (SlotController), its rows and events are appended on manager-io in the order they end, maintenance
 * (rollup, retention) runs on manager-io once at start, whenever the setting changes and at each new day, and queries
 * and exports run on their own thread "manager-stats", never on the Swing thread.
 */
public final class StatsService {
    private final Path accountsDir;
    private final ZoneId zone;
    private final StatsRecorder recorder;
    private final ExecutorService queries = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "manager-stats");
        t.setDaemon(true);
        return t;
    });
    private volatile int keepDays = 30;
    private volatile LocalDate maintainedOn;

    public StatsService(Path accountsDir, ZoneId zone) {
        this.accountsDir = accountsDir;
        this.zone = zone;
        this.recorder = new StatsRecorder(new StatsRecorder.Sink() {
            @Override
            public void rows(String accountId, List<StatRow> rows) {
                Path d = StatsStore.dir(accountsDir, accountId);
                StoreWriter.shared().execute(() -> {
                    try {
                        StatsStore.appendRows(d, rows, zone);
                    } catch (IOException e) {
                        ManagerLog.warn("không ghi được thống kê: " + e);
                    }
                });
            }

            @Override
            public void events(String accountId, List<StatEvent> events) {
                Path d = StatsStore.dir(accountsDir, accountId);
                StoreWriter.shared().execute(() -> {
                    try {
                        StatsStore.appendEvents(d, events, zone);
                    } catch (IOException e) {
                        ManagerLog.warn("không ghi được thống kê: " + e);
                    }
                });
            }
        });
    }

    public StatsRecorder recorder() {
        return recorder;
    }

    public Path accountsDir() {
        return accountsDir;
    }

    public ZoneId zone() {
        return zone;
    }

    /** Settings "Ghi thống kê chơi" and the days kept (any thread). */
    public void configure(boolean on, int days) {
        boolean changed = days != keepDays;
        keepDays = days;
        recorder.setOn(on);
        if (changed || maintainedOn == null) maintain(LocalDate.now(zone));
    }

    /** manager-core's 1 s timer: closes minutes, and once a day rolls up and trims (on manager-io). */
    public void tick(long now) {
        recorder.tick(now);
        LocalDate today = StatsStore.day(now, zone);
        if (!today.equals(maintainedOn)) maintain(today);
    }

    private void maintain(LocalDate today) {
        maintainedOn = today;
        int keep = keepDays;
        StoreWriter.shared().execute(() -> {
            if (!Files.isDirectory(accountsDir)) return;
            try (DirectoryStream<Path> ds = Files.newDirectoryStream(accountsDir)) {
                for (Path a : ds) {
                    Path d = a.resolve("stats");
                    if (Files.isDirectory(d)) StatsStore.maintain(d, today, keep, zone);
                }
            } catch (IOException e) {
                ManagerLog.warn("không gộp được thống kê cũ: " + e);
            }
        });
    }

    public <T> Future<T> submit(java.util.concurrent.Callable<T> task) {
        return queries.submit(task);
    }
}
