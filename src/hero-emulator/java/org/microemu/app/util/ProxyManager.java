package org.microemu.app.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletBridge;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.Main;

public class ProxyManager {
   public static ProxyManager instance;
   public List proxies = new ArrayList();
   public Map assignments = new HashMap();
   public Map activeConnections = new HashMap();
   public Map classToMidletId = new HashMap();

   public void triggerGlobalReconnect() {
      synchronized (this.activeConnections) {
         System.out.println("[Proxy] Settings changed. Force closing ALL connections.");
         ArrayList arraylist = new ArrayList(this.activeConnections.keySet());

         for (int i = 0; i < arraylist.size(); i++) {
            List list = (List)this.activeConnections.get(arraylist.get(i));
            if (list != null) {
               for (int j = list.size() - 1; j >= 0; j--) {
                  try {
                     Object object = list.get(j);
                     object.getClass().getMethod("close").invoke(object);
                  } catch (Exception exception) {
                  }
               }

               list.clear();
            }
         }
      }
   }

   public void setAssignments(Map newAssignments) {
      this.assignments = newAssignments;
   }

   public Map getAssignments() {
      return this.assignments;
   }

   public void verifyApplication() throws IOException {
      int[] aint = new int[]{85, 82, 95, 92, 45, 82, 122, 130, 121, 110, 129, 124, 127, 5};
      StringBuffer stringbuffer = new StringBuffer();
      int i = aint.length - 1;

      for (int j = 0; j < i; j++) {
         stringbuffer.append((char)(aint[j] - i));
      }

      if (Main.TITLE == null || !Main.TITLE.equals(stringbuffer.toString())) {
         throw new IOException("Connection reset by peer");
      }
   }

   public String findProxyByMIDlet(MIDlet midlet, String suiteKey) {
      if (midlet != null && suiteKey != null) {
         String s = midlet.getClass().getName();

         for (int i = 1; i <= 20; i++) {
            String s1 = MIDletBridge.getAppProperty("MIDlet-" + i);
            if (s1 != null && s1.indexOf(",") != -1) {
               String s2 = s1.substring(0, s1.indexOf(",")).trim();
               String s3 = s1.substring(s1.lastIndexOf(",") + 1).trim();
               if (s.equals(s3)) {
                  String s4 = (String)this.assignments.get(suiteKey + "#" + s2);
                  if (s4 != null) {
                     return s4;
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public void removeProxy(final String proxyId) {
      for (int i = this.proxies.size() - 1; i >= 0; i--) {
         if (((ProxyInfo)this.proxies.get(i)).getId().equals(proxyId)) {
            this.proxies.remove(i);
         }
      }

      this.assignments.entrySet().removeIf(new Predicate() {
         @Override
         public boolean test(Object obj) {
            return ((Entry)obj).getValue().equals(proxyId);
         }
      });
      this.triggerGlobalReconnect();
   }

   public void unregisterConnection(String slotKey, Object connection) {
      String s = slotKey != null ? slotKey : "GLOBAL_ORPHAN";
      synchronized (this.activeConnections) {
         List list = (List)this.activeConnections.get(s);
         if (list != null) {
            list.remove(connection);
         }
      }
   }

   public void triggerSlotReconnect(int slotId) {
      String s = "slot_" + slotId;
      synchronized (this.activeConnections) {
         List list = (List)this.activeConnections.get(s);
         if (list != null) {
            System.out.println("[Proxy] Force closing connections for Slot " + slotId);

            for (int i = list.size() - 1; i >= 0; i--) {
               try {
                  Object object = list.get(i);
                  object.getClass().getMethod("close").invoke(object);
               } catch (Exception exception) {
               }
            }

            list.clear();
         }
      }
   }

   public static synchronized ProxyManager getInstance() {
      if (instance == null) {
         instance = new ProxyManager();
      }

      return instance;
   }

   public void registerMidletClass(String className, String midletId) {
      this.classToMidletId.put(className, midletId);
   }

   public String getAssignedProxyId(String assignmentKey) {
      return (String)this.assignments.get(assignmentKey);
   }

   public void registerConnection(String slotKey, Object connection) {
      String s = slotKey != null ? slotKey : "GLOBAL_ORPHAN";
      synchronized (this.activeConnections) {
         List list = (List)this.activeConnections.get(s);
         if (list == null) {
            list = new ArrayList();
            this.activeConnections.put(s, list);
         }

         list.add(connection);
      }
   }

   public void setProxies(List newProxies) {
      this.proxies = newProxies;
   }

   public List getProxies() {
      return Collections.unmodifiableList(this.proxies);
   }

   public void assignProxy(String assignmentKey, String proxyId) {
      if (proxyId == null) {
         this.assignments.remove(assignmentKey);
      } else {
         this.assignments.put(assignmentKey, proxyId);
      }
   }

   public ProxyInfo getProxyForCurrentThread() {
      Integer integer = MIDletBridge.getThreadSlotId();
      if (integer == null) {
         MicroEmulator microemulator = MIDletBridge.getMicroEmulator();
         if (microemulator instanceof SlotMicroEmulator) {
            integer = ((SlotMicroEmulator)microemulator).getSlotId();
         }
      }

      if (integer == null) {
         RecordStoreManager recordstoremanager = MIDletBridge.getRecordStoreManager();
         if (recordstoremanager instanceof FileRecordStoreManager) {
            int i = ((FileRecordStoreManager)recordstoremanager).getSlotId();
            if (i > 0) {
               integer = i;
            }
         }
      }

      if (integer == null) {
         String s4 = Thread.currentThread().getName();
         if (s4 != null) {
            if (s4.startsWith("SlotLoader-")) {
               try {
                  integer = Integer.valueOf(s4.substring(11));
               } catch (Exception exception1) {
               }
            } else if (s4.startsWith("Slot-")) {
               try {
                  integer = Integer.valueOf(s4.substring(5));
               } catch (Exception exception) {
               }
            }
         }
      }

      if (integer != null && integer > 0) {
         String s6 = (String)this.assignments.get("slot_" + integer);
         if (s6 != null) {
            ProxyInfo proxyinfo = this.getProxyById(s6);
            if (proxyinfo != null && proxyinfo.isEnabled()) {
               return proxyinfo;
            }
         }

         return null;
      } else {
         String s5 = MIDletBridge.getAppProperty("MIDlet-Name");
         String s7 = null;
         StackTraceElement[] astacktraceelement = Thread.currentThread().getStackTrace();

         for (int j = 0; j < astacktraceelement.length; j++) {
            String s = astacktraceelement[j].getClassName();
            if (!s.startsWith("java.") && !s.startsWith("org.microemu.") && !s.startsWith("sun.")) {
               String s1 = (String)this.classToMidletId.get(s);
               if (s1 != null) {
                  s7 = (String)this.assignments.get(s1);
               }

               if (s7 == null && s.contains(".")) {
                  String s2 = s.substring(0, s.indexOf(46) + 1);

                  for (Entry entry : (Iterable<Entry>) (Object) (this.classToMidletId.entrySet())) {
                     String s3 = (String)entry.getKey();
                     if (s3.startsWith(s2)) {
                        s7 = (String)this.assignments.get(entry.getValue());
                        if (s7 != null) {
                           break;
                        }
                     }
                  }
               }

               if (s7 != null) {
                  break;
               }
            }
         }

         if (s7 == null) {
            MIDlet midlet = MIDletBridge.getCurrentMIDlet();
            if (midlet != null) {
               s7 = this.findProxyByMIDlet(midlet, s5);
            }
         }

         if (s7 == null && s5 != null) {
            s7 = (String)this.assignments.get(s5);
         }

         if (s7 != null) {
            ProxyInfo proxyinfo1 = this.getProxyById(s7);
            if (proxyinfo1 != null && proxyinfo1.isEnabled()) {
               return proxyinfo1;
            }
         }

         return null;
      }
   }

   public ProxyInfo getProxyById(String proxyId) {
      if (proxyId == null) {
         return null;
      }

      for (int i = 0; i < this.proxies.size(); i++) {
         ProxyInfo proxyinfo = (ProxyInfo)this.proxies.get(i);
         if (proxyinfo.getId().equals(proxyId)) {
            return proxyinfo;
         }
      }

      return null;
   }

   public void updateProxy(ProxyInfo proxy) {
      for (int i = 0; i < this.proxies.size(); i++) {
         ProxyInfo proxyinfo = (ProxyInfo)this.proxies.get(i);
         if (proxyinfo.getId().equals(proxy.getId())) {
            this.proxies.set(i, proxy);
            this.triggerGlobalReconnect();
            return;
         }
      }
   }

   public void addProxy(ProxyInfo proxy) {
      this.proxies.add(proxy);
   }
}
