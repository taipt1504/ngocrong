package org.microemu;

import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;

public interface DisplayComponent {
   void addDisplayRepaintListener(DisplayRepaintListener l);

   void removeDisplayRepaintListener(DisplayRepaintListener l);

   MutableImage getDisplayImage();

   void repaintRequest(int x, int y, int width, int height);
}
