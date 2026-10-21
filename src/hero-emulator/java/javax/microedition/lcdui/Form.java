package javax.microedition.lcdui;

import emu.StringComponent;
import java.util.Vector;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.FormUI;

public class Form extends Screen {
   public Item[] items = new Item[4];
   public int numOfItems = 0;
   public ItemStateListener itemStateListener = null;
   public int focusItemIndex;

   public int getTopVisibleIndex(int top) {
      int i = 0;

      for (int j = 0; j < this.numOfItems; j++) {
         if ((i += this.items[j].getHeight()) >= top) {
            return j;
         }
      }

      return this.numOfItems - 1;
   }

   public int append(Item item) {
      this.verifyItem(item);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).append(item);
      }

      if (this.numOfItems + 1 >= this.items.length) {
         Item[] aitem = new Item[this.numOfItems + 4];
         System.arraycopy(this.items, 0, aitem, 0, this.numOfItems);
         this.items = aitem;
      }

      this.items[this.numOfItems] = item;
      this.numOfItems++;
      this.repaint();
      return this.numOfItems - 1;
   }

   public int append(Image img) {
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).append(new ImageItem((String)null, img, 0, (String)null));
      }

      return this.append(new ImageItem((String)null, img, 0, (String)null));
   }

   @Override
   public void hideNotify() {
      super.hideNotify();

      for (int i = 0; i < this.numOfItems; i++) {
         if (this.items[i].isFocusable() && this.items[i].hasFocus()) {
            this.items[i].setFocus(false);
            this.focusItemIndex = -2;
            return;
         }
      }
   }

   public void set(int itemNum, Item item) {
      this.verifyItemNum(itemNum);
      this.verifyItem(item);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).set(itemNum, item);
      }

      this.items[itemNum].setOwner((Screen)null);
      this.items[itemNum] = item;
      this.items[itemNum].setOwner(this);
      this.repaint();
   }

   public void fireItemStateListener() {
      if (this.focusItemIndex >= 0 && this.focusItemIndex < this.items.length) {
         this.fireItemStateListener(this.items[this.focusItemIndex]);
      }
   }

   public Form(String formTitle, Item[] formItems) {
      this(formTitle);
      if (formItems != null) {
         this.items = new Item[formItems.length];
         System.arraycopy(formItems, 0, this.items, 0, formItems.length);
         this.numOfItems = this.items.length;

         for (int i = 0; i < this.numOfItems; i++) {
            this.verifyItem(this.items[i]);
         }
      }
   }

   public int size() {
      return this.numOfItems;
   }

   public Form(String formTitle) {
      super(formTitle);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createFormUI(this));
      this.focusItemIndex = -2;
   }

   @Override
   public int getHeight() {
      return super.getHeight();
   }

   public Item get(int itemNum) {
      this.verifyItemNum(itemNum);
      return this.items[itemNum];
   }

   public void fireItemStateListener(Item item) {
      if (this.itemStateListener != null) {
         this.itemStateListener.itemStateChanged(item);
      }
   }

   public void verifyItemNum(int itemNum) {
      if (itemNum < 0 || itemNum >= this.numOfItems) {
         throw new IndexOutOfBoundsException("item number is outside range of Form");
      }
   }

   public void verifyItem(Item item) {
      if (item == null) {
         throw new NullPointerException("item is null");
      }

      if (item.getOwner() != null) {
         throw new IllegalStateException("item is already owned");
      }

      item.setOwner(this);
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom) {
      if (this.numOfItems == 0) {
         return 0;
      }

      if (gameKeyCode == 1) {
         int j = this.getTopVisibleIndex(top);
         int i;
         int k;
         if (this.focusItemIndex == -1) {
            i = j;
            k = this.getHeightToItem(j);
            k = this.items[j].traverse(gameKeyCode, top - k, bottom - k, false);
         } else {
            i = this.focusItemIndex;
            k = this.getHeightToItem(i);
            k = this.items[i].traverse(gameKeyCode, top - k, bottom - k, true);
         }

         if (k != Integer.MAX_VALUE) {
            if (this.focusItemIndex == -1 && this.items[i].isFocusable()) {
               this.items[i].setFocus(true);
               this.focusItemIndex = i;
            }

            return k;
         }

         if (i > 0) {
            i--;

            while (i >= j) {
               if (this.items[i].isFocusable()) {
                  if (this.focusItemIndex != -1) {
                     this.items[this.focusItemIndex].setFocus(false);
                  }

                  this.items[i].setFocus(true);
                  this.focusItemIndex = i;
                  k = this.getHeightToItem(i);
                  if ((k = this.items[i].traverse(gameKeyCode, top - k, bottom - k, false)) == Integer.MAX_VALUE) {
                     return 0;
                  }

                  return k;
               }

               i--;
            }

            k = this.getHeightToItem(j);
            if ((k = this.items[j].traverse(gameKeyCode, top - k, bottom - k, false)) != Integer.MAX_VALUE) {
               j = this.getTopVisibleIndex(bottom + k);
               if (this.focusItemIndex != -1 && this.focusItemIndex > j) {
                  this.items[this.focusItemIndex].setFocus(false);
                  this.focusItemIndex = -1;
               }

               return k;
            }
         }
      }

      if (gameKeyCode == 6) {
         int j1 = this.getBottomVisibleIndex(bottom);
         int l;
         int i1;
         if (this.focusItemIndex == -1) {
            i1 = j1;
            l = this.getHeightToItem(j1);
            l = this.items[j1].traverse(gameKeyCode, top - l, bottom - l, false);
         } else {
            i1 = this.focusItemIndex;
            l = this.getHeightToItem(i1);
            l = this.items[i1].traverse(gameKeyCode, top - l, bottom - l, true);
         }

         if (l != Integer.MAX_VALUE) {
            if (this.focusItemIndex == -1 && this.items[i1].isFocusable()) {
               this.items[i1].setFocus(true);
               this.focusItemIndex = i1;
            }

            return l;
         }

         if (i1 < this.numOfItems - 1) {
            i1++;

            while (i1 <= j1) {
               if (this.items[i1].isFocusable()) {
                  if (this.focusItemIndex != -1) {
                     this.items[this.focusItemIndex].setFocus(false);
                  }

                  this.items[i1].setFocus(true);
                  this.focusItemIndex = i1;
                  l = this.getHeightToItem(i1);
                  if ((l = this.items[i1].traverse(gameKeyCode, top - l, bottom - l, false)) == Integer.MAX_VALUE) {
                     return 0;
                  }

                  return l;
               }

               i1++;
            }

            l = this.getHeightToItem(j1);
            if ((l = this.items[j1].traverse(gameKeyCode, top - l, bottom - l, false)) != Integer.MAX_VALUE) {
               j1 = this.getTopVisibleIndex(top + l);
               if (this.focusItemIndex != -1 && this.focusItemIndex < j1) {
                  this.items[this.focusItemIndex].setFocus(false);
                  this.focusItemIndex = -1;
               }

               return l;
            }
         }
      }

      return 0;
   }

   @Override
   public void showNotify() {
      super.showNotify();
      if (this.focusItemIndex == -2) {
         this.focusItemIndex = -1;

         for (int i = 0; i < this.numOfItems; i++) {
            if (this.items[i].isFocusable()) {
               this.items[i].setFocus(true);
               this.focusItemIndex = i;
               break;
            }
         }
      }

      if (this.focusItemIndex >= 0) {
         int k;
         int j = (k = this.getHeightToItem(this.focusItemIndex)) + this.items[this.focusItemIndex].getHeight();
         if (this.viewPortY > k) {
            this.viewPortY = k;
         } else if (this.viewPortY + this.viewPortHeight < j) {
            this.viewPortY = j - this.viewPortHeight;
         }
      }
   }

   public void insert(int itemNum, Item item) {
      if (itemNum != this.numOfItems) {
         this.verifyItemNum(itemNum);
      }

      this.verifyItem(item);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).insert(itemNum, item);
      }

      if (this.numOfItems + 1 == this.items.length) {
         Item[] aitem = new Item[this.numOfItems + 4];
         System.arraycopy(this.items, 0, aitem, 0, this.numOfItems);
         this.items = aitem;
      }

      Item[] aitem1 = this.items;
      System.arraycopy(aitem1, itemNum, aitem1, itemNum + 1, this.numOfItems - itemNum);
      this.items[itemNum] = item;
      this.items[itemNum].setOwner(this);
      this.numOfItems++;
      this.repaint();
   }

   public int getHeightToItem(int itemIndex) {
      int i = 0;

      for (int j = 0; j < itemIndex; j++) {
         i += this.items[j].getHeight();
      }

      return i;
   }

   public void setItemStateListener(ItemStateListener iListener) {
      this.itemStateListener = iListener;
   }

   @Override
   public int getWidth() {
      return super.getWidth();
   }

   @Override
   public Vector getCommands() {
      Vector vector = super.getCommands();
      if (this.focusItemIndex < 0) {
         return vector;
      }

      Item item;
      Vector vector1;
      if ((vector1 = (item = this.items[this.focusItemIndex]).commands).isEmpty()) {
         return vector;
      }

      Vector vector2 = new Vector();

      for (int i = 0; i < vector.size(); i++) {
         vector2.add(vector.elementAt(i));
      }

      for (int j = 0; j < vector1.size(); j++) {
         Command command = ((Command)vector1.elementAt(j)).getItemCommand(item);
         vector2.add(command);
      }

      return vector2;
   }

   public void delete(int itemNum) {
      this.verifyItemNum(itemNum);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).delete(itemNum);
      }

      this.items[itemNum].setOwner((Screen)null);
      System.arraycopy(this.items, itemNum + 1, this.items, itemNum, this.numOfItems - itemNum - 1);
      this.numOfItems--;
      this.repaint();
   }

   @Override
   public void pointerPressed(int x, int y) {
      int i = 0;
      if (this.getTicker() != null) {
         i += this.getTicker().getHeight();
      }

      if (this.getTitle() != null && !this.getTitle().isEmpty()) {
         StringComponent stringcomponent = new StringComponent(this.getTitle());
         i += stringcomponent.getHeight() + 1;
      }

      int i1 = y - i + this.viewPortY;
      if (i1 >= 0) {
         int j = 0;

         for (int k = 0; k < this.numOfItems; k++) {
            Item item = this.items[k];
            int l = item.getHeight();
            if (i1 >= j && i1 < j + l) {
               if (item.isFocusable() && this.focusItemIndex != k) {
                  if (this.focusItemIndex >= 0 && this.focusItemIndex < this.numOfItems) {
                     this.items[this.focusItemIndex].setFocus(false);
                  }

                  item.setFocus(true);
                  this.focusItemIndex = k;
                  this.fireItemStateListener();
                  this.repaint();
               }

               item.pointerPressed(x, i1 - j);
               break;
            }

            j += l;
         }
      }
   }

   public int append(String str) {
      if (str == null) {
         throw new NullPointerException();
      }

      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).append(new StringItem((String)null, str));
      }

      return this.append(new StringItem((String)null, str));
   }

   @Override
   public int paintContent(Graphics g) {
      int i = 0;

      for (int j = 0; j < this.numOfItems; j++) {
         int k = this.items[j].paint(g);
         g.translate(0, k);
         i += k;
      }

      g.translate(0, -i);
      return i;
   }

   @Override
   public void keyPressed(int keyCode) throws Throwable {
      if (this.focusItemIndex != -1) {
         if (Display.getGameAction(keyCode) == 8) {
            this.items[this.focusItemIndex].select();
            this.fireItemStateListener();
         } else {
            this.items[this.focusItemIndex].keyPressed(keyCode);
         }
      }

      super.keyPressed(keyCode);
   }

   public int getBottomVisibleIndex(int bottom) {
      int i = 0;

      for (int j = 0; j < this.numOfItems; j++) {
         if ((i += this.items[j].getHeight()) > bottom) {
            return j;
         }
      }

      return this.numOfItems - 1;
   }

   public void deleteAll() {
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).deleteAll();
      }

      for (int i = 0; i < this.numOfItems; i++) {
         this.items[i].setOwner((Screen)null);
      }

      this.numOfItems = 0;
      this.repaint();
   }
}
