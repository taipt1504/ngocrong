package org.microemu.app;

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.AWTEventListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Vector;
import java.util.Map.Entry;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.ResponseInterfaceListener;
import org.microemu.app.ui.StatusBarListener;
import org.microemu.app.ui.swing.DropTransferHandler;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.JMRUMenu;
import org.microemu.app.ui.swing.MIDletUrlPanel;
import org.microemu.app.ui.swing.MemoryDialog;
import org.microemu.app.ui.swing.MultiScreenPanel;
import org.microemu.app.ui.swing.ProxyDialog;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;
import org.microemu.app.ui.swing.SleepGlassPane;
import org.microemu.app.ui.swing.SleepInfo;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.app.ui.swing.SwingErrorMessageDialogPanel;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.MemoryManager;
import org.microemu.app.util.SafeSecurityManager;
import org.microemu.app.util.SingleInstanceManager;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.log.Logger;
import org.microemu.log.QueueAppender;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;

public class Main extends JFrame {
   public static final String TITLE = "TaiPT.DEV Emulator";
   public static final String ABOUT = "Modified by: TaiPT.DEV";

   /** The official Ngọc Rồng Online icon (from the PC client 2.5.2) in every size, for window title bars and task bars. */
   public static List<java.awt.Image> iconImages() {
      List<java.awt.Image> list = new ArrayList<>();
      String[] names = {"icon16", "icon", "icon48", "icon64", "icon128", "icon256"};
      for (String n : names) {
         URL url = Main.class.getResource("/org/microemu/" + n + ".png");
         if (url != null) list.add(Toolkit.getDefaultToolkit().getImage(url));
      }
      return list;
   }

   /** macOS Dock icon (java.awt.Taskbar, Java 9+; by reflection as the sources compile for Java 8). */
   private static void setDockIcon() {
      try {
         Class<?> taskbar = Class.forName("java.awt.Taskbar");
         Object bar = taskbar.getMethod("getTaskbar").invoke(null);
         URL url = Main.class.getResource("/org/microemu/icon256.png");
         taskbar.getMethod("setIconImage", java.awt.Image.class).invoke(bar, Toolkit.getDefaultToolkit().getImage(url));
      } catch (Throwable ignored) {
         // Java 8, or a platform without a task bar icon
      }
   }
   public static Main instance = null;
   public boolean isSleeping = false;
   public long lastActivityTime = System.currentTimeMillis();
   public SwingSelectDevicePanel selectDevicePanel;
   public MIDletUrlPanel midletUrlPanel;
   public JFileChooser fileChooser;
   public JFileChooser captureFileChooser;
   public JLabel lblCpuRam;
   public JLabel statusBar;
   public JButton resizeButton;
   public ResizeDeviceDisplayDialog resizeDeviceDisplayDialog;
   public EmulatorContext emulatorContext;
   public ActionListener menuOpenMIDletFileListener;
   public ActionListener menuOpenMIDletURLListener;
   public ActionListener menuCloseMidletListener;
   public ActionListener menuSaveForWebListener;
   public ActionListener menuStartCaptureListener;
   public ActionListener menuStopCaptureListener;
   public ActionListener menuMIDletNetworkConnectionListener;
   public ActionListener menuAutoSleepListener;
   public ActionListener menuRecordStoreManagerListener;
   public ActionListener menuLogConsoleListener;
   public ActionListener menuAboutListener;
   public ActionListener menuExitListener;
   public ActionListener menuSelectDeviceListener;
   public StatusBarListener statusBarListener;
   public ResponseInterfaceListener responseInterfaceListener;
   public ComponentListener componentListener;
   public WindowAdapter windowListener;
   public QueueAppender logQueueAppender;
   public JMenuItem menuOpenMIDletFile;
   public JMenuItem menuOpenMIDletURL;
   public JMenuItem menuSaveForWeb;
   public JMenuItem menuSelectDevice;
   public JMenuItem menuStartCapture;
   public JMenuItem menuStopCapture;
   public JCheckBoxMenuItem menuMIDletNetworkConnection;
   public JCheckBoxMenuItem menuMIDletNetworkAccess;
   public JCheckBoxMenuItem menuRecordStoreManager;
   public JCheckBoxMenuItem menuLogConsole;
   public JRadioButtonMenuItem itemGrid;
   public JRadioButtonMenuItem itemTabbed;
   public JCheckBoxMenuItem itemSyncAll;
   public Common common;
   public SleepGlassPane sleepGlassPane;
   public MultiScreenPanel multiScreenPanel;
   public JFileChooser saveForWebChooser;
   public SwingDeviceComponent devicePanel;
   public AnimatedGifEncoder encoder;
   public DeviceEntry deviceEntry;
   public RecordStoreManagerDialog recordStoreManagerDialog;
   public MemoryDialog memoryDialog;
   public ProxyDialog proxyDialog;
   public SwingLogConsoleDialog logConsoleDialog;
   public Timer autoSleepTimer;
   /** Refreshes the sleep screen's tab and JVM info every second while asleep. */
   public Timer sleepInfoTimer;

   public void updateSyncAllMenu(boolean selected) {
      if (this.itemSyncAll != null && this.itemSyncAll.isSelected() != selected) {
         this.itemSyncAll.setSelected(selected);
      }
   }

   public static SwingLogConsoleDialog setLogConsoleDialog(Main main, SwingLogConsoleDialog dialog) {
      return main.logConsoleDialog = dialog;
   }

   public static AnimatedGifEncoder setEncoder(Main main, AnimatedGifEncoder gifEncoder) {
      return main.encoder = gifEncoder;
   }

   public static ResizeDeviceDisplayDialog setResizeDeviceDisplayDialog(Main main, ResizeDeviceDisplayDialog dialog) {
      return main.resizeDeviceDisplayDialog = dialog;
   }

   public void updateActiveTitle() {
      if (this.common != null && this.common.jad != null) {
         JadProperties jadproperties = this.common.jad;
         if (jadproperties.getMainAttributes() != null && !jadproperties.getMainAttributes().isEmpty()) {
            String s = jadproperties.getSuiteName();
            if (s == null && jadproperties.getJarURL() == null) {
               if (!this.getTitle().equals(TITLE)) {
                  this.setTitle(TITLE);
               }
            } else {
               Vector vector = jadproperties.getMidletEntries();
               Vector vector1 = jadproperties.getChildrenMidletEntries();
               String s1 = null;
               if (!vector.isEmpty()) {
                  JadMidletEntry jadmidletentry = (JadMidletEntry)vector.get(0);
                  if (jadmidletentry.getName() != null && !jadmidletentry.getName().trim().isEmpty()) {
                     s1 = jadmidletentry.getName().trim();
                  }
               }

               if (s1 == null || s1.isEmpty()) {
                  s1 = s != null && !s.trim().isEmpty() ? s.trim() : TITLE;
               }

               if (!vector1.isEmpty()) {
                  if (vector1.size() == 1) {
                     JadMidletEntry jadmidletentry5 = (JadMidletEntry)vector1.get(0);
                     String s7 = jadmidletentry5.getName();
                     String s9 = s7 != null && !s7.trim().isEmpty() ? s7.trim() : s1;
                     if (!this.getTitle().equals(s9)) {
                        this.setTitle(s9);
                     }
                  } else {
                     int i1 = -1;
                     int j1 = 0;

                     try {
                        MIDletAccess midletaccess = MIDletBridge.getMIDletAccess();
                        if (midletaccess != null && midletaccess.getDisplayAccess() != null) {
                           Displayable displayable = midletaccess.getDisplayAccess().getCurrent();
                           if (displayable != null) {
                              String s13 = displayable.getClass().getName();

                              for (int l1 = 0; l1 < vector1.size(); l1++) {
                                 JadMidletEntry jadmidletentry2 = (JadMidletEntry)vector1.get(l1);
                                 int j = this.getPackageMatchScore(s13, jadmidletentry2.getClassName());
                                 if (j > j1) {
                                    j1 = j;
                                    i1 = l1;
                                 }
                              }
                           }
                        }
                     } catch (Throwable throwable1) {
                     }

                     if (j1 <= 0) {
                        try {
                           Map map = Thread.getAllStackTraces();

                           for (Entry entry : (Iterable<Entry>) (Object) (map.entrySet())) {
                              StackTraceElement[] astacktraceelement = (StackTraceElement[])entry.getValue();
                              if (astacktraceelement != null) {
                                 for (int i2 = 0; i2 < astacktraceelement.length; i2++) {
                                    String s14 = astacktraceelement[i2].getClassName();
                                    if (!s14.startsWith("java.")
                                       && !s14.startsWith("javax.")
                                       && !s14.startsWith("sun.")
                                       && !s14.startsWith("org.microemu.")
                                       && !s14.startsWith("emu.")) {
                                       for (int k = 0; k < vector1.size(); k++) {
                                          JadMidletEntry jadmidletentry3 = (JadMidletEntry)vector1.get(k);
                                          int l = this.getPackageMatchScore(s14, jadmidletentry3.getClassName());
                                          if (l > j1) {
                                             j1 = l;
                                             i1 = k;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } catch (Throwable throwable) {
                        }
                     }

                     if (i1 != -1 && j1 > 0) {
                        JadMidletEntry jadmidletentry6 = (JadMidletEntry)vector1.get(i1);
                        String s11 = jadmidletentry6.getName();
                        if (s11 != null && !s11.trim().isEmpty()) {
                           if (!this.getTitle().equals(s11.trim())) {
                              this.setTitle(s11.trim());
                           }

                           return;
                        }
                     }

                     if (!this.getTitle().equals(s1)) {
                        this.setTitle(s1);
                     }
                  }
               } else if (vector.size() == 1) {
                  JadMidletEntry jadmidletentry4 = (JadMidletEntry)vector.get(0);
                  String s6 = jadmidletentry4.getName();
                  String s8 = s6 != null && !s6.trim().isEmpty() ? s6.trim() : (s != null ? s.trim() : TITLE);
                  if (!this.getTitle().equals(s8)) {
                     this.setTitle(s8);
                  }
               } else {
                  MIDlet midlet = MIDletBridge.getCurrentMIDlet();
                  if (midlet != null && !(midlet instanceof Launcher)) {
                     String s2 = midlet.getClass().getName();

                     for (int i = 0; i < vector.size(); i++) {
                        JadMidletEntry jadmidletentry1 = (JadMidletEntry)vector.get(i);
                        if (s2.equals(jadmidletentry1.getClassName())) {
                           String s3 = jadmidletentry1.getName();
                           if (s3 != null && !s3.trim().isEmpty()) {
                              if (!this.getTitle().equals(s3.trim())) {
                                 this.setTitle(s3.trim());
                              }

                              return;
                           }
                        }
                     }

                     for (int k1 = 1; k1 <= 20; k1++) {
                        String s10 = MIDletBridge.getAppProperty("MIDlet-" + k1);
                        if (s10 != null && s10.indexOf(",") != -1) {
                           String s12 = s10.substring(0, s10.indexOf(",")).trim();
                           String s4 = s10.substring(s10.lastIndexOf(",") + 1).trim();
                           if (s2.equals(s4) && !s12.isEmpty()) {
                              if (!this.getTitle().equals(s12)) {
                                 this.setTitle(s12);
                              }

                              return;
                           }
                        }
                     }
                  }

                  String s5 = s != null && !s.trim().isEmpty() ? s.trim() : TITLE;
                  if (!this.getTitle().equals(s5)) {
                     this.setTitle(s5);
                  }
               }
            }
         } else {
            if (!this.getTitle().equals(TITLE)) {
               this.setTitle(TITLE);
            }
         }
      } else {
         if (!this.getTitle().equals(TITLE)) {
            this.setTitle(TITLE);
         }
      }
   }

   public static QueueAppender getLogQueueAppender(Main main) {
      return main.logQueueAppender;
   }

   public static JFileChooser setSaveForWebChooser(Main main, JFileChooser chooser) {
      return main.saveForWebChooser = chooser;
   }

   public static JFileChooser getCaptureFileChooser(Main main) {
      return main.captureFileChooser;
   }

   public void toggleSleepMode() {
      if (this.isSleeping) {
         this.wakeUpFromSleep();
      } else {
         this.enterSleepMode();
      }
   }

   public static JCheckBoxMenuItem getMenuRecordStoreManager(Main main) {
      return main.menuRecordStoreManager;
   }

   public static RecordStoreManagerDialog getRecordStoreManagerDialog(Main main) {
      return main.recordStoreManagerDialog;
   }

   public void recordUserActivity() {
      this.lastActivityTime = System.currentTimeMillis();
      Displayable.timeClick = this.lastActivityTime;
   }

   public void syncViewModeMenu(boolean tabbed) {
      if (this.itemTabbed != null && this.itemGrid != null) {
         this.itemTabbed.setSelected(tabbed);
         this.itemGrid.setSelected(!tabbed);
      }
   }

   public boolean isSleeping() {
      return this.isSleeping;
   }

   public static JFileChooser setFileChooser(Main main, JFileChooser chooser) {
      return main.fileChooser = chooser;
   }

   public static JMenuItem getMenuOpenMIDletURL(Main main) {
      return main.menuOpenMIDletURL;
   }

   public static ActionListener getMenuExitListener(Main main) {
      return main.menuExitListener;
   }

   public static MIDletUrlPanel getMidletUrlPanel(Main main) {
      return main.midletUrlPanel;
   }

   public static JCheckBoxMenuItem getMenuLogConsole(Main main) {
      return main.menuLogConsole;
   }

   public static JCheckBoxMenuItem getMenuMIDletNetworkConnection(Main main) {
      return main.menuMIDletNetworkConnection;
   }

   public static JMenuItem getMenuOpenMIDletFile(Main main) {
      return main.menuOpenMIDletFile;
   }

   public static JMenuItem getMenuSaveForWeb(Main main) {
      return main.menuSaveForWeb;
   }

   public void updateTitleStatus(double cpuPercent, long usedHeapMb, long maxHeapMb) {
      String s = "CPU: " + String.format(Locale.US, "%.1f%%", cpuPercent) + " | HEAP: " + usedHeapMb + "MB / " + maxHeapMb + "MB";
      if (this.lblCpuRam != null) {
         this.lblCpuRam.setText(s);
      }

      if (this.sleepGlassPane != null && this.isSleeping) {
         this.sleepGlassPane.updateCpuRam(s);
      }

      this.updateActiveTitle();
   }

   public static void toggleGlobalSleep() {
      if (instance != null) {
         instance.toggleSleepMode();
      }
   }

   public SwingDisplayComponent getActiveDisplayComponent() {
      if (this.multiScreenPanel != null && this.multiScreenPanel.getActiveSlot() != null) {
         SwingDisplayComponent swingdisplaycomponent = this.multiScreenPanel.getActiveSlot().getDisplayComponent();
         if (swingdisplaycomponent != null) {
            return swingdisplaycomponent;
         }
      }

      return (SwingDisplayComponent)this.emulatorContext.getDisplayComponent();
   }

   public void enterSleepMode() {
      if (!this.isSleeping) {
         this.isSleeping = true;
         if (this.sleepGlassPane == null) {
            this.sleepGlassPane = new SleepGlassPane(this);
            this.setGlassPane(this.sleepGlassPane);
         }

         if (this.lblCpuRam != null) {
            this.sleepGlassPane.updateCpuRam(this.lblCpuRam.getText());
         }

         this.refreshSleepInfo();
         if (this.sleepInfoTimer == null) {
            this.sleepInfoTimer = new Timer(1000, new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent e) {
                  Main.this.refreshSleepInfo();
               }
            });
         }

         this.sleepInfoTimer.start();
         this.sleepGlassPane.setVisible(true);
         this.sleepGlassPane.requestFocusInWindow();
         this.sleepGlassPane.repaint();
      }
   }

   /** The sleep screen's lines: each tab's play info from its game snapshot, then the JVM. */
   public void refreshSleepInfo() {
      if (this.sleepGlassPane != null && this.isSleeping) {
         String[] tabs = this.multiScreenPanel != null ? SleepInfo.tabLines(this.multiScreenPanel.getAllSlots()) : new String[0];
         this.sleepGlassPane.updateInfo(SleepInfo.jvmLine(), tabs);
      }
   }

   public static JFileChooser getFileChooser(Main main) {
      return main.fileChooser;
   }

   public Component createContents(Container parent) {
      this.devicePanel = new SwingDeviceComponent();
      this.multiScreenPanel = new MultiScreenPanel(this);
      return this.multiScreenPanel;
   }

   public void wakeUpFromSleep() {
      if (this.isSleeping) {
         this.isSleeping = false;
         this.lastActivityTime = System.currentTimeMillis();
         Displayable.timeClick = this.lastActivityTime;
         if (this.sleepInfoTimer != null) {
            this.sleepInfoTimer.stop();
         }

         if (this.sleepGlassPane != null) {
            this.sleepGlassPane.setVisible(false);
         }

         if (this.multiScreenPanel != null) {
            this.multiScreenPanel.requestFocusInWindow();
            this.multiScreenPanel.repaint();
         }

         this.repaint();
      }
   }

   public static JMenuItem getMenuStartCapture(Main main) {
      return main.menuStartCapture;
   }

   public boolean setDevice(DeviceEntry entry) {
      DeviceFactory.getDevice();

      try {
         ClassLoader classloader = this.getClass().getClassLoader();
         if (entry.getFileName() != null) {
            URL[] aurl;
            (aurl = new URL[1])[0] = new File(Config.getConfigPath(), entry.getFileName()).toURI().toURL();
            classloader = Common.createExtensionsClassLoader(aurl);
         }

         this.emulatorContext.getDeviceFontManager().init();
         DeviceImpl deviceimpl = DeviceImpl.create(this.emulatorContext, classloader, entry.getDescriptorLocation(), J2SEDevice.class);
         this.deviceEntry = entry;
         DeviceDisplayImpl devicedisplayimpl;
         Rectangle rectangle;
         if ((devicedisplayimpl = (DeviceDisplayImpl)deviceimpl.getDeviceDisplay()).isResizable()
            && (rectangle = Config.getDeviceEntryDisplaySize(entry)) != null) {
            devicedisplayimpl.setDisplayRectangle(rectangle);
         }

         this.common.setDevice(deviceimpl);
         this.updateDevice();
         return true;
      } catch (MalformedURLException malformedurlexception) {
         Message.error("Error creating device", "Error creating device, " + Message.getCauseMessage(malformedurlexception), malformedurlexception);
      } catch (IOException ioexception) {
         Message.error("Error creating device", "Error creating device, " + Message.getCauseMessage(ioexception), ioexception);
      } catch (Throwable throwable) {
         Message.error("Error creating device", "Error creating device, " + Message.getCauseMessage(throwable), throwable);
      }

      return false;
   }

   public Main(DeviceEntry defaultDevice) throws Throwable {
      instance = this;
      this.selectDevicePanel = null;
      this.midletUrlPanel = null;
      this.fileChooser = null;
      this.captureFileChooser = null;
      this.lblCpuRam = new JLabel("CPU: 0.0% | HEAP: 0MB / 0MB");
      this.lblCpuRam.setFont(new Font("Tahoma", 0, 11));
      this.statusBar = new JLabel("");
      this.resizeButton = new JButton("Resize");
      this.resizeDeviceDisplayDialog = null;
      this.emulatorContext = new MainEmulatorContext(this);
      this.menuOpenMIDletFileListener = new MenuOpenMIDletFileListener(this);
      this.menuOpenMIDletURLListener = new MainOpenMIDletUrlListener(this);
      this.menuCloseMidletListener = new MainExitMIDletListener(this);
      this.menuSaveForWebListener = new MainSaveForWebListener(this);
      this.menuStartCaptureListener = new MainStartCaptureListener(this);
      this.menuStopCaptureListener = new MainStopCaptureListener(this);
      this.menuMIDletNetworkConnectionListener = new MainNetworkConnectionListener(this);
      this.menuAutoSleepListener = new MainAutoSleepListener(this);
      this.menuRecordStoreManagerListener = new MenuRecordStoreManagerListener(this);
      this.menuLogConsoleListener = new MenuLogConsoleListener(this);
      this.menuAboutListener = new MenuAboutListener(this);
      this.menuExitListener = new MainExitListener(this);
      this.menuSelectDeviceListener = new MenuSelectDeviceListener(this);
      this.statusBarListener = new MainStatusBarListener(this);
      this.responseInterfaceListener = new MainResponseInterfaceListener(this);
      this.componentListener = new MainComponentResizeListener(this);
      this.windowListener = new MainWindowListener(this);
      this.logQueueAppender = new QueueAppender(1024);
      Logger.addAppender(this.logQueueAppender);
      JMenuBar jmenubar = new JMenuBar();
      JMenu jmenu = new JMenu("File");
      this.menuOpenMIDletFile = new JMenuItem("Open MIDlet File...");
      this.menuOpenMIDletFile.addActionListener(this.menuOpenMIDletFileListener);
      jmenu.add(this.menuOpenMIDletFile);
      this.menuOpenMIDletURL = new JMenuItem("Open MIDlet URL...");
      this.menuOpenMIDletURL.addActionListener(this.menuOpenMIDletURLListener);
      jmenu.add(this.menuOpenMIDletURL);
      JMenuItem jmenuitem;
      (jmenuitem = new JMenuItem("Close MIDlet")).setAccelerator(KeyStroke.getKeyStroke(87, 2));
      jmenuitem.addActionListener(this.menuCloseMidletListener);
      jmenu.add(jmenuitem);
      jmenu.addSeparator();
      JMRUMenu jmrumenu;
      (jmrumenu = new JMRUMenu("Recent MIDlets...")).addActionListener(new MainRecentMIDletListener(this));
      Config.getUrlsMRU().setListener(jmrumenu);
      jmenu.add(jmrumenu);
      jmenu.addSeparator();
      this.menuSaveForWeb = new JMenuItem("Save for Web...");
      this.menuSaveForWeb.addActionListener(this.menuSaveForWebListener);
      jmenu.add(this.menuSaveForWeb);
      jmenu.addSeparator();
      (jmenuitem = new JMenuItem("Exit")).setAccelerator(KeyStroke.getKeyStroke(81, 2));
      jmenuitem.addActionListener(this.menuExitListener);
      jmenu.add(jmenuitem);
      JMenu jmenu1 = new JMenu("Options");
      this.menuSelectDevice = new JMenuItem("Select device...");
      this.menuSelectDevice.addActionListener(this.menuSelectDeviceListener);
      jmenu1.add(this.menuSelectDevice);
      // "Scaled display" x2..x4 is gone: each slot draws at its render scale (client-ui.md 3.1.1, 3.5.4)
      JMenu jmenu2;
      this.menuStartCapture = new JMenuItem("Start capture to GIF...");
      this.menuStartCapture.addActionListener(this.menuStartCaptureListener);
      jmenu1.add(this.menuStartCapture);
      this.menuStopCapture = new JMenuItem("Stop capture");
      this.menuStopCapture.setEnabled(false);
      this.menuStopCapture.addActionListener(this.menuStopCaptureListener);
      jmenu1.add(this.menuStopCapture);
      this.menuMIDletNetworkConnection = new JCheckBoxMenuItem("Chế độ tự ngủ");
      this.menuMIDletNetworkConnection.addActionListener(this.menuAutoSleepListener);
      this.menuMIDletNetworkAccess = new JCheckBoxMenuItem("MIDlet Network access");
      this.menuMIDletNetworkAccess.setState(true);
      this.menuMIDletNetworkAccess.addActionListener(this.menuMIDletNetworkConnectionListener);
      jmenu1.add(this.menuMIDletNetworkAccess);
      this.menuRecordStoreManager = new JCheckBoxMenuItem("Record Store Manager");
      this.menuRecordStoreManager.setState(false);
      this.menuRecordStoreManager.addActionListener(this.menuRecordStoreManagerListener);
      jmenu1.add(this.menuRecordStoreManager);
      this.menuLogConsole = new JCheckBoxMenuItem("Log console");
      this.menuLogConsole.setState(false);
      this.menuLogConsole.addActionListener(this.menuLogConsoleListener);
      jmenu1.add(this.menuLogConsole);
      jmenu1.addSeparator();
      JCheckBoxMenuItem jcheckboxmenuitem;
      (jcheckboxmenuitem = new JCheckBoxMenuItem("Mouse coordinates")).setState(false);
      jcheckboxmenuitem.addActionListener(new MainShowMouseCoordinatesListener(this));
      jmenu1.add(jcheckboxmenuitem);
      jmenu2 = new JMenu("TaiPT.DEV");
      JMenuItem jmenuitem1;
      (jmenuitem1 = new JMenuItem("About")).addActionListener(this.menuAboutListener);
      jmenu2.add(jmenuitem1);
      JMenuItem jmenuitem2 = new JMenuItem("Proxy");
      jmenuitem2.addActionListener(new MenuProxyListener(this));
      jmenu2.add(jmenuitem2);
      jmenu2.add(this.menuMIDletNetworkConnection);
      JMenuItem jmenuitem3 = new JMenuItem("Quản lý bộ nhớ");
      jmenuitem3.addActionListener(new MenuMemoryManagerListener(this));
      jmenu2.add(jmenuitem3);
      jmenu2.addSeparator();
      JMenu jmenu3 = new JMenu("Kiểu hiển thị Tab");
      this.itemGrid = new JRadioButtonMenuItem("Lưới (Hiển thị tất cả trên 1 màn hình)");
      this.itemTabbed = new JRadioButtonMenuItem("Dạng thanh Tab (Xem từng Tab)");
      ButtonGroup buttongroup = new ButtonGroup();
      buttongroup.add(this.itemGrid);
      buttongroup.add(this.itemTabbed);
      jmenu3.add(this.itemGrid);
      jmenu3.add(this.itemTabbed);
      MenuListener menulistener = new MenuListener() {
         @Override
         public void menuCanceled(MenuEvent event) {
         }

         @Override
         public void menuSelected(MenuEvent event) {
            boolean flag1 = Main.this.multiScreenPanel != null
               ? Main.this.multiScreenPanel.getViewMode() == MultiScreenPanel.ViewMode.TABBED
               : "TABBED".equalsIgnoreCase(Config.getTabViewMode());
            Main.this.itemTabbed.setSelected(flag1);
            Main.this.itemGrid.setSelected(!flag1);
         }

         @Override
         public void menuDeselected(MenuEvent event) {
         }
      };
      jmenu3.addMenuListener(menulistener);
      jmenu2.addMenuListener(menulistener);
      this.itemGrid.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent ev) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.setViewMode(MultiScreenPanel.ViewMode.GRID);
            }
         }
      });
      this.itemTabbed.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent ev) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.setViewMode(MultiScreenPanel.ViewMode.TABBED);
            }
         }
      });
      JMenu viewMenu = new JMenu("Xem");
      viewMenu.add(jmenu3);
      JMenuItem zoomItem = new JMenuItem("Phóng to / trở về lưới (Tab đang chọn)");
      zoomItem.setToolTipText("Cũng được bằng nhấp đúp vào dải trên của Tab");
      zoomItem.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent ev) {
            if (Main.this.multiScreenPanel != null && Main.this.multiScreenPanel.getActiveSlot() != null) {
               Main.this.multiScreenPanel.toggleZoom(Main.this.multiScreenPanel.getActiveSlot());
            }
         }
      });
      viewMenu.add(zoomItem);
      final JCheckBoxMenuItem smoothItem = new JCheckBoxMenuItem("Hiển thị mịn");
      smoothItem.setToolTipText("Phóng ảnh slot bằng nội suy mịn ở mọi cỡ (Control Manager cũng chỉnh được)");
      smoothItem.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent ev) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.setDisplay(smoothItem.isSelected());
            }
         }
      });
      viewMenu.addMenuListener(new MenuListener() {
         @Override
         public void menuCanceled(MenuEvent event) {
         }

         @Override
         public void menuSelected(MenuEvent event) {
            smoothItem.setSelected(SwingDisplayComponent.smooth);
         }

         @Override
         public void menuDeselected(MenuEvent event) {
         }
      });
      viewMenu.add(smoothItem);
      this.itemSyncAll = new JCheckBoxMenuItem("Đồng bộ tất cả");
      this.itemSyncAll.setToolTipText("Đồng bộ toàn bộ thao tác phím cho tất cả các Tab");
      this.itemSyncAll.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.setSyncAll(Main.this.itemSyncAll.isSelected());
            }
         }
      });
      jmenu2.add(this.itemSyncAll);
      jmenubar.add(jmenu);
      jmenubar.add(jmenu1);
      jmenubar.add(viewMenu);
      jmenubar.add(jmenu2);
      jmenubar.add(Box.createHorizontalGlue());
      JPanel jpanel = new JPanel(new FlowLayout(2, 4, 1));
      jpanel.setOpaque(false);
      JButton jbutton = new JButton("✖");
      jbutton.setToolTipText("Đóng nhanh tất cả game đang chạy (về màn hình trống)");
      jbutton.setFocusable(false);
      jbutton.setFont(new Font("Segoe UI Symbol", 1, 12));
      jbutton.setForeground(new Color(210, 40, 40));
      jbutton.setPreferredSize(new Dimension(30, 22));
      jbutton.setMargin(new Insets(0, 0, 0, 0));
      jbutton.setCursor(new Cursor(12));
      jbutton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.closeAllGames();
            }
         }
      });
      final JButton jbutton1 = new JButton("☰");
      jbutton1.setToolTipText("Danh sách tất cả các Tab");
      jbutton1.setFocusable(false);
      jbutton1.setFont(new Font("Segoe UI Symbol", 0, 13));
      jbutton1.setPreferredSize(new Dimension(30, 22));
      jbutton1.setMargin(new Insets(0, 0, 0, 0));
      jbutton1.setCursor(new Cursor(12));
      jbutton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.showTabListMenu(jbutton1, 0, jbutton1.getHeight());
            }
         }
      });
      JButton jbutton2 = new JButton("+");
      jbutton2.setToolTipText("Thêm Tab mới");
      jbutton2.setFocusable(false);
      jbutton2.setFont(new Font("Tahoma", 1, 14));
      jbutton2.setPreferredSize(new Dimension(30, 22));
      jbutton2.setMargin(new Insets(0, 0, 0, 0));
      jbutton2.setCursor(new Cursor(12));
      jbutton2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.addNewTab();
            }
         }
      });
      JButton jbutton3 = new JButton("-");
      jbutton3.setToolTipText("Xóa Tab đang chọn");
      jbutton3.setFocusable(false);
      jbutton3.setFont(new Font("Tahoma", 1, 14));
      jbutton3.setPreferredSize(new Dimension(30, 22));
      jbutton3.setMargin(new Insets(0, 0, 0, 0));
      jbutton3.setCursor(new Cursor(12));
      jbutton3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            if (Main.this.multiScreenPanel != null) {
               Main.this.multiScreenPanel.removeActiveTab();
            }
         }
      });
      jpanel.add(jbutton);
      jpanel.add(jbutton1);
      jpanel.add(jbutton2);
      jpanel.add(jbutton3);
      jmenubar.add(jpanel);
      this.setJMenuBar(jmenubar);
      this.setTitle(TITLE);
      this.setIconImages(iconImages());
      setDockIcon();
      this.addWindowListener(this.windowListener);
      Config.loadConfig(defaultDevice, this.emulatorContext);
      MemoryManager.getInstance().start(this);
      Logger.setLocationEnabled(Config.isLogConsoleLocationEnabled());
      Rectangle rectangle = Config.getWindow("main", new Rectangle(100, 100, 1024, 700));
      if (rectangle.width > 200 && rectangle.height > 200) {
         this.setBounds(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
      } else {
         this.setLocation(rectangle.x, rectangle.y);
         this.setSize(1024, 700);
      }

      this.getContentPane().add(this.createContents(this.getContentPane()), "Center");
      boolean flag = this.multiScreenPanel != null
         ? this.multiScreenPanel.getViewMode() == MultiScreenPanel.ViewMode.TABBED
         : "TABBED".equalsIgnoreCase(Config.getTabViewMode());
      this.syncViewModeMenu(flag);
      this.selectDevicePanel = new SwingSelectDevicePanel(this.emulatorContext);
      this.common = new Common(this.emulatorContext);
      this.common.setStatusBarListener(this.statusBarListener);
      this.common.setResponseInterfaceListener(this.responseInterfaceListener);
      this.common.loadImplementationsFromConfig();
      this.resizeButton.addActionListener(new MainResizeDisplayListener(this));
      JPanel jpanel1;
      (jpanel1 = new JPanel()).setLayout(new BorderLayout(8, 0));
      jpanel1.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
      jpanel1.add(this.lblCpuRam, "West");
      jpanel1.add(this.statusBar, "Center");
      jpanel1.add(this.resizeButton, "East");
      this.getContentPane().add(jpanel1, "South");
      Message.addListener(new SwingErrorMessageDialogPanel(this));
      this.devicePanel.setTransferHandler(new DropTransferHandler());
      this.initSleepController();
   }

   public static SwingLogConsoleDialog getLogConsoleDialog(Main main) {
      return main.logConsoleDialog;
   }

   public void clearLogs() {
      if (this.logQueueAppender != null) {
         this.logQueueAppender.clear();
      }

      if (this.logConsoleDialog != null) {
         this.logConsoleDialog.clearLog();
      }
   }

   public static ResizeDeviceDisplayDialog getResizeDeviceDisplayDialog(Main main) {
      return main.resizeDeviceDisplayDialog;
   }

   public static JCheckBoxMenuItem getMenuMIDletNetworkAccess(Main main) {
      return main.menuMIDletNetworkAccess;
   }

   public static JMenuItem getMenuSelectDevice(Main main) {
      return main.menuSelectDevice;
   }

   public static DeviceEntry getDeviceEntry(Main main) {
      return main.deviceEntry;
   }

   public void updateTitleMemory(long usedHeapMb, long maxHeapMb) {
      String s = "HEAP: " + usedHeapMb + "MB / " + maxHeapMb + "MB";
      if (this.lblCpuRam != null) {
         this.lblCpuRam.setText(s);
      }

      if (this.sleepGlassPane != null && this.isSleeping) {
         this.sleepGlassPane.updateCpuRam(s);
      }
   }

   public static JLabel getStatusBar(Main main) {
      return main.statusBar;
   }

   public static JMenuItem getMenuStopCapture(Main main) {
      return main.menuStopCapture;
   }

   public static JFileChooser getSaveForWebChooser(Main main) {
      return main.saveForWebChooser;
   }

   public static JFileChooser setCaptureFileChooser(Main main, JFileChooser chooser) {
      return main.captureFileChooser = chooser;
   }

   public static RecordStoreManagerDialog setRecordStoreManagerDialog(Main main, RecordStoreManagerDialog dialog) {
      return main.recordStoreManagerDialog = dialog;
   }

   public Main() throws Throwable {
      this((DeviceEntry)null);
   }

   public static Main getInstance() {
      return instance;
   }

   public static MIDletUrlPanel setMidletUrlPanel(Main main, MIDletUrlPanel panel) {
      return main.midletUrlPanel = panel;
   }

   public static void updateGlobalActivity() {
      if (instance != null) {
         instance.recordUserActivity();
      }
   }

   public static AnimatedGifEncoder getEncoder(Main main) {
      return main.encoder;
   }

   public void updateDevice() {
      this.devicePanel.init();
      this.setResizable(true);
      if (this.getWidth() <= 200 || this.getHeight() <= 200) {
         Rectangle rectangle = Config.getWindow("main", new Rectangle(100, 100, 1024, 700));
         if (rectangle.width > 200 && rectangle.height > 200) {
            this.setBounds(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
         } else {
            this.setSize(1024, 700);
            this.setLocationRelativeTo(null);
         }
      }

      if (this.multiScreenPanel != null) {
         this.multiScreenPanel.requestFocusInWindow();
      }
   }

   public static void main(String[] args) throws Throwable {
      try {
         System.setSecurityManager(new SafeSecurityManager());
      } catch (Throwable throwable) {
         Logger.error("Cannot set SafeSecurityManager", throwable);
      }

      ArrayList arraylist = new ArrayList();
      StringBuffer stringbuffer = new StringBuffer();

      for (int i = 0; i < args.length; i++) {
         arraylist.add(args[i]);
         if (stringbuffer.length() != 0) {
            stringbuffer.append(", ");
         }

         stringbuffer.append("[").append(args[i]).append("]");
      }

      if (arraylist.contains("--headless")) {
         Headless.main(args);
      } else {
         if (!SingleInstanceManager.checkSingleInstance(args)) {
            SafeSecurityManager.setAllowExit(true);
            System.exit(0);
            return;
         }

         try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
         } catch (Exception exception) {
            Logger.error(exception);
         }

         final Main main = new Main();
         SingleInstanceManager.setActivationListener(new SingleInstanceManager.ActivationListener() {
            @Override
            public void onActivate(String[] args) {
               if (main.getExtendedState() == 1) {
                  main.setExtendedState(0);
               }

               main.setVisible(true);
               main.setAlwaysOnTop(true);
               main.toFront();
               main.requestFocus();
               main.setAlwaysOnTop(false);
               if (args != null && args.length > 0) {
                  for (int k = 0; k < args.length; k++) {
                     if (Common.isMIDletUrlExtension(args[k])) {
                        File file2 = new File(args[k]);
                        if (file2.exists() && main.multiScreenPanel != null) {
                           EmulatorSlotPanel emulatorslotpanel = null;

                           for (EmulatorSlotPanel emulatorslotpanel1 : main.multiScreenPanel.getAllSlots()) {
                              if (emulatorslotpanel1.getCurrentState() == EmulatorSlotPanel.State.EMPTY) {
                                 emulatorslotpanel = emulatorslotpanel1;
                                 break;
                              }
                           }

                           if (emulatorslotpanel == null) {
                              main.multiScreenPanel.addNewTab();
                              List list = main.multiScreenPanel.getAllSlots();
                              emulatorslotpanel = (EmulatorSlotPanel)list.get(list.size() - 1);
                           }

                           main.multiScreenPanel.setActiveSlot(emulatorslotpanel);
                           emulatorslotpanel.loadGame(file2);
                           break;
                        }
                     }
                  }
               }
            }
         });
         if (args.length > 0) {
            Logger.debug("arguments", stringbuffer.toString());
         }

         if (main.common.initParams(arraylist, main.selectDevicePanel.getSelectedDeviceEntry(), J2SEDevice.class)) {
            main.deviceEntry = main.selectDevicePanel.getSelectedDeviceEntry();
            DeviceDisplayImpl devicedisplayimpl;
            Rectangle rectangle;
            if ((devicedisplayimpl = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay()).isResizable()
               && (rectangle = Config.getDeviceEntryDisplaySize(main.deviceEntry)) != null) {
               devicedisplayimpl.setDisplayRectangle(rectangle);
            }
         }

         main.updateDevice();
         main.validate();
         main.setVisible(true);
         if (Config.isWindowOnStart("logConsole")) {
            main.menuLogConsoleListener.actionPerformed((ActionEvent)null);
            main.menuLogConsole.setSelected(true);
         }

         if (Config.isWindowOnStart("recordStoreManager")) {
            main.menuRecordStoreManagerListener.actionPerformed((ActionEvent)null);
            main.menuRecordStoreManager.setSelected(true);
         }

         Displayable.enableAutoSleep = Config.isAutoSleepEnabled();
         main.menuMIDletNetworkConnection.setSelected(Displayable.enableAutoSleep);

         try {
            arraylist.iterator().next();
         } catch (NoSuchElementException nosuchelementexception) {
         }

         if (args.length > 0) {
            for (int j = 0; j < args.length; j++) {
               if (Common.isMIDletUrlExtension(args[j])) {
                  File file1 = new File(args[j]);
                  if (file1.exists() && main.multiScreenPanel != null) {
                     main.multiScreenPanel.getSlot(1).loadGame(file1);
                     break;
                  }
               }
            }
         }

         main.addComponentListener(main.componentListener);
         main.responseInterfaceListener.stateChanged(true);
      }
   }

   public int getPackageMatchScore(String className, String referenceName) {
      if (className == null || referenceName == null) {
         return -1;
      }

      if (className.equals(referenceName)) {
         return 10000;
      }

      int i = referenceName.lastIndexOf(46);
      if (i != -1) {
         String s = referenceName.substring(0, i + 1);
         if (className.startsWith(s)) {
            return s.length() * 10;
         }

         int j = i;

         while ((j = referenceName.lastIndexOf(46, j - 1)) != -1) {
            String s1 = referenceName.substring(0, j + 1);
            if (className.startsWith(s1)) {
               return s1.length();
            }
         }
      }

      return -1;
   }

   public static StatusBarListener getStatusBarListener(Main main) {
      return main.statusBarListener;
   }

   public static SwingDeviceComponent getDevicePanel(Main main2) {
      return main2.devicePanel;
   }

   public void initSleepController() {
      this.sleepGlassPane = new SleepGlassPane(this);
      this.setGlassPane(this.sleepGlassPane);

      try {
         Toolkit.getDefaultToolkit().addAWTEventListener(new AWTEventListener() {
            @Override
            public void eventDispatched(AWTEvent event) {
               if (event instanceof KeyEvent) {
                  KeyEvent keyevent = (KeyEvent)event;
                  if (keyevent.getID() == 401) {
                     if (keyevent.getKeyCode() == 92 || keyevent.getKeyChar() == '\\') {
                        Main.this.toggleSleepMode();
                        keyevent.consume();
                        return;
                     }

                     if (Main.this.isSleeping) {
                        Main.this.wakeUpFromSleep();
                        keyevent.consume();
                        return;
                     }

                     Main.this.recordUserActivity();
                  }
               } else if (event instanceof MouseEvent) {
                  MouseEvent mouseevent = (MouseEvent)event;
                  if (mouseevent.getID() == 501) {
                     if (Main.this.isSleeping) {
                        Main.this.wakeUpFromSleep();
                        mouseevent.consume();
                        return;
                     }

                     Main.this.recordUserActivity();
                  }
               }
            }
         }, 24L);
      } catch (Throwable throwable) {
         Logger.error("Cannot add AWTEventListener for sleep mode", throwable);
      }

      this.autoSleepTimer = new Timer(1000, new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            if (Displayable.enableAutoSleep && !Main.this.isSleeping && System.currentTimeMillis() - Main.this.lastActivityTime >= 300000L) {
               Main.this.enterSleepMode();
            }
         }
      });
      this.autoSleepTimer.start();
   }
}
