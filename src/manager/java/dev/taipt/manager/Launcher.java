package dev.taipt.manager;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import org.microemu.app.Config;
import org.microemu.app.Main;

import dev.taipt.manager.mod.SkillNames;
import dev.taipt.manager.slot.LoginOrchestrator;
import dev.taipt.manager.slot.SlotController;
import dev.taipt.manager.store.ManagerStore;
import dev.taipt.manager.store.MapNames;
import dev.taipt.manager.ui.ManagerWindow;

/**
 * Entry point of manager.jar: starts the TaiPT.DEV emulator unchanged, then attaches the Control Manager to it.
 * Nothing in the emulator source is edited, so a regen of src/taipt-emulator keeps working.
 *
 * The game jar given on the command line is not loaded into slot 1 as the plain emulator does: the manager loads
 * it into a slot when an account logs in.
 */
public final class Launcher {
    private Launcher() {
    }

    public static void main(String[] args) throws Throwable {
        dev.taipt.manager.perf.Perf.install();
        String gameJar = "";
        List<String> emulatorArgs = new ArrayList<>();
        for (String a : args) {
            if (gameJar.isEmpty() && a.toLowerCase().endsWith(".jar")) {
                gameJar = new java.io.File(a).getAbsolutePath();
            } else {
                emulatorArgs.add(a);
            }
        }
        Main.main(emulatorArgs.toArray(new String[0]));
        Main main = Main.instance;
        if (main == null || main.multiScreenPanel == null) {
            return; // headless run, or handed over to an emulator that is already open
        }

        Path dir = Config.getConfigPath().toPath().resolve("manager");
        if (dev.taipt.manager.perf.PerfRun.active()) {
            dev.taipt.manager.perf.PerfRun.prepare(dir, gameJar); // fake accounts in a throw-away home, stub game only
        }
        SkillNames.init(dir);
        MapNames.init(dir);
        dev.taipt.manager.store.MobNames.init(dir);
        dev.taipt.manager.store.ItemNames.init(dir);
        dev.taipt.manager.store.ItemIcons.init(dir);
        dev.taipt.manager.store.BossNames.init(dir);
        SlotController slots = new SlotController(main.multiScreenPanel, gameJar);
        dev.taipt.manager.store.IconHarvest.start(Config.getConfigPath().toPath(), slots.effectiveGameJar());
        LoginOrchestrator loginAll = new LoginOrchestrator(slots);
        SwingUtilities.invokeLater(() -> {
            dev.taipt.manager.ui.Theme.install(dir); // the emulator window is restyled too
            ManagerWindow window = new ManagerWindow(new ManagerStore(dir), dir, slots, loginAll);
            JMenu menu = new JMenu("Control Manager");
            JMenuItem open = new JMenuItem("Mở Control Manager");
            open.addActionListener(e -> {
                window.setVisible(true);
                window.toFront();
            });
            menu.add(open);
            JMenuBar bar = main.getJMenuBar();
            bar.add(menu);
            bar.revalidate();
            if (!window.boundsRestored()) window.setLocationRelativeTo(main); // else where it was last time
            window.setVisible(true);
            if (dev.taipt.manager.perf.Perf.ON) { // M7: java start to a usable manager window
                long ms = System.currentTimeMillis() - java.lang.management.ManagementFactory.getRuntimeMXBean().getStartTime();
                dev.taipt.manager.perf.Perf.record("startup", ms * 1000L);
                System.out.println("[perf] startup " + ms + " ms");
            }
            if (dev.taipt.manager.perf.PerfRun.active()) dev.taipt.manager.perf.PerfRun.start(window, slots, dir);
            if (slots.effectiveGameJar().isEmpty()) {
                ManagerLog.warn("Chưa có file game: mở Cài đặt để chọn file .jar.");
            }
        });
        slots.start();
    }
}
