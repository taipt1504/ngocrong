package dev.taipt.manager.ui.groups;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class UndoStackTest {
    @Test
    public void undoRedoWalkTheEdits() {
        UndoStack<String> u = new UndoStack<>(10);
        u.edited("v0", "farm", 0);
        u.edited("v1", "tg", 5000);
        assertEquals("v1", u.undo("v2"));
        assertEquals("v0", u.undo("v1"));
        assertNull(u.undo("v0"));
        assertEquals("v1", u.redo("v0"));
        assertEquals("v2", u.redo("v1"));
        assertFalse(u.canRedo());
    }

    @Test
    public void quickEditsOfTheSameKeyMergeIntoOneStep() {
        UndoStack<String> u = new UndoStack<>(10);
        u.edited("tg=40", "tg", 0);
        u.edited("tg=41", "tg", 300); // spinner steps
        u.edited("tg=42", "tg", 600);
        assertEquals("tg=40", u.undo("tg=43"));
        assertFalse(u.canUndo());
        u.edited("a", "tg", 0);
        u.edited("b", "tg", 5000); // same key, much later: a step of its own
        assertEquals("b", u.undo("c"));
        assertTrue(u.canUndo());
    }

    @Test
    public void aNewEditDropsRedoAndTheLimitDropsTheOldest() {
        UndoStack<Integer> u = new UndoStack<>(3);
        for (int i = 0; i < 5; i++) u.edited(i, "k" + i, i * 10_000L);
        assertEquals(Integer.valueOf(4), u.undo(5));
        u.edited(9, "x", 100_000);
        assertFalse(u.canRedo());
        assertEquals(Integer.valueOf(9), u.undo(10));
        assertEquals(Integer.valueOf(3), u.undo(9));
        assertEquals(Integer.valueOf(2), u.undo(3));
        assertNull(u.undo(2)); // 0 and 1 fell off
        u.clear();
        assertFalse(u.canUndo());
    }
}
