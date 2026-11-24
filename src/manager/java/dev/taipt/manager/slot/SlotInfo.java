package dev.taipt.manager.slot;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** What the manager observed in one emulator slot at one poll. Immutable. */
public final class SlotInfo {
    /** Emulator-level state, from EmulatorSlotPanel.State. */
    public enum Emu { EMPTY, LOADING, RUNNING, ERROR }

    /** Game screen, from nro.ManagerHook. UNKNOWN when the slot is not running or the hook has not ticked yet. */
    public enum Screen { UNKNOWN, SPLASH, SERVER_LIST, LOGIN, SELECT_CHAR, IN_GAME, OTHER }

    public final int slotId;
    public final Emu emu;
    public final Screen screen;
    public final boolean connected;
    /** Manager-paced dialing of the current login: dials so far; connect-to-key time of the admitted dial, -1. */
    public final int dials;
    public final int keyMs;
    public final String server;
    public final String charName;
    public final String map;
    /** TileMap.mapID in game, else -1. */
    public final int mapId;
    /** Zone in game, -1 when unknown. */
    public final int zone;
    /** In game: the character's position "x,y", or "". */
    public final String pos;
    public final String dialog;
    public final String error;
    public final int seq;
    public final int pending;
    /** Game data on this slot: "ready", "downloading" or "missing" (fresh slot, "Tải dữ liệu" not pressed yet). */
    public final String data;
    public final int percent;
    public final List<String> servers;
    /** Mod feature values reported by the hook in game ("mod.<key>"), key without the prefix. */
    public final Map<String, String> mod;
    /** Buff scheduler status per key ("buff.<key>"). */
    public final Map<String, String> buff;
    /** Quick view: "me.*" (master), "petinfo.*" and "pet.*" (pet) figures, keys as the hook sends them. */
    public final Map<String, String> stats;
    /** Result of the last mod apply, "key=ok;key=need:..." */
    public final String modResult;
    /** Tàn sát v2 figures ("farm.<key>"): state, kills, kph, picks, respawnMs, dmg. */
    public final Map<String, String> farm;
    /** Săn boss sự kiện (hook.farm.EventHunter): state, kills ("Bí ma:3,Ma trơi:1"), since (ms). */
    public final Map<String, String> event;
    /** Resources spent by manager features this session ("spend.<key>"), e.g. gem revives. */
    public final Map<String, String> spend;
    /** Numbers for tuning the farm ("bench.*" without the prefix): fps, players, gains since entering the game. */
    public final Map<String, String> bench;
    /** ZoneCore's reports ("zone.*" without the prefix): attackedby / attackedat (C21), dodged / dodgedat (C7), state. */
    public final Map<String, String> zoneInfo;
    /** "on/stock" of the TDLT item (521): effect active, any in the bag. */
    public final String tdlt;
    public final int gems;
    public final int myDrops;
    public final boolean hasPet;
    public final long petPower;
    public final boolean captcha;
    /** The hook's "Tự thoát game" (MOD DP 250 AutoClose): why to leave, "" to stay. */
    public final String quit;
    public final int stamina;
    /** The round trip to the game server (net.ping, ms), -1 unknown. */
    public final int ping;
    /** Other players and bosses in the map, by name. */
    public final List<String> players;
    public final List<String> bosses;
    /** Keys the hook implements, comma separated. */
    public final String modKeys;
    /** In game: the character's planet and its skills, "gender|id=name;id=name" (mod.SkillNames). */
    public final String skillset;
    /** In game: the map's mob kinds, "mapId|templateId=name;..." (store.MobNames). */
    public final String mobTypes;
    /** Map names by planet (store.MapNames); the travel route "21>0>*5"; capsule landing ids; goto state. */
    public final String maps;
    /** In game: the game's item templates "id|type|iconId|name" lines (store.ItemNames), the bag "templateId|qty". */
    public final String items;
    public final String bag;
    /** In game: template ids of the items lying in the map, "a,b,c" (store.ItemNames.seeGround). */
    public final String ground;
    /** In game: the hook's last picks, "seq|ms|templateId|qty|mapId" lines (store.PickHistory). */
    public final String picks;
    /** In game: the hook's last boss kills, "seq|ms|boss|mapId|zone|ours" lines (store.BossKills). */
    public final String kills;
    /** In game: the server's boss notices the hook saw, "seq|ms|a|boss|map|killer" lines (store.BossNotices). */
    public final String bossLog;
    /** In game: settings changed in game, "seq|key|value" lines (store.Overrides, hook.control.ModEdits). */
    public final String edits;
    /** In game: bosses in the map with their head icon, "name|iconId" lines (store.BossNames). */
    public final String bossIcons;
    /** Icon fetching figures of the game ("recv N, queue N, asked N, found N"), for checks. */
    public final String icons;
    /** Pick requests the game sent, by caller (research). */
    public final String pickers;
    public final String route;
    public final String capsuleMaps;
    public final String gotoState;
    /** System.nanoTime() when the game built this snapshot (same JVM), 0 when the game does not say. */
    public final long nanos;

    SlotInfo(int slotId, Emu emu, Map<String, String> snap) {
        this(slotId, emu, snap, null);
    }

    /**
     * From the hook's tables as they are (no copy): fast holds the frequent keys (the whole snapshot for a game before
     * API 2), slow the big and rarely changing ones (API 2, may be null). A key in fast wins.
     */
    public SlotInfo(int slotId, Emu emu, Map<?, ?> fast, Map<?, ?> slow) {
        this.slotId = slotId;
        this.emu = emu;
        View s = new View(fast, slow);
        Screen sc = Screen.UNKNOWN;
        if (fast != null) {
            try {
                sc = Screen.valueOf(s.get("screen"));
            } catch (RuntimeException e) {
                sc = Screen.OTHER;
            }
        }
        this.screen = sc;
        this.connected = "true".equals(s.get("connected"));
        this.dials = num(s.get("dials"));
        this.keyMs = s.containsKey("keyMs") ? num(s.get("keyMs")) : -1;
        this.server = str(s.get("server"));
        this.charName = str(s.get("char"));
        this.map = str(s.get("map"));
        this.mapId = s.containsKey("mapId") ? num(s.get("mapId")) : -1;
        this.zone = s.containsKey("zone") ? num(s.get("zone")) : -1;
        this.ping = s.containsKey("net.ping") ? num(s.get("net.ping")) : -1;
        this.pos = str(s.get("pos"));
        this.dialog = str(s.get("dialog"));
        this.error = str(s.get("error"));
        this.seq = num(s.get("seq"));
        this.pending = num(s.get("pending"));
        this.data = str(s.get("data"));
        this.percent = num(s.get("percent"));
        Map<String, String> m = new HashMap<>();
        Map<String, String> bf = new HashMap<>();
        Map<String, String> fm = new HashMap<>();
        Map<String, String> sp = new HashMap<>();
        Map<String, String> bn = new HashMap<>();
        Map<String, String> ev = new HashMap<>();
        Map<String, String> zn = new HashMap<>();
        Map<String, String> st = new HashMap<>();
        for (Map.Entry<String, String> e : s.entries()) {
            if (e.getKey().startsWith("me.") || e.getKey().startsWith("pet")) st.put(e.getKey(), e.getValue());
            if (e.getKey().startsWith("mod.")) m.put(e.getKey().substring(4), e.getValue());
            if (e.getKey().startsWith("buff.")) bf.put(e.getKey().substring(5), e.getValue());
            if (e.getKey().startsWith("farm.")) fm.put(e.getKey().substring(5), e.getValue());
            if (e.getKey().startsWith("spend.")) sp.put(e.getKey().substring(6), e.getValue());
            if (e.getKey().startsWith("bench.")) bn.put(e.getKey().substring(6), e.getValue());
            if (e.getKey().startsWith("event.")) ev.put(e.getKey().substring(6), e.getValue());
            if (e.getKey().startsWith("zone.")) zn.put(e.getKey().substring(5), e.getValue());
        }
        this.mod = Collections.unmodifiableMap(m);
        this.buff = Collections.unmodifiableMap(bf);
        this.stats = Collections.unmodifiableMap(st);
        this.farm = Collections.unmodifiableMap(fm);
        this.event = Collections.unmodifiableMap(ev);
        this.zoneInfo = Collections.unmodifiableMap(zn);
        this.spend = Collections.unmodifiableMap(sp);
        this.bench = Collections.unmodifiableMap(bn);
        this.modResult = str(s.get("modResult"));
        this.modKeys = str(s.get("modKeys"));
        this.skillset = str(s.get("skillset"));
        this.mobTypes = str(s.get("mobtypes"));
        this.maps = str(s.get("maps"));
        this.items = str(s.get("items"));
        this.bag = str(s.get("bag"));
        this.ground = str(s.get("ground"));
        this.picks = str(s.get("picks"));
        this.kills = str(s.get("kills"));
        this.bossLog = str(s.get("bosslog"));
        this.edits = str(s.get("edits"));
        this.bossIcons = str(s.get("bossicons"));
        this.icons = str(s.get("icons"));
        this.pickers = str(s.get("pickers"));
        this.route = str(s.get("travel.route"));
        this.capsuleMaps = str(s.get("travel.capsule"));
        this.gotoState = str(s.get("goto"));
        long ns = 0L;
        try {
            ns = s.get("nanos") != null ? Long.parseLong(s.get("nanos")) : 0L;
        } catch (NumberFormatException ignored) {
            // keep 0
        }
        this.nanos = ns;
        this.captcha = "1".equals(s.get("captcha"));
        this.quit = str(s.get("quit"));
        this.hasPet = "1".equals(s.get("pet.has"));
        this.tdlt = str(s.get("tdlt.on")) + "/" + str(s.get("tdlt.stock"));
        this.gems = num(s.get("gems"));
        this.myDrops = num(s.get("stat.mydrops"));
        long pp = -1L;
        try {
            pp = s.get("pet.power") != null ? Long.parseLong(s.get("pet.power")) : -1L;
        } catch (NumberFormatException ignored) {
            // keep -1
        }
        this.petPower = pp;
        this.stamina = num(s.get("stamina"));
        this.players = lines(s.get("players"));
        this.bosses = lines(s.get("bosses"));
        String sv = s.get("servers");
        this.servers = sv == null || sv.isEmpty()
            ? Collections.<String>emptyList()
            : Collections.unmodifiableList(Arrays.asList(sv.split("\n")));
    }

    /** One line for the log; equal summaries mean nothing worth logging changed. */
    public String summary() {
        StringBuilder b = new StringBuilder("slot ").append(slotId).append(": ").append(emu);
        if (emu == Emu.RUNNING) {
            b.append(' ').append(screen).append(connected ? " connected" : " offline");
            if (!server.isEmpty()) b.append(", server ").append(server);
            if (!charName.isEmpty()) b.append(", char ").append(charName);
            if (!map.isEmpty()) b.append(", ").append(map);
            if (!servers.isEmpty()) b.append(", ").append(servers.size()).append(" servers");
            if (!data.isEmpty() && !data.equals("ready")) b.append(", data ").append(data).append(' ').append(percent).append('%');
            if (!dialog.isEmpty()) b.append(", dialog \"").append(dialog).append('"');
            if (!error.isEmpty()) b.append(", error ").append(error);
            if (!route.isEmpty()) b.append(", route ").append(route);
            if (!gotoState.isEmpty()) b.append(", goto ").append(gotoState);
            if (screen == Screen.IN_GAME) b.append(", tdlt ").append(tdlt).append(", gems ").append(gems).append(", mydrops ").append(myDrops);
            if (!farm.isEmpty()) b.append(", farm ").append(farm.get("state")).append(" kills ").append(farm.get("kills"))
                .append(" drops ").append(farm.get("drops")).append(" picks ").append(farm.get("picks")).append(" dmg ").append(farm.get("dmg")).append(" fires ").append(farm.get("fires")).append(" clicks ").append(farm.get("clicks")).append(" mobs ").append(farm.get("mobs"));
        }
        return b.toString();
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SlotInfo && summary().equals(((SlotInfo) o).summary());
    }

    @Override
    public int hashCode() {
        return Objects.hash(summary());
    }

    /** The two hook tables read as one, without copying them. */
    private static final class View {
        private final Map<?, ?> fast;
        private final Map<?, ?> slow;

        View(Map<?, ?> fast, Map<?, ?> slow) {
            this.fast = fast != null ? fast : Collections.emptyMap();
            this.slow = slow != null ? slow : Collections.emptyMap();
        }

        String get(String k) {
            Object v = fast.get(k);
            if (v == null) v = slow.get(k);
            return v != null ? v.toString() : null;
        }

        boolean containsKey(String k) {
            return fast.containsKey(k) || slow.containsKey(k);
        }

        List<Map.Entry<String, String>> entries() {
            List<Map.Entry<String, String>> out = new java.util.ArrayList<>(fast.size() + slow.size());
            for (Map.Entry<?, ?> e : slow.entrySet()) {
                if (!fast.containsKey(e.getKey())) out.add(entry(e));
            }
            for (Map.Entry<?, ?> e : fast.entrySet()) out.add(entry(e));
            return out;
        }

        private static Map.Entry<String, String> entry(Map.Entry<?, ?> e) {
            return new java.util.AbstractMap.SimpleImmutableEntry<>(String.valueOf(e.getKey()), String.valueOf(e.getValue()));
        }
    }

    private static List<String> lines(String v) {
        return v == null || v.isEmpty() ? Collections.<String>emptyList()
            : Collections.unmodifiableList(Arrays.asList(v.split("\n")));
    }

    private static String str(String v) {
        return v != null ? v : "";
    }

    private static int num(String v) {
        try {
            return v != null ? Integer.parseInt(v) : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
