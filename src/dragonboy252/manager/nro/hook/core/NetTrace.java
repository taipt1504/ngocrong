package nro.hook.core;

import java.util.Vector;

/**
 * Research telemetry of the received stream (-Dnro.nettrace=true, off by default; off, every call returns at once
 * and nothing is kept but the exception counts): run S1 of bench-2026-11-02.md stayed connected while what came in parsed as garbage, and its log could not
 * say which frame put the stream off. A ring of the last RING frames (MessageCollector, the collector thread), each
 * with: wall time, the connection (identity of its stream), the reading thread, the command, the declared size, its
 * length bytes before the key, the
 * bytes the handler read, the XOR key index at the frame's first and after its last byte, and the class of an
 * exception the handler threw. Never a byte of the payload (it may hold names).
 *
 * Dumped as "[nettrace] <now> dump <reason>" and one "[nettrace] ..." line per frame, oldest first, on the first of:
 * a handler exception (Controller.onMessage and Controller2.readMessage catch them, frames stay length-delimited, so
 * an exception alone never moves the next frame); a key index drift (a frame of a connection that does not start at
 * the index where its previous frame ended: a second reader took bytes); a declared size over BIG (dumped at the
 * header, before the payload is waited for: a garbage size of a 3-byte-length command waits for megabytes); at most
 * one per GAP_MS for exceptions and, apart, one per GAP_MS for drifts and big sizes. Link dumps before it closes a
 * session, whatever the gap.
 *
 * Handler exceptions are counted per command on or off (bench.net.err "cmd:count ..."), drifts with the trace on
 * (bench.net.drift).
 */
public final class NetTrace {
   public static final boolean ON = "true".equals(System.getProperty("nro.nettrace"));
   static final int RING = 64;
   static final int BIG = 1048576;
   static final long GAP_MS = 60000L;

   private static boolean on = ON;
   private static final long[] time = new long[RING];
   private static final int[] conn = new int[RING];
   private static final long[] thread = new long[RING];
   private static final int[] cmd = new int[RING];
   private static final int[] size = new int[RING];
   private static final int[] raw = new int[RING];
   private static final int[] used = new int[RING];
   private static final int[] r0 = new int[RING];
   private static final int[] r1 = new int[RING];
   private static final String[] ex = new String[RING];
   /** Frames recorded so far; the newest is at (count - 1) % RING. */
   private static int count;
   private static int lastConn;
   private static int lastEnd = -1;
   private static long dumpedAt = -GAP_MS;
   private static long anomalyAt = -GAP_MS;
   private static int drifts;
   private static final int[] errors = new int[256];

   private NetTrace() {
   }

   /**
    * A frame's header: command and declared size read, at key index start (before its command byte). Collector thread.
    * @param stream the connection's stream (only its identity is kept)
    */
   public static synchronized void header(Object stream, int command, int declared, int start, long now) {
      header(stream, command, declared, -1, start, now);
   }

   /**
    * As above, with the length bytes as they came off the wire, before the key (2 or 3, big end first; -1 unknown):
    * tells a frame whose length was sent without the key (00 00) from a length that is garbage.
    */
   public static synchronized void header(Object stream, int command, int declared, int rawLength, int start,
      long now) {
      if (!on) {
         return;
      }

      int c = System.identityHashCode(stream);
      int i = count % RING;
      count++;
      time[i] = now;
      conn[i] = c;
      thread[i] = Thread.currentThread().getId();
      cmd[i] = command;
      size[i] = declared;
      raw[i] = rawLength;
      used[i] = -1;
      r0[i] = start;
      r1[i] = -1;
      ex[i] = null;
      boolean drift = c == lastConn && lastEnd >= 0 && start != lastEnd;
      lastConn = c;
      lastEnd = -1;
      if (drift) {
         drifts++;
      }

      // their own gap: a harmless handler exception just before must not hide the frames before a misframe
      if ((drift || declared > BIG) && now - anomalyAt >= GAP_MS) {
         anomalyAt = now;
         dump(drift ? "key index drift: a frame starts at " + start : "declared size " + declared + " of cmd " + command,
            now, true);
      }
   }

   /** The frame's payload read and decrypted: key index after its last byte. Collector thread. */
   public static synchronized void body(int end) {
      if (!on || count == 0) {
         return;
      }

      r1[(count - 1) % RING] = end;
      lastEnd = end;
   }

   /** The handler returned; left: bytes of the payload it did not read. Collector thread. */
   public static synchronized void handled(int left) {
      if (!on || count == 0) {
         return;
      }

      int i = (count - 1) % RING;
      used[i] = size[i] - left;
   }

   /** A handler threw (the catch in Controller.onMessage, Controller2.readMessage or the collector). */
   public static synchronized void failed(int command, Throwable t) {
      errors[command & 0xFF]++;
      if (!on || count == 0) {
         return;
      }

      int i = (count - 1) % RING;
      if (ex[i] == null) {
         ex[i] = t.getClass().getName();
      }

      dump("handler exception " + t.getClass().getName() + " in cmd " + command, System.currentTimeMillis(), false);
   }

   /** Link closes a session that answers nothing: the frames before it, whatever the gap. Game thread. */
   public static synchronized void dumpNow(String reason) {
      if (on) {
         dump(reason, System.currentTimeMillis(), true);
      }
   }

   /** Prints and returns the dump; nothing within GAP_MS of the last unless forced. */
   static synchronized Vector dump(String reason, long now, boolean force) {
      Vector out = new Vector();
      if (!force && now - dumpedAt < GAP_MS) {
         return out;
      }

      dumpedAt = now;
      out.addElement("[nettrace] " + now + " dump " + reason);
      int n = Math.min(count, RING);
      for (int k = count - n; k < count; k++) {
         int i = k % RING;
         out.addElement("[nettrace] t=" + time[i] + " conn=" + Integer.toHexString(conn[i]) + " th=" + thread[i]
            + " cmd=" + cmd[i] + " size=" + size[i] + (raw[i] >= 0 ? " raw=" + Integer.toHexString(raw[i]) : "")
            + " used=" + used[i] + " r=" + r0[i] + ">" + r1[i]
            + (ex[i] != null ? " ex=" + ex[i] : ""));
      }

      for (int k = 0; k < out.size(); k++) {
         System.out.println(out.elementAt(k));
      }

      return out;
   }

   /** Handler exceptions by command, "cmd:count" space separated, commands in id order. */
   public static synchronized String errors() {
      StringBuffer b = new StringBuffer();
      for (int c = -128; c < 128; c++) {
         int n = errors[c & 0xFF];
         if (n > 0) {
            b.append(b.length() > 0 ? " " : "").append(c).append(':').append(n);
         }
      }

      return b.toString();
   }

   public static synchronized int drifts() {
      return drifts;
   }

   /** Tests: start over, trace on or off. */
   static synchronized void reset(boolean traceOn) {
      on = traceOn;
      count = 0;
      lastConn = 0;
      lastEnd = -1;
      dumpedAt = -GAP_MS;
      anomalyAt = -GAP_MS;
      drifts = 0;
      for (int c = 0; c < errors.length; c++) {
         errors[c] = 0;
      }
   }
}
