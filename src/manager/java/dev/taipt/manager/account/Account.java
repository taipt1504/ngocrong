package dev.taipt.manager.account;

import java.util.Objects;
import java.util.UUID;

/** One managed game account. Immutable; edits create a new instance with the same id. */
public final class Account {
    public final String id;
    public final String label;
    public final String username;
    public final String password;
    /** Server by name ("Vũ trụ 4"): the client's built-in list and the list the server sends differ in order. */
    public final String server;
    /** 1..10, or 0 for the first empty slot. */
    public final int preferredSlot;
    /** ProxyManager proxy id, or "" for the machine's own IP. */
    public final String proxyId;
    public final String note;
    /** ModProfile id, or "" when the account is in no mod group. */
    public final String profileId;
    /** Log in again on its own after a busy server, a dropped connection or maintenance (slot/AutoLogin). */
    public final boolean autoLogin;

    public Account(String id, String label, String username, String password, String server, int preferredSlot,
                   String proxyId, String note) {
        this(id, label, username, password, server, preferredSlot, proxyId, note, "");
    }

    public Account(String id, String label, String username, String password, String server, int preferredSlot,
                   String proxyId, String note, String profileId) {
        this(id, label, username, password, server, preferredSlot, proxyId, note, profileId, false);
    }

    public Account(String id, String label, String username, String password, String server, int preferredSlot,
                   String proxyId, String note, String profileId, boolean autoLogin) {
        this.id = id != null && !id.isEmpty() ? id : UUID.randomUUID().toString();
        this.username = username.trim();
        this.label = label == null || label.trim().isEmpty() ? this.username : label.trim();
        this.password = password;
        this.server = server;
        this.preferredSlot = preferredSlot;
        this.proxyId = proxyId != null ? proxyId : "";
        this.note = note != null ? note.trim() : "";
        this.profileId = profileId != null ? profileId : "";
        this.autoLogin = autoLogin;
    }

    public Account withProfile(String newProfileId) {
        return new Account(id, label, username, password, server, preferredSlot, proxyId, note, newProfileId, autoLogin);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Account)) return false;
        Account a = (Account) o;
        return id.equals(a.id) && label.equals(a.label) && username.equals(a.username) && password.equals(a.password)
            && server.equals(a.server) && preferredSlot == a.preferredSlot && proxyId.equals(a.proxyId)
            && note.equals(a.note) && profileId.equals(a.profileId) && autoLogin == a.autoLogin;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username, server);
    }

    @Override
    public String toString() {
        return label + " (" + username + ", " + server + ")"; // never the password
    }
}
