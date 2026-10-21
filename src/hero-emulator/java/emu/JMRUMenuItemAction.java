package emu;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import org.microemu.app.ui.swing.JMRUMenu;
import org.microemu.app.ui.swing.JMRUMenuActionEvent;

public final class JMRUMenuItemAction extends AbstractAction {
   public final JMRUMenu menu;
   public final Object sourceItem;
   public Object item;

   public JMRUMenuItemAction(JMRUMenu mruMenu, String label, Object value) {
      super(label);
      this.menu = mruMenu;
      this.sourceItem = value;
      this.item = this.sourceItem;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      this.menu.fireActionPerformed(new JMRUMenuActionEvent(this.item, event));
   }
}
