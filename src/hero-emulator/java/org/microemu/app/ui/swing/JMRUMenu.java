package org.microemu.app.ui.swing;

import emu.JMRUMenuItemAction;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import org.microemu.app.util.MRUListListener;

public class JMRUMenu extends JMenu implements MRUListListener {
   public static Class class$java$awt$event$ActionListener;

   @Override
   public void listItemChanged(Object item) {
      String s = item.toString();

      for (int i = 0; i < this.getItemCount(); i++) {
         if (this.getItem(i).getText().equals(s)) {
            this.remove(i);
            break;
         }
      }

      JMRUMenuItemAction jmrumenuitemaction = new JMRUMenuItemAction(this, s, item);
      JMenuItem jmenuitem = new JMenuItem(jmrumenuitemaction);
      this.insert(jmenuitem, 0);
   }

   @Override
   public void fireActionPerformed(ActionEvent event) {
      Object[] aobject;
      for (int i = (aobject = this.listenerList.getListenerList()).length - 2; i >= 0; i -= 2) {
         try {
            if (aobject[i]
               == (
                  class$java$awt$event$ActionListener == null
                     ? (class$java$awt$event$ActionListener = class$("java.awt.event.ActionListener"))
                     : class$java$awt$event$ActionListener
               )) {
               ((ActionListener)aobject[i + 1]).actionPerformed(event);
            }
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }
      }
   }

   public JMRUMenu(String title) {
      super(title);
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
