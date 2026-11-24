package nro.hook.control;

import nro.hook.core.Values;
import nro.hook.core.ZoneCore;
import nro.mod.auto.AutoUpPotential;
import nro.model.Item;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * One-shot player actions sent by the Control Manager ("act" command), in place of the mod's in-game buttons, hotkeys
 * and chat commands: use a capsule, use the Porata earring, change zone, add potential points. Each does what the
 * player's own tap does. Game thread only, in game.
 */
public final class Actions {
   private Actions() {
   }

   /** @return false when the action is unknown */
   public static boolean run(String name, String arg) {
      if (name.equals("capsule")) {
         useFirst(new short[] {193, 194}, "Không có Capsule"); // opens the game's own map list
      } else if (name.equals("earring")) {
         useFirst(new short[] {454, 921}, "Không có Bông tai");
      } else if (name.equals("diag")) {
         nro.hook.core.Diag.request(); // Chẩn đoán màn hình: one line of state to the manager's log
      } else if (name.equals("zone")) {
         ZoneCore.join(Values.clamp(arg, 0, 99), ZoneCore.MANAGER); // a player's command or Rà boss: above every chooser
      } else if (name.equals("move")) {
         int sp = arg.indexOf(','); // "x,y"
         if (sp < 0) {
            return false;
         }

         // the stock walk there, as a tap on that point (no charMove of ours)
         nro.model.Char.myCharz().currentMovePoint = new nro.map.MovePoint(Values.clamp(arg.substring(0, sp).trim(), 0,
            100000), Values.clamp(arg.substring(sp + 1).trim(), 0, 100000));
      } else if (name.equals("iconprobe")) {
         nro.hook.item.ItemCatalog.startProbe(arg);
      } else if (name.equals("bag")) {
         // open the bag tab of the main panel, as the panel button (GameScr command 11000) and a tab tap do
         nro.GameCanvas.panel.setTypeMain();
         nro.GameCanvas.panel.show();
         nro.GameCanvas.panel.currentTabIndex = 1;
         nro.GameCanvas.panel.setTabInventory(true);
      } else if (name.equals("focus")) {
         goToFocus();
      } else if (name.equals("uppoint")) {
         int stat = Values.clamp(arg, -1, 3); // 0 HP, 1 KI, 2 sức đánh, 3 giáp; -1 stops
         if (stat < 0) {
            AutoUpPotential.isRunning = false;
         } else if (!AutoUpPotential.isRunning) {
            AutoUpPotential.start(stat); // adds from ManagerHook.tick, each after the server's new points
         }
      } else if (name.equals("useitem")) {
         return nro.hook.item.ItemRepeat.command(arg); // "id,n[,ms]": MOD DP 250's use by count / advanced
      } else if (name.equals("crackball")) {
         return nro.hook.supply.CrackSpin.command(arg); // Vòng quay ngọc rồng: N turns, 7 balls a packet (MOD DP 250)
      } else if (name.equals("variant")) {
         // the in-session A/B switch of a bench run (-Dnro.bench=true); ignored otherwise, never a setting
         return nro.hook.combat.CombatCore.setVariant(arg.trim(), nro.hook.core.Bench.ON);
      } else {
         return false;
      }

      return true;
   }

   /**
    * The mod's "g": go to what the player selected in the game window (npc, char, mob), with the stock walk (a tap
    * there); it teleported with charMove before (FEATURES.md E9: no teleport but the hop to an attack target).
    */
   private static void goToFocus() {
      nro.model.Char me = nro.model.Char.myCharz();
      if (me.charFocus != null) {
         me.currentMovePoint = new nro.map.MovePoint(me.charFocus.cx, me.charFocus.cy);
      } else if (me.mobFocus != null) {
         me.currentMovePoint = new nro.map.MovePoint(me.mobFocus.x, me.mobFocus.y);
      } else if (me.npcFocus != null) {
         me.currentMovePoint = new nro.map.MovePoint(me.npcFocus.cx, me.cy);
      } else {
         GameScr.info1.addInfo("Hãy trỏ vào mục tiêu", 0);
      }
   }

   private static void useFirst(short[] templates, String none) {
      for (int i = 0; i < templates.length; i++) {
         int index = Item.findBagIndexByTemplateId(templates[i]);
         if (index != -1) {
            Service.gI().useItem((byte)0, (byte)1, (byte)index, (short)-1);
            return;
         }
      }

      GameScr.info1.addInfo(none, 0);
   }
}
