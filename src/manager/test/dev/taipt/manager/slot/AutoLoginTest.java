package dev.taipt.manager.slot;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class AutoLoginTest {
    @Test
    public void transientReasonsAreRetried() {
        assertTrue(AutoLogin.retryable("Quá 45 s chưa vào game."));
        assertTrue(AutoLogin.retryable("Server đông: kết nối lại 51 lần trong 20 phút vẫn chưa vào được."));
        assertTrue(AutoLogin.retryable("Mất kết nối (game báo: Máy chủ đang bảo trì, vui lòng quay lại sau)."));
        assertTrue(AutoLogin.retryable("Game báo: Vui lòng thử lại sau khoảng 5 phút"));
        assertTrue(AutoLogin.retryable("Lỗi nạp game vào slot 2."));
    }

    @Test
    public void aServerMissingFromTheListIsRetriedLater() {
        String why = "Server \"Vũ trụ 15\" không có trong danh sách server của game.";
        assertTrue(AutoLogin.retryable(why));
        assertEquals(300_000L, AutoLogin.delayMs(1, why, false));
    }

    @Test
    public void overloadIsRetriedSooner() {
        assertEquals(5_000L, AutoLogin.delayMs(3, "Game báo: Hệ thống đang quá tải, vui lòng thử lại sau ít phút.", false));
        assertEquals(30_000L, AutoLogin.delayMs(3, "Game báo: Vui lòng chờ một lát nữa [1000]", false));
    }

    @Test
    public void accountAndSetupProblemsAreNotRetried() {
        assertFalse(AutoLogin.retryable("Game báo: Tài khoản hoặc mật khẩu không chính xác"));
        assertFalse(AutoLogin.retryable("Game báo: Tai khoan da bi khoa"));
        assertFalse(AutoLogin.retryable("Mất kết nối (game báo: Tài khoản đã đăng nhập ở nơi khác)."));
        assertFalse(AutoLogin.retryable("Proxy p1 không còn hoặc đang tắt; không đăng nhập bằng IP máy thay thế."));
        assertFalse(AutoLogin.retryable("Hết slot trống (tối đa 10)."));
    }

    @Test
    public void pauseGrowsAndStopsGrowing() {
        assertEquals(30_000L, AutoLogin.delayMs(1, "timeout", false));
        assertEquals(30_000L, AutoLogin.delayMs(2, "timeout", false));
        assertEquals(30_000L, AutoLogin.delayMs(5, "timeout", false));
        assertEquals(30_000L, AutoLogin.delayMs(40, "timeout", false));
    }

    @Test
    public void firstReconnectAfterADropIsQuickUnlessMaintenance() {
        assertEquals(20_000L, AutoLogin.delayMs(1, "Mất kết nối.", true));
        assertEquals(30_000L, AutoLogin.delayMs(2, "Mất kết nối.", true));
        assertEquals(300_000L, AutoLogin.delayMs(1, "Mất kết nối (game báo: Server bảo trì).", true));
    }

    @Test
    public void onlyTheUnansweredLoginCountsAsSilent() {
        assertTrue(AutoLogin.silent("Quá 45 s chưa vào game."));
        assertFalse(AutoLogin.silent("Server đông: 3 phút vẫn chưa vào được."));
        assertFalse(AutoLogin.silent("Game báo: Hệ thống đang quá tải, vui lòng thử lại sau ít phút."));
        assertFalse(AutoLogin.silent("Quá 60 s chưa tới màn chọn server."));
        assertFalse(AutoLogin.silent("Mất kết nối."));
    }

    @Test
    public void silentLoginsWaitLongerEachTimeUpTo30Minutes() {
        long[] want = {45_000L, 120_000L, 300_000L, 600_000L, 1_200_000L, 1_800_000L, 1_800_000L, 1_800_000L};
        for (int n = 1; n <= want.length; n++) {
            assertEquals("pause after silent login " + n, want[n - 1], AutoLogin.silentDelayMs(n));
        }
    }

    @Test
    public void lockWarningsStopAutoLogin() {
        String[] lock = {"Game báo: Đăng nhập sai thông tin nhiều lần", "Game bao: Dang nhap sai thong tin nhieu lan",
            "Game báo: Tài khoản tạm khoá 30 phút", "Game báo: Tài khoản đã bị khoá", "Game báo: Tài khoản bị khóa"};
        for (String why : lock) {
            assertFalse(why, AutoLogin.retryable(why));
            assertTrue(why, AutoLogin.lockout(why));
        }
        assertTrue(AutoLogin.LOCKOUT_STOP.contains("bấm Đăng nhập"));
        assertFalse(AutoLogin.lockout("Game báo: Tài khoản hoặc mật khẩu không chính xác"));
    }

    @Test
    public void aShortWaitIsRetriedAsUsual() {
        String why = "Game báo: Vui lòng chờ một lát nữa [1000]";
        assertTrue(AutoLogin.retryable(why));
        assertFalse(AutoLogin.lockout(why));
        assertEquals(30_000L, AutoLogin.delayMs(1, why, false));
    }

    @Test
    public void aSecondLoginKickIsAShortStayOrTheLoginScreen() {
        String lost = "Mất kết nối (game báo: Máy chủ tắt hoặc mất sóng [2]).";
        assertTrue(AutoLogin.kick(lost, 10_000L, false));
        assertFalse(AutoLogin.kick(lost, AutoLogin.KICK_SESSION_MS, false));
        assertTrue(AutoLogin.kick("Máy chủ tắt hoặc mất sóng [2]", -1L, true));
        assertFalse(AutoLogin.kick("Máy chủ tắt hoặc mất sóng [2]", -1L, false));
        assertFalse(AutoLogin.kick("Quá 45 s chưa vào game.", 10_000L, false));
    }

    @Test
    public void kicksInARowGrowThePause() {
        assertEquals(0L, AutoLogin.kickDelayMs(1));
        assertEquals(300_000L, AutoLogin.kickDelayMs(2));
        assertEquals(600_000L, AutoLogin.kickDelayMs(3));
        assertEquals(1_800_000L, AutoLogin.kickDelayMs(9));
        assertTrue(AutoLogin.retryable("Mất kết nối (game báo: Máy chủ tắt hoặc mất sóng [2]). " + AutoLogin.KICK_NOTE));
    }
}
