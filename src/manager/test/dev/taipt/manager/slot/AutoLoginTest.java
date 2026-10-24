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
}
