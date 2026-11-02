package nro.hook.combat;

/**
 * Last-hit timing on a boss shared with other players (variant "ks", akb and the event hunter; docs/control-manager/
 * research/combat-deep-dive.md). The drop of a boss goes to the last hit (server-combat.md section 6), so when others
 * will finish the boss before our next hit, the hit the gate allows now is held until the boss's HP, as it will be
 * when the hit reaches the server, is within our damage. It only ever delays a hit, never sends one before the gate
 * (E3) or at a dead target (E2), and holds at most one cooldown. Pure.
 * Variant "ks2" never holds (run E2 of bench-2026-11-02.md: holding lowered our share of the hits that land when the
 * HP crosses 0, 7.7 own last hits per hour against 13.2): in the final window (finalWindow) it keeps the floor
 * cadence with the strongest skill that has it (floorSkill) and fires at the gate.
 */
public final class KillShot {
   private KillShot() {
   }

   /**
    * Whether to hold the hit the gate allows now.
    * @param hp      the boss's HP now
    * @param dmg     our damage per hit (measured; <= 0 unknown: never hold)
    * @param others  the other players' damage rate on it, HP per ms (<= 0: nobody else: never hold)
    * @param cadence ms between two of our hits (the gate: max(cooldown + 30, 500))
    * @param oneWay  ms from our send to the server handling it (half the round trip)
    * @param heldFor ms this hit has been held already
    */
   public static boolean hold(long hp, long dmg, double others, long cadence, long oneWay, long heldFor) {
      if (dmg <= 0L || others <= 0.0 || heldFor >= cadence) {
         return false;
      }

      double atArrival = hp - others * oneWay;
      if (atArrival <= dmg) {
         return false; // this hit can be the last one: now
      }

      // sent now, it leaves hp - dmg; the others take that before our next hit arrives: the last hit is theirs
      return hp - dmg <= others * (cadence + oneWay);
   }

   /** The final window: the boss's HP within this many of our hits... */
   public static final int FINAL_HITS = 3;
   /** ...plus what the others take in this many of our cadences. */
   public static final int FINAL_CADENCES = 2;

   /**
    * Whether the boss is in its final window: the last hit is near, whoever lands it. Needs our damage or the others'
    * rate (both unknown: false).
    */
   public static boolean finalWindow(long hp, long dmg, double others, long cadence) {
      if (hp <= 0L || dmg <= 0L && others <= 0.0) {
         return false;
      }

      return hp <= FINAL_HITS * Math.max(0L, dmg) + others * FINAL_CADENCES * cadence;
   }

   /** Ms between two hits with a skill of this cooldown: max(cooldown + 30, 500) (E3). */
   public static long cadence(long coolDown) {
      return Math.max(coolDown + CombatCore.MARGIN_MS, CombatCore.MIN_GAP_MS);
   }

   /**
    * The skill for the final window: of the usable skills at the floor cadence (cooldown + 30 <= 500, they all fire
    * at the same rate), the one with the most damage (it decides whether one hit finishes); the current one when it
    * is at the floor and no other does more (a switch is one select). -1: none at the floor, keep the current one.
    * @param current index of the selected skill, -1 none
    */
   public static int floorSkill(int[] coolDown, int[] damage, boolean[] usable, int current) {
      int best = -1;
      for (int i = 0; i < coolDown.length; i++) {
         if (!usable[i] || cadence(coolDown[i]) > CombatCore.MIN_GAP_MS) continue;
         if (best < 0 || damage[i] > damage[best]) best = i;
      }

      if (best < 0) return -1;
      if (current >= 0 && usable[current] && cadence(coolDown[current]) <= CombatCore.MIN_GAP_MS
         && damage[current] >= damage[best]) {
         return current;
      }

      return best;
   }
}
