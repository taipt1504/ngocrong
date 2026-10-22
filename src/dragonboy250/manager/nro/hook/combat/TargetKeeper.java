package nro.hook.combat;

import java.util.Vector;

import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.hook.farm.FarmEngine;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.KeepTarget;
import nro.model.Char;
import nro.model.IMapObject;
import nro.model.Mob;
import nro.screen.GameScr;

/**
 * Attack what the account is told to (features/combat-boss.md F18-F20), through the stock sticky auto-fire
 * (GameScr.auto, the double-tap), never with raw attack packets like the mod's AutoAttack. Game thread only.
 * - Auto fire: keeps the stock auto-fire armed on the current focus.
 * - Keep target: focuses the first char, boss or mob in the map whose name is in the list (for example another
 *   account of ours, or a boss); waits when none is there.
 * - Switch: after each own cast, moves on to the next name in the list that is present.
 * Players are attacked only when the game itself allows it (Char.isMeCanAttackOtherPlayer: PK flags, ...).
 */
public final class TargetKeeper {
   private static final long REARM_MS = 1000L;

   private static boolean autoFire;
   private static boolean keep;
   private static boolean rotate;
   private static Vector names = new Vector();

   private static long lastArm;
   private static int index;
   private static long seenFire;
   private static String state = "";

   private TargetKeeper() {
   }

   private static void configure() {
      AutoAttack.autoAttack = false; // raw packets
      KeepTarget.target = null;
   }

   private static String state() {
      return state;
   }

   private static void setNames(String csv) {
      names = Values.parseNames(csv);
      index = 0;
   }

   public static void tick() {
      if (!autoFire && !keep) {
         return;
      }

      if (FarmEngine.running() || TripLock.busy() || TaiptMod.isMeDead() || Char.isLoadingMap
         || GameScr.gI().mobCapcha != null) {
         return; // the farm engine or a trip owns the attack
      }

      configure();
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (keep && !names.isEmpty()) {
         if (rotate && me.myskill != null && me.myskill.lastTimeUseThisSkill > seenFire) {
            seenFire = me.myskill.lastTimeUseThisSkill;
            index++;
         }

         IMapObject t = find(me);
         if (t == null) {
            state = "chờ mục tiêu";
            return;
         }

         if (t instanceof Char) {
            Char c = (Char)t;
            if (!me.isMeCanAttackOtherPlayer(c)) {
               state = "need:không đánh được " + c.cName + " (cờ PK)";
               return;
            }

            if (me.charFocus != c) {
               me.mobFocus = null;
               me.charFocus = c;
               lastArm = 0L;
            }
         } else if (me.mobFocus != t) {
            me.charFocus = null;
            me.mobFocus = (Mob)t;
            lastArm = 0L;
         }
      }

      IMapObject focus = me.charFocus != null ? (IMapObject)me.charFocus : me.mobFocus;
      if (focus != null && GameScr.gI().auto <= 0 && now - lastArm >= REARM_MS) {
         GameScr.gI().doDoubleClickToObj(focus);
         lastArm = now;
         state = "đánh";
      }
   }

   private static IMapObject find(Char me) {
      int n = names.size();
      for (int k = 0; k < n; k++) {
         String name = (String)names.elementAt((index + k) % n);
         for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
            Char c = (Char)GameScr.vCharInMap.elementAt(i);
            if (c != null && name.equals(c.cName) && c.cHP > 0L) {
               index = (index + k) % n;
               return c;
            }
         }

         for (int i = 0; i < GameScr.vMob.size(); i++) {
            Mob m = (Mob)GameScr.vMob.elementAt(i);
            if (m.hp > 0L && m.status != 0 && m.status != 1 && Mob.arrMobTemplate != null
               && m.templateId < Mob.arrMobTemplate.length && Mob.arrMobTemplate[m.templateId] != null
               && name.equals(Mob.arrMobTemplate[m.templateId].name)) {
               index = (index + k) % n;
               return m;
            }
         }
      }

      return null;
   }

   public static final String[] KEYS = {"keepnames", "keep", "switch", "ak"};

   public static String get(String key) {
      if (key.equals("ak")) return Values.bool(autoFire);
      if (key.equals("keep")) return Values.bool(keep);
      if (key.equals("switch")) return Values.bool(rotate);
      return Values.names(names);
   }

   public static String set(String key, String value) {
      if (key.equals("ak")) {
         autoFire = Values.on(value);
      } else if (key.equals("keep")) {
         keep = Values.on(value);
      } else if (key.equals("switch")) {
         rotate = Values.on(value);
      } else {
         setNames(value);
      }

      if (key.equals("ak") || key.equals("keep")) {
         configure();
      }

      return "ok";
   }
}
