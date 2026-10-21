package org.microemu.device.j2se.ui;

import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.FormUI;

public class J2SEFormUI extends DisplayableImplUI implements FormUI {
   @Override
   public void deleteAll() {
   }

   @Override
   public void insert(int itemNum, Item item) {
   }

   @Override
   public int append(Item item) {
      return 0;
   }

   @Override
   public int append(String str) {
      return 0;
   }

   @Override
   public void set(int itemNum, Item item) {
   }

   public J2SEFormUI(Form form) {
      super(form);
   }

   @Override
   public int append(Image img) {
      return 0;
   }

   @Override
   public void delete(int itemNum) {
   }
}
