package org.microemu.app.ui.swing;

import java.awt.event.ActionEvent;

public class JMRUMenuActionEvent extends ActionEvent {
   public Object sourceMRU;

   public Object getSourceMRU() {
      return this.sourceMRU;
   }

   public JMRUMenuActionEvent(Object obj, ActionEvent event2) {
      super(event2.getSource(), event2.getID(), event2.getActionCommand(), event2.getWhen(), event2.getModifiers());
      this.sourceMRU = obj;
   }
}
