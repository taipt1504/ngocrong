package dev.taipt.manager.store;

import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import dev.taipt.manager.ManagerLog;

/**
 * The game's item templates (id, type, icon, name) for the item pickers, Auto item and quick view. The table bundled
 * with the manager (items.tsv, from the game's data) is there from the start; a character in game reports the current
 * one (snapshot "items" = "id|type|iconId|name|timed" lines, hook.item.ItemCatalog), kept in items.txt, which wins.
 */
public final class ItemNames {
    public static final class Item {
        public final int id;
        public final int type;
        public final int icon;
        public final String name;
        /** The description gives the effect a length ("trong vòng ... phút"): an item Auto item may offer. */
        public final boolean timed;

        Item(int id, int type, int icon, String name, boolean timed) {
            this.id = id;
            this.type = type;
            this.icon = icon;
            this.name = name;
            this.timed = timed;
        }
    }

    private static final Map<Integer, Item> items = new TreeMap<>();
    /** Template ids seen lying in a map or picked up, by any character, ever (kept in ground.txt). */
    private static final java.util.Set<Integer> onGround = new java.util.TreeSet<>();
    private static volatile Path groundFile;

    /**
     * Item types that can lie on the ground (mob drops, boss drops, quest items, events): equipment, gold, gems, dragon
     * balls, stones, crystals, consumables, pieces... Not outfits (5), skill books (7, 35, 37), charms (13), belts (17),
     * pets (18), earrings (19), satellites (22), mounts (23, 24), flags (28), training armour (32), titles (36),
     * auras (38), beans (6): those come from shops, NPCs or upgrades, never from the ground.
     */
    private static final java.util.Set<Integer> GROUND_TYPES = new java.util.HashSet<>(java.util.Arrays.asList(
        0, 1, 2, 3, 4, 8, 9, 10, 11, 12, 14, 15, 16, 25, 27, 29, 30, 31, 33, 34));

    /** Whether an item can be picked up from the ground: seen there once, or of a type that drops. */
    public static synchronized boolean pickable(Item it) {
        return it != null && (onGround.contains(it.id) || GROUND_TYPES.contains(it.type));
    }

    public static synchronized boolean seenOnGround(int id) {
        return onGround.contains(id);
    }

    /** From a slot snapshot ("a,b,c") or a pick; any thread. */
    public static void seeGround(String ids) {
        if (ids == null || ids.isEmpty()) return;
        boolean changed = false;
        synchronized (ItemNames.class) {
            for (String s : ids.split(",")) {
                try {
                    changed |= onGround.add(Integer.parseInt(s.trim()));
                } catch (NumberFormatException ignored) {
                    // skipped
                }
            }
        }
        Path f = groundFile;
        if (!changed || f == null) return;
        StringBuilder b = new StringBuilder();
        synchronized (ItemNames.class) {
            for (Integer id : onGround) b.append(b.length() > 0 ? "," : "").append(id);
        }
        byte[] data = b.toString().getBytes(StandardCharsets.UTF_8);
        StoreWriter.shared().submit(f.toString(), 0, () -> Files.write(f, data), // manager-io, latest wins
            e -> ManagerLog.warn("không lưu được " + f + ": " + e));
    }

    /** Template ids seen in the bag of any character in this run (Auto item offers these). */
    private static final java.util.Set<Integer> inBags = new java.util.TreeSet<>();
    private static String lastLearned = "";
    private static volatile Path file;

    private ItemNames() {
    }

    public static synchronized void init(Path dir) {
        file = dir.resolve("items.txt");
        groundFile = dir.resolve("ground.txt");
        items.clear();
        loadBundled();
        onGround.clear();
        if (Files.isRegularFile(groundFile)) {
            try {
                for (String s : new String(Files.readAllBytes(groundFile), StandardCharsets.UTF_8).split(",")) {
                    if (!s.trim().isEmpty()) onGround.add(Integer.parseInt(s.trim()));
                }
            } catch (IOException | NumberFormatException e) {
                ManagerLog.warn("không đọc được " + groundFile + ": " + e);
            }
        }
        if (Files.isRegularFile(file)) {
            try {
                parse(new String(Files.readAllBytes(file), StandardCharsets.UTF_8));
            } catch (IOException e) {
                ManagerLog.warn("không đọc được " + file + ": " + e);
            }
        }
    }

    /** The bundled table: "id, type, gender, name, description, level, powerRequire, iconId, partId, isUpToUp" (TSV). */
    private static void loadBundled() {
        for (String[] p : GameData.rows("items.tsv")) {
            if (p.length < 8) continue;
            try {
                String d = p[4].toLowerCase();
                items.put(Integer.parseInt(p[0].trim()), new Item(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()),
                    Integer.parseInt(p[7].trim()), p[3].trim(), d.contains("phút") || d.contains("giây") || d.contains("trong vòng")));
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
    }

    /** From a slot snapshot; any thread. A table equal to the last one is skipped without parsing. */
    public static void learn(String list) {
        if (list == null || list.isEmpty()) return;
        synchronized (ItemNames.class) {
            if (list.equals(lastLearned)) return;
            lastLearned = list;
            if (!parse(list)) return;
        }
        Path f = file;
        if (f == null) return;
        try {
            Files.createDirectories(f.getParent());
            try (Writer w = Files.newBufferedWriter(f, StandardCharsets.UTF_8)) {
                w.write(list);
            }
        } catch (IOException e) {
            ManagerLog.warn("không lưu được " + f + ": " + e);
        }
    }

    /** @return whether something changed */
    static synchronized boolean parse(String list) {
        boolean changed = false;
        for (String line : list.split("\n")) {
            String[] p = line.split("\\|", 5);
            if (p.length < 4) continue;
            try {
                Item it = new Item(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()),
                    Integer.parseInt(p[2].trim()), p[3].trim(), p.length > 4 && p[4].trim().equals("1"));
                Item old = items.put(it.id, it);
                changed |= old == null || !old.name.equals(it.name) || old.icon != it.icon || old.type != it.type
                    || old.timed != it.timed;
            } catch (NumberFormatException ignored) {
                // a line of another format
            }
        }
        return changed;
    }

    /** From a slot snapshot ("templateId|qty" lines); any thread. */
    public static synchronized void seeBag(String bag) {
        if (bag == null || bag.isEmpty()) return;
        for (String line : bag.split("\n")) {
            int bar = line.indexOf('|');
            try {
                inBags.add(Integer.parseInt((bar < 0 ? line : line.substring(0, bar)).trim()));
            } catch (NumberFormatException ignored) {
                // another format
            }
        }
    }

    public static synchronized java.util.Set<Integer> seenInBags() {
        return new java.util.TreeSet<>(inBags);
    }

    /** A placeholder for an id the table does not have (typed by hand, or from a newer server). */
    public static Item unknown(int id) {
        return new Item(id, -1, -1, "item " + id, false);
    }

    public static synchronized Item get(int id) {
        return items.get(id);
    }

    public static synchronized List<Item> all() {
        return Collections.unmodifiableList(new ArrayList<>(items.values()));
    }

    /** "Ngọc rồng 1 sao (14), ..." for comma separated ids; ids without a known name stay as numbers. */
    public static synchronized String describe(String ids, String whenEmpty) {
        StringBuilder b = new StringBuilder();
        for (String s : ids.split(",")) {
            if (s.trim().isEmpty()) continue;
            Item it = null;
            try {
                it = items.get(Integer.parseInt(s.trim()));
            } catch (NumberFormatException ignored) {
                // shown as is
            }
            b.append(b.length() > 0 ? ", " : "").append(it != null ? it.name + " (" + s.trim() + ")" : s.trim());
        }
        return b.length() == 0 ? whenEmpty : b.toString();
    }
}
