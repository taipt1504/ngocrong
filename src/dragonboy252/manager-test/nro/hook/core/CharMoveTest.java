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

/**
 * No charMove of our own but the one teleport (FEATURES.md P0.8, X13-X16, E9): in the mod (java/nro/mod) and the hook
 * (manager/) the move packet is sent only by FarmEngine.teleportTo, the single teleport step behind teleportToward
 * (Tàn sát, event hunter, akb with TDLT; Auto map and Go back trips through MoveCore when mapmove = 1, user decision
 * 2026-11-02). Walking is the stock walk (a MovePoint), whose own code sends the moves.
 * Gradle runs tests from src/dragonboy252.
 */
public class CharMoveTest {
   private static final Pattern CHAR_MOVE = Pattern.compile("\\.charMove\\s*\\(");
   private static final String HOP = "manager/nro/hook/farm/FarmEngine.java";

   @Test
   public void onlyTheHopSendsCharMove() throws IOException {
      List<File> files = new ArrayList<File>();
      collect(new File("java/nro/mod"), files);
      collect(new File("manager"), files);
      List<String> bad = new ArrayList<String>();
      int hop = 0;
      for (File f : files) {
         String src = read(f.getPath());
         int n = count(src);
         if (f.getPath().equals(HOP)) {
            int from = src.indexOf("static void teleportTo(Char me");
            assertTrue("FarmEngine.teleportTo", from >= 0);
            String body = src.substring(from, src.indexOf("\n   }\n", from));
            hop = count(body);
            n -= hop;
         }

         if (f.getPath().equals("manager/nro/hook/core/PickCore.java")) {
            n -= 3; // Auto nhặt's teleport onto an item as MOD DP 250 (user 2026-11-24: DP is the reference)
         }

         if (n > 0) {
            bad.add(f.getPath() + " x" + n);
         }
      }

      assertEquals("the hop: one charMove", 1, hop);
      assertEquals("charMove outside FarmEngine.teleportTo", new ArrayList<String>(), bad);
   }

   @Test
   public void noMapEntryNudgeNorPathWalkOfOurOwn() throws IOException {
      assertFalse(read("java/nro/net/Controller.java").contains("nudgeCharMove"));
      assertFalse(new File("java/nro/mod/xmap/AutoMove.java").exists());
      assertFalse(read("java/nro/mod/TaiptMod.java").contains("teleportTo"));
   }

   private static int count(String s) {
      Matcher m = CHAR_MOVE.matcher(s);
      int n = 0;
      while (m.find()) n++;
      return n;
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }

   private static void collect(File dir, List<File> out) {
      File[] list = dir.listFiles();
      assertTrue(dir + " exists", list != null);
      for (File f : list) {
         if (f.isDirectory()) {
            collect(f, out);
         } else if (f.getName().endsWith(".java")) {
            out.add(f);
         }
      }
   }
}
