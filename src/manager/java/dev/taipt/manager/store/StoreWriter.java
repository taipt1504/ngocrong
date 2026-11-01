package dev.taipt.manager.store;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.perf.Perf;

/**
 * The manager's only file writer, thread "manager-io" (docs/design/control-manager.md 2.8): the Swing thread and the
 * core thread hand it writes and never wait. Each file has one slot for its latest write: a newer one replaces a write
 * still waiting (latest wins), and a delay debounces (the group draft, 500 ms after the last edit); saves of groups,
 * accounts and settings go at once. The writes themselves keep ManagerStore's guarantees (temp file then atomic
 * rename, 0600, folder 0700). flush() runs whatever waits, at window close and at exit (shutdown hook).
 */
public final class StoreWriter {
    public interface Write {
        void run() throws IOException;
    }

    private static final StoreWriter SHARED = new StoreWriter("manager-io");

    private final ScheduledExecutorService io;
    private final Map<String, Pending> pending = new HashMap<>();

    private static final class Pending {
        Write write;
        Consumer<IOException> onError;
        ScheduledFuture<?> future;
    }

    StoreWriter(String threadName) {
        io = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, threadName);
            t.setDaemon(true);
            return t;
        });
    }

    public static StoreWriter shared() {
        return SHARED;
    }

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> SHARED.flush(2000), "manager-io-flush"));
    }

    /**
     * Writes file key after delayMs (0: at once), replacing a write of the same key that has not run yet.
     * @param onError called on manager-io when the write fails (null: logged)
     */
    public void submit(String key, long delayMs, Write write, Consumer<IOException> onError) {
        synchronized (pending) {
            Pending p = pending.get(key);
            if (p == null) {
                p = new Pending();
                pending.put(key, p);
            } else if (p.future != null && p.future.cancel(false)) {
                Perf.record("store.coalesced", 1);
            }
            p.write = write;
            p.onError = onError;
            p.future = io.schedule(() -> runPending(key), delayMs, TimeUnit.MILLISECONDS);
        }
    }

    /** A plain task on manager-io, after the ones already queued (slot RMS copies, history appends). */
    public void execute(Runnable task) {
        io.execute(() -> {
            try {
                task.run();
            } catch (Throwable t) {
                ManagerLog.error("lỗi ghi file: " + t);
            }
        });
    }

    private void runPending(String key) {
        Pending p;
        synchronized (pending) {
            p = pending.remove(key);
        }
        if (p == null) return;
        long t0 = Perf.start();
        try {
            p.write.run();
        } catch (IOException e) {
            if (p.onError != null) {
                p.onError.accept(e);
            } else {
                ManagerLog.error("Không lưu được " + key + ": " + e);
            }
        } catch (RuntimeException e) {
            ManagerLog.error("Không lưu được " + key + ": " + e);
        }
        Perf.end("store.write", t0);
    }

    /** Runs every waiting write now and waits for them (and the queued tasks) up to timeoutMs. @return all done */
    public boolean flush(long timeoutMs) {
        List<String> keys;
        synchronized (pending) {
            keys = new ArrayList<>(pending.keySet());
            for (Pending p : pending.values()) {
                if (p.future != null) p.future.cancel(false);
            }
        }
        try {
            io.submit(() -> {
                for (String k : keys) runPending(k);
            }).get(timeoutMs, TimeUnit.MILLISECONDS);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (ExecutionException | TimeoutException | java.util.concurrent.RejectedExecutionException e) {
            return false;
        }
    }

    /** Writes not run yet (tests). */
    int waiting() {
        synchronized (pending) {
            return pending.size();
        }
    }
}
