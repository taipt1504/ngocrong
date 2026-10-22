package hero.manager;

import org.microemu.app.Main;

/**
 * Entry point of manager.jar: starts the HERO emulator unchanged, then attaches the Control Manager to it.
 * Nothing in the emulator source is edited, so a regen of src/hero-emulator keeps working.
 */
public final class Launcher {
    private Launcher() {
    }

    public static void main(String[] args) throws Throwable {
        Main.main(args);
        Main main = Main.instance;
        if (main == null || main.multiScreenPanel == null) {
            return; // headless run, or handed over to an emulator that is already open
        }
        SlotController slots = new SlotController(main.multiScreenPanel);
        slots.start();
    }
}
