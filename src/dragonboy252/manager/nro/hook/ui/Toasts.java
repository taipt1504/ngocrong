package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

/**
 * The toast row (docs/design/client-ui.md 3.2.5): at most 3 lines, each shown 3 s, sliding 8 logical units in over
 * 150 ms and out over 200 ms (no motion when lowGraphic). A summary only: the server's own notices still go through
 * Info / MsgDlg as stock. Hud.gather adds the boss notices (view1), our own listed drops and a low HP warning.
 */
public final class Toasts {
   public static final int MAX = 3;
   public static final long SHOW_MS = 3000L;
   static final long IN_MS = 150L;
   static final long OUT_MS = 200L;
   static final int SLIDE = 8;
   private static final String[] text = new String[MAX];
   private static final int[] color = new int[MAX];
   private static final long[] start = new long[MAX];
   private static int count;

   private Toasts() {
   }

   /** A new line at the bottom; the oldest goes when 3 are shown. */
   public static void add(String s, int c, long now) {
      if (count == MAX) {
         for (int i = 1; i < MAX; i++) {
            text[i - 1] = text[i];
            color[i - 1] = color[i];
            start[i - 1] = start[i];
         }

         count--;
      }

      text[count] = s;
      color[count] = c;
      start[count] = now;
      count++;
   }

   /** Drops the lines shown for SHOW_MS. */
   static void expire(long now) {
      int n = 0;
      for (int i = 0; i < count; i++) {
         if (now - start[i] < SHOW_MS && now >= start[i]) {
            text[n] = text[i];
            color[n] = color[i];
            start[n] = start[i];
            n++;
         }
      }

      for (int i = n; i < count; i++) {
         text[i] = null;
      }

      count = n;
   }

   public static int count() {
      return count;
   }

   public static void clear() {
      for (int i = 0; i < count; i++) {
         text[i] = null;
      }

      count = 0;
   }

   /** The slide offset of a line shown for t ms: 8 -> 0 coming in, 0 -> -8 going out. */
   static int offset(long t) {
      if (t < IN_MS) {
         return (int)(SLIDE - SLIDE * t / IN_MS);
      }

      long out = t - (SHOW_MS - OUT_MS);
      return out > 0L ? (int)(-SLIDE * out / OUT_MS) : 0;
   }

   public static void render(Graphics g, int[] r, int lh, long now, boolean low) {
      expire(now);
      int line = UiLayout.toastLine(lh);
      int fit = Math.min(count, r[3] / line);
      for (int i = 0; i < fit; i++) {
         int dy = low ? 0 : offset(now - start[i]);
         int tw = UiText.width(text[i], UiText.SMALL) + 2 * UiTheme.SP2 + UiTheme.SP2;
         tw = Math.min(r[2], (tw + UiTheme.SP3 - 1) / UiTheme.SP3 * UiTheme.SP3);
         int x = r[0] + (r[2] - tw) / 2;
         int y = r[1] + i * line + dy;
         UiTheme.fillSurface(g, x, y, tw, line - UiTheme.SP1);
         g.setColor(color[i]); // a mark of the toast's kind beside its text: never colour alone
         g.fillRect(x, y, UiTheme.SP1, line - UiTheme.SP1);
         g.setClip(x, y, tw, line);
         UiText.draw(g, text[i], x + UiTheme.SP2 + UiTheme.SP1, y + 1, Graphics.TOP | Graphics.LEFT, UiText.SMALL, color[i], -1);
         g.setClip(0, 0, 4096, 4096);
      }
   }
}
