package dev.taipt.manager.slot;

import dev.taipt.manager.mod.ModStatus;

/** Login state of one account, as tracked by SlotController. Immutable. */
public final class AccountSession {
    public enum State {
        IDLE("Chưa đăng nhập"),
        LOADING("Đang tải game"),
        READY("Chờ chọn server"),
        LOGGING_IN("Đang đăng nhập"),
        IN_GAME("Trong game"),
        FAILED("Lỗi"),
        /** Auto login: the next attempt is scheduled; the slot is closed meanwhile. */
        WAITING("Chờ đăng nhập lại"),
        DISCONNECTED("Mất kết nối");

        public final String label;

        State(String label) {
            this.label = label;
        }

        /** A login is in progress: the account cannot be started again or deleted. */
        public boolean busy() {
            return this == LOADING || this == READY || this == LOGGING_IN;
        }
    }

    public static final AccountSession IDLE = new AccountSession(State.IDLE, 0, "", "", "", 0);

    public final State state;
    /** Slot the account runs in, 0 when none. */
    public final int slotId;
    public final String charName;
    public final String map;
    /** Why the login failed (FAILED) or "" */
    public final String error;
    /** Number of login attempts started for this account; lets a caller tell this attempt's result from an older one. */
    public final int attempt;
    /** Mod group status after the last apply; NONE when no group or not applied yet. */
    public final ModStatus mod;

    public AccountSession(State state, int slotId, String charName, String map, String error, int attempt) {
        this(state, slotId, charName, map, error, attempt, ModStatus.NONE);
    }

    public AccountSession(State state, int slotId, String charName, String map, String error, int attempt,
                          ModStatus mod) {
        this.state = state;
        this.slotId = slotId;
        this.charName = charName != null ? charName : "";
        this.map = map != null ? map : "";
        this.error = error != null ? error : "";
        this.attempt = attempt;
        this.mod = mod;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof AccountSession)) return false;
        AccountSession a = (AccountSession) o;
        return state == a.state && slotId == a.slotId && attempt == a.attempt && charName.equals(a.charName)
            && map.equals(a.map) && error.equals(a.error) && mod.state == a.mod.state && mod.details.equals(a.mod.details);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(state, slotId, attempt, charName, map, error);
    }
}
