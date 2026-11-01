package dev.taipt.manager.slot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;

/**
 * "Log in all": one account at a time, a pause between two accounts, optional stop on the first failure.
 * An account that fails is never retried; accounts already in game or logging in are skipped.
 */
public final class LoginOrchestrator {
    public interface Listener {
        /** Called on the orchestrator thread whenever the queue changes. */
        void onQueue(LoginOrchestrator o);
    }

    /** Upper bound for one account; SlotController's own timeouts end a login well before this. */
    private static final long ACCOUNT_TIMEOUT_MS = 150_000;

    private final LoginTarget target;
    private final long pollMs;
    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private volatile Thread thread;
    private volatile boolean stopRequested;
    private volatile Set<String> queued = Collections.emptySet();
    private volatile int done;
    private volatile int total;
    private volatile String waitingFor = "";

    public LoginOrchestrator(LoginTarget target) {
        this(target, 300);
    }

    LoginOrchestrator(LoginTarget target, long pollMs) {
        this.target = target;
        this.pollMs = pollMs;
    }

    private final Object wake = new Object();

    /** The controller published new sessions (any thread): the account being waited for is looked at now. */
    public void sessionsChanged() {
        synchronized (wake) {
            wake.notifyAll();
        }
    }

    public void addListener(Listener l) {
        listeners.add(l);
    }

    public boolean running() {
        return thread != null;
    }

    /** Ids still waiting their turn. */
    public Set<String> queued() {
        return queued;
    }

    public int done() {
        return done;
    }

    public int total() {
        return total;
    }

    /** Label of the next account while pausing between two accounts, else "". */
    public String waitingFor() {
        return waitingFor;
    }

    /** @return false when a run is already going */
    public synchronized boolean start(List<Account> accounts, long gapMs, boolean stopOnError) {
        if (thread != null) {
            return false;
        }
        List<Account> list = new ArrayList<>(accounts);
        Set<String> ids = new LinkedHashSet<>();
        for (Account a : list) {
            ids.add(a.id);
        }
        queued = Collections.unmodifiableSet(ids);
        done = 0;
        total = list.size();
        stopRequested = false;
        thread = new Thread(() -> run(list, gapMs, stopOnError), "manager-login-all");
        thread.setDaemon(true);
        ManagerLog.info("Bắt đầu đăng nhập " + total + " tài khoản, giãn cách " + gapMs / 1000 + " s.");
        thread.start();
        notifyListeners();
        return true;
    }

    /** Stops after the account being logged in now; that one is not cancelled. */
    public void stop() {
        stopRequested = true;
        Thread t = thread;
        if (t != null) {
            t.interrupt();
        }
    }

    /** Waits for the run to end; for tests. */
    void join() throws InterruptedException {
        Thread t = thread;
        if (t != null) {
            t.join();
        }
    }

    private void run(List<Account> list, long gapMs, boolean stopOnError) {
        boolean stoppedOnError = false;
        try {
            for (int i = 0; i < list.size() && !stopRequested; i++) {
                Account a = list.get(i);
                dequeue(a.id);
                AccountSession before = target.session(a.id);
                if (before.state == AccountSession.State.IN_GAME || before.state.busy()) {
                    ManagerLog.info(a, "đã " + before.state.label.toLowerCase() + ", bỏ qua.");
                    done++;
                    notifyListeners();
                    continue;
                }

                target.login(a);
                AccountSession result = await(a, before.attempt);
                done++;
                notifyListeners();
                if (result == null) {
                    break; // stopped while waiting
                }
                if (result.state == AccountSession.State.FAILED && stopOnError) {
                    ManagerLog.warn("Dừng hàng đợi vì " + a.label + " lỗi.");
                    stoppedOnError = true;
                    break;
                }
                if (i + 1 < list.size() && !stopRequested) {
                    waitingFor = list.get(i + 1).label;
                    notifyListeners();
                    Thread.sleep(gapMs);
                    waitingFor = "";
                }
            }
        } catch (InterruptedException e) {
            // stop() during the pause
        } finally {
            int left = queued.size();
            queued = Collections.emptySet();
            waitingFor = "";
            thread = null;
            if (stopRequested) {
                ManagerLog.warn("Đã dừng hàng đợi." + (left > 0 ? " " + left + " tài khoản chưa chạy." : ""));
            } else if (!stoppedOnError) {
                ManagerLog.ok("Hàng đợi xong.");
            }
            notifyListeners();
        }
    }

    /** @return the finished attempt, or null when stopped */
    private AccountSession await(Account a, int attemptBefore) throws InterruptedException {
        long end = System.currentTimeMillis() + ACCOUNT_TIMEOUT_MS;
        while (true) {
            AccountSession s = target.session(a.id);
            if (s.attempt > attemptBefore && !s.state.busy()) {
                return s;
            }
            if (System.currentTimeMillis() > end) {
                ManagerLog.error(a, "không có kết quả sau " + ACCOUNT_TIMEOUT_MS / 1000 + " s.");
                return new AccountSession(AccountSession.State.FAILED, 0, "", "", "timeout", s.attempt);
            }
            try {
                synchronized (wake) {
                    wake.wait(pollMs); // woken by sessionsChanged() as soon as the controller publishes
                }
            } catch (InterruptedException e) {
                if (stopRequested) {
                    return null;
                }
                throw e;
            }
        }
    }

    private void dequeue(String id) {
        Set<String> next = new LinkedHashSet<>(queued);
        next.remove(id);
        queued = Collections.unmodifiableSet(next);
        notifyListeners();
    }

    private void notifyListeners() {
        for (Listener l : listeners) {
            l.onQueue(this);
        }
    }
}
