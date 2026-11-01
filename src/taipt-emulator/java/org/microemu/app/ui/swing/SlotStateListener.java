package org.microemu.app.ui.swing;

/**
 * Slot changes pushed to the Control Manager (docs/design/control-manager.md 2.2), so it never has to read the slot
 * list on the Swing thread. Called on the Swing thread; an implementation must return at once (no locks, no I/O).
 * client-ui.md phase 4 extends this into SlotViewListener.
 */
public interface SlotStateListener {
   /** The slot's state changed, or it was just created (EMPTY); loader is the slot's current MIDlet class loader. */
   void onState(int slot, EmulatorSlotPanel.State state, ClassLoader loader);

   /** The slot became visible or hidden on screen (tab switch, grid, window minimised). */
   void onVisibility(int slot, boolean shown);

   /** The slot's tab was removed. */
   void onRemoved(int slot);
}
