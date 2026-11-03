package nro.hook.core;

import java.util.Vector;

/**
 * Who controls the character (FEATURES.md 4.2, X7, X26): every feature that moves, attacks or picks claims the body
 * at its level; the highest level that still wants it acts, the others wait. A claim stays until released (a trip) or
 * for as long as its owner says it wants the body (a running feature: Owner.wants). Within one level the first claim
 * keeps it and a second one is refused (trips never take the body from each other). A higher claim does not end a
 * lower one: the lower owner is told (onPreempt), keeps its claim, and is told again when the body comes back
 * (onResume). Game thread only.
 *
 * The levels: HomeHeal over the trips, the trips over the event hunter, the event hunter over akb, akb over Tàn sát
 * (FEATURES.md 4.2, P1.3: akb claims only while a boss to attack is in the zone); ak, Auto nhặt and the pet keeper
 * only ask (attackOwnerAbove). Every attack packet and stock arm goes through CombatCore, which asks the same.
 */
public final class Body {
   /** HomeHeal picking the chicken at home: a trip keeps its claim and waits (Travel.to). */
   public static final int HOME = 70;
   /** One trip at a time: Đi tới map (goto), the event hunter's travel (event), Cất đồ (stash). */
   public static final int TRIP = 60;
   /** Săn boss sự kiện (evhunt). */
   public static final int EVENT = 50;
   /**
    * Đi săn boss được thông báo (bosshunt) while it scans zones or picks: below the event hunter, above akb, which
    * fights the boss it finds (BossHunt wants no body then).
    */
   public static final int BOSSHUNT = 48;
   /** Tàn sát (farm). */
   public static final int FARM = 40;
   /** Boss cần auto đánh (akb), while a boss to attack is in the zone: above Tàn sát (BossAttack). */
   public static final int AKB = 45;
   /** Tự đánh (ak): asks only. */
   public static final int AK = 20;
   /** Auto nhặt (anhat): asks only, beside ak. */
   public static final int PICK = 20;
   /** The pet keeper (petcall, antiidle): asks only. */
   public static final int PET = 10;

   /** What an owner tells the body and hears from it; the defaults suit a claim held until released. */
   public abstract static class Owner {
      /** Whether this owner wants the body now; false leaves its claim registered but out of the count. */
      public boolean wants() {
         return true;
      }

      /** A higher owner took the body: stop moving and attacking until onResume (the claim stays). */
      public void onPreempt(String by) {
      }

      /** The body is back after a preemption, or first given to a claim that had to wait. */
      public void onResume() {
      }
   }

   private static final class Claim {
      final String who;
      int level;
      final Owner owner;
      /** Wants the body but a higher owner acts: onResume when it comes back. */
      boolean waiting;

      Claim(String who, int level, Owner owner) {
         this.who = who;
         this.level = level;
         this.owner = owner;
      }
   }

   private static final Vector claims = new Vector();
   /** Who acted at the last evaluation, for the callbacks. */
   private static String current = "";

   private Body() {
   }

   public static boolean claim(String who, int level) {
      return claim(who, level, null);
   }

   /**
    * Claims the body for who at level, or updates an owner's level. Refused (false, nothing registered) only while a
    * different owner that wants the body claims the same level; true otherwise, even when a higher owner acts now
    * (holds says who acts). owner: null for a claim held until release.
    */
   public static boolean claim(String who, int level, Owner owner) {
      for (int i = 0; i < claims.size(); i++) {
         Claim c = (Claim)claims.elementAt(i);
         if (c.level == level && !c.who.equals(who) && wants(c)) {
            return false;
         }
      }

      Claim mine = find(who);
      if (mine == null) {
         mine = new Claim(who, level, owner);
         claims.addElement(mine);
      } else {
         mine.level = level;
      }

      evaluate();
      if (!current.equals(who) && wants(mine)) {
         mine.waiting = true;
      }

      return true;
   }

   /** Ends who's claim; the next owner that wants the body gets it (onResume when it was waiting). */
   public static void release(String who) {
      Claim c = find(who);
      if (c == null) {
         return;
      }

      claims.removeElement(c);
      if (current.equals(who)) {
         current = ""; // its own release: no onPreempt
      }

      evaluate();
   }

   /** Who acts now: the highest level that wants the body (the first claim within a level); "" when nobody. */
   public static String owner() {
      Claim c = top();
      return c != null ? c.who : "";
   }

   public static boolean holds(String who) {
      return owner().equals(who);
   }

   /** The owner that wants the body at exactly this level, "" when none. */
   public static String ownerAt(int level) {
      for (int i = 0; i < claims.size(); i++) {
         Claim c = (Claim)claims.elementAt(i);
         if (c.level == level && wants(c)) {
            return c.who;
         }
      }

      return "";
   }

   /** Whether an owner wants the body at this level (busyAt(TRIP): a trip runs, acting or waiting for HomeHeal). */
   public static boolean busyAt(int level) {
      return ownerAt(level).length() > 0;
   }

   /** Whether an owner above this level wants the body (takenAbove(TRIP): HomeHeal, the trips wait). */
   public static boolean takenAbove(int level) {
      for (int i = 0; i < claims.size(); i++) {
         Claim c = (Claim)claims.elementAt(i);
         if (c.level > level && wants(c)) {
            return true;
         }
      }

      return false;
   }

   /**
    * Whether an attack owner above this level (below the trips: the event hunter, Tàn sát) wants the body: the
    * features that only ask stand aside while one does. A trip is asked apart (busyAt(TRIP): ak, Auto nhặt, the pet
    * keeper, X26).
    */
   public static boolean attackOwnerAbove(int level) {
      for (int i = 0; i < claims.size(); i++) {
         Claim c = (Claim)claims.elementAt(i);
         if (c.level > level && c.level < TRIP && wants(c)) {
            return true;
         }
      }

      return false;
   }

   /** Each frame (ManagerHook.tick): an owner whose wants() changed preempts or gives back the body here. */
   public static void tick() {
      evaluate();
   }

   private static void evaluate() {
      Claim top = top();
      String now = top != null ? top.who : "";
      if (now.equals(current)) {
         return;
      }

      Claim prev = find(current);
      current = now;
      if (prev != null && wants(prev)) {
         prev.waiting = true;
         if (prev.owner != null) {
            try {
               prev.owner.onPreempt(now);
            } catch (Throwable t) {
               // an owner's bug must not stop the tick
            }
         }
      }

      if (top != null && top.waiting) {
         top.waiting = false;
         if (top.owner != null) {
            try {
               top.owner.onResume();
            } catch (Throwable t) {
               // an owner's bug must not stop the tick
            }
         }
      }
   }

   private static Claim top() {
      Claim best = null;
      for (int i = 0; i < claims.size(); i++) {
         Claim c = (Claim)claims.elementAt(i);
         if ((best == null || c.level > best.level) && wants(c)) {
            best = c;
         }
      }

      return best;
   }

   private static Claim find(String who) {
      for (int i = 0; i < claims.size(); i++) {
         Claim c = (Claim)claims.elementAt(i);
         if (c.who.equals(who)) {
            return c;
         }
      }

      return null;
   }

   private static boolean wants(Claim c) {
      try {
         return c.owner == null || c.owner.wants();
      } catch (Throwable t) {
         return false;
      }
   }
}
