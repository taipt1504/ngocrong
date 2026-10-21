package org.microemu.app;

import emu.CommonAutoTestsThread;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.Authenticator;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.URL;
import java.net.URLConnection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import java.util.Map.Entry;
import java.util.jar.Attributes;
import java.util.jar.JarInputStream;
import java.util.jar.Attributes.Name;
import java.util.zip.ZipException;
import javax.microedition.midlet.MIDlet;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.MIDletEntry;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.classloader.ExtensionsClassLoader;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.classloader.MIDletClassLoaderConfig;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.ResponseInterfaceListener;
import org.microemu.app.ui.StatusBarListener;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.app.util.IOUtils;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.app.util.MIDletThread;
import org.microemu.app.util.MidletURLReference;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.log.Logger;
import org.microemu.log.StdOutAppender;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.ImplementationInitialization;
import org.microemu.microedition.io.ConnectorImpl;
import org.microemu.util.Base64Coder;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;
import org.microemu.util.MemoryRecordStoreManager;

public class Common implements MicroEmulator, CommonInterface {
   public static StatusBarListener statusBarListener = null;
   public static Common instance;
   public static Class class$org$microemu$app$util$MIDletTimer;
   public static Class class$java$io$Serializable;
   public static Class class$org$microemu$microedition$ImplementationInitialization;
   public static Class class$org$microemu$Injected;
   public static Class class$org$microemu$app$util$MIDletTimerTask;
   public static Launcher launcher;
   public static Class class$org$microemu$app$util$MIDletThread;
   public JadProperties jad = new JadProperties();
   public JadProperties manifest = new JadProperties();
   public ResponseInterfaceListener responseInterfaceListener = null;
   public Vector extensions = new Vector();
   public boolean useSystemClassLoader = false;
   public boolean autoTests = false;
   public String propertiesJad = null;
   public String midletClassOrUrl = null;
   public String jadURL = null;
   public Object destroyNotify = new Object();
   public boolean exitOnMIDletDestroy = false;
   public EmulatorContext emulatorContext;
   public ExtensionsClassLoader extensionsClassLoader;
   public RecordStoreManager recordStoreManager;
   public MIDletClassLoaderConfig mIDletClassLoaderConfig;

   public void runAutoTests(String urlString, boolean exitAtTheEnd) {
      Common common = instance;
      new CommonAutoTestsThread(this, "AutoTestsThread", common, urlString, exitAtTheEnd).start();
   }

   public static void openMIDletUrlAsync(final String urlString) {
      Thread thread = new Thread(new Runnable() {
         @Override
         public void run() {
            try {
               Common.openMIDletUrlSafe(urlString);
            } catch (Throwable throwable) {
               Message.error("Error", "Unable to open " + urlString + ", " + Message.getCauseMessage(throwable), throwable);
            }
         }
      }, "OpenMIDletThread");
      thread.setDaemon(true);
      thread.start();
   }

   public void notifyImplementationMIDletDestroyed() {
      Iterator iterator = this.extensions.iterator();

      while (iterator.hasNext()) {
         ((ImplementationInitialization)iterator.next()).notifyMIDletDestroyed();
      }
   }

   @Override
   public String getAppProperty(String key) {
      if (key.equals("microedition.platform")) {
         return "MicroEmulator";
      }

      if (key.equals("microedition.profiles")) {
         return "MIDP-2.0";
      }

      if (key.equals("microedition.configuration")) {
         return "CLDC-1.0";
      }

      if (key.equals("microedition.locale")) {
         return Locale.getDefault().getLanguage();
      }

      if (key.equals("microedition.encoding")) {
         return System.getProperty("file.encoding");
      }

      String s;
      if ((s = this.jad.getProperty(key)) == null) {
         s = this.manifest.getProperty(key);
      }

      return s;
   }

   @Override
   public void notifyDestroyed(MIDletContext midletContext) {
      Logger.debug("notifyDestroyed");
      this.notifyImplementationMIDletDestroyed();
      this.startLauncher(midletContext);
   }

   public MIDletContext startMidlet(Class midletClass, MIDletAccess previousMidletAccess) {
      try {
         if (previousMidletAccess != null) {
            previousMidletAccess.destroyApp(true);
         }
      } catch (Throwable throwable) {
         Message.error("Unable to destroy MIDlet, " + Message.getCauseMessage(throwable), throwable);
      }

      MIDletContext midletcontext;
      MIDletBridge.setThreadMIDletContext(midletcontext = new MIDletContext());
      MIDletBridge.getRecordStoreManager().init(MIDletBridge.getMicroEmulator());

      MIDletContext midletcontext1;
      try {
         MIDlet midlet;
         try {
            Object object;
            if (!((object = midletClass.newInstance()) instanceof MIDlet)) {
               Message.error("Error starting MIDlet", "Class " + midletClass.getName() + " should extend MIDlet");
               return null;
            }

            midlet = (MIDlet)object;
         } catch (Throwable throwable2) {
            Message.error("Error starting MIDlet", "Unable to create MIDlet, " + Message.getCauseMessage(throwable2), throwable2);
            MIDletBridge.destroyMIDletContext(midletcontext);
            return null;
         }

         try {
            if (midletcontext.getMIDlet() != midlet) {
               throw new Error("MIDlet Context corrupted");
            }

            midletcontext.getMIDletAccess().startApp();
            launcher.setCurrentMIDlet(midlet);
            MIDletBridge.setCurrentMIDlet(midlet);
            this.notifyImplementationMIDletStart();
            midletcontext1 = midletcontext;
         } catch (Throwable throwable1) {
            Message.error("Error starting MIDlet", "Unable to start MIDlet, " + Message.getCauseMessage(throwable1), throwable1);
            MIDletBridge.destroyMIDletContext(midletcontext);
            return null;
         }
      } finally {
         MIDletBridge.setThreadMIDletContext((MIDletContext)null);
      }

      return midletcontext1;
   }

   public static MIDletClassLoader callB(Common common, boolean forJad) throws Throwable {
      return common.createMIDletClassLoader(true);
   }

   public void handleStartMidletException(Throwable e) {
   }

   @Override
   public Launcher getLauncher() {
      return launcher;
   }

   public static JadProperties callB(String urlString) throws IOException {
      return loadJadProperties(urlString);
   }

   public void notifyImplementationMIDletStart() {
      Iterator iterator = this.extensions.iterator();

      while (iterator.hasNext()) {
         ((ImplementationInitialization)iterator.next()).notifyMIDletStart();
      }
   }

   public static MIDletContext callA(Common common, Class midletClass, MIDletAccess previousMidletAccess) {
      return common.startMidlet(midletClass, previousMidletAccess);
   }

   @Override
   public int checkPermission(String permission) {
      return MIDletSystemProperties.getPermission(permission);
   }

   public void loadJar(String jadUrl, String jarUrl, MIDletClassLoader midletClassLoader) throws ClassNotFoundException {
      if (jarUrl == null) {
         throw new ClassNotFoundException("Cannot find MIDlet-Jar-URL property in jad");
      }

      Logger.debug("openJar", jarUrl);
      dispose();
      MIDletBridge.clear();
      this.setResponseInterface(false);

      try {
         URL url;
         try {
            url = new URL(jarUrl);
         } catch (MalformedURLException malformedurlexception2) {
            if (jadUrl == null) {
               Logger.error("Unable to find jar url", malformedurlexception2);
               this.setResponseInterface(true);
               return;
            }

            try {
               url = new URL(jadUrl.substring(0, jadUrl.lastIndexOf(47) + 1) + jarUrl);
               this.jad.setCorrectedJarURL(url.toExternalForm());
               Logger.debug("openJar url", url);
            } catch (MalformedURLException malformedurlexception1) {
               Logger.error("Unable to find jar url", malformedurlexception1);
               this.setResponseInterface(true);
               return;
            }
         }

         if (url.getUserInfo() != null) {
            String s;
            if ((s = this.saveJar2TmpFile(jarUrl, true)) == null) {
               return;
            }

            try {
               url = new URL(s);
            } catch (MalformedURLException malformedurlexception) {
               Logger.error("Unable to open tmporary jar url", malformedurlexception);
            }
         }

         midletClassLoader.addURL(url);
         Launcher.removeMIDletEntries();
         this.manifest.clear();
         InputStream inputstream = null;

         try {
            if ((inputstream = midletClassLoader.getResourceAsStream("META-INF/MANIFEST.MF")) == null) {
               if (!this.describeJarProblem(url, midletClassLoader)) {
                  Message.error("Unable to find MANIFEST in MIDlet jar");
               }

               return;
            }

            this.manifest.read(inputstream);

            Attributes attributes;
            for (Name name : (Iterable<Name>) (Object) ((attributes = this.manifest.getMainAttributes()).keySet())) {
               String s1 = (String)attributes.get(name);
               this.jad.getMainAttributes().put(name, s1);
            }
         } catch (IOException ioexception) {
            Message.error("Unable to read MANIFEST", ioexception);
         } finally {
            IOUtils.closeQuietly(inputstream);
         }

         Launcher.setSuiteName(this.jad.getSuiteName());
         Enumeration enumeration = this.jad.getMidletEntries().elements();

         while (enumeration.hasMoreElements()) {
            JadMidletEntry jadmidletentry = (JadMidletEntry)enumeration.nextElement();
            Class oclass = midletClassLoader.loadClass(jadmidletentry.getClassName());
            Launcher.addMIDletEntry(new MIDletEntry(jadmidletentry.getName(), oclass));
         }

         this.startLauncher(MIDletBridge.getMIDletContext());
         setStatusBar("");
      } finally {
         this.setResponseInterface(true);
      }
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public boolean initParams(List params, DeviceEntry defaultDevice, Class defaultDeviceClass) throws ConfigurationException {
      boolean flag = false;
      MIDletClassLoaderConfig midletclassloaderconfig = new MIDletClassLoaderConfig();
      Class oclass = null;
      String s = null;
      int i = -1;
      int j = -1;
      RecordStoreManager recordstoremanager = null;
      Iterator iterator = params.iterator();

      while (iterator.hasNext()) {
         String s2 = (String)iterator.next();
         iterator.remove();
         if (s2.equals("--help") || s2.equals("-help")) {
            System.out.println(usage());
            System.exit(0);
         } else if (s2.equals("--id")) {
            Config.setEmulatorID((String)iterator.next());
            iterator.remove();
         } else if (s2.equals("--appclasspath") || s2.equals("-appclasspath") || s2.equals("-appcp")) {
            midletclassloaderconfig.addAppClassPath((String)iterator.next());
            iterator.remove();
         } else if (s2.equals("--appclass")) {
            midletclassloaderconfig.addAppClass((String)iterator.next());
            iterator.remove();
         } else if (s2.startsWith("-Xautotest:")) {
            this.autoTests = true;
            this.jadURL = s2.substring(11);
         } else if (s2.equals("-Xautotest")) {
            this.autoTests = true;
         } else if (s2.equals("--propertiesjad")) {
            File file1 = new File((String)iterator.next());
            iterator.remove();
            this.propertiesJad = file1.exists() ? IOUtils.getCanonicalFileURL(file1) : s2;
         } else if (s2.equals("--appclassloader")) {
            midletclassloaderconfig.setDelegationType((String)iterator.next());
            iterator.remove();
         } else if (s2.equals("--usesystemclassloader")) {
            this.useSystemClassLoader = true;
            midletclassloaderconfig.setDelegationType("system");
         } else if (!s2.equals("-d") && !s2.equals("--device")) {
            if (s2.equals("--resizableDevice")) {
               i = Integer.parseInt((String)iterator.next());
               iterator.remove();
               j = Integer.parseInt((String)iterator.next());
               iterator.remove();
               s = "org/microemu/device/resizable/device.xml";
            } else if (s2.equals("--rms")) {
               if (iterator.hasNext()) {
                  String s3 = (String)iterator.next();
                  iterator.remove();
                  if (s3.equals("file")) {
                     recordstoremanager = new FileRecordStoreManager();
                  } else if (s3.equals("memory")) {
                     recordstoremanager = new MemoryRecordStoreManager();
                  }
               }
            } else if (s2.equals("--classpath") || s2.equals("-classpath") || s2.equals("-cp")) {
               getExtensionsClassLoader().addClasspath((String)iterator.next());
               iterator.remove();
            } else if (s2.equals("--impl")) {
               this.registerImplementation((String)iterator.next(), (Map)null, true);
               iterator.remove();
            } else if (s2.equals("--quit")) {
               this.exitOnMIDletDestroy = true;
            } else if (s2.equals("--logCallLocation")) {
               Logger.setLocationEnabled(Boolean.valueOf((String)iterator.next()));
            } else if (s2.equals("--traceClassLoading")) {
               MIDletClassLoader.traceClassLoading = true;
            } else if (s2.equals("--traceSystemClassLoading")) {
               MIDletClassLoader.traceSystemClassLoading = true;
            } else if (s2.equals("--enhanceCatchBlock")) {
               MIDletClassLoader.enhanceCatchBlock = true;
            } else if (s2.equals("--quiet")) {
               StdOutAppender.enabled = false;
            } else if (!s2.equals("--headless")) {
               if (s2.startsWith("--")) {
                  Logger.warn("Unknown argument " + s2);
               } else {
                  this.midletClassOrUrl = s2;
               }
            }
         } else if (iterator.hasNext()) {
            String s1 = (String)iterator.next();
            iterator.remove();
            if (!s1.toLowerCase().endsWith(".xml")) {
               try {
                  oclass = Class.forName(s1);
               } catch (ClassNotFoundException classnotfoundexception1) {
               }
            }

            if (oclass == null) {
               s = s1;
            }
         }
      }

      this.mIDletClassLoaderConfig = midletclassloaderconfig;
      ClassLoader classloader = getExtensionsClassLoader();
      if (s != null) {
         try {
            this.setDevice(DeviceImpl.create(this.emulatorContext, classloader, s, defaultDeviceClass));
            DeviceDisplayImpl devicedisplayimpl = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay();
            if (i != -1 && j != -1) {
               devicedisplayimpl.setDisplayRectangle(new Rectangle(0, 0, i, j));
            }
         } catch (IOException ioexception1) {
            Logger.error(ioexception1);
         }
      }

      if (DeviceFactory.getDevice() == null) {
         try {
            if (oclass == null) {
               if (defaultDevice.getFileName() != null) {
                  URL[] aurl;
                  (aurl = new URL[1])[0] = new File(Config.getConfigPath(), defaultDevice.getFileName()).toURI().toURL();
                  classloader = createExtensionsClassLoader(aurl);
               }

               this.setDevice(DeviceImpl.create(this.emulatorContext, classloader, defaultDevice.getDescriptorLocation(), defaultDeviceClass));
               flag = true;
            } else {
               DeviceImpl deviceimpl;
               (deviceimpl = (DeviceImpl)oclass.newInstance()).init(this.emulatorContext);
               this.setDevice(deviceimpl);
            }
         } catch (InstantiationException instantiationexception1) {
            Logger.error(instantiationexception1);
         } catch (IllegalAccessException illegalaccessexception1) {
            Logger.error(illegalaccessexception1);
         } catch (IOException ioexception) {
            Logger.error(ioexception);
         }
      }

      try {
         (launcher = new Launcher(this)).setCurrentMIDlet(launcher);
      } finally {
         MIDletBridge.setThreadMIDletContext((MIDletContext)null);
      }

      if (this.getRecordStoreManager() == null) {
         if (recordstoremanager == null) {
            String s4;
            if ((s4 = Config.getRecordStoreManagerClassName()) != null) {
               try {
                  Class oclass1 = Class.forName(s4);
                  this.setRecordStoreManager((RecordStoreManager)oclass1.newInstance());
               } catch (ClassNotFoundException classnotfoundexception) {
                  Logger.error(classnotfoundexception);
               } catch (InstantiationException instantiationexception) {
                  Logger.error(instantiationexception);
               } catch (IllegalAccessException illegalaccessexception) {
                  Logger.error(illegalaccessexception);
               }
            }

            if (this.getRecordStoreManager() == null) {
               this.setRecordStoreManager(new FileRecordStoreManager());
            }
         } else {
            this.setRecordStoreManager(recordstoremanager);
         }
      }

      return flag;
   }

   public void openMIDletUrl(String urlString) throws Throwable {
      this.midletClassOrUrl = urlString;
      if (!this.autoTests) {
         MIDletClassLoader midletclassloader = this.createMIDletClassLoader(true);
         String s = urlString;
         Common common = this;

         try {
            setStatusBar("Loading...");
            common.jad.clear();
            if (s.toLowerCase().endsWith(".jad")) {
               Logger.debug("openJad", s);
               common.jad = loadJadProperties(s);
               common.loadJar(s, common.jad.getJarURL(), midletclassloader);
            } else {
               common.jad.setCorrectedJarURL(s);
               common.loadJar((String)null, s, midletclassloader);
            }

            Config.getUrlsMRU().push(new MidletURLReference(common.jad.getSuiteName(), s));
         } catch (MalformedURLException malformedurlexception) {
            throw malformedurlexception;
         } catch (ClassNotFoundException classnotfoundexception) {
            Logger.error(classnotfoundexception);
            throw new IOException(classnotfoundexception.getMessage());
         } catch (FileNotFoundException filenotfoundexception) {
            Message.error("File Not found", s, filenotfoundexception);
         } catch (NullPointerException nullpointerexception) {
            Logger.error("Cannot open jad", s, nullpointerexception);
         } catch (IllegalArgumentException illegalargumentexception) {
            Logger.error("Cannot open jad", s, illegalargumentexception);
            return;
         }
      } else {
         this.runAutoTests(urlString, false);
      }
   }

   public String saveJar2TmpFile(String jarUrl, boolean reportError) {
      InputStream inputstream = null;

      try {
         URL url;
         URLConnection urlconnection = (url = new URL(this.jad.getJarURL())).openConnection();
         if (url.getUserInfo() != null) {
            String s = new String(Base64Coder.encode(url.getUserInfo().getBytes("UTF-8")));
            urlconnection.setRequestProperty("Authorization", "Basic " + s);
         }

         inputstream = urlconnection.getInputStream();
         File file1 = null;
         String s1;
         if ((s1 = MIDletSystemProperties.getSystemProperty("java.io.tmpdir")) != null
            && !(file1 = new File(s1, "microemulator-apps-" + MIDletSystemProperties.getSystemProperty("user.name"))).exists()
            && !file1.mkdirs()) {
            file1 = null;
         }

         File file2;
         (file2 = File.createTempFile("me2-app-", ".jar", file1)).deleteOnExit();
         IOUtils.copyToFile(inputstream, file2);
         return IOUtils.getCanonicalFileClassLoaderURL(file2);
      } catch (IOException ioexception) {
         if (reportError) {
            Message.error("Unable to open jar " + jarUrl, ioexception);
         }
      } finally {
         IOUtils.closeQuietly(inputstream);
      }

      return null;
   }

   public static Object getDestroyNotify(Common common) {
      return common.destroyNotify;
   }

   public static void dispose() {
      MIDletAccess midletaccess;
      if ((midletaccess = MIDletBridge.getMIDletAccess()) != null) {
         midletaccess.destroyApp(true);
      }

      DeviceFactory.getDevice().getInputMethod().dispose();
   }

   public void setResponseInterface(boolean state) {
      if (this.responseInterfaceListener != null) {
         this.responseInterfaceListener.stateChanged(state);
      }
   }

   public void loadImplementationsFromConfig() {
      for (Entry entry : (Iterable<Entry>) (Object) (Config.getExtensions().entrySet())) {
         this.registerImplementation((String)entry.getKey(), (Map)entry.getValue(), false);
      }
   }

   public Device getDevice() {
      return DeviceFactory.getDevice();
   }

   public static ExtensionsClassLoader getExtensionsClassLoader() {
      if (instance.extensionsClassLoader == null) {
         instance.extensionsClassLoader = new ExtensionsClassLoader(new URL[0], instance.getClass().getClassLoader());
      }

      return instance.extensionsClassLoader;
   }

   public void setDevice(Device device) {
      MIDletSystemProperties.setDevice(device);
      DeviceFactory.setDevice(device);
   }

   @Override
   public void initMIDlet(boolean startMidlet) throws Throwable {
      Class oclass = null;
      if (this.midletClassOrUrl != null && isMIDletUrlExtension(this.midletClassOrUrl)) {
         File file1;
         String s = (file1 = new File(this.midletClassOrUrl)).exists() ? IOUtils.getCanonicalFileURL(file1) : this.midletClassOrUrl;
         this.openMIDletUrl(s);
      } else if (this.midletClassOrUrl != null) {
         this.useSystemClassLoader = this.mIDletClassLoaderConfig.isClassLoaderDisabled();
         if (!this.useSystemClassLoader) {
            MIDletClassLoader midletclassloader = this.createMIDletClassLoader(false);

            try {
               midletclassloader.addClassURL(this.midletClassOrUrl);
               oclass = midletclassloader.loadClass(this.midletClassOrUrl);
            } catch (MalformedURLException malformedurlexception) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(malformedurlexception), malformedurlexception);
               return;
            } catch (NoClassDefFoundError noclassdeffounderror) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(noclassdeffounderror), noclassdeffounderror);
               return;
            } catch (ClassNotFoundException classnotfoundexception1) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(classnotfoundexception1), classnotfoundexception1);
               return;
            }
         } else {
            try {
               oclass = instance.getClass().getClassLoader().loadClass(this.midletClassOrUrl);
            } catch (ClassNotFoundException classnotfoundexception) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(classnotfoundexception), classnotfoundexception);
               return;
            }
         }
      }

      if (this.autoTests) {
         if (this.jadURL != null) {
            this.runAutoTests(this.jadURL, true);
            return;
         }
      } else {
         if (oclass != null && this.propertiesJad != null) {
            try {
               this.jad = loadJadProperties(this.propertiesJad);
            } catch (IOException ioexception) {
               Logger.error("Cannot load " + this.propertiesJad + " URL", ioexception);
            }
         }

         boolean flag = false;
         if (oclass == null) {
            MIDletEntry midletentry = launcher.getSelectedMidletEntry();
            if (startMidlet && midletentry != null) {
               flag = null != this.startMidlet(midletentry.getMIDletClass(), MIDletBridge.getMIDletAccess());
            }
         } else {
            flag = null != this.startMidlet(oclass, MIDletBridge.getMIDletAccess());
         }

         if (!flag) {
            this.startLauncher(MIDletBridge.getMIDletContext());
         }
      }
   }

   public static void openMIDletUrlSafe(String urlString) throws Throwable {
      instance.openMIDletUrl(urlString);
   }

   public boolean describeJarProblem(URL jarUrl, MIDletClassLoader midletClassLoader) {
      InputStream inputstream = null;
      JarInputStream jarinputstream = null;
      boolean flag = false;

      label186: {
         label185: {
            label184: {
               label183: {
                  label182: {
                     label181: {
                        label180: {
                           try {
                              flag = true;
                              String s = "Unable to open jar " + jarUrl;

                              URLConnection urlconnection;
                              try {
                                 urlconnection = jarUrl.openConnection();
                              } catch (IOException ioexception) {
                                 Message.error(s, ioexception);
                                 flag = false;
                                 break label186;
                              }

                              try {
                                 inputstream = urlconnection.getInputStream();
                              } catch (FileNotFoundException filenotfoundexception) {
                                 Message.error("The system cannot find the jar file " + jarUrl, filenotfoundexception);
                                 flag = false;
                                 break label185;
                              } catch (IOException ioexception1) {
                                 Message.error(s, ioexception1);
                                 flag = false;
                                 break label184;
                              }

                              try {
                                 jarinputstream = new JarInputStream(inputstream);
                              } catch (IOException ioexception2) {
                                 Message.error(s, ioexception2);
                                 flag = false;
                                 break label183;
                              }

                              try {
                                 if (jarinputstream.getNextJarEntry() == null) {
                                    Message.error("Empty jar " + jarUrl);
                                    flag = false;
                                    break label180;
                                 }

                                 while (jarinputstream.getNextJarEntry() != null) {
                                 }

                                 flag = false;
                              } catch (ZipException zipexception) {
                                 Message.error("Problem reading jar " + jarUrl, zipexception);
                                 flag = false;
                                 break label182;
                              } catch (IOException ioexception3) {
                                 Message.error("Problem reading jar " + jarUrl, ioexception3);
                                 flag = false;
                                 break label181;
                              }
                           } finally {
                              if (flag) {
                                 IOUtils.closeQuietly(jarinputstream);
                                 IOUtils.closeQuietly(inputstream);
                              }
                           }

                           IOUtils.closeQuietly(jarinputstream);
                           IOUtils.closeQuietly(inputstream);
                           return false;
                        }

                        IOUtils.closeQuietly(jarinputstream);
                        IOUtils.closeQuietly(inputstream);
                        return true;
                     }

                     IOUtils.closeQuietly(jarinputstream);
                     IOUtils.closeQuietly(inputstream);
                     return true;
                  }

                  IOUtils.closeQuietly(jarinputstream);
                  IOUtils.closeQuietly(inputstream);
                  return true;
               }

               IOUtils.closeQuietly((InputStream)null);
               IOUtils.closeQuietly(inputstream);
               return true;
            }

            IOUtils.closeQuietly((InputStream)null);
            IOUtils.closeQuietly((InputStream)null);
            return true;
         }

         IOUtils.closeQuietly((InputStream)null);
         IOUtils.closeQuietly((InputStream)null);
         return true;
      }

      IOUtils.closeQuietly((InputStream)null);
      IOUtils.closeQuietly((InputStream)null);
      return true;
   }

   public void setStatusBarListener(StatusBarListener listener) {
      statusBarListener = listener;
   }

   public static String usage() {
      return "[(-d | --device) ({device descriptor} | {device class name}) ] \n[--rms (file | memory)] \n[--id EmulatorID ] \n[--impl {JSR implementation class name}]\n[(--classpath|-cp) <JSR CLASSPATH>]\n[(--appclasspath|--appcp) <MIDlet CLASSPATH>]\n[--appclass <library class name>]\n[--appclassloader strict|relaxed|delegating|system] \n[-Xautotest:<JAD file url>\n[--quit]\n[--logCallLocation true|false]\n[--traceClassLoading\n[--traceSystemClassLoading]\n[--enhanceCatchBlock]\n][--resizableDevice {width} {height}]\n(({MIDlet class name} [--propertiesjad {jad file location}]) | {jad file location} | {jar file location})";
   }

   @Override
   public void destroyMIDletContext(MIDletContext midletContext) {
      if (midletContext != null && MIDletBridge.getMIDletContext() == midletContext && !midletContext.isLauncher()) {
         Logger.debug("destroyMIDletContext");
      }

      MIDletThread.contextDestroyed(midletContext);
      synchronized (this.destroyNotify) {
         this.destroyNotify.notifyAll();
      }
   }

   public static JadProperties loadJadProperties(String urlString) throws IOException {
      JadProperties jadproperties = new JadProperties();
      URL url;
      if ((url = new URL(urlString)).getUserInfo() == null) {
         jadproperties.read(url.openStream());
      } else {
         URLConnection urlconnection = url.openConnection();
         urlString = new String(Base64Coder.encode(url.getUserInfo().getBytes("UTF-8")));
         urlconnection.setRequestProperty("Authorization", "Basic " + urlString);
         jadproperties.read(urlconnection.getInputStream());
      }

      return jadproperties;
   }

   @Override
   public boolean platformRequest(String URL) {
      return this.emulatorContext.platformRequest(URL);
   }

   public static void setStatusBar(String text) {
      if (statusBarListener != null) {
         statusBarListener.statusBarChanged(text);
      }
   }

   @Override
   public InputStream getResourceAsStream(String name) {
      return this.emulatorContext.getResourceAsStream(name);
   }

   @Override
   public RecordStoreManager getRecordStoreManager() {
      return this.recordStoreManager;
   }

   public void setRecordStoreManager(RecordStoreManager manager) {
      this.recordStoreManager = manager;
   }

   public void setResponseInterfaceListener(ResponseInterfaceListener listener) {
      this.responseInterfaceListener = listener;
   }

   public static ClassLoader createExtensionsClassLoader(URL[] urls) {
      return new ExtensionsClassLoader(urls, getExtensionsClassLoader());
   }

   public Common(EmulatorContext context) throws Throwable {
      instance = this;
      this.emulatorContext = context;
      ImplFactory.instance();
      MIDletSystemProperties.initContext();
      ImplFactory.registerGCF("org.microemu.default", new ConnectorImpl());
      MIDletBridge.setMicroEmulator(this);
      Authenticator.setDefault(
         new Authenticator() {
            @Override
            public PasswordAuthentication getPasswordAuthentication() {
               ProxyInfo proxyinfo = ProxyManager.getInstance().getProxyForCurrentThread();
               return proxyinfo != null && proxyinfo.getUsername() != null && !proxyinfo.getUsername().isEmpty()
                  ? new PasswordAuthentication(proxyinfo.getUsername(), proxyinfo.getPassword().toCharArray())
                  : null;
            }
         }
      );
   }

   public static boolean isMIDletUrlExtension(String nameString) {
      if (nameString == null) {
         return false;
      }

      int i;
      if ((nameString.startsWith("http://") || nameString.startsWith("https://")) && (i = nameString.lastIndexOf(63)) != -1) {
         nameString = nameString.substring(0, i);
      }

      return (i = nameString.lastIndexOf(46)) == -1
         ? false
         : nameString.substring(i + 1, nameString.length()).toLowerCase(Locale.ENGLISH).equals("jad")
            || nameString.substring(i + 1, nameString.length()).toLowerCase(Locale.ENGLISH).equals("jar");
   }

   public void startLauncher(MIDletContext midletContext) {
      if (midletContext == null || !midletContext.isLauncher()) {
         if (midletContext != null) {
            try {
               MIDletAccess midletaccess;
               if ((midletaccess = midletContext.getMIDletAccess()) != null) {
                  midletaccess.destroyApp(true);
               }
            } catch (Throwable throwable) {
               Logger.error("destroyApp error", throwable);
            }

            if (this.exitOnMIDletDestroy) {
               System.exit(0);
            }
         }

         try {
            MIDletBridge.getMIDletAccess(launcher = new Launcher(this)).startApp();
            Launcher launcherx = launcher;
            launcherx.setCurrentMIDlet(launcherx);
         } catch (Throwable throwable1) {
            Message.error("Unable to start launcher MIDlet, " + Message.getCauseMessage(throwable1), throwable1);
            this.handleStartMidletException(throwable1);
            return;
         } finally {
            MIDletBridge.setThreadMIDletContext((MIDletContext)null);
         }
      }
   }

   public void registerImplementation(String implClassName, Map properties, boolean notFoundError) {
      try {
         Class oclass = getExtensionsClassLoader().loadClass(implClassName);
         if (!(class$org$microemu$microedition$ImplementationInitialization == null
               ? (class$org$microemu$microedition$ImplementationInitialization = class$("org.microemu.microedition.ImplementationInitialization"))
               : class$org$microemu$microedition$ImplementationInitialization)
            .isAssignableFrom(oclass)) {
            Logger.debug("initialize implementation", implClassName);
            boolean flag = true;

            try {
               if (Modifier.isPublic(oclass.getConstructor((Class<?>[])null).getModifiers())) {
                  flag = false;
                  oclass.newInstance();
               }
            } catch (NoSuchMethodException nosuchmethodexception1) {
            }

            if (flag) {
               try {
                  Method method;
                  if (!Modifier.isStatic((method = oclass.getMethod("instance", (Class<?>[])null)).getModifiers())) {
                     Logger.debug("No known way to initialize implementation class");
                     return;
                  }

                  method.invoke(oclass, (Object[])null);
               } catch (NoSuchMethodException nosuchmethodexception) {
                  Logger.debug("No known way to initialize implementation class");
                  return;
               } catch (InvocationTargetException invocationtargetexception) {
                  Logger.debug("Unable to initialize Implementation", invocationtargetexception.getCause());
               }
            }

            return;
         }

         Object object = oclass.newInstance();
         HashMap hashmap;
         (hashmap = new HashMap()).put("emulatorID", Config.getEmulatorID());
         if (properties != null) {
            hashmap.putAll(properties);
         } else if ((properties = (Map)Config.getExtensions().get(implClassName)) != null) {
            hashmap.putAll(properties);
         }

         ((ImplementationInitialization)object).registerImplementation(hashmap);
         Logger.debug("implementation registered", implClassName);
         this.extensions.add(object);
      } catch (ClassNotFoundException classnotfoundexception) {
         if (!notFoundError) {
            Logger.warn("Implementation initialization " + classnotfoundexception);
            return;
         }

         Logger.error("Implementation initialization", classnotfoundexception);
      } catch (InstantiationException instantiationexception) {
         Logger.error("Implementation initialization", instantiationexception);
         return;
      } catch (IllegalAccessException illegalaccessexception) {
         Logger.error("Implementation initialization", illegalaccessexception);
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public MIDletClassLoader createMIDletClassLoader(boolean forJad) throws Throwable {
      MIDletClassLoader midletclassloader = new MIDletClassLoader(getExtensionsClassLoader());
      if (!(class$java$io$Serializable == null ? (class$java$io$Serializable = class$("java.io.Serializable")) : class$java$io$Serializable)
         .isAssignableFrom(class$org$microemu$Injected == null ? (class$org$microemu$Injected = class$("org.microemu.Injected")) : class$org$microemu$Injected)
         )
       {
         Logger.error("classpath configuration error, Wrong Injected class detected. microemu-injected module should emu.be after microemu-javase in eclipse");
      }

      if (this.mIDletClassLoaderConfig != null) {
         try {
            midletclassloader.configure(this.mIDletClassLoaderConfig, forJad);
         } catch (MalformedURLException malformedurlexception) {
            Message.error("Error", "Unable to find MIDlet classes, " + Message.getCauseMessage(malformedurlexception), malformedurlexception);
         }
      }

      midletclassloader.disableClassPreporcessing(
         class$org$microemu$Injected == null ? (class$org$microemu$Injected = class$("org.microemu.Injected")) : class$org$microemu$Injected
      );
      midletclassloader.disableClassPreporcessing(
         class$org$microemu$app$util$MIDletThread == null
            ? (class$org$microemu$app$util$MIDletThread = class$("org.microemu.app.util.MIDletThread"))
            : class$org$microemu$app$util$MIDletThread
      );
      midletclassloader.disableClassPreporcessing(
         class$org$microemu$app$util$MIDletTimer == null
            ? (class$org$microemu$app$util$MIDletTimer = class$("org.microemu.app.util.MIDletTimer"))
            : class$org$microemu$app$util$MIDletTimer
      );
      midletclassloader.disableClassPreporcessing(
         class$org$microemu$app$util$MIDletTimerTask == null
            ? (class$org$microemu$app$util$MIDletTimerTask = class$("org.microemu.app.util.MIDletTimerTask"))
            : class$org$microemu$app$util$MIDletTimerTask
      );
      MIDletResourceLoader.classLoader = midletclassloader;
      return midletclassloader;
   }
}
