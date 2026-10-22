package org.microemu.app.ui.swing.logconsole;

import java.awt.Rectangle;
import javax.swing.text.DefaultCaret;

public class LogTextCaret extends DefaultCaret {
   public boolean visibilityAdjustmentEnabled = true;

   @Override
   public void adjustVisibility(Rectangle nloc) {
      if (this.visibilityAdjustmentEnabled) {
         super.adjustVisibility(nloc);
      }
   }

   public void setVisibilityAdjustment(boolean flag) {
      this.visibilityAdjustmentEnabled = flag;
   }
}
