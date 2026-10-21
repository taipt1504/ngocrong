package org.microemu.app.util;

import emu.FileRecordStoreManagerDeleteAction;
import emu.FileRecordStoreManagerListStoresAction;
import emu.FileRecordStoreManagerLoadFromDiskAction;
import emu.FileRecordStoreManagerRecordStoreFilter;
import emu.FileRecordStoreManagerSaveToDiskAction;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.Config;
import org.microemu.log.Logger;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

public class FileRecordStoreManager implements RecordStoreManager {
   public static final List replaceChars;
   public Hashtable testOpenRecordStores = new Hashtable();
   public ExtendedRecordListener recordListener = null;
   public FilenameFilter filter = new FileRecordStoreManagerRecordStoreFilter(this);
   public int slotId = 0;
   public String suiteName = null;
   public AccessControlContext acc;
   public MicroEmulator emulator;

   @Override
   public void init(MicroEmulator microEmulator) {
      this.emulator = microEmulator;
      this.acc = AccessController.getContext();
   }

   static {
      (replaceChars = new Vector()).add(":");
      replaceChars.add("*");
      replaceChars.add("?");
      replaceChars.add("=");
      replaceChars.add("|");
      replaceChars.add("/");
      replaceChars.add("\\");
      replaceChars.add("\"");
   }

   @Override
   public void saveChanges(RecordStoreImpl recordStoreImpl) throws RecordStoreException {
      File file1 = new File(this.getSuiteFolder(), recordStoreName2FileName(recordStoreImpl.getName()));
      this.saveToDisk(file1, recordStoreImpl);
   }

   @Override
   public void deleteStores() {
      String[] astring = this.listRecordStores();

      for (int i = 0; i < astring.length; i++) {
         String s = astring[i];

         try {
            this.deleteRecordStore(s);
         } catch (RecordStoreException recordstoreexception) {
            Logger.debug("deleteRecordStore", recordstoreexception);
         }
      }
   }

   @Override
   public void fireRecordStoreListener(int type, String recordStoreName) {
      if (this.recordListener != null) {
         this.recordListener.recordStoreEvent(type, System.currentTimeMillis(), recordStoreName);
      }
   }

   @Override
   public int getSizeAvailable(RecordStoreImpl recordStoreImpl) {
      return 1048576;
   }

   public static RecordStoreImpl callB(FileRecordStoreManager manager, File recordStoreFile) throws FileNotFoundException {
      return manager.loadFromDiskSecure(recordStoreFile);
   }

   public static String recordStoreName2FileName(String recordStoreName) {
      Iterator iterator = replaceChars.iterator();

      while (iterator.hasNext()) {
         String s;
         String s1 = escapeCharacter(s = (String)iterator.next());
         if (s.equals("\\")) {
            s = "\\\\";
         }

         s = "[" + s + "]";
         recordStoreName = recordStoreName.replaceAll(s, s1);
      }

      return recordStoreName + ".rs";
   }

   public static String escapeCharacter(String charcter) {
      return "_%%" + charcter.charAt(0) + "%%_";
   }

   public int getSlotId() {
      return this.slotId;
   }

   public RecordStoreImpl loadFromDiskSecure(File recordStoreFile) throws FileNotFoundException {
      RecordStoreImpl recordstoreimpl = null;

      try {
         DataInputStream datainputstream = new DataInputStream(new BufferedInputStream(new FileInputStream(recordStoreFile)));
         recordstoreimpl = new RecordStoreImpl(this, datainputstream);
         datainputstream.close();
      } catch (FileNotFoundException filenotfoundexception) {
         throw filenotfoundexception;
      } catch (IOException ioexception) {
         Logger.error("RecordStore.loadFromDisk: ERROR reading " + recordStoreFile.getName(), ioexception);
      }

      return recordstoreimpl;
   }

   public static void callGetParentFile(FileRecordStoreManager manager, File recordStoreFile, RecordStoreImpl recordStore) throws RecordStoreException {
      File file1 = recordStoreFile;
      RecordStoreImpl recordstoreimpl = recordStore;
      File file2 = file1;
      if (!file1.getParentFile().exists() && !file2.getParentFile().mkdirs()) {
         throw new RecordStoreException("Unable to create recordStore directory");
      }

      try {
         DataOutputStream dataoutputstream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
         recordstoreimpl.write(dataoutputstream);
         dataoutputstream.close();
      } catch (IOException ioexception) {
         Logger.error("RecordStore.saveToDisk: ERROR writting object to " + file2.getName(), ioexception);
         throw new RecordStoreException(ioexception.getMessage());
      }
   }

   @Override
   public void setRecordListener(ExtendedRecordListener listener) {
      this.recordListener = listener;
   }

   @Override
   public String getName() {
      return "File record store";
   }

   @Override
   public RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary) throws RecordStoreException {
      File file1 = new File(this.getSuiteFolder(), recordStoreName2FileName(recordStoreName));

      RecordStoreImpl recordstoreimpl;
      try {
         recordstoreimpl = this.loadFromDisk(file1);
      } catch (FileNotFoundException filenotfoundexception) {
         if (!createIfNecessary) {
            throw new RecordStoreNotFoundException(recordStoreName);
         }

         recordstoreimpl = new RecordStoreImpl(this, recordStoreName);
         this.saveToDisk(file1, recordstoreimpl);
      }

      recordstoreimpl.setOpen(true);
      if (this.recordListener != null) {
         recordstoreimpl.addRecordListener(this.recordListener);
      }

      this.testOpenRecordStores.put(file1.getName(), recordstoreimpl);
      this.fireRecordStoreListener(8, recordStoreName);
      return recordstoreimpl;
   }

   public String getSuiteName() {
      return this.suiteName;
   }

   public void init() {
   }

   public RecordStoreImpl loadFromDisk(File recordStoreFile) throws FileNotFoundException {
      try {
         return (RecordStoreImpl) (AccessController.doPrivileged(new FileRecordStoreManagerLoadFromDiskAction(this, recordStoreFile), this.acc));
      } catch (PrivilegedActionException privilegedactionexception) {
         if (privilegedactionexception.getCause() instanceof FileNotFoundException) {
            throw (FileNotFoundException)privilegedactionexception.getCause();
         }

         Logger.error("Unable access file " + recordStoreFile, privilegedactionexception);
         throw new FileNotFoundException();
      }
   }

   public File getSuiteFolder() {
      String s = this.suiteName;
      if (s == null || s.trim().isEmpty()) {
         if (this.emulator != null && this.emulator.getLauncher() != null && this.emulator.getLauncher().getSuiteName() != null) {
            s = this.emulator.getLauncher().getSuiteName();
         } else {
            s = "unknown";
         }
      }

      File file1;
      if (this.slotId > 0) {
         File file2 = new File(Config.getConfigPath(), "slot_" + this.slotId);
         file1 = new File(file2, "suite-" + s);
      } else {
         file1 = new File(Config.getConfigPath(), "suite-" + s);
      }

      if (!file1.exists()) {
         file1.mkdirs();
      }

      return file1;
   }

   public void setSlotId(int id) {
      this.slotId = id;
   }

   public void saveToDisk(File recordStoreFile, RecordStoreImpl recordStore) throws RecordStoreException {
      try {
         AccessController.doPrivileged(new FileRecordStoreManagerSaveToDiskAction(this, recordStoreFile, recordStore), this.acc);
      } catch (PrivilegedActionException privilegedactionexception) {
         if (privilegedactionexception.getCause() instanceof RecordStoreException) {
            throw (RecordStoreException)privilegedactionexception.getCause();
         }

         Logger.error("Unable access file " + recordStoreFile, privilegedactionexception);
         throw new RecordStoreException();
      }
   }

   public void setSuiteName(String name) {
      this.suiteName = name;
   }

   @Override
   public void deleteRecordStore(String recordStoreName) throws RecordStoreException {
      File file1 = new File(this.getSuiteFolder(), recordStoreName2FileName(recordStoreName));
      RecordStoreImpl recordstoreimpl;
      if ((recordstoreimpl = (RecordStoreImpl)this.testOpenRecordStores.get(file1.getName())) != null && recordstoreimpl.isOpen()) {
         throw new RecordStoreException();
      }

      try {
         this.loadFromDisk(file1);
      } catch (FileNotFoundException filenotfoundexception) {
         throw new RecordStoreNotFoundException(recordStoreName);
      }

      try {
         AccessController.doPrivileged(new FileRecordStoreManagerDeleteAction(this, file1, recordStoreName), this.acc);
      } catch (PrivilegedActionException privilegedactionexception) {
         Logger.error("Unable remove file " + file1, privilegedactionexception);
         throw new RecordStoreException();
      }
   }

   @Override
   public String[] listRecordStores() {
      String[] astring;
      try {
         astring = (String[]) (AccessController.doPrivileged(new FileRecordStoreManagerListStoresAction(this), this.acc));
      } catch (PrivilegedActionException privilegedactionexception) {
         Logger.error("Unable to access storeFiles", privilegedactionexception);
         return null;
      }

      if (astring != null) {
         if (astring.length == 0) {
            astring = null;
         } else {
            for (int i = 0; i < astring.length; i++) {
               String s = astring[i];
               Iterator iterator = replaceChars.iterator();

               while (iterator.hasNext()) {
                  String s1;
                  String s2 = escapeCharacter(s1 = (String)iterator.next());
                  if (s1.equals("\\")) {
                     s1 = "\\\\";
                  }

                  s = s.replaceAll(s2, s1);
               }

               astring[i] = s.substring(0, s.length() - 3);
            }
         }
      }

      return astring;
   }

   public static FilenameFilter getFilter(FileRecordStoreManager manager) {
      return manager.filter;
   }
}
