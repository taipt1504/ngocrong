package org.microemu.app.ui.swing;

/**
 * The emulator's slot grid as the Control Manager drives it (client-ui.md 3.5.3). Any thread may call; the emulator
 * moves the work onto the Swing thread itself. Called on change, never on a timer.
 */
public interface SlotView {
   /** The slot's status strip; null clears it back to the plain tab title. */
   void setBadge(int slot, SlotBadge badge);

   /** Makes the slot the active one (keys go there); bringToFront also raises the emulator window (captcha, "Mở slot"). */
   void requestFocus(int slot, boolean bringToFront);

   /** "Mịn": scaled slots drawn with bilinear at every size, not only when shrunk (client-ui.md 3.1.1); at once, all slots. */
   void setDisplay(boolean smooth);

   /** Shows the slot large with the others in a strip beside it (slot <= 0: back to the grid). */
   void setZoom(int slot);

   /** Captcha blink: false keeps the red frame still (the manager's "Giảm chuyển động"). */
   void setMotion(boolean motion);
}
