package javax.microedition.lcdui;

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
