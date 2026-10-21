package javax.microedition.lcdui;

import emu.ChoiceGroupPopupListListener;
import emu.ChoiceGroup_ChoiceItem;
import java.io.IOException;

public class ChoiceGroup extends Item implements Choice {
   public static byte[] multiOff = new byte[]{
      -119,
      80,
      78,
      71,
      13,
      10,
      26,
      10,
      0,
      0,
      0,
      13,
      73,
      72,
      68,
      82,
      0,
      0,
      0,
      10,
      0,
      0,
      0,
      11,
      2,
      3,
      0,
      0,
      0,
      59,
      0,
      -12,
      -117,
      0,
      0,
      0,
      6,
      80,
      76,
      84,
      69,
      -1,
      -1,
      -1,
      -69,
      -69,
      -69,
      -57,
      75,
      -33,
      -8,
      0,
      0,
      0,
      30,
      73,
      68,
      65,
      84,
      120,
      -38,
      99,
      96,
      96,
      96,
      96,
      12,
      101,
      -8,
      -51,
      -32,
      -64,
      32,
      -64,
      -60,
      -64,
      -64,
      -128,
      11,
      51,
      -122,
      50,
      -4,
      6,
      0,
      63,
      116,
      3,
      1,
      53,
      -108,
      39,
      -26,
      0,
      0,
      0,
      0,
      73,
      69,
      78,
      68,
      -82,
      66,
      96,
      -126
   };
   public static byte[] multiOn = new byte[]{
      -119,
      80,
      78,
      71,
      13,
      10,
      26,
      10,
      0,
      0,
      0,
      13,
      73,
      72,
      68,
      82,
      0,
      0,
      0,
      10,
      0,
      0,
      0,
      11,
      2,
      3,
      0,
      0,
      0,
      59,
      0,
      -12,
      -117,
      0,
      0,
      0,
      12,
      80,
      76,
      84,
      69,
      -1,
      -1,
      -1,
      -69,
      -69,
      -69,
      106,
      106,
      106,
      2,
      2,
      2,
      106,
      -103,
      14,
      -47,
      0,
      0,
      0,
      53,
      73,
      68,
      65,
      84,
      120,
      -38,
      99,
      96,
      96,
      124,
      -64,
      -16,
      -1,
      -77,
      3,
      -45,
      65,
      -111,
      15,
      76,
      12,
      108,
      12,
      76,
      12,
      -4,
      12,
      76,
      12,
      18,
      12,
      76,
      -68,
      127,
      24,
      -104,
      126,
      45,
      96,
      96,
      -7,
      -11,
      -109,
      -127,
      -23,
      -65,
      3,
      3,
      -29,
      127,
      -122,
      -113,
      0,
      5,
      37,
      12,
      -34,
      1,
      -99,
      -83,
      100,
      0,
      0,
      0,
      0,
      73,
      69,
      78,
      68,
      -82,
      66,
      96,
      -126
   };
   public static byte[] radioOff = new byte[]{
      -119,
      80,
      78,
      71,
      13,
      10,
      26,
      10,
      0,
      0,
      0,
      13,
      73,
      72,
      68,
      82,
      0,
      0,
      0,
      11,
      0,
      0,
      0,
      11,
      2,
      3,
      0,
      0,
      0,
      -44,
      -62,
      -97,
      -75,
      0,
      0,
      0,
      9,
      80,
      76,
      84,
      69,
      -1,
      -1,
      -1,
      -69,
      -69,
      -69,
      106,
      106,
      106,
      -44,
      13,
      -1,
      -24,
      0,
      0,
      0,
      42,
      73,
      68,
      65,
      84,
      120,
      -38,
      99,
      96,
      90,
      -59,
      -64,
      32,
      -63,
      48,
      -127,
      65,
      -127,
      65,
      -127,
      41,
      -127,
      -31,
      5,
      19,
      3,
      3,
      3,
      50,
      102,
      80,
      96,
      80,
      96,
      -6,
      -63,
      80,
      -64,
      -64,
      -76,
      -118,
      1,
      0,
      113,
      24,
      5,
      61,
      73,
      -68,
      -100,
      98,
      0,
      0,
      0,
      0,
      73,
      69,
      78,
      68,
      -82,
      66,
      96,
      -126
   };
   public static byte[] radioOn = new byte[]{
      -119,
      80,
      78,
      71,
      13,
      10,
      26,
      10,
      0,
      0,
      0,
      13,
      73,
      72,
      68,
      82,
      0,
      0,
      0,
      11,
      0,
      0,
      0,
      11,
      2,
      3,
      0,
      0,
      0,
      -44,
      -62,
      -97,
      -75,
      0,
      0,
      0,
      12,
      80,
      76,
      84,
      69,
      -1,
      -1,
      -1,
      -69,
      -69,
      -69,
      106,
      106,
      106,
      2,
      2,
      2,
      106,
      -103,
      14,
      -47,
      0,
      0,
      0,
      50,
      73,
      68,
      65,
      84,
      120,
      -38,
      5,
      -63,
      65,
      13,
      0,
      32,
      12,
      4,
      -63,
      -19,
      -11,
      -117,
      1,
      18,
      68,
      -100,
      10,
      52,
      19,
      94,
      72,
      64,
      17,
      101,
      -122,
      44,
      -44,
      -29,
      98,
      -52,
      89,
      77,
      -102,
      40,
      2,
      85,
      -95,
      -73,
      -63,
      -104,
      -63,
      37,
      -117,
      15,
      -40,
      119,
      10,
      41,
      78,
      26,
      -79,
      59,
      0,
      0,
      0,
      0,
      73,
      69,
      78,
      68,
      -82,
      66,
      96,
      -126
   };
   public static final Image imgMultiOff;
   public static final Image imgMultiOn;
   public static final Image imgRadioOff;
   public static final Image imgRadioOn;
   public int choiceType;
   public int highlightedItemIndex;
   public int numOfItems;
   public List popupList;
   public ChoiceGroup_ChoiceItem[] items = new ChoiceGroup_ChoiceItem[4];
   public int fitPolicy;

   @Override
   public void repaint() {
      if (this.choiceType == 4) {
         this.popupList.repaint();
      }

      super.repaint();
   }

   static {
      try {
         imgMultiOff = Image.createImage(multiOff, 0, multiOff.length);
      } catch (IOException ioexception3) {
         throw new RuntimeException(ioexception3);
      }

      try {
         imgMultiOn = Image.createImage(multiOn, 0, multiOn.length);
      } catch (IOException ioexception2) {
         throw new RuntimeException(ioexception2);
      }

      try {
         imgRadioOff = Image.createImage(radioOff, 0, radioOff.length);
      } catch (IOException ioexception1) {
         throw new RuntimeException(ioexception1);
      }

      try {
         imgRadioOn = Image.createImage(radioOn, 0, radioOn.length);
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception);
      }
   }

   @Override
   public boolean isFocusable() {
      return true;
   }

   public static Image access$200() {
      return imgMultiOn;
   }

   @Override
   public void setFont(int itemNum, Font font) {
      if (itemNum >= 0 && itemNum < this.numOfItems) {
         ChoiceGroup_ChoiceItem choicegroup_choiceitem = this.items[itemNum];
         if (font == null) {
            throw new NullPointerException();
         }

         if (font.getHeight() == choicegroup_choiceitem.font.getHeight()) {
            choicegroup_choiceitem.font = font;
         }

         if (this.choiceType == 4) {
            this.popupList.setFont(itemNum, font);
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public int size() {
      return this.numOfItems;
   }

   public int getItemIndexAt(int x, int y) {
      super.getHeight();
      x = 0;

      for (int i = 0; i < this.numOfItems; i++) {
         x += this.items[i].getHeight();
         if (y < x) {
            return i;
         }
      }

      return -1;
   }

   public ChoiceGroup(String label, int type, String[] stringElements, Image[] imageElements, boolean validateChoiceType) {
      this(label, type, validateChoiceType);

      for (int i = 0; i < stringElements.length; i++) {
         if (imageElements == null) {
            this.append(stringElements[i], (Image)null);
         } else {
            this.append(stringElements[i], imageElements[i]);
         }
      }
   }

   @Override
   public void set(int elementNum, String stringPart, Image imagePart) {
      if (elementNum < 0 || elementNum >= this.numOfItems) {
         throw new IndexOutOfBoundsException();
      }

      if (imagePart != null && imagePart.isMutable()) {
         throw new IllegalArgumentException();
      }

      if (stringPart == null) {
         throw new NullPointerException();
      }

      this.items[elementNum].setText(stringPart);
      this.items[elementNum].setImage(imagePart);
      if (this.choiceType == 4) {
         this.popupList.set(elementNum, stringPart, imagePart);
      }

      this.repaint();
   }

   @Override
   public boolean isSelected(int elementNum) {
      if (elementNum >= 0 && elementNum < this.numOfItems) {
         return this.items[elementNum].selected;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getItemHeight(int itemIndex) {
      return this.items[itemIndex].getHeight();
   }

   public ChoiceGroup(String label, int type, String[] stringElements, Image[] imageElements) {
      this(label, type, stringElements, imageElements, true);
   }

   public ChoiceGroup(String label, int type) {
      this(label, type, true);
   }

   @Override
   public void setFitPolicy(int policy) {
      if (policy != 0 && policy != 1 && policy != 2) {
         throw new IllegalArgumentException("Bad Policy");
      }

      this.fitPolicy = policy;
      if (this.choiceType == 4) {
         this.popupList.setFitPolicy(policy);
      }
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom, boolean action) {
      if (this.choiceType == 4) {
         if (gameKeyCode == 1) {
            if (top > 0) {
               return -top;
            }

            return Integer.MAX_VALUE;
         }

         if (gameKeyCode == 6) {
            if (action) {
               return Integer.MAX_VALUE;
            }

            int l = super.getHeight();
            int j1;
            if ((j1 = this.getSelectedIndex()) != -1) {
               l += this.items[j1].getHeight();
            }

            if (l > bottom) {
               return l - bottom;
            }

            this.repaint();
         }
      } else {
         if (gameKeyCode == 1) {
            if (this.highlightedItemIndex <= 0) {
               if (top > 0) {
                  return -top;
               }

               return Integer.MAX_VALUE;
            }

            if (action) {
               this.highlightedItemIndex--;
            }

            int i = super.getHeight();

            for (int j = 0; j < this.highlightedItemIndex; j++) {
               i += this.items[j].getHeight();
            }

            if (i < top) {
               return i - top;
            }

            this.repaint();
         }

         if (gameKeyCode == 6) {
            if ((action || this.highlightedItemIndex >= this.numOfItems) && (!action || this.highlightedItemIndex >= this.numOfItems - 1)) {
               return Integer.MAX_VALUE;
            }

            if (action) {
               this.highlightedItemIndex++;
            }

            int k = super.getHeight();

            for (int i1 = 0; i1 <= this.highlightedItemIndex; i1++) {
               k += this.items[i1].getHeight();
            }

            if (k > bottom) {
               return k - bottom;
            }

            this.repaint();
         }
      }

      return 0;
   }

   @Override
   public int append(String stringPart, Image imagePart) {
      this.insert(this.numOfItems, stringPart, imagePart);
      return this.numOfItems - 1;
   }

   public static Image access$000() {
      return imgRadioOn;
   }

   public static Image access$100() {
      return imgRadioOff;
   }

   @Override
   public int getSelectedIndex() {
      switch (this.choiceType) {
         case 1:
         case 4:
            for (int i = 0; i < this.numOfItems; i++) {
               if (this.items[i].selected) {
                  return i;
               }
            }
         case 2:
         default:
            return -1;
         case 3:
            return this.highlightedItemIndex;
      }
   }

   @Override
   public String getString(int elementNum) {
      if (elementNum >= 0 && elementNum < this.numOfItems) {
         return this.items[elementNum].stringComponent.text;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public void setSelectedIndex(int elementNum, boolean selected) {
      if (elementNum >= 0 && elementNum < this.numOfItems) {
         this.highlightedItemIndex = elementNum;
         if ((this.choiceType == 1 || this.choiceType == 4) && selected) {
            for (int i = 0; i < this.numOfItems; i++) {
               this.items[i].setSelectedState(elementNum == i);
            }

            if (this.choiceType == 4) {
               this.popupList.setSelectedIndex(elementNum, true);
            }

            this.repaint();
         } else if (this.choiceType == 2) {
            this.items[elementNum].setSelectedState(selected);
            this.repaint();
         } else if (this.choiceType == 3 && selected) {
            this.items[elementNum].setSelectedState(selected);
            this.repaint();
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public Font getFont(int itemNum) {
      if (itemNum >= 0 && itemNum < this.numOfItems) {
         return this.items[itemNum].font;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public Image getImage(int elementNum) {
      if (elementNum >= 0 && elementNum < this.numOfItems) {
         return this.items[elementNum].img;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public int getHeight() {
      int i = 0;
      if (this.choiceType == 4) {
         if (this.highlightedItemIndex != -1) {
            i = 0 + this.items[this.highlightedItemIndex].getHeight();
         }
      } else {
         for (int j = 0; j < this.numOfItems; j++) {
            i += this.items[j].getHeight();
         }
      }

      return super.getHeight() + i;
   }

   @Override
   public boolean select() {
      if (this.numOfItems == 0) {
         return false;
      }

      if (this.choiceType == 4) {
         this.getOwner().currentDisplay.setCurrent(this.popupList);
      } else {
         this.setSelectedIndex(this.highlightedItemIndex, !this.items[this.highlightedItemIndex].selected);
      }

      return true;
   }

   @Override
   public void pointerPressed(int x, int y) {
      int i = this.labelComponent != null ? this.labelComponent.getHeight() : 0;
      int j = y - i;
      if (j >= 0 && this.numOfItems > 0) {
         int k = 0;

         for (int l = 0; l < this.numOfItems; l++) {
            if (this.items[l] != null) {
               int i1 = this.items[l].getHeight();
               if (j >= k && j < k + i1) {
                  this.highlightedItemIndex = l;
                  if (this.choiceType == 1 || this.choiceType == 4) {
                     this.setSelectedIndex(l, true);
                  } else if (this.choiceType == 2) {
                     this.setSelectedIndex(l, !this.items[l].selected);
                  }

                  if (this.getOwner() instanceof Form) {
                     ((Form)this.getOwner()).fireItemStateListener(this);
                  }

                  this.repaint();
                  break;
               }

               k += i1;
            }
         }
      }
   }

   public static Image access$300() {
      return imgMultiOff;
   }

   @Override
   public void insert(int elementNum, String stringPart, Image imagePart) {
      if (elementNum < 0 || elementNum > this.numOfItems) {
         throw new IndexOutOfBoundsException();
      }

      if (stringPart == null) {
         throw new NullPointerException();
      }

      if (this.choiceType == 4) {
         this.popupList.insert(elementNum, stringPart, imagePart);
      }

      if (this.numOfItems == this.items.length) {
         ChoiceGroup_ChoiceItem[] achoicegroup_choiceitem = new ChoiceGroup_ChoiceItem[this.numOfItems + 4];
         System.arraycopy(this.items, 0, achoicegroup_choiceitem, 0, this.numOfItems);
         this.items = achoicegroup_choiceitem;
      }

      ChoiceGroup_ChoiceItem[] achoicegroup_choiceitem1 = this.items;
      System.arraycopy(achoicegroup_choiceitem1, elementNum, achoicegroup_choiceitem1, elementNum + 1, this.numOfItems - elementNum);
      this.items[elementNum] = new ChoiceGroup_ChoiceItem(this, (String)null, imagePart, stringPart);
      this.numOfItems++;
      if (this.numOfItems == 1) {
         this.highlightedItemIndex = 0;
         if (1 == this.choiceType || 4 == this.choiceType) {
            this.setSelectedIndex(0, true);
         }
      }

      this.repaint();
   }

   @Override
   public void deleteAll() {
      for (int i = 0; i < this.numOfItems; i++) {
         this.items[i] = null;
      }

      this.numOfItems = 0;
      this.highlightedItemIndex = -1;
      if (this.choiceType == 4) {
         this.popupList.deleteAll();
      }

      this.repaint();
   }

   @Override
   public int paint(Graphics g) {
      super.paintContent(g);
      g.translate(0, super.getHeight());
      int i = 0;
      if (this.choiceType == 4) {
         int j;
         if ((j = this.getSelectedIndex()) != -1) {
            this.items[j].invertPaint(this.hasFocus());
            this.items[j].paint(g);
         }

         g.translate(0, -super.getHeight());
      } else {
         for (int k = 0; k < this.numOfItems; k++) {
            this.items[k].invertPaint(k == this.highlightedItemIndex && this.hasFocus());
            this.items[k].paint(g);
            g.translate(0, this.items[k].getHeight());
            i += this.items[k].getHeight();
         }

         g.translate(0, -i);
         g.translate(0, -super.getHeight());
      }

      return this.getHeight();
   }

   public ChoiceGroup(String label, int type, boolean validateChoiceType) {
      super(label);
      this.numOfItems = 0;
      this.highlightedItemIndex = -1;
      if (validateChoiceType && type != 4 && type != 2 && type != 1) {
         throw new IllegalArgumentException("Illegal choice type");
      }

      this.choiceType = type;
      if (type == 4) {
         this.popupList = new List(label, 3);
         this.popupList.setCommandListener(new ChoiceGroupPopupListListener(this));
      }
   }

   @Override
   public int getFitPolicy() {
      return this.fitPolicy;
   }

   @Override
   public void delete(int itemNum) {
      if (itemNum >= 0 && itemNum < this.numOfItems) {
         if ((1 == this.choiceType || 4 == this.choiceType) && this.items[itemNum].selected && this.numOfItems > 1) {
            this.items[itemNum != 0 ? 0 : 1].setSelectedState(true);
         }

         if (itemNum != this.numOfItems - 1) {
            System.arraycopy(this.items, itemNum + 1, this.items, itemNum, this.numOfItems - itemNum - 1);
         }

         this.numOfItems--;
         this.items[this.numOfItems] = null;
         if (this.highlightedItemIndex > itemNum) {
            this.highlightedItemIndex--;
         }

         if (this.highlightedItemIndex >= this.numOfItems) {
            this.highlightedItemIndex = this.numOfItems - 1;
         }

         if (this.choiceType == 4) {
            this.popupList.delete(itemNum);
         }

         this.repaint();
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public int getSelectedFlags(boolean[] selectedArray_return) {
      if (selectedArray_return == null) {
         throw new NullPointerException();
      }

      if (selectedArray_return.length < this.numOfItems) {
         throw new IllegalArgumentException();
      }

      int i = 0;

      for (int j = 0; j < selectedArray_return.length; j++) {
         selectedArray_return[j] = j < this.numOfItems ? this.items[j].selected : false;
         if (selectedArray_return[j]) {
            i++;
         }
      }

      return i;
   }

   public int getHeightToItem(int itemIndex) {
      int i = 0;

      for (int j = 0; j < itemIndex; j++) {
         i += this.items[j].getHeight();
      }

      return i;
   }

   @Override
   public void setSelectedFlags(boolean[] selectedArray) {
      if (selectedArray == null) {
         throw new NullPointerException();
      }

      if (selectedArray.length < this.numOfItems) {
         throw new NullPointerException();
      }

      if (this.numOfItems != 0) {
         if (this.choiceType == 2) {
            for (int i = 0; i < this.numOfItems; i++) {
               this.setSelectedIndex(i, selectedArray[i]);
            }
         } else {
            int k = -1;

            for (int j = 0; j < this.numOfItems; j++) {
               if (selectedArray[j]) {
                  this.setSelectedIndex(j, true);
                  k = j;
                  break;
               }
            }

            if (k == -1) {
               this.setSelectedIndex(0, true);
            }

            if (this.choiceType == 4) {
               this.popupList.setSelectedFlags(selectedArray);
            }
         }
      }
   }
}
