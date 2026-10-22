package dev.taipt.manager.slot;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.junit.Test;

import dev.taipt.manager.account.Account;

public class LoginOrchestratorTest {
    /** Logs in after a short delay with a scripted outcome; records when each login started. */
    static final class FakeTarget implements LoginTarget {
        final Map<String, AccountSession.State> outcome = new HashMap<>();
        final Map<String, AccountSession> sessions = new ConcurrentHashMap<>();
        final List<String> calls = Collections.synchronizedList(new ArrayList<>());
        final List<Long> callTimes = Collections.synchronizedList(new ArrayList<>());

        @Override
        public void login(Account a) {
            calls.add(a.id);
            callTimes.add(System.currentTimeMillis());
            int attempt = session(a.id).attempt + 1;
            sessions.put(a.id, new AccountSession(AccountSession.State.LOADING, 1, "", "", "", attempt));
            new Thread(() -> {
                try {
                    Thread.sleep(30);
                } catch (InterruptedException ignored) {
                }
                AccountSession.State end = outcome.getOrDefault(a.id, AccountSession.State.IN_GAME);
                sessions.put(a.id, new AccountSession(end, 1, "", "", "", attempt));
            }).start();
        }

        @Override
        public AccountSession session(String accountId) {
            return sessions.getOrDefault(accountId, AccountSession.IDLE);
        }
    }

    private static Account acc(String id) {
        return new Account(id, id, "user_" + id, "p", "Vũ trụ 1", 0, "", "");
    }

    @Test
    public void logsInEveryAccountInOrderWithTheGapBetween() throws Exception {
        FakeTarget t = new FakeTarget();
        LoginOrchestrator o = new LoginOrchestrator(t, 5);
        assertTrue(o.start(Arrays.asList(acc("a"), acc("b"), acc("c")), 200, true));
        o.join();
        assertEquals(Arrays.asList("a", "b", "c"), t.calls);
        for (int i = 1; i < t.callTimes.size(); i++) {
            assertTrue("gap " + i, t.callTimes.get(i) - t.callTimes.get(i - 1) >= 200);
        }
        assertFalse(o.running());
        assertEquals(3, o.done());
        assertTrue(o.queued().isEmpty());
    }

    @Test
    public void stopsOnFirstFailureAndNeverRetriesIt() throws Exception {
        FakeTarget t = new FakeTarget();
        t.outcome.put("b", AccountSession.State.FAILED);
        LoginOrchestrator o = new LoginOrchestrator(t, 5);
        o.start(Arrays.asList(acc("a"), acc("b"), acc("c")), 10, true);
        o.join();
        assertEquals(Arrays.asList("a", "b"), t.calls);
    }

    @Test
    public void continuesPastFailureWhenAskedButStillLogsFailedAccountOnce() throws Exception {
        FakeTarget t = new FakeTarget();
        t.outcome.put("b", AccountSession.State.FAILED);
        LoginOrchestrator o = new LoginOrchestrator(t, 5);
        o.start(Arrays.asList(acc("a"), acc("b"), acc("c")), 10, false);
        o.join();
        assertEquals(Arrays.asList("a", "b", "c"), t.calls);
    }

    @Test
    public void skipsAccountsAlreadyInGameOrLoggingIn() throws Exception {
        FakeTarget t = new FakeTarget();
        t.sessions.put("a", new AccountSession(AccountSession.State.IN_GAME, 1, "", "", "", 1));
        t.sessions.put("b", new AccountSession(AccountSession.State.LOGGING_IN, 2, "", "", "", 1));
        LoginOrchestrator o = new LoginOrchestrator(t, 5);
        o.start(Arrays.asList(acc("a"), acc("b"), acc("c")), 10, true);
        o.join();
        assertEquals(Collections.singletonList("c"), t.calls);
        assertEquals(3, o.done());
    }

    @Test
    public void earlierFailureIsNotMistakenForThisAttemptsResult() throws Exception {
        FakeTarget t = new FakeTarget();
        t.sessions.put("a", new AccountSession(AccountSession.State.FAILED, 1, "", "", "old", 4));
        LoginOrchestrator o = new LoginOrchestrator(t, 5);
        o.start(Arrays.asList(acc("a"), acc("b")), 10, true); // a now succeeds, so b must run
        o.join();
        assertEquals(Arrays.asList("a", "b"), t.calls);
    }

    @Test
    public void stopDuringThePauseLeavesTheRestUntouched() throws Exception {
        FakeTarget t = new FakeTarget();
        LoginOrchestrator o = new LoginOrchestrator(t, 5);
        o.start(Arrays.asList(acc("a"), acc("b"), acc("c")), 5_000, true);
        long end = System.currentTimeMillis() + 2_000;
        while (o.waitingFor().isEmpty() && System.currentTimeMillis() < end) {
            Thread.sleep(5);
        }
        assertEquals("b", o.waitingFor());
        o.stop();
        o.join();
        assertEquals(Collections.singletonList("a"), t.calls);
        assertFalse(o.running());
    }

    @Test
    public void refusesASecondRunWhileOneIsGoing() throws Exception {
        FakeTarget t = new FakeTarget();
        LoginOrchestrator o = new LoginOrchestrator(t, 5);
        assertTrue(o.start(Arrays.asList(acc("a"), acc("b")), 300, true));
        assertFalse(o.start(Collections.singletonList(acc("c")), 10, true));
        o.join();
        assertFalse(t.calls.contains("c"));
    }
}
