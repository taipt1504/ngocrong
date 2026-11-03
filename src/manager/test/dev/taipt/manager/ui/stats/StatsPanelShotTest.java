package dev.taipt.manager.ui.stats;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Component;
import java.awt.Container;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import org.junit.Assume;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModProfile;
import dev.taipt.manager.perf.StatsFixture;
import dev.taipt.manager.stats.StatsQuery;
import dev.taipt.manager.stats.StatsService;
import dev.taipt.manager.ui.Theme;

/**
 * Paints the Thống kê page from made-up data (perf.StatsFixture: 3 fake accounts "TK n", 35 days, a throw-away
 * folder) at 960 and 1600 px wide in light and dark, and checks no card runs past the page. With NRO_STATS_SHOTS=<dir>
 * the images are written there to look at (then deleted, never committed); without it they stay in memory.
 */
public class StatsPanelShotTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private static final ZoneId Z = ZoneId.systemDefault();

    @Test
    public void paintsEveryRangeInBothThemesWithinThePage() throws Exception {
        Assume.assumeFalse(GraphicsEnvironment.isHeadless());
        Path accounts = tmp.getRoot().toPath();
        List<String> ids = Arrays.asList("fake1", "fake2", "fake3");
        LocalDate today = LocalDate.now(Z);
        StatsFixture.write(accounts, ids, today, 35, Z, 7L);
        List<Account> list = new ArrayList<>();
        for (int i = 0; i < ids.size(); i++) {
            list.add(new Account(ids.get(i), "TK " + (i + 1), "tkgia" + i, "matkhaugia", "Giả lập", 0, "", "", "g1"));
        }
        StatsService service = new StatsService(accounts, Z);
        String out = System.getenv("NRO_STATS_SHOTS");
        Path dir = out != null && !out.isEmpty() ? Paths.get(out) : null;
        if (dir != null) Files.createDirectories(dir);
        int[] k = {0};
        for (boolean dark : new boolean[] {false, true}) {
            SwingUtilities.invokeAndWait(() -> Theme.setDark(dark));
            for (int width : new int[] {960, 1600}) {
                for (int range : new int[] {0, 1, 2}) {
                    for (boolean on : range == 1 && width == 960 ? new boolean[] {true, false} : new boolean[] {true}) {
                        BufferedImage[] img = new BufferedImage[1];
                        SwingUtilities.invokeAndWait(() -> {
                            try {
                                img[0] = shot(service, list, width, range, on);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        });
                        if (dir != null) {
                            ImageIO.write(img[0], "png", dir.resolve(String.format("%s-%d-%s%s.png", dark ? "dark" : "light",
                                width, StatsPanel.RANGES[range].replace(' ', '-'), on ? "" : "-off")).toFile());
                        }
                        k[0]++;
                    }
                }
            }
        }
        SwingUtilities.invokeAndWait(() -> Theme.setDark(false));
        assertEquals(14, k[0]);
    }

    private static BufferedImage shot(StatsService service, List<Account> list, int width, int range, boolean on)
        throws Exception {
        StatsPanel p = new StatsPanel(new StatsPanel.Host() {
            @Override
            public StatsService stats() {
                return service;
            }

            @Override
            public List<Account> accounts() {
                return list;
            }

            @Override
            public List<ModProfile> profiles() {
                return Collections.singletonList(new ModProfile("g1", "Nhóm farm", Collections.<String, String>emptyMap()));
            }

            @Override
            public boolean recording() {
                return on;
            }

            @Override
            public void openSettings() {
            }

            @Override
            public void saved(String message) {
            }
        }, Z);
        p.selectRange(range);
        StatsQuery.Filter f = p.filter();
        assertEquals(3, f.accounts.size());
        StatsQuery.StatsView v = StatsQuery.run(service.accountsDir(), f, Z);
        if (range > 0) assertFalse(v.empty()); // today may hold nothing yet (early morning): the empty state
        p.show(v, Arrays.asList("TK 1", "TK 2", "TK 3"));
        p.setRecordingShown(on);
        JFrame frame = new JFrame();
        frame.setUndecorated(true);
        frame.add(p);
        frame.pack();
        frame.setSize(width, 3000);
        frame.validate();
        int h = Math.min(3000, p.contentHeight() + p.headHeight() + 8);
        frame.setSize(width, h);
        frame.validate();
        assertWithin(p, p.getWidth());
        BufferedImage img = new BufferedImage(width, h, BufferedImage.TYPE_INT_RGB);
        java.awt.Graphics2D g = img.createGraphics();
        p.paint(g);
        g.dispose();
        frame.dispose();
        return img;
    }

    /** No card, tile or table runs past the page's right edge (no horizontal scroll). */
    private static void assertWithin(Container c, int width) {
        for (Component x : c.getComponents()) {
            if (!x.isVisible()) continue;
            Rectangle r = SwingUtilities.convertRectangle(x.getParent(), x.getBounds(), null);
            if (x instanceof ChartCard || x instanceof javax.swing.JTabbedPane) {
                Rectangle inPage = SwingUtilities.convertRectangle(x.getParent(), x.getBounds(),
                    SwingUtilities.getAncestorOfClass(StatsPanel.class, x));
                assertTrue(x.getClass().getSimpleName() + " ends at " + (inPage.x + inPage.width) + " > " + width,
                    inPage.x + inPage.width <= width);
            }
            if (r.width > 0 && x instanceof Container) assertWithin((Container) x, width);
        }
    }
}
