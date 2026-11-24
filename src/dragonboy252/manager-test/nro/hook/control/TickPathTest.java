package nro.hook.control;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.Test;

/**
 * Every key the hook takes from the Control Manager (ModControl.KEYS, the same keys as the manager's ModCatalog) still
 * reaches code that runs on the game thread: the domain classes through their tick() in ManagerHook.tick, the mod's
 * own settings (ModFlags, ModOptions) through the call or field read listed here. Removing AutoThread must not leave a
 * live key with nothing behind it. Gradle runs tests from src/dragonboy252.
 */
public class TickPathTest {
   private static final String HOOK = "manager/nro/ManagerHook.java";
   private static final String CONTROL = "manager/nro/hook/control/ModControl.java";
   private static final String MOD = "java/nro/mod/TaiptMod.java";
   private static final String OVERLAY = "java/nro/mod/ModInfoOverlay.java";
   private static final String CHAT = "java/nro/mod/auto/AutoChat.java";
   private static final String SCR = "java/nro/screen/GameScr.java";
   private static final String CANVAS = "java/nro/GameCanvas.java";
   private static final String PICK = "manager/nro/hook/core/PickCore.java";

   /** key -> {file, text}: where the game thread uses what the key sets (a call, or the field read while painting). */
   private static Map<String, String[]> consumers() {
      Map<String, String[]> m = new LinkedHashMap<String, String[]>();
      m.put("kok", new String[] {MOD, "AutoKaioken.update()"});
      m.put("view1", new String[] {OVERLAY, "if (showBossNotice)"});
      m.put("akb", new String[] {CONTROL, "BossAttack.tick()"});
      m.put("anhat", new String[] {CONTROL, "PickCore.tick(now)"});
      m.put("gb", new String[] {HOOK, "GoBackTask.tick()"});
      m.put("mapdelay", new String[] {"manager/nro/hook/core/Travel.java", "TaiptMod.xmapDelay"});
      m.put("maplock", new String[] {"java/nro/model/Char.java", "Travel.mapLocked()"});
      m.put("mapmove", new String[] {CONTROL, "MoveCore.tick(now)"});
      m.put("speed", new String[] {CONTROL, "speedToWrite(TaiptMod.charSpeed, Char.myCharz().cspeed)"});
      m.put("tg", new String[] {"java/nro/TCanvas.java", "TaiptMod.gameSpeedDelay"});
      m.put("gfx", new String[] {CANVAS, "ReduceGraphics.at(5)"});
      m.put("anquai", new String[] {SCR, "HideObjects.hideMob"});
      m.put("anitem", new String[] {SCR, "HideObjects.hideItem"});
      m.put("fx", new String[] {"java/nro/model/Char.java", "HideObjects.hideAura"});
      m.put("view2", new String[] {OVERLAY, "if (showCharsInMap)"});
      m.put("view3", new String[] {OVERLAY, "if (showMasterInfo)"});
      m.put("view4", new String[] {OVERLAY, "if (showPetInfo"});
      m.put("view5", new String[] {OVERLAY, "if (showUpInfo)"});
      m.put("view6", new String[] {OVERLAY, "if (showCheckInfo)"});
      m.put("view7", new String[] {"manager/nro/hook/ui/ModStrip.java", "if (EffectClock.on)"});
      m.put("loginmask", new String[] {HOOK, "nro.hook.ui.LoginMask.tick()"});
      m.put("dbq", new String[] {"java/nro/model/Mob.java", "TaiptMod.freezeMobs"});
      m.put("bossnames", new String[] {"java/nro/mod/auto/BossInfo.java", "TaiptMod.bossNames"});
      m.put("pickids", new String[] {PICK, "pickOnly.length == 0 || listed(id)"});
      m.put("nopickids", new String[] {PICK, "int[] never = pickNever;"});
      m.put("pickall", new String[] {PICK, "s == AUTO && pickAll ? Integer.MAX_VALUE / 2 : s.reach"});
      m.put("pickothers", new String[] {PICK, "s == AUTO && pickOthers"});
      m.put("atc", new String[] {CONTROL, "AutoChat.update(now)"});
      String strip = "manager/nro/hook/ui/ModStrip.java";
      m.put("listboss", new String[] {strip, "listBoss, listTd, listNm, listXd, listPet, listNoClan"});
      m.put("listtd", new String[] {strip, "gender == 0 ? td"});
      m.put("listnm", new String[] {strip, "gender == 1 ? nm"});
      m.put("listxd", new String[] {strip, "gender == 2 && xd"});
      m.put("listpet", new String[] {strip, "return pets;"});
      m.put("listnoclan", new String[] {strip, "if (noClan && clanMate)"});
      m.put("anpet", new String[] {"java/nro/mod/auto/HideObjects.java", "if (hidePet && (c.isPet || c.isMiniPet)"});
      m.put("anmoney", new String[] {"java/nro/ui/Panel.java", "HideObjects.money(Char.myCharz().xuStr)"});
      m.put("atctext", new String[] {CHAT, "if (MAP.isDue(now))"});
      m.put("atcdelay", new String[] {CHAT, "delay(0, MAP.delayMs)"});
      m.put("atcw", new String[] {CHAT, "if (WORLD.isDue(now))"});
      m.put("atcwtext", new String[] {CHAT, "chatGlobal(WORLD.next())"});
      m.put("atcwdelay", new String[] {CHAT, "delay(1, WORLD.delayMs)"});
      m.put("atcwloa", new String[] {CHAT, "if (worldLoa)"});
      m.put("annguoi", new String[] {SCR, "HideObjects.hidden(c2)"});
      m.put("tdhs", new String[] {SCR, "HideObjects.hideTdhs"});
      m.put("bg", new String[] {CANVAS, "TaiptMod.backgroundMode"});
      m.put("bgpath", new String[] {"java/nro/mod/auto/CustomBackground.java", "TaiptMod.backgroundImagePath"});
      m.put("bgcolor", new String[] {"java/nro/mod/auto/ReduceGraphics.java", "TaiptMod.backgroundColor"});
      return m;
   }

   @Test
   public void everyModSettingKeyHasAGameThreadConsumer() throws IOException {
      Map<String, String[]> m = consumers();
      TreeSet<String> keys = new TreeSet<String>(Arrays.asList(ModFlags.KEYS));
      keys.addAll(Arrays.asList(ModOptions.KEYS));
      assertEquals("a new mod key needs its consumer listed here", keys, new TreeSet<String>(m.keySet()));
      String catalog = read("../manager/java/dev/taipt/manager/mod/ModCatalog.java");
      String tick = body(read(CONTROL), "public static void tick()");
      for (Map.Entry<String, String[]> e : m.entrySet()) {
         String[] c = e.getValue();
         assertTrue(e.getKey() + " in ModCatalog", catalog.contains("\"" + e.getKey() + "\""));
         String where = c[0].equals(CONTROL) ? tick : read(c[0]); // ModControl: inside tick(), not just anywhere
         assertTrue(e.getKey() + ": " + c[1] + " in " + c[0], where.contains(c[1]));
      }
   }

   @Test
   public void theConsumersAreReachedFromTheGameLoop() throws IOException {
      String hook = body(read(HOOK), "public static void tick()");
      assertTrue(hook.contains("ModControl.tick()"));
      assertTrue(hook.contains("AutoUpPotential.tick(")); // act uppoint
      assertTrue(read(CANVAS).contains("ManagerHook.tick()"));
      assertTrue(read(SCR).contains("TaiptMod.getInstance().update()"));
      assertTrue(body(read("manager/nro/hook/item/BuffScheduler.java"), "public static void tick()").contains("capsuleDue(now,"));
   }

   @Test
   public void everyOtherKeyOwnerTicksInManagerHook() throws IOException {
      String control = read(CONTROL);
      Matcher list = Pattern.compile("concat\\(new String\\[\\]\\[\\] \\{([^}]*)\\}").matcher(control);
      assertTrue(list.find());
      Matcher owner = Pattern.compile("([A-Za-z]+)\\.KEYS").matcher(list.group(1));
      String hook = body(read(HOOK), "public static void tick()");
      int n = 0;
      while (owner.find()) {
         String name = owner.group(1);
         // flag holders read where they are used (UiFlags: the new UI's paint; ChatFilter: Char.addInfo), no tick
         if (!name.equals("ModFlags") && !name.equals("ModOptions") && !name.equals("UiFlags") && !name.equals("ChatFilter")) {
            assertTrue(name + ".tick() in ManagerHook.tick", hook.contains(name + ".tick()"));
            n++;
         }
      }

      assertTrue(n >= 9);
      assertTrue(read("java/nro/model/Char.java").contains("nro.hook.ui.ChatFilter.hides(info)"));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }

   /** The method that starts at signature, up to its closing brace at class-member indent. */
   private static String body(String src, String signature) {
      int from = src.indexOf(signature);
      assertTrue(signature, from >= 0);
      int to = src.indexOf("\n   }\n", from);
      return src.substring(from, to);
   }
}
