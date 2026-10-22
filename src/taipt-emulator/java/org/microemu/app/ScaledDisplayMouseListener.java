package org.microemu.app;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public final class ScaledDisplayMouseListener implements MouseListener {
   public MenuScaledDisplayListener scaledDisplayListener;
   public int scale;
   public MouseListener targetListener;

   @Override
   public final void mousePressed(MouseEvent event) {
      this.targetListener.mousePressed(MenuScaledDisplayListener.scaleMouseEvent(this.scaledDisplayListener, event, this.scale));
   }

   @Override
   public final void mouseClicked(MouseEvent event) {
      this.targetListener.mouseClicked(MenuScaledDisplayListener.scaleMouseEvent(this.scaledDisplayListener, event, this.scale));
   }

   @Override
   public final void mouseExited(MouseEvent event) {
      this.targetListener.mouseExited(MenuScaledDisplayListener.scaleMouseEvent(this.scaledDisplayListener, event, this.scale));
   }

   public ScaledDisplayMouseListener(MenuScaledDisplayListener displayListener, int scaleFactor) {
      this.scaledDisplayListener = displayListener;
      this.scale = scaleFactor;
      this.targetListener = this.scaledDisplayListener.main.getActiveDisplayComponent().getMouseListener();
   }

   @Override
   public final void mouseEntered(MouseEvent event) {
      this.targetListener.mouseEntered(MenuScaledDisplayListener.scaleMouseEvent(this.scaledDisplayListener, event, this.scale));
   }

   @Override
   public final void mouseReleased(MouseEvent event) {
      this.targetListener.mouseReleased(MenuScaledDisplayListener.scaleMouseEvent(this.scaledDisplayListener, event, this.scale));
   }
}
