package nro.model;

import nro.util.MyHashTable;

public final class ItemTemplates {
   public static MyHashTable itemTemplate = new MyHashTable("item template");

   public static void add(ItemTemplate it) {
      itemTemplate.put(new Short(it.id), it);
   }

   public static ItemTemplate get(short id) {
      return (ItemTemplate)itemTemplate.get(new Short(id));
   }
}
