package nro.util;

import java.util.Hashtable;

public final class MyHashTable extends Hashtable {
   public final synchronized Object remove(Object k) {
      return super.remove(k);
   }

   public final synchronized void clear() {
      super.clear();
   }

   public final synchronized Object put(Object key, Object value) {
      return super.put(key, value);
   }

   public MyHashTable(String tableName) {
   }
}
