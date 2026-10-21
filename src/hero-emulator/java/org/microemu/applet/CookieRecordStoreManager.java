package org.microemu.applet;

import emu.CookieRecordStoreManager_CookieContent;
import java.applet.Applet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringTokenizer;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import javax.microedition.rms.RecordStoreNotOpenException;
import netscape.javascript.JSObject;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.log.Logger;
import org.microemu.util.Base64Coder;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

public class CookieRecordStoreManager implements RecordStoreManager {
   public ExtendedRecordListener recordListener = null;
   public Applet applet;
   public String expires;
   public HashMap cookies;
   public JSObject document;

   @Override
   public void saveChanges(RecordStoreImpl recordStoreImpl) throws RecordStoreNotOpenException, IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);
      recordStoreImpl.write(dataoutputstream);
      CookieRecordStoreManager_CookieContent cookierecordstoremanager_cookiecontent = new CookieRecordStoreManager_CookieContent(
         this, Base64Coder.encode(bytearrayoutputstream.toByteArray())
      );
      CookieRecordStoreManager_CookieContent cookierecordstoremanager_cookiecontent1;
      if ((cookierecordstoremanager_cookiecontent1 = (CookieRecordStoreManager_CookieContent)this.cookies.get(recordStoreImpl.getName())) != null) {
         this.removeCookie(recordStoreImpl.getName(), cookierecordstoremanager_cookiecontent1);
      }

      this.cookies.put(recordStoreImpl.getName(), cookierecordstoremanager_cookiecontent);
      String[] astring;
      if ((astring = cookierecordstoremanager_cookiecontent.getParts()).length == 1) {
         this.document.setMember("cookie", "x" + recordStoreImpl.getName() + "=a" + astring[0] + this.expires);
      } else {
         for (int i = 0; i < astring.length; i++) {
            this.document.setMember("cookie", i + recordStoreImpl.getName() + "=a" + astring[i] + this.expires);
         }
      }

      System.out.println("saveChanges: " + recordStoreImpl.getName() + " (" + cookierecordstoremanager_cookiecontent.getParts().length + ")");
   }

   public void removeCookie(String storeName, CookieRecordStoreManager_CookieContent cookieContent) {
      String[] astring;
      if ((astring = cookieContent.getParts()).length == 1) {
         this.document.setMember("cookie", "x" + storeName + "=r");
      } else {
         for (int i = 0; i < astring.length; i++) {
            this.document.setMember("cookie", i + storeName + "=r");
         }
      }

      System.out.println("removeCookie: " + storeName);
   }

   @Override
   public void setRecordListener(ExtendedRecordListener listener) {
      this.recordListener = listener;
   }

   public CookieRecordStoreManager(Applet hostApplet) {
      this.applet = hostApplet;
      Calendar.getInstance().add(1, 1);
      new SimpleDateFormat("EEE, dd-MM-yyyy hh:mm:ss z");
      this.expires = "; Max-Age=31536000";
      System.out.println("CookieRecordStoreManager: " + this.expires);
   }

   @Override
   public RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary) throws RecordStoreNotFoundException, IOException {
      CookieRecordStoreManager_CookieContent cookierecordstoremanager_cookiecontent;
      RecordStoreImpl recordstoreimpl;
      if ((cookierecordstoremanager_cookiecontent = (CookieRecordStoreManager_CookieContent)this.cookies.get(recordStoreName)) != null) {
         CookieRecordStoreManager_CookieContent cookierecordstoremanager_cookiecontent1 = cookierecordstoremanager_cookiecontent;
         int i = 0;

         for (int j = 0; j < cookierecordstoremanager_cookiecontent1.parts.length; j++) {
            i += cookierecordstoremanager_cookiecontent1.parts[j].length();
         }

         char[] achar = new char[i];
         int k = 0;

         for (int l = 0; l < cookierecordstoremanager_cookiecontent1.parts.length; l++) {
            System.out.println("toCharArray: " + l + "," + k + "," + i + "," + cookierecordstoremanager_cookiecontent1.parts[l].length());
            System.arraycopy(
               cookierecordstoremanager_cookiecontent1.parts[l].toCharArray(), 0, achar, k, cookierecordstoremanager_cookiecontent1.parts[l].length()
            );
            k += cookierecordstoremanager_cookiecontent1.parts[l].length();
         }

         byte[] abyte = Base64Coder.decode(achar);
         recordstoreimpl = new RecordStoreImpl(this, new DataInputStream(new ByteArrayInputStream(abyte)));
         System.out.println("openRecordStore: " + recordStoreName + " (" + cookierecordstoremanager_cookiecontent.getParts().length + ")");
      } else {
         if (!createIfNecessary) {
            throw new RecordStoreNotFoundException(recordStoreName);
         }

         recordstoreimpl = new RecordStoreImpl(this, recordStoreName);
         System.out.println("openRecordStore: " + recordStoreName + " (" + cookierecordstoremanager_cookiecontent + ")");
      }

      recordstoreimpl.setOpen(true);
      if (this.recordListener != null) {
         recordstoreimpl.addRecordListener(this.recordListener);
      }

      this.fireRecordStoreListener(8, recordStoreName);
      return recordstoreimpl;
   }

   @Override
   public void deleteStores() {
      Iterator iterator = this.cookies.keySet().iterator();

      while (iterator.hasNext()) {
         try {
            this.deleteRecordStore((String)iterator.next());
         } catch (RecordStoreException recordstoreexception) {
            Logger.error(recordstoreexception);
         }
      }

      System.out.println("deleteStores:");
   }

   @Override
   public void init(MicroEmulator emulator) {
   }

   @Override
   public String getName() {
      return this.getClass().toString();
   }

   public void init() {
      JSObject jsobject = JSObject.getWindow(this.applet);
      this.document = (JSObject)jsobject.getMember("document");
      this.cookies = new HashMap();
      String s;
      if ((s = (String)this.document.getMember("cookie")) != null) {
         StringTokenizer stringtokenizer = new StringTokenizer(s, ";");

         while (stringtokenizer.hasMoreTokens()) {
            String s1;
            int i;
            if ((i = (s1 = stringtokenizer.nextToken().trim()).indexOf("=")) != -1 && s1.charAt(i + 1) == 'a') {
               String s2 = s1.substring(0, 1);
               String s3 = s1.substring(1, i).trim();
               CookieRecordStoreManager_CookieContent cookierecordstoremanager_cookiecontent;
               if ((cookierecordstoremanager_cookiecontent = (CookieRecordStoreManager_CookieContent)this.cookies.get(s3)) == null) {
                  cookierecordstoremanager_cookiecontent = new CookieRecordStoreManager_CookieContent(this);
                  this.cookies.put(s3, cookierecordstoremanager_cookiecontent);
               }

               if (s2.equals("x")) {
                  cookierecordstoremanager_cookiecontent.setPart(0, s1.substring(i + 2));
               } else {
                  try {
                     cookierecordstoremanager_cookiecontent.setPart(Integer.parseInt(s2), s1.substring(i + 2));
                  } catch (NumberFormatException numberformatexception) {
                  }
               }

               System.out.println("init: " + s1.substring(0, i) + "(" + s1.substring(i + 2) + ")");
            }
         }
      }

      System.out.println("init: " + this.cookies.size());
   }

   @Override
   public String[] listRecordStores() {
      System.out.println("listRecordStores:");
      String[] astring;
      if ((astring = (String[])this.cookies.keySet().toArray()).length == 0) {
         astring = null;
      }

      return astring;
   }

   @Override
   public void fireRecordStoreListener(int type, String recordStoreName) {
      if (this.recordListener != null) {
         this.recordListener.recordStoreEvent(type, System.currentTimeMillis(), recordStoreName);
      }
   }

   @Override
   public int getSizeAvailable(RecordStoreImpl recordStoreImpl) throws RecordStoreNotOpenException, InvalidRecordIDException {
      int i = 15360 - recordStoreImpl.getHeaderSize();
      RecordEnumeration recordenumeration = recordStoreImpl.enumerateRecords((RecordFilter)null, (RecordComparator)null, false);

      while (recordenumeration.hasNextElement()) {
         i -= recordenumeration.nextRecord().length + recordStoreImpl.getRecordHeaderSize();
      }

      System.out.println("getSizeAvailable: " + i);
      return i;
   }

   @Override
   public void deleteRecordStore(String recordStoreName) throws RecordStoreNotFoundException {
      CookieRecordStoreManager_CookieContent cookierecordstoremanager_cookiecontent;
      if ((cookierecordstoremanager_cookiecontent = (CookieRecordStoreManager_CookieContent)this.cookies.get(recordStoreName)) == null) {
         throw new RecordStoreNotFoundException(recordStoreName);
      }

      this.removeCookie(recordStoreName, cookierecordstoremanager_cookiecontent);
      this.cookies.remove(recordStoreName);
      this.fireRecordStoreListener(10, recordStoreName);
      System.out.println("deleteRecordStore: " + recordStoreName);
   }
}
