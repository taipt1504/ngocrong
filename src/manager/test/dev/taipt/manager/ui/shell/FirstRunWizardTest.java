package dev.taipt.manager.ui.shell;

import static org.junit.Assert.assertEquals;

import javax.swing.JRootPane;

import org.junit.Test;

/** First run (control-manager.md 3.6): three steps, skippable, starting at the first one not done. */
public class FirstRunWizardTest {
    private int accounts;

    private FirstRunWizard wizard() {
        return new FirstRunWizard(new JRootPane(), new FirstRunWizard.Host() {
            public void addAccount() { accounts++; }

            public int accountCount() { return accounts; }

            public void addGroup() { }

            public void loginFirst() { }

            public void tileWindows() { }
        });
    }

    @Test
    public void startsAtTheFirstStepNotDoneAndStaysInRange() {
        FirstRunWizard w = wizard();
        w.start();
        assertEquals("no account yet: add one", 0, w.step());
        w.go(5);
        assertEquals(2, w.step());
        w.go(-1);
        assertEquals(0, w.step());
        w.dismiss();
        accounts = 2;
        w.start();
        assertEquals("accounts exist: on to the group", 1, w.step());
        assertEquals(3, FirstRunWizard.STEPS.length);
    }
}
