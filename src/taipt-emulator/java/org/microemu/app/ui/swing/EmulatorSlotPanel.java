package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.jar.Attributes;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.jar.Attributes.Name;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.midlet.MIDlet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import javax.swing.TransferHandler.TransferSupport;
import javax.swing.border.Border;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.app.util.SlotEmulatorContext;
import org.microemu.app.util.SlotMicroEmulator;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;
import org.microemu.device.j2se.J2SEInputMethod;
import org.microemu.log.Logger;

public class EmulatorSlotPanel extends JPanel {
   /** focus: 2 px accent (client-ui.md 3.5.1) */
   public static final Border FOCUSED_BORDER = BorderFactory.createLineBorder(new Color(0xFFC83D), 2);
   /** captcha: the frame blinks between this and the plain one (1 Hz, SlotView.setMotion) */
   public static final Border ALERT_BORDER = BorderFactory.createLineBorder(new Color(0xE5484D), 2);
   public static final Border UNFOCUSED_BORDER = BorderFactory.createLineBorder(new Color(50, 53, 62), 1);
   public EmulatorSlotPanel.State currentState = EmulatorSlotPanel.State.EMPTY;
   public boolean isFocused = false;
   public String gameTitle = "Trống";
   public final int slotId;
   public final MultiScreenPanel multiScreenPanel;
   public JPanel errorPanel;
   public JPanel headerPanel;
   public MIDlet currentMidlet;
   public JButton btnClose;
   public MIDletClassLoader slotClassLoader;
   public DisplayAccess displayAccess;
   public JButton btnReload;
   public JPanel runningPanel;
   public JCheckBox chkSyncKey;
   public JPanel loadingPanel;
   public MIDletContext currentMidletContext;
   public File currentJarFile;
   public FileRecordStoreManager slotRms;
   public JButton btnProxy;
   public DeviceImpl slotDevice;
   public CardLayout cardLayout;
   public JPanel emptyPanel;
   public JLabel lblTitle;
   /** the Control Manager's status strip (SlotView.setBadge), in place of lblTitle while it has a badge */
   public SlotBadgeStrip badgeStrip;
   public JPanel titleHolder;
   /** the red captcha frame is on */
   public boolean alertOn;
   public JLabel lblError;
   public SlotEmulatorContext slotContext;
   public JPanel centerContainer;
   public SwingDisplayComponent slotDisplayComponent;

   public FileRecordStoreManager getSlotRms() {
      return this.slotRms;
   }

   public String getGameTitle() {
      return this.gameTitle != null ? this.gameTitle : "";
   }

   public void destroyCurrentMidlet() {
      if (this.currentMidletContext != null) {
         if (this.currentMidletContext.getMIDletAccess() != null) {
            try {
               if (this.currentMidlet != null && !MIDlet.access$000(this.currentMidlet)) {
                  this.currentMidletContext.getMIDletAccess().destroyApp(true);
               }
            } catch (Throwable throwable1) {
            }
         }

         if (this.displayAccess != null) {
            try {
               this.displayAccess.clean();
            } catch (Throwable throwable) {
            }
         }

         if (this.slotDisplayComponent != null) {
            this.slotDisplayComponent.setSlotDisplayAccess(null);
            this.slotDisplayComponent.init();
            this.slotDisplayComponent.repaint();
         }

         MIDletBridge.removeMIDletContext(this.currentMidletContext);
         ProxyManager.getInstance().triggerSlotReconnect(this.slotId);
         this.currentMidlet = null;
         this.currentMidletContext = null;
         this.displayAccess = null;
      }
   }

   public JPanel createErrorPanel() {
      JPanel jpanel = new JPanel(new GridBagLayout());
      jpanel.setBackground(new Color(28, 20, 22));
      GridBagConstraints gridbagconstraints = new GridBagConstraints();
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.insets = new Insets(4, 6, 4, 6);
      this.lblError = new JLabel("Tab gặp sự cố", 0);
      this.lblError.setFont(new Font("Tahoma", 0, 11));
      this.lblError.setForeground(new Color(255, 100, 100));
      jpanel.add(this.lblError, gridbagconstraints);
      gridbagconstraints.gridy++;
      JPanel jpanel1 = new JPanel(new FlowLayout(1, 6, 2));
      jpanel1.setOpaque(false);
      JButton jbutton = new JButton("Thử lại");
      jbutton.setFont(new Font("Tahoma", 0, 11));
      jbutton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event10) {
            if (EmulatorSlotPanel.this.currentJarFile != null) {
               EmulatorSlotPanel.this.loadGame(EmulatorSlotPanel.this.currentJarFile);
            } else {
               EmulatorSlotPanel.this.setState(EmulatorSlotPanel.State.EMPTY);
            }
         }
      });
      JButton jbutton1 = new JButton("Đóng");
      jbutton1.setFont(new Font("Tahoma", 0, 11));
      jbutton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event9) {
            EmulatorSlotPanel.this.destroyCurrentMidlet();
            EmulatorSlotPanel.this.setState(EmulatorSlotPanel.State.EMPTY);
         }
      });
      jpanel1.add(jbutton);
      jpanel1.add(jbutton1);
      jpanel.add(jpanel1, gridbagconstraints);
      return jpanel;
   }

   public void updateProxyStatus() {
      if (this.btnProxy != null) {
         String s = ProxyManager.getInstance().getAssignedProxyId("slot_" + this.slotId);
         ProxyInfo proxyinfo = ProxyManager.getInstance().getProxyById(s);
         if (proxyinfo != null && proxyinfo.isEnabled()) {
            this.btnProxy.setText("P");
            this.btnProxy.setForeground(new Color(0, 220, 120));
            this.btnProxy
               .setToolTipText(
                  "Tab "
                     + this.slotId
                     + " dùng Proxy: "
                     + proxyinfo.getName()
                     + " ("
                     + proxyinfo.getType()
                     + " "
                     + proxyinfo.getHost()
                     + ":"
                     + proxyinfo.getPort()
                     + ")"
               );
         } else {
            this.btnProxy.setText("P");
            this.btnProxy.setForeground(new Color(170, 175, 190));
            this.btnProxy.setToolTipText("Tab " + this.slotId + ": Kết nối Trực tiếp (Không dùng Proxy)");
         }
      }
   }

   public SlotEmulatorContext getSlotContext() {
      return this.slotContext;
   }

   public void initUI() {
      this.setLayout(new BorderLayout());
      this.setBorder(UNFOCUSED_BORDER);
      this.setBackground(new Color(24, 26, 32));
      this.headerPanel = new JPanel(new BorderLayout());
      this.headerPanel.setBackground(new Color(32, 35, 43));
      this.headerPanel.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 4));
      this.lblTitle = new JLabel("Tab " + this.slotId + ": [Trống]");
      this.lblTitle.setFont(new Font("Tahoma", 1, 11));
      this.lblTitle.setForeground(new Color(200, 205, 215));
      this.badgeStrip = new SlotBadgeStrip(this.slotId);
      this.titleHolder = new JPanel(new BorderLayout());
      this.titleHolder.setOpaque(false);
      this.titleHolder.add(this.lblTitle, "Center");
      this.headerPanel.add(this.titleHolder, "Center");
      this.headerPanel.setToolTipText("Nhấp đúp để phóng to / trở về lưới");
      JPanel jpanel = new JPanel(new FlowLayout(2, 2, 0));
      jpanel.setOpaque(false);
      this.chkSyncKey = new JCheckBox("Sync");
      this.chkSyncKey.setFont(new Font("Tahoma", 1, 10));
      this.chkSyncKey.setForeground(new Color(200, 205, 215));
      this.chkSyncKey.setOpaque(false);
      this.chkSyncKey.setFocusable(false);
      this.chkSyncKey.setMargin(new Insets(0, 0, 0, 2));
      this.chkSyncKey.setToolTipText("Đồng bộ thao tác phím cho Tab " + this.slotId);
      this.chkSyncKey.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event8) {
            if (EmulatorSlotPanel.this.multiScreenPanel != null) {
               EmulatorSlotPanel.this.multiScreenPanel.onSlotSyncChanged();
            }
         }
      });
      this.btnProxy = new JButton("P");
      this.btnProxy.setToolTipText("Cài đặt Proxy cho Tab " + this.slotId);
      this.btnProxy.setFont(new Font("Tahoma", 1, 10));
      this.btnProxy.setMargin(new Insets(1, 4, 1, 4));
      this.btnProxy.setFocusable(false);
      this.btnProxy.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event7) {
            EmulatorSlotPanel.this.showProxyPopup(EmulatorSlotPanel.this.btnProxy);
         }
      });
      this.btnReload = new JButton("↻");
      this.btnReload.setToolTipText("Khởi động lại game");
      this.btnReload.setFont(new Font("Tahoma", 1, 10));
      this.btnReload.setMargin(new Insets(1, 4, 1, 4));
      this.btnReload.setFocusable(false);
      this.btnReload.setVisible(false);
      this.btnReload.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event6) {
            if (EmulatorSlotPanel.this.currentJarFile != null) {
               EmulatorSlotPanel.this.loadGame(EmulatorSlotPanel.this.currentJarFile);
            }
         }
      });
      this.btnClose = new JButton("×");
      this.btnClose.setToolTipText("Đóng game này");
      this.btnClose.setFont(new Font("Tahoma", 1, 11));
      this.btnClose.setMargin(new Insets(1, 4, 1, 4));
      this.btnClose.setFocusable(false);
      this.btnClose.setVisible(false);
      this.btnClose.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event5) {
            EmulatorSlotPanel.this.destroyCurrentMidlet();
            EmulatorSlotPanel.this.setState(EmulatorSlotPanel.State.EMPTY);
         }
      });
      jpanel.add(this.chkSyncKey);
      jpanel.add(this.btnProxy);
      jpanel.add(this.btnReload);
      jpanel.add(this.btnClose);
      this.headerPanel.add(jpanel, "East");
      this.add(this.headerPanel, "North");
      this.cardLayout = new CardLayout();
      this.centerContainer = new JPanel(this.cardLayout);
      this.centerContainer.setBackground(new Color(20, 22, 28));
      this.emptyPanel = this.createEmptyPanel();
      this.centerContainer.add(this.emptyPanel, EmulatorSlotPanel.State.EMPTY.name());
      this.loadingPanel = new JPanel(new GridBagLayout());
      this.loadingPanel.setBackground(new Color(20, 22, 28));
      JLabel jlabel = new JLabel("Đang nạp game...", 0);
      jlabel.setFont(new Font("Tahoma", 1, 13));
      jlabel.setForeground(new Color(0, 180, 255));
      this.loadingPanel.add(jlabel);
      this.centerContainer.add(this.loadingPanel, EmulatorSlotPanel.State.LOADING.name());
      this.runningPanel = new JPanel(new BorderLayout());
      this.runningPanel.setBackground(Color.BLACK);
      this.slotDisplayComponent = new SwingDisplayComponent(null);
      this.runningPanel.add(this.slotDisplayComponent, "Center");
      this.centerContainer.add(this.runningPanel, EmulatorSlotPanel.State.RUNNING.name());
      this.errorPanel = this.createErrorPanel();
      this.centerContainer.add(this.errorPanel, EmulatorSlotPanel.State.ERROR.name());
      this.add(this.centerContainer, "Center");
      MouseAdapter mouseadapter = new MouseAdapter() {
         @Override
         public void mousePressed(MouseEvent event) {
            if (EmulatorSlotPanel.this.multiScreenPanel != null) {
               EmulatorSlotPanel.this.multiScreenPanel.userFocus(EmulatorSlotPanel.this);
            }
         }
      };
      // the strip, not the game image, zooms: a double tap on the image is the game's (client-ui.md 3.5.1)
      MouseAdapter zoomAdapter = new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent event) {
            if (event.getClickCount() == 2 && EmulatorSlotPanel.this.multiScreenPanel != null) {
               EmulatorSlotPanel.this.multiScreenPanel.toggleZoom(EmulatorSlotPanel.this);
            }
         }
      };
      this.headerPanel.addMouseListener(zoomAdapter);
      this.lblTitle.addMouseListener(zoomAdapter);
      this.badgeStrip.addMouseListener(zoomAdapter);
      this.badgeStrip.addMouseListener(mouseadapter);
      this.addMouseListener(mouseadapter);
      this.headerPanel.addMouseListener(mouseadapter);
      this.emptyPanel.addMouseListener(mouseadapter);
      this.runningPanel.addMouseListener(mouseadapter);
      this.slotDisplayComponent.addMouseListener(mouseadapter);
      this.setupDropTarget();
      this.setState(EmulatorSlotPanel.State.EMPTY);
      this.updateProxyStatus();
   }

   public void showProxyPopup(Component invoker) {
      JPopupMenu jpopupmenu = new JPopupMenu();
      JLabel jlabel = new JLabel("  Proxy cho Tab " + this.slotId);
      jlabel.setFont(new Font("Tahoma", 1, 11));
      jlabel.setForeground(new Color(0, 150, 255));
      jpopupmenu.add(jlabel);
      jpopupmenu.addSeparator();
      String s = ProxyManager.getInstance().getAssignedProxyId("slot_" + this.slotId);
      JRadioButtonMenuItem jradiobuttonmenuitem = new JRadioButtonMenuItem("Trực tiếp (Không dùng Proxy)", s == null);
      jradiobuttonmenuitem.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event4) {
            ProxyManager.getInstance().assignProxy("slot_" + EmulatorSlotPanel.this.slotId, null);
            Config.saveProxies();
            ProxyManager.getInstance().triggerSlotReconnect(EmulatorSlotPanel.this.slotId);
            EmulatorSlotPanel.this.updateProxyStatus();
         }
      });
      jpopupmenu.add(jradiobuttonmenuitem);
      jpopupmenu.addSeparator();
      List list = ProxyManager.getInstance().getProxies();
      if (list != null && !list.isEmpty()) {
         for (int i = 0; i < list.size(); i++) {
            final ProxyInfo proxyinfo = (ProxyInfo)list.get(i);
            boolean flag = proxyinfo.getId().equals(s);
            String s1 = proxyinfo.getName() + " [" + proxyinfo.getType() + " " + proxyinfo.getHost() + ":" + proxyinfo.getPort() + "]";
            JRadioButtonMenuItem jradiobuttonmenuitem1 = new JRadioButtonMenuItem(s1, flag);
            jradiobuttonmenuitem1.addActionListener(new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent event3) {
                  ProxyManager.getInstance().assignProxy("slot_" + EmulatorSlotPanel.this.slotId, proxyinfo.getId());
                  Config.saveProxies();
                  ProxyManager.getInstance().triggerSlotReconnect(EmulatorSlotPanel.this.slotId);
                  EmulatorSlotPanel.this.updateProxyStatus();
               }
            });
            jpopupmenu.add(jradiobuttonmenuitem1);
         }

         jpopupmenu.addSeparator();
      }

      JMenuItem jmenuitem = new JMenuItem("⚙ Quản lý danh sách Proxy...");
      jmenuitem.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event2) {
            Main main = EmulatorSlotPanel.this.multiScreenPanel != null ? EmulatorSlotPanel.this.multiScreenPanel.getMain() : null;
            if (main != null) {
               if (main.proxyDialog == null) {
                  main.proxyDialog = new ProxyDialog(main);
               }

               main.proxyDialog.setVisible(true);
               main.proxyDialog.toFront();
            }
         }
      });
      jpopupmenu.add(jmenuitem);
      jpopupmenu.show(invoker, 0, invoker.getHeight());
   }

   public SwingDisplayComponent getDisplayComponent() {
      return this.slotDisplayComponent;
   }

   public EmulatorSlotPanel.State getCurrentState() {
      return this.currentState;
   }

   public int getSlotId() {
      return this.slotId;
   }

   public void setState(EmulatorSlotPanel.State state) {
      this.currentState = state;
      if (this.multiScreenPanel != null) {
         this.multiScreenPanel.fireState(this);
      }

      this.cardLayout.show(this.centerContainer, state.name());
      if (state == EmulatorSlotPanel.State.RUNNING) {
         this.btnReload.setVisible(true);
         this.btnClose.setVisible(true);
      } else if (state == EmulatorSlotPanel.State.EMPTY) {
         this.gameTitle = "Trống";
         this.lblTitle.setText("Tab " + this.slotId + ": [Trống]");
         this.btnReload.setVisible(false);
         this.btnClose.setVisible(false);
         if (this.multiScreenPanel != null) {
            this.multiScreenPanel.updateTabTitle(this);
         }
      } else if (state == EmulatorSlotPanel.State.ERROR) {
         this.btnReload.setVisible(true);
         this.btnClose.setVisible(true);
      } else {
         this.btnReload.setVisible(false);
         this.btnClose.setVisible(false);
      }

      this.revalidate();
      this.repaint();
   }

   public File getCurrentJarFile() {
      return this.currentJarFile;
   }

   public void handleKeyTyped(KeyEvent keyEvent) {
      if (this.slotDevice != null || this.slotContext != null) {
         try {
            MIDletBridge.setThreadSlotId(this.slotId);
            if (this.currentMidletContext != null) {
               MIDletBridge.setThreadMIDletContext(this.currentMidletContext);
            }

            if (this.currentMidlet != null) {
               MIDletBridge.setCurrentMIDlet(this.currentMidlet);
            }

            if (this.slotContext != null) {
               DeviceImpl.setThreadEmulatorContext(this.slotContext);
            }

            if (this.slotDevice != null) {
               DeviceFactory.setThreadDevice(this.slotDevice);
            }

            InputMethod inputmethod = this.slotContext != null
               ? this.slotContext.getDeviceInputMethod()
               : (this.slotDevice != null ? this.slotDevice.getInputMethod() : null);
            if (inputmethod != null && inputmethod.getInputMethodListener() != null) {
               char c0 = keyEvent.getKeyChar();
               if (c0 >= ' ' && c0 != '\uffff' && inputmethod instanceof J2SEInputMethod) {
                  ((J2SEInputMethod)inputmethod).clipboardPaste(String.valueOf(c0));
               }

               return;
            }

            if (inputmethod instanceof J2SEInputMethod) {
               J2SEButton j2sebutton = ((J2SEInputMethod)inputmethod).getButton(keyEvent);
               if (j2sebutton != null) {
                  ((J2SEInputMethod)inputmethod).buttonTyped(j2sebutton);
               }
            }
         } catch (Throwable throwable) {
         }
      }
   }

   /** Swing thread: the manager's strip in place of the plain title (null: the title again). */
   public void applyBadge(SlotBadge b) {
      this.badgeStrip.setBadge(b);
      java.awt.Component want = b != null ? this.badgeStrip : this.lblTitle;
      if (this.titleHolder.getComponentCount() == 0 || this.titleHolder.getComponent(0) != want) {
         this.titleHolder.removeAll();
         this.titleHolder.add(want, "Center");
         this.titleHolder.revalidate();
         this.titleHolder.repaint();
      }

      if (b == null || !b.has(SlotBadge.CAPTCHA)) {
         this.setAlert(false);
      }
   }

   /** The captcha blink's phase: the red frame on, or the frame focus gives. */
   public void setAlert(boolean on) {
      if (this.alertOn != on) {
         this.alertOn = on;
         this.setBorder(on ? ALERT_BORDER : this.isFocused ? FOCUSED_BORDER : UNFOCUSED_BORDER);
      }
   }

   public void setFocused(boolean focused) {
      this.isFocused = focused;
      if (this.alertOn) {
         this.headerPanel.setBackground(focused ? new Color(24, 60, 100) : new Color(32, 35, 43));
         this.lblTitle.setForeground(focused ? Color.WHITE : new Color(200, 205, 215));
      } else if (focused) {
         this.setBorder(FOCUSED_BORDER);
         this.headerPanel.setBackground(new Color(24, 60, 100));
         this.lblTitle.setForeground(Color.WHITE);
      } else {
         this.setBorder(UNFOCUSED_BORDER);
         this.headerPanel.setBackground(new Color(32, 35, 43));
         this.lblTitle.setForeground(new Color(200, 205, 215));
      }

      this.repaint();
   }

   public EmulatorSlotPanel(int id, MultiScreenPanel parentPanel) {
      this.slotId = id;
      this.multiScreenPanel = parentPanel;
      this.initUI();
      this.addHierarchyListener(new java.awt.event.HierarchyListener() {
         @Override
         public void hierarchyChanged(java.awt.event.HierarchyEvent e) {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0L
               && EmulatorSlotPanel.this.multiScreenPanel != null) {
               EmulatorSlotPanel.this.multiScreenPanel.fireVisibility(EmulatorSlotPanel.this);
            }
         }
      });
   }

   public void setupDropTarget() {
      this.setTransferHandler(new TransferHandler() {
         @Override
         public boolean importData(TransferSupport support) {
            if (!this.canImport(support)) {
               return false;
            }

            try {
               Transferable transferable = support.getTransferable();
               Object object = transferable.getTransferData(DataFlavor.javaFileListFlavor);
               if (object instanceof List) {
                  List list = (List)object;
                  if (!list.isEmpty() && list.get(0) instanceof File) {
                     File file1 = (File)list.get(0);
                     String s = file1.getName().toLowerCase();
                     if (s.endsWith(".jar") || s.endsWith(".jad")) {
                        EmulatorSlotPanel.this.loadGame(file1);
                        return true;
                     }
                  }
               }
            } catch (Exception exception) {
               Logger.error(exception);
            }

            return false;
         }

         @Override
         public boolean canImport(TransferSupport support) {
            return support.isDataFlavorSupported(DataFlavor.javaFileListFlavor);
         }
      });
   }

   public void changeDevice(final DeviceEntry deviceEntry) {
      if (deviceEntry != null) {
         Thread thread = new Thread(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     ClassLoader classloader = EmulatorSlotPanel.this.slotClassLoader != null
                        ? EmulatorSlotPanel.this.slotClassLoader
                        : Main.class.getClassLoader();
                     if (deviceEntry.getFileName() != null) {
                        URL[] aurl = new URL[]{new File(Config.getConfigPath(), deviceEntry.getFileName()).toURI().toURL()};
                        classloader = Common.createExtensionsClassLoader(aurl);
                     }

                     if (EmulatorSlotPanel.this.slotContext != null) {
                        EmulatorSlotPanel.this.slotContext.getDeviceFontManager().init();
                        DeviceImpl deviceimpl = DeviceImpl.create(
                           EmulatorSlotPanel.this.slotContext, classloader, deviceEntry.getDescriptorLocation(), J2SEDevice.class
                        );
                        EmulatorSlotPanel.this.slotDevice = deviceimpl;
                        DeviceFactory.setThreadDevice(EmulatorSlotPanel.this.slotDevice);
                        if (EmulatorSlotPanel.this.slotDisplayComponent != null) {
                           EmulatorSlotPanel.this.slotDisplayComponent.setSlotDevice(EmulatorSlotPanel.this.slotDevice);
                           if (EmulatorSlotPanel.this.displayAccess != null) {
                              EmulatorSlotPanel.this.displayAccess.sizeChanged();
                           }

                           EmulatorSlotPanel.this.slotDisplayComponent.revalidate();
                           EmulatorSlotPanel.this.slotDisplayComponent.repaint();
                        }
                     }
                  } catch (Throwable throwable) {
                     Logger.error("Error changing device for Tab " + EmulatorSlotPanel.this.slotId, throwable);
                  }
               }
            },
            "ChangeDeviceTab" + this.slotId
         );
         thread.setDaemon(true);
         thread.start();
      }
   }

   public void notifyDisplaySizeChanged() {
      if (this.slotDisplayComponent != null) {
         this.slotDisplayComponent.repaint();
      }
   }

   public boolean isSyncKeyEnabled() {
      return this.chkSyncKey != null && this.chkSyncKey.isSelected();
   }

   public void openFileChooser() {
      JFileChooser jfilechooser = new JFileChooser();
      jfilechooser.setDialogTitle("Chọn file Game (.jar, .jad) cho Tab " + this.slotId);
      jfilechooser.setFileFilter(new FileNameExtensionFilter("Java ME Games (*.jar, *.jad)", "jar", "jad"));
      File file1 = new File(System.getProperty("user.home"), "Desktop");
      if (file1.exists()) {
         jfilechooser.setCurrentDirectory(file1);
      }

      int i = jfilechooser.showOpenDialog(this);
      if (i == 0) {
         this.loadGame(jfilechooser.getSelectedFile());
      }
   }

   public void handleKeyEvent(KeyEvent keyEvent, boolean pressed) {
      if (!pressed || keyEvent.getKeyCode() != 92 && keyEvent.getKeyChar() != '\\') {
         if (this.slotDevice != null || this.displayAccess != null) {
            try {
               MIDletBridge.setThreadSlotId(this.slotId);
               if (this.currentMidletContext != null) {
                  MIDletBridge.setThreadMIDletContext(this.currentMidletContext);
               }

               if (this.currentMidlet != null) {
                  MIDletBridge.setCurrentMIDlet(this.currentMidlet);
               }

               if (this.slotContext != null) {
                  DeviceImpl.setThreadEmulatorContext(this.slotContext);
               }

               if (this.slotDevice != null) {
                  DeviceFactory.setThreadDevice(this.slotDevice);
               }

               InputMethod inputmethod = this.slotContext != null
                  ? this.slotContext.getDeviceInputMethod()
                  : (this.slotDevice != null ? this.slotDevice.getInputMethod() : null);
               if (pressed && keyEvent.getKeyCode() == 86 && (keyEvent.getModifiers() & 2) != 0) {
                  Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
                  if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                     String s = (String)transferable.getTransferData(DataFlavor.stringFlavor);
                     if (s != null && s.length() > 0 && inputmethod instanceof J2SEInputMethod) {
                        ((J2SEInputMethod)inputmethod).clipboardPaste(s);
                        return;
                     }
                  }
               }

               char c0 = 0;
               if (keyEvent.getKeyChar() >= ' ' && keyEvent.getKeyChar() != '\uffff') {
                  c0 = keyEvent.getKeyChar();
               }

               if (keyEvent.getKeyCode() >= 96 && keyEvent.getKeyCode() <= 105) {
                  c0 = 0;
               }

               if (keyEvent.getKeyCode() >= 112 && keyEvent.getKeyCode() <= 123) {
                  c0 = 0;
               }

               if (keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 8) {
                  c0 = 0;
               }

               J2SEButton j2sebutton = null;
               if (inputmethod instanceof J2SEInputMethod) {
                  j2sebutton = ((J2SEInputMethod)inputmethod).getButton(keyEvent);
               }

               if (inputmethod != null && inputmethod.getInputMethodListener() != null) {
                  InputMethodListener inputmethodlistener = inputmethod.getInputMethodListener();
                  if (pressed) {
                     if (keyEvent.getKeyCode() == 8) {
                        int j1 = inputmethodlistener.getCaretPosition();
                        String s5 = inputmethodlistener.getText();
                        if (j1 > 0 && s5 != null && s5.length() > 0) {
                           String s7 = s5.substring(0, j1 - 1) + (j1 < s5.length() ? s5.substring(j1) : "");
                           inputmethodlistener.inputMethodTextChanged(new InputMethodEvent(2, j1 - 1, s7));
                           inputmethodlistener.caretPositionChanged(new InputMethodEvent(1, j1 - 1, s7));
                        }

                        return;
                     }

                     if (keyEvent.getKeyCode() == 127) {
                        int i1 = inputmethodlistener.getCaretPosition();
                        String s4 = inputmethodlistener.getText();
                        if (s4 != null && i1 < s4.length()) {
                           String s6 = s4.substring(0, i1) + s4.substring(i1 + 1);
                           inputmethodlistener.inputMethodTextChanged(new InputMethodEvent(2, i1, s6));
                           inputmethodlistener.caretPositionChanged(new InputMethodEvent(1, i1, s6));
                        }

                        return;
                     }

                     if (keyEvent.getKeyCode() == 37) {
                        int l = inputmethodlistener.getCaretPosition();
                        if (l > 0) {
                           inputmethodlistener.caretPositionChanged(new InputMethodEvent(1, l - 1, inputmethodlistener.getText()));
                        }

                        return;
                     }

                     if (keyEvent.getKeyCode() == 39) {
                        int k = inputmethodlistener.getCaretPosition();
                        String s3 = inputmethodlistener.getText();
                        if (s3 != null && k < s3.length()) {
                           inputmethodlistener.caretPositionChanged(new InputMethodEvent(1, k + 1, s3));
                        }

                        return;
                     }

                     if (keyEvent.getKeyCode() == 9) {
                        boolean flag = (keyEvent.getModifiers() & 1) != 0;

                        try {
                           J2SEButton j2sebutton1 = J2SEDeviceButtonsHelper.getButton(flag ? ButtonName.UP : ButtonName.DOWN);
                           int k1 = j2sebutton1 != null ? j2sebutton1.getKeyCode() : (flag ? 1 : 6);
                           DisplayAccess displayaccess1 = this.displayAccess;
                           if (displayaccess1 != null) {
                              displayaccess1.keyPressed(k1);
                              displayaccess1.keyReleased(k1);
                           }
                        } catch (Throwable throwable) {
                        }

                        return;
                     }
                  }

                  if (keyEvent.getKeyCode() != 38 && keyEvent.getKeyCode() != 40 && keyEvent.getKeyCode() != 10) {
                     return;
                  }
               }

               int j = 0;
               if (j2sebutton != null && c0 == 0) {
                  j = j2sebutton.getKeyCode();
               } else if (c0 != 0) {
                  j = c0;
               } else if (j2sebutton != null) {
                  j = j2sebutton.getKeyCode();
               }

               DisplayAccess displayaccess = this.displayAccess;
               if (displayaccess == null && this.currentMidletContext != null && this.currentMidletContext.getMIDletAccess() != null) {
                  displayaccess = this.currentMidletContext.getMIDletAccess().getDisplayAccess();
                  if (displayaccess != null) {
                     this.displayAccess = displayaccess;
                     if (this.slotDisplayComponent != null) {
                        this.slotDisplayComponent.setSlotDisplayAccess(displayaccess);
                     }
                  }
               }

               if (j != 0 && displayaccess != null) {
                  if (keyEvent.getKeyCode() == 27 && pressed && this.slotDevice != null) {
                     Enumeration enumeration = this.slotDevice.getSoftButtons().elements();
                     SoftButton softbutton = null;

                     while (enumeration.hasMoreElements()) {
                        SoftButton softbutton1 = (SoftButton)enumeration.nextElement();
                        if (softbutton1.getType() == 1 && softbutton1.getCommand() != null) {
                           int i = softbutton1.getCommand().getCommandType();
                           String s1 = softbutton1.getCommand().getLabel();
                           String s2 = s1 != null ? s1.toLowerCase() : "";
                           if (i == 3
                              || i == 2
                              || i == 7
                              || i == 6
                              || s2.contains("huỷ")
                              || s2.contains("hủy")
                              || s2.contains("cancel")
                              || s2.contains("đóng")
                              || s2.contains("quay lại")
                              || s2.contains("thoát")
                              || s2.contains("back")) {
                              softbutton = softbutton1;
                              break;
                           }
                        }
                     }

                     if (softbutton != null) {
                        try {
                           displayaccess.commandAction(softbutton.getCommand(), displayaccess.getCurrent());
                           return;
                        } catch (Throwable throwable3) {
                        }
                     }
                  }

                  if (keyEvent.getKeyCode() == 10
                     && pressed
                     && displayaccess.getCurrent() != null
                     && !(displayaccess.getCurrent() instanceof Canvas)
                     && this.slotDevice != null) {
                     Enumeration enumeration1 = this.slotDevice.getSoftButtons().elements();
                     SoftButton softbutton2 = null;

                     while (enumeration1.hasMoreElements()) {
                        SoftButton softbutton3 = (SoftButton)enumeration1.nextElement();
                        if (softbutton3.getType() == 1 && softbutton3.getCommand() != null) {
                           int l1 = softbutton3.getCommand().getCommandType();
                           String s8 = softbutton3.getCommand().getLabel();
                           String s10 = s8 != null ? s8.toLowerCase() : "";
                           if (l1 == 4
                              || s10.contains("ok")
                              || s10.contains("chọn")
                              || s10.contains("tiếp tục")
                              || s10.contains("xác nhận")
                              || s10.contains("đồng ý")
                              || s10.contains("select")
                              || s10.contains("login")) {
                              softbutton2 = softbutton3;
                              break;
                           }
                        }
                     }

                     if (softbutton2 == null) {
                        enumeration1 = this.slotDevice.getSoftButtons().elements();

                        while (enumeration1.hasMoreElements()) {
                           SoftButton softbutton4 = (SoftButton)enumeration1.nextElement();
                           if (softbutton4.getType() == 1 && softbutton4.getCommand() != null) {
                              int i2 = softbutton4.getCommand().getCommandType();
                              String s9 = softbutton4.getCommand().getLabel();
                              String s11 = s9 != null ? s9.toLowerCase() : "";
                              if (!s11.contains("huỷ")
                                 && !s11.contains("hủy")
                                 && !s11.contains("cancel")
                                 && !s11.contains("đóng")
                                 && i2 != 3
                                 && i2 != 2
                                 && i2 != 7) {
                                 softbutton2 = softbutton4;
                                 break;
                              }
                           }
                        }
                     }

                     if (softbutton2 != null) {
                        try {
                           displayaccess.commandAction(softbutton2.getCommand(), displayaccess.getCurrent());
                           return;
                        } catch (Throwable throwable2) {
                        }
                     }
                  }

                  if (j2sebutton instanceof SoftButton && pressed) {
                     Command command = ((SoftButton)j2sebutton).getCommand();
                     if (command != null) {
                        try {
                           if (command.equals(CommandManager.CMD_MENU)) {
                              CommandManager.getInstance().commandAction(command);
                           } else {
                              displayaccess.commandAction(command, displayaccess.getCurrent());
                           }
                        } catch (Throwable throwable1) {
                        }
                     }
                  }

                  if (pressed) {
                     displayaccess.keyPressed(j);
                  } else {
                     displayaccess.keyReleased(j);
                  }
               }
            } catch (Throwable throwable4) {
            }
         }
      } else {
         Main.toggleGlobalSleep();
      }
   }

   public boolean isSlotFocused() {
      return this.isFocused;
   }

   public void loadGame(final File jarFile) {
      if (jarFile != null && jarFile.exists()) {
         this.currentJarFile = jarFile;
         this.setState(EmulatorSlotPanel.State.LOADING);
         Thread thread = new Thread(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     EmulatorSlotPanel.this.destroyCurrentMidlet();
                     JarFile jarfile = new JarFile(jarFile);
                     Manifest manifest = jarfile.getManifest();
                     if (manifest == null) {
                        throw new IOException("Tệp JAR không có MANIFEST.MF hợp lệ.");
                     }

                     Attributes attributes = manifest.getMainAttributes();
                     String s1 = attributes.getValue("MIDlet-1");
                     String s2 = attributes.getValue("MIDlet-Name");
                     if (s2 == null || s2.trim().isEmpty()) {
                        s2 = jarFile.getName().replace(".jar", "");
                     }

                     HashMap hashmap = new HashMap();

                     for (Object object : attributes.keySet()) {
                        Name name = (Name)object;
                        hashmap.put(name.toString(), attributes.getValue(name));
                     }

                     jarfile.close();
                     if (s1 == null) {
                        throw new IOException("Không tìm thấy thông tin MIDlet-1 trong MANIFEST.MF.");
                     }

                     String[] astring = s1.split(",");
                     if (astring.length < 3) {
                        throw new IOException("Cấu trúc MIDlet-1 không hợp lệ: " + s1);
                     }

                     final String s3 = astring[0].trim();
                     String s4 = astring[2].trim();
                     URL url = jarFile.toURI().toURL();
                     EmulatorSlotPanel.this.slotClassLoader = new MIDletClassLoader(Main.class.getClassLoader());
                     EmulatorSlotPanel.this.slotClassLoader.setDelegatingToParent(true);
                     EmulatorSlotPanel.this.slotClassLoader.addURL(url);
                     MIDletClassLoader midletclassloader = EmulatorSlotPanel.this.slotClassLoader;
                     EmulatorSlotPanel.this.slotRms = new FileRecordStoreManager();
                     EmulatorSlotPanel.this.slotRms.setSlotId(EmulatorSlotPanel.this.slotId);
                     EmulatorSlotPanel.this.slotRms.setSuiteName(s2);
                     FileRecordStoreManager filerecordstoremanager = EmulatorSlotPanel.this.slotRms;
                     EmulatorSlotPanel.this.slotDisplayComponent.init();
                     EmulatorSlotPanel.this.slotContext = new SlotEmulatorContext(
                        EmulatorSlotPanel.this.slotId, EmulatorSlotPanel.this.slotDisplayComponent, midletclassloader
                     );
                     DeviceImpl.setThreadEmulatorContext(EmulatorSlotPanel.this.slotContext);
                     EmulatorSlotPanel.this.slotDevice = DeviceImpl.create(
                        EmulatorSlotPanel.this.slotContext, Main.class.getClassLoader(), "org/microemu/device/resizable/device.xml", J2SEDevice.class
                     );
                     DeviceFactory.setThreadDevice(EmulatorSlotPanel.this.slotDevice);
                     int i = EmulatorSlotPanel.this.slotDisplayComponent.getWidth();
                     int j = EmulatorSlotPanel.this.slotDisplayComponent.getHeight();
                     if (i > 50 && j > 50) {
                        DeviceDisplay devicedisplay = EmulatorSlotPanel.this.slotDevice.getDeviceDisplay();
                        if (devicedisplay instanceof DeviceDisplayImpl && ((DeviceDisplayImpl)devicedisplay).isResizable()) {
                           ((DeviceDisplayImpl)devicedisplay).setDisplayRectangle(new Rectangle(0, 0, i, j));
                        }
                     }

                     EmulatorSlotPanel.this.slotDisplayComponent.setSlotDevice(EmulatorSlotPanel.this.slotDevice);
                     MIDletContext midletcontext = new MIDletContext();
                     MIDletBridge.setThreadSlotId(EmulatorSlotPanel.this.slotId);
                     MIDletBridge.setThreadMIDletContext(midletcontext);
                     MIDletBridge.setThreadRecordStoreManager(filerecordstoremanager);
                     MIDletResourceLoader.setThreadClassLoader(midletclassloader);
                     SlotMicroEmulator slotmicroemulator = new SlotMicroEmulator(filerecordstoremanager, EmulatorSlotPanel.this);
                     slotmicroemulator.setAppProperties(hashmap);
                     midletcontext.setMicroEmulator(slotmicroemulator);
                     MIDletBridge.setThreadMicroEmulator(slotmicroemulator);
                     filerecordstoremanager.init(slotmicroemulator);
                     Class oclass = midletclassloader.loadClass(s4);
                     MIDlet midlet = (MIDlet)oclass.newInstance();
                     EmulatorSlotPanel.this.currentMidlet = midlet;
                     EmulatorSlotPanel.this.currentMidletContext = midletcontext;
                     if (midletcontext.getMIDletAccess() != null) {
                        midletcontext.getMIDletAccess().startApp();
                        EmulatorSlotPanel.this.displayAccess = midletcontext.getMIDletAccess().getDisplayAccess();
                        EmulatorSlotPanel.this.slotDisplayComponent.setSlotDisplayAccess(EmulatorSlotPanel.this.displayAccess);
                     }

                     SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                           EmulatorSlotPanel.this.gameTitle = s3.isEmpty() ? jarFile.getName() : s3;
                           EmulatorSlotPanel.this.lblTitle.setText("Tab " + EmulatorSlotPanel.this.slotId + ": " + EmulatorSlotPanel.this.gameTitle);
                           EmulatorSlotPanel.this.lblTitle.setToolTipText(EmulatorSlotPanel.this.gameTitle + " [" + jarFile.getAbsolutePath() + "]");
                           EmulatorSlotPanel.this.setState(EmulatorSlotPanel.State.RUNNING);
                           EmulatorSlotPanel.this.updateProxyStatus();
                           EmulatorSlotPanel.this.slotDisplayComponent.revalidate();
                           EmulatorSlotPanel.this.slotDisplayComponent.repaint();
                           if (EmulatorSlotPanel.this.multiScreenPanel != null) {
                              EmulatorSlotPanel.this.multiScreenPanel.setActiveSlot(EmulatorSlotPanel.this);
                              EmulatorSlotPanel.this.multiScreenPanel.updateTabTitle(EmulatorSlotPanel.this);
                           }
                        }
                     });
                  } catch (Throwable throwable) {
                     Logger.error("Lỗi khởi động slot " + EmulatorSlotPanel.this.slotId, throwable);
                     final String s = throwable.getMessage() != null ? throwable.getMessage() : throwable.toString();
                     SwingUtilities.invokeLater(
                        new Runnable() {
                           @Override
                           public void run() {
                              EmulatorSlotPanel.this.lblError
                                 .setText("<html><center><font color='#FF5555'><b>Lỗi nạp game:</b></font><br>" + s + "</center></html>");
                              EmulatorSlotPanel.this.setState(EmulatorSlotPanel.State.ERROR);
                           }
                        }
                     );
                  } finally {
                     MIDletBridge.setThreadMIDletContext(null);
                  }
               }
            },
            "SlotLoader-" + this.slotId
         );
         thread.setDaemon(true);
         thread.start();
      }
   }

   public DisplayAccess getDisplayAccess() {
      return this.displayAccess;
   }

   public void onMidletDestroyed() {
      SwingUtilities.invokeLater(
         new Runnable() {
            @Override
            public void run() {
               if (EmulatorSlotPanel.this.currentState == EmulatorSlotPanel.State.RUNNING
                  || EmulatorSlotPanel.this.currentState == EmulatorSlotPanel.State.LOADING) {
                  EmulatorSlotPanel.this.destroyCurrentMidlet();
                  EmulatorSlotPanel.this.setState(EmulatorSlotPanel.State.EMPTY);
               }
            }
         }
      );
   }

   public void updateNativeDeviceDisplaySize() {
      if (this.slotDisplayComponent != null) {
         this.slotDisplayComponent.repaint();
      }
   }

   public JPanel createEmptyPanel() {
      JPanel jpanel = new JPanel(new GridBagLayout()) {
         @Override
         public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D graphics2d = (Graphics2D)g.create();
            graphics2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics2d.setColor(new Color(35, 38, 48));
            graphics2d.fillRoundRect(8, 8, this.getWidth() - 16, this.getHeight() - 16, 12, 12);
            graphics2d.dispose();
         }
      };
      jpanel.setOpaque(false);
      jpanel.setCursor(Cursor.getPredefinedCursor(12));
      GridBagConstraints gridbagconstraints = new GridBagConstraints();
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.insets = new Insets(2, 4, 2, 4);
      JLabel jlabel = new JLabel("+", 0);
      jlabel.setFont(new Font("SansSerif", 1, 42));
      jlabel.setForeground(new Color(0, 180, 240));
      jpanel.add(jlabel, gridbagconstraints);
      gridbagconstraints.gridy++;
      JLabel jlabel1 = new JLabel("Thêm Game", 0);
      jlabel1.setFont(new Font("Tahoma", 1, 13));
      jlabel1.setForeground(new Color(220, 225, 235));
      jpanel.add(jlabel1, gridbagconstraints);
      gridbagconstraints.gridy++;
      JLabel jlabel2 = new JLabel("Tab " + this.slotId, 0);
      jlabel2.setFont(new Font("Tahoma", 0, 11));
      jlabel2.setForeground(new Color(130, 135, 150));
      jpanel.add(jlabel2, gridbagconstraints);
      jpanel.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent event) {
            EmulatorSlotPanel.this.openFileChooser();
         }
      });
      return jpanel;
   }

   public void setSyncKeyEnabled(boolean syncEnabled) {
      if (this.chkSyncKey != null && this.chkSyncKey.isSelected() != syncEnabled) {
         this.chkSyncKey.setSelected(syncEnabled);
      }
   }

   public enum State {
      EMPTY,
      LOADING,
      RUNNING,
      ERROR;
   }
}
