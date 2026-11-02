package nro.hook.combat;

/**
 * Last-hit timing on a boss shared with other players (variant "ks", akb and the event hunter; docs/control-manager/
 * research/combat-deep-dive.md). The drop of a boss goes to the last hit (server-combat.md section 6), so when others
 * will finish the boss before our next hit, the hit the gate allows now is held until the boss's HP, as it will be
 * when the hit reaches the server, is within our damage. It only ever delays a hit, never sends one before the gate
 * (E3) or at a dead target (E2), and holds at most one cooldown. Pure.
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
}
