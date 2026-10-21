package org.microemu.device.ui;

import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;

public interface FormUI extends DisplayableUI {
   void insert(int itemNum, Item item);

   void deleteAll();

   void delete(int itemNum);

   int append(String str);

   int append(Item item);

   int append(Image img);

   void set(int itemNum, Item item);
}
