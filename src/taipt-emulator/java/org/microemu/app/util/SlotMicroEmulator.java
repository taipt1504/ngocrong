package org.microemu.app.util;

import java.io.InputStream;
import java.util.Locale;
import java.util.Map;
import org.microemu.MIDletContext;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.swing.EmulatorSlotPanel;

public class SlotMicroEmulator implements MicroEmulator {
   public final Launcher launcher;
   public final RecordStoreManager recordStoreManager;
   public final EmulatorSlotPanel slotPanel;
   public Map<String, String> appProperties;

   @Override
   public void destroyMIDletContext(MIDletContext midletContext) {
      if (this.slotPanel != null) {
         this.slotPanel.onMidletDestroyed();
      }
   }

   @Override
   public RecordStoreManager getRecordStoreManager() {
      return this.recordStoreManager;
   }

   @Override
   public String getAppProperty(String key) {
      if ("microedition.platform".equals(key)) {
         return "MicroEmulator";
      }

      if ("microedition.profiles".equals(key)) {
         return "MIDP-2.0";
      }

      if ("microedition.configuration".equals(key)) {
         return "CLDC-1.1";
      }

      if ("microedition.locale".equals(key)) {
         return Locale.getDefault().getLanguage();
      }

      if ("microedition.encoding".equals(key)) {
         return System.getProperty("file.encoding", "UTF-8");
      }

      if (this.appProperties != null) {
         String s = this.appProperties.get(key);
         if (s != null) {
            return s;
         }
      }

      return null;
   }

   @Override
   public InputStream getResourceAsStream(String name) {
      return this.slotPanel != null && this.slotPanel.getSlotContext() != null ? this.slotPanel.getSlotContext().getResourceAsStream(name) : null;
   }

   public SlotMicroEmulator(Launcher midletLauncher, RecordStoreManager rmsManager, EmulatorSlotPanel panel) {
      this.launcher = midletLauncher;
      this.recordStoreManager = rmsManager;
      this.slotPanel = panel;
   }

   @Override
   public int checkPermission(String permission) {
      return 1;
   }

   @Override
   public void notifyDestroyed(MIDletContext midletContext) {
      if (this.slotPanel != null) {
         this.slotPanel.onMidletDestroyed();
      }
   }

   @Override
   public boolean platformRequest(String url) {
      return this.slotPanel != null && this.slotPanel.getSlotContext() != null ? this.slotPanel.getSlotContext().platformRequest(url) : false;
   }

   public int getSlotId() {
      return this.slotPanel != null ? this.slotPanel.getSlotId() : 0;
   }

   public void setAppProperties(Map<String, String> properties) {
      this.appProperties = properties;
   }

   @Override
   public Launcher getLauncher() {
      return this.launcher;
   }

   public EmulatorSlotPanel getSlotPanel() {
      return this.slotPanel;
   }

   public SlotMicroEmulator(RecordStoreManager rmsManager, EmulatorSlotPanel panel) {
      this(null, rmsManager, panel);
   }
}
