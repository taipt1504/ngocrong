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
      assertEquals(CombatTrace.LANDED, CombatTrace.classify(true, T0, T0 + 150, T0 + 150, rtt));
      assertEquals(CombatTrace.DEAD_BEFORE, CombatTrace.classify(false, T0, -1L, -1L, rtt));
      assertEquals("died < rtt/2 after the send: dead on the server before we sent", CombatTrace.DEAD_BEFORE,
         CombatTrace.classify(true, T0, -1L, T0 + 99, rtt));
      assertEquals(CombatTrace.STOLEN, CombatTrace.classify(true, T0, -1L, T0 + 100, rtt));
      assertEquals(CombatTrace.STOLEN, CombatTrace.classify(true, T0, -1L, T0 + 300, rtt));
      assertEquals("a death well after our packet was handled", CombatTrace.NO_EXP_OTHER,
         CombatTrace.classify(true, T0, -1L, T0 + 301, rtt));
      assertEquals(CombatTrace.NO_EXP_OTHER, CombatTrace.classify(true, T0, -1L, -1L, rtt));
   }

   @Test
   public void landedKillLine() {
      send(T0, 4);
      CombatTrace.onMobHp(4, 0L, T0 + 180);
      CombatTrace.onExp(500L, T0 + 180);
      CombatTrace.onExp(500L, T0 + 190); // potential after power: the same hit
      CombatTrace.onMobDie(4, T0 + 200, 94, 3);
      CombatTrace.tick(T0 + 1499);
      assertEquals("not before the window closes", 0, attacks().size());
      CombatTrace.tick(T0 + 1500);
      assertEquals(lines.get(0), "H,sent,owner,variant,kind,mob,tpl,hp,hpPct,dx,dy,skill,lvl,cdLeft,since,comp,aliveMobs,"
         + "players,hpMs,expMs,exp,diedMs,killExp,cdsync,class,rtt");
      String[] a = attacks().get(0);
      assertEquals("A," + T0 + ",farm,base,m,4,9,1000,50,20,0,3,7,-40,600,1,5,2,180,180,1000,200,1,0,LANDED,180",
         lines.get(1));
      assertEquals("1", a[KILL_EXP]);
   }

   @Test
   public void stolenWhileInFlight() {
      send(T0, 4);
      CombatTrace.onMobHp(4, 0L, T0 + 120); // someone's last hit
      CombatTrace.onMobDie(4, T0 + 130, 94, 3);
      CombatTrace.onExp(300L, T0 + 400); // no packet of ours is waiting for it: its mob died 270 ms before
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
      CombatTrace.onExp(100L, T0 + 520); // FIFO: the packet at 4 (520 ms), not 5 (20 ms)
      CombatTrace.onMobHp(5, 900L, T0 + 700);
      CombatTrace.onExp(200L, T0 + 700); // 5 lost HP in this frame
      CombatTrace.tick(T0 + 3000);
      List<String[]> a = attacks();
      assertEquals(2, a.size());
      assertEquals("4", a.get(0)[5]);
      assertEquals("520", a.get(0)[EXP_MS]);
      assertEquals("5", a.get(1)[5]);
      assertEquals("200", a.get(1)[EXP_MS]);
      assertEquals("200", a.get(1)[EXP]);
      assertEquals("the median of 520 and 200 as the rtt", "520", a.get(1)[RTT]);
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
      assertEquals("RESPAWN," + (T0 + 5000) + ",94,3,4,9,300,240,5000", lines.get(0));
   }

   @Test
   public void offPrintsNothing() {
      CombatTrace.enable(false, new CombatTrace.Sink() {
         public void line(String s) {
            lines.add(s);
         }
      });
      send(T0, 4);
      CombatTrace.onExp(1L, T0 + 100);
      CombatTrace.onMobDie(4, T0 + 100, 94, 3);
      CombatTrace.tick(T0 + 5000);
      CombatTrace.mark("VARIANT", T0, "b");
      assertTrue(lines.isEmpty());
   }
}
