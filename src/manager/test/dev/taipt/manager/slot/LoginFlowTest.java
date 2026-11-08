package dev.taipt.manager.slot;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import dev.taipt.manager.slot.SlotInfo.Emu;
import dev.taipt.manager.slot.SlotInfo.Screen;

/**
 * DoD (Tự đăng nhập): a loaded game on the server list with its data logs in at once, or waits while the slots dialing a
 * crowded server are full; without its data it downloads first; a game back on the login screen offline is put back
 * on the server list; after the command, the game screen wins over an error, an error over a dialog, a dialog over
 * the deadline.
 */
public class LoginFlowTest {
    private static LoginFlow.Load load(Emu emu, Screen screen, boolean servers, boolean ready, boolean pending,
        boolean dialFull, boolean connected, boolean nudge, boolean late, boolean loading) {
        return LoginFlow.load(emu, screen, servers, ready, pending, dialFull, connected, nudge, late, loading);
    }

    @Test
    public void aFailedLoadFailsFirst() {
        assertEquals(LoginFlow.Load.LOAD_ERROR, load(Emu.ERROR, Screen.SERVER_LIST, true, true, false, false, true, true, true, true));
    }

    @Test
    public void theServerListWithDataLogsInUnlessTheDialingSlotsAreFull() {
        assertEquals(LoginFlow.Load.LOGIN, load(Emu.RUNNING, Screen.SERVER_LIST, true, true, false, false, true, false, true, false));
        assertEquals(LoginFlow.Load.WAIT_DIAL, load(Emu.RUNNING, Screen.SERVER_LIST, true, true, false, true, true, false, false, false));
        assertEquals("no server list yet: the deadline", LoginFlow.Load.TIMEOUT,
            load(Emu.RUNNING, Screen.SERVER_LIST, false, true, false, false, true, false, true, false));
    }

    @Test
    public void withoutTheDataItDownloads() {
        assertEquals(LoginFlow.Load.DOWNLOAD, load(Emu.RUNNING, Screen.SERVER_LIST, true, false, true, false, true, false, true, false));
    }

    @Test
    public void offlineOnTheLoginScreenIsNudgedBackOnTheTimer() {
        assertEquals(LoginFlow.Load.NUDGE, load(Emu.RUNNING, Screen.LOGIN, true, true, false, false, false, true, true, false));
        assertEquals("connected: not nudged", LoginFlow.Load.WAIT,
            load(Emu.RUNNING, Screen.LOGIN, true, true, false, false, true, true, false, false));
    }

    @Test
    public void aRunningGameIsReadyAndALoadingOneWaits() {
        assertEquals(LoginFlow.Load.RUNNING, load(Emu.RUNNING, Screen.SPLASH, false, false, false, false, false, false, false, true));
        assertEquals(LoginFlow.Load.WAIT, load(Emu.LOADING, Screen.UNKNOWN, false, false, false, false, false, false, false, true));
        assertEquals(LoginFlow.Load.WAIT, load(Emu.RUNNING, Screen.SPLASH, false, false, false, false, false, false, false, false));
    }

    @Test
    public void afterTheCommandInGameThenErrorThenDialogThenDeadline() {
        assertEquals(LoginFlow.Login.IN_GAME, LoginFlow.login(true, true, true, true, true));
        assertEquals(LoginFlow.Login.ERROR, LoginFlow.login(false, true, true, true, true));
        assertEquals(LoginFlow.Login.DIALOG, LoginFlow.login(false, false, true, true, true));
        assertEquals(LoginFlow.Login.TIMEOUT, LoginFlow.login(false, false, false, true, true));
        assertEquals(LoginFlow.Login.BUSY, LoginFlow.login(false, false, false, false, true));
        assertEquals(LoginFlow.Login.WAIT, LoginFlow.login(false, false, false, false, false));
    }
}
