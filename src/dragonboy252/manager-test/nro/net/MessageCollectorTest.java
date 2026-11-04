package nro.net;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import javax.microedition.io.SocketConnection;

import org.junit.Test;

/**
 * A collector thread of a closed connection must never read the stream of the next one (client 2.5.2 stops it by
 * a connection serial): two threads reading one stream split its frames, the stream turns to garbage while bytes
 * keep coming (run S1, bench-2026-11-02.md), and the old thread's exit reports a drop of the new session.
 */
public class MessageCollectorTest {
   /** Records what it handles; the first message parks the collector until released (a slow handler). */
   static final class Handler implements IMessageHandler {
      final Vector got = new Vector();
      final CountDownLatch parked = new CountDownLatch(1);
      final CountDownLatch release = new CountDownLatch(1);
      volatile int disconnects;
      volatile boolean park;

      public void onMessage(Message msg) {
         try {
            got.addElement(Thread.currentThread().getName() + ":" + msg.command + ":" + msg.reader().readInt());
         } catch (IOException e) {
            got.addElement(Thread.currentThread().getName() + ":" + msg.command + ":?");
         }

         if (park) {
            park = false;
            parked.countDown();
            try {
               release.await(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
            }
         }
      }

      public void onDisconnected(boolean isMain1) {
         disconnects++;
      }

      public void onConnectionFail(boolean isMain1) {
         disconnects++;
      }

      public void onConnectOK(boolean isMain1) {
      }
   }

   /** Plain frames (no key yet): cmd, 2-byte size, an int payload. */
   public static byte[] frames(int cmd, int from, int n) throws IOException {
      ByteArrayOutputStream b = new ByteArrayOutputStream();
      DataOutputStream d = new DataOutputStream(b);
      for (int i = 0; i < n; i++) {
         d.writeByte(cmd);
         d.writeShort(4);
         d.writeInt(from + i);
      }

      return b.toByteArray();
   }

   /** An mSocket without a network: isConnected only needs sc and sc.sc to be set. */
   public static mSocket socket() throws Exception {
      Field f = Class.forName("sun.misc.Unsafe").getDeclaredField("theUnsafe");
      f.setAccessible(true);
      Object unsafe = f.get(null);
      Method alloc = unsafe.getClass().getMethod("allocateInstance", Class.class);
      mSocket s = (mSocket)alloc.invoke(unsafe, mSocket.class);
      s.sc = (SocketConnection)Proxy.newProxyInstance(SocketConnection.class.getClassLoader(),
         new Class[] {SocketConnection.class}, new InvocationHandler() {
            public Object invoke(Object proxy, Method m, Object[] args) {
               return null;
            }
         });
      return s;
   }

   @Test
   public void anOldCollectorLeavesTheNewStreamAlone() throws Exception {
      Session_ME session = new Session_ME();
      session.isMainSession = false;
      Handler h = new Handler();
      session.messageHandler = h;
      session.sc = socket();
      session.connected = true;
      session.dis = new DataInputStream(new ByteArrayInputStream(frames(50, 0, 1)));
      h.park = true;
      Thread a = new Thread(new MessageCollector(session), "A");
      a.start();
      assertTrue(h.parked.await(5, TimeUnit.SECONDS));

      // closed and connected again while A was still in its handler
      byte[] next = frames(51, 100, 3);
      ByteArrayInputStream nextIn = new ByteArrayInputStream(next);
      session.dis = new DataInputStream(nextIn);
      h.release.countDown();
      a.join(5000);

      assertFalse("A ended", a.isAlive());
      assertEquals("A read no byte of the new stream", next.length, nextIn.available());
      assertEquals("A reported no drop of the new session", 0, h.disconnects);
      assertEquals("A:50:0", h.got.elementAt(0));
      assertEquals(1, h.got.size());

      Thread b = new Thread(new MessageCollector(session), "B");
      b.start();
      b.join(5000);
      assertEquals("B got the new stream whole, in order", 4, h.got.size());
      assertEquals("B:51:100", h.got.elementAt(1));
      assertEquals("B:51:101", h.got.elementAt(2));
      assertEquals("B:51:102", h.got.elementAt(3));
      assertEquals("the end of B's own stream is a drop", 1, h.disconnects);
   }
   /** A server's writer (leaked server MessageSendCollect, same as the 2.5.2 reader): XOR with the key, -128 on 3-byte lengths. */
   static final class Keyed {
      final byte[] key;
      int w;
      final ByteArrayOutputStream out = new ByteArrayOutputStream();

      Keyed(byte[] key) {
         this.key = key;
      }

      byte k(int b) {
         byte r = (byte)(key[w++] & 0xFF ^ b & 0xFF);
         w %= key.length;
         return r;
      }

      /** cmd, a 3-byte length (or 2 when !longLength), an int then filler up to size bytes. */
      Keyed frame(int cmd, boolean longLength, int declared, int size, int value) {
         out.write(k(cmd));
         if (longLength) {
            out.write(k(declared) - 128);
            out.write(k(declared >> 8) - 128);
            out.write(k(declared >> 16) - 128);
         } else {
            out.write(k(declared >> 8));
            out.write(k(declared));
         }

         for (int i = 0; i < size; i++) {
            out.write(k(i < 4 ? value >> 8 * (3 - i) : i));
         }

         return this;
      }
   }

   static Session_ME keyedSession(Handler h, byte[] key, byte[] stream) throws Exception {
      Session_ME session = new Session_ME();
      session.isMainSession = false;
      session.messageHandler = h;
      session.sc = socket();
      session.connected = true;
      session.key = key;
      session.getKeyComplete = true;
      session.timeConnected = System.currentTimeMillis() - 10000L;
      session.dis = new DataInputStream(new ByteArrayInputStream(stream));
      return session;
   }

   static byte[] key() {
      byte[] key = new byte[122];
      for (int i = 0; i < key.length; i++) {
         key[i] = (byte)(i * 37 + 11);
      }

      return key;
   }

   @Test
   public void aStockLongLengthFrameStaysInStep() throws Exception {
      byte[] key = key();
      Keyed s = new Keyed(key).frame(-66, true, 70000, 70000, 7).frame(-7, false, 8, 8, 8).frame(-87, true, 9, 9, 9);
      Handler h = new Handler();
      Session_ME session = keyedSession(h, key, s.out.toByteArray());
      Thread t = new Thread(new MessageCollector(session), "C");
      t.start();
      t.join(5000);
      assertEquals(3, h.got.size());
      assertEquals("C:-66:7", h.got.elementAt(0));
      assertEquals("C:-7:8", h.got.elementAt(1));
      assertEquals("C:-87:9", h.got.elementAt(2));
   }

   /** Run T3: a 3-byte length of 4 332 281 after the stream went off frame; the collector waited 13 min for it. */
   @Test
   public void anImplausibleLongLengthDropsTheConnection() throws Exception {
      byte[] key = key();
      Keyed s = new Keyed(key).frame(-7, false, 8, 8, 1).frame(-66, true, 4332281, 64, 2).frame(-7, false, 8, 8, 3);
      Handler h = new Handler();
      Session_ME session = keyedSession(h, key, s.out.toByteArray());
      Thread t = new Thread(new MessageCollector(session), "D");
      t.start();
      t.join(5000);
      assertFalse(t.isAlive());
      assertEquals("nothing after the bad header is handled", 1, h.got.size());
      assertEquals("D:-7:1", h.got.elementAt(0));
      assertEquals("reported as a drop", 1, h.disconnects);
   }

   @Test
   public void theLargestPlausibleLongLengthIsRead() throws Exception {
      byte[] key = key();
      int n = MessageCollector.MAX_LONG_FRAME;
      Keyed s = new Keyed(key).frame(-74, true, n, n, 5);
      Handler h = new Handler();
      Session_ME session = keyedSession(h, key, s.out.toByteArray());
      Thread t = new Thread(new MessageCollector(session), "E");
      t.start();
      t.join(10000);
      assertEquals(1, h.got.size());
      assertEquals("E:-74:5", h.got.elementAt(0));
   }
}
