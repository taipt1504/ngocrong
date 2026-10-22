package org.microemu.app;

import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

public final class ScaledDisplayMouseMotionListener implements MouseMotionListener {
   public MenuScaledDisplayListener scaledDisplayListener;
   public int scale;
   public MouseMotionListener targetListener;

   @Override
   public final void mouseMoved(MouseEvent event) {
      this.targetListener.mouseMoved(MenuScaledDisplayListener.scaleMouseEvent(this.scaledDisplayListener, event, this.scale));
   }

   @Override
   public final void mouseDragged(MouseEvent event) {
      this.targetListener.mouseDragged(MenuScaledDisplayListener.scaleMouseEvent(this.scaledDisplayListener, event, this.scale));
   }

   public ScaledDisplayMouseMotionListener(MenuScaledDisplayListener displayListener, int scaleFactor) {
      this.scaledDisplayListener = displayListener;
      this.scale = scaleFactor;
      this.targetListener = this.scaledDisplayListener.main.getActiveDisplayComponent().getMouseMotionListener();
   }
}
