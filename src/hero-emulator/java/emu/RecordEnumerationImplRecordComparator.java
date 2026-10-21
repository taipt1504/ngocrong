package emu;

import java.util.Comparator;
import org.microemu.util.RecordEnumerationImpl;

public final class RecordEnumerationImplRecordComparator implements Comparator {
   public final RecordEnumerationImpl enumeration;

   public RecordEnumerationImplRecordComparator(RecordEnumerationImpl recordEnumeration) {
      this.enumeration = recordEnumeration;
   }

   @Override
   public final int compare(Object first, Object second) {
      int i;
      if ((
            i = RecordEnumerationImpl.getComparator(this.enumeration)
               .compare(((RecordEnumerationImpl_EnumerationRecord)first).value, ((RecordEnumerationImpl_EnumerationRecord)second).value)
         )
         == 0) {
         return 0;
      } else {
         return i == 1 ? 1 : -1;
      }
   }
}
