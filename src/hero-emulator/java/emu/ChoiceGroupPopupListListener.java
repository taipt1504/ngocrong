package emu;

import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;

public final class ChoiceGroupPopupListListener implements CommandListener {
   public final ChoiceGroup choiceGroup;

   public ChoiceGroupPopupListListener(ChoiceGroup group) {
      this.choiceGroup = group;
   }

   @Override
   public final void commandAction(Command command, Displayable displayable) {
      List list = (List)displayable;
      this.choiceGroup.setSelectedIndex(list.getSelectedIndex(), true);

      try {
         this.choiceGroup.getOwner().currentDisplay.setCurrent(this.choiceGroup.getOwner());
         ((Form)this.choiceGroup.getOwner()).fireItemStateListener();
         this.choiceGroup.repaint();
      } catch (NullPointerException nullpointerexception) {
      }
   }
}
