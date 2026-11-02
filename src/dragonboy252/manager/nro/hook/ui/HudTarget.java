package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

/**
 * The target box (docs/design/client-ui.md 3.2.4): the focused mob, char or NPC, its name, a boss tag, its HP bar
 * with percent and amount from what the server sends (mob hp / maxHp, char cHP / cHPFull). No touch area: picking a
 * target stays the stock tap. Standing on a waypoint it shows the stock "enter" hint instead.
 */
public final class HudTarget {
   static final int BAR_H = 5;

   private HudTarget() {
   }

   public static void render(Graphics g, int[] r, int lh, boolean low) {
      int kind = HudData.targetKind;
      if (kind == HudData.TARGET_NONE) {
         return;
      }

      boolean bar = kind == HudData.TARGET_MOB || kind == HudData.TARGET_CHAR;
      int h = bar ? r[3] : lh + 2 * UiTheme.SP1;
      UiTheme.fillSurface(g, r[0], r[1], r[2], h);
      g.setClip(r[0], r[1], r[2], h);
      int x = r[0] + UiTheme.SP2;
      int right = r[0] + r[2] - UiTheme.SP2;
      int y = r[1] + UiTheme.SP1;
      int nameColor = kind == HudData.TARGET_ENTER ? UiTheme.OK : HudData.targetBoss ? UiTheme.BOSS : UiTheme.ACCENT;
      if (HudData.targetBoss) {
         int bw = UiText.width(UiStrings.BOSS, UiText.SMALL) + 2 * UiTheme.SP1;
         g.setColor(UiTheme.BOSS);
         g.drawRect(right - bw, y, bw - 1, lh - 1);
         UiText.draw(g, UiStrings.BOSS, right - bw / 2, y, Graphics.TOP | Graphics.HCENTER, UiText.SMALL, UiTheme.BOSS, -1);
         right -= bw + UiTheme.SP2;
      }

      g.setClip(r[0], r[1], right - r[0], h);
      UiText.draw(g, HudData.targetName, kind == HudData.TARGET_ENTER ? r[0] + r[2] / 2 : x, y,
         Graphics.TOP | (kind == HudData.TARGET_ENTER ? Graphics.HCENTER : Graphics.LEFT), UiText.SMALL, nameColor, -1);
      if (bar) {
         g.setClip(r[0], r[1], r[2], h);
         HudData.texts();
         int y2 = y + lh + UiTheme.SP1;
         int tw = UiText.width(HudData.targetHpText, UiText.SMALL);
         int bw = Math.max(0, r[2] - 3 * UiTheme.SP2 - tw);
         int by = y2 + (lh - BAR_H) / 2;
         g.setColor(UiTheme.HP_BG);
         g.fillRect(x, by, bw, BAR_H);
         g.setColor(UiTheme.HP);
         g.fillRect(x, by, UiFormat.fill(HudData.targetHp, HudData.targetHpFull, bw), BAR_H);
         UiText.draw(g, HudData.targetHpText, r[0] + r[2] - UiTheme.SP2, y2, Graphics.TOP | Graphics.RIGHT, UiText.SMALL, UiTheme.TEXT, -1);
      }

      g.setClip(0, 0, 4096, 4096);
   }
}
