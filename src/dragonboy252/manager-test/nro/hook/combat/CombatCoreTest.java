package nro.hook.combat;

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

import nro.hook.core.Body;
import nro.hook.core.Clock;
import nro.model.Char;
import nro.model.IMapObject;
import nro.model.Mob;
import nro.model.Skill;
import nro.model.SkillTemplate;
import nro.net.ISession;
import nro.net.Message;
import nro.net.Service;
import nro.screen.GameScr;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * CombatCore (FEATURES.md 4.3, P1.3): the rules E1-E6 (and the E7 hard stop) on its one send path, with a stepped
 * Clock, a recording Wire for the GameScr calls and a fake network session behind the real Service, so the packets
 * checked are the bytes Service.sendPlayerAttack writes. Gradle runs tests from src/dragonboy252.
 */
public class CombatCoreTest {
   private static final long T0 = 1000000L;

   /** The game calls that are not attack packets. */
   static class Rec implements CombatCore.Wire {
      final List<String> calls = new ArrayList<String>();
      int auto;
      boolean captcha;

      public void select(Skill s) {
         calls.add("select " + s.template.id);
         Char.myCharz().myskill = s; // as GameScr.doSelectSkill
      }

      public void arm(IMapObject target) {
         calls.add("arm");
         auto = 10;
      }

      public void holdFire() {
         auto = 0;
      }

      public int auto() {
         return auto;
      }

      public void useAlone(Skill s) {
         calls.add("alone " + s.template.id);
      }

      public void useOn(Skill s) {
         calls.add("on " + s.template.id);
      }

      public void useOwn(Skill s) {
         calls.add("own " + s.template.id);
      }

      public boolean captcha() {
         return captcha;
      }
   }

   /** Every message Service hands to the network. */
   static final class Net implements ISession {
      final List<Message> sent = new ArrayList<Message>();

      public void sendMessage(Message m) {
         sent.add(m);
      }
   }

   static final class Stepped extends Clock {
      long t = T0;

      public long millis() {
         return t;
      }
   }

   private final Rec wire = new Rec();
   private final Net net = new Net();
   private final Stepped clock = new Stepped();
   private Service service;
   private Char me;
   private Skill punch;
   private Mob mob;

   @Before
   public void setUp() {
      Clock.use(clock);
      CombatCore.use(wire);
      CombatCore.reset();
      service = Service.instance;
      Service.instance = new Service();
      Service.instance.session = net;
      me = Char.myCharz();
      me.statusMe = 1;
      me.cHP = 100L;
      me.cHPFull = 100L;
      me.cStamina = 1000;
      me.cx = 100;
      me.cy = 240;
      me.cdir = 1;
      Char.isLoadingMap = false;
      punch = skill(0, 1, 600, 60, 40);
      me.myskill = punch;
      mob = new Mob();
      mob.mobId = 7;
      mob.status = 5;
      mob.hp = 1000L;
      mob.maxHp = 2000L;
      mob.x = 120;
      mob.xFirst = 120;
      mob.y = 240;
      mob.yFirst = 240;
   }

   @After
   public void tearDown() {
      Clock.use(null);
      CombatCore.use(null);
      CombatCore.reset();
      Service.instance = service;
      me.myskill = null;
      GameScr.vCharInMap.removeAllElements();
   }

   private static Skill skill(int id, int type, int coolDown, int dx, int dy) {
      Skill s = new Skill();
      s.template = new SkillTemplate();
      s.template.id = (byte)id;
      s.template.type = type;
      s.skillId = (short)(id * 10);
      s.coolDown = coolDown;
      s.dx = dx;
      s.dy = dy;
      return s;
   }

   private int hit(Mob m, Skill s) {
      return CombatCore.hitMob(Body.FARM, m, s, clock.t);
   }

   /** Run R1: under TDLT the farm holds the stock auto-play off, so it eats a bean at 20 % HP or KI as that auto-play would. */
   @Test
   public void eatsABeanAtTwentyPercentLikeTheStockAutoPlay() {
      assertTrue("HP at 20 %", CombatCore.stockBean(true, false, false, true, 60000L, 300000L, 9000L, 9000L));
      assertTrue("KI at 10 %", CombatCore.stockBean(true, false, false, true, 300000L, 300000L, 900L, 9000L));
      assertFalse("HP 21 %, KI full", CombatCore.stockBean(true, false, false, true, 63000L, 300000L, 9000L, 9000L));
      assertFalse("no TDLT: the stock client would not eat", CombatCore.stockBean(false, false, false, true, 1L, 300000L, 9000L, 9000L));
      assertFalse("Auto đậu thần on keeps its own rule", CombatCore.stockBean(true, true, false, true, 1L, 300000L, 9000L, 9000L));
      assertFalse("dead", CombatCore.stockBean(true, false, true, true, 0L, 300000L, 9000L, 9000L));
      assertFalse("not loaded yet", CombatCore.stockBean(true, false, false, true, 0L, 0L, 0L, 0L));
      assertFalse("no bean in the bag: no \"hết đậu\" every frame", CombatCore.stockBean(true, false, false, false, 1L, 300000L, 9000L, 9000L));
   }

   @Test
   public void e1OnePacketWithOneMobInTheStockFormat() throws IOException {
      assertEquals(CombatCore.SENT, hit(mob, punch));
      assertEquals(1, net.sent.size());
      Message m = net.sent.get(0);
      assertEquals(54, m.command); // PLAYER_ATTACK_NPC, never -4 / 67
      byte[] d = m.getData();
      assertEquals("mob id, then the cdir byte", 2, d.length);
      assertEquals(7, d[0]);
      assertEquals(1, d[1]);
      assertEquals("the stamp the stock cast makes", T0, punch.lastTimeUseThisSkill);
      assertEquals(T0, CombatCore.lastSend());
   }

   @Test
   public void e1OnePacketWithOneCharForABoss() {
      Char boss = new Char();
      boss.charID = -1000000433;
      boss.cHP = 500L;
      boss.cx = 110;
      boss.cy = 240;
      GameScr.vCharInMap.addElement(boss);
      assertEquals(CombatCore.SENT, CombatCore.hitChar(Body.AKB, boss, punch, clock.t));
      assertEquals(1, net.sent.size());
      Message m = net.sent.get(0);
      assertEquals(-60, m.command); // PLAYER_ATTACK_PLAYER with this one char
      assertEquals("char id (int), then cdir", 5, m.getData().length);
   }

   @Test
   public void e1NoOtherClassSendsAnAttackPacket() throws IOException {
      List<File> files = new ArrayList<File>();
      collect(new File("manager"), files);
      List<String> bad = new ArrayList<String>();
      for (File f : files) {
         String src = read(f);
         int n = count(src, "sendPlayerAttack(");
         if (f.getName().equals("CombatCore.java")) {
            assertEquals("the one send", 1, n);
            assertEquals("one target added per packet", 2, count(src, "v.addElement("));
         } else if (n > 0) {
            bad.add(f.getPath());
         }
      }

      assertEquals(new ArrayList<String>(), bad);
      assertFalse(new File("java/nro/mod/auto/AutoAttack.java").exists());
      // the mod's own attack send left: Trị thương on ourselves (AutoHealNamek, through SkillKeeper's slot and
      // Service's 500 ms floor); PetHelper's went at P1.9, no new one may come
      files.clear();
      collect(new File("java/nro/mod"), files);
      List<String> mod = new ArrayList<String>();
      for (File f : files) {
         if (count(read(f), "sendPlayerAttack(") > 0) {
            mod.add(f.getName());
         }
      }

      java.util.Collections.sort(mod);
      assertEquals("[AutoHealNamek.java]", mod.toString());
   }

   @Test
   public void e2NeverAtADeadTarget() {
      mob.hp = 0L;
      assertEquals(CombatCore.DEAD, hit(mob, punch));
      mob.startDie(); // NPC_DIE
      mob.hp = 1L; // then a late MOB_HP and a hit effect (setInjure): HP 1 of 2000, the hurt status
      mob.status = 7;
      assertEquals(CombatCore.DEAD, hit(mob, punch));
      mob.isDisable = false;
      mob.hp = 500L;
      mob.status = 1; // dying
      assertEquals(CombatCore.DEAD, hit(mob, punch));
      Char gone = new Char();
      gone.cHP = 500L; // not in the map's list any more
      assertEquals(CombatCore.DEAD, CombatCore.hitChar(Body.AKB, gone, punch, clock.t));
      assertEquals(0, net.sent.size());
   }

   @Test
   public void aCorrectionIsKnownPerSkillSoACastAfterAnotherSkillsCorrectionStaysACast() {
      Skill other = skill(4, 1, 500, 60, 40);
      me.vSkill.removeAllElements();
      me.vSkill.addElement(punch);
      me.vSkill.addElement(other);
      other.lastTimeUseThisSkill = T0 - 100L;
      CombatCore.onCooldown(other.skillId, 0); // -94 for the other skill only
      assertEquals(other.lastTimeUseThisSkill, CombatCore.syncStamp(other));
      assertEquals("no correction of the selected skill", -1L, CombatCore.syncStamp(punch));
      int before = CombatCore.sends();
      assertEquals(CombatCore.SENT, hit(mob, punch));
      assertEquals(before + 1, CombatCore.sends());
      assertEquals(Body.FARM, CombatCore.sendLevel());
      assertFalse("the stamp of a send is no correction", punch.lastTimeUseThisSkill == CombatCore.syncStamp(punch));
      me.vSkill.removeAllElements();
   }

   @Test
   public void the500MsFloorCoversEveryAttackPacketOfTheClient() {
      assertEquals(CombatCore.SENT, hit(mob, punch));
      assertEquals(1, net.sent.size());
      // the stock fire (Char.setAttack), the pet call or Trị thương 499 ms later: dropped at Service.sendPlayerAttack
      clock.t = T0 + 499L;
      nro.util.MyVector v = new nro.util.MyVector("vMob");
      v.addElement(mob);
      Service.gI().sendPlayerAttack(v, new nro.util.MyVector(""), 1);
      assertEquals(1, net.sent.size());
      assertEquals(1, CombatCore.floorDrops());
      clock.t = T0 + 500L;
      Char self = new Char();
      self.charID = 5;
      nro.util.MyVector c = new nro.util.MyVector("");
      c.addElement(self);
      Service.gI().sendPlayerAttack(new nro.util.MyVector(""), c, -1); // Trị thương on ourselves
      assertEquals(2, net.sent.size());
      // and a quick attack waits 500 ms from that packet, whoever sent it
      clock.t = T0 + 999L;
      assertFalse(CombatCore.floorOpen(clock.t));
      clock.t = T0 + 1000L;
      assertTrue(CombatCore.floorOpen(clock.t));
   }

   @Test
   public void anExpOfAnyTypeWithAnHpDropOfOurTargetIsOurHit() {
      // the -3 byte only picks the stat (0 power, 1 potential, 2 both): the official server sends 2 for our hits
      assertEquals(CombatCore.SENT, hit(mob, punch));
      clock.t = T0 + 150L;
      mob.hp = 900L; // MOB_HP drained this frame
      CombatCore.onExp(2, 48000L);
      CombatCore.watchTick(clock.t);
      assertEquals(1, CombatCore.ownExps());
      assertEquals(T0 + 150L, CombatCore.ownExpAt());
      assertEquals(48000L, CombatCore.ownExpAmount());
      assertEquals(T0 + 150L, CombatCore.anyExpAt());
      clock.t = T0 + 160L;
      CombatCore.onExp(2, 48000L); // no new drop: one exp per packet, the pet's
      CombatCore.watchTick(clock.t);
      assertEquals(1, CombatCore.ownExps());
   }

   @Test
   public void theDropAndTheExpComeInEitherOrderWithin100Ms() {
      assertEquals(CombatCore.SENT, hit(mob, punch));
      clock.t = T0 + 150L;
      mob.hp = 900L;
      CombatCore.watchTick(clock.t); // the drop first
      clock.t = T0 + 190L;
      CombatCore.onExp(0, 10L);
      assertEquals(1, CombatCore.ownExps());
      clock.t = T0 + 700L; // cd 600 + 30
      assertEquals(CombatCore.SENT, hit(mob, punch));
      clock.t = T0 + 900L;
      CombatCore.onExp(1, 20L); // the exp first
      CombatCore.watchTick(clock.t);
      assertEquals(1, CombatCore.ownExps());
      clock.t = T0 + 940L;
      mob.hp = 0L; // NPC_DIE (startDie): the kill
      CombatCore.watchTick(clock.t);
      assertEquals(2, CombatCore.ownExps());
      assertEquals(T0 + 940L, CombatCore.ownExpAt());
      assertEquals(20L, CombatCore.ownExpAmount());
   }

   @Test
   public void anExpWithoutADropOfOurTargetIsOtherExp() {
      Mob other = new Mob();
      other.hp = 500L;
      assertEquals(CombatCore.SENT, hit(mob, punch));
      clock.t = T0 + 150L;
      other.hp = 400L; // not our target
      CombatCore.onExp(2, 5000L); // the pet's, the egg's, a clan share
      CombatCore.watchTick(clock.t);
      clock.t = T0 + 260L;
      mob.hp = 900L; // our target, but 110 ms after that exp
      CombatCore.watchTick(clock.t);
      assertEquals(0, CombatCore.ownExps());
      assertEquals(-1L, CombatCore.ownExpAt());
      assertEquals(T0 + 150L, CombatCore.anyExpAt());
   }

   @Test
   public void theStockFireAndABossAreWatchedToo() {
      me.mobFocus = mob; // the stock fire attacks the focus
      try {
         nro.util.MyVector v = new nro.util.MyVector("");
         v.addElement(mob);
         Service.gI().sendPlayerAttack(v, new nro.util.MyVector(""), 1);
         clock.t = T0 + 200L;
         mob.hp = 800L;
         CombatCore.onExp(2, 7L);
         CombatCore.watchTick(clock.t);
         assertEquals(1, CombatCore.ownExps());
      } finally {
         me.mobFocus = null;
      }

      Char boss = new Char();
      boss.charID = -1000000433;
      boss.cHP = 500L;
      boss.cx = 110;
      boss.cy = 240;
      GameScr.vCharInMap.addElement(boss);
      clock.t = T0 + 1000L;
      assertEquals(CombatCore.SENT, CombatCore.hitChar(Body.AKB, boss, punch, clock.t));
      clock.t = T0 + 1200L;
      CombatCore.onExp(2, 9L);
      boss.cHP = 450L; // read from the char every frame
      CombatCore.watchTick(clock.t);
      assertEquals(2, CombatCore.ownExps());
      assertEquals(9L, CombatCore.ownExpAmount());
   }

   @Test
   public void aLiveMobLeftAt1HpGetsTheLastHit() {
      // a fresh mob: the first hit is capped to hp - 1 (server-combat.md section 4), the next one is the kill
      mob.hp = 1L;
      mob.maxHp = 2000L;
      mob.status = 7; // hurt
      assertTrue(CombatCore.alive(mob));
      assertEquals(CombatCore.SENT, hit(mob, punch));
      assertEquals(1, net.sent.size());
   }

   @Test
   public void e3CooldownPlus30AndThe500MsFloorFromTheLastPacket() {
      assertTrue(CombatCore.setVariant("kt-st-hf", true)); // E3 alone, without the gap pad of gp
      assertEquals(CombatCore.SENT, hit(mob, punch)); // cd 600
      clock.t = T0 + 629;
      assertEquals(CombatCore.WAIT, hit(mob, punch));
      clock.t = T0 + 630;
      assertEquals(CombatCore.SENT, hit(mob, punch));
      Skill fast = skill(1, 1, 300, 60, 40); // shorter than the floor
      me.myskill = fast;
      clock.t = T0 + 630 + 499;
      assertEquals(CombatCore.WAIT, hit(mob, fast)); // another skill, still 500 ms after the last packet of any
      clock.t = T0 + 630 + 500;
      assertEquals(CombatCore.SENT, hit(mob, fast));
      assertEquals(3, net.sent.size());
      // the pure gate, as Tàn sát used it
      assertTrue(CombatCore.due(T0, 0L, 300L, 0L, false, 0L));
      assertFalse(CombatCore.due(T0 + 329, T0, 300L, T0, true, 0L));
      assertFalse(CombatCore.due(T0 + 499, T0, 300L, T0, true, 0L));
      assertTrue(CombatCore.due(T0 + 500, T0, 300L, T0, true, 0L));
      assertFalse(CombatCore.due(T0 + 1029, T0, 1000L, T0, true, 0L));
      assertTrue(CombatCore.due(T0 + 1030, T0, 1000L, T0, true, 0L));
      assertFalse("the stock fire stamped later", CombatCore.due(T0 + 1100, T0 + 200, 1000L, T0, true, 0L));
   }

   @Test
   public void e3TheExpPaceWaitsForCooldownMinus100AfterTheExp() {
      assertTrue(CombatCore.setVariant("kt-st-hf", true)); // E3 alone, without the gap pad of gp
      punch.coolDown = 500;
      assertEquals(CombatCore.SENT, hit(mob, punch));
      CombatCore.landed(T0, T0 + 300); // its exp came 300 ms later
      clock.t = T0 + 530; // cooldown + 30 and the floor are over
      assertEquals(CombatCore.WAIT, hit(mob, punch));
      clock.t = T0 + 300 + 500 - 100;
      assertEquals(CombatCore.SENT, hit(mob, punch));
      // no exp for this one: the next is not paced
      clock.t += 530;
      assertEquals(CombatCore.SENT, hit(mob, punch));
   }

   @Test
   public void gpPacesThePacketAfterOneWithNoExpSeen() {
      punch.coolDown = 500;
      assertEquals(CombatCore.SENT, hit(mob, punch)); // no exp ever comes for it; no round trip known: pad 80
      clock.t = T0 + 530;
      assertEquals(CombatCore.WAIT, hit(mob, punch));
      clock.t = T0 + 579;
      assertEquals(CombatCore.WAIT, hit(mob, punch));
      clock.t = T0 + 580;
      assertEquals(CombatCore.SENT, hit(mob, punch));
   }

   @Test
   public void e3AServerCorrectionNeverBringsThePacketSooner() {
      assertTrue(CombatCore.setVariant("kt-st-hf", true)); // E3 alone, without the gap pad of gp
      assertEquals(CombatCore.SENT, hit(mob, punch)); // cd 600
      me.vSkill.removeAllElements();
      me.vSkill.addElement(punch);
      clock.t = T0 + 100;
      CombatCore.onCooldown(punch.skillId, 0); // -94 left 0 within 500 ms of the packet
      assertEquals(T0 + 100 - 600, punch.lastTimeUseThisSkill); // the stock stamp move
      assertEquals(T0 + 100, CombatCore.syncAt());
      assertEquals(0, CombatCore.syncLeft());
      clock.t = T0 + 600;
      assertEquals(CombatCore.WAIT, hit(mob, punch)); // still cd + 30 from our own packet
      clock.t = T0 + 630;
      assertEquals(CombatCore.SENT, hit(mob, punch));
      me.vSkill.removeAllElements();
   }

   @Test
   public void variantOnlyInABenchRunAndOnlyASafeName() {
      assertEquals("kt, st (bench N3), hf (bench S2) and gp (bench T6) by default, ks off (bench E2)", "kt-st-hf-gp", CombatCore.variant());
      assertTrue(CombatCore.has("kt") && CombatCore.has("st") && CombatCore.has("hf") && !CombatCore.has("ks"));
      assertFalse(CombatCore.setVariant("b", false));
      assertEquals(CombatCore.DEFAULT_VARIANT, CombatCore.variant());
      assertFalse(CombatCore.setVariant("a b", true));
      assertFalse(CombatCore.setVariant("x,y", true));
      assertFalse(CombatCore.setVariant("", true));
      assertFalse(CombatCore.setVariant("abcdefghijklmnopq", true));
      assertTrue(CombatCore.setVariant("near-2", true));
      assertEquals("near-2", CombatCore.variant());
      assertTrue(CombatCore.setVariant("base", true));
      assertFalse("base: the behaviour before", CombatCore.has("kt") || CombatCore.has("ks") || CombatCore.has("st"));
      assertTrue(CombatCore.setVariant("ks", true));
      assertTrue(CombatCore.has("ks"));
      assertFalse(CombatCore.has("k"));
      assertFalse(CombatCore.has("kt"));
      assertTrue(CombatCore.hasTag("kt-st", "st"));
      assertFalse(CombatCore.hasTag("kts", "kt"));
   }

   @Test
   public void theTraceGetsEachAttackPacketWithWhatTheClientKnewAtTheSend() {
      final List<String> lines = new ArrayList<String>();
      CombatTrace.enable(true, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
      try {
         punch.point = 3;
         punch.lastTimeUseThisSkill = T0 - 700; // cd 600: open for 100 ms
         GameScr.vMob.addElement(mob);
         assertEquals(CombatCore.SENT, hit(mob, punch));
         CombatTrace.onMobHp(mob.mobId, 900L, T0 + 120);
         CombatTrace.onExp(2, 50L, T0 + 120);
         clock.t = T0 + 1500;
         CombatCore.tick();
         assertEquals(3, lines.size()); // EXP, H, A
         assertEquals("A," + T0 + ",farm,kt-st-hf-gp,m,7,0,1000,50,20,0,0,3,-100,-1,0,1,0,120,120,50,-1,0,0,LANDED,120,0,0,0,0,0,0,20,0,120,240",
            lines.get(2));
      } finally {
         CombatTrace.enable(false, null);
         GameScr.vMob.removeAllElements();
      }
   }

   /** N1: Tàn sát without TDLT attacks with the stock fire; its 1 637 packets 54 left no A line. */
   @Test
   public void theTraceGetsTheStockFiresPacketAtTheFocusOnce() {
      final List<String> lines = new ArrayList<String>();
      CombatTrace.enable(true, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
      try {
         GameScr.vMob.addElement(mob);
         me.mobFocus = mob;
         punch.point = 3;
         assertTrue(CombatCore.attackPacket(1)); // Service.sendPlayerAttack of the stock cast (Char.setAttack)
         assertTrue("Trị thương (-1) and type 0 are no attack", CombatCore.attackPacket(0));
         CombatTrace.onMobHp(mob.mobId, 900L, T0 + 90);
         CombatTrace.onExp(2, 50L, T0 + 90);
         clock.t = T0 + 1500;
         CombatCore.tick();
         int a = 0;
         String line = null;
         for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith("A,")) {
               a++;
               line = lines.get(i);
            }
         }

         assertEquals(1, a);
         String owner = Body.owner().length() > 0 ? Body.owner() : "stock";
         assertTrue(line, line.startsWith("A," + T0 + "," + owner + ",kt-st-hf-gp,m,7,0,1000,50,20,0,0,3,"));
         assertTrue(line, line.indexOf(",LANDED,") > 0);
      } finally {
         CombatTrace.enable(false, null);
         GameScr.vMob.removeAllElements();
         me.mobFocus = null;
      }
   }

   @Test
   public void aBossHitLandsOnItsOwnExpAndTheHpDropReadFromTheChar() {
      final List<String> lines = new ArrayList<String>();
      CombatTrace.enable(true, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
      try {
         Char boss = new Char();
         boss.charID = -1000000433;
         boss.cHP = 500L;
         boss.cHPFull = 1000L;
         boss.cx = 110;
         boss.cy = 240;
         GameScr.vCharInMap.addElement(boss);
         assertEquals(CombatCore.SENT, CombatCore.hitChar(Body.AKB, boss, punch, clock.t));
         clock.t = T0 + 200;
         CombatTrace.onExp(2, 30L, clock.t); // drained at the top of the frame
         boss.cHP = 400L;
         CombatCore.tick(); // reads the boss's HP this frame
         clock.t = T0 + 1500;
         CombatCore.tick();
         assertEquals(3, lines.size()); // EXP, H, A
         String[] a = lines.get(2).split(",");
         assertEquals("akb", a[2]);
         assertEquals("c", a[4]);
         assertEquals("no id for a char", "-1", a[5]);
         assertEquals("200", a[18]);
         assertEquals("LANDED", a[24]);
      } finally {
         CombatTrace.enable(false, null);
      }
   }

   /** E1: event creatures give no exp; a char's death was never seen (diedMs -1) and no boss hit was LANDED. */
   @Test
   public void aCharWithoutExpLandsOnTheDropAfterOurPacketAndItsDeathIsOurLastHit() {
      final List<String> lines = new ArrayList<String>();
      CombatTrace.enable(true, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
      try {
         Char boss = new Char();
         boss.charID = -1000000500;
         boss.cHP = 1000L;
         boss.cHPFull = 1000L;
         GameScr.vCharInMap.addElement(boss);
         CombatTrace.chr(Body.EVENT, boss, punch, T0, -1L);
         CombatTrace.tick(T0 + 40L);
         boss.cHP = 700L; // ours: 120 ms after the send
         CombatTrace.tick(T0 + 120L);
         boss.cHP = 600L; // a second drop: someone else's, the packet has its drop
         CombatTrace.tick(T0 + 200L);
         CombatTrace.chr(Body.EVENT, boss, punch, T0 + 510L, T0);
         boss.cHP = 500L; // 600 ms after the first send, 90 after the second: the second's
         CombatTrace.tick(T0 + 600L);
         CombatTrace.chr(Body.EVENT, boss, punch, T0 + 1020L, T0 + 510L);
         boss.cHP = 0L; // the killing drop, ours
         CombatTrace.tick(T0 + 1130L);
         CombatTrace.tick(T0 + 3000L);
         List<String[]> a = new ArrayList<String[]>();
         for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith("A,")) a.add(lines.get(i).split(","));
         }

         assertEquals(3, a.size());
         assertEquals("evhunt", a.get(0)[2]);
         assertEquals("LANDED", a.get(0)[24]);
         assertEquals("120", a.get(0)[18]);
         assertEquals("0", a.get(0)[22]);
         assertEquals("LANDED", a.get(1)[24]);
         assertEquals("90", a.get(1)[18]);
         assertEquals("LANDED", a.get(2)[24]);
         assertEquals("died 110 ms after the last send", "110", a.get(2)[21]);
         assertEquals("our last hit", "1", a.get(2)[22]);
         assertEquals("the older packet saw the death, not as its hit", "0", a.get(1)[22]);
      } finally {
         CombatTrace.enable(false, null);
      }
   }

   /** A Zombie leaves the map as it blows up (5 % HP or less): a death; another player's drop before it: not ours. */
   @Test
   public void aCharThatLeavesAtLowHpDiedAndTheLastHitWasTheOthers() {
      final List<String> lines = new ArrayList<String>();
      CombatTrace.enable(true, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
      try {
         Char boss = new Char();
         boss.cHP = 100L;
         boss.cHPFull = 1000L;
         GameScr.vCharInMap.addElement(boss);
         CombatTrace.chr(Body.EVENT, boss, punch, T0, -1L);
         boss.cHP = 60L; // ours
         CombatTrace.tick(T0 + 100L);
         boss.cHP = 40L; // the others', 500 ms after the send
         CombatTrace.tick(T0 + 500L);
         GameScr.vCharInMap.removeElement(boss);
         CombatTrace.tick(T0 + 540L);
         CombatTrace.tick(T0 + 3000L);
         String[] a = null;
         for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).startsWith("A,")) a = lines.get(i).split(",");
         }

         assertEquals("LANDED", a[24]);
         assertEquals("540", a[21]);
         assertEquals("0", a[22]);
      } finally {
         CombatTrace.enable(false, null);
      }
   }

   @Test
   public void syncsCountsTheCorrectionsAppliedOnly() {
      me.vSkill.removeAllElements();
      me.vSkill.addElement(punch);
      CombatCore.onCooldown(punch.skillId, 200); // applied: less than the cooldown left
      CombatCore.onCooldown(punch.skillId, 600); // not less than the cooldown: no stamp move, not counted
      CombatCore.onCooldown(99, 0); // a skill we do not have
      assertEquals(1, CombatCore.syncs());
      me.vSkill.removeAllElements();
   }

   @Test
   public void e4OnlyInTheStockReachBox() {
      mob.x = me.cx + 41; // dx 60 - 20 = 40
      mob.xFirst = mob.x;
      assertEquals(CombatCore.FAR, hit(mob, punch));
      mob.x = me.cx + 40;
      mob.xFirst = mob.x;
      mob.y = me.cy + 41; // dy 40
      mob.yFirst = mob.y;
      assertEquals(CombatCore.FAR, hit(mob, punch));
      assertEquals(0, net.sent.size());
      mob.yFirst = me.cy; // it wandered off on our screen only: its spawn point is in reach
      assertEquals(CombatCore.SENT, hit(mob, punch));
      assertTrue(CombatCore.reach(24, 24, 30, 10)); // never below 24 px
      assertFalse(CombatCore.reach(25, 0, 30, 10));
   }

   @Test
   public void e5ASkillSwitchIsOneSelectAndNoAttackInTheSameStep() {
      Skill other = skill(2, 1, 600, 60, 40);
      assertEquals(CombatCore.SWITCH, hit(mob, other));
      assertEquals(0, net.sent.size());
      assertEquals("[select 2]", wire.calls.toString());
      assertEquals(CombatCore.SENT, hit(mob, other)); // the next step
      assertFalse("already selected: no 34", CombatCore.select(Body.FARM, other, clock.t));
      // a select that did not take (charging) is not sent again within a second
      Rec stuck = new Rec() {
         public void select(Skill s) {
            calls.add("select " + s.template.id);
         }
      };
      CombatCore.use(stuck);
      assertTrue(CombatCore.select(Body.FARM, punch, clock.t));
      assertFalse(CombatCore.select(Body.FARM, punch, clock.t + 999));
      assertTrue(CombatCore.select(Body.FARM, punch, clock.t + 1000));
      assertEquals(2, stuck.calls.size());
   }

   @Test
   public void e6UseAloneSkillsGoTheStockWayWithoutATarget() {
      Skill alone = skill(8, 3, 1000, 0, 0); // type 3: Thái Dương Hạ San, Khiên, Huýt sáo...
      Skill aimed = skill(4, 2, 1000, 60, 40);
      assertTrue(CombatCore.cast(Body.FARM, mob, alone));
      assertTrue(CombatCore.cast(Body.FARM, mob, aimed));
      assertEquals("[alone 8, on 4]", wire.calls.toString());
      assertEquals(0, net.sent.size()); // never a hand-made -45
   }

   @Test
   public void e7NothingWhileDeadLoadingCaptchaOrOutOfStamina() {
      me.cStamina = 0;
      assertEquals(CombatCore.STOP, hit(mob, punch));
      me.cStamina = 1000;
      Char.isLoadingMap = true;
      assertEquals(CombatCore.STOP, hit(mob, punch));
      Char.isLoadingMap = false;
      wire.captcha = true;
      assertEquals(CombatCore.STOP, hit(mob, punch));
      assertFalse(CombatCore.arm(Body.AK, mob, true, clock.t));
      wire.captcha = false;
      me.cHP = 0L;
      assertEquals(CombatCore.STOP, hit(mob, punch));
      me.cHP = 100L;
      assertEquals(0, net.sent.size());
      assertEquals("chết", CombatCore.stopReason(true, false, false, 1L));
      assertEquals("", CombatCore.stopReason(false, false, false, 1L));
   }

   @Test
   public void aHigherAttackOwnerKeepsTheLowerOnesOff() {
      Body.claim("t-event", Body.EVENT);
      try {
         assertEquals(CombatCore.BUSY, hit(mob, punch));
         assertFalse(CombatCore.arm(Body.AK, mob, true, clock.t));
         assertFalse(CombatCore.select(Body.PET, skill(3, 1, 500, 60, 40), clock.t));
         assertEquals(CombatCore.SENT, CombatCore.hitMob(Body.EVENT, mob, punch, clock.t));
      } finally {
         Body.release("t-event");
      }
   }

   @Test
   public void thePacedStockArmWaitsForTheFireToStopAndASecond() {
      assertTrue(CombatCore.arm(Body.AK, mob, true, clock.t));
      wire.auto = 0;
      assertFalse(CombatCore.arm(Body.AK, mob, true, clock.t + 999));
      wire.auto = 10;
      assertFalse(CombatCore.arm(Body.AK, mob, true, clock.t + 1000)); // still armed
      wire.auto = 0;
      assertTrue(CombatCore.arm(Body.AK, mob, true, clock.t + 1000));
      assertTrue("Tàn sát re-arms on a new mob at once", CombatCore.arm(Body.FARM, mob, false, clock.t + 1001));
      CombatCore.rearm();
      wire.auto = 0;
      assertTrue(CombatCore.arm(Body.AK, mob, true, clock.t + 1002));
   }

   /** MoveCore's pull-back window (2 x p90): kept with the trace off, unknown until RTT_MIN hits. */
   @Test
   public void theRoundTripP90OfOurHitsIsAlwaysKept() {
      assertEquals(-1L, CombatCore.rttP90());
      CombatCore.noteRtt(300L);
      CombatCore.noteRtt(400L);
      CombatCore.noteRtt(500L);
      assertEquals("fewer than RTT_MIN hits", -1L, CombatCore.rttP90());
      CombatCore.noteRtt(1900L);
      assertEquals(1900L, CombatCore.rttP90());
      for (int i = 0; i < CombatCore.RTT_N; i++) CombatCore.noteRtt(i < 14 ? 600L : 1000L);
      assertEquals("the last RTT_N only", 1000L, CombatCore.rttP90());
      CombatCore.reset();
      assertEquals(-1L, CombatCore.rttP90());
   }

   @Test
   public void skillDuocChonOnlyInTheSlotAfterAnAttack() {
      assertTrue(CombatCore.slot(false, 500L, 0L)); // nobody attacks
      assertTrue(CombatCore.slot(true, 600L, 300L)); // 300 ms of the cooldown left
      assertFalse(CombatCore.slot(true, 600L, 301L));
      assertFalse(CombatCore.slot(true, 500L, 250L));
   }

   private static int count(String s, String what) {
      Matcher m = Pattern.compile(Pattern.quote(what)).matcher(s);
      int n = 0;
      while (m.find()) n++;
      return n;
   }

   private static String read(File f) throws IOException {
      return new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8);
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

   @Test
   public void gapPadAfterAPacketWithNoExpSeen() {
      assertEquals("no previous packet", 0L, CombatCore.padAt(-1L, 500L, 120L));
      assertEquals("median round trip as the pad", 1000L + 500L + 120L, CombatCore.padAt(1000L, 500L, 120L));
      assertEquals("unknown or tiny round trip: the floor", 1000L + 500L + 80L, CombatCore.padAt(1000L, 500L, -1L));
      assertEquals("a slow line: the cap", 1000L + 500L + 250L, CombatCore.padAt(1000L, 500L, 900L));
   }

   @Test
   public void noSkillSelectWhileACastsPacketIsStillToGo() {
      assertTrue("the stock cast's packet is still to go", CombatCore.castPending(true, false, true));
      assertFalse("sent already", CombatCore.castPending(true, true, true));
      assertFalse("no cast on screen", CombatCore.castPending(false, false, true));
      assertFalse("no target: the cast sends nothing", CombatCore.castPending(true, false, false));
   }
}
