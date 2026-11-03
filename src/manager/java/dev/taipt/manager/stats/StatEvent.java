package dev.taipt.manager.stats;

/**
 * A moment worth a line of its own (docs/design/stats-dashboard.md 2.4): a login, a logout, a disconnect, a death, a
 * boss kill (the server boss's name, never a player's) or a pick (item template id). Immutable.
 */
public final class StatEvent {
    public static final char LOGIN = 'L', RELOGIN = 'R', LOGOUT = 'O', DISCONNECT = 'D', DEATH = 'X', BOSS = 'B', PICK = 'P';

    public final long at;
    public final char type;
    public final int map;
    public final int zone;
    /** Boss: 1 our last hit, 0 another's, -1 unknown; pick: quantity; else 0. */
    public final long n;
    /** Boss: its name; pick: the item template id; else "". */
    public final String detail;

    public StatEvent(long at, char type, int map, int zone, long n, String detail) {
        this.at = at;
        this.type = type;
        this.map = map;
        this.zone = zone;
        this.n = n;
        this.detail = StatRow.clean(detail, "");
    }
}
