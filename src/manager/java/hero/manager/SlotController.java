package hero.manager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.SwingUtilities;

import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.MultiScreenPanel;

/**
 * Watches the emulator slots and drives the game in them.
 *
 * Polls once a second: slot list and emulator state are read on the Swing thread, the game snapshot (reflection, may
 * block on the slot classloader) on the poll thread. Reading state sends nothing to the game server.
 */
public final class SlotController {
    public interface Listener {
        /** Called on the Swing thread with every slot, ordered by slot id. */
        void onSlots(List<SlotInfo> slots);
    }

    private static final class Raw {
        final int id;
        final SlotInfo.Emu emu;
        final ClassLoader loader;

        Raw(int id, SlotInfo.Emu emu, ClassLoader loader) {
            this.id = id;
            this.emu = emu;
            this.loader = loader;
        }
    }

    private final MultiScreenPanel screens;
    private final Map<Integer, GameLink> links = new HashMap<>();
    private final Map<Integer, SlotInfo> last = new HashMap<>();
    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private final ScheduledExecutorService poller = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = new Thread(r, "manager-poll");
        t.setDaemon(true);
        return t;
    });
    private volatile List<SlotInfo> current = Collections.emptyList();

    public SlotController(MultiScreenPanel screens) {
        this.screens = screens;
    }

    public void start() {
        poller.scheduleWithFixedDelay(this::pollSafely, 0, 1, TimeUnit.SECONDS);
    }

    public void addListener(Listener l) {
        listeners.add(l);
    }

    public List<SlotInfo> slots() {
        return current;
    }

    private void pollSafely() {
        try {
            poll();
        } catch (Throwable t) {
            ManagerLog.error("poll failed: " + t);
        }
    }

    private void poll() throws Exception {
        List<Raw> raws = new ArrayList<>();
        SwingUtilities.invokeAndWait(() -> {
            for (EmulatorSlotPanel p : screens.getAllSlots()) {
                raws.add(new Raw(p.getSlotId(), SlotInfo.Emu.valueOf(p.getCurrentState().name()), p.slotClassLoader));
            }
        });

        List<SlotInfo> infos = new ArrayList<>();
        for (Raw r : raws) {
            Map<String, String> snap = null;
            if (r.emu == SlotInfo.Emu.RUNNING) {
                snap = links.computeIfAbsent(r.id, k -> new GameLink()).snapshot(r.loader);
            }
            SlotInfo info = new SlotInfo(r.id, r.emu, snap);
            if (!info.equals(last.get(r.id))) {
                ManagerLog.info(info.summary());
                last.put(r.id, info);
            }
            infos.add(info);
        }
        current = Collections.unmodifiableList(infos);
        List<SlotInfo> snapshot = current;
        SwingUtilities.invokeLater(() -> {
            for (Listener l : listeners) {
                l.onSlots(snapshot);
            }
        });
    }
}
