package nro.hook.core;

import java.util.Hashtable;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.auto.HideObjects;
import nro.mod.auto.ReduceGraphics;
import nro.model.Char;
import nro.net.Session_ME;
import nro.screen.GameScr;
import nro.ui.ChatPopup;

/**
 * Chẩn đoán màn hình (user report 2026-11-06/07: tabs in game and farming, but the map shows only the tiles' outlines,
 * no own character, no skill bar, empty HP/KI bars, "Ping –", after a zone change; not reproduced on the test machine).
 * One line of the client's state, sent to the manager's log (event.diag) when the player asks for it ("Thao tác" →
 * "Chẩn đoán màn hình", act diag), plus the last map loads (MAP_INFO, map template, a load that threw). Game thread.
 */
public final class Diag {
   private static final int LOADS = 6;
   private static final String[] loads = new String[LOADS];
   private static int loadCount;
   private static int seq;
   private static String text = "";

   private Diag() {
   }

   /** Controller MAP_INFO: the map and zone, and whether the tiles came from the jar (else a template is asked). */
   public static void mapInfo(int map, int zone, boolean fromJar) {
      add("info " + map + "/" + zone + (fromJar ? "" : " tpl?"));
   }

   /** Controller REQUEST_MAPTEMPLATE: whether a MAP_INFO was waiting for it. */
   public static void template(boolean waiting) {
      add(waiting ? "tpl ok" : "tpl NO-WAIT");
   }

   /** Controller.loadInfoMap threw: the stock code resets to the login screen. */
   public static void mapFailed(Throwable t) {
      StackTraceElement[] st = t.getStackTrace();
      add("FAIL " + t + (st.length > 0 ? " @" + st[0].getClassName() + ":" + st[0].getLineNumber() : ""));
   }

   /** Controller.loadInfoMap ended (map ready). */
   public static void mapReady() {
      add("ready " + TileMap.mapID + "/" + TileMap.zoneID);
   }

   private static void add(String s) {
      loads[loadCount++ % LOADS] = (System.currentTimeMillis() / 1000L % 100000L) + " " + s;
   }

   /** The player asked: take the state now. */
   public static void request() {
      text = line();
      seq++;
      System.out.println("[diag] " + text);
   }

   public static void report(Hashtable h) {
      if (seq > 0) {
         h.put("event.diag", seq + "|" + text);
      }
   }

   static String line() {
      StringBuffer b = new StringBuffer();
      Char me = Char.myCharz();
      try {
         b.append("screen ").append(GameCanvas.currentScreen == null ? "-" : GameCanvas.currentScreen.getClass().getName());
         b.append(", conn ").append(Session_ME.gI() != null && Session_ME.gI().isConnected());
         b.append(", loading ").append(Char.isLoadingMap).append(" step ").append(GameCanvas.loadMapStep);
         b.append(", map ").append(TileMap.mapID).append('/').append(TileMap.zoneID).append(" tiles ")
            .append(TileMap.maps == null ? "null" : String.valueOf(TileMap.maps.length));
         b.append("; me id ").append(me.charID).append(" name ").append(me.cName == null ? "null" : String.valueOf(me.cName.length()))
            .append(" parts ").append(me.head).append('/').append(me.body).append('/').append(me.leg)
            .append(" hp ").append(me.cHP).append('/').append(me.cHPFull).append(" xu ").append(me.xu)
            .append(" task ").append(me.taskMaint == null ? "null" : String.valueOf(me.taskMaint.taskId))
            .append(" skills ").append(me.vSkill == null ? -1 : me.vSkill.size())
            .append(" hide ").append(me.isHide).append('/').append(me.isInvisiblez)
            .append(" at ").append(me.cx).append(',').append(me.cy).append(" status ").append(me.statusMe);
         b.append("; cam ").append(GameScr.cmx).append(',').append(GameScr.cmy).append(" transY ").append(GameCanvas.transY);
         b.append("; chars ").append(GameScr.vCharInMap.size()).append(" mobs ").append(GameScr.vMob.size())
            .append(" npcs ").append(GameScr.vNpc.size());
         b.append("; paint ").append(GameScr.isPaint).append(" other ").append(GameScr.isPaintOther)
            .append(" dialog ").append(GameCanvas.currentDialog != null).append(" popup ").append(ChatPopup.currChatPopup != null)
            .append(" menu ").append(GameCanvas.menu != null && GameCanvas.menu.showMenu)
            .append(" panel ").append(GameCanvas.panel != null && GameCanvas.panel.isShow);
         b.append("; gfx xdh ").append(ReduceGraphics.enabled).append(" low ").append(GameCanvas.lowGraphic)
            .append(" hideChar ").append(HideObjects.hideChar).append(" hideMob ").append(HideObjects.hideMob)
            .append(" imgHP ").append(GameScr.imgHP != null).append(" barW ").append(GameScr.hpBarW);
         Runtime r = Runtime.getRuntime();
         b.append("; heap ").append((r.totalMemory() - r.freeMemory()) >> 20).append('/').append(r.maxMemory() >> 20).append(" MB");
      } catch (Throwable t) {
         b.append(" !").append(t);
      }

      b.append("; loads");
      for (int i = Math.max(0, loadCount - LOADS); i < loadCount; i++) {
         b.append(" | ").append(loads[i % LOADS]);
      }

      return b.toString();
   }
}
