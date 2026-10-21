package javax.microedition.lcdui;

import emu.StringComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.ListUI;

public class List extends Screen implements Choice {
   public static final Command SELECT_COMMAND = new Command("", 1, 0);
   public ChoiceGroup choiceGroup;
   public Command selCommand;
   public int initialPressedItem;

   @Override
   public void setFont(int elementNum, Font font) {
      this.choiceGroup.setFont(elementNum, font);
   }

   @Override
   public String getString(int elementNum) {
      return this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI")
         ? ((ListUI)this.ui).getString(elementNum)
         : this.choiceGroup.getString(elementNum);
   }

   @Override
   public void setSelectedIndex(int elementNum, boolean selected) {
      this.choiceGroup.setSelectedIndex(elementNum, selected);
   }

   @Override
   public void deleteAll() {
      this.choiceGroup.deleteAll();
   }

   @Override
   public boolean isSelected(int elementNum) {
      return this.choiceGroup.isSelected(elementNum);
   }

   @Override
   public int getSelectedIndex() {
      return this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI")
         ? ((ListUI)this.ui).getSelectedIndex()
         : this.choiceGroup.getSelectedIndex();
   }

   @Override
   public int getFitPolicy() {
      return this.choiceGroup.getFitPolicy();
   }

   public List(String screenTitle, int listType, String[] stringElements, Image[] imageElements) {
      super(screenTitle);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createListUI(this));
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI")) {
         for (int i = 0; i < stringElements.length; i++) {
            if (imageElements == null) {
               this.append(stringElements[i], (Image)null);
            } else {
               this.append(stringElements[i], imageElements[i]);
            }
         }

         this.choiceGroup = new ChoiceGroup((String)null, listType, stringElements, imageElements, false);
      } else if (listType == 3) {
         this.choiceGroup = new ChoiceGroup((String)null, 3, stringElements, imageElements, false);

         for (int j = 0; j < this.size(); j++) {
            this.set(j, this.getString(j), (Image)null);
         }
      } else {
         this.choiceGroup = new ChoiceGroup((String)null, listType, stringElements, imageElements);
      }

      this.choiceGroup.setOwner(this);
      this.choiceGroup.setFocus(true);
      this.selCommand = SELECT_COMMAND;
      this.initialPressedItem = -1;
   }

   @Override
   public void pointerReleased(int x, int y) throws Throwable {
      Ticker ticker;
      if ((ticker = this.getTicker()) != null) {
         y -= ticker.getHeight();
      }

      StringComponent stringcomponent = new StringComponent(this.getTitle());
      y -= stringcomponent.getHeight();
      y--;
      if (y >= 0
         && y < this.viewPortHeight
         && this.choiceGroup.choiceType == 3
         && (x = this.choiceGroup.getItemIndexAt(x, y + this.viewPortY)) != -1
         && x == this.initialPressedItem
         && super.getCommandListener() != null
         && this.choiceGroup.choiceType == 3) {
         super.getCommandListener().commandAction(SELECT_COMMAND, this);
      }
   }

   @Override
   public int paintContent(Graphics g) {
      return this.choiceGroup.paint(g);
   }

   public List(String screenTitle, int listType) {
      super(screenTitle);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createListUI(this));
      if (listType != 3 && listType != 2 && listType != 1) {
         throw new IllegalArgumentException("Illegal list type");
      }

      if (listType == 3) {
         this.choiceGroup = new ChoiceGroup((String)null, 3, false);
      } else {
         this.choiceGroup = new ChoiceGroup((String)null, listType);
      }

      this.choiceGroup.setOwner(this);
      this.choiceGroup.setFocus(true);
      this.selCommand = SELECT_COMMAND;
      this.initialPressedItem = -1;
   }

   @Override
   public Image getImage(int elementNum) {
      return this.choiceGroup.getImage(elementNum);
   }

   @Override
   public void delete(int elementNum) {
      this.choiceGroup.delete(elementNum);
   }

   @Override
   public Font getFont(int elementNum) {
      return this.choiceGroup.getFont(elementNum);
   }

   @Override
   public void set(int elementNum, String stringPart, Image imagePart) {
      this.choiceGroup.set(elementNum, stringPart, imagePart);
   }

   @Override
   public void setTicker(Ticker newTicker) {
      super.setTicker(newTicker);
   }

   @Override
   public void setTitle(String s) {
      super.setTitle(s);
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom) {
      int i;
      return (i = this.choiceGroup.traverse(gameKeyCode, top, bottom, true)) == Integer.MAX_VALUE ? 0 : i;
   }

   @Override
   public void keyPressed(int keyCode) throws Throwable {
      if (Display.getGameAction(keyCode) == 8 && this.choiceGroup.select() && super.getCommandListener() != null && this.choiceGroup.choiceType == 3) {
         super.getCommandListener().commandAction(this.selCommand, this);
      } else {
         super.keyPressed(keyCode);
      }
   }

   @Override
   public int append(String stringPart, Image imagePart) {
      return this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI")
         ? ((ListUI)this.ui).append(stringPart, imagePart)
         : this.choiceGroup.append(stringPart, imagePart);
   }

   @Override
   public void setFitPolicy(int policy) {
      this.choiceGroup.setFitPolicy(policy);
   }

   @Override
   public void pointerPressed(int x, int y) {
      Ticker ticker;
      if ((ticker = this.getTicker()) != null) {
         y -= ticker.getHeight();
      }

      StringComponent stringcomponent = new StringComponent(this.getTitle());
      y -= stringcomponent.getHeight();
      y--;
      if (y >= 0 && y < this.viewPortHeight && (x = this.choiceGroup.getItemIndexAt(x, y + this.viewPortY)) != -1) {
         if (this.choiceGroup.choiceType == 2) {
            this.setSelectedIndex(x, !this.isSelected(x));
         } else {
            this.setSelectedIndex(x, true);
         }

         this.initialPressedItem = x;
      }
   }

   @Override
   public void removeCommand(Command cmd) {
      super.removeCommand(cmd);
   }

   @Override
   public void showNotify() {
      super.showNotify();
      if (!this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI")) {
         int i = this.getSelectedIndex();
         int j;
         int k = j = this.choiceGroup.getHeightToItem(i);
         if (i >= 0) {
            k = j + this.choiceGroup.getItemHeight(i);
         }

         if (this.viewPortY > j) {
            this.viewPortY = j;
            return;
         }

         if (this.viewPortY + this.viewPortHeight < k) {
            this.viewPortY = k - this.viewPortHeight;
         }
      }
   }

   @Override
   public void insert(int elementNum, String stringPart, Image imagePart) {
      this.choiceGroup.insert(elementNum, stringPart, imagePart);
   }

   @Override
   public void setSelectedFlags(boolean[] selectedArray) {
      this.choiceGroup.setSelectedFlags(selectedArray);
   }

   @Override
   public int size() {
      return this.choiceGroup.size();
   }

   @Override
   public int getSelectedFlags(boolean[] selectedArray_return) {
      return this.choiceGroup.getSelectedFlags(selectedArray_return);
   }

   public void setSelectCommand(Command command) {
      this.selCommand = command;
      ((ListUI)this.ui).setSelectCommand(command);
   }
}
