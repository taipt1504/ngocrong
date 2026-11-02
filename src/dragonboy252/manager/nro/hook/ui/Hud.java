package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

import nro.GameCanvas;
import nro.gfx.Part;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.hook.core.EventBus;
import nro.hook.core.Perf;
import nro.hook.core.ZoneKeeper;
import nro.hook.farm.FarmEngine;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.ModInfoOverlay;
import nro.mod.auto.BossInfo;
import nro.mod.auto.BossNotify;
import nro.model.Char;
import nro.model.ItemMap;
import nro.model.ItemTime;
import nro.model.Mob;
import nro.model.Skill;
import nro.screen.GameScr;
import nro.util.StaticObj;
import nro.util.mResources;

/**
 * HUD pieces painted from GameCanvas.paint and GameScr.paint (docs/design/client-ui.md 3.2).
 * <ul>
 * <li>The FPS counter (3.2.6), bottom right above the touch bar, only in the diagnostic mode (uidebug).</li>
 * <li>The new HUD (hud = Mới; Gốc by default until benchmarked): the top bar in place of the stock frame of
 * GameScr.paintInfoBar's own branch (the VS and Phụ bản frames stay stock), the buffs moved from Char.vItemTime
 * under it, the target box, minimap and zone line, toasts; the cooldown ring over the stock skill slots.</li>
 * </ul>
 * Information only: every figure is copied from what the client already holds (Char, TileMap, GameScr, ZoneKeeper's
 * stamp of the last zone change request); nothing here sends a packet. Buff icons are drawn as the stock buff row
 * would draw them in the same frame (the same ids, so the same icon loads); the head only once loaded, as stock
 * draws it in the world. Layout is computed when the screen size changes, text when its value changes. A failure
 * here never stops the rest of GameScr.paint: the stock frame and buff row draw instead.
 */
public final class Hud {
   private static int shownFps = -1;
   private static String fpsText = "";
   /** the gameTick of the frame the new HUD drew; the stock buff row stands back in that frame only */
   private static int paintedTick = Integer.MIN_VALUE;
   private static int layoutW = -1;
   private static int layoutH = -1;
   private static int layoutLh = -1;
   static int[][] layout;
   private static mGraphics iconG;
   /** the head: only once loaded (stock draws it in the world, not in the frame) */
   private static final HudIcons ICONS = new HudIcons() {
      public void icon(int id, int cx, int cy) {
         if (loaded(id)) {
            SmallImage.drawSmallImage(iconG, id, cx, cy, 0, StaticObj.VCENTER_HCENTER);
         }
      }
   };
   /** buff icons: drawn as the stock row draws them, which it no longer does while the new HUD shows them */
   private static final HudIcons BUFF_ICONS = new HudIcons() {
      public void icon(int id, int cx, int cy) {
         SmallImage.drawSmallImage(iconG, id, cx, cy, 0, StaticObj.VCENTER_HCENTER);
      }
   };
   // toast sources
   private static long lastBossTime = -1L;
   private static long scannedAt;
   private static final java.util.Hashtable seenDrops = new java.util.Hashtable();
   private static boolean hpLowShown;
   private static int tilesMap = -1;
   private static int[] tilesRef;
   private static boolean listening;

   private Hud() {
   }

   /** GameCanvas.paint, in place of the stock FPS block. */
   public static void paintDebug(mGraphics g) {
      if (!UiFlags.debug) {
         return;
      }

      Graphics mg = g.cachedTextures;
      mg.translate(-mg.getTranslateX(), -mg.getTranslateY());
      mg.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      renderDebug(mg, GameCanvas.fps, GameCanvas.w, GameCanvas.h, GameCanvas.lowGraphic);
   }

   /** The diagnostic line for a screen of w x h; the text is built again only when the number changes. */
   public static void renderDebug(Graphics g, int fps, int w, int h, boolean low) {
      if (fps != shownFps) {
         shownFps = fps;
         fpsText = fps + " fps";
      }

      int tw = UiText.width(fpsText, UiText.SMALL) + 2 * UiTheme.SP2;
      int th = UiText.height(UiText.SMALL) + UiTheme.SP1;
      int[] r = UiLayout.debugLine(w, h, tw, th);
      UiTheme.fillSurface(g, r[0], r[1], r[2], r[3]);
      int color = fps < 20 ? UiTheme.DANGER : fps < 40 ? UiTheme.WARN : UiTheme.OK;
      UiText.draw(g, fpsText, r[0] + UiTheme.SP2, r[1] + 1, Graphics.TOP | Graphics.LEFT, UiText.SMALL, color, low ? -1 : UiTheme.SHADOW);
   }

   public static boolean on() {
      return UiFlags.hud;
   }

   /** The layout for w x h, computed again only when the size (or the font) changes. */
   static int[][] layout(int w, int h) {
      int lh = UiText.height(UiText.SMALL);
      if (layout == null || w != layoutW || h != layoutH || lh != layoutLh) {
         layout = UiLayout.hud(w, h, lh);
         layoutW = w;
         layoutH = h;
         layoutLh = lh;
      }

      return layout;
   }

   /**
    * GameScr.paintInfoBar, its own-frame branch: with hud = Mới, draws the new HUD and returns true (the stock frame
    * and its focus texts are not drawn); false leaves the stock branch as it was.
    */
   public static boolean paintTopBar(mGraphics g) {
      if (!UiFlags.hud) {
         return false;
      }

      long t0 = Perf.start();
      long now = System.currentTimeMillis();
      int w = GameCanvas.w;
      int h = GameCanvas.h;
      boolean low = GameCanvas.lowGraphic;
      Graphics mg = g.cachedTextures;
      iconG = g;
      try {
         mg.translate(-mg.getTranslateX(), -mg.getTranslateY());
         gather(now); // the lists it reads change on the network thread
         int[][] l = layout(w, h);
         int lh = layoutLh;
         render(mg, l, lh, ICONS, BUFF_ICONS, now, low);
      } catch (Throwable t) {
         return false; // the stock frame draws this frame, and the stock buff row (paintedTick not set)
      } finally {
         iconG = null;
         mg.setClip(0, 0, w, h);
      }

      paintedTick = GameCanvas.gameTick;
      Perf.end("ui.hud", t0);
      return true;
   }

   /** Every HUD widget from HudData; the harness calls this with made-up data and no icons. */
   public static void render(Graphics g, int[][] l, int lh, HudIcons icons, HudIcons buffIcons, long now, boolean low) {
      HudTopBar.render(g, l[UiLayout.HUD_BAR], lh, icons, low);
      HudTopBar.renderBuffs(g, l[UiLayout.HUD_BUFFS], lh, buffIcons, now, low);
      HudMinimap.render(g, l[UiLayout.HUD_MINI], low);
      HudMinimap.renderZone(g, l[UiLayout.HUD_ZONE], lh, low);
      HudTarget.render(g, l[UiLayout.HUD_TARGET], lh, low);
      Toasts.render(g, l[UiLayout.HUD_TOASTS], lh, now, low);
   }

   /** GameScr.paint's stock buff row runs unless the new HUD drew the buffs in this frame. */
   public static boolean ownsBuffs() {
      return UiFlags.hud && paintedTick == GameCanvas.gameTick;
   }

   /** ModStrip's top and left edge with the new HUD on ({y, x}); null with it off. */
   static int[] stripEdge(int w, int h) {
      if (!UiFlags.hud) {
         return null;
      }

      return layout(w, h)[UiLayout.HUD_STRIP];
   }

   /** y of the focus checks (view6) with the new HUD on; -1 with it off. */
   static int centerTop(int w, int h) {
      return UiFlags.hud ? layout(w, h)[UiLayout.HUD_CENTER][0] : -1;
   }

   /**
    * GameScr's skill bar, after the stock slot (its icon centred at cx, cy): with hud = Mới, the cooldown ring and
    * the KI dimming. The stock wipe is skipped with the HUD on; its flag handling is not touched.
    */
   public static void paintSkill(mGraphics g, Skill skill, int cx, int cy) {
      if (!UiFlags.hud || skill == null) {
         return;
      }

      try {
         Char me = Char.myCharz();
         long remain = skill.coolDown - (System.currentTimeMillis() - skill.lastTimeUseThisSkill);
         boolean flash = skill.paintCanNotUseSkill && GameCanvas.gameTick % 6 > 2;
         boolean noKi = skill.template != null && HudSkillRing.noKi(skill.template.manaUseType, skill.manaUse, me.cMP, me.cMPFull);
         HudSkillRing.render(g.cachedTextures, cx, cy, remain, skill.coolDown, flash, noKi, UiText.height(UiText.SMALL), GameCanvas.lowGraphic);
      } catch (Throwable t) {
         // the rest of the skill bar still draws
      }
   }

   /** Whether a small image is loaded already: drawing one that is not would ask the server for it. */
   static boolean loaded(int id) {
      if (id < 0) {
         return false;
      }

      if (SmallImage.imgbig != null && SmallImage.smallImg != null && id < SmallImage.smallImg.length && SmallImage.smallImg[id] != null
         && SmallImage.smallImg[id][0] != 4 && SmallImage.smallImg[id][0] < SmallImage.imgbig.length && SmallImage.imgbig[SmallImage.smallImg[id][0]] != null) {
         return true;
      }

      return SmallImage.imgNew != null && id < SmallImage.imgNew.length && SmallImage.imgNew[id] != null;
   }

   /** Copies the client's state into HudData and feeds the toasts. */
   static void gather(long now) {
      listen();
      Char me = Char.myCharz();
      GameScr gs = GameScr.gI();
      HudData.hp = me.cHP;
      HudData.hpFull = me.cHPFull;
      HudData.hpLag = gs.dHP;
      HudData.ki = me.cMP;
      HudData.kiFull = me.cMPFull;
      HudData.kiLag = gs.dMP;
      HudData.level = me.clevel;
      HudData.expPct = me.cLevelPercent;
      HudData.head = headIcon(me);
      int n = 0;
      for (int i = 0; i < Char.vItemTime.size() && n < HudData.MAX_BUFFS; i++) {
         ItemTime it = (ItemTime)Char.vItemTime.elementAt(i);
         if (it != null) {
            HudData.buffIcon[n] = it.idIcon;
            HudData.buffSecs[n] = it.minute * 60 + it.second;
            n++;
         }
      }

      HudData.buffs = n;
      target(me);
      HudData.mapName = TileMap.mapName;
      HudData.mapId = TileMap.mapID;
      HudData.zone = TileMap.zoneID;
      HudData.zoneWaitMs = ZoneKeeper.gapLeft(now);
      tiles();
      dots(me);
      toasts(me, now);
   }

   private static int headIcon(Char me) {
      try {
         Part part = GameScr.parts[me.head];
         return part.pi[Char.CharInfo[0][0][0]].id;
      } catch (Exception e) {
         return -1;
      }
   }

   private static void target(Char me) {
      HudData.targetBoss = false;
      HudData.targetHp = 0L;
      HudData.targetHpFull = 0L;
      if (me.isInEnterOfflinePoint() != null || me.isInEnterOnlinePoint() != null) {
         HudData.targetKind = HudData.TARGET_ENTER;
         HudData.targetName = mResources.enter;
      } else if (me.mobFocus != null) {
         Mob m = me.mobFocus;
         HudData.targetKind = HudData.TARGET_MOB;
         HudData.targetName = m.getTemplate() != null ? m.getTemplate().name : "";
         HudData.targetBoss = m.checkIsBoss();
         HudData.targetHp = m.hp;
         HudData.targetHpFull = m.maxHp;
      } else if (me.charFocus != null) {
         Char c = me.charFocus;
         HudData.targetKind = HudData.TARGET_CHAR;
         HudData.targetName = c.cName;
         HudData.targetBoss = c.cTypePk == 5;
         HudData.targetHp = c.cHP;
         HudData.targetHpFull = c.cHPFull;
      } else if (me.npcFocus != null && me.npcFocus.template != null) {
         HudData.targetKind = HudData.TARGET_NPC;
         HudData.targetName = me.npcFocus.template.name;
      } else {
         HudData.targetKind = HudData.TARGET_NONE;
      }

      if (HudData.targetName == null) {
         HudData.targetName = "";
      }
   }

   /** The map's tiles, taken again when the map (or its tile array) changes. */
   private static void tiles() {
      int[] maps = TileMap.maps;
      if (maps != tilesRef || TileMap.mapID != tilesMap) {
         tilesRef = maps;
         tilesMap = TileMap.mapID;
         HudData.tiles = maps;
         HudData.tilesW = TileMap.tmw;
         HudData.tilesH = TileMap.tmh;
         HudData.tilesVersion++;
      }

      HudData.mapPxW = TileMap.tmw * TileMap.size;
      HudData.mapPxH = TileMap.tmh * TileMap.size;
   }

   private static void dots(Char me) {
      int n = 0;
      for (int i = 0; i < TileMap.vGo.size() && n < HudData.MAX_DOTS; i++) {
         Waypoint wp = (Waypoint)TileMap.vGo.elementAt(i);
         if (wp != null) {
            n = dot(n, (wp.minX + wp.maxX) / 2, wp.maxY, HudData.DOT_GATE);
         }
      }

      for (int i = 0; i < GameScr.vMob.size() && n < HudData.MAX_DOTS; i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (m != null && !m.isDie && m.hp > 0L && !m.isMobMe) {
            n = dot(n, m.x, m.y, m.checkIsBoss() ? HudData.DOT_BOSS : HudData.DOT_MOB);
         }
      }

      for (int i = 0; i < GameScr.vCharInMap.size() && n < HudData.MAX_DOTS; i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != null && c != me && !c.isPet && !c.isMiniPet) {
            n = dot(n, c.cx, c.cy, c.cTypePk == 5 ? HudData.DOT_BOSS : HudData.DOT_CHAR);
         }
      }

      HudData.dots = n;
      if (n < HudData.MAX_DOTS) {
         HudData.dots = dot(n, me.cx, me.cy, HudData.DOT_ME);
      } else {
         HudData.dots = dot(n - 1, me.cx, me.cy, HudData.DOT_ME);
      }
   }

   private static int dot(int n, int x, int y, int kind) {
      HudData.dotX[n] = x;
      HudData.dotY[n] = y;
      HudData.dotKind[n] = kind;
      return n + 1;
   }

   /** A new map or zone forgets the drops seen and the toasts of the old one. */
   private static void listen() {
      if (!listening) {
         listening = true;
         EventBus.listen(EventBus.MAP_READY, new EventBus.Listener() {
            public void on(EventBus.Event e) {
               seenDrops.clear();
            }
         });
      }
   }

   /**
    * Boss notices kept by BossNotify (filtered by view1 there), our own drops of the pick list (pickids; with no list
    * every kill would toast, so none), HP under 20 % once until it is back over 40 %. Drops are looked for twice a
    * second in GameScr.vItemMap, where both thrown items and mob drops land.
    */
   private static void toasts(Char me, long now) {
      if (ModInfoOverlay.showBossNotice && BossNotify.listBoss.size() > 0) {
         try {
            BossInfo b = (BossInfo)BossNotify.listBoss.elementAt(BossNotify.listBoss.size() - 1);
            if (b != null && b.time != lastBossTime) {
               if (lastBossTime >= 0L || now - b.time < Toasts.SHOW_MS) {
                  Toasts.add(UiStrings.BOSS + " " + b.bossName + UiStrings.BOSS_AT + b.mapName, UiTheme.BOSS, now);
               }

               lastBossTime = b.time;
            }
         } catch (Exception e) {
            // the list is filled from the network thread's chat: read it again next frame
         }
      }

      if (now - scannedAt >= 500L || now < scannedAt) {
         scannedAt = now;
         drops(me, now);
      }

      long pct = me.cHPFull > 0L ? me.cHP * 100L / me.cHPFull : 100L;
      if (!hpLowShown && me.cHP > 0L && pct < 20L) {
         hpLowShown = true;
         Toasts.add(UiStrings.HP_LOW + pct + "%", UiTheme.DANGER, now);
      } else if (hpLowShown && pct > 40L) {
         hpLowShown = false;
      }
   }

   private static void drops(Char me, long now) {
      if (!FarmEngine.hasPickList()) {
         return;
      }

      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         try {
            ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
            if (it != null && it.playerId == me.charID && it.template != null && FarmEngine.listedPick(it.template.id)) {
               Integer k = new Integer(it.itemMapID);
               if (!seenDrops.containsKey(k)) {
                  if (seenDrops.size() > 256) {
                     seenDrops.clear();
                  }

                  seenDrops.put(k, k);
                  Toasts.add(UiStrings.DROP + it.template.name, UiTheme.OK, now);
               }
            }
         } catch (Exception e) {
            // vItemMap changes on the network thread: the rest is looked at next time
         }
      }
   }
}
