package org.microemu.app.ui.swing;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import javax.swing.JComponent;

/**
 * A slot's status strip in its header (client-ui.md 3.5.2): a state dot, the slot number, the alias, the place, HP
 * and a warning sign for captcha, low HP or a stranger. Swing only, above the game image, so it takes no game touch
 * area. Colour is never the only signal: the tooltip says the state and the alerts in words.
 */
public class SlotBadgeStrip extends JComponent {
   static final Color OK = new Color(0x46A758);
   static final Color WARN = new Color(0xF5A524);
   static final Color DANGER = new Color(0xE5484D);
   static final Color IDLE = new Color(0x6B7280);
   static final Color TEXT = new Color(0xF5F1E6);
   static final Color TEXT_DIM = new Color(0xA8A190);

   private final int slotId;
   private SlotBadge badge;
   private final Font bold = new Font("SansSerif", Font.BOLD, 11);
   private final Font plain = new Font("SansSerif", Font.PLAIN, 11);

   public SlotBadgeStrip(int slotId) {
      this.slotId = slotId;
      this.setOpaque(false);
      this.setPreferredSize(new Dimension(120, 18));
   }

   public SlotBadge getBadge() {
      return this.badge;
   }

   /** Swing thread. */
   public void setBadge(SlotBadge b) {
      if (b == null ? this.badge == null : b.equals(this.badge)) {
         return;
      }

      this.badge = b;
      this.setToolTipText(b == null ? null : "Tab " + this.slotId + ": " + b.describe());
      if (this.getAccessibleContext() != null) {
         this.getAccessibleContext().setAccessibleName(b == null ? "Tab " + this.slotId : "Tab " + this.slotId + ", " + b.describe());
      }

      this.repaint();
   }

   static Color dot(SlotBadge.State s) {
      switch (s) {
         case IN_GAME:
            return OK;
         case LOGGING_IN:
            return WARN;
         case DISCONNECTED:
         case ERROR:
            return DANGER;
         default:
            return IDLE;
      }
   }

   @Override
   protected void paintComponent(Graphics g0) {
      SlotBadge b = this.badge;
      if (b == null) {
         return;
      }

      Graphics2D g = (Graphics2D)g0.create();
      try {
         g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         int h = this.getHeight();
         int w = this.getWidth();
         int x = 2;
         int d = 8;
         g.setColor(dot(b.state));
         g.fillOval(x, (h - d) / 2, d, d);
         x += d + 6;
         g.setFont(this.bold);
         FontMetrics fb = g.getFontMetrics();
         int base = (h - fb.getHeight()) / 2 + fb.getAscent();
         String n = String.valueOf(this.slotId);
         g.setColor(TEXT_DIM);
         g.drawString(n, x, base);
         x += fb.stringWidth(n) + 6;
         int warnW = b.alerts != 0 ? 16 : 0;
         g.setFont(this.plain);
         g.setColor(TEXT);
         String t = fit(g.getFontMetrics(), b.text(), w - x - warnW - 2);
         g.drawString(t, x, base);
         if (warnW > 0) {
            int wx = w - warnW;
            int s = 11;
            int top = (h - s) / 2;
            Polygon tri = new Polygon(new int[] {wx + s / 2, wx + s, wx}, new int[] {top, top + s, top + s}, 3);
            g.setColor(b.has(SlotBadge.CAPTCHA) ? DANGER : WARN);
            g.fillPolygon(tri);
            g.setColor(Color.BLACK);
            g.fillRect(wx + s / 2 - 1, top + 3, 2, 4);
            g.fillRect(wx + s / 2 - 1, top + 8, 2, 2);
         }
      } finally {
         g.dispose();
      }
   }

   /** s cut with an ellipsis to fit w px. */
   static String fit(FontMetrics fm, String s, int w) {
      if (w <= 0) {
         return "";
      }

      if (fm.stringWidth(s) <= w) {
         return s;
      }

      String dots = "…";
      int end = s.length();
      while (end > 0 && fm.stringWidth(s.substring(0, end)) + fm.stringWidth(dots) > w) {
         end--;
      }

      return end <= 0 ? "" : s.substring(0, end) + dots;
   }
}
