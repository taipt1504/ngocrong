package dev.taipt.manager.ui.shell;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.awt.Rectangle;
import java.util.Arrays;
import java.util.Collections;

import org.junit.Test;

public class WindowBoundsTest {
    @Test
    public void parsesWhatItFormats() {
        Rectangle r = new Rectangle(-1200, 40, 1000, 700);
        assertEquals(r, WindowBounds.parse(WindowBounds.format(r), 960, 600));
        assertNull(WindowBounds.parse("1,2,3", 960, 600));
        assertNull(WindowBounds.parse("a,b,c,d", 960, 600));
        assertNull("smaller than the window's minimum", WindowBounds.parse("0,0,500,400", 960, 600));
    }

    @Test
    public void usedOnlyWhereAScreenShowsIt() {
        Rectangle main = new Rectangle(0, 0, 1920, 1080);
        Rectangle left = new Rectangle(-1440, 0, 1440, 900);
        assertTrue(WindowBounds.visible(new Rectangle(100, 100, 1000, 700), Collections.singletonList(main)));
        assertFalse("its monitor is gone", WindowBounds.visible(new Rectangle(-1300, 50, 1000, 700),
            Collections.singletonList(main)));
        assertTrue(WindowBounds.visible(new Rectangle(-1300, 50, 1000, 700), Arrays.asList(main, left)));
        assertFalse("only a sliver on screen", WindowBounds.visible(new Rectangle(1880, 100, 1000, 700),
            Collections.singletonList(main)));
    }
}
