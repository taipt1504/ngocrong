package org.microemu.util;

import emu.RecordEnumerationImplRecordComparator;
import emu.RecordEnumerationImplRecordListener;
import emu.RecordEnumerationImpl_EnumerationRecord;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStoreNotOpenException;

public class RecordEnumerationImpl implements RecordEnumeration {
   public Vector enumerationRecords = new Vector();
   public RecordListener recordListener = new RecordEnumerationImplRecordListener(this);
   public RecordStoreImpl recordStoreImpl;
   public RecordFilter filter;
   public RecordComparator comparator;
   public boolean keepUpdated;
   public int currentRecord;

   @Override
   public byte[] previousRecord() throws InvalidRecordIDException, RecordStoreNotOpenException {
      if (!this.recordStoreImpl.isOpen()) {
         throw new RecordStoreNotOpenException();
      }

      if (this.currentRecord < 0) {
         throw new InvalidRecordIDException();
      }

      byte[] abyte = ((RecordEnumerationImpl_EnumerationRecord)this.enumerationRecords.elementAt(this.currentRecord)).value;
      this.currentRecord--;
      return abyte;
   }

   @Override
   public int previousRecordId() throws InvalidRecordIDException {
      if (this.currentRecord < 0) {
         throw new InvalidRecordIDException();
      }

      int i = ((RecordEnumerationImpl_EnumerationRecord)this.enumerationRecords.elementAt(this.currentRecord)).recordId;
      this.currentRecord--;
      return i;
   }

   @Override
   public int nextRecordId() throws InvalidRecordIDException {
      if (this.currentRecord >= this.numRecords()) {
         throw new InvalidRecordIDException();
      }

      int i = ((RecordEnumerationImpl_EnumerationRecord)this.enumerationRecords.elementAt(this.currentRecord)).recordId;
      this.currentRecord++;
      return i;
   }

   @Override
   public boolean isKeptUpdated() {
      return this.keepUpdated;
   }

   @Override
   public void keepUpdated(boolean enable) {
      if (enable) {
         if (!this.keepUpdated) {
            this.rebuild();
            this.recordStoreImpl.addRecordListener(this.recordListener);
         }
      } else {
         this.recordStoreImpl.removeRecordListener(this.recordListener);
      }

      this.keepUpdated = enable;
   }

   @Override
   public int numRecords() {
      return this.enumerationRecords.size();
   }

   @Override
   public boolean hasPreviousElement() {
      return this.currentRecord != 0;
   }

   public static RecordComparator getComparator(RecordEnumerationImpl enumeration) {
      return enumeration.comparator;
   }

   @Override
   public boolean hasNextElement() {
      return this.currentRecord != this.numRecords();
   }

   @Override
   public void destroy() {
   }

   @Override
   public void rebuild() {
      this.enumerationRecords.removeAllElements();
      Enumeration enumeration = this.recordStoreImpl.records.keys();

      while (enumeration.hasMoreElements()) {
         Object object = enumeration.nextElement();
         byte[] abyte = (byte[])this.recordStoreImpl.records.get(object);
         if (this.filter == null || this.filter.matches(abyte)) {
            this.enumerationRecords.add(new RecordEnumerationImpl_EnumerationRecord(this, (Integer)object, abyte));
         }
      }

      if (this.comparator != null) {
         Collections.sort(this.enumerationRecords, new RecordEnumerationImplRecordComparator(this));
      }
   }

   @Override
   public void reset() {
      this.currentRecord = 0;
   }

   @Override
   public byte[] nextRecord() throws InvalidRecordIDException, RecordStoreNotOpenException {
      if (!this.recordStoreImpl.isOpen()) {
         throw new RecordStoreNotOpenException();
      }

      if (this.currentRecord >= this.numRecords()) {
         throw new InvalidRecordIDException();
      }

      byte[] abyte = ((RecordEnumerationImpl_EnumerationRecord)this.enumerationRecords.elementAt(this.currentRecord)).value;
      this.currentRecord++;
      return abyte;
   }

   public RecordEnumerationImpl(RecordStoreImpl store, RecordFilter recordFilter, RecordComparator recordComparator, boolean autoUpdate) {
      this.recordStoreImpl = store;
      this.filter = recordFilter;
      this.comparator = recordComparator;
      this.keepUpdated = autoUpdate;
      this.rebuild();
      if (autoUpdate) {
         store.addRecordListener(this.recordListener);
      }
   }
}
