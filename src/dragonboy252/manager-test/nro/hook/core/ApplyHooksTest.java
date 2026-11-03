package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

/**
 * tools/manager/apply_hooks.py puts the hook calls and the EventBus posts back after a regen and is safe to run twice
 * (FEATURES.md P1.1). It runs on a copy in a temp dir only, never on the tree: the committed files with every hook
 * edit taken out stand for a fresh regen. Gradle runs tests from src/dragonboy252.
 */
public class ApplyHooksTest {
   private static final String SCRIPT = "../../tools/manager/apply_hooks.py";
   private static final String[] FILES = {"GameCanvas.java", "model/Char.java", "mod/TaiptMod.java", "net/Controller.java", "net/Controller2.java",
      "ui/Panel.java", "screen/GameScr.java", "ui/Menu.java", "ui/ChatPopup.java", "net/Service.java"};
   private static final String NOTE = " // Control Manager: event for the game thread";
   /** inserted lines of the client UI call sites (docs/design/client-ui.md 4.2) */
   private static final String UI_NOTE = " // Control Manager: UI";
   private static final String UI_CALL = " // Control Manager: UI (client-ui.md)";
   /** stock code replaced by a call into nro.hook.ui: {the call line without UI_CALL, the stock code} */
   private static final String[][] UI_CALLS = {
      {"      nro.hook.ui.Hud.paintDebug(this.g);",
         "      mFont mfont = mFont.tahoma_7_green;\n      if (fps < 20) {\n         mfont = mFont.tahoma_7_red;\n"
            + "      } else if (fps < 40) {\n         mfont = mFont.tahoma_7_yellow;\n      }\n\n"
            + "      mfont.drawString(this.g, String.valueOf(fps), 0, 0, 0, mFont.tahoma_7);\n"},
      {"      Panel.WIDTH_PANEL = nro.hook.ui.UiLayout.panelWidth(w);",
         "      Panel.WIDTH_PANEL = 176;\n      if (176 > w) {\n         Panel.WIDTH_PANEL = w;\n      }\n"},
      {"         this.left.x = nro.hook.ui.UiLayout.closeX(this.position, this.X, this.W);", "         this.left.x = 156;\n"},
      {"            nro.hook.ui.ModStrip.paint(g);", "            ModInfoOverlay.paintModInfo(g);\n"},
      {"                  this.waitToPerform = nro.hook.ui.UiWaits.MENU_TAP;", "                  this.waitToPerform = 10;\n"},
      {"      performDelay = nro.hook.ui.UiWaits.CHAT_POPUP;", "      performDelay = 10;\n"},
      {"      this.timeShow = nro.hook.ui.UiWaits.PANEL_LOCK;", "      this.timeShow = 20;\n"},
      {"         this.cmvx = (this.cmtoX - this.cmx) * nro.hook.ui.UiWaits.SLIDE_GAIN;", "         this.cmvx = this.cmtoX - this.cmx << 2;\n"},
      {"         nro.hook.ui.UiZone.fire(this);", "         this.isChangeZone = true;\n         GameCanvas.panel.hide();\n"},
      {"            switch (nro.hook.ui.UiMenus.toolCase(this.selected)) {", "            switch (this.selected) {\n"},
      {"         } else if (!nro.hook.ui.Hud.paintTopBar(g)) {", "         } else {\n"},
      {"            for (int j9 = 0; !nro.hook.ui.Hud.ownsBuffs() && j9 < Char.vItemTime.size(); j9++) {",
         "            for (int j9 = 0; j9 < Char.vItemTime.size(); j9++) {\n"},
      {"         if (!nro.hook.ui.UiBag.secondTap(this) && !this.disableClose", "         if (!this.disableClose\n"},
      {"                        if (this.currentTabIndex == 2 && !nro.hook.ui.UiSkillDrag.update(this)) {",
         "                        if (this.currentTabIndex == 2) {\n"},
      {"      popup.cy = nro.hook.ui.UiDetail.top(this, popup, GameCanvas.menu.menuY - popup.ch);",
         "      popup.cy = GameCanvas.menu.menuY - popup.ch;\n"},
      {"         this.cy = nro.hook.ui.UiMenuV.popupTop(GameCanvas.menu, this.ch);", "         this.cy = GameCanvas.menu.menuY - this.ch;\n"},
   };

   @Test
   public void putsEveryHookBackOnAPlainTreeAndASecondRunChangesNothing() throws Exception {
      File root = Files.createTempDirectory("apply-hooks").toFile();
      try {
         File nro = new File(root, "src/dragonboy252/java/nro");
         for (String f : FILES) {
            String live = read(new File("java/nro/" + f));
            String plain = plain(f, live);
            assertNotEquals(f + " has hook edits to take out", live, plain);
            File to = new File(nro, f);
            to.getParentFile().mkdirs();
            Files.write(to.toPath(), plain.getBytes(StandardCharsets.UTF_8));
         }

         String first = run(root);
         assertTrue(first, first.contains("net/Controller.java: patched"));
         assertTrue(first, first.contains("net/Controller2.java: patched"));
         for (String f : FILES) {
            assertEquals(f + ": the script gives back the committed file", read(new File("java/nro/" + f)), read(new File(nro, f)));
         }

         String second = run(root);
         assertFalse(second, second.contains(": patched"));
         for (String f : FILES) {
            assertEquals(f + ": unchanged by a second run", read(new File("java/nro/" + f)), read(new File(nro, f)));
         }
      } finally {
         delete(root);
      }
   }

   @Test
   public void theNetworkThreadOnlyPostsInTheInsertedLines() throws IOException {
      int posts = 0;
      for (String f : new String[] {"net/Controller.java", "net/Controller2.java"}) {
         for (String line : read(new File("java/nro/" + f)).split("\n")) {
            if (line.endsWith(NOTE)) {
               posts++;
               assertTrue(line, line.trim().startsWith("nro.hook.core.EventBus.post("));
               assertFalse("never reads the message itself: " + line, line.contains("msg."));
            }
         }
      }

      assertTrue("posts found: " + posts, posts >= 20);
   }

   /** The hook methods the network thread calls (Controller, Char.addInfo) post and change no state of the hook (E24). */
   @Test
   public void theHookMethodsTheNetworkThreadCallsOnlyPost() throws IOException {
      String hook = read(new File("manager/nro/ManagerHook.java"));
      String drop = read(new File("manager/nro/hook/item/DropQueue.java"));
      String[][] bodies = {
         {"onPick", body(hook, "public static void onPick(")},
         {"onChat", body(hook, "public static void onChat(")},
         {"takePrompt", body(drop, "public static boolean takePrompt(")},
      };
      for (String[] b : bodies) {
         assertTrue(b[0], b[1].contains("EventBus.post("));
         for (String state : new String[] {"PickLog", "EventHunter", "PetKeeper", "prompted =", "promptType", "promptWhere"}) {
            assertFalse(b[0] + " touches " + state, b[1].contains(state));
         }
      }
   }

   private static String body(String src, String signature) {
      int from = src.indexOf(signature);
      assertTrue(signature, from >= 0);
      return src.substring(from, src.indexOf("\n   }\n", from));
   }

   /** The committed source with every edit of apply_hooks.py taken out: what a regen gives before the script. */
   private static String plain(String f, String s) {
      List<String> keep = new ArrayList<String>();
      for (String line : s.split("\n", -1)) {
         if (!line.endsWith(NOTE) && !line.endsWith(UI_NOTE)) {
            keep.add(line);
         }
      }

      s = String.join("\n", keep);
      for (String[] call : UI_CALLS) {
         s = s.replace(call[0] + UI_CALL + "\n", call[1]);
      }

      assertFalse(f + ": every UI call has its stock code in UI_CALLS", s.contains(UI_CALL));
      s = s.replace("   public final void update() {\n      ManagerHook.tick();\n", "   public final void update() {\n");
      s = s.replace("      if (!nro.hook.combat.CombatCore.attackPacket(type)) { // Control Manager: E3 floor\n         return;\n      }\n\n", "");
      s = s.replace("   public final void paint(Graphics gx) {\n      if (!ManagerHook.shouldPaint()) {\n         return;\n      }\n\n",
         "   public final void paint(Graphics gx) {\n");
      s = s.replace("   public final void addInfo(String info) {\n      nro.ManagerHook.onChat(this, info);\n", "   public final void addInfo(String info) {\n");
      s = s.replace("      nro.ManagerHook.periodicRequests();\n",
         "      if (GameCanvas.gameTick % 20 == 0) {\n         Service.gI().openUIZone();\n      }\n\n"
            + "      if (TileMap.mapID == Char.myCharz().cgender + 21 && GameCanvas.gameTick % 10 == 0) {\n         Service.gI().pickItem(-1);\n      }\n\n"
            + "      if (Char.myCharz().havePet && GameCanvas.gameTick % 20 == 0) {\n         Service.gI().petInfo();\n      }\n");
      s = s.replace("               String hookServerText = msg.reader().readUTF();\n               GameScr.info1.addInfo(hookServerText, 0);\n",
         "               GameScr.info1.addInfo(msg.reader().readUTF(), 0);\n");
      s = s.replace("               String hookAlertText = msg.reader().readUTF();\n               GameScr.info1.addInfo(hookAlertText, 0);\n",
         "               GameScr.info1.addInfo(msg.reader().readUTF(), 0);\n");
      return s;
   }

   private static String run(File root) throws Exception {
      Process p = new ProcessBuilder("python3", new File(SCRIPT).getCanonicalPath(), root.getCanonicalPath()).redirectErrorStream(true).start();
      String out = new String(readAll(p.getInputStream()), StandardCharsets.UTF_8);
      assertEquals(out, 0, p.waitFor());
      return out;
   }

   private static byte[] readAll(InputStream in) throws IOException {
      ByteArrayOutputStream b = new ByteArrayOutputStream();
      byte[] buf = new byte[8192];
      for (int n; (n = in.read(buf)) > 0; ) {
         b.write(buf, 0, n);
      }

      return b.toByteArray();
   }

   private static String read(File f) throws IOException {
      return new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8);
   }

   private static void delete(File f) {
      File[] list = f.listFiles();
      for (int i = 0; list != null && i < list.length; i++) {
         delete(list[i]);
      }

      f.delete();
   }
}
