package dev.taipt.manager.ui.groups;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Undo and redo of a group being edited (docs/design/control-manager.md 3.3): the state before each edit since the
 * last save. Edits of the same thing in quick succession (spinner steps, typing) merge into one step. Cleared on save
 * and on switching groups. Swing thread only.
 */
public final class UndoStack<S> {
    public static final long MERGE_MS = 1000;
    private final Deque<S> undo = new ArrayDeque<>();
    private final Deque<S> redo = new ArrayDeque<>();
    private final int limit;
    private String lastWhat = "";
    private long lastAt;

    public UndoStack(int limit) {
        this.limit = limit;
    }

    /**
     * Records the state before an edit.
     * @param what what the edit touched (a key); the same within MERGE_MS of the last keeps one step
     * @param now  ms clock (tests pass their own)
     */
    public void edited(S before, String what, long now) {
        redo.clear();
        boolean merge = !undo.isEmpty() && what != null && !what.isEmpty() && what.equals(lastWhat)
            && now - lastAt < MERGE_MS;
        lastWhat = what != null ? what : "";
        lastAt = now;
        if (merge) return;
        undo.push(before);
        while (undo.size() > limit) undo.removeLast();
    }

    /** @param current the state now (goes to redo) @return the state to restore, or null */
    public S undo(S current) {
        if (undo.isEmpty()) return null;
        redo.push(current);
        lastWhat = "";
        return undo.pop();
    }

    public S redo(S current) {
        if (redo.isEmpty()) return null;
        undo.push(current);
        lastWhat = "";
        return redo.pop();
    }

    public boolean canUndo() {
        return !undo.isEmpty();
    }

    public boolean canRedo() {
        return !redo.isEmpty();
    }

    public void clear() {
        undo.clear();
        redo.clear();
        lastWhat = "";
    }
}
