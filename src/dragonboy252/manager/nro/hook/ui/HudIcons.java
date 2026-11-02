package nro.hook.ui;

/**
 * Draws a game icon (SmallImage) centred at (cx, cy) for the HUD widgets, which never touch game classes themselves.
 * In game, Hud passes one that draws only icons the stock client draws in the same frame (buffs, head), so no icon
 * request is added; the offline harness passes null and the widgets draw a placeholder.
 */
public interface HudIcons {
   void icon(int id, int cx, int cy);
}
