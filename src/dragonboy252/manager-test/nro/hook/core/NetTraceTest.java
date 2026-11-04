package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Vector;

import org.junit.After;
import org.junit.Test;

/** The received stream's trace (-Dnro.nettrace=true): which frame put the stream off (run S1, bench-2026-11-02.md). */
public class NetTraceTest {
   private final Object conn = new Object();

   @After
   public void off() {
      NetTrace.reset(NetTrace.ON);
   }

   private void frame(int cmd, int size, int start, int end, int left) {
      NetTrace.header(conn, cmd, size, start, 1000L);
      NetTrace.body(end);
      NetTrace.handled(left);
   }

   @Test
   public void countsHandlerExceptionsPerCommandEvenOff() {
      NetTrace.reset(false);
      NetTrace.failed(-17, new java.io.EOFException());
      NetTrace.failed(-17, new java.io.EOFException());
      NetTrace.failed(63, new NegativeArraySizeException());
      assertEquals("-17:2 63:1", NetTrace.errors());
      frame(1, 4, 0, 4, 0);
      assertEquals("off: nothing kept", 0, NetTrace.dump("x", 1000L, true).size() - 1);
   }

   @Test
   public void keepsTheLastFramesWithoutPayload() {
      NetTrace.reset(true);
      for (int i = 0; i < NetTrace.RING + 5; i++) {
         frame(i % 100, 10, (i * 13) % 50, ((i + 1) * 13) % 50, 2);
      }

      Vector d = NetTrace.dump("test", 1000L, true);
      assertEquals(1 + NetTrace.RING, d.size());
      assertTrue(((String)d.elementAt(1)).indexOf(" cmd=5 size=10 used=8 r=15>28") > 0);
      assertTrue(((String)d.elementAt(NetTrace.RING)).indexOf(" cmd=68 ") > 0);
      assertEquals(0, NetTrace.drifts());
   }

   @Test
   public void aFrameThatDoesNotStartWhereTheLastEndedIsADrift() {
      NetTrace.reset(true);
      frame(1, 4, 0, 7, 0);
      frame(2, 4, 7, 14, 0);
      assertEquals(0, NetTrace.drifts());
      frame(3, 4, 20, 27, 0);
      assertEquals("a second reader took bytes 14..19", 1, NetTrace.drifts());
      NetTrace.header(new Object(), 4, 4, 0, 1000L);
      assertEquals("a new connection starts over", 1, NetTrace.drifts());
   }

   @Test
   public void dumpsAtMostOncePerGapUnlessLinkCloses() {
      NetTrace.reset(true);
      frame(1, 4, 0, 4, 0);
      assertFalse(NetTrace.dump("a", 1000L, false).isEmpty());
      assertTrue("within the gap", NetTrace.dump("b", 1000L + NetTrace.GAP_MS - 1, false).isEmpty());
      assertFalse("Link closing", NetTrace.dump("c", 1000L + 1, true).isEmpty());
      assertFalse(NetTrace.dump("d", 1001L + NetTrace.GAP_MS, false).isEmpty());
   }

   @Test
   public void anExceptionJustBeforeDoesNotHideABigFrame() {
      NetTrace.reset(true);
      frame(1, 4, 0, 4, 0);
      java.io.PrintStream was = System.out;
      java.io.ByteArrayOutputStream b = new java.io.ByteArrayOutputStream();
      System.setOut(new java.io.PrintStream(b, true));
      try {
         NetTrace.failed(1, new ArrayIndexOutOfBoundsException()); // dumps, starts the exception gap
         NetTrace.header(conn, -66, 9000000, 4, System.currentTimeMillis() + 1000L);
      } finally {
         System.setOut(was);
      }

      String out = b.toString();
      assertTrue(out, out.indexOf("dump handler exception") >= 0);
      assertTrue(out, out.indexOf("dump declared size 9000000 of cmd -66") >= 0);
   }

   @Test
   public void theCollectorFeedsTheRing() throws Exception {
      NetTrace.reset(true);
      final nro.net.Session_ME session = new nro.net.Session_ME();
      session.isMainSession = false;
      session.sc = nro.net.MessageCollectorTest.socket();
      session.connected = true;
      session.dis = new java.io.DataInputStream(new java.io.ByteArrayInputStream(nro.net.MessageCollectorTest.frames(7, 0, 2)));
      session.messageHandler = new nro.net.IMessageHandler() {
         public void onMessage(nro.net.Message msg) {
            if (msg.reader() != null) {
               try {
                  msg.reader().readShort(); // reads 2 of the 4 bytes, then throws
               } catch (java.io.IOException e) {
               }

               throw new IllegalStateException();
            }
         }

         public void onDisconnected(boolean isMain1) {
         }

         public void onConnectionFail(boolean isMain1) {
         }

         public void onConnectOK(boolean isMain1) {
         }
      };
      Thread t = new Thread(new nro.net.MessageCollector(session));
      t.start();
      t.join(5000);
      Vector d = NetTrace.dump("t", 1000L, true);
      assertEquals(3, d.size());
      assertTrue((String)d.elementAt(1), ((String)d.elementAt(1)).endsWith(" cmd=7 size=4 raw=4 used=-1 r=0>0 ex=java.lang.IllegalStateException"));
      assertEquals("7:2", NetTrace.errors());
   }

   @Test
   public void recordsTheExceptionClassOnItsFrame() {
      NetTrace.reset(true);
      NetTrace.header(conn, -17, 9, 0, 1000L);
      NetTrace.body(9);
      NetTrace.failed(-17, new java.io.UTFDataFormatException("malformed input around byte 1"));
      NetTrace.handled(3);
      Vector d = NetTrace.dump("t", 1000L, true);
      String last = (String)d.elementAt(d.size() - 1);
      assertTrue(last, last.endsWith(" cmd=-17 size=9 used=6 r=0>9 ex=java.io.UTFDataFormatException"));
      assertTrue("no exception message (it may quote the payload)", last.indexOf("malformed") < 0);
   }
}
