package org.microemu.applet;

import emu.AppletMainEmulatorContext;
import emu.AppletMainRequestFocusListener;
import emu.MainStartAppThread;
import java.applet.Applet;
import java.awt.BorderLayout;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Locale;
import java.util.Vector;
import javax.microedition.midlet.MIDlet;
import javax.swing.Timer;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;
import org.microemu.util.MemoryRecordStoreManager;

public class Main extends Applet implements MicroEmulator {
   public static Class class$org$microemu$device$j2se$J2SEDevice;
   public static Class class$org$microemu$applet$Main;
   public MIDlet midlet = null;
   public JadProperties manifest = new JadProperties();
   public SwingDeviceComponent devicePanel = new SwingDeviceComponent();
   public EmulatorContext emulatorContext = new AppletMainEmulatorContext(this);
   public RecordStoreManager recordStoreManager;
   public String accessibleHost;

   @Override
   public boolean platformRequest(String url) {
      return this.emulatorContext.platformRequest(url);
   }

   @Override
   public Launcher getLauncher() {
      return null;
   }

   @Override
   public void init() {
      if (this.midlet == null) {
         MIDletSystemProperties.applyToJavaSystemProperties = false;
         MIDletBridge.setMicroEmulator(this);
         URL url;
         if ((url = this.getCodeBase()) != null) {
            this.accessibleHost = url.getHost();
         }

         this.recordStoreManager = new MemoryRecordStoreManager();
         this.setLayout(new BorderLayout());
         this.add(this.devicePanel, "Center");
         String s;
         DeviceImpl deviceimpl;
         if ((s = this.getParameter("device")) == null) {
            DeviceFactory.setDevice(deviceimpl = new J2SEDevice());

            try {
               deviceimpl.init(this.emulatorContext);
            } catch (IOException ioexception4) {
               throw new RuntimeException(ioexception4);
            }
         } else {
            try {
               DeviceFactory.setDevice(deviceimpl = (DeviceImpl)Class.forName(s).newInstance());
               deviceimpl.init(this.emulatorContext);
            } catch (ClassNotFoundException classnotfoundexception1) {
               try {
                  DeviceFactory.setDevice(
                     deviceimpl = DeviceImpl.create(
                        this.emulatorContext,
                        (class$org$microemu$applet$Main == null
                              ? (class$org$microemu$applet$Main = class$("org.microemu.applet.Main"))
                              : class$org$microemu$applet$Main)
                           .getClassLoader(),
                        s,
                        class$org$microemu$device$j2se$J2SEDevice == null
                           ? (class$org$microemu$device$j2se$J2SEDevice = class$("org.microemu.device.j2se.J2SEDevice"))
                           : class$org$microemu$device$j2se$J2SEDevice
                     )
                  );
               } catch (IOException ioexception3) {
                  Logger.error(classnotfoundexception1);
                  return;
               } catch (Throwable throwable) {
                  throw new RuntimeException(throwable);
               }
            } catch (IllegalAccessException illegalaccessexception) {
               Logger.error(illegalaccessexception);
               return;
            } catch (InstantiationException | IOException instantiationexception) {
               Logger.error(instantiationexception);
               return;
            }
         }

         this.devicePanel.init();
         this.manifest.clear();

         try {
            URL url1;
            if ((url1 = this.getClass().getClassLoader().getResource("META-INF/MANIFEST.MF")) != null) {
               this.manifest.read(url1.openStream());
               if (this.manifest.getProperty("MIDlet-Name") == null) {
                  this.manifest.clear();
               }
            }
         } catch (IOException ioexception2) {
            Logger.error(ioexception2);
         }

         String s1 = null;
         if ((s = this.getParameter("jad")) != null) {
            InputStream inputstream = null;

            try {
               inputstream = new URL(this.getCodeBase(), s).openStream();
               this.manifest.read(inputstream);
               Vector vector;
               if ((vector = this.manifest.getMidletEntries()).size() > 0) {
                  s1 = ((JadMidletEntry)vector.elementAt(0)).getClassName();
               }
            } catch (IOException ioexception1) {
            } finally {
               if (inputstream != null) {
                  try {
                     inputstream.close();
                  } catch (IOException ioexception) {
                  }
               }
            }
         }

         if (s1 == null && (s1 = this.getParameter("midlet")) == null) {
            Logger.debug("There is no midlet parameter");
         } else {
            String s2;
            if ((s2 = this.getParameter("maxfps")) != null) {
               try {
                  EventDispatcher.maxFps = Integer.parseInt(s2);
               } catch (NumberFormatException numberformatexception) {
               }
            }

            MIDletResourceLoader.classLoader = this.getClass().getClassLoader();

            Class oclass;
            try {
               oclass = Class.forName(s1);
            } catch (ClassNotFoundException classnotfoundexception) {
               Logger.error("Cannot find " + s1 + " MIDlet class");
               return;
            }

            try {
               this.midlet = (MIDlet)oclass.newInstance();
            } catch (Exception exception) {
               Logger.error("Cannot initialize " + oclass + " MIDlet class", exception);
               return;
            }

            if (((DeviceDisplayImpl)deviceimpl.getDeviceDisplay()).isResizable()) {
               this.resize(deviceimpl.getDeviceDisplay().getFullWidth(), deviceimpl.getDeviceDisplay().getFullHeight());
            } else {
               this.resize(deviceimpl.getNormalImage().getWidth(), deviceimpl.getNormalImage().getHeight());
            }
         }
      }
   }

   @Override
   public String getAppletInfo() {
      return "Title: MicroEmulator \nAuthor: Bartek Teodorczyk, 2001";
   }

   @Override
   public void start() {
      this.devicePanel.requestFocus();
      new MainStartAppThread(this, "midlet_starter").start();
      Timer timer;
      (timer = new Timer(1000, new AppletMainRequestFocusListener(this))).setRepeats(false);
      timer.start();
   }

   @Override
   public String[][] getParameterInfo() {
      return new String[][]{{"midlet", "MIDlet class name", "The MIDlet class name. This field is mandatory."}};
   }

   @Override
   public InputStream getResourceAsStream(String name) {
      return this.emulatorContext.getResourceAsStream(name);
   }

   public static SwingDeviceComponent getDevicePanel(Main main) {
      return main.devicePanel;
   }

   @Override
   public void destroyMIDletContext(MIDletContext midletContext) {
   }

   @Override
   public int checkPermission(String permission) {
      return 0;
   }

   @Override
   public void notifyDestroyed(MIDletContext midletContext) {
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static MIDlet getMidlet(Main applet) {
      return applet.midlet;
   }

   @Override
   public void destroy() {
      MIDletBridge.getMIDletAccess(this.midlet).destroyApp(true);
   }

   public Main() {
      this.devicePanel.addKeyListener(this.devicePanel);
   }

   @Override
   public String getAppProperty(String key) {
      if (key.equals("applet")) {
         return "yes";
      }

      if (key.equals("microedition.platform")) {
         key = "MicroEmulator";
      } else if (key.equals("microedition.profiles")) {
         key = "MIDP-2.0";
      } else if (key.equals("microedition.configuration")) {
         key = "CLDC-1.0";
      } else if (key.equals("microedition.locale")) {
         key = Locale.getDefault().getLanguage();
      } else if (key.equals("microedition.encoding")) {
         key = System.getProperty("file.encoding");
      } else if (key.equals("microemu.applet")) {
         key = "true";
      } else if (key.equals("microemu.accessible.host")) {
         key = this.accessibleHost;
      } else if (this.getParameter(key) != null) {
         key = this.getParameter(key);
      } else {
         key = this.manifest.getProperty(key);
      }

      return key;
   }

   @Override
   public RecordStoreManager getRecordStoreManager() {
      return this.recordStoreManager;
   }

   @Override
   public void stop() {
      MIDletBridge.getMIDletAccess(this.midlet).pauseApp();
   }
}
