package dev.taipt.manager.ui.events;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Alerts for what ZoneCore reports (control-manager.md 7.6): a player attacked us and we left the zone (C21,
 * "zone.attackedby" / "attackedat"), we left for a boss not in the list (C7, "zone.dodged" / "dodgedat"). The hook
 * keeps the last one, so an alert fires when its time changes. The first report seen for an account (manager start,
 * the alert map empty) is taken silently: it is old news. Swing thread.
 */
public final class ZoneAlerts {
    /** One alert: the line for the log (without the account), and whether it is a player's attack. */
    public static final class Alert {
        public final String text;
        public final boolean attack;

        Alert(String text, boolean attack) {
            this.text = text;
            this.attack = attack;
        }
    }

    private final Map<String, String[]> seen = new HashMap<>();
    private final Set<String> attackers = new LinkedHashSet<>();

    /**
     * @param zone SlotInfo.zoneInfo of the account's slot in game
     * @param privacy privacy mode on: the attacker's name is left out
     */
    public List<Alert> check(String accountId, Map<String, String> zone, boolean privacy) {
        String by = zone.getOrDefault("attackedby", "");
        String at = zone.getOrDefault("attackedat", "");
        String boss = zone.getOrDefault("dodged", "");
        String left = zone.getOrDefault("dodgedat", "");
        String[] last = seen.put(accountId, new String[] {at, left});
        if (!by.isEmpty()) attackers.add(by);
        if (last == null) return Collections.emptyList();
        List<Alert> out = new ArrayList<>();
        if (!at.isEmpty() && !at.equals(last[0])) {
            out.add(new Alert(privacy || by.isEmpty() ? "bị một người chơi đánh, đã rời khu."
                : "bị người chơi " + by + " đánh, đã rời khu.", true));
        }
        if (!left.isEmpty() && !left.equals(last[1]) && !boss.isEmpty()) {
            out.add(new Alert(boss.contains("(ở lại") ? "boss lạ " + boss + "." : "rời khu vì boss lạ " + boss + ".", false));
        }
        return out;
    }

    /** Names of players who attacked us: masked in the log by privacy mode like the character names. */
    public Set<String> attackers() {
        return Collections.unmodifiableSet(attackers);
    }
}
