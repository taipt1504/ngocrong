package nro.hook.combat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * CombatTrace: how a resolved attack packet is classified and to which packet an exp goes, driven with explicit times
 * (the times the EventBus listeners would pass), no game.
 */
public class CombatTraceTest {
   private static final long T0 = 1000000L;
   private final List<String> lines = new ArrayList<String>();

   @Before
   public void setUp() {
      CombatTrace.enable(true, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
   }

   @After
   public void tearDown() {
      CombatTrace.enable(false, null);
   }

   /** One packet at mob with 1000 of 2000 HP, skill template 3 (skill id 30). */
   private static void send(long t, int mob) {
      CombatTrace.sent(t, "farm", "base", 'm', mob, 9, 1000L, 2000L, 20, 0, 3, 7, 30, -40L, 600L, 1, 5, 2, true);
   }

   /** The A lines, as field arrays (H is the header). */
   private List<String[]> attacks() {
      List<String[]> a = new ArrayList<String[]>();
      for (String l : lines) {
         if (l.startsWith("A,")) a.add(l.split(","));
      }

      return a;
   }

   private static final int HP_MS = 18;
   private static final int EXP_MS = 19;
   private static final int EXP = 20;
   private static final int DIED_MS = 21;
   private static final int KILL_EXP = 22;
   private static final int CDSYNC = 23;
   private static final int CLASS = 24;
   private static final int RTT = 25;

   @Test
   public void classifyByTheDeathTimeAgainstTheRtt() {
      long rtt = 200L;
      assertEquals(CombatTrace.LANDED, CombatTrace.classify(true, T0, T0 + 150, true, T0 + 150, rtt));
      assertEquals("own exp, no HP drop of the target", CombatTrace.NO_EXP_OTHER,
         CombatTrace.classify(true, T0, T0 + 150, false, -1L, rtt));
      assertEquals(CombatTrace.DEAD_BEFORE, CombatTrace.classify(false, T0, -1L, false, -1L, rtt));
      assertEquals("died < rtt/2 after the send: dead on the server before we sent", CombatTrace.DEAD_BEFORE,
         CombatTrace.classify(true, T0, -1L, false, T0 + 99, rtt));
      assertEquals(CombatTrace.STOLEN, CombatTrace.classify(true, T0, -1L, false, T0 + 100, rtt));
      assertEquals(CombatTrace.STOLEN, CombatTrace.classify(true, T0, -1L, false, T0 + 300, rtt));
      assertEquals("a death well after our packet was handled", CombatTrace.NO_EXP_OTHER,
         CombatTrace.classify(true, T0, -1L, false, T0 + 301, rtt));
      assertEquals(CombatTrace.NO_EXP_OTHER, CombatTrace.classify(true, T0, -1L, false, -1L, rtt));
   }

   private static final int BY = 28;
   private static final int PET_ATK = 29;
   private static final int OTH_ATK = 30;

   @Test
   public void whoCodes() {
      assertEquals("our pet", 1, CombatTrace.who(-77, 77));
      assertEquals("another player", 2, CombatTrace.who(55, 77));
      assertEquals("another player's pet", 3, CombatTrace.who(-55, 77));
   }

   @Test
   public void stolenByOurPetIsNamed() {
      CombatTrace.shownHit(1, 4, T0 - 300); // our pet hit it before our send: counted on the packet
      send(T0, 4);
      CombatTrace.shownHit(2, 4, T0 + 50);
      CombatTrace.shownHit(1, 4, T0 + 120); // the pet's hit that killed it
      CombatTrace.onMobDie(4, T0 + 150, 94, 3);
      CombatTrace.shownHit(2, 4, T0 + 400); // after the death: not counted
      CombatTrace.tick(T0 + 1500);
      String[] a = attacks().get(0);
      assertEquals(CombatTrace.STOLEN, a[CLASS]);
      assertEquals("1", a[BY]);
      assertEquals("2", a[PET_ATK]);
      assertEquals("1", a[OTH_ATK]);
   }

   @Test
   public void noShownHitBeforeTheDeathIsNobody() {
      CombatTrace.shownHit(2, 4, T0 - 2000); // too long before
      send(T0, 4);
      CombatTrace.onMobDie(4, T0 + 150, 94, 3);
      CombatTrace.tick(T0 + 1500);
      String[] a = attacks().get(0);
      assertEquals("0", a[BY]);
      assertEquals("0", a[OTH_ATK]);
   }

   @Test
   public void landedKillLine() {
      send(T0, 4);
      CombatTrace.onMobHp(4, 0L, T0 + 180);
      CombatTrace.onExp(2, 500L, T0 + 180); // type 2 (power and potential): what the official server sends for ours
      CombatTrace.onExp(2, 70L, T0 + 190); // no drop beside it, our packet has its exp: the pet's
      CombatTrace.onMobDie(4, T0 + 200, 94, 3);
      CombatTrace.tick(T0 + 1499);
      assertEquals("not before the window closes", 0, attacks().size());
      assertEquals("EXP," + (T0 + 180) + ",2,500", lines.get(0));
      assertEquals("EXP," + (T0 + 190) + ",2,70", lines.get(1));
      CombatTrace.tick(T0 + 1500);
      assertEquals(lines.get(2), "H,sent,owner,variant,kind,mob,tpl,hp,hpPct,dx,dy,skill,lvl,cdLeft,since,comp,aliveMobs,"
         + "players,hpMs,expMs,exp,diedMs,killExp,cdsync,class,rtt,otherExp,capped,by,petAtk,othAtk,sup,sdx,sdy,pdx,pdy");
      String[] a = attacks().get(0);
      assertEquals("A," + T0 + ",farm,base,m,4,9,1000,50,20,0,3,7,-40,600,1,5,2,180,180,500,200,1,0,LANDED,180,70,0,0,0,0,0,0,0,0,0",
         lines.get(3));
      assertEquals("1", a[KILL_EXP]);
   }

   @Test
   public void stolenWhileInFlight() {
      send(T0, 4);
      CombatTrace.onMobHp(4, 0L, T0 + 120); // someone's last hit
      CombatTrace.onMobDie(4, T0 + 130, 94, 3);
      CombatTrace.onExp(2, 300L, T0 + 400); // no packet of ours is waiting for it: its mob died 270 ms before
      CombatTrace.tick(T0 + 2000);
      String[] a = attacks().get(0);
      assertEquals("STOLEN", a[CLASS]); // 130 within rtt/2 (100) .. rtt + 100 (300), default rtt 200
      assertEquals("-1", a[EXP_MS]);
      assertEquals("120", a[HP_MS]);
      assertEquals("130", a[DIED_MS]);
      assertEquals("200", a[RTT]);
   }

   @Test
   public void deadBeforeWhenTheDeathWasAlreadyOnItsWay() {
      send(T0, 4);
      CombatTrace.onMobDie(4, T0 + 40, 94, 3);
      CombatTrace.tick(T0 + 1500);
      assertEquals("DEAD_BEFORE", attacks().get(0)[CLASS]);
   }

   @Test
   public void noExpAndACooldownCorrection() {
      send(T0, 4);
      CombatTrace.onSync(30, T0 + 150);
      CombatTrace.onSync(99, T0 + 160); // another skill
      CombatTrace.tick(T0 + 1500);
      String[] a = attacks().get(0);
      assertEquals("NO_EXP_OTHER", a[CLASS]);
      assertEquals("1", a[CDSYNC]);
      assertEquals("0", a[EXP]);
   }

   @Test
   public void expGoesToTheOldestPendingPacketUnlessAnotherMobLostHpInThatFrame() {
      send(T0, 4);
      send(T0 + 500, 5);
      CombatTrace.onMobHp(4, 900L, T0 + 520);
      CombatTrace.onExp(2, 100L, T0 + 520); // FIFO: the packet at 4 (520 ms), not 5 (20 ms)
      CombatTrace.onMobHp(5, 900L, T0 + 700);
      CombatTrace.onExp(2, 200L, T0 + 700); // 5 lost HP in this frame
      CombatTrace.tick(T0 + 3000);
      List<String[]> a = attacks();
      assertEquals(2, a.size());
      assertEquals("4", a.get(0)[5]);
      assertEquals("520", a.get(0)[EXP_MS]);
      assertEquals("LANDED", a.get(0)[CLASS]);
      assertEquals("5", a.get(1)[5]);
      assertEquals("200", a.get(1)[EXP_MS]);
      assertEquals("200", a.get(1)[EXP]);
      assertEquals("the median of 520 and 200 as the rtt", "520", a.get(1)[RTT]);
   }

   @Test
   public void anEarlierDropBySomeoneElseDoesNotHideOurs() {
      send(T0, 4);
      CombatTrace.onMobHp(4, 900L, T0 + 50); // someone else's hit
      CombatTrace.onMobHp(4, 700L, T0 + 300); // ours, with its exp
      CombatTrace.onExp(2, 100L, T0 + 300);
      CombatTrace.tick(T0 + 1500);
      String[] a = attacks().get(0);
      assertEquals("LANDED", a[CLASS]);
      assertEquals("50", a[HP_MS]);
   }

   @Test
   public void expBeforeTheHpDropLandsWithin100Ms() {
      send(T0, 4);
      CombatTrace.onExp(1, 100L, T0 + 200); // any type
      CombatTrace.onMobHp(4, 700L, T0 + 260); // a frame or two later
      CombatTrace.tick(T0 + 1500);
      String[] a = attacks().get(0);
      assertEquals("LANDED", a[CLASS]);
      assertEquals("100", a[EXP]);
      assertEquals("200", a[RTT]);
   }

   @Test
   public void theKillingHitLandsOnTheDeathAlone() {
      send(T0, 4);
      CombatTrace.onExp(2, 300L, T0 + 150);
      CombatTrace.onMobDie(4, T0 + 150, 94, 3); // -12, no -9 for the last hit
      CombatTrace.tick(T0 + 1500);
      String[] a = attacks().get(0);
      assertEquals("LANDED", a[CLASS]);
      assertEquals("1", a[KILL_EXP]);
   }

   @Test
   public void expWithoutAnHpDropOfTheTargetIsOtherExp() {
      send(T0, 4);
      CombatTrace.onExp(2, 100L, T0 + 200); // given to the packet for now
      CombatTrace.onExp(2, 40L, T0 + 300); // the packet has one: the newest packet's otherExp
      CombatTrace.onMobHp(4, 700L, T0 + 320); // 120 ms after the first: too late to be its hit
      CombatTrace.tick(T0 + 1500);
      String[] a = attacks().get(0);
      assertEquals("NO_EXP_OTHER", a[CLASS]);
      assertEquals("0", a[EXP]);
      assertEquals("-1", a[EXP_MS]);
      assertEquals("140", a[26]);
   }

   @Test
   public void atThePowerLimitTheHpDropAloneLands() {
      long t = T0;
      long hp = 900L; // below the 1000 HP each send records
      for (int i = 0; i < CombatTrace.CAPPED_STREAK; i++, t += 2000L) { // drops, never an own exp
         send(t, 4);
         CombatTrace.onMobHp(4, hp -= 10L, t + 150);
         CombatTrace.tick(t + 1500);
      }

      assertEquals("an idle stretch is not enough: ten packets but not yet 60 s", "0", attacks().get(9)[27]);
      t = T0 + CombatTrace.CAPPED_MS + 1;
      send(t, 4);
      CombatTrace.onMobHp(4, hp - 10L, t + 150);
      CombatTrace.tick(t + 1500);
      String[] a = attacks().get(10);
      assertEquals("LANDED", a[CLASS]);
      assertEquals("1", a[27]);
      assertEquals("NO_EXP_OTHER", attacks().get(0)[CLASS]);
   }

   @Test
   public void idleTimeAloneIsNotThePowerLimit() {
      send(T0, 4);
      CombatTrace.tick(T0 + 1500);
      long t = T0 + CombatTrace.CAPPED_MS + 1;
      send(t, 4);
      CombatTrace.onMobHp(4, 900L, t + 150); // someone else's hit after a long respawn wait
      CombatTrace.tick(t + 1500);
      assertEquals("0", attacks().get(1)[27]);
      assertEquals("NO_EXP_OTHER", attacks().get(1)[CLASS]);
   }

   @Test
   public void aFullRingPrintsItsOldestEarly() {
      for (int i = 0; i < CombatTrace.RING + 1; i++) {
         send(T0 + i * 10L, 4);
      }

      assertEquals(1, attacks().size());
      assertEquals(String.valueOf(T0), attacks().get(0)[1]);
   }

   @Test
   public void respawnLineOnlyInTheZoneItDiedIn() {
      CombatTrace.onMobDie(4, T0, 94, 3);
      CombatTrace.onMobLive(4, 9, 300, 240, 2000L, T0 + 5000, 94, 3);
      CombatTrace.onMobDie(5, T0, 94, 3);
      CombatTrace.onMobLive(5, 9, 400, 240, 2000L, T0 + 5000, 94, 4); // another zone's mob 5
      assertEquals(1, lines.size());
      assertEquals("RESPAWN," + (T0 + 5000) + ",94,3,4,9,300,240,5000,0", lines.get(0));
      CombatTrace.onMobDie(4, T0 + 6000, 94, 3);
      CombatTrace.onMobLive(4, 9, 300, 240, 2000L, T0 + 11430, 94, 3);
      assertEquals("RESPAWN," + (T0 + 11430) + ",94,3,4,9,300,240,5430,430", lines.get(1));
   }

   @Test
   public void offPrintsNothing() {
      CombatTrace.enable(false, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
      send(T0, 4);
      CombatTrace.onExp(2, 1L, T0 + 100);
      CombatTrace.onMobDie(4, T0 + 100, 94, 3);
      CombatTrace.tick(T0 + 5000);
      CombatTrace.mark("VARIANT", T0, "b");
      assertTrue(lines.isEmpty());
   }
}
