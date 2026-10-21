package emu;

import org.microemu.util.RecordEnumerationImpl;

public final class RecordEnumerationImpl_EnumerationRecord {
   public int recordId;
   public byte[] value;

   public RecordEnumerationImpl_EnumerationRecord(RecordEnumerationImpl enumeration, int id, byte[] data) {
      this.recordId = id;
      this.value = data;
   }
}
