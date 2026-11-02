package org.microemu.app.ui.swing;

/**
 * What the Control Manager shows on a slot's strip (client-ui.md 3.5.2, 3.5.3): drawn by Swing above the game
 * image, never in it. Only the alias the user gave in the manager (or "Slot n" in privacy mode), never an account or
 * character name. Immutable; the manager sends a new one when a field changes.
 */
public final class SlotBadge {
   public enum State {
      /** no account in the slot */
      IDLE,
      LOGGING_IN,
      IN_GAME,
      DISCONNECTED,
      ERROR
   }

   /** alerts, a bit each */
   public static final int CAPTCHA = 1;
   public static final int LOW_HP = 2;
   public static final int STRANGER = 4;

   public final State state;
   public final String alias;
   /** "Rừng nấm (3) K5" or empty */
   public final String place;
   /** 0..100, -1 when unknown */
   public final int hpPct;
   public final int alerts;

   public SlotBadge(State state, String alias, String place, int hpPct, int alerts) {
      this.state = state == null ? State.IDLE : state;
      this.alias = alias == null ? "" : alias;
      this.place = place == null ? "" : place;
      this.hpPct = hpPct;
      this.alerts = alerts;
   }

   public boolean has(int alert) {
      return (this.alerts & alert) != 0;
   }

   /** The strip's text after the dot: alias, place, HP. */
   public String text() {
      StringBuilder sb = new StringBuilder(this.alias);
      if (this.place.length() > 0) {
         sb.append(sb.length() > 0 ? "   " : "").append(this.place);
      }

      if (this.hpPct >= 0 && this.state == State.IN_GAME) {
         sb.append(sb.length() > 0 ? "   " : "").append("HP ").append(this.hpPct).append('%');
      }

      return sb.toString();
   }

   /** The tooltip: state and alerts in words (colour is never the only signal). */
   public String describe() {
      StringBuilder sb = new StringBuilder(stateText(this.state));
      if (this.has(CAPTCHA)) {
         sb.append(", captcha: cần trả lời bằng tay");
      }

      if (this.has(LOW_HP)) {
         sb.append(", HP thấp");
      }

      if (this.has(STRANGER)) {
         sb.append(", người lạ trong map");
      }

      return sb.toString();
   }

   public static String stateText(State s) {
      switch (s) {
         case LOGGING_IN:
            return "Đang đăng nhập";
         case IN_GAME:
            return "Trong game";
         case DISCONNECTED:
            return "Mất kết nối";
         case ERROR:
            return "Lỗi";
         default:
            return "Trống";
      }
   }

   @Override
   public boolean equals(Object o) {
      if (!(o instanceof SlotBadge)) {
         return false;
      }

      SlotBadge b = (SlotBadge)o;
      return b.state == this.state && b.alias.equals(this.alias) && b.place.equals(this.place) && b.hpPct == this.hpPct
         && b.alerts == this.alerts;
   }

   @Override
   public int hashCode() {
      return ((this.state.hashCode() * 31 + this.alias.hashCode()) * 31 + this.place.hashCode()) * 31 + this.hpPct * 7 + this.alerts;
   }
}
