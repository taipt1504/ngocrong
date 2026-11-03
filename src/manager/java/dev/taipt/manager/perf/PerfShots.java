package dev.taipt.manager.perf;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.SlotController;
import dev.taipt.manager.ui.ManagerWindow;

/**
 * Screenshots of the manager window for checking a layout (docs/design/control-manager.md 5, "ảnh chụp offline"):
 * with -Dnro.perf.shots=<dir> next to -Dnro.perf.run=N, the stub run of PerfRun (same guards: stub game, fake accounts
 * in an empty throw-away home) logs in half the accounts, then paints the manager window only (its root pane into an
 * image, never the desktop) for each scene in light and dark and writes <dir>/<theme>-<nn>-<scene>.png. Nothing to
 * commit: the files are for looking at, then deleting.
 */
final class PerfShots {
    static final String[] SCENES = {"overview", "overview-table", "drawer", "accounts", "accounts-bulk", "groups",
        "events", "settings", "palette", "keys", "wizard", "privacy", "bands", "start", "alert", "settings-view", "stats"};

    private PerfShots() {
    }

    static boolean wanted() {
        return !System.getProperty("nro.perf.shots", "").isEmpty();
    }

    static void run(ManagerWindow window, SlotController slots) throws Exception {
        Path dir = Paths.get(System.getProperty("nro.perf.shots"));
        Files.createDirectories(dir);
        Thread.sleep(2000);
        int n = PerfRun.SLOTS;
        for (int i = 1; i <= Math.max(1, n - n / 3); i++) { // a few stay out: the "not logged in" rows and cards
            slots.login(new Account("perf" + i, "TK " + i, "tkgia" + i, "matkhaugia", "Giả lập", 0, "", "", "perf"));
        }
        long end = System.currentTimeMillis() + 60_000;
        while (System.currentTimeMillis() < end) {
            int in = 0;
            for (int i = 1; i <= n; i++) {
                if (slots.session("perf" + i).state == AccountSession.State.IN_GAME) in++;
            }
            if (in >= Math.max(1, n - n / 3)) break;
            Thread.sleep(100);
        }
        Thread.sleep(1500);
        int k = 0;
        for (String theme : new String[] {"light", "dark"}) {
            boolean dark = theme.equals("dark");
            edt(() -> window.perfTheme(dark));
            Thread.sleep(300);
            for (String scene : SCENES) {
                edt(() -> window.perfScene(scene));
                Thread.sleep(500);
                BufferedImage[] img = new BufferedImage[1];
                edt(() -> img[0] = paint(window));
                ImageIO.write(img[0], "png", dir.resolve(String.format("%s-%02d-%s.png", theme, ++k, scene)).toFile());
            }
        }
        System.out.println("[perf] shots " + k + " in " + dir.toAbsolutePath());
    }

    private static BufferedImage paint(ManagerWindow w) {
        javax.swing.JRootPane root = w.getRootPane();
        root.validate();
        BufferedImage img = new BufferedImage(root.getWidth(), root.getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        root.paint(g);
        g.dispose();
        return img;
    }

    private static void edt(Runnable r) throws Exception {
        java.util.concurrent.FutureTask<Void> f = new java.util.concurrent.FutureTask<>(r, null);
        SwingUtilities.invokeLater(f);
        f.get();
    }
}
