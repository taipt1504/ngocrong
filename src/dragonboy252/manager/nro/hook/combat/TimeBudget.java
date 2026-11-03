package nro.hook.combat;

import java.util.Hashtable;

/**
 * Where an attack owner's time goes (Tàn sát, the event hunter): the owner names one bucket every frame and the time
 * until its next frame is added to that bucket. Snapshot keys "<prefix>.t.<BUCKET>" in ms since the owner started
 * (reset). Counters only, no allocation per frame. Game thread only.
 *
 * Buckets: RESPAWN_WAIT no live mob to attack; TRAVEL a teleport or walk to the target (also waiting for the teleport
 * gap); ATTACK_READY in reach with the gate open (the frame an attack goes out); COOLDOWN_WAIT in reach, gate closed;
 * PICK picking up a drop; ZONE_HOP a zone change or the zone scan; PREEMPTED a higher owner or a trip has the body;
 * STALL anything else (paused, a skill select or direct cast, a target just died, no skill); RECOVER the low-HP guard
 * (Recover) holds the body: out of mob reach until HP is back or a bean can be eaten.
 */
public final class TimeBudget {
   public static final int RESPAWN_WAIT = 0;
   public static final int TRAVEL = 1;
   public static final int ATTACK_READY = 2;
   public static final int COOLDOWN_WAIT = 3;
   public static final int PICK = 4;
   public static final int ZONE_HOP = 5;
   public static final int PREEMPTED = 6;
   public static final int STALL = 7;
   public static final int RECOVER = 8;
   public static final String[] NAMES = {"RESPAWN_WAIT", "TRAVEL", "ATTACK_READY", "COOLDOWN_WAIT", "PICK", "ZONE_HOP",
      "PREEMPTED", "STALL", "RECOVER"};

   private final long[] ms = new long[NAMES.length];
   private int current = -1;
   private long last;

   /** Starts over at now: every bucket 0, no bucket yet. */
   public void reset(long now) {
      for (int i = 0; i < ms.length; i++) {
         ms[i] = 0L;
      }

      current = -1;
      last = now;
   }

   /** The time since the last step goes to the bucket named then; bucket holds from now to the next step. */
   public void step(long now, int bucket) {
      if (current >= 0 && now > last) {
         ms[current] += now - last;
      }

      current = bucket;
      last = now;
   }

   public long ms(int bucket) {
      return ms[bucket];
   }

   public void report(Hashtable h, String prefix) {
      for (int i = 0; i < ms.length; i++) {
         h.put(prefix + ".t." + NAMES[i], String.valueOf(ms[i]));
      }
   }

   /** "BUCKET=ms,..." for a trace line. */
   public String line() {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < ms.length; i++) {
         b.append(i > 0 ? "," : "").append(NAMES[i]).append('=').append(ms[i]);
      }

      return b.toString();
   }

   /**
    * The bucket of an owner's state text (FarmEngine and EventHunter states). An attack state ("attack:", "hit:")
    * reads ATTACK_READY here; the owner refines it from the live reach and gate. Pure.
    */
   public static int of(String state) {
      if (state == null || state.length() == 0) return STALL;
      if (state.startsWith("attack:") || state.startsWith("hit:")) return ATTACK_READY;
      if (state.startsWith("cd:")) return COOLDOWN_WAIT;
      if (state.startsWith("tele") || state.startsWith("climb:") || state.startsWith("far:") || state.startsWith("go:")) {
         return TRAVEL;
      }

      if (state.startsWith("pick")) return PICK;
      if (state.startsWith("zone:") || state.startsWith("scan:")) return ZONE_HOP;
      if (state.startsWith("trip:")) return PREEMPTED;
      if (state.startsWith("recover")) return RECOVER;
      // the farm's "wait" / "wait:<mob id>" (no live mob); the hunter's "wait:chết", "wait:đổi map" are STALL
      if (state.equals("wait") || state.startsWith("wait:") && state.length() > 5 && Character.isDigit(state.charAt(5))) {
         return RESPAWN_WAIT;
      }

      return STALL;
   }
}
