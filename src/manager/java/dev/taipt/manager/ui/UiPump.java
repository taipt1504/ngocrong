package dev.taipt.manager.ui;

import java.util.concurrent.atomic.AtomicBoolean;

import javax.swing.SwingUtilities;
import javax.swing.Timer;

import dev.taipt.manager.perf.Perf;

/**
 * Batches model changes into Swing updates (docs/design/control-manager.md 2.6): post() from any thread starts a
 * one-shot 33 ms Swing timer unless one is pending, so nothing runs on the Swing thread while nothing changes and at
 * most about 30 updates a second run when everything does. urgent() (an ack, a stop result, a captcha, a lost
 * connection, a broken link) skips the timer and goes straight to invokeLater.
 */
public final class UiPump {
    public static final int DELAY_MS = 33;

    private final Runnable update;
    private final AtomicBoolean scheduled = new AtomicBoolean();
    private volatile long firstPost;

    /** @param update runs on the Swing thread and reads the latest state itself */
    public UiPump(Runnable update) {
        this.update = update;
    }

    public void post() {
        if (scheduled.compareAndSet(false, true)) {
            firstPost = System.nanoTime();
            Timer t = new Timer(DELAY_MS, e -> fire());
            t.setRepeats(false);
            t.start();
        }
    }

    public void urgent() {
        SwingUtilities.invokeLater(update);
    }

    private void fire() {
        scheduled.set(false);
        Perf.record("ui.pump", (System.nanoTime() - firstPost) / 1000L); // probe 17: model change to update
        update.run();
    }

    /** Tests: whether a timer is pending. */
    boolean pending() {
        return scheduled.get();
    }
}
