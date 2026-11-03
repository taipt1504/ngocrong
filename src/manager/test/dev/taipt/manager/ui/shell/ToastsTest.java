package dev.taipt.manager.ui.shell;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collections;

import javax.swing.JRootPane;

import org.junit.After;
import org.junit.Test;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.ui.Privacy;

/** A toast is drawn text too: privacy mode masks the names in it (control-manager.md 7.6). */
public class ToastsTest {
    @After
    public void off() {
        Privacy.setOn(false);
    }

    @Test
    public void privacyMasksNames() {
        Privacy.learn(Arrays.asList(new Account("a", "Farm 1", "login1", "pw", "s", 0, "", "")),
            Collections.singleton("Goku123"));
        Toasts t = new Toasts(new JRootPane());
        t.show("Farm 1 (Goku123) đã đổi khu");
        assertEquals("Farm 1 (Goku123) đã đổi khu", t.text());
        Privacy.setOn(true);
        t.show("Farm 1 (Goku123) đã đổi khu");
        assertEquals("TK 1 (•••) đã đổi khu", t.text());
    }
}
