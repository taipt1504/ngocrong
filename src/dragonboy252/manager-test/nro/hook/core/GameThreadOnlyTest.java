package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import org.junit.Test;

/**
 * Packets leave from the game thread only (FEATURES.md X12, E24): no class of the mod (java/nro/mod) or of the hook
 * (manager/) starts a thread of its own. A file that sends with Service.gI() never may; any other thread must be
 * listed in ALLOWED, since what it calls may send (AutoThread sent only through AutoChat, AutoAttack...). Gradle runs
 * tests from src/dragonboy252.
 */
public class GameThreadOnlyTest {
   private static final Pattern THREAD = Pattern.compile("new\\s+Thread\\s*\\(|extends\\s+Thread\\b|implements\\s+Runnable\\b");
   /** Files allowed a thread, each with why it never sends (and none may mention Service.gI()): none. */
   private static final List<String> ALLOWED = Arrays.asList(new String[0]);

   @Test
   public void noModOrHookClassSendsFromAThreadOfItsOwn() throws IOException {
      List<File> files = new ArrayList<File>();
      collect(new File("java/nro/mod"), files);
      int mod = files.size();
      collect(new File("manager"), files);
      assertTrue("mod sources found", mod > 10);
      assertTrue("hook sources found", files.size() - mod > 10);
      List<String> bad = new ArrayList<String>();
      for (File f : files) {
         String src = new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8);
         if (THREAD.matcher(src).find() && (src.contains("Service.gI()") || !ALLOWED.contains(f.getPath()))) {
            bad.add(f.getPath());
         }
      }

      assertEquals("threads of the mod or hook", new ArrayList<String>(), bad);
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
