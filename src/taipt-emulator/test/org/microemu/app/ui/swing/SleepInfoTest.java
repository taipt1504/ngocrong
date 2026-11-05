package org.microemu.app.ui.swing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.util.Hashtable;

import org.junit.Test;

/** The sleep screen's lines (SleepInfo) from a game snapshot: made-up names and figures. */
public class SleepInfoTest {
   private static Hashtable<String, String> inGame() {
      Hashtable<String, String> h = new Hashtable<>();
      h.put("screen", "IN_GAME");
      h.put("char", "TestChar");
      h.put("map", "Map A");
      h.put("zone", "5");
      h.put("me.hp", "1200/1500");
      return h;
   }

   @Test
   public void noSnapshotShowsTheTabState() {
      assertEquals("Tab 2 · Trống", SleepInfo.tabLine(2, null, SleepInfo.stateText(EmulatorSlotPanel.State.EMPTY)));
      assertEquals("Tab 1 · Đang chạy", SleepInfo.tabLine(1, null, SleepInfo.stateText(EmulatorSlotPanel.State.RUNNING)));
   }

   @Test
   public void outOfGameShowsTheScreen() {
      Hashtable<String, String> h = new Hashtable<>();
      h.put("screen", "LOGIN");
      assertEquals("Tab 1 · LOGIN · Ping: –", SleepInfo.tabLine(1, h, "Đang chạy"));
   }

   @Test
   public void farmOffNoBenchNoPing() {
      assertEquals("Tab 1 · TestChar · Map A khu 5 · HP 1200/1500 · Tàn sát: tắt · Ping: –",
         SleepInfo.tabLine(1, inGame(), "Đang chạy"));
   }

   @Test
   public void farmingWithTnPerHourAndPing() {
      Hashtable<String, String> h = inGame();
      h.put("farm.state", "attack");
      h.put("farm.kills", "120");
      h.put("farm.kph", "900");
      h.put("bench.sec", "3600");
      h.put("bench.tnGain", "1234567");
      h.put("net.ping", "42");
      assertEquals("Tab 3 · TestChar · Map A khu 5 · HP 1200/1500 · Tàn sát: attack, 120 quái, 900/giờ"
         + " · TN +1.2M (1.2M/giờ) · Ping: 42 ms", SleepInfo.tabLine(3, h, "Đang chạy"));
   }

   @Test
   public void tnPerHourOnlyAfterAMinute() {
      Hashtable<String, String> h = inGame();
      h.put("bench.sec", "59");
      h.put("bench.tnGain", "5000");
      assertEquals("Tab 1 · TestChar · Map A khu 5 · HP 1200/1500 · Tàn sát: tắt · TN +5.0K · Ping: –",
         SleepInfo.tabLine(1, h, "Đang chạy"));
   }

   @Test
   public void ping() {
      Hashtable<String, String> h = new Hashtable<>();
      assertEquals("Ping: –", SleepInfo.ping(h));
      h.put("net.ping", "-1");
      assertEquals("Ping: –", SleepInfo.ping(h));
      h.put("net.ping", "0");
      assertEquals("Ping: 0 ms", SleepInfo.ping(h));
      h.put("net.ping", "x");
      assertEquals("Ping: –", SleepInfo.ping(h));
   }

   @Test
   public void jvmLine() {
      assertEquals("JVM: heap 512 / 2048 MB · 48 luồng · chạy 01:02:03",
         SleepInfo.jvmLine(512L << 20, 2048L << 20, 48, 3723000L));
   }

   @Test
   public void compact() {
      assertEquals("950", SleepInfo.compact(950));
      assertEquals("12.3K", SleepInfo.compact(12345));
      assertEquals("4.5M", SleepInfo.compact(4500000));
      assertEquals("1.2B", SleepInfo.compact(1200000000L));
   }

   @Test
   public void noHookNoSnapshot() {
      assertNull(SleepInfo.snapshot(null));
      assertNull("a loader without nro.ManagerHook", SleepInfo.snapshot(SleepInfoTest.class.getClassLoader()));
   }
}
