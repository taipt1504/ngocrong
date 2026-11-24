package nro.hook.ui;

import nro.hook.core.Values;
import nro.model.Char;

/**
 * "Mod Skin" of MOD DP 250 (AutoSkin, docs/research/moddp250/05 section 3.3): our character (and, apart, our pet) is
 * drawn with other part ids: head, body, legs, back item (bag), aura; -1 keeps the real one. Only this screen changes:
 * nothing is sent, others see the real parts. Written every frame, since the server's char updates write the real
 * parts back; switched off, the real parts seen last are put back. Game thread only.
 */
public final class ModSkin {
   public static final String[] KEYS = {"skin", "skinhead", "skinbody", "skinleg", "skinbag", "skinaura", "petskin",
      "petskinhead", "petskinbody", "petskinleg"};

   /** {head, body, leg, bag, aura}; -1 keeps the real part. */
   private static final int[] mine = {-1, -1, -1, -1, -1};
   private static final int[] pet = {-1, -1, -1, -1, -1};
   private static boolean on;
   private static boolean petOn;
   /** The real parts last seen before our change, to put back when switched off; null when nothing was changed. */
   private static int[] realMine;
   private static int[] realPet;

   private ModSkin() {
   }

   /** The part to draw: the chosen one, or the real one when -1. Pure. */
   static int part(int chosen, int real) {
      return chosen >= 0 ? chosen : real;
   }

   public static void tick() {
      Char me = Char.myCharz();
      realMine = apply(me, on, mine, realMine);
      Char p = petInMap(me);
      if (p != null) {
         realPet = apply(p, petOn, pet, realPet);
      }
   }

   /** @return the real parts to keep for the next frame */
   private static int[] apply(Char c, boolean enabled, int[] skin, int[] real) {
      if (!enabled) {
         if (real != null) {
            write(c, real);
         }

         return null;
      }

      int[] now = read(c);
      int[] keep = real != null ? real : now;
      for (int i = 0; i < skin.length; i++) {
         if (skin[i] < 0 || now[i] != skin[i]) {
            keep[i] = now[i]; // the server wrote a real part since: that is the one to put back
         }
      }

      int[] draw = new int[skin.length];
      for (int i = 0; i < skin.length; i++) draw[i] = part(skin[i], keep[i]);
      write(c, draw);
      return keep;
   }

   private static int[] read(Char c) {
      return new int[] {c.head, c.body, c.leg, c.bag, c.idAuraEff};
   }

   private static void write(Char c, int[] v) {
      c.head = v[0];
      c.body = v[1];
      c.leg = v[2];
      c.bag = v[3];
      c.idAuraEff = (short)v[4];
   }

   private static Char petInMap(Char me) {
      for (int i = 0; i < nro.screen.GameScr.vCharInMap.size(); i++) {
         Char c = (Char)nro.screen.GameScr.vCharInMap.elementAt(i);
         if (c != null && c.charID == -me.charID) return c;
      }

      return null;
   }

   private static int index(String key) {
      String k = key.startsWith("pet") ? key.substring(3) : key;
      return k.equals("skinhead") ? 0 : k.equals("skinbody") ? 1 : k.equals("skinleg") ? 2 : k.equals("skinbag") ? 3 : 4;
   }

   public static String get(String key) {
      if (key.equals("skin")) return Values.bool(on);
      if (key.equals("petskin")) return Values.bool(petOn);
      return String.valueOf((key.startsWith("pet") ? pet : mine)[index(key)]);
   }

   public static String set(String key, String value) {
      if (key.equals("skin")) {
         on = Values.on(value);
      } else if (key.equals("petskin")) {
         petOn = Values.on(value);
      } else {
         (key.startsWith("pet") ? pet : mine)[index(key)] = Values.clamp(value, -1, 32767);
      }

      return "ok";
   }
}
