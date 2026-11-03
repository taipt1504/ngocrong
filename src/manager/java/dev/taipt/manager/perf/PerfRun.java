package dev.taipt.manager.perf;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;

import dev.taipt.manager.Settings;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.mod.ModProfile;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.SlotController;
import dev.taipt.manager.store.ManagerStore;
import dev.taipt.manager.ui.ManagerWindow;

/**
 * The offline bench (docs/design/control-manager.md 1.4), run in process when the JVM has -Dnro.perf=true and
 * -Dnro.perf.run=N. Only with the stub game (tools/perf/stub, build/libs/perfstub.jar) in a throw-away home: prepare()
 * writes N fake accounts "TK 1".."TK N" (fake user, password and server "Giả lập") and one mod group, then run() logs
 * them all in, idles, saves and applies the group 50 times, stops and resumes everything 20 times (when the manager
 * has stop all), types in the feature search and imports 2 000 fake icons. It prints the probe table, appends it to
 * -Dnro.perf.out when set, and exits the JVM. No control socket: everything is called in process.
 *
 * Never point this at a real home or a real game: it refuses a game jar that is not the stub.
 */
public final class PerfRun {
    public static final int SLOTS = Integer.getInteger("nro.perf.run", 0);
    private static final String SERVER = "Giả lập";
    /** Bool keys flipped by the apply phase: display keys of the hook, no resource spending, inside the mechanics. */
    private static final String[] FLIP = {"anquai", "anitem", "xdh", "view2", "view3", "view4", "fx"};

    private PerfRun() {
    }

    public static boolean active() {
        return Perf.ON && SLOTS > 0;
    }

    /** Writes the fake accounts, group and settings into the (throw-away) manager folder before the window reads it. */
    public static void prepare(Path managerDir, String gameJar) throws IOException {
        if (!gameJar.endsWith("perfstub.jar") && !gameJar.endsWith("perfstub-api1.jar")) {
            throw new IllegalStateException("nro.perf.run needs the stub game (build/libs/perfstub.jar), not " + gameJar);
        }
        String home = System.getProperty("user.home", "");
        if (!managerDir.toAbsolutePath().startsWith(home) || Files.exists(managerDir.resolve("accounts.properties"))) {
            throw new IllegalStateException("nro.perf.run needs an empty throw-away home (-Duser.home=<new temp dir>)");
        }
        ManagerStore store = new ManagerStore(managerDir);
        Map<String, String> values = new LinkedHashMap<>();
        for (ModCatalog.Feature f : ModCatalog.all()) {
            if (f.tier == ModCatalog.Tier.SPENDS || f.outsideMechanics(f.def)) continue;
            values.put(f.key, f.def);
        }
        values.put("autologin", "0"); // a stub game never drops; keep the retry path out of the numbers
        values.put("anhat", "1"); // a stop key on: the stop phase checks it stays off across a relogin
        ModProfile group = new ModProfile("perf", "Nhóm đo", values);
        List<Account> accounts = new ArrayList<>();
        for (int i = 1; i <= SLOTS; i++) {
            accounts.add(new Account("perf" + i, "TK " + i, "tkgia" + i, "matkhaugia", SERVER, 0, "", "", group.id));
        }
        store.saveProfiles(java.util.Collections.singletonList(group));
        store.saveAccounts(accounts);
        Settings d = Settings.DEFAULT;
        // Thống kê on (it is off by default): the stub's numbers are recorded; screenshots get 35 made-up days too
        store.saveSettings(new Settings(gameJar, 1, false, 100, d.dialMs, d.keyWaitMs, SLOTS, Math.max(SLOTS, 1), true,
            30));
        if (PerfShots.wanted()) {
            List<String> ids = new ArrayList<>();
            for (Account a : accounts) ids.add(a.id);
            StatsFixture.write(managerDir.resolve("accounts"), ids, java.time.LocalDate.now(), 35,
                java.time.ZoneId.systemDefault(), 7L);
        }
    }

    /** Runs the scenario on its own thread once the window is up. */
    public static void start(ManagerWindow window, SlotController slots, Path managerDir) {
        Thread t = new Thread(() -> {
            try {
                if (PerfShots.wanted()) PerfShots.run(window, slots);
                else new Scenario(window, slots, managerDir).run();
            } catch (Throwable e) {
                e.printStackTrace();
            } finally {
                System.out.flush();
                Runtime.getRuntime().halt(0); // no shutdown dialogs, no stray slot threads
            }
        }, "manager-perf-run");
        t.setDaemon(true);
        t.start();
    }

    private static final class Scenario {
        final ManagerWindow window;
        final SlotController slots;
        final Path dir;
        final StringBuilder out = new StringBuilder();
        final Random random = new Random(42);
        final ThreadMXBean mx = ManagementFactory.getThreadMXBean();

        Scenario(ManagerWindow window, SlotController slots, Path dir) {
            this.window = window;
            this.slots = slots;
            this.dir = dir;
        }

        void run() throws Exception {
            Thread.sleep(2000);
            long[] startup = Perf.stats("startup");
            line("# bench " + SLOTS + " slot(s), stub api " + System.getProperty("nro.perf.api", "2") + ", tick "
                + System.getProperty("nro.perf.tick", "40") + " ms, java " + System.getProperty("java.version"));
            if (startup != null) line("startup_ms " + startup[1] / 1000);

            long t0 = System.nanoTime();
            for (int i = 1; i <= SLOTS; i++) {
                Account a = account(i);
                slots.login(a);
            }
            if (!waitUntil(() -> inGame() == SLOTS, 120_000)) line("! only " + inGame() + "/" + SLOTS + " in game");
            line("login_all_ms " + (System.nanoTime() - t0) / 1_000_000);

            System.setProperty("nro.perf.still", "1"); // the stub's characters stand still: nothing changes
            Thread.sleep(3000);
            long[] prewarm = Perf.stats("ui.groups.prewarm"); // Nhóm mod painted off screen after the window opened
            if (prewarm != null) {
                line(String.format(java.util.Locale.ROOT, "groups_prewarm events %d p95_ms %.1f max_ms %.1f", prewarm[0],
                    prewarm[2] / 1000.0, prewarm[3] / 1000.0));
            }
            Perf.reset();
            idle("idle", 20_000);
            section("idle (standing still)", "poll", "poll.edtwait", "poll.slot", "poll.publish", "ui.refresh", "ui.age",
                "edt.event", "edt.slow", "core.ingest", "ui.pump", "ui.pump.rows");
            System.setProperty("nro.perf.still", "0");
            Thread.sleep(2000);
            Perf.reset();
            idle("moving", 20_000);
            section("moving (HP, position, kills change every 0.5-2 s)", "poll", "poll.edtwait", "poll.slot",
                "poll.publish", "ui.refresh", "ui.age", "edt.event", "edt.slow", "core.ingest", "ui.pump", "ui.pump.rows");

            Perf.reset();
            for (int n = 0; n < 50; n++) {
                Map<String, String> change = new HashMap<>();
                change.put(FLIP[random.nextInt(FLIP.length)], random.nextBoolean() ? "1" : "0");
                onEdt(() -> window.perfSaveAndApply(change));
                waitUntil(() -> Perf.pending("apply:") == 0, 5_000);
                Thread.sleep(200 + random.nextInt(400));
            }
            int unacked = Perf.pending("apply:");
            section("apply x50" + (unacked > 0 ? " (" + unacked + " never acked)" : ""), "apply.e2e", "apply.queue",
                "apply.cmd", "apply.ack.ui", "ui.groups.save", "ui.cards.rebuild", "ui.groups.dirty", "store.write", "edt.event", "edt.slow", "edt.paint", "edt.dirty_kpx");

            if (hasStop()) {
                Perf.reset();
                for (int n = 0; n < 20; n++) {
                    onEdt(() -> invoke("perfStopAll"));
                    waitUntil(() -> Perf.pending("stop:") == 0, 5_000);
                    Thread.sleep(300);
                    onEdt(() -> invoke("perfResumeAll"));
                    waitUntil(() -> Perf.pending("apply:") == 0, 5_000);
                    Thread.sleep(300);
                }
                section("stop/resume x20", "stop.e2e", "stop.cmd", "stop.posted.api1", "apply.e2e", "edt.event", "edt.slow", "edt.paint", "edt.dirty_kpx");
                line("stop_holds_across_relogin " + stopAcrossRelogin());
            } else {
                line("stop/resume: no stop all in this build");
            }

            Perf.reset();
            onEdt(() -> invoke("perfPage", "groups")); // the first time Nhóm mod is shown: its first layout and paint
            Thread.sleep(1500);
            section("first switch to Nhóm mod", "edt.event", "edt.slow", "edt.paint", "edt.dirty_kpx");

            Perf.reset();
            for (int round = 0; round < 3; round++) {
                String q = "tan sat quai";
                for (int i = 1; i <= q.length(); i++) {
                    String text = q.substring(0, i);
                    onEdt(() -> window.perfSearch(text));
                    Thread.sleep(90); // a fast typist
                }
                Thread.sleep(400);
                onEdt(() -> window.perfSearch(""));
                Thread.sleep(400);
            }
            section("search x3", "ui.search", "ui.cards.rebuild", "ui.cards.filter", "edt.event", "edt.slow", "edt.paint", "edt.dirty_kpx");

            Perf.reset();
            Path icons = Files.createTempDirectory(dir, "fake-icons");
            BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            for (int i = 0; i < 2000; i++) ImageIO.write(img, "png", icons.resolve((900_000 + i) + ".png").toFile());
            long ti = System.nanoTime();
            onEdt(() -> invoke("perfImportIcons", icons));
            waitUntil(() -> !Boolean.TRUE.equals(call("perfImportBusy")), 60_000);
            line("icons_import_ms " + (System.nanoTime() - ti) / 1_000_000);
            Thread.sleep(500);
            section("import 2000 icons", "icons.import", "edt.event", "edt.slow");

            System.out.println(out);
            String file = System.getProperty("nro.perf.out", "");
            if (!file.isEmpty()) {
                Files.write(java.nio.file.Paths.get(file), out.toString().getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
        }

        /**
         * M8 and M10: CPU time and allocation of the manager's own threads ("manager-*") and, apart, of the Swing
         * thread, which the emulator shares (its repaint and status timers run there too).
         */
        void idle(String name, long ms) throws InterruptedException {
            Map<Long, long[]> before = managerThreads();
            long w0 = System.nanoTime();
            Thread.sleep(ms);
            long wall = System.nanoTime() - w0;
            Map<Long, long[]> after = managerThreads();
            long[] mgr = new long[2];
            long[] edt = new long[2];
            for (Map.Entry<Long, long[]> e : after.entrySet()) {
                long[] b = before.get(e.getKey());
                if (b == null) b = new long[] {0, 0, 0};
                long[] to = e.getValue()[2] == 1 ? edt : mgr;
                to[0] += e.getValue()[0] - b[0];
                to[1] += e.getValue()[1] - b[1];
            }
            double s = wall / 1e9;
            line(String.format(java.util.Locale.ROOT,
                "%s_cpu_pct manager %.3f (per slot %.3f) edt %.3f | alloc_kb_s manager %.1f (per slot %.1f) edt %.1f",
                name, 100.0 * mgr[0] / wall, 100.0 * mgr[0] / wall / SLOTS, 100.0 * edt[0] / wall,
                mgr[1] / 1024.0 / s, mgr[1] / 1024.0 / s / SLOTS, edt[1] / 1024.0 / s));
        }

        Map<Long, long[]> managerThreads() {
            Map<Long, long[]> m = new HashMap<>();
            com.sun.management.ThreadMXBean sun = mx instanceof com.sun.management.ThreadMXBean
                ? (com.sun.management.ThreadMXBean) mx : null;
            for (ThreadInfo i : mx.getThreadInfo(mx.getAllThreadIds())) {
                if (i == null) continue;
                String n = i.getThreadName();
                if (!n.startsWith("manager-") || n.equals("manager-perf") || n.equals("manager-perf-run")) {
                    if (!n.startsWith("AWT-EventQueue")) continue;
                }
                long id = i.getThreadId();
                m.put(id, new long[] {mx.getThreadCpuTime(id), sun != null ? sun.getThreadAllocatedBytes(id) : 0,
                    n.startsWith("AWT-EventQueue") ? 1 : 0});
            }
            return m;
        }

        int inGame() {
            int n = 0;
            for (int i = 1; i <= SLOTS; i++) {
                if (slots.session("perf" + i).state == AccountSession.State.IN_GAME) n++;
            }
            return n;
        }

        Account account(int i) {
            return new Account("perf" + i, "TK " + i, "tkgia" + i, "matkhaugia", SERVER, 0, "", "", "perf");
        }

        /**
         * docs/design/control-manager.md 2.4 end to end: after "Dừng tất cả" a relogin does not bring the group back
         * (Tự nhặt, a stop key, stays off), "Lưu và áp dụng" skips the stopped account, "Tiếp tục" turns it on again.
         */
        String stopAcrossRelogin() throws Exception {
            onEdt(() -> invoke("perfStopAll"));
            waitUntil(() -> Perf.pending("stop:") == 0, 5_000);
            slots.logout("perf1");
            waitUntil(() -> slots.session("perf1").state == AccountSession.State.IDLE, 10_000);
            slots.login(account(1));
            if (!waitUntil(() -> anhat().equals("0"), 20_000)) return "FAIL: Tự nhặt is \"" + anhat() + "\" after the relogin";
            Map<String, String> change = new HashMap<>();
            change.put("anquai", "1");
            onEdt(() -> window.perfSaveAndApply(change));
            Thread.sleep(500);
            if (slots.applyState("perf1") != dev.taipt.manager.link.ApplyTracker.State.STOPPED) {
                return "FAIL: Lưu và áp dụng gave " + slots.applyState("perf1") + " for a stopped account";
            }
            if (!anhat().equals("0")) return "FAIL: Lưu và áp dụng turned Tự nhặt back on";
            onEdt(() -> invoke("perfResumeAll"));
            if (!waitUntil(() -> anhat().equals("1"), 10_000)) return "FAIL: Tiếp tục left Tự nhặt at \"" + anhat() + "\"";
            return "PASS";
        }

        String anhat() {
            dev.taipt.manager.slot.SlotInfo i = slots.infoOf("perf1");
            String v = i != null ? i.mod.get("anhat") : null;
            return v != null ? v : "";
        }

        boolean hasStop() {
            try {
                window.getClass().getMethod("perfStopAll");
                return true;
            } catch (NoSuchMethodException e) {
                return false;
            }
        }

        void invoke(String name, Object... args) {
            call(name, args);
        }

        Object call(String name, Object... args) {
            for (java.lang.reflect.Method m : window.getClass().getMethods()) {
                if (m.getName().equals(name) && m.getParameterCount() == args.length) {
                    try {
                        return m.invoke(window, args);
                    } catch (ReflectiveOperationException e) {
                        throw new IllegalStateException(e);
                    }
                }
            }
            throw new IllegalStateException("no " + name);
        }

        void section(String title, String... names) {
            line("## " + title);
            line(String.format(java.util.Locale.ROOT, "%-18s %7s %9s %9s %9s %9s", "probe", "n", "p50_ms", "p95_ms", "p99_ms", "max_ms"));
            for (String n : names) {
                long[] s = Perf.stats(n);
                if (s == null) continue;
                line(String.format(java.util.Locale.ROOT, "%-18s %7d %9.3f %9.3f %9.3f %9.3f", n, s[0], s[1] / 1000.0,
                    s[2] / 1000.0, s[5] / 1000.0, s[3] / 1000.0));
            }
        }

        void line(String s) {
            out.append(s).append('\n');
        }

        /** Runs on the Swing thread and waits for it (the bench thread only; the manager itself never does this). */
        void onEdt(Runnable r) throws Exception {
            java.util.concurrent.FutureTask<Void> f = new java.util.concurrent.FutureTask<>(r, null);
            SwingUtilities.invokeLater(f);
            f.get();
        }

        interface Cond {
            boolean ok() throws Exception;
        }

        boolean waitUntil(Cond c, long ms) throws Exception {
            long end = System.currentTimeMillis() + ms;
            while (System.currentTimeMillis() < end) {
                if (c.ok()) return true;
                Thread.sleep(5);
            }
            return c.ok();
        }
    }
}
