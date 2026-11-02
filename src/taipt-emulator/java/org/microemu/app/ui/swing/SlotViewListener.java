package org.microemu.app.ui.swing;

/**
 * SlotStateListener plus what the user does in the slot grid (client-ui.md 3.5.3). Called on the Swing thread; must
 * return at once.
 */
public interface SlotViewListener extends SlotStateListener {
   /** The user clicked a slot (not a requestFocus from the manager): the manager selects its row. */
   void onFocus(int slot);

   /** The slot is shown large (zoomed) or back in the grid. */
   void onZoom(int slot, boolean zoomed);
}
