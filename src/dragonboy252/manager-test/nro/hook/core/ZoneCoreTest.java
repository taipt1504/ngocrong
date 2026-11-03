package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.Test;

/** ZoneCore (FEATURES.md 4.5, P1.5): the chooser, the server's back-off, the one sender of 21 and 29. */
public class ZoneCoreTest {
   /** The low-HP guard's zone (Recover): the most crowded other zone that is not full, whatever the gain. */
   @Test
   public void theBusiestOtherZoneThatIsNotFull() {
      int[] zones = {0, 1, 2, 3};
      int[] max = {15, 15, 15, 15};
      assertEquals(2, ZoneCore.busiest(zones, new int[]{3, 1, 9, 15}, max, 0)); // 3 is full
      assertEquals(1, ZoneCore.busiest(zones, new int[]{9, 2, 2, 0}, max, 0)); // ours never; the first of equals
      assertEquals(3, ZoneCore.busiest(zones, new int[]{0, 0, 0, 1}, max, 2)); // also with fewer players than ours
      assertEquals(-1, ZoneCore.busiest(new int[]{0, 1}, new int[]{4, 15}, new int[]{15, 15}, 0)); // only full ones
   }

   @Test
   public void oneChooserDecidesTheOthersOnlyAsk() {
      assertEquals(0, ZoneCore.holderRank(false, false));
      assertEquals(ZoneCore.HOP, ZoneCore.holderRank(true, false));
      assertEquals(ZoneCore.HUNT, ZoneCore.holderRank(true, true));
      assertTrue("nobody holds: Go back asks and gets it", ZoneCore.allowed(ZoneCore.ASK, 0));
      assertFalse("Tự đổi khu holds: Go back's zone is refused", ZoneCore.allowed(ZoneCore.ASK, ZoneCore.HOP));
      assertTrue(ZoneCore.allowed(ZoneCore.HOP, ZoneCore.HOP));
      assertFalse("a hunter holds: the farm's hop waits", ZoneCore.allowed(ZoneCore.HOP, ZoneCore.HUNT));
      assertTrue("the manager's act zone (Rà boss, a command) is above all", ZoneCore.allowed(ZoneCore.MANAGER, ZoneCore.HUNT));
   }

   @Test
   public void theServersWaitBacksOffThatLong() {
      assertEquals(5, ZoneCore.waitSeconds("Không thể đổi khu vực lúc này, vui lòng đợi 5s"));
      assertEquals(4, ZoneCore.waitSeconds("Chưa thể chuyển khu vực lúc này vui lòng chờ 4 giây nữa"));
      assertEquals(12, ZoneCore.waitSeconds("Chưa thể chuyển khu vực lúc này, vui lòng chờ 12 giây"));
      assertEquals(-1, ZoneCore.waitSeconds("Bạn nhận được 5 vàng"));
      assertEquals(-1, ZoneCore.waitSeconds("Vui lòng đợi 60 giây để đổi cờ")); // not a zone notice
      assertEquals(-1, ZoneCore.waitSeconds(null));
      assertTrue(ZoneCore.fullNotice("Khu vực đã đầy"));
      assertTrue(ZoneCore.fullNotice("Khu vực này đã đầy"));
      assertFalse(ZoneCore.fullNotice("Hành trang đã đầy"));
      long t = 9000000L;
      assertEquals(0L, ZoneCore.wait(t, t - 6000L, 0L));
      assertEquals(1000L, ZoneCore.wait(t, t - 4000L, 0L)); // the 5 s gap
      assertEquals(8000L, ZoneCore.wait(t, t - 4000L, t + 8000L)); // the server said 8 s more
      assertEquals(0L, ZoneCore.wait(t + 8000L, t - 4000L, t + 8000L));
   }

   /** Go back and Về nhà hồi phục take their own zone's refusal after their join, never another zone's. */
   @Test
   public void theAskersTakeTheirOwnRefusal() throws IOException {
      assertTrue(ZoneCore.refusedZone(5, 5));
      assertFalse("another zone's refusal stays for its caller", ZoneCore.refusedZone(4, 5));
      assertFalse("nothing refused", ZoneCore.refusedZone(-1, 5));
      assertFalse(ZoneCore.refusedZone(-1, -1));
      String gb = new String(Files.readAllBytes(new File("manager/nro/hook/core/GoBackTask.java").toPath()), StandardCharsets.UTF_8);
      String hr = new String(Files.readAllBytes(new File("manager/nro/hook/supply/HomeRest.java").toPath()), StandardCharsets.UTF_8);
      assertTrue(gb.contains("ZoneCore.takeFailedZone(zone)"));
      assertTrue(hr.contains("ZoneCore.takeFailedZone(fromZone)"));
   }

   /** In the hook only ZoneCore sends 21 and 29; the zone grid's tap (hook/ui) is the player's own. */
   @Test
   public void onlyZoneCoreSendsZonePackets() throws IOException {
      Pattern p = Pattern.compile("\\.(requestChangeZone|openUIZone)\\s*\\(");
      List<File> files = new ArrayList<File>();
      collect(new File("manager"), files);
      collect(new File("java/nro/mod"), files);
      List<String> bad = new ArrayList<String>();
      for (File f : files) {
         String path = f.getPath();
         if (path.endsWith("ZoneCore.java") || path.indexOf("hook" + File.separator + "ui") >= 0) continue;
         Matcher m = p.matcher(new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8));
         if (m.find()) bad.add(path);
      }

      assertEquals(new ArrayList<String>(), bad);
   }

   private static void collect(File dir, List<File> out) {
      File[] list = dir.listFiles();
      assertTrue(dir + " exists", list != null);
      for (File f : list) {
         if (f.isDirectory()) collect(f, out);
         else if (f.getName().endsWith(".java")) out.add(f);
      }
   }
}
