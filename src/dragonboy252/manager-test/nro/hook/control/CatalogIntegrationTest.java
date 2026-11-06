package nro.hook.control;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;

import dev.taipt.manager.mod.ModCatalog;

/**
 * Integration of every mod card (docs/control-manager/audit-2026-11-07.md 4.1): each key the manager sends reaches
 * the hook's owner and comes back as set (ModControl.set then get), the hook knows exactly the catalog's keys, and
 * Dừng tất cả stops the same keys on both sides. DoD: a value chosen in Control Manager is the value the game uses.
 */
public class CatalogIntegrationTest {
   /** Values to try for one feature: both ends of a number, every option, a list. */
   static List<String> samples(ModCatalog.Feature f) {
      List<String> v = new ArrayList<String>();
      switch (f.type) {
         case BOOL:
            v.add("1");
            v.add("0");
            break;
         case INT:
            v.add(String.valueOf(f.min));
            v.add(String.valueOf(f.max));
            break;
         case ENUM:
            for (int i = 0; i < f.options.length; i++) v.add(f.options[i].substring(0, f.options[i].indexOf('|')));
            break;
         default:
            v.add(f.def == null ? "" : f.def);
      }

      return v;
   }

   /**
    * Tàn sát and the event hunter: turning them off stops the stock auto-fire on the game screen, whose images a
    * headless test does not load, and a switch left on would change the other tests of this JVM. Their set and get
    * are covered by FarmEngine's and EventHunter's own tests and by the E2E runs.
    */
   static final Set<String> HEADLESS = new HashSet<String>(Arrays.asList("farm", "evhunt"));

   @Test
   public void everyCatalogKeyRoundTripsThroughTheHook() {
      List<String> bad = new ArrayList<String>();
      for (String key : ModCatalog.hookKeys()) {
         ModCatalog.Feature f = ModCatalog.get(key);
         assertTrue("hook knows " + key, ModControl.known(key));
         if (HEADLESS.contains(key)) {
            continue; // see HEADLESS
         }

         String before = ModControl.get(key);
         for (String value : samples(f)) {
            String r;
            try {
               r = ModControl.set(key, value);
            } catch (RuntimeException e) {
               bad.add(key + "=" + value + " -> " + e);
               continue;
            }

            if (r.startsWith("err")) {
               bad.add(key + "=" + value + " -> " + r);
               continue;
            }

            if (r.startsWith("need:")) {
               continue; // a game condition is missing here (no boss list, no chat text...): the hook says so
            }

            String back = ModControl.get(key);
            if (!back.equals(value)) bad.add(key + "=" + value + " -> get " + back);
         }

         try {
            ModControl.set(key, before);
         } catch (RuntimeException e) {
            bad.add(key + " restore " + before + " -> " + e);
         }
      }

      assertEquals("keys whose value does not come back", new ArrayList<String>(), bad);
   }

   @Test
   public void theHookPublishesExactlyTheCatalogKeys() {
      Set<String> hook = new HashSet<String>(Arrays.asList(ModControl.KEYS));
      Set<String> cat = new HashSet<String>(ModCatalog.hookKeys());
      assertEquals(cat, hook);
   }

   @Test
   public void dungTatCaStopsTheSameKeysOnBothSides() {
      assertEquals(new HashSet<String>(ModCatalog.STOP_KEYS), new HashSet<String>(Arrays.asList(StopSwitch.KEYS)));
      for (String k : StopSwitch.KEYS) assertTrue(k, ModControl.known(k) || ModCatalog.get(k).managerOnly);
   }

   @Test
   public void everyCardHasItsKeysInTheHookOrTheManager() {
      for (ModCatalog.Component c : ModCatalog.components()) {
         for (String k : c.keys) {
            ModCatalog.Feature f = ModCatalog.get(k);
            assertTrue(c.id + "/" + k, f != null);
            assertFalse(c.id + "/" + k + " both or neither", f.managerOnly == ModControl.known(k));
         }
      }
   }
}
