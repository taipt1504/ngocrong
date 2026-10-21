package emu;

import java.awt.Container;
import java.awt.event.KeyEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import javax.swing.JComponent;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.SwingDisplayComponent;

public final class SlotMouseWheelListener implements MouseWheelListener {
   public final SwingDisplayComponent displayComponent;

   @Override
   public final void mouseWheelMoved(MouseWheelEvent event) {
      if (this.displayComponent != null) {
         int i = event.getWheelRotation() > 0 ? 40 : 38;
         JComponent jcomponent = SwingDisplayComponent.getDeviceComponent(this.displayComponent) != null
            ? SwingDisplayComponent.getDeviceComponent(this.displayComponent)
            : this.displayComponent;
         if (jcomponent != null) {
            KeyEvent keyevent = new KeyEvent(jcomponent, 401, System.currentTimeMillis(), 0, i, '\uffff');
            KeyEvent keyevent1 = new KeyEvent(jcomponent, 402, System.currentTimeMillis(), 0, i, '\uffff');
            if (SwingDisplayComponent.getDeviceComponent(this.displayComponent) != null) {
               SwingDisplayComponent.getDeviceComponent(this.displayComponent).keyPressed(keyevent);
               SwingDisplayComponent.getDeviceComponent(this.displayComponent).keyReleased(keyevent1);
            } else {
               Container container = this.displayComponent.getParent();

               while (container != null && !(container instanceof EmulatorSlotPanel)) {
                  container = container.getParent();
               }

               if (container instanceof EmulatorSlotPanel) {
                  EmulatorSlotPanel emulatorslotpanel = (EmulatorSlotPanel)container;
                  emulatorslotpanel.handleKeyEvent(keyevent, true);
                  emulatorslotpanel.handleKeyEvent(keyevent1, false);
               }
            }
         }
      }
   }

   public SlotMouseWheelListener(SwingDisplayComponent component) {
      this.displayComponent = component;
   }
}
