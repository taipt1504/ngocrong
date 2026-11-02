package dev.taipt.manager.ui.fleet;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.link.ApplyTracker;
import dev.taipt.manager.mod.ModStatus;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.SlotInfo;

/**
 * What Tổng quan shows for one account (docs/design/control-manager.md 3.2), every text prepared once per update so
 * cards, table cells and the drawer only copy strings. Immutable; equals compares what is shown, so unchanged rows
 * cost nothing to repaint.
 */
public final class FleetRow {
    public final String id;
    public final String label;
    public final String group;
    public final Kind kind;
    public final String state;
    /** "Slot 3", "" when no slot. */
    public final String slot;
    /** Where the character is ("Map 12 · khu 5"), or why it is not in game. */
    public final String place;
    /** What the account does: "Tàn sát · 41 quái · 240/giờ", "Săn boss sự kiện · dò khu", "Đứng yên". */
    public final String engine;
    public final Kind modKind;
    public final String mod;
    public final List<String> modDetails;
    /** Mobs per hour of Tàn sát, -1 when not farming. */
    public final long kph;
    /** Potential per hour since entering the game, -1 before a minute of data. */
    public final long tnPerHour;
    /** Pet power, -1 when no pet or not in game. */
    public final long petPower;
    public final boolean captcha;
    public final boolean inGame;

    private FleetRow(String id, String label, String group, Kind kind, String state, String slot, String place,
                     String engine, Kind modKind, String mod, List<String> modDetails, long kph, long tnPerHour,
                     long petPower, boolean captcha, boolean inGame) {
        this.id = id;
        this.label = label;
        this.group = group;
        this.kind = kind;
        this.state = state;
        this.slot = slot;
        this.place = place;
        this.engine = engine;
        this.modKind = modKind;
        this.mod = mod;
        this.modDetails = modDetails;
        this.kph = kph;
        this.tnPerHour = tnPerHour;
        this.petPower = petPower;
        this.captcha = captcha;
        this.inGame = inGame;
    }

    /**
     * @param info the slot's last snapshot, null when none
     * @param queuePos place in the "Đăng nhập tất cả" queue from 1, 0 when not queued
     * @param apply state of the account in the last apply, null when none
     * @param stopped stopped with "Dừng tất cả"
     */
    public static FleetRow of(Account a, AccountSession s, SlotInfo info, String group, int queuePos,
                              ApplyTracker.State apply, boolean stopped) {
        boolean in = s.state == AccountSession.State.IN_GAME;
        Kind kind;
        String state = s.state.label;
        String place = "";
        switch (s.state) {
            case IN_GAME:
                kind = info != null && (info.captcha || !info.connected) ? Kind.WARN : Kind.OK;
                if (info != null && info.captcha) state = "Captcha";
                else if (info != null && !info.connected) state = "Mất kết nối";
                place = info != null && info.mapId >= 0 ? (info.map.isEmpty() ? "Map " + info.mapId : info.map)
                    + (info.zone >= 0 ? " · khu " + info.zone : "") : s.map;
                break;
            case FAILED:
            case DISCONNECTED:
                kind = Kind.ERROR;
                place = s.error;
                break;
            case WAITING:
                kind = Kind.WAIT;
                place = s.error;
                break;
            case LOADING:
            case READY:
            case LOGGING_IN:
                kind = Kind.BUSY;
                place = "Đang vào game";
                break;
            default:
                kind = Kind.IDLE;
                place = "";
        }
        if (queuePos > 0 && !s.state.busy() && !in) {
            kind = Kind.WAIT;
            state = "Đang chờ";
            place = "thứ " + queuePos + " trong hàng đợi";
        }
        Map<String, String> farm = info != null ? info.farm : Collections.<String, String>emptyMap();
        Map<String, String> event = info != null ? info.event : Collections.<String, String>emptyMap();
        long kph = -1;
        String engine = "";
        if (in && !farm.isEmpty()) {
            kph = num(farm.get("kph"), -1);
            String st = farm.getOrDefault("state", "");
            engine = "Tàn sát · " + farm.getOrDefault("kills", "0") + " quái · " + compact(Math.max(0, kph)) + "/giờ"
                + (st.startsWith("paused:") ? " · tạm dừng" : "");
        } else if (in && !event.isEmpty()) {
            String st = event.getOrDefault("state", "");
            engine = "Săn boss sự kiện" + (st.isEmpty() || st.equals("off") ? "" : " · " + hunt(st));
        } else if (in) {
            engine = stopped ? "Đang dừng" : "Không chạy bộ máy nào";
        }
        long tn = -1;
        if (info != null) {
            long sec = num(info.bench.get("sec"), 0);
            long gain = num(info.bench.get("tnGain"), -1);
            if (sec >= 60 && gain >= 0) tn = gain * 3600 / sec;
        }
        long pet = in && info != null && info.hasPet ? info.petPower : -1;

        Kind modKind = Kind.IDLE;
        String mod = "";
        ModStatus ms = s.mod;
        List<String> details = ms.details;
        if (stopped) {
            modKind = Kind.WAIT;
            mod = "Đang dừng";
        } else if (apply == ApplyTracker.State.SENDING) {
            modKind = Kind.BUSY;
            mod = "Đang áp";
        } else if (apply == ApplyTracker.State.WAIT_GAME) {
            modKind = Kind.WAIT;
            mod = "Chờ vào game";
        } else if (apply == ApplyTracker.State.ERROR) {
            modKind = Kind.ERROR;
            mod = "Lỗi";
        } else if (apply == ApplyTracker.State.BROKEN) {
            modKind = Kind.ERROR;
            mod = "Liên kết hỏng";
        } else if (apply == ApplyTracker.State.UNCONFIRMED) {
            modKind = Kind.WARN;
            mod = "Chưa xác nhận";
        } else if (ms.state != ModStatus.State.NONE) {
            mod = ms.state.label;
            modKind = ms.state == ModStatus.State.OK ? Kind.OK : ms.state == ModStatus.State.NEED ? Kind.WARN
                : ms.state == ModStatus.State.CHANGED ? Kind.ERROR : Kind.BUSY;
        } else if (a.profileId.isEmpty()) {
            mod = "Không nhóm";
        }
        return new FleetRow(a.id, dev.taipt.manager.ui.Privacy.label(a), group, kind, state, s.slotId > 0 ? "Slot " + s.slotId : "", place, engine,
            modKind, mod, details, kph, tn, pet, info != null && info.captcha, in);
    }

    /** 1 234 567 as "1,2Tr", 3 400 000 000 as "3,4T" (tỷ), 12 300 as "12,3N"; whole numbers below a thousand. */
    public static String compact(long v) {
        if (v < 0) return "—";
        if (v < 1000) return String.valueOf(v);
        String unit;
        double d;
        if (v >= 1_000_000_000L) {
            d = v / 1e9;
            unit = "T";
        } else if (v >= 1_000_000L) {
            d = v / 1e6;
            unit = "Tr";
        } else {
            d = v / 1e3;
            unit = "N";
        }
        String s = d >= 100 ? String.valueOf(Math.round(d)) : String.format(Locale.ROOT, "%.1f", d).replace('.', ',');
        if (s.endsWith(",0")) s = s.substring(0, s.length() - 2);
        return s + unit;
    }

    private static String hunt(String s) {
        if (s.equals("pick")) return "nhặt đồ";
        if (s.startsWith("hit:")) return "đánh boss";
        if (s.startsWith("scan:")) return "dò khu";
        if (s.startsWith("go:")) return "đang đi";
        if (s.startsWith("need:")) return "thiếu: " + s.substring(5);
        if (s.startsWith("wait:")) return "chờ";
        return s;
    }

    private static long num(String v, long def) {
        if (v == null) return def;
        try {
            return Long.parseLong(v.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    /** What a card, a table row and the drawer header show: equal keys need no repaint. */
    public String key() {
        return label + '\u0001' + group + '\u0001' + kind + '\u0001' + state + '\u0001' + slot + '\u0001' + place
            + '\u0001' + engine + '\u0001' + modKind + '\u0001' + mod + '\u0001' + modDetails + '\u0001' + kph + '\u0001'
            + tnPerHour + '\u0001' + petPower;
    }
}
