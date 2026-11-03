package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

import nro.GameCanvas;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.model.Skill;
import nro.model.SkillTemplate;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.Panel;
import nro.ui.TField;
import nro.util.mResources;

/**
 * Drag a skill from the main panel's Kỹ năng tab onto a slot of the skill bar (docs/design/client-ui.md 3.3.1, 3.3.2):
 * the drop runs the very command the stock flow ends with, the slot row of GameScr.doSetOnScreenSkill (11120, touch)
 * or doSetKeySkill (11121, keys), built the same way ({skill, "slot"}) and run through Command.performAction, so the
 * one packet is the stock changeOnKeyScr. Only the two menus in between (Gán phím, then the slot) are skipped; they
 * send nothing. The stock checks of that flow hold: a dead character gets the tap's own message and nothing else,
 * only a learned skill drags (the stock menu offers Gán phím only then), only a slot the stock menu lists (10 on touch,
 * 5 with keys, at most the bar's length).
 *
 * A drag starts when a press on a skill row moves sideways out of the panel; until then the list scrolls and taps as
 * stock. A drop beside the bar does nothing. The tap and scroll of the list stay stock in every other case.
 */
public final class UiSkillDrag {
   /** first skill row of the Kỹ năng list (rows 0-5 are the potential points, Panel.doFire case 0 tab 2) */
   static final int FIRST_SKILL_ROW = 6;
   /** sideways move, in logical px, that turns a press into a drag */
   static final int START_DX = 16;
   static final int ACTION_TOUCH = 11120;
   static final int ACTION_KEYS = 11121;

   private static boolean down;
   private static int startX;
   private static int startY;
   private static int startRow = -1;
   private static Skill dragged;
   private static int dragX;
   private static int dragY;

   private UiSkillDrag() {
   }

   /** The skill template index of a list row, -1 for a potential row or past the list. */
   static int skillIndex(int row, int templates) {
      int i = row - FIRST_SKILL_ROW;
      return i >= 0 && i < templates ? i : -1;
   }

   /** Whether a press that moved (dx, dy) and is now at x is a drag: sideways, out of the panel's right edge. */
   static boolean starts(int dx, int dy, int x, int panelRight) {
      return x >= panelRight && Math.abs(dx) >= START_DX && Math.abs(dx) > Math.abs(dy);
   }

   /** Slots the stock assign menu lists: 10 on touch, 5 with keys, at most the bar's length. */
   static int slots(boolean touch, int barLength) {
      return Math.min(touch ? 10 : 5, barLength);
   }

   /**
    * The skill bar slot under (x, y), -1 off the bar: slot k is the stock touch square of side wSkill at
    * (xSkill + xS[k] - wSkill / 2 + 12, yS[k] - wSkill / 2 + 12) (GameScr.updateKeyTouchControl), among the first n.
    */
   static int slotAt(int x, int y, int xSkill, int[] xS, int[] yS, int wSkill, int n) {
      if (xS == null || yS == null) {
         return -1;
      }

      for (int k = 0; k < n && k < xS.length && k < yS.length; k++) {
         int x0 = xSkill + xS[k] - wSkill / 2 + 12;
         int y0 = yS[k] - wSkill / 2 + 12;
         if (x >= x0 && x < x0 + wSkill && y >= y0 && y < y0 + wSkill) {
            return k;
         }
      }

      return -1;
   }

   /**
    * Panel.updateKey on the Kỹ năng tab, before updateKeyScrollView: true while a drag holds the pointer (the list
    * neither scrolls nor taps then), false to let the stock list handle it.
    */
   public static boolean update(Panel p) {
      try {
         if (dragged != null) {
            dragX = GameCanvas.px;
            dragY = GameCanvas.py;
            if (GameCanvas.isPointerJustRelease) {
               drop(p, dragged, GameCanvas.px, GameCanvas.py);
               return true;
            }

            if (!GameCanvas.isPointerDown) {
               reset(p); // the press ended without a release this frame (cleared elsewhere): no drop
            }

            return true;
         }

         if (GameCanvas.isPointerDown && !down) {
            if (GameCanvas.isPointerHoldInRect(p.xScroll, p.yScroll, p.wScroll, p.hScroll)) {
               down = true;
               startX = GameCanvas.px;
               startY = GameCanvas.py;
               startRow = p.listIndexAt(GameCanvas.px, GameCanvas.py);
            }

            return false;
         }

         if (!GameCanvas.isPointerDown) {
            down = false;
            startRow = -1;
            return false;
         }

         if (down && starts(GameCanvas.px - startX, GameCanvas.py - startY, GameCanvas.px, p.X + p.W)) {
            Char me = Char.myCharz();
            int i = me.nClass == null ? -1 : skillIndex(startRow, me.nClass.skillTemplates.length);
            Skill skill = i < 0 ? null : me.getSkill(me.nClass.skillTemplates[i]);
            if (skill == null) {
               down = false; // a potential row or a skill not learned: the stock flow offers no Gán phím there
               return false;
            }

            dragged = skill;
            dragX = GameCanvas.px;
            dragY = GameCanvas.py;
            return true;
         }

         return false;
      } catch (Throwable t) {
         dragged = null;
         down = false;
         return false;
      }
   }

   /** The release of a drag: the stock slot command when it lands on a slot, nothing beside the bar. */
   private static void drop(Panel p, Skill skill, int x, int y) {
      reset(p);
      if (Char.myCharz().statusMe == 14) {
         GameCanvas.startOKDlg(mResources.can_not_do_when_die); // the Kỹ năng row's own check, first
         return;
      }

      boolean touch = GameCanvas.isTouch;
      Skill[] bar = touch ? GameScr.onScreenSkill : GameScr.keySkill;
      int slot = slotAt(x, y, GameScr.xSkill, GameScr.xS, GameScr.yS, GameScr.wSkill, slots(touch, bar.length));
      if (slot < 0) {
         return;
      }

      command(skill, slot, touch).performAction();
   }

   /** The slot row of the stock assign menu: GameScr.doSetOnScreenSkill / doSetKeySkill build it this way. */
   static Command command(Skill skill, int slot, boolean touch) {
      Object[] p = new Object[2];
      p[0] = skill;
      p[1] = String.valueOf(slot);
      String caption = touch ? mResources.putInSlot + (slot + 1)
         : (TField.isQwerty ? mResources.assignKeyQwerty : mResources.assignKeyNumpad)[slot];
      return new Command(caption, touch ? ACTION_TOUCH : ACTION_KEYS, p);
   }

   /** The pointer is ours until the next press: the list forgets the press, the release does not reach the panel. */
   private static void reset(Panel p) {
      dragged = null;
      down = false;
      startRow = -1;
      p.pointerIsDowning = false;
      p.pointerDownTime = 0;
      GameCanvas.isPointerJustRelease = false;
      GameCanvas.clearAllPointerEvent();
   }

   /** GameCanvas.paint, after the panels: the dragged skill's icon under the pointer. */
   public static void paint(mGraphics g) {
      Skill s = dragged;
      if (s == null) {
         return;
      }

      try {
         Graphics gr = g.cachedTextures;
         gr.translate(-gr.getTranslateX(), -gr.getTranslateY()); // Panel.paint leaves its list's clip and scroll
         gr.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         gr.setColor(UiTheme.ACCENT);
         gr.drawRect(dragX - 13, dragY - 13, 26, 26);
         SmallImage.drawSmallImage(g, s.template.iconId, dragX, dragY, 0, 3);
      } catch (Throwable t) {
         // a ghost that fails to draw is no ghost
      }
   }
}
