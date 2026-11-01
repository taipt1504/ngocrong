package dev.taipt.manager.link;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.SwingUtilities;

import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.MultiScreenPanel;
import org.microemu.app.ui.swing.SlotStateListener;

import dev.taipt.manager.slot.SlotInfo;

/**
 * The emulator's slots as the manager sees them, pushed by the emulator (SlotStateListener) instead of read through
 * invokeAndWait (docs/design/control-manager.md 2.2). The listener runs on the Swing thread and only swaps in a new
 * immutable table and tells the core thread; any thread reads table() without a lock.
 */
public final class SlotRegistry implements SlotStateListener {
    /** One slot: id, emulator state, MIDlet class loader (null when none), shown on screen. Immutable. */
    public static final class Entry {
        public final int id;
        public final SlotInfo.Emu emu;
        public final ClassLoader loader;
        public final boolean shown;

        Entry(int id, SlotInfo.Emu emu, ClassLoader loader, boolean shown) {
            this.id = id;
            this.emu = emu;
            this.loader = loader;
            this.shown = shown;
        }
    }

    private volatile List<Entry> table = Collections.emptyList();
    private final Runnable changed;

    /** @param changed told after every change, on the Swing thread: must return at once (hand over to core) */
    public SlotRegistry(Runnable changed) {
        this.changed = changed;
    }

    /** Starts listening and reads the slots that exist already, both on the Swing thread (no wait here). */
    public void attach(MultiScreenPanel screens) {
        SwingUtilities.invokeLater(() -> {
            screens.stateListeners.add(this);
            List<Entry> t = new ArrayList<>();
            for (EmulatorSlotPanel p : screens.getAllSlots()) {
                t.add(new Entry(p.getSlotId(), emu(p.getCurrentState()), p.slotClassLoader, p.isShowing()));
            }
            table = Collections.unmodifiableList(t);
            changed.run();
        });
    }

    /** The slots in id order. */
    public List<Entry> table() {
        return table;
    }

    public Entry get(int id) {
        for (Entry e : table) {
            if (e.id == id) return e;
        }
        return null;
    }

    @Override
    public void onState(int slot, EmulatorSlotPanel.State state, ClassLoader loader) {
        Entry old = get(slot);
        put(new Entry(slot, emu(state), state == EmulatorSlotPanel.State.EMPTY ? null : loader,
            old != null && old.shown));
    }

    @Override
    public void onVisibility(int slot, boolean shown) {
        Entry old = get(slot);
        if (old != null && old.shown != shown) put(new Entry(slot, old.emu, old.loader, shown));
    }

    @Override
    public void onRemoved(int slot) {
        List<Entry> t = new ArrayList<>(table);
        if (t.removeIf(e -> e.id == slot)) {
            table = Collections.unmodifiableList(t);
            changed.run();
        }
    }

    /** Test seam and listener body: replaces (or adds) one slot's entry. */
    void put(Entry e) {
        List<Entry> t = new ArrayList<>(table);
        t.removeIf(x -> x.id == e.id);
        int i = 0;
        while (i < t.size() && t.get(i).id < e.id) i++;
        t.add(i, e);
        table = Collections.unmodifiableList(t);
        changed.run();
    }

    private static SlotInfo.Emu emu(EmulatorSlotPanel.State s) {
        return SlotInfo.Emu.valueOf(s.name());
    }
}
