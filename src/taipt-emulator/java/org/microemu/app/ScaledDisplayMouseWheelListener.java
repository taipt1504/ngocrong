package org.microemu.app;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

public final class ScaledDisplayMouseWheelListener implements MouseWheelListener {
   public MenuScaledDisplayListener scaledDisplayListener;
   public int scale;
   public MouseWheelListener targetListener;

   public ScaledDisplayMouseWheelListener(MenuScaledDisplayListener displayListener, int scaleFactor) {
      this.scaledDisplayListener = displayListener;
      this.scale = scaleFactor;
      this.targetListener = this.scaledDisplayListener.main.getActiveDisplayComponent().getMouseWheelListener();
   }

   @Override
   public final void mouseWheelMoved(MouseWheelEvent event) {
      event = MenuScaledDisplayListener.scaleMouseWheelEvent(this.scaledDisplayListener, event, this.scale);
      this.targetListener.mouseWheelMoved(event);
   }
}
