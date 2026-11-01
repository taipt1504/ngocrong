package nro.hook.ui;

/**
 * The display-only waits, cut (docs/design/client-ui.md 3.3.3). Each is a frame count the stock client waits for
 * nothing but the screen; every wait that paces packets or waits on the server is kept as it is (requestIcon every
 * 2 frames, the splash, Info, PopUpYesNo, InfoDlg.showWait, loadMapStep). Default behaviour, not a setting (R5).
 */
public final class UiWaits {
   /** Menu: a tap waited 10 frames before the item ran (a key waits 2); now 2, enough to see the pick and stop a tap going through. */
   public static final int MENU_TAP = 2;
   /** ChatPopup.performDelay: 10 frames of an NPC's popup ignoring input; now 4 (160 ms), still against a tap going through. */
   public static final int CHAT_POPUP = 4;
   /** Panel.timeShow on show: the panel could not close for 20 frames (800 ms); now 4. */
   public static final int PANEL_LOCK = 4;
   /**
    * The panel slide's gain: stock (cmtoX - cmx) << 2 with the >> 3 step moves half the way a frame (5 frames for a
    * 176 panel); 7 moves 7/8 of it, so any slide up to 5 000 logical px is done within 3 frames, still easing out.
    */
   public static final int SLIDE_GAIN = 7;

   private UiWaits() {
   }
}
