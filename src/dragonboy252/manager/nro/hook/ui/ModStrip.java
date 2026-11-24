package nro.hook.ui;

import java.util.Calendar;
import java.util.Hashtable;

import javax.microedition.lcdui.Graphics;

import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.hook.core.Perf;
import nro.hook.farm.EventHunter;
import nro.hook.farm.FarmEngine;
import nro.map.TileMap;
import nro.mod.FarmStats;
import nro.mod.ModInfoOverlay;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoPick;
import nro.mod.auto.BossInfo;
import nro.mod.auto.BossNotify;
import nro.mod.auto.KeepTarget;
import nro.model.Char;
import nro.model.Mob;
import nro.screen.GameScr;
import nro.util.NinjaUtil;

/**
 * The mod's read-only status block (docs/design/client-ui.md 3.6), in place of ModInfoOverlay.paintModInfo: the same
 * blocks behind the same switches (view1..view7: boss notices, chars in the map, master, pet, gains, checks, effect
 * timers) plus a
 * line per running engine (Tàn sát, săn sự kiện), as one block anchored top right under the chat button and above
 * the touch bar, on the surface colour. It registers no touch area: a tap on it reaches the game as before. The text
 * is built at most twice a second, not per frame; per frame it only draws the cached lines and the world-space marks
 * (the PK lines of boss notices, the target line, the pick circle).
 */
public final class ModStrip {
   static final long REBUILD_MS = 500L;
   static final int MAX_LINES = 64;
   private static final String[] lines = new String[MAX_LINES];
   private static final int[] colors = new int[MAX_LINES];
   /** status dot colour before the line, -1 none */
   private static final int[] dots = new int[MAX_LINES];
   /** What a tap on the line does (MOD DP 250): "map:<name>" goes there, "char:<id>" jumps to that char; null none. */
   private static final String[] actions = new String[MAX_LINES];
   /** The rendered block (StripTap): left, top, width, line height, lines shown; built lines' actions at build. */
   private static int shownX;
   private static int shownY = -1;
   private static int shownW;
   private static int shownLh;
   private static int shownN;
   private static final String[] shownActions = new String[MAX_LINES];
   /**
    * "Danh sách trong khu" filters of MOD DP 250 (AutoScreen 0-4, 8): bosses, Trái Đất, Namếc, Xayda, pets, and hiding
    * our clan's members. Set by ModFlags (listboss...).
    */
   public static boolean listBoss = true;
   public static boolean listTd = true;
   public static boolean listNm = true;
   public static boolean listXd = true;
   public static boolean listPet = true;
   public static boolean listNoClan;
   private static int count;
   /** the focus checks (view6), centred under the top bar as before */
   private static final String[] center = new String[12];
   private static int centerCount;
   private static long builtAt;
   private static final Hashtable report = new Hashtable();

   private ModStrip() {
   }

   /** GameScr.paint, where ModInfoOverlay.paintModInfo was: in game, with no panel open. */
   public static void paint(mGraphics g) {
      long t0 = Perf.start();
      long now = System.currentTimeMillis();
      if (now - builtAt >= REBUILD_MS || now < builtAt) {
         builtAt = now;
         build(now);
      }

      Graphics mg = g.cachedTextures;
      mg.translate(-mg.getTranslateX(), -mg.getTranslateY());
      mg.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      render(mg, lines, colors, dots, count, GameCanvas.w, GameCanvas.h, GameCanvas.lowGraphic);
      for (int i = 0; i < count; i++) shownActions[i] = actions[i];
      renderCenter(mg, center, centerCount, GameCanvas.w, GameCanvas.h, GameCanvas.lowGraphic);
      world(g);
      Perf.end("ui.strip", t0);
   }

   /** The block for a screen of w x h: right-aligned under the chat button, cut to fit above the touch bar. */
   public static void render(Graphics g, String[] text, int[] color, int[] dot, int n, int w, int h, boolean low) {
      if (n <= 0) {
         return;
      }

      int lh = UiText.height(UiText.SMALL);
      int dotW = lh / 2 + UiTheme.SP1;
      int tw = 0;
      for (int i = 0; i < n; i++) {
         tw = Math.max(tw, UiText.width(text[i], UiText.SMALL) + (dot[i] >= 0 ? dotW : 0));
      }

      tw = (tw + UiTheme.SP3 - 1) / UiTheme.SP3 * UiTheme.SP3; // whole steps of 8: the surface image is not made again for every pixel
      int[] edge = Hud.stripEdge(w, h); // the new HUD: under its minimap and zone line, right of its bar and buffs
      int[] r = edge == null ? UiLayout.topRight(w, h, tw + 2 * UiTheme.SP2, n * lh + 2 * UiTheme.SP1)
         : UiLayout.topRight(w, h, tw + 2 * UiTheme.SP2, n * lh + 2 * UiTheme.SP1, edge[0], edge[1]);
      int fit = Math.min(n, (r[3] - 2 * UiTheme.SP1) / lh);
      if (fit <= 0 || r[2] <= 2 * UiTheme.SP2) {
         return;
      }

      r[3] = fit * lh + 2 * UiTheme.SP1;
      shownX = r[0];
      shownY = r[1] + UiTheme.SP1;
      shownW = r[2];
      shownLh = lh;
      shownN = fit;
      UiTheme.fillSurface(g, r[0], r[1], r[2], r[3]);
      g.setClip(r[0], r[1], r[2], r[3]);
      int shadow = low ? -1 : UiTheme.SHADOW;
      for (int i = 0; i < fit; i++) {
         int x = r[0] + UiTheme.SP2;
         int y = r[1] + UiTheme.SP1 + i * lh;
         if (dot[i] >= 0) {
            int d = lh / 2;
            g.setColor(dot[i]);
            g.fillArc(x, y + (lh - d) / 2, d, d, 0, 360);
            x += dotW;
         }

         UiText.draw(g, text[i], x, y, Graphics.TOP | Graphics.LEFT, UiText.SMALL, color[i], shadow);
      }

      g.setClip(0, 0, w, h);
   }

   /** The focus checks, centred from y = 62 as ModInfoOverlay drew them (under the target box and toasts with the new HUD). */
   public static void renderCenter(Graphics g, String[] text, int n, int w, int h, boolean low) {
      int lh = UiText.height(UiText.SMALL);
      int top = n > 0 ? Hud.centerTop(w, h) : -1;
      int y0 = top >= 0 ? top : 62;
      for (int i = 0; i < n; i++) {
         UiText.draw(g, text[i], w / 2, y0 + i * lh, Graphics.TOP | Graphics.HCENTER, UiText.SMALL, UiTheme.DANGER, low ? -1 : UiTheme.SHADOW);
      }
   }

   private static void add(String s, int color) {
      add(s, color, -1);
   }

   private static final EffectClock.Lines SINK = new EffectClock.Lines() {
      public void add(String s, int color) {
         ModStrip.add(s, color);
      }
   };

   private static void add(String s, int color, int dot) {
      add(s, color, dot, null);
   }

   private static void add(String s, int color, int dot, String action) {
      if (count < MAX_LINES) {
         lines[count] = s;
         colors[count] = color;
         dots[count] = dot;
         actions[count] = action;
         count++;
      }
   }

   /** Driver and diagnostics: the lines built last, each with its tap action. */
   public static String text() {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < count; i++) {
         b.append(lines[i]).append(actions[i] != null ? " {" + actions[i] + "}" : "").append(" | ");
      }

      return b.toString();
   }

   /** The action of the line drawn at this screen point, or null. Pure on the last render. */
   public static String actionAt(int px, int py) {
      int i = lineAt(px, py, shownX, shownY, shownW, shownLh, shownN);
      return i >= 0 ? shownActions[i] : null;
   }

   /** The line index at (px, py) in a block of n lines of height lh at (x, y), w wide; -1 none. Pure. */
   static int lineAt(int px, int py, int x, int y, int w, int lh, int n) {
      if (y < 0 || lh <= 0 || px < x || px >= x + w || py < y || py >= y + n * lh) {
         return -1;
      }

      return (py - y) / lh;
   }

   private static void addCenter(String s) {
      if (centerCount < center.length) {
         center[centerCount++] = s;
      }
   }

   /** The lines, from the client's state only: no request, no packet. */
   static void build(long now) {
      count = 0;
      centerCount = 0;
      Char me = Char.myCharz();
      if (!UiFlags.hud) { // the new HUD shows it under the minimap
         add(TileMap.mapName + " [" + TileMap.mapID + "] - Khu: " + TileMap.zoneID, UiTheme.ACCENT);
      }

      Calendar c = ModInfoOverlay.nowGmt7();
      add("Time: " + c.get(11) + ":" + c.get(12) + ":" + c.get(13), UiTheme.TEXT_DIM);
      long ping = nro.hook.core.Ping.now(System.currentTimeMillis());
      add("Ping: " + (ping >= 0L ? ping + " ms" : "–"), ping < 0L ? UiTheme.TEXT_DIM : ping > 300L ? UiTheme.WARN : UiTheme.TEXT_DIM);
      engines();
      if (ModInfoOverlay.showUpInfo) {
         gains(me, now);
      }

      if (ModInfoOverlay.showMasterInfo) {
         figures("[Sư phụ]", me);
         add("Cấp " + me.clevel + " +" + UiFormat.percent2(me.cLevelPercent), UiTheme.TEXT); // the level bar's percent (proposals 1.1)
      }

      if (ModInfoOverlay.showPetInfo && me.havePet) {
         figures("[Đệ tử]", Char.myPetz());
      }

      if (EffectClock.on) {
         EffectClock.lines(me, now, SINK);
      }

      if (ModInfoOverlay.showCheckInfo) {
         warnings(me);
         if (me.charFocus != null) {
            charFocus(me.charFocus);
         }

         if (me.mobFocus != null) {
            mobFocus(me.mobFocus);
         }
      }

      if (ModInfoOverlay.showBossNotice) {
         for (int i = 0; i < BossNotify.listBoss.size(); i++) {
            BossInfo b = (BossInfo)BossNotify.listBoss.elementAt(i);
            boolean here = TileMap.mapName.equalsIgnoreCase(b.mapName.trim());
            add(b.bossName + " - " + b.mapName + " - " + BossNotify.formatElapsed(now - b.time) + " trước", here ? UiTheme.DANGER : UiTheme.BOSS,
               -1, "map:" + b.mapName.trim());
         }
      }

      if (ModInfoOverlay.showCharsInMap) {
         charsInMap(me);
      }
   }

   /** A line per running engine: its name, a status dot and its main figure, from the report it gives the manager. */
   private static void engines() {
      report.clear();
      FarmEngine.report(report);
      String state = (String)report.get("farm.state");
      if (state != null) {
         String kph = (String)report.get("farm.kph");
         long perMin = kph != null ? Long.parseLong(kph) / 60L : 0L;
         add("Tàn sát " + perMin + " quái/ph" + (state.length() > 0 ? " - " + state : ""), UiTheme.TEXT, UiTheme.OK);
      }

      report.clear();
      nro.hook.farm.BossHunt.report(report);
      String hunt = (String)report.get("bosshunt.state");
      if (hunt != null && hunt.length() > 0) {
         add("Săn boss - " + hunt, UiTheme.TEXT, UiTheme.OK);
      }

      report.clear();
      EventHunter.report(report);
      String ev = (String)report.get("event.state");
      if (ev != null && !"off".equals(ev)) {
         String warn = (String)report.get("event.warn");
         add("Săn sự kiện" + (ev.length() > 0 ? " - " + ev : ""), UiTheme.TEXT, warn != null && warn.length() > 0 ? UiTheme.WARN : UiTheme.OK);
      }
   }

   /** FarmStats.paint's lines and its bookkeeping (reset on a lower power, start values), now twice a second. */
   private static void gains(Char me, long now) {
      if (FarmStats.startTime > 0L && FarmStats.startPower != -1L && FarmStats.startGold != -1L) {
         long secs = (now - FarmStats.startTime) / 1000L;
         if (secs <= 0L) {
            secs = 1L;
         }

         long power = me.cPower - FarmStats.startPower;
         if (power < 0L) {
            FarmStats.reset();
            return;
         }

         long gold = me.xu - FarmStats.startGold;
         if (gold < 0L) {
            FarmStats.startGold = me.xu;
         }

         add("TimeUp: " + FarmStats.formatDuration(secs), UiTheme.ACCENT);
         add("SM Sư phụ: +" + NinjaUtil.getMoneys(power) + " (Avg/h: " + NinjaUtil.getMoneys(power * 3600L / secs) + ")", UiTheme.ACCENT);
         add("Vàng nhặt: +" + NinjaUtil.getMoneys(gold) + " (Avg/h: " + NinjaUtil.getMoneys(gold * 3600L / secs) + ")", UiTheme.ACCENT);
         long tnGained = nro.hook.core.TnGain.gained(); // counted every frame, shown or not (TnGain)
         add("TN Sư phụ: +" + NinjaUtil.getMoneys(tnGained) + " (Avg/h: " + NinjaUtil.getMoneys(tnGained * 3600L / secs) + ")", UiTheme.ACCENT);
         Char pet = Char.myPetz();
         if (me.havePet && pet != null) {
            if (FarmStats.startPetPower == -1L || FarmStats.startPetPower == 0L) {
               FarmStats.startPetPower = pet.cPower;
            }

            long petPower = pet.cPower - FarmStats.startPetPower;
            if (petPower < 0L) {
               FarmStats.startPetPower = pet.cPower;
            }

            add("SM Đệ tử: +" + NinjaUtil.getMoneys(petPower) + " (Avg/h: " + NinjaUtil.getMoneys(petPower * 3600L / secs) + ")", UiTheme.ACCENT);
         }
      } else {
         FarmStats.reset();
      }
   }

   private static void figures(String title, Char c) {
      add(title, UiTheme.ACCENT);
      add("SM: " + NinjaUtil.getMoneys(c.cPower), UiTheme.TEXT);
      add("TN: " + NinjaUtil.getMoneys(c.cTiemNang), UiTheme.TEXT);
      // the exact HP and KI against their full values (proposals 1.1)
      add("HP: " + NinjaUtil.getMoneys(c.cHP) + "/" + NinjaUtil.getMoneys(c.cHPFull) + " (" + pct(c.cHP, c.cHPFull) + "%)", UiTheme.TEXT);
      add("KI: " + NinjaUtil.getMoneys(c.cMP) + "/" + NinjaUtil.getMoneys(c.cMPFull) + " (" + pct(c.cMP, c.cMPFull) + "%)", UiTheme.TEXT);
      add("SĐ: " + NinjaUtil.getMoneys(c.cDamFull), UiTheme.TEXT);
      add("TL: " + pct(c.cStamina, c.cMaxStamina) + "%", UiTheme.TEXT);
   }

   /** ModInfoOverlay.paintBindAndBombWarnings as lines. */
   private static void warnings(Char me) {
      for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
         if (c0.charHold != null) {
            add(c0.charHold.charID == me.charID ? c0.cName + " đang trói bạn" : c0.cName + " đang trói " + c0.charHold.cName, UiTheme.WARN);
         }

         if (c0.isStandAndCharge && c0.cgender == 2) {
            add(c0.cName + " [" + NinjaUtil.getMoneys(c0.cHPFull) + "]" + ModInfoOverlay.getFlagName(c0.cFlag) + " đang bom: "
               + (Math.abs(me.cx - c0.cx) <= 900 ? "Trong tầm" : "Ngoài tầm"), UiTheme.DANGER);
         }
      }
   }

   /** ModInfoOverlay.paintCharFocusInfo as lines. */
   private static void charFocus(Char c) {
      addCenter(c.cName + " [" + NinjaUtil.getMoneys(c.cHP) + "/" + NinjaUtil.getMoneys(c.cHPFull) + "]");
      if (c.protectEff) addCenter("Đang khiên: " + c.protectSeconds + " giây");
      if (c.isMonkey == 1) addCenter("Đang khỉ: " + c.monkeySeconds + " giây");
      if (c.huytSaoSeconds > 0) addCenter("Đang có huýt sáo: " + c.huytSaoSeconds + " giây");
      if (c.sleepEff) addCenter("Bị thôi miên: " + c.sleepSeconds + " giây");
      if (c.blindEff) addCenter("Bị choáng: " + c.stunSeconds + " giây");
      if (c.isFreez) addCenter("Bị TDHS: " + c.handPointY + " giây");
      if (c.holdEffID != 0) addCenter("Bị trói");
   }

   /** ModInfoOverlay.paintMobFocusInfo as lines. */
   private static void mobFocus(Mob mob) {
      addCenter(mob.getTemplate().name + " [" + NinjaUtil.getMoneys(mob.hp) + "/" + NinjaUtil.getMoneys(mob.holdEffID) + "]");
      if (mob.sleepEff) addCenter("Bị thôi miên");
      if (mob.blindEff) addCenter("Bị choáng");
      if (mob.isFreez) addCenter("Bị TDHS");
      if (mob.holdEffID != 0) addCenter("Bị trói");
   }

   /**
    * The chars of the zone as MOD DP 250 lists them (AutoScreen.coa): bosses, players of each planet and pets as the
    * filters say, our clan's members hidden when asked, bosses first then the strongest (HP full); a tap on a line
    * jumps to that char (StripTap).
    */
   private static void charsInMap(Char me) {
      java.util.Vector shown = new java.util.Vector();
      for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
         if (c0 == null || c0 == me || c0.cName.equals("") || c0.cName.equals("Trọng tài")) {
            continue;
         }

         boolean boss = BossInfo.isBossChar(c0);
         boolean pet = !boss && (c0.isPet || c0.isMiniPet || c0.cName.startsWith("$") || c0.cName.startsWith("#") || c0.charID < 0);
         boolean clanMate = me.clan != null && c0.clanID == me.clan.ID;
         if (listed(boss, pet, c0.cgender, clanMate, listBoss, listTd, listNm, listXd, listPet, listNoClan)) {
            int at = 0;
            while (at < shown.size() && before((Char)shown.elementAt(at), c0)) at++;
            shown.insertElementAt(c0, at);
         }
      }

      for (int i = 0; i < shown.size(); i++) {
         Char c0 = (Char)shown.elementAt(i);
         String s = me.cx < c0.cx ? " >" : " <";
         boolean red = c0 == me.charFocus || c0.cTypePk == 5 || BossInfo.isBossChar(c0);
         add(i + "." + c0.cName + " [" + NinjaUtil.getMoneys(c0.cHP) + " - " + ModInfoOverlay.getGenderShort(c0) + "]" + s,
            red ? UiTheme.DANGER : UiTheme.TEXT, -1, "char:" + c0.charID);
      }
   }

   /** a stays before b: a boss before a non-boss, then the larger full HP. */
   private static boolean before(Char a, Char b) {
      boolean ba = BossInfo.isBossChar(a);
      boolean bb = BossInfo.isBossChar(b);
      return ba != bb ? ba : a.cHPFull >= b.cHPFull;
   }

   /** Whether a char of the zone is listed under DP's filters. Pure. */
   static boolean listed(boolean boss, boolean pet, int gender, boolean clanMate, boolean bosses, boolean td, boolean nm,
      boolean xd, boolean pets, boolean noClan) {
      if (noClan && clanMate) {
         return false;
      }

      if (boss) {
         return bosses;
      }

      if (pet) {
         return pets;
      }

      return gender == 0 ? td : gender == 1 ? nm : gender == 2 && xd;
   }

   /** The world-space marks, per frame as before: no text. */
   private static void world(mGraphics g) {
      Char me = Char.myCharz();
      if (ModInfoOverlay.showBossNotice) {
         for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
            Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
            if (c0 != null && c0.cTypePk == 5 && c0.statusMe != 14) {
               g.cachedTextures.setColor(255, 0, 0);
               g.cachedTextures.drawLine(me.cx - GameScr.cmx, me.cy - GameScr.cmy, c0.cx - GameScr.cmx, c0.cy - GameScr.cmy);
            }
         }
      }

      if (KeepTarget.target != null) {
         KeepTarget.paintTargetLine(g, KeepTarget.target);
      }

      if (AutoPick.isAutoPick) {
         g.setStrokeStyle(0);
         g.setColor(5635865);
         g.drawArc(me.cx - GameScr.cmx - TaiptMod.autoPickDistance, me.cy - GameScr.cmy - TaiptMod.autoPickDistance,
            TaiptMod.autoPickDistance * 2, TaiptMod.autoPickDistance * 2, 0, 360);
      }
   }

   private static long pct(long a, long b) {
      return b > 0L ? a * 100L / b : 0L;
   }
}
