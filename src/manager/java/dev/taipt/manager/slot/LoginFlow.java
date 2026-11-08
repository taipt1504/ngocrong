package dev.taipt.manager.slot;

/**
 * What the login of one account does next, decided from one poll (moved out of SlotController.advance, audit
 * 2026-11-07 R4). Pure: SlotController carries the step out (sends, logs, fails).
 */
final class LoginFlow {
    private LoginFlow() {
    }

    /** Next step while the game loads (LOADING, READY). */
    enum Load {
        /** Nothing to do this poll. */
        WAIT,
        /** The game failed to load. */
        LOAD_ERROR,
        /** On the server list with the game data: send the login now. */
        LOGIN,
        /** On the server list with the data, but the dialing slots are full: wait for one. */
        WAIT_DIAL,
        /** On the server list without the data: ask the download and wait. */
        DOWNLOAD,
        /** Back on the login screen offline (after "quá tải"): put the game back on the server list. */
        NUDGE,
        /** The server list never came. */
        TIMEOUT,
        /** The game runs now: READY. */
        RUNNING
    }

    /**
     * @param dataReady the game data is there ("ready"); dataPending: a download is under way or needed
     * @param dialFull auto login on and the slots dialing a crowded server are at the limit
     * @param nudgeDue the last nudge is NUDGE_MS old and this is the 1 s timer
     */
    static Load load(SlotInfo.Emu emu, SlotInfo.Screen screen, boolean hasServers, boolean dataReady, boolean dataPending,
        boolean dialFull, boolean connected, boolean nudgeDue, boolean deadlinePassed, boolean loading) {
        boolean running = emu == SlotInfo.Emu.RUNNING;
        if (emu == SlotInfo.Emu.ERROR) return Load.LOAD_ERROR;
        if (running && screen == SlotInfo.Screen.SERVER_LIST && hasServers && dataReady) {
            return dialFull ? Load.WAIT_DIAL : Load.LOGIN;
        }
        if (running && screen == SlotInfo.Screen.SERVER_LIST && dataPending) return Load.DOWNLOAD;
        if (running && screen == SlotInfo.Screen.LOGIN && !connected && nudgeDue) return Load.NUDGE;
        if (deadlinePassed) return Load.TIMEOUT;
        if (loading && running) return Load.RUNNING;
        return Load.WAIT;
    }

    /** Next step after the login command (LOGGING_IN). */
    enum Login {
        WAIT,
        /** The game screen: in game. */
        IN_GAME,
        /** The hook reported a login error after our command. */
        ERROR,
        /** A new dialog appeared after the grace time: the game's own error (or a kick). */
        DIALOG,
        /** The deadline passed. */
        TIMEOUT,
        /** The 1 s timer while waiting: the crowded-server bookkeeping. */
        BUSY
    }

    /**
     * @param errorAfterPost the snapshot is newer than the command and carries an error
     * @param newDialog a dialog other than the one at the command, past DIALOG_GRACE_MS
     */
    static Login login(boolean inGame, boolean errorAfterPost, boolean newDialog, boolean deadlinePassed, boolean timerTick) {
        if (inGame) return Login.IN_GAME;
        if (errorAfterPost) return Login.ERROR;
        if (newDialog) return Login.DIALOG;
        if (deadlinePassed) return Login.TIMEOUT;
        return timerTick ? Login.BUSY : Login.WAIT;
    }
}
