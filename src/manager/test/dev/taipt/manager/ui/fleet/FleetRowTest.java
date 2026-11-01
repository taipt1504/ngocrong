package dev.taipt.manager.ui.fleet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.Test;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.link.ApplyTracker;
import dev.taipt.manager.mod.ModStatus;
import dev.taipt.manager.slot.AccountSession;
import dev.taipt.manager.slot.SlotInfo;

public class FleetRowTest {
    private static final Account A = new Account("a1", "TK 1", "u", "p", "Giả lập", 0, "", "", "g1");

    private static SlotInfo inGame(String... kv) {
        Map<String, String> m = new HashMap<>();
        m.put("screen", "IN_GAME");
        m.put("connected", "true");
        m.put("map", "Làng giả");
        m.put("mapId", "5");
        m.put("zone", "2");
        for (int i = 0; i + 1 < kv.length; i += 2) m.put(kv[i], kv[i + 1]);
        return new SlotInfo(1, SlotInfo.Emu.RUNNING, m, null);
    }

    private static AccountSession session(AccountSession.State st) {
        return new AccountSession(st, st == AccountSession.State.IN_GAME ? 1 : 0, "Nhân vật giả", "Làng giả", "sai mật khẩu", 1,
            ModStatus.compute(java.util.Collections.singletonMap("anquai", "1"),
                java.util.Collections.singletonMap("anquai", "1"), "anquai=ok",
                java.util.Collections.<String, String>emptyMap(), new java.util.HashSet<String>()));
    }

    @Test
    public void farmingAccountShowsPlaceEngineAndRates() {
        FleetRow r = FleetRow.of(A, session(AccountSession.State.IN_GAME),
            inGame("farm.kills", "41", "farm.kph", "2460", "bench.sec", "1800", "bench.tnGain", "600000000"), "Farm",
            0, ApplyTracker.State.OK, false);
        assertEquals(Kind.OK, r.kind);
        assertEquals("Làng giả · khu 2", r.place);
        assertEquals("Tàn sát · 41 quái · 2,5N/giờ", r.engine);
        assertEquals(1_200_000_000L, r.tnPerHour);
        assertEquals("Khớp", r.mod);
        assertEquals("Slot 1", r.slot);
    }

    @Test
    public void captchaAndLostConnectionAreWarningsNotJustColors() {
        FleetRow c = FleetRow.of(A, session(AccountSession.State.IN_GAME), inGame("captcha", "1"), "", 0, null, false);
        assertEquals(Kind.WARN, c.kind);
        assertEquals("Captcha", c.state);
        assertTrue(c.captcha);
        FleetRow d = FleetRow.of(A, session(AccountSession.State.IN_GAME), inGame("connected", "false"), "", 0, null, false);
        assertEquals("Mất kết nối", d.state);
    }

    @Test
    public void failedQueuedAndStoppedAccounts() {
        FleetRow f = FleetRow.of(A, session(AccountSession.State.FAILED), null, "", 0, null, false);
        assertEquals(Kind.ERROR, f.kind);
        assertEquals("sai mật khẩu", f.place);
        FleetRow q = FleetRow.of(A, AccountSession.IDLE, null, "", 3, null, false);
        assertEquals(Kind.WAIT, q.kind);
        assertEquals("thứ 3 trong hàng đợi", q.place);
        FleetRow s = FleetRow.of(A, session(AccountSession.State.IN_GAME), inGame(), "", 0, ApplyTracker.State.OK, true);
        assertEquals("Đang dừng", s.mod);
        assertEquals("Đang dừng", s.engine);
        FleetRow w = FleetRow.of(A, AccountSession.IDLE, null, "", 0, ApplyTracker.State.WAIT_GAME, false);
        assertEquals("Chờ vào game", w.mod);
        assertEquals(-1, w.tnPerHour);
    }

    @Test
    public void keyChangesOnlyWithWhatIsShown() {
        FleetRow a = FleetRow.of(A, session(AccountSession.State.IN_GAME), inGame("farm.kills", "1"), "", 0, null, false);
        FleetRow b = FleetRow.of(A, session(AccountSession.State.IN_GAME), inGame("farm.kills", "1"), "", 0, null, false);
        FleetRow c = FleetRow.of(A, session(AccountSession.State.IN_GAME), inGame("farm.kills", "2"), "", 0, null, false);
        assertEquals(a.key(), b.key());
        assertNotEquals(a.key(), c.key());
    }

    @Test
    public void compactNumbersUseVietnameseUnits() {
        assertEquals("999", FleetRow.compact(999));
        assertEquals("12,3N", FleetRow.compact(12_300));
        assertEquals("1,2Tr", FleetRow.compact(1_234_567));
        assertEquals("3,4T", FleetRow.compact(3_400_000_000L));
        assertEquals("2T", FleetRow.compact(2_000_000_000L));
        assertEquals("—", FleetRow.compact(-1));
    }
}
