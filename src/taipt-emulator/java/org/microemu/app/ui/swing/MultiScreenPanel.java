package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.RenderingHints;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.MenuSelectionManager;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.JTextComponent;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.Message;

public class MultiScreenPanel extends JPanel implements KeyListener, SlotView {
   public static final int TOTAL_SLOTS = 10;
   public final List<EmulatorSlotPanel> slots = new ArrayList<>();
   /** Control Manager: slot state, visibility and removal (SlotStateListener). */
   public final List<SlotStateListener> stateListeners = new java.util.concurrent.CopyOnWriteArrayList<>();
   public EmulatorSlotPanel activeSlot = null;
   /** the slot shown large (client-ui.md 3.5.1), null in the plain grid */
   public EmulatorSlotPanel zoomedSlot = null;
   /** SlotView.setMotion: the captcha frame blinks */
   public volatile boolean motion = true;
   /** 1 Hz blink of the slots with a captcha, running only while there is one */
   private javax.swing.Timer blink;
   private boolean blinkPhase;
   public MultiScreenPanel.ViewMode currentViewMode = MultiScreenPanel.ViewMode.GRID;
   public boolean isUpdatingTabs = false;
   public final Main mainFrame;
   public JTabbedPane tabbedPane;

   public void initUI() {
      this.setBackground(new Color(18, 20, 26));
      this.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
      this.setFocusable(true);
      KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() {
         @Override
         public boolean dispatchKeyEvent(KeyEvent event) {
            Window window = KeyboardFocusManager.getCurrentKeyboardFocusManager().getActiveWindow();
            if (MultiScreenPanel.this.mainFrame != null && window == MultiScreenPanel.this.mainFrame) {
               if (event.getID() != 401 || event.getKeyCode() != 92 && event.getKeyChar() != '\\') {
                  if (MultiScreenPanel.this.mainFrame.isSleeping()) {
                     return false;
                  }

                  if (MenuSelectionManager.defaultManager().getSelectedPath().length > 0) {
                     return false;
                  }

                  Component component = KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner();
                  if (component instanceof JTextComponent) {
                     return false;
                  }

                  if (event.isAltDown()) {
                     return false;
                  }

                  if (!event.isControlDown() || event.getKeyCode() != 81 && event.getKeyCode() != 87) {
                     int k = event.getID();
                     if (k == 401) {
                        MultiScreenPanel.this.dispatchGlobalKeyEvent(event, true);
                        return true;
                     } else if (k == 402) {
                        MultiScreenPanel.this.dispatchGlobalKeyEvent(event, false);
                        return true;
                     } else if (k == 400) {
                        MultiScreenPanel.this.dispatchGlobalKeyTyped(event);
                        return true;
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  Main.toggleGlobalSleep();
                  return true;
               }
            } else {
               return false;
            }
         }
      });
      String s = Config.getTabViewMode();
      if ("GRID".equalsIgnoreCase(s)) {
         this.currentViewMode = MultiScreenPanel.ViewMode.GRID;
      } else {
         this.currentViewMode = MultiScreenPanel.ViewMode.TABBED;
      }

      int i = Config.getTabCount();
      if (i < 1) {
         i = 1;
      }

      for (int j = 1; j <= i; j++) {
         EmulatorSlotPanel emulatorslotpanel = new EmulatorSlotPanel(j, this);
         this.slots.add(emulatorslotpanel);
      }

      if (!this.slots.isEmpty()) {
         this.activeSlot = this.slots.get(0);
      }

      this.refreshLayout();
      if (this.activeSlot != null) {
         this.setActiveSlot(this.activeSlot);
      }

      if (this.mainFrame != null) {
         this.mainFrame.syncViewModeMenu(this.currentViewMode == MultiScreenPanel.ViewMode.TABBED);
      }
   }

   public void fireState(EmulatorSlotPanel p) {
      for (SlotStateListener l : this.stateListeners) {
         try {
            l.onState(p.getSlotId(), p.getCurrentState(), p.slotClassLoader);
         } catch (Throwable t) {
            t.printStackTrace();
         }
      }
   }

   public void fireVisibility(EmulatorSlotPanel p) {
      for (SlotStateListener l : this.stateListeners) {
         try {
            l.onVisibility(p.getSlotId(), p.isShowing());
         } catch (Throwable t) {
            t.printStackTrace();
         }
      }
   }

   public void fireRemoved(int slotId) {
      for (SlotStateListener l : this.stateListeners) {
         try {
            l.onRemoved(slotId);
         } catch (Throwable t) {
            t.printStackTrace();
         }
      }
   }

   public List<EmulatorSlotPanel> getAllSlots() {
      return new ArrayList<>(this.slots);
   }

   public void dispatchGlobalKeyTyped(KeyEvent event) {
      if (this.activeSlot != null && this.activeSlot.isSyncKeyEnabled()) {
         for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
            if (emulatorslotpanel.isSyncKeyEnabled() && emulatorslotpanel.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
               emulatorslotpanel.handleKeyTyped(event);
            }
         }
      } else if (this.activeSlot != null && this.activeSlot.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
         this.activeSlot.handleKeyTyped(event);
      }
   }

   public String getTabTitle(EmulatorSlotPanel slotPanel) {
      String s = "Tab " + slotPanel.getSlotId();
      String s1 = slotPanel.getGameTitle();
      if (s1 != null && !s1.trim().isEmpty() && !s1.trim().equalsIgnoreCase("Trống")) {
         s = s + " (" + s1 + ")";
      }

      return s;
   }

   public MultiScreenPanel.ViewMode getViewMode() {
      return this.currentViewMode;
   }

   public Main getMain() {
      return this.mainFrame;
   }

   public EmulatorSlotPanel getActiveSlot() {
      return this.activeSlot;
   }

   public void rebuildGrid() {
      if (this.tabbedPane != null) {
         this.tabbedPane.removeAll();
      }

      this.removeAll();
      if (this.zoomedSlot != null && this.slots.contains(this.zoomedSlot) && this.slots.size() > 1) {
         // the zoomed slot takes the area, the others a strip of small tiles beside it (still painted, still shown)
         this.setLayout(new BorderLayout(4, 4));
         this.add(this.zoomedSlot, "Center");
         JPanel strip = new JPanel(new GridLayout(Math.max(1, this.slots.size() - 1), 1, 4, 4));
         strip.setOpaque(false);
         strip.setPreferredSize(new Dimension(zoomStripWidth(this.getWidth()), 10));
         for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
            if (emulatorslotpanel != this.zoomedSlot) {
               strip.add(emulatorslotpanel);
            }
         }

         this.add(strip, "East");
      } else {
         int[] aint = getGridDimensions(this.slots.size());
         this.setLayout(new GridLayout(aint[0], aint[1], 4, 4));

         for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
            this.add(emulatorslotpanel);
         }
      }

      this.revalidate();
      this.repaint();
   }

   /** Width of the strip of small tiles beside a zoomed slot: a fifth of the area, 140 to 260 px. */
   public static int zoomStripWidth(int areaWidth) {
      return Math.max(140, Math.min(260, areaWidth / 5));
   }

   /** A click on a slot by the user: it becomes active and the manager selects its row (SlotViewListener.onFocus). */
   public void userFocus(EmulatorSlotPanel p) {
      this.setActiveSlot(p);
      for (SlotStateListener l : this.stateListeners) {
         if (l instanceof SlotViewListener) {
            try {
               ((SlotViewListener)l).onFocus(p.getSlotId());
            } catch (Throwable t) {
               t.printStackTrace();
            }
         }
      }
   }

   /** Double click on a slot's strip: zoom it, or back to the grid when it is the zoomed one. */
   public void toggleZoom(EmulatorSlotPanel p) {
      this.zoom(this.zoomedSlot == p ? null : p);
   }

   /** Swing thread: shows p large (null: the grid); grid view only, the tab view shows one slot anyway. */
   public void zoom(EmulatorSlotPanel p) {
      if (this.currentViewMode != MultiScreenPanel.ViewMode.GRID && p != null) {
         return;
      }

      EmulatorSlotPanel old = this.zoomedSlot;
      if (old == p) {
         return;
      }

      this.zoomedSlot = p;
      if (p != null) {
         this.setActiveSlot(p);
      }

      this.refreshLayout();
      if (old != null) {
         this.fireZoom(old.getSlotId(), false);
      }

      if (p != null) {
         this.fireZoom(p.getSlotId(), true);
      }
   }

   private void fireZoom(int slot, boolean zoomed) {
      for (SlotStateListener l : this.stateListeners) {
         if (l instanceof SlotViewListener) {
            try {
               ((SlotViewListener)l).onZoom(slot, zoomed);
            } catch (Throwable t) {
               t.printStackTrace();
            }
         }
      }
   }

   private EmulatorSlotPanel find(int slotId) {
      for (EmulatorSlotPanel p : this.slots) {
         if (p.getSlotId() == slotId) {
            return p;
         }
      }

      return null;
   }

   @Override
   public void setBadge(final int slot, final SlotBadge badge) {
      onSwing(new Runnable() {
         @Override
         public void run() {
            EmulatorSlotPanel p = MultiScreenPanel.this.find(slot);
            if (p != null) {
               p.applyBadge(badge);
               MultiScreenPanel.this.updateBlink();
            }
         }
      });
   }

   @Override
   public void requestFocus(final int slot, final boolean bringToFront) {
      onSwing(new Runnable() {
         @Override
         public void run() {
            EmulatorSlotPanel p = MultiScreenPanel.this.find(slot);
            if (p == null) {
               return;
            }

            if (p != MultiScreenPanel.this.activeSlot) {
               MultiScreenPanel.this.setActiveSlot(p); // no onFocus: the manager asked, it has the row selected
            }

            if (bringToFront && MultiScreenPanel.this.mainFrame != null) {
               Main f = MultiScreenPanel.this.mainFrame;
               if ((f.getExtendedState() & java.awt.Frame.ICONIFIED) != 0) {
                  f.setExtendedState(f.getExtendedState() & ~java.awt.Frame.ICONIFIED);
               }

               f.toFront();
               f.requestFocus();
            }
         }
      });
   }

   @Override
   public void setDisplay(final boolean smooth) {
      onSwing(new Runnable() {
         @Override
         public void run() {
            if (SwingDisplayComponent.smooth != smooth) {
               SwingDisplayComponent.smooth = smooth;
               MultiScreenPanel.this.repaint();
            }
         }
      });
   }

   @Override
   public void setZoom(final int slot) {
      onSwing(new Runnable() {
         @Override
         public void run() {
            MultiScreenPanel.this.zoom(slot > 0 ? MultiScreenPanel.this.find(slot) : null);
         }
      });
   }

   @Override
   public void setMotion(final boolean on) {
      onSwing(new Runnable() {
         @Override
         public void run() {
            MultiScreenPanel.this.motion = on;
            MultiScreenPanel.this.updateBlink();
         }
      });
   }

   private static void onSwing(Runnable r) {
      if (SwingUtilities.isEventDispatchThread()) {
         r.run();
      } else {
         SwingUtilities.invokeLater(r);
      }
   }

   /** Runs the 1 Hz captcha blink while a slot has a captcha and motion is on; a still red frame with motion off. */
   void updateBlink() {
      boolean any = false;
      for (EmulatorSlotPanel p : this.slots) {
         SlotBadge b = p.badgeStrip != null ? p.badgeStrip.getBadge() : null;
         boolean captcha = b != null && b.has(SlotBadge.CAPTCHA);
         any |= captcha;
         if (captcha && !this.motion) {
            p.setAlert(true);
         } else if (!captcha) {
            p.setAlert(false);
         }
      }

      if (any && this.motion) {
         if (this.blink == null) {
            this.blink = new javax.swing.Timer(500, new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent e) {
                  MultiScreenPanel.this.blinkPhase = !MultiScreenPanel.this.blinkPhase;
                  for (EmulatorSlotPanel p : MultiScreenPanel.this.slots) {
                     SlotBadge b = p.badgeStrip != null ? p.badgeStrip.getBadge() : null;
                     p.setAlert(b != null && b.has(SlotBadge.CAPTCHA) && MultiScreenPanel.this.blinkPhase);
                  }
               }
            });
         }

         if (!this.blink.isRunning()) {
            this.blink.start();
         }
      } else if (this.blink != null && this.blink.isRunning()) {
         this.blink.stop();
      }
   }

   public void refreshLayout() {
      if (this.currentViewMode == MultiScreenPanel.ViewMode.TABBED) {
         this.rebuildTabbed();
      } else {
         this.rebuildGrid();
      }

      for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
         emulatorslotpanel.notifyDisplaySizeChanged();
      }
   }

   public void updateTabTitle(EmulatorSlotPanel slotPanel) {
      if (this.currentViewMode == MultiScreenPanel.ViewMode.TABBED && this.tabbedPane != null) {
         int i = this.slots.indexOf(slotPanel);
         if (i >= 0 && i < this.tabbedPane.getTabCount()) {
            this.tabbedPane.setTitleAt(i, this.getTabTitle(slotPanel));
         }
      }
   }

   public void showTabListMenu(Component invoker, int menuX, int menuY) {
      if (this.slots != null && !this.slots.isEmpty()) {
         if (invoker != null && invoker.isShowing()) {
            final JPopupMenu jpopupmenu = new JPopupMenu();
            jpopupmenu.setBackground(Color.WHITE);
            jpopupmenu.setBorder(BorderFactory.createLineBorder(new Color(180, 185, 200), 1));
            JLabel jlabel = new JLabel("  DANH SÁCH TAB (" + this.slots.size() + ")  ");
            jlabel.setFont(new Font("Segoe UI", 1, 12));
            jlabel.setForeground(new Color(60, 60, 60));
            jpopupmenu.add(jlabel);
            jpopupmenu.addSeparator();
            JPanel jpanel = new JPanel();
            jpanel.setLayout(new BoxLayout(jpanel, 1));
            jpanel.setBackground(Color.WHITE);

            for (int i = 0; i < this.slots.size(); i++) {
               final EmulatorSlotPanel emulatorslotpanel = this.slots.get(i);
               boolean flag = emulatorslotpanel == this.activeSlot;
               String s = "Tab " + emulatorslotpanel.getSlotId();
               String s1 = emulatorslotpanel.getGameTitle();
               if (s1 != null && !s1.trim().isEmpty() && !s1.trim().equalsIgnoreCase("Trống")) {
                  s = s + ": " + s1;
               } else {
                  s = s + ": [Trống]";
               }

               JMenuItem jmenuitem = new JMenuItem(s);
               jmenuitem.setIcon(
                  flag
                     ? new MultiScreenPanel.TabStateIcon("[X]", new Color(0, 102, 204), true)
                     : new MultiScreenPanel.TabStateIcon("[  ]", new Color(110, 115, 125), false)
               );
               jmenuitem.setFont(new Font("Segoe UI", flag ? 1 : 0, 12));
               jmenuitem.setBackground(Color.WHITE);
               if (flag) {
                  jmenuitem.setForeground(new Color(0, 102, 204));
               } else {
                  jmenuitem.setForeground(new Color(20, 20, 20));
               }

               jmenuitem.setBorder(BorderFactory.createEmptyBorder(5, 4, 5, 12));
               jmenuitem.setCursor(new Cursor(12));
               jmenuitem.addActionListener(new ActionListener() {
                  @Override
                  public void actionPerformed(ActionEvent event) {
                     jpopupmenu.setVisible(false);
                     MultiScreenPanel.this.setActiveSlot(emulatorslotpanel);
                  }
               });
               jpanel.add(jmenuitem);
            }

            if (this.slots.size() > 15) {
               JScrollPane jscrollpane = new JScrollPane(jpanel);
               jscrollpane.setBorder(BorderFactory.createEmptyBorder());
               jscrollpane.getViewport().setBackground(Color.WHITE);
               jscrollpane.setPreferredSize(new Dimension(260, 380));
               jscrollpane.getVerticalScrollBar().setUnitIncrement(16);
               jpopupmenu.add(jscrollpane);
            } else {
               for (Component component : jpanel.getComponents()) {
                  jpopupmenu.add(component);
               }
            }

            Dimension dimension = jpopupmenu.getPreferredSize();
            int j = Math.min(menuX, (invoker != null ? invoker.getWidth() : 0) - dimension.width);
            jpopupmenu.show(invoker, j, menuY);
         }
      }
   }

   public void loadGameUrlToActive(final String gameUrl) {
      if (gameUrl != null && !gameUrl.trim().isEmpty()) {
         Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
               try {
                  File file1 = null;
                  String s = gameUrl.trim();
                  if (s.startsWith("file:/")) {
                     try {
                        file1 = new File(new URI(s));
                     } catch (Exception exception) {
                        file1 = new File(s.substring(6));
                     }
                  } else if (new File(s).exists()) {
                     file1 = new File(s);
                  } else if (s.startsWith("http://") || s.startsWith("https://")) {
                     URL url = new URL(s);
                     file1 = File.createTempFile("me2-dl-", ".jar");
                     file1.deleteOnExit();
                     InputStream inputstream = url.openStream();
                     FileOutputStream fileoutputstream = new FileOutputStream(file1);
                     byte[] abyte = new byte[8192];

                     int i;
                     while ((i = inputstream.read(abyte)) != -1) {
                        fileoutputstream.write(abyte, 0, i);
                     }

                     inputstream.close();
                     fileoutputstream.close();
                  }

                  if (file1 != null && file1.exists()) {
                     final File file2 = file1;
                     SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                           MultiScreenPanel.this.loadGameToActive(file2);
                        }
                     });
                  }
               } catch (Throwable throwable) {
                  Message.error("Error loading URL: " + gameUrl, throwable);
               }
            }
         }, "LoadUrlThread");
         thread.setDaemon(true);
         thread.start();
      }
   }

   @Override
   public void keyPressed(KeyEvent event) {
   }

   public void rebuildTabbed() {
      this.removeAll();
      this.setLayout(new BorderLayout());
      if (this.tabbedPane == null) {
         this.tabbedPane = new JTabbedPane(1, 1);
         this.tabbedPane.setFocusable(false);
         this.tabbedPane.setFont(new Font("Tahoma", 1, 12));
         this.tabbedPane.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent event) {
               if (!MultiScreenPanel.this.isUpdatingTabs) {
                  int j = MultiScreenPanel.this.tabbedPane.getSelectedIndex();
                  if (j >= 0 && j < MultiScreenPanel.this.slots.size()) {
                     MultiScreenPanel.this.setActiveSlot(MultiScreenPanel.this.slots.get(j));
                  }
               }
            }
         });
      }

      this.isUpdatingTabs = true;
      this.tabbedPane.removeAll();

      for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
         this.tabbedPane.addTab(this.getTabTitle(emulatorslotpanel), emulatorslotpanel);
      }

      if (this.activeSlot != null) {
         int i = this.slots.indexOf(this.activeSlot);
         if (i >= 0 && i < this.tabbedPane.getTabCount()) {
            this.tabbedPane.setSelectedIndex(i);
         }
      }

      this.isUpdatingTabs = false;
      this.add(this.tabbedPane, "Center");
      this.revalidate();
      this.repaint();
   }

   @Override
   public void keyReleased(KeyEvent event) {
   }

   public void setActiveSlot(EmulatorSlotPanel slotPanel) {
      this.activeSlot = slotPanel;

      for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
         boolean flag = emulatorslotpanel == slotPanel;
         emulatorslotpanel.setFocused(flag);
      }

      if (this.currentViewMode == MultiScreenPanel.ViewMode.TABBED && this.tabbedPane != null && !this.isUpdatingTabs) {
         int i = this.slots.indexOf(slotPanel);
         if (i >= 0 && i < this.tabbedPane.getTabCount() && this.tabbedPane.getSelectedIndex() != i) {
            this.isUpdatingTabs = true;
            this.tabbedPane.setSelectedIndex(i);
            this.isUpdatingTabs = false;
         }
      }

      if (this.mainFrame != null) {
         this.mainFrame.updateActiveTitle();
      }

      this.requestFocusInWindow();
   }

   public void loadGameToActive(File gameFile) {
      if (gameFile != null && gameFile.exists()) {
         EmulatorSlotPanel emulatorslotpanel = this.activeSlot != null ? this.activeSlot : (this.slots.isEmpty() ? null : this.slots.get(0));
         if (emulatorslotpanel != null) {
            emulatorslotpanel.loadGame(gameFile);
         }
      }
   }

   public void setViewMode(MultiScreenPanel.ViewMode viewMode) {
      if (viewMode == null) {
         viewMode = MultiScreenPanel.ViewMode.GRID;
      }

      if (this.currentViewMode != viewMode) {
         this.currentViewMode = viewMode;
         if (viewMode != MultiScreenPanel.ViewMode.GRID && this.zoomedSlot != null) {
            EmulatorSlotPanel z = this.zoomedSlot;
            this.zoomedSlot = null;
            this.fireZoom(z.getSlotId(), false);
         }
         Config.setTabViewMode(viewMode.name());
         this.refreshLayout();
         if (this.activeSlot != null) {
            this.setActiveSlot(this.activeSlot);
         }

         if (this.mainFrame != null) {
            this.mainFrame.syncViewModeMenu(this.currentViewMode == MultiScreenPanel.ViewMode.TABBED);
         }
      }
   }

   public MultiScreenPanel(Main main) {
      this.mainFrame = main;
      this.initUI();
   }

   public EmulatorSlotPanel getSlot(int slotId) {
      for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
         if (emulatorslotpanel.getSlotId() == slotId) {
            return emulatorslotpanel;
         }
      }

      return !this.slots.isEmpty() ? this.slots.get(0) : null;
   }

   public void addNewTab() {
      int i = 1;

      while (true) {
         boolean flag = false;

         for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
            if (emulatorslotpanel.getSlotId() == i) {
               flag = true;
               break;
            }
         }

         if (!flag) {
            EmulatorSlotPanel emulatorslotpanel1 = new EmulatorSlotPanel(i, this);
            if (this.isSyncAllEnabled()) {
               emulatorslotpanel1.setSyncKeyEnabled(true);
            }

            this.slots.add(emulatorslotpanel1);
            this.fireState(emulatorslotpanel1);
            Collections.sort(this.slots, new Comparator<EmulatorSlotPanel>() {
               public int compare(EmulatorSlotPanel first, EmulatorSlotPanel second) {
                  return first.getSlotId() - second.getSlotId();
               }
            });
            this.refreshLayout();
            this.setActiveSlot(emulatorslotpanel1);
            Config.setTabCount(this.slots.size());
            return;
         }

         i++;
      }
   }

   public void dispatchGlobalKeyEvent(KeyEvent event, boolean pressed) {
      if (this.activeSlot != null && this.activeSlot.isSyncKeyEnabled()) {
         for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
            if (emulatorslotpanel.isSyncKeyEnabled() && emulatorslotpanel.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
               emulatorslotpanel.handleKeyEvent(event, pressed);
            }
         }
      } else if (this.activeSlot != null && this.activeSlot.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
         this.activeSlot.handleKeyEvent(event, pressed);
      }
   }

   public EmulatorSlotPanel getSlotPanel(int slotId) {
      return this.getSlot(slotId);
   }

   public static int[] getGridDimensions(int slotCount) {
      if (slotCount <= 1) {
         return new int[]{1, 1};
      }

      if (slotCount == 2) {
         return new int[]{1, 2};
      }

      if (slotCount == 3) {
         return new int[]{1, 3};
      }

      if (slotCount == 4) {
         return new int[]{2, 2};
      }

      if (slotCount <= 6) {
         return new int[]{2, 3};
      }

      if (slotCount <= 8) {
         return new int[]{2, 4};
      }

      if (slotCount <= 10) {
         return new int[]{2, 5};
      }

      if (slotCount <= 12) {
         return new int[]{3, 4};
      }

      if (slotCount <= 15) {
         return new int[]{3, 5};
      }

      if (slotCount <= 18) {
         return new int[]{3, 6};
      }

      if (slotCount <= 20) {
         return new int[]{4, 5};
      }

      if (slotCount <= 24) {
         return new int[]{4, 6};
      }

      if (slotCount <= 28) {
         return new int[]{4, 7};
      }

      if (slotCount <= 32) {
         return new int[]{4, 8};
      }

      int i = (int)Math.ceil(Math.sqrt(slotCount * 1.6));
      int j = (int)Math.ceil((double)slotCount / i);
      return new int[]{j, i};
   }

   public int getSlotCount() {
      return this.slots.size();
   }

   public void onSlotSyncChanged() {
      if (this.slots.isEmpty()) {
         if (this.mainFrame != null) {
            this.mainFrame.updateSyncAllMenu(false);
         }
      } else {
         boolean flag = true;

         for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
            if (!emulatorslotpanel.isSyncKeyEnabled()) {
               flag = false;
               break;
            }
         }

         if (this.mainFrame != null) {
            this.mainFrame.updateSyncAllMenu(flag);
         }
      }
   }

   public void closeAllGames() {
      this.closeAllGames(true);
   }

   @Override
   public void keyTyped(KeyEvent event) {
   }

   public void setSyncAll(boolean enabled) {
      for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
         emulatorslotpanel.setSyncKeyEnabled(enabled);
      }

      if (this.mainFrame != null) {
         this.mainFrame.updateSyncAllMenu(enabled);
      }
   }

   public void loadGameToActiveOrFirstEmpty(File gameFile) {
      this.loadGameToActive(gameFile);
   }

   public boolean isSyncAllEnabled() {
      if (this.slots.isEmpty()) {
         return false;
      }

      for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
         if (!emulatorslotpanel.isSyncKeyEnabled()) {
            return false;
         }
      }

      return true;
   }

   public void closeAllGames(boolean confirm) {
      if (this.slots != null && !this.slots.isEmpty()) {
         int i = 0;

         for (EmulatorSlotPanel emulatorslotpanel : this.slots) {
            if (emulatorslotpanel.getCurrentState() == EmulatorSlotPanel.State.RUNNING
               || emulatorslotpanel.getCurrentState() == EmulatorSlotPanel.State.LOADING
               || emulatorslotpanel.getCurrentState() == EmulatorSlotPanel.State.ERROR) {
               i++;
            }
         }

         if (i == 0) {
            if (confirm) {
               JOptionPane.showMessageDialog(this, "Hiện không có game nào đang chạy.", "Thông báo", 1);
            }
         } else {
            if (confirm) {
               int j = JOptionPane.showConfirmDialog(
                  this, "Bạn có chắc chắn muốn đóng nhanh tất cả game đang chạy trên " + i + " Tab không?", "Xác nhận đóng tất cả game", 0, 2
               );
               if (j != 0) {
                  return;
               }
            }

            for (EmulatorSlotPanel emulatorslotpanel1 : this.slots) {
               if (emulatorslotpanel1.getCurrentState() == EmulatorSlotPanel.State.RUNNING
                  || emulatorslotpanel1.getCurrentState() == EmulatorSlotPanel.State.LOADING
                  || emulatorslotpanel1.getCurrentState() == EmulatorSlotPanel.State.ERROR) {
                  emulatorslotpanel1.destroyCurrentMidlet();
                  emulatorslotpanel1.setState(EmulatorSlotPanel.State.EMPTY);
               }
            }

            if (this.currentViewMode == MultiScreenPanel.ViewMode.TABBED && this.tabbedPane != null) {
               for (EmulatorSlotPanel emulatorslotpanel2 : this.slots) {
                  this.updateTabTitle(emulatorslotpanel2);
               }
            }

            this.refreshLayout();
         }
      }
   }

   public void removeActiveTab() {
      if (this.slots.size() <= 1) {
         JOptionPane.showMessageDialog(this, "Không thể xóa Tab cuối cùng! Cần duy trì ít nhất 1 Tab.", "Thông báo", 2);
      } else {
         EmulatorSlotPanel emulatorslotpanel = this.activeSlot != null ? this.activeSlot : this.slots.get(this.slots.size() - 1);
         if (emulatorslotpanel.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
            int i = JOptionPane.showConfirmDialog(
               this,
               "Tab "
                  + emulatorslotpanel.getSlotId()
                  + " đang chạy game ("
                  + emulatorslotpanel.getGameTitle()
                  + "). Bạn có chắc muốn đóng và xóa Tab này không?",
               "Xác nhận đóng Tab",
               0,
               3
            );
            if (i != 0) {
               return;
            }
         }

         int k = this.slots.indexOf(emulatorslotpanel);
         emulatorslotpanel.destroyCurrentMidlet();
         this.slots.remove(emulatorslotpanel);
         if (this.zoomedSlot == emulatorslotpanel) {
            this.zoomedSlot = null;
            this.fireZoom(emulatorslotpanel.getSlotId(), false);
         }

         this.fireRemoved(emulatorslotpanel.getSlotId());
         if (this.tabbedPane != null) {
            this.tabbedPane.remove(emulatorslotpanel);
         }

         this.remove(emulatorslotpanel);
         if (!this.slots.isEmpty()) {
            int j = Math.max(0, Math.min(k, this.slots.size() - 1));
            this.setActiveSlot(this.slots.get(j));
         } else {
            this.activeSlot = null;
         }

         this.refreshLayout();
         Config.setTabCount(this.slots.size());
         this.onSlotSyncChanged();
      }
   }

   private static class TabStateIcon implements Icon {
      public final String text;
      public final Color color;
      public final boolean bold;

      @Override
      public void paintIcon(Component component, Graphics graphics, int iconX, int iconY) {
         Graphics2D graphics2d = (Graphics2D)graphics.create();
         graphics2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         graphics2d.setFont(new Font("Segoe UI", this.bold ? 1 : 0, 12));
         graphics2d.setColor(this.color);
         FontMetrics fontmetrics = graphics2d.getFontMetrics();
         int i = iconY + (this.getIconHeight() - fontmetrics.getHeight()) / 2 + fontmetrics.getAscent();
         graphics2d.drawString(this.text, iconX, i);
         graphics2d.dispose();
      }

      @Override
      public int getIconHeight() {
         return 16;
      }

      @Override
      public int getIconWidth() {
         return 18;
      }

      public TabStateIcon(String str, Color color2, boolean flag2) {
         this.text = str;
         this.color = color2;
         this.bold = flag2;
      }
   }

   public enum ViewMode {
      GRID,
      TABBED;
   }
}
