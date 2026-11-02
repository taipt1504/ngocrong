package dev.taipt.manager.link;

import java.util.Map;

import org.microemu.app.ui.swing.SlotBadge;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.SlotInfo;
import dev.taipt.manager.store.MapNames;

/**
 * The status strip the emulator shows on a slot (client-ui.md 3.5.2, control-manager.md 3.9), built on the core
 * thread from what it already has. Only the alias the user typed: an account without one, or privacy mode (C26),
 * shows "Slot n"; never an account or character name.
 */
public final class Badges {
    /** HP below this share is an alert on the strip */
    static final int LOW_HP = 30;

    private Badges() {
    }

    /** The name a slot may show: the account's own label when the user gave one, else (and in privacy mode) "Slot n". */
    public static String alias(Account a, int slotId, boolean privacy) {
        if (privacy || a == null || a.label.isEmpty() || a.label.equals(a.username)) return "Slot " + slotId;
        return a.label;
    }

    public static SlotBadge of(Account a, AccountSession.State state, SlotInfo info, int slotId, boolean privacy) {
        SlotBadge.State st = state(state);
        String place = "";
        int hp = -1;
        int alerts = 0;
        if (info != null && st == SlotBadge.State.IN_GAME) {
            if (info.mapId >= 0) place = MapNames.label(info.mapId) + (info.zone >= 0 ? " K" + info.zone : "");
            hp = hpPct(info.stats);
            if (info.captcha) alerts |= SlotBadge.CAPTCHA;
            if (hp >= 0 && hp < LOW_HP) alerts |= SlotBadge.LOW_HP;
        }
        return new SlotBadge(st, alias(a, slotId, privacy), place, hp, alerts);
    }

    static SlotBadge.State state(AccountSession.State s) {
        if (s == null) return SlotBadge.State.IDLE;
        switch (s) {
            case IN_GAME:
                return SlotBadge.State.IN_GAME;
            case LOADING:
            case READY:
            case LOGGING_IN:
            case WAITING:
                return SlotBadge.State.LOGGING_IN;
            case DISCONNECTED:
                return SlotBadge.State.DISCONNECTED;
            case FAILED:
                return SlotBadge.State.ERROR;
            default:
                return SlotBadge.State.IDLE;
        }
    }

    /** "cur/full" of me.hp as a percent, -1 when unknown. */
    static int hpPct(Map<String, String> stats) {
        String v = stats != null ? stats.get("me.hp") : null;
        if (v == null) return -1;
        int slash = v.indexOf('/');
        if (slash <= 0) return -1;
        try {
            long cur = Long.parseLong(v.substring(0, slash).trim());
            long full = Long.parseLong(v.substring(slash + 1).trim());
            if (full <= 0) return -1;
            return (int) Math.max(0, Math.min(100, cur * 100 / full));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
