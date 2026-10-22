package dev.taipt.manager.slot;

import dev.taipt.manager.account.Account;

/** What LoginOrchestrator needs from SlotController; a fake in tests. */
public interface LoginTarget {
    /** Starts logging the account in; returns at once. */
    void login(Account a);

    /** Current state of the account, AccountSession.IDLE when unknown. */
    AccountSession session(String accountId);
}
