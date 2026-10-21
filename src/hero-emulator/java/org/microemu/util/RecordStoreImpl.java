package org.microemu.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreFullException;
import javax.microedition.rms.RecordStoreNotOpenException;
import org.microemu.RecordStoreManager;

public class RecordStoreImpl extends RecordStore {
   public Hashtable records = new Hashtable();
   public int version = 0;
   public long lastModified = 0L;
   public int nextRecordID = 1;
   public transient Vector recordListeners = new Vector();
   public transient RecordStoreManager recordStoreManager;
   public String recordStoreName;
   public transient boolean open;

   @Override
   public void addRecordListener(RecordListener listener) {
      if (!this.recordListeners.contains(listener)) {
         this.recordListeners.addElement(listener);
      }
   }

   @Override
   public void closeRecordStore() throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      if (this.recordListeners != null) {
         this.recordListeners.removeAllElements();
      }

      this.recordStoreManager.fireRecordStoreListener(9, this.getName());
      this.open = false;
   }

   public boolean isOpen() {
      return this.open;
   }

   public int getHeaderSize() {
      return this.recordStoreName.length() + 4 + 8 + 4;
   }

   @Override
   public int getVersion() throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      synchronized (this) {
         return this.version;
      }
   }

   @Override
   public void deleteRecord(int recordId) throws IOException, RecordStoreException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      synchronized (this) {
         if (this.records.remove(recordId) == null) {
            throw new InvalidRecordIDException();
         }

         this.version++;
         this.lastModified = System.currentTimeMillis();
      }

      this.recordStoreManager.saveChanges(this);
      this.fireRecordListener(4, recordId);
   }

   public void fireRecordListener(int type, int recordId) {
      long i = System.currentTimeMillis();
      if (this.recordListeners != null) {
         Enumeration enumeration = this.recordListeners.elements();

         while (enumeration.hasMoreElements()) {
            RecordListener recordlistener;
            if ((recordlistener = (RecordListener)enumeration.nextElement()) instanceof ExtendedRecordListener) {
               ((ExtendedRecordListener)recordlistener).recordEvent(type, i, this, recordId);
            } else {
               switch (type) {
                  case 1:
                     recordlistener.recordAdded(this, recordId);
                  case 2:
                  default:
                     break;
                  case 3:
                     recordlistener.recordChanged(this, recordId);
                     break;
                  case 4:
                     recordlistener.recordDeleted(this, recordId);
               }
            }
         }
      }
   }

   @Override
   public byte[] getRecord(int recordId) throws InvalidRecordIDException, RecordStoreNotOpenException {
      byte[] abyte;
      synchronized (this) {
         abyte = new byte[this.getRecordSize(recordId)];
         this.getRecord(recordId, abyte, 0);
      }

      return abyte.length <= 0 ? null : abyte;
   }

   @Override
   public void removeRecordListener(RecordListener listener) {
      this.recordListeners.removeElement(listener);
   }

   @Override
   public int getNumRecords() throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      synchronized (this) {
         return this.records.size();
      }
   }

   @Override
   public String getName() throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      } else {
         return this.recordStoreName;
      }
   }

   @Override
   public RecordEnumeration enumerateRecords(RecordFilter filter, RecordComparator comparator, boolean keepUpdated) throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      } else {
         return new RecordEnumerationImpl(this, filter, comparator, keepUpdated);
      }
   }

   @Override
   public int addRecord(byte[] data, int offset, int numBytes) throws IOException, RecordStoreException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      if (data == null && numBytes > 0) {
         throw new NullPointerException();
      }

      if (numBytes > this.recordStoreManager.getSizeAvailable(this)) {
         throw new RecordStoreFullException();
      }

      byte[] abyte = new byte[numBytes];
      if (data != null) {
         System.arraycopy(data, offset, abyte, 0, numBytes);
      }

      int i;
      synchronized (this) {
         this.records.put(this.nextRecordID, abyte);
         this.version++;
         i = this.nextRecordID++;
         this.lastModified = System.currentTimeMillis();
      }

      this.recordStoreManager.saveChanges(this);
      this.fireRecordListener(1, i);
      return i;
   }

   public int getRecordHeaderSize() {
      return 8;
   }

   @Override
   public void setRecord(int recordId, byte[] newData, int offset, int numBytes) throws RecordStoreException, IOException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      if (numBytes > this.recordStoreManager.getSizeAvailable(this)) {
         throw new RecordStoreFullException();
      }

      byte[] abyte = new byte[numBytes];
      System.arraycopy(newData, offset, abyte, 0, numBytes);
      synchronized (this) {
         Integer integer = recordId;
         if (this.records.remove(integer) == null) {
            throw new InvalidRecordIDException();
         }

         this.records.put(integer, abyte);
         this.version++;
         this.lastModified = System.currentTimeMillis();
      }

      this.recordStoreManager.saveChanges(this);
      this.fireRecordListener(3, recordId);
   }

   public RecordStoreImpl(RecordStoreManager storeManager, String storeName) {
      this.recordStoreManager = storeManager;
      if (storeName.length() <= 32) {
         this.recordStoreName = storeName;
      } else {
         this.recordStoreName = storeName.substring(0, 32);
      }

      this.open = false;
   }

   @Override
   public int getSizeAvailable() throws InvalidRecordIDException, RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      } else {
         return this.recordStoreManager.getSizeAvailable(this);
      }
   }

   @Override
   public long getLastModified() throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      synchronized (this) {
         return this.lastModified;
      }
   }

   public void setOpen(boolean openState) {
      this.open = openState;
   }

   public void write(DataOutputStream dos) throws IOException {
      dos.writeUTF(this.recordStoreName);
      dos.writeInt(this.version);
      dos.writeLong(this.lastModified);
      dos.writeInt(this.nextRecordID);
      Enumeration enumeration = this.records.keys();

      while (enumeration.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         dos.writeInt(integer);
         byte[] abyte = (byte[])this.records.get(integer);
         dos.writeInt(abyte.length);
         dos.write(abyte);
      }
   }

   @Override
   public int getSize() throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      int i = 0;
      Enumeration enumeration = this.records.keys();

      while (enumeration.hasMoreElements()) {
         i += ((byte[])this.records.get(enumeration.nextElement())).length;
      }

      return i;
   }

   @Override
   public int getRecordSize(int recordId) throws RecordStoreNotOpenException, InvalidRecordIDException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      synchronized (this) {
         byte[] abyte;
         if ((abyte = (byte[])this.records.get(recordId)) == null) {
            throw new InvalidRecordIDException();
         } else {
            return abyte.length;
         }
      }
   }

   @Override
   public int getRecord(int recordId, byte[] buffer, int offset) throws InvalidRecordIDException, RecordStoreNotOpenException {
      int i;
      synchronized (this) {
         i = this.getRecordSize(recordId);
         System.arraycopy(this.records.get(recordId), 0, buffer, offset, i);
      }

      this.fireRecordListener(2, recordId);
      return i;
   }

   @Override
   public int getNextRecordID() throws RecordStoreNotOpenException {
      if (!this.open) {
         throw new RecordStoreNotOpenException();
      }

      synchronized (this) {
         return this.nextRecordID;
      }
   }

   public RecordStoreImpl(RecordStoreManager storeManager, DataInputStream dis) throws IOException {
      this.recordStoreManager = storeManager;
      this.recordStoreName = dis.readUTF();
      this.version = dis.readInt();
      this.lastModified = dis.readLong();
      this.nextRecordID = dis.readInt();

      try {
         while (true) {
            int i = dis.readInt();
            byte[] abyte = new byte[dis.readInt()];
            dis.read(abyte, 0, abyte.length);
            this.records.put(i, abyte);
         }
      } catch (EOFException eofexception) {
      }
   }
}
