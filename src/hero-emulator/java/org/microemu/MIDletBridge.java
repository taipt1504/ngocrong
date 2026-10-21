package org.microemu;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.media.Player;
import javax.microedition.midlet.MIDlet;
import org.microemu.app.launcher.Launcher;

public class MIDletBridge {
   public static ThreadLocal threadMIDletContexts = new InheritableThreadLocal();
   public static Map midletContexts = new WeakHashMap();
   public static MicroEmulator emulator = null;
   public static MIDlet currentMIDlet = null;
   public static Map gameCanvasAccesses = new WeakHashMap();
   public static ArrayList players = new ArrayList();
   public static InheritableThreadLocal threadRms = new InheritableThreadLocal();
   public static InheritableThreadLocal threadEmulator = new InheritableThreadLocal();
   public static InheritableThreadLocal threadSlotId = new InheritableThreadLocal();

   public static GameCanvasKeyAccess getGameCanvasKeyAccess(GameCanvas gameCanvas) {
      return (GameCanvasKeyAccess)gameCanvasAccesses.get(gameCanvas);
   }

   public static void setThreadMIDletContext(MIDletContext midletContext) {
      threadMIDletContexts.set(midletContext);
   }

   public static int checkPermission(String permission) {
      return emulator.checkPermission(permission);
   }

   public static void destroyMIDletContext(MIDletContext midletContext) {
      if (midletContext != null) {
         MicroEmulator microemulator = midletContext.getMicroEmulator() != null ? midletContext.getMicroEmulator() : getMicroEmulator();
         if (microemulator != null && microemulator != emulator) {
            microemulator.destroyMIDletContext(midletContext);
         } else if (emulator != null) {
            emulator.destroyMIDletContext(midletContext);
         }

         for (int i = players.size() - 1; i >= 0; i--) {
            ((Player)players.get(i)).close();
         }

         players.clear();
         if (midletContexts.containsValue(midletContext)) {
            Iterator iterator = midletContexts.entrySet().iterator();

            while (iterator.hasNext()) {
               Entry entry;
               if ((entry = (Entry)iterator.next()).getValue() == midletContext) {
                  midletContexts.remove(entry.getKey());
                  return;
               }
            }
         }
      }
   }

   public static MIDletAccess getMIDletAccess() {
      MIDletContext midletcontext;
      return (midletcontext = getMIDletContext()) == null ? null : midletcontext.getMIDletAccess();
   }

   public static void addMediaPlayer(Player player) {
      players.add(player);
   }

   public static void setMicroEmulator(MicroEmulator microEmulator) {
      emulator = microEmulator;
   }

   public static void notifyDestroyed(MIDlet midlet) {
      MIDletContext midletcontext = midlet != null ? getMIDletContext(midlet) : null;
      if (midletcontext == null) {
         midletcontext = getMIDletContext();
      }

      MicroEmulator microemulator = midletcontext != null && midletcontext.getMicroEmulator() != null ? midletcontext.getMicroEmulator() : getMicroEmulator();
      if (microemulator != null) {
         microemulator.notifyDestroyed(midletcontext);
      } else if (emulator != null) {
         emulator.notifyDestroyed(midletcontext);
      }

      destroyMIDletContext(midletcontext);
   }

   public static RecordStoreManager getRecordStoreManager() {
      RecordStoreManager recordstoremanager = (RecordStoreManager)threadRms.get();
      if (recordstoremanager != null) {
         return recordstoremanager;
      }

      MicroEmulator microemulator = getMicroEmulator();
      return microemulator != null ? microemulator.getRecordStoreManager() : (emulator != null ? emulator.getRecordStoreManager() : null);
   }

   public static void removeMediaPlayer(Player player) {
      players.remove(player);
   }

   public static void setThreadRecordStoreManager(RecordStoreManager recordStoreManager) {
      threadRms.set(recordStoreManager);
   }

   public static void setThreadMicroEmulator(MicroEmulator microEmulator) {
      threadEmulator.set(microEmulator);
   }

   public static boolean platformRequest(String URL) {
      return emulator.platformRequest(URL);
   }

   public static MIDletContext getMIDletContext(MIDlet midlet) {
      return (MIDletContext)midletContexts.get(midlet);
   }

   public static MIDletAccess getMIDletAccess(MIDlet midlet) {
      return getMIDletContext(midlet).getMIDletAccess();
   }

   public static void setThreadSlotId(Integer slotId) {
      threadSlotId.set(slotId);
   }

   public static MIDletContext getMIDletContext() {
      MIDletContext midletcontext;
      return (midletcontext = (MIDletContext)threadMIDletContexts.get()) != null ? midletcontext : getMIDletContext(currentMIDlet);
   }

   public static void registerGameCanvasKeyAccess(GameCanvas gameCanvas, GameCanvasKeyAccess access) {
      gameCanvasAccesses.put(gameCanvas, access);
   }

   public static void setCurrentMIDlet(MIDlet midlet) {
      currentMIDlet = midlet;
   }

   public static Integer getThreadSlotId() {
      return (Integer)threadSlotId.get();
   }

   public static InputStream getResourceAsStream(Class origClass, String name) {
      if (origClass != null) {
         InputStream inputstream = origClass.getResourceAsStream(name);
         if (inputstream != null) {
            return inputstream;
         }

         String s = name.startsWith("/") ? name.substring(1) : "/" + name;
         inputstream = origClass.getResourceAsStream(s);
         if (inputstream != null) {
            return inputstream;
         }
      }

      MIDlet midlet = getCurrentMIDlet();
      if (midlet != null) {
         InputStream inputstream1 = midlet.getClass().getResourceAsStream(name);
         if (inputstream1 != null) {
            return inputstream1;
         }

         String s1 = name.startsWith("/") ? name.substring(1) : "/" + name;
         inputstream1 = midlet.getClass().getResourceAsStream(s1);
         if (inputstream1 != null) {
            return inputstream1;
         }
      }

      MicroEmulator microemulator = getMicroEmulator();
      return microemulator != null ? microemulator.getResourceAsStream(name) : (emulator != null ? emulator.getResourceAsStream(name) : null);
   }

   public static String getAppProperty(String key) {
      MicroEmulator microemulator = getMicroEmulator();
      return microemulator != null ? microemulator.getAppProperty(key) : (emulator != null ? emulator.getAppProperty(key) : null);
   }

   public static void clear() {
      currentMIDlet = null;
      Iterator iterator = midletContexts.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         if (((MIDletContext)(entry = (Entry)iterator.next()).getValue()).getMIDlet() instanceof Launcher) {
            midletContexts.clear();
            midletContexts.put(entry.getKey(), entry.getValue());
            return;
         }
      }

      midletContexts.clear();
   }

   public static MicroEmulator getMicroEmulator() {
      MicroEmulator microemulator = (MicroEmulator)threadEmulator.get();
      return microemulator != null ? microemulator : emulator;
   }

   public static void notifyDestroyed() {
      notifyDestroyed((MIDlet)null);
   }

   public static void registerMIDletAccess(MIDletAccess accessor) {
      MIDletContext midletcontext;
      if ((midletcontext = (MIDletContext)threadMIDletContexts.get()) == null) {
         setThreadMIDletContext(midletcontext = new MIDletContext());
      }

      midletcontext.setMIDletAccess(accessor);
      registerMIDletContext(midletcontext);
   }

   public static void removeMIDletContext(MIDletContext midletContext) {
      if (midletContext != null) {
         if (currentMIDlet == midletContext.getMIDlet()) {
            currentMIDlet = null;
         }

         midletContexts.values().remove(midletContext);
         if (midletContext.getMIDlet() != null) {
            midletContexts.remove(midletContext.getMIDlet());
         }
      }
   }

   public static MIDlet getCurrentMIDlet() {
      MIDletContext midletcontext;
      return (midletcontext = getMIDletContext()) == null ? null : midletcontext.getMIDlet();
   }

   public static void registerMIDletContext(MIDletContext midletContext) {
      midletContexts.put(midletContext.getMIDlet(), midletContext);
   }
}
