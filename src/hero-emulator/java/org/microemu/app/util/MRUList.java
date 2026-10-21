package org.microemu.app.util;

import emu.XMLElement;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Stack;

public class MRUList implements XMLItem {
   public int maxCapacity = 10;
   public Stack items = new Stack();
   public boolean modified = true;
   public Class classXMLItem;
   public String itemsName;
   public MRUListListener listener;

   @Override
   public void save(XMLElement xml) {
      if (this.modified) {
         xml.children.removeAllElements();
         xml.setAttribute("maxCapacity", String.valueOf(this.maxCapacity));
         Iterator iterator = this.items.iterator();

         while (iterator.hasNext()) {
            ((XMLItem)iterator.next()).save(xml.addChild(this.itemsName));
         }

         this.modified = false;
      }
   }

   public void setListener(MRUListListener l) {
      if (this.listener != null) {
         throw new IllegalArgumentException();
      }

      this.listener = l;
   }

   public int getMaxCapacity() {
      return this.maxCapacity;
   }

   public Object push(Object item) {
      if (!(item instanceof XMLItem)) {
         throw new ClassCastException(item.getClass().getName());
      }

      this.modified = true;
      if (this.items.size() > this.maxCapacity) {
         this.items.pop();
      }

      this.items.remove(item);
      if (this.items.empty()) {
         this.items.add(item);
      } else {
         this.items.insertElementAt(item, 0);
      }

      this.fireListener(item);
      return item;
   }

   @Override
   public void read(XMLElement xml) {
      this.modified = false;
      this.items.removeAllElements();
      this.maxCapacity = xml.getIntAttribute("maxCapacity", 10);
      Enumeration enumeration = xml.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals(this.itemsName)) {
            try {
               XMLItem xmlitem;
               (xmlitem = (XMLItem)this.classXMLItem.newInstance()).read(xmlelement);
               this.items.add(xmlitem);
            } catch (InstantiationException instantiationexception) {
               throw new RuntimeException(instantiationexception);
            } catch (IllegalAccessException illegalaccessexception) {
               throw new RuntimeException(illegalaccessexception);
            }
         }
      }

      if (!this.items.empty()) {
         ListIterator listiterator = this.items.listIterator(this.items.size());

         while (listiterator.hasPrevious()) {
            XMLItem xmlitem1 = (XMLItem)listiterator.previous();
            this.fireListener(xmlitem1);
         }
      }
   }

   public void fireListener(Object item) {
      if (this.listener != null) {
         this.listener.listItemChanged(item);
      }
   }

   public void setMaxCapacity(int capacity) {
      this.maxCapacity = capacity;
   }

   public MRUList(Class itemClass, String listName) {
      this.classXMLItem = itemClass;
      this.itemsName = listName;
   }
}
