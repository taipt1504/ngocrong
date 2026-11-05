package nro.hook.combat;

import nro.hook.core.Body;
import nro.map.TileMap;
import nro.model.Char;
import nro.model.Mob;
import nro.model.Skill;
import nro.screen.GameScr;

/**
 * Research telemetry of the client's attack packets (-Dnro.combattrace=true, off by default; off, every entry point
 * returns at once and nothing is allocated): CombatCore's own and, through CombatCore.attackPacket, the stock fire's
 * and the pet call's at the focus (owner: who holds the body, "stock" when nobody; Tàn sát without TDLT attacks with
 * the stock fire, run N1 of bench-2026-11-02.md traced none of its 1 637 packets 54). Each one is kept in a small ring with what
 * the client knew at the send, then resolved from the server messages of the next RESOLVE_MS (MOB_HP -9, NPC_DIE -12,
 * PLAYER_UP_EXP -3, UPDATE_COOLDOWN -94, through the EventBus) and printed as one line:
 *
 * [ctrace] A,sent,owner,variant,kind,mob,tpl,hp,hpPct,dx,dy,skill,lvl,cdLeft,since,comp,aliveMobs,players,hpMs,expMs,
 * exp,diedMs,killExp,cdsync,class,rtt,otherExp,capped,by,petAtk,othAtk,sup,sdx,sdy,pdx,pdy
 *
 * sent: send time (ms, wall clock); owner: farm, evhunt, akb, ak, pet (CombatCore), or the body holder of a stock
 * packet; kind: m mob, c char (a boss: no id printed, mob and tpl -1); hp, hpPct: target HP at send; dx, dy: target minus us (px); skill, lvl: skill template id and level;
 * cdLeft: ms of the skill's cooldown left at send (negative: open since); since: ms since our previous attack packet
 * (-1 none); comp: other players within COMPETE_PX of the target; aliveMobs, players: in the zone; hpMs, expMs,
 * diedMs: ms from the send to the first HP drop of that mob, to the exp given to this packet, to the mob's death (-1
 * none in the window); exp: its amount (own exp only: a -3 of any type with an HP drop of the target within HP_EXP_MS,
 * either order); killExp: 1 when it died within KILL_EXP_MS of our exp (our last hit, likely; a char: see below);
 * cdsync: 1 when the server corrected the cooldown of that skill after it (refused as too early); class: see classify; rtt: the send-to-exp median of the last landed packets (the estimate the class used);
 * otherExp: exp without an HP drop of the target beside it (the pet's, the egg's, a clan share, a quest) that came
 * while this was our newest packet or was given to it and never met a drop, never counted as ours; capped: 1 when
 * LANDED stands on the HP drop alone (no -3 of any type for CAPPED_MS while we attack: a character at the power limit
 * gets none; also needs CAPPED_STREAK such packets since the last own exp). A char target (boss) has no -9: its HP
 * drop is read from the char every frame. A mob's death (-12) is an HP drop too: the killing hit comes with no -9.
 * A char packet is also LANDED on an HP drop alone (event creatures give no exp: run E1 of bench-2026-11-02.md): each
 * drop goes to the oldest pending packet at that char sent at most HitRates.DROP_LAND_MS before it and not given one
 * yet. A char dies at HP 0, or when it leaves the map at 5 % HP or less while we stay in the map and zone (a Zombie
 * blows up); killExp is then 1 for the packet whose drop was its last (our last hit).
 *
 * by: who the server last showed hitting the mob (PLAYER_ATTACK_NPC 54) within BY_MS before its death: 0 nobody seen
 * (our own hit, or a hit the server did not show us), 1 our pet, 2 another player, 3 another player's pet; petAtk,
 * othAtk: hits by our pet and by any other char (player or pet) the server showed on that mob from BY_MS before the
 * send to the resolve.
 * sup: the mob's levelBoss (siêu quái > 0); sdx, sdy: its spawn point (where the server has it) minus us; pdx, pdy:
 * the target minus our position as last sent to the server (cxSend, cySend: the server measures reach from there).
 * Also "[ctrace] RESPAWN,t,map,zone,mob,tpl,x,y,delayMs,phaseMs" (phaseMs = delayMs mod 1000: a respawn timer
 * checked on a ~1 s server loop shares one phase per zone) for each mob that comes alive again in the zone it died in
 * (spawn point x, y), "[ctrace] EXP,t,type,amount" for every -3 (type: the stat that rises, 0 power, 1 potential,
 * 2 both; Controller PLAYER_UP_EXP, not who caused it), "[ctrace] VARIANT,t,name" when the A/B variant changes and "[ctrace] BUDGET,t,owner,..." (the
 * owner's TimeBudget) from the owners.
 *
 * Times are those of the frame that drained the message (EventBus has no time stamp): a frame (25-40 ms) of
 * granularity on hpMs, expMs, diedMs. Exp attribution (the server sends one -3 per hit at once, none for a hit on a
 * dead mob; its type says nothing about who caused it, and the official server sends type 2 for our own hits:
 * bench-2026-11-02.md): a -3 of any type goes to the oldest pending packet with no exp yet sent at most RESOLVE_MS
 * before, preferring one whose target lost HP within HP_EXP_MS, skipping one whose mob died more than KILL_EXP_MS
 * before; it is ours once an HP drop of that target comes within HP_EXP_MS of it (either order), else it moves to
 * otherExp at the resolve.
 * Game thread only.
 */
public final class CombatTrace {
   static final long RESOLVE_MS = 1500L;
   /** An own exp counts as LANDED only with an HP drop of the target this close to it (the same frame, in practice). */
   static final long HP_EXP_MS = 100L;
   /**
    * No own -3 for this long while we send attack packets, and CAPPED_STREAK resolved mob packets saw an HP drop of
    * their target without one (counted since the last own exp): the character is taken to be at the power limit (an
    * idle stretch alone is not enough).
    */
   static final long CAPPED_MS = 60000L;
   static final int CAPPED_STREAK = 10;
   static final long KILL_EXP_MS = 150L;
   /** Jitter allowed past one rtt for a death that still beat our packet to the server. */
   static final long STOLEN_SLACK_MS = 100L;
   /** The rtt estimate until a packet landed. */
   static final long DEFAULT_RTT_MS = 200L;
   static final int COMPETE_PX = 120;
   /** A shown hit on a mob this long before its death (or before our send) counts for by, petAtk, othAtk. */
   static final long BY_MS = 1000L;
   static final int RING = 16;
   public static final String LANDED = "LANDED";
   public static final String DEAD_BEFORE = "DEAD_BEFORE";
   public static final String STOLEN = "STOLEN";
   public static final String NO_EXP_OTHER = "NO_EXP_OTHER";

   /** Where the lines go: stdout in the game, a list in a test. */
   public interface Sink {
      void line(String s);
   }

   static final class Out implements Sink {
      public void line(String s) {
         System.out.println("[ctrace] " + s);
      }
   }

   /** One attack packet until it is resolved. */
   static final class Rec {
      boolean used;
      long sent;
      String owner;
      String variant;
      char kind;
      int mob;
      int tpl;
      long hp;
      long maxHp;
      int dx;
      int dy;
      int skill;
      int lvl;
      int skillId;
      long cdLeft;
      long since;
      int comp;
      int aliveMobs;
      int players;
      boolean aliveAtSend;
      long hpAt;
      long lastHpAt;
      long expAt;
      long exp;
      long diedAt;
      boolean cdsync;
      long otherExp;
      /** An HP drop of the target within HP_EXP_MS of our own exp (either order). */
      boolean hpNearExp;
      /** A char target (no -9 for chars): its HP is read every frame (tick) instead; null for a mob. */
      Char chr;
      long chrHp;
      /** A char target: the drop given to this packet (-1 none), its char's latest drop, the map and zone at send. */
      long landAt;
      long charDropAt;
      boolean dropNow;
      boolean lastHit;
      int map;
      int zone;
      int by;
      int petAtk;
      int othAtk;
      int sup;
      int sdx;
      int sdy;
      int pdx;
      int pdy;
   }

   private static boolean on = "true".equals(System.getProperty("nro.combattrace"));
   private static Sink sink = new Out();
   private static Rec[] ring;
   private static boolean header;
   /** When the last exp of any type came, and the first packet we traced (for capped). */
   private static long anyExpAt = -1L;
   private static long firstSent = -1L;
   private static int dropNoExp;
   private static long[] rtts;
   private static int rttCount;
   private static long[] scratch;
   /** Per mob id (0-255): last HP seen; death time, map, zone, spawn point, template for the respawn lines. */
   private static long[] mobHp;
   private static long[] diedAt;
   private static int[] diedMap;
   private static int[] diedZone;
   /** Per mob id: the last hit another char was shown making on it, and who (by codes). */
   private static long[] atkAt;
   private static int[] atkWho;

   static {
      if (on) {
         allocate();
      }
   }

   private CombatTrace() {
   }

   private static void allocate() {
      ring = new Rec[RING];
      for (int i = 0; i < RING; i++) {
         ring[i] = new Rec();
      }

      rtts = new long[16];
      scratch = new long[16];
      mobHp = new long[256];
      diedAt = new long[256];
      diedMap = new int[256];
      diedZone = new int[256];
      atkAt = new long[256];
      atkWho = new int[256];
   }

   public static boolean on() {
      return on;
   }

   /** Tests: on or off, every record forgotten; lines go to s (null: stdout). */
   static void enable(boolean enabled, Sink s) {
      on = enabled;
      sink = s != null ? s : new Out();
      header = false;
      anyExpAt = -1L;
      firstSent = -1L;
      dropNoExp = 0;
      rttCount = 0;
      if (enabled) {
         allocate();
      }
   }

   static String owner(int level) {
      if (level == Body.FARM) return "farm";
      if (level == Body.EVENT) return "evhunt";
      if (level == Body.AKB) return "akb";
      if (level == Body.AK) return "ak";
      if (level == Body.PET) return "pet";
      return String.valueOf(level);
   }

   /**
    * The class of a resolved packet, pure. rtt is the send-to-exp time of a landed packet: the death (seen at diedAt)
    * happened on the server about rtt/2 before, and our packet reached it about rtt/2 after the send.
    * LANDED: our own exp came for it with an HP drop of the target within HP_EXP_MS of it (hpNearExp: any drop, not
    * only the first, so a contested mob's earlier drop by someone else does not hide ours). DEAD_BEFORE: the mob was dead at the send, or its death was on its way to us already
    * (died less than rtt/2 after the send: the server killed it before we sent). STOLEN: it died while our packet was
    * on its way or being handled (rtt/2 to rtt + STOLEN_SLACK_MS after the send) and we got no exp: someone else's
    * kill. NO_EXP_OTHER: anything else without exp (refused as too early, out of reach, a later death, a boss).
    * expAt, diedAt: -1 none.
    */
   static String classify(boolean aliveAtSend, long sent, long expAt, boolean hpNearExp, long diedAt, long rtt) {
      if (expAt >= 0L && hpNearExp) return LANDED;
      if (!aliveAtSend) return DEAD_BEFORE;
      if (diedAt >= 0L) {
         long d = diedAt - sent;
         if (d < rtt / 2L) return DEAD_BEFORE;
         if (d <= rtt + STOLEN_SLACK_MS) return STOLEN;
      }

      return NO_EXP_OTHER;
   }

   /** CombatCore, before its packet 54 at m goes out: what the client knows now. lastSend: our previous packet. */
   static void mob(int level, Mob m, Skill s, long now, long lastSend) {
      if (!on) {
         return;
      }

      Char me = Char.myCharz();
      where(record(now, level, 'm', m.mobId, m.templateId, m.hp, m.maxHp, m.x - me.cx, m.y - me.cy, s, lastSend,
         competitors(m.x, m.y), CombatCore.alive(m)), m, me);
   }

   /** CombatCore, before its packet -60 at a char (a boss) goes out. */
   static void chr(int level, Char c, Skill s, long now, long lastSend) {
      if (!on) {
         return;
      }

      Char me = Char.myCharz();
      Rec r = record(now, level, 'c', -1, -1, c.cHP, c.cHPFull, c.cx - me.cx, c.cy - me.cy, s, lastSend,
         competitors(c.cx, c.cy), CombatCore.alive(c));
      if (r != null) {
         r.chr = c;
         r.chrHp = c.cHP;
      }
   }

   /**
    * CombatCore.attackPacket, for a packet that is not CombatCore's own (the stock auto-fire, the pet call; Tàn sát
    * without TDLT attacks this way): its target is the focus (t, a Mob or a Char), its skill the one selected; the
    * owner is whoever holds the body ("stock" when nobody). lastPacket: the client's previous attack packet.
    */
   /** A mob packet's sup, spawn offset and offset from the position the server has for us. */
   private static void where(Rec r, Mob m, Char me) {
      if (r == null) {
         return;
      }

      r.sup = m.levelBoss;
      r.sdx = m.xFirst - me.cx;
      r.sdy = m.yFirst - me.cy;
      r.pdx = m.x - me.cxSend;
      r.pdy = m.y - me.cySend;
   }

   static void stock(Object t, Skill s, long now, long lastPacket) {
      if (!on || s == null || s.template == null) {
         return;
      }

      String who = Body.owner();
      String owner = who.length() > 0 ? who : "stock";
      Char me = Char.myCharz();
      if (t instanceof Mob) {
         Mob m = (Mob)t;
         where(record(now, owner, 'm', m.mobId, m.templateId, m.hp, m.maxHp, m.x - me.cx, m.y - me.cy, s, lastPacket,
            competitors(m.x, m.y), CombatCore.alive(m)), m, me);
      } else if (t instanceof Char) {
         Char c = (Char)t;
         Rec r = record(now, owner, 'c', -1, -1, c.cHP, c.cHPFull, c.cx - me.cx, c.cy - me.cy, s, lastPacket,
            competitors(c.cx, c.cy), CombatCore.alive(c));
         if (r != null) {
            r.chr = c;
            r.chrHp = c.cHP;
         }
      }
   }

   private static Rec record(long now, int level, char kind, int mob, int tpl, long hp, long maxHp, int dx, int dy,
      Skill s, long lastSend, int comp, boolean alive) {
      return record(now, owner(level), kind, mob, tpl, hp, maxHp, dx, dy, s, lastSend, comp, alive);
   }

   private static Rec record(long now, String owner, char kind, int mob, int tpl, long hp, long maxHp, int dx, int dy,
      Skill s, long lastSend, int comp, boolean alive) {
      int players = 0;
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != null && c.charID > 0 && !c.isPet && !c.isMiniPet) players++;
      }

      int aliveMobs = 0;
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (m != null && !m.isMobMe && CombatCore.alive(m)) aliveMobs++;
      }

      return sent(now, owner, CombatCore.variant(), kind, mob, tpl, hp, maxHp, dx, dy, s.template.id, s.point, s.skillId,
         s.coolDown - (now - s.lastTimeUseThisSkill), lastSend > 0L ? now - lastSend : -1L, comp, aliveMobs, players, alive);
   }

   /** Other players (not pets) within COMPETE_PX of a point. */
   private static int competitors(int x, int y) {
      int n = 0;
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != null && c.charID > 0 && !c.isPet && !c.isMiniPet && Math.abs(c.cx - x) <= COMPETE_PX
            && Math.abs(c.cy - y) <= COMPETE_PX) {
            n++;
         }
      }

      return n;
   }

   /** One packet sent: kept until resolved (the oldest pending one is printed early when the ring is full). */
   static Rec sent(long now, String owner, String variant, char kind, int mob, int tpl, long hp, long maxHp, int dx,
      int dy, int skill, int lvl, int skillId, long cdLeft, long since, int comp, int aliveMobs, int players,
      boolean aliveAtSend) {
      if (!on) {
         return null;
      }

      Rec r = null;
      Rec oldest = null;
      for (int i = 0; i < RING; i++) {
         Rec x = ring[i];
         if (!x.used) {
            r = x;
            break;
         }

         if (oldest == null || x.sent < oldest.sent) oldest = x;
      }

      if (r == null) {
         resolve(oldest);
         r = oldest;
      }

      if (firstSent < 0L) {
         firstSent = now;
      }

      r.used = true;
      r.sent = now;
      r.owner = owner;
      r.variant = variant;
      r.kind = kind;
      r.mob = mob;
      r.tpl = tpl;
      r.hp = hp;
      r.maxHp = maxHp;
      r.dx = dx;
      r.dy = dy;
      r.skill = skill;
      r.lvl = lvl;
      r.skillId = skillId;
      r.cdLeft = cdLeft;
      r.since = since;
      r.comp = comp;
      r.aliveMobs = aliveMobs;
      r.players = players;
      r.aliveAtSend = aliveAtSend;
      r.hpAt = -1L;
      r.lastHpAt = -1L;
      r.expAt = -1L;
      r.exp = 0L;
      r.diedAt = -1L;
      r.cdsync = false;
      r.otherExp = 0L;
      r.hpNearExp = false;
      r.chr = null;
      r.landAt = -1L;
      r.charDropAt = -1L;
      r.dropNow = false;
      r.lastHit = false;
      r.map = TileMap.mapID;
      r.zone = TileMap.zoneID;
      r.by = 0;
      r.petAtk = 0;
      r.othAtk = 0;
      r.sup = 0;
      r.sdx = 0;
      r.sdy = 0;
      r.pdx = 0;
      r.pdy = 0;
      if (mob >= 0 && mob < 256) {
         mobHp[mob] = hp;
         if (atkAt[mob] > 0L && now - atkAt[mob] <= BY_MS) {
            if (atkWho[mob] == 1) r.petAtk++;
            else r.othAtk++;
         }
      }

      return r;
   }

   /** An HP drop of r's target at t. */
   private static void hpDrop(Rec r, long t) {
      if (r.hpAt < 0L) r.hpAt = t;
      r.lastHpAt = t;
      if (r.expAt >= 0L && !r.hpNearExp && Math.abs(t - r.expAt) <= HP_EXP_MS) own(r);
   }

   /** r's exp met an HP drop of its target: our hit. */
   private static void own(Rec r) {
      r.hpNearExp = true;
      dropNoExp = 0;
      rtts[rttCount++ % rtts.length] = r.expAt - r.sent;
   }

   /** MOB_HP (-9): the mob's HP now; a drop marks the pending packets at it. */
   public static void onMobHp(int mob, long hp, long t) {
      if (!on || mob < 0 || mob >= 256) {
         return;
      }

      boolean drop = hp < mobHp[mob];
      mobHp[mob] = hp;
      if (!drop) {
         return;
      }

      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.used && r.kind == 'm' && r.mob == mob && r.sent <= t) {
            hpDrop(r, t);
         }
      }
   }

   /** NPC_DIE (-12): the pending packets at it see the death; kept for the respawn line. x, y: its spawn point. */
   public static void onMobDie(int mob, long t, int map, int zone) {
      if (!on || mob < 0 || mob >= 256) {
         return;
      }

      mobHp[mob] = 0L;
      diedAt[mob] = t;
      diedMap[mob] = map;
      diedZone[mob] = zone;
      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.used && r.kind == 'm' && r.mob == mob && r.sent <= t && r.diedAt < 0L) {
            r.diedAt = t;
            r.by = atkAt[mob] > 0L && t - atkAt[mob] <= BY_MS ? atkWho[mob] : 0;
            hpDrop(r, t); // the killing hit: -12 with no -9
         }
      }
   }

   /** The code for who a char is: 1 our pet, 2 another player, 3 another player's pet. */
   static int who(int charId, int me) {
      if (charId == -me) return 1;
      return charId > 0 ? 2 : 3;
   }

   /** PLAYER_ATTACK_NPC (54): another char (charId; ours too when it is our pet) was shown hitting mobs. */
   public static void onOtherAttack(int charId, Mob[] mobs, long t) {
      if (!on || mobs == null) {
         return;
      }

      int w = who(charId, Char.myCharz().charID);
      for (int k = 0; k < mobs.length; k++) {
         Mob m = mobs[k];
         if (m != null) {
            shownHit(w, m.mobId, t);
         }
      }
   }

   /** A hit by who-code w on mob id at t, as the server showed it. */
   static void shownHit(int w, int mob, long t) {
      if (!on || mob < 0 || mob >= 256) {
         return;
      }

      atkAt[mob] = t;
      atkWho[mob] = w;
      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.used && r.kind == 'm' && r.mob == mob && (r.diedAt < 0L || t <= r.diedAt)) {
            if (w == 1) r.petAtk++;
            else r.othAtk++;
         }
      }
   }

   /** NPC_LIVE: a respawn line when it died in this zone (spawn point x, y), with the delay since its death. */
   public static void onMobLive(int mob, int tpl, int x, int y, long hp, long t, int map, int zone) {
      if (!on || mob < 0 || mob >= 256) {
         return;
      }

      mobHp[mob] = hp;
      if (diedAt[mob] > 0L && diedMap[mob] == map && diedZone[mob] == zone) {
         long delay = t - diedAt[mob];
         sink.line("RESPAWN," + t + "," + map + "," + zone + "," + mob + "," + tpl + "," + x + "," + y + "," + delay + ","
            + delay % 1000L);
      }

      diedAt[mob] = 0L;
   }

   /**
    * PLAYER_UP_EXP (-3) of any type: given to one pending packet (see the class comment), ours once it meets an HP
    * drop of that packet's target; with no such packet, to the otherExp of our newest pending packet.
    */
   public static void onExp(int type, long amount, long t) {
      if (!on) {
         return;
      }

      sink.line("EXP," + t + "," + type + "," + amount);
      anyExpAt = t;
      Rec best = null;
      boolean bestSameFrame = false;
      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (!r.used || r.expAt >= 0L || !r.aliveAtSend || r.sent > t || t - r.sent > RESOLVE_MS
            || r.diedAt >= 0L && t - r.diedAt > KILL_EXP_MS) {
            continue;
         }

         boolean same = r.lastHpAt >= 0L && Math.abs(t - r.lastHpAt) <= HP_EXP_MS;
         if (best == null || same && !bestSameFrame || same == bestSameFrame && r.sent < best.sent) {
            best = r;
            bestSameFrame = same;
         }
      }

      if (best != null) {
         best.expAt = t;
         best.exp = amount;
         if (bestSameFrame) own(best);
         return;
      }

      Rec newest = null;
      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.used && r.sent <= t && (newest == null || r.sent > newest.sent)) newest = r;
      }

      if (newest != null) {
         newest.otherExp += amount;
      }
   }

   /** UPDATE_COOLDOWN (-94) for a skill: the latest pending packet with it was refused as too early. */
   public static void onSync(int skillId, long t) {
      if (!on) {
         return;
      }

      Rec last = null;
      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.used && r.skillId == skillId && r.sent <= t && (last == null || r.sent > last.sent)) last = r;
      }

      if (last != null) {
         last.cdsync = true;
      }
   }

   /** Every frame: prints the packets whose window closed. */
   public static void tick(long now) {
      if (!on) {
         return;
      }

      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         r.dropNow = r.used && r.chr != null && r.chr.cHP < r.chrHp;
         if (r.dropNow) {
            hpDrop(r, now);
            r.charDropAt = now;
         }
      }

      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.dropNow) {
            landOldest(r.chr, now);
         }
      }

      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.used && r.chr != null) {
            boolean left = !GameScr.vCharInMap.contains(r.chr) && TileMap.mapID == r.map && TileMap.zoneID == r.zone
               && !Char.ischangingMap && !Char.isLoadingMap // MAP_CLEAR empties the list before the zone id changes
               && r.chr.cHP * 20L <= r.chr.cHPFull;
            if (r.diedAt < 0L && r.aliveAtSend && (r.chr.cHP <= 0L && r.chrHp > 0L || left)) {
               r.diedAt = now;
               r.lastHit = r.landAt >= 0L && r.landAt == r.charDropAt;
            }

            r.chrHp = r.chr.cHP;
         }

         if (r.used && now - r.sent >= RESOLVE_MS) {
            resolve(r);
         }
      }
   }

   /** A drop of c now: to the oldest pending packet at c sent within DROP_LAND_MS that has none yet. */
   private static void landOldest(Char c, long now) {
      Rec best = null;
      for (int i = 0; i < RING; i++) {
         Rec r = ring[i];
         if (r.used && r.chr == c && r.landAt < 0L && r.sent <= now && now - r.sent <= HitRates.DROP_LAND_MS
            && (best == null || r.sent < best.sent)) {
            best = r;
         }
      }

      if (best != null) {
         best.landAt = now;
      }

      for (int i = 0; i < RING; i++) {
         if (ring[i].chr == c) ring[i].dropNow = false; // one drop, one packet
      }
   }

   /** A marker line (VARIANT, BUDGET). */
   public static void mark(String what, long t, String rest) {
      if (on) {
         sink.line(what + "," + t + (rest.length() > 0 ? "," + rest : ""));
      }
   }

   /** The send-to-exp median of the last landed packets, DEFAULT_RTT_MS before any. */
   static long rtt() {
      int n = Math.min(rttCount, rtts.length);
      if (n == 0) return DEFAULT_RTT_MS;
      System.arraycopy(rtts, 0, scratch, 0, n);
      java.util.Arrays.sort(scratch, 0, n);
      return scratch[n / 2];
   }

   private static void resolve(Rec r) {
      if (!header) {
         header = true;
         sink.line("H,sent,owner,variant,kind,mob,tpl,hp,hpPct,dx,dy,skill,lvl,cdLeft,since,comp,aliveMobs,players,hpMs,"
            + "expMs,exp,diedMs,killExp,cdsync,class,rtt,otherExp,capped,by,petAtk,othAtk,sup,sdx,sdy,pdx,pdy");
      }

      if (r.expAt >= 0L && !r.hpNearExp) {
         r.otherExp += r.exp; // never met an HP drop of the target: not ours
         r.exp = 0L;
         r.expAt = -1L;
      }

      long rtt = rtt();
      String cls = classify(r.aliveAtSend, r.sent, r.expAt, r.hpNearExp, r.diedAt, rtt);
      // at the power limit no -3 comes at all: an HP drop of the target within one rtt (+ slack) of the send lands
      boolean dropOnly = r.kind == 'm' && r.expAt < 0L && r.hpAt >= 0L && r.hpAt - r.sent <= rtt + STOLEN_SLACK_MS;
      boolean capped = dropOnly && dropNoExp >= CAPPED_STREAK
         && r.sent - (anyExpAt >= 0L ? anyExpAt : firstSent) > CAPPED_MS;
      if (capped || r.kind == 'c' && r.landAt >= 0L) {
         cls = LANDED;
      }

      if (dropOnly) {
         dropNoExp++; // back to 0 at the next own exp (own)
      }

      boolean killExp = r.kind == 'c' ? r.lastHit
         : r.expAt >= 0L && r.diedAt >= 0L && Math.abs(r.diedAt - r.expAt) <= KILL_EXP_MS;
      sink.line("A," + r.sent + "," + r.owner + "," + r.variant + "," + r.kind + "," + r.mob + "," + r.tpl + "," + r.hp
         + "," + (r.maxHp > 0L ? r.hp * 100L / r.maxHp : -1L) + "," + r.dx + "," + r.dy + "," + r.skill + "," + r.lvl + ","
         + r.cdLeft + "," + r.since + "," + r.comp + "," + r.aliveMobs + "," + r.players + "," + ago(r.hpAt, r.sent) + ","
         + ago(r.expAt, r.sent) + "," + r.exp + "," + ago(r.diedAt, r.sent) + "," + (killExp ? 1 : 0) + ","
         + (r.cdsync ? 1 : 0) + "," + cls + "," + rtt + "," + r.otherExp + "," + (capped ? 1 : 0) + "," + r.by
         + "," + r.petAtk + "," + r.othAtk + "," + r.sup + "," + r.sdx + "," + r.sdy + "," + r.pdx + "," + r.pdy);
      r.used = false;
   }

   private static long ago(long at, long sent) {
      return at >= 0L ? at - sent : -1L;
   }
}
