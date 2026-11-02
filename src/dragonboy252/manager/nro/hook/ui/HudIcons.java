package nro.hook.ui;

/**
 * Draws a game icon (SmallImage) centred at (cx, cy) for the HUD widgets, which never touch game classes themselves.
 * In game, Hud passes the buff icons the stock buff row would draw in the same frame (same ids, same loads) and the
 * head only once loaded, so no icon request is added; the offline harness passes null and the widgets draw a
 * placeholder.
 */
public interface HudIcons {
   void icon(int id, int cx, int cy);
}
