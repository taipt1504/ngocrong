package nro.hook.core;

import java.util.Hashtable;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.Mob;
import nro.net.Session_ME;
import nro.screen.GameScr;

/**
 * Numbers for tuning the farm on crowded maps (snapshot keys "bench.*"), sampled once a second: frame rate, players
 * and mobs in the zone, power and capsule gains since the character entered the game, deaths, Auto nhặt picks sent and
 * confirmed (pick.*), client messages by type (pkt.*), received messages whose handler threw, by command, and key
 * index drifts of the received stream (net.err, net.drift: NetTrace). Game thread only.
 */
public final class Bench {
   private static final long SAMPLE_MS = 1000L;
   /** Viên Capsule kì bí (dropped in the future maps while the 379 detector is on), the detector, TDLT. */
   private static final int CAPSULE = 380;
   private static final int DETECTOR = 379;
   private static final int TDLT = 521;
   /** Client messages counted since the game started (bench.pkt.<id>): attack a mob, move, change zone, pick, Về nhà. */
   private static final int[] PKT = {54, -7, 21, -20, -15};

   /** A bench run (-Dnro.bench=true): the manager may set the A/B variant (Actions "variant"). */
   public static final boolean ON = "true".equals(System.getProperty("nro.bench"));

   private static long lastSample;
   private static long startedAt;
   private static long powerAtStart = -1L;
   private static long tnAtStart = -1L;
   private static int lastCapsules = -1;
   private static int capsuleGain;
   private static int deaths;
   private static boolean wasDead;
   private static int zoneChanges;
   private static int lastZone = -1;
   private static Hashtable last = new Hashtable();

   private Bench() {
   }

   public static void tick() {
      long now = System.currentTimeMillis();
      if (now - lastSample < SAMPLE_MS) {
         return;
      }

      lastSample = now;
      Char me = Char.myCharz();
      if (powerAtStart < 0L) {
         startedAt = now;
         powerAtStart = me.cPower;
         tnAtStart = me.cTiemNang;
      }

      int caps = count(CAPSULE);
      if (lastCapsules >= 0 && caps > lastCapsules) {
         capsuleGain += caps - lastCapsules;
      }

      lastCapsules = caps;
      boolean dead = TaiptMod.isMeDead();
      if (dead && !wasDead) {
         deaths++;
      }

      wasDead = dead;
      if (lastZone >= 0 && TileMap.zoneID != lastZone) {
         zoneChanges++;
      }

      lastZone = TileMap.zoneID;
      int players = 0;
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != null && c.charID > 0 && !c.isPet && !c.isMiniPet) {
            players++;
         }
      }

      int mobs = 0;
      int alive = 0;
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (m != null && !m.isMobMe) {
            mobs++;
            if (m.status != 0 && m.status != 1 && m.hp > 0) {
               alive++;
            }
         }
      }

      Hashtable h = new Hashtable();
      h.put("bench.sec", String.valueOf((now - startedAt) / 1000L));
      h.put("bench.fps", String.valueOf(GameCanvas.fps));
      h.put("bench.zone", String.valueOf(TileMap.zoneID));
      h.put("bench.zoneChanges", String.valueOf(zoneChanges));
      h.put("bench.players", String.valueOf(players));
      h.put("bench.mobs", alive + "/" + mobs);
      h.put("bench.ground", String.valueOf(GameScr.vItemMap.size()));
      h.put("bench.power", String.valueOf(me.cPower));
      h.put("bench.powerGain", String.valueOf(me.cPower - powerAtStart));
      h.put("bench.tnGain", String.valueOf(me.cTiemNang - tnAtStart));
      h.put("bench.pos", me.cx + "/" + me.cy);
      StringBuffer npcs = new StringBuffer();
      for (int i = 0; i < GameScr.vNpc.size(); i++) {
         nro.model.Npc n = (nro.model.Npc)GameScr.vNpc.elementAt(i);
         if (n != null && n.template != null) {
            npcs.append(i > 0 ? " " : "").append(n.template.npcTemplateId).append('@').append(n.cx)
               .append(n.isHideNpc ? "h" : "").append(n.statusMe == 15 ? "s15" : "");
         }
      }

      StringBuffer others = new StringBuffer();
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != null && c.charID <= 0) others.append(others.length() > 0 ? " " : "").append(c.charID).append(':').append(c.cName);
      }

      h.put("bench.others", others.toString().replace(',', ';'));
      h.put("bench.combat.variant", nro.hook.combat.CombatCore.variant());
      h.put("bench.task", me.taskMaint != null ? me.taskMaint.taskId + "." + me.taskMaint.index : "");

      h.put("bench.npcs", npcs.toString());
      h.put("bench.gate", Travel.gateMenu());
      h.put("bench.trip", Travel.diag(now));
      h.put("bench.stash", nro.hook.item.StashTrip.state());
      Hashtable t = new Hashtable();
      Travel.report(t);
      h.put("bench.capsuleBag", String.valueOf(t.get("travel.capsuleBag")).replace(',', ' '));
      h.put("bench.hp", me.cHP + "/" + me.cHPFull);
      h.put("bench.deaths", String.valueOf(deaths));
      h.put("bench.capsules", String.valueOf(caps));
      h.put("bench.capsuleGain", String.valueOf(capsuleGain));
      h.put("bench.detector", String.valueOf(count(DETECTOR)));
      h.put("bench.tdlt", String.valueOf(count(TDLT)));
      h.put("bench.beans", String.valueOf(nro.hook.supply.BeanKeeper.beans(me.arrItemBag)));
      h.put("bench.pick.sent", String.valueOf(PickCore.AUTO.sent()));
      h.put("bench.pick.got", String.valueOf(PickCore.AUTO.got()));
      for (int i = 0; i < PKT.length; i++) {
         h.put("bench.pkt." + PKT[i], String.valueOf(Session_ME.sentByCommand[PKT[i] & 0xFF]));
      }

      h.put("bench.net.err", NetTrace.errors());
      h.put("bench.net.drift", String.valueOf(NetTrace.drifts()));
      last = h;
   }

   public static void report(Hashtable h) {
      for (java.util.Enumeration e = last.keys(); e.hasMoreElements(); ) {
         Object k = e.nextElement();
         h.put(k, last.get(k));
      }
   }

   private static int count(int templateId) {
      Item[] bag = Char.myCharz().arrItemBag;
      int n = 0;
      for (int i = 0; bag != null && i < bag.length; i++) {
         if (bag[i] != null && bag[i].template != null && bag[i].template.id == templateId) n += Math.max(1, bag[i].quantity);
      }

      return n;
   }
}
