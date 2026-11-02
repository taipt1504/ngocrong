package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

/**
 * The skill slot's cooldown ring (docs/design/client-ui.md 3.2.2), drawn over the stock slot at its icon centre: an
 * arc for the part still to wait (1 - elapsed / coolDown), the seconds left in the middle from 1 s up, the icon
 * dimmed by half while it waits or while there is not the KI to use it. It flashes red, as the stock wipe does, while
 * paintCanNotUseSkill is set. Only drawing: the stock skill bar still runs and still clears its flag (R8).
 */
public final class HudSkillRing {
   static final int R = 12;
   static final int ICON = 20;

   private HudSkillRing() {
   }

   /** remain: ms left of coolDown (<= 0 ready); flash: the stock "can not use" blink is on; noKi: not enough KI. */
   public static void render(Graphics g, int cx, int cy, long remain, int coolDown, boolean flash, boolean noKi, int lh, boolean low) {
      boolean cooling = remain > 0L && coolDown > 0;
      if (cooling || noKi) {
         UiTheme.fill(g, UiTheme.DIM_ARGB, cx - ICON / 2, cy - ICON / 2, ICON, ICON);
      }

      if (!cooling) {
         return;
      }

      int arc = (int)(360L * Math.min(remain, (long)coolDown) / coolDown);
      g.setColor(UiTheme.SHADOW);
      g.drawArc(cx - R, cy - R, 2 * R, 2 * R, 0, 360);
      g.setColor(flash ? UiTheme.DANGER : UiTheme.ACCENT);
      g.drawArc(cx - R, cy - R, 2 * R, 2 * R, 90, arc);
      g.drawArc(cx - R + 1, cy - R + 1, 2 * R - 2, 2 * R - 2, 90, arc);
      if (remain >= 1000L) {
         UiText.draw(g, UiFormat.small(UiFormat.ceilSecs(remain)), cx, cy - lh / 2, Graphics.TOP | Graphics.HCENTER, UiText.SMALL, UiTheme.TEXT,
            low ? -1 : UiTheme.SHADOW);
      }
   }

   /**
    * Whether the KI is short for a skill, as GameScr's auto skill check takes it: manaUseType 2 needs 1 (it takes all
    * but 1), 1 needs manaUse % of the full KI, any other needs manaUse.
    */
   public static boolean noKi(int manaUseType, long manaUse, long ki, long kiFull) {
      long need = manaUseType == 2 ? 1L : manaUseType == 1 ? manaUse * kiFull / 100L : manaUse;
      return ki < need;
   }
}
