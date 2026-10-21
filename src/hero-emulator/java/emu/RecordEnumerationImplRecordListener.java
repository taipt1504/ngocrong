package emu;

import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import org.microemu.util.RecordEnumerationImpl;

public final class RecordEnumerationImplRecordListener implements RecordListener {
   public final RecordEnumerationImpl enumeration;

   public RecordEnumerationImplRecordListener(RecordEnumerationImpl recordEnumeration) {
      this.enumeration = recordEnumeration;
   }

   @Override
   public final void recordAdded(RecordStore recordStore, int recordId) {
      this.enumeration.rebuild();
   }

   @Override
   public final void recordDeleted(RecordStore recordStore, int recordId) {
      this.enumeration.rebuild();
   }

   @Override
   public final void recordChanged(RecordStore recordStore, int recordId) {
      this.enumeration.rebuild();
   }
}
