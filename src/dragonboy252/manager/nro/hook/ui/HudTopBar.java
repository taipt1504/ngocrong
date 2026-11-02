package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

/**
 * The top bar (docs/design/client-ui.md 3.2.1), in place of the stock frame: head and level, HP and KI bars as long
 * as the bar with their numbers on them (and the stock delayed part, dHP / dMP), the level percent with two decimals
 * on a 3 px bar; under it the buffs moved from Char.vItemTime, a 16 px icon and the time left each, blinking at 2 Hz
 * in the last 10 s. Draws only; reads HudData.
 */
public final class HudTopBar {
   static final int HEAD_W = 28;
   static final int EXP_H = 3;
   static final int EXP_BG = 0x3A3A3A;
   static final int BLINK_FROM = 10;

   private HudTopBar() {
   }

   public static void render(Graphics g, int[] bar, int lh, HudIcons icons, boolean low) {
      int row = UiLayout.barRow(lh);
      UiTheme.fillSurface(g, bar[0], bar[1], bar[2], bar[3]);
      int x = bar[0] + UiTheme.SP1;
      int y = bar[1] + UiTheme.SP1;
      int headCx = x + HEAD_W / 2;
      int headCy = y + row;
      if (icons != null && HudData.head >= 0) {
         g.setClip(x, y, HEAD_W, 2 * row + UiTheme.SP1);
         icons.icon(HudData.head, headCx, headCy);
         g.setClip(bar[0], bar[1], bar[2], bar[3]);
      } else {
         g.setColor(UiTheme.TEXT_DIM);
         g.drawArc(headCx - row / 2 - 2, headCy - row / 2 - 2, row + 4, row + 4, 0, 360);
      }

      int bx = x + HEAD_W + UiTheme.SP2;
      int bw = bar[0] + bar[2] - UiTheme.SP1 - bx;
      HudData.texts();
      int shadow = low ? -1 : UiTheme.SHADOW;
      meter(g, bx, y, bw, row, HudData.hp, HudData.hpLag, HudData.hpFull, UiTheme.HP, UiTheme.HP_BG, HudData.hpText, lh, shadow);
      int y2 = y + row + UiTheme.SP1;
      meter(g, bx, y2, bw, row, HudData.ki, HudData.kiLag, HudData.kiFull, UiTheme.KI, UiTheme.KI_BG, HudData.kiText, lh, shadow);
      int y3 = y2 + row + UiTheme.SP1;
      int ty = y3 + (row - lh) / 2;
      g.setClip(bar[0], bar[1], bar[2], bar[3]);
      UiText.draw(g, HudData.levelText, headCx, ty, Graphics.TOP | Graphics.HCENTER, UiText.SMALL, UiTheme.ACCENT, -1);
      int pw = UiText.width(HudData.expText, UiText.SMALL);
      int ew = Math.max(0, bw - pw - UiTheme.SP2);
      int ey = y3 + (row - EXP_H) / 2;
      g.setColor(EXP_BG);
      g.fillRect(bx, ey, ew, EXP_H);
      g.setColor(UiTheme.EXP);
      g.fillRect(bx, ey, UiFormat.fill(HudData.expPct, 10000L, ew), EXP_H);
      UiText.draw(g, HudData.expText, bx + bw, ty, Graphics.TOP | Graphics.RIGHT, UiText.SMALL, UiTheme.ACCENT, -1);
      g.setClip(0, 0, 4096, 4096);
   }

   /** A bar w x h: background, the delayed part, the value, its text centred on it. */
   static void meter(Graphics g, int x, int y, int w, int h, long v, long lag, long full, int color, int bg, String text, int lh, int shadow) {
      g.setColor(bg);
      g.fillRect(x, y, w, h);
      int lw = UiFormat.fill(lag, full, w);
      int vw = UiFormat.fill(v, full, w);
      if (lw > vw) {
         g.setColor(UiTheme.LAG);
         g.fillRect(x + vw, y, lw - vw, h);
      }

      g.setColor(color);
      g.fillRect(x, y, vw, h);
      g.setClip(x, y, w, h);
      UiText.draw(g, text, x + w / 2, y + (h - lh) / 2, Graphics.TOP | Graphics.HCENTER, UiText.SMALL, UiTheme.TEXT, shadow);
      g.setClip(0, 0, 4096, 4096);
   }

   /** The buff cells under the bar: as many as fit in the rows the layout gives, oldest first, as stock. */
   public static void renderBuffs(Graphics g, int[] r, int lh, HudIcons icons, long now, boolean low) {
      int n = HudData.buffs;
      int perRow = r[2] / UiLayout.BUFF_CELL;
      int cellH = UiLayout.buffCellH(lh);
      int rows = r[3] / cellH;
      if (n <= 0 || perRow <= 0 || rows <= 0) {
         return;
      }

      n = Math.min(n, perRow * rows);
      HudData.texts();
      boolean blinkOn = low || now / 250L % 2L == 0L;
      for (int row = 0; row * perRow < n; row++) {
         int cnt = Math.min(perRow, n - row * perRow);
         int y = r[1] + row * cellH;
         UiTheme.fillSurface(g, r[0], y, cnt * UiLayout.BUFF_CELL, cellH);
         for (int i = 0; i < cnt; i++) {
            int k = row * perRow + i;
            int cx = r[0] + i * UiLayout.BUFF_CELL + UiLayout.BUFF_CELL / 2;
            int cy = y + UiLayout.BUFF_ICON / 2;
            if (icons != null) {
               icons.icon(HudData.buffIcon[k], cx, cy);
            } else {
               g.setColor(UiTheme.BORDER);
               g.drawRect(cx - 7, cy - 7, 13, 13);
            }

            boolean ending = HudData.buffSecs[k] <= BLINK_FROM;
            int color = ending && blinkOn ? UiTheme.DANGER : UiTheme.TEXT;
            UiText.draw(g, HudData.buffText[k], cx, y + UiLayout.BUFF_ICON, Graphics.TOP | Graphics.HCENTER, UiText.SMALL, color, -1);
         }
      }
   }
}
