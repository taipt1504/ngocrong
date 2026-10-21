package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;

public class ProxyDialog extends JDialog {
   public Main main;
   public ProxyInfo selectedProxy;
   public JList proxyList;
   public DefaultListModel proxyListModel;
   public DefaultTreeModel midletTreeModel;
   public JTree midletTree;

   public void editProxy() {
      if (this.selectedProxy == null) {
         JOptionPane.showMessageDialog(this, "Please select a proxy to edit.");
      } else {
         ProxyEditDialog proxyeditdialog = new ProxyEditDialog(this, this.selectedProxy);
         proxyeditdialog.setVisible(true);
         if (proxyeditdialog.isSaved()) {
            ProxyManager.getInstance().updateProxy(proxyeditdialog.getProxyInfo());
            Config.saveProxies();
            this.refreshProxies();
         }
      }
   }

   public void importProxies() {
      JFileChooser jfilechooser = new JFileChooser();
      jfilechooser.setDialogTitle("Select Proxy List File (.txt)");
      if (jfilechooser.showOpenDialog(this) == 0) {
         File file1 = jfilechooser.getSelectedFile();
         int i = 0;
         BufferedReader bufferedreader = null;

         try {
            bufferedreader = new BufferedReader(new FileReader(file1));
            List list = ProxyManager.getInstance().getProxies();

            String s;
            while ((s = bufferedreader.readLine()) != null) {
               s = s.trim();
               if (!s.isEmpty()) {
                  String[] astring = s.split(":");
                  if (astring.length >= 2) {
                     String s1 = astring[0].trim();
                     int j = Integer.parseInt(astring[1].trim());
                     boolean flag = false;

                     for (int k = 0; k < list.size(); k++) {
                        ProxyInfo proxyinfo = (ProxyInfo)list.get(k);
                        if (proxyinfo.getHost().equalsIgnoreCase(s1) && proxyinfo.getPort() == j) {
                           flag = true;
                           break;
                        }
                     }

                     if (!flag) {
                        ProxyInfo proxyinfo1 = new ProxyInfo();
                        proxyinfo1.setId(UUID.randomUUID().toString());
                        proxyinfo1.setHost(s1);
                        proxyinfo1.setPort(j);
                        if (astring.length >= 4) {
                           proxyinfo1.setUsername(astring[2].trim());
                           proxyinfo1.setPassword(astring[3].trim());
                        }

                        proxyinfo1.setName("Import " + proxyinfo1.getHost());
                        proxyinfo1.setType(ProxyInfo.Type.HTTP);
                        proxyinfo1.setEnabled(true);
                        ProxyManager.getInstance().addProxy(proxyinfo1);
                        i++;
                     }
                  }
               }
            }

            Config.saveProxies();
            this.refreshProxies();
            JOptionPane.showMessageDialog(this, "Successfully imported " + i + " new proxies.");
         } catch (Exception exception1) {
            JOptionPane.showMessageDialog(this, "Error: " + exception1.getMessage());
         } finally {
            if (bufferedreader != null) {
               try {
                  bufferedreader.close();
               } catch (Exception exception) {
               }
            }
         }
      }
   }

   public void refreshMidlets() {
      DefaultMutableTreeNode defaultmutabletreenode = (DefaultMutableTreeNode)this.midletTreeModel.getRoot();
      defaultmutabletreenode.removeAllChildren();
      if (this.selectedProxy == null) {
         this.midletTreeModel.reload();
      } else {
         List list = this.main != null && this.main.multiScreenPanel != null ? this.main.multiScreenPanel.getAllSlots() : Collections.EMPTY_LIST;
         boolean flag = this.selectedProxy != null && !list.isEmpty();

         for (int i = 0; i < list.size(); i++) {
            EmulatorSlotPanel emulatorslotpanel = (EmulatorSlotPanel)list.get(i);
            String s = ProxyManager.getInstance().getAssignedProxyId("slot_" + emulatorslotpanel.getSlotId());
            if (this.selectedProxy == null || !this.selectedProxy.getId().equals(s)) {
               flag = false;
               break;
            }
         }

         String s5 = list.isEmpty() ? "Tất cả các Tab" : "Tất cả các Tab (" + list.size() + " Tab)";
         ProxyDialog.CheckBoxNode proxydialog$checkboxnode1 = new ProxyDialog.CheckBoxNode(s5, "ALL_TABS", flag);
         DefaultMutableTreeNode defaultmutabletreenode1 = new DefaultMutableTreeNode(proxydialog$checkboxnode1);
         defaultmutabletreenode.add(defaultmutabletreenode1);

         for (int j = 0; j < list.size(); j++) {
            EmulatorSlotPanel emulatorslotpanel1 = (EmulatorSlotPanel)list.get(j);
            int k = emulatorslotpanel1.getSlotId();
            String s1 = "slot_" + k;
            String s2 = ProxyManager.getInstance().getAssignedProxyId(s1);
            ProxyInfo proxyinfo = ProxyManager.getInstance().getProxyById(s2);
            String s3 = proxyinfo != null ? " [Proxy: " + proxyinfo.getName() + "]" : " [Trực tiếp / Không Proxy]";
            String s4 = "Tab " + k + s3;
            if (emulatorslotpanel1.getCurrentJarFile() != null) {
               s4 = "Tab " + k + " (" + emulatorslotpanel1.getCurrentJarFile().getName() + ")" + s3;
            }

            ProxyDialog.CheckBoxNode proxydialog$checkboxnode = new ProxyDialog.CheckBoxNode(
               s4, s1, this.selectedProxy != null && this.selectedProxy.getId().equals(s2)
            );
            defaultmutabletreenode1.add(new DefaultMutableTreeNode(proxydialog$checkboxnode));
         }

         if (this.main != null && this.main.common != null && this.main.common.jad != null) {
            JadProperties jadproperties = this.main.common.jad;
            String s6 = jadproperties.getSuiteName();
            if (s6 != null) {
               Vector vector = jadproperties.getChildrenMidletEntries();
               if (vector != null && !vector.isEmpty()) {
                  ProxyDialog.CheckBoxNode proxydialog$checkboxnode2 = new ProxyDialog.CheckBoxNode("Legacy Suite: " + s6, s6, false);
                  DefaultMutableTreeNode defaultmutabletreenode2 = new DefaultMutableTreeNode(proxydialog$checkboxnode2);
                  defaultmutabletreenode.add(defaultmutabletreenode2);

                  for (int l = 0; l < vector.size(); l++) {
                     JadMidletEntry jadmidletentry = (JadMidletEntry)vector.get(l);
                     String s7 = s6 + "#" + jadmidletentry.getName();
                     defaultmutabletreenode2.add(new DefaultMutableTreeNode(new ProxyDialog.CheckBoxNode(jadmidletentry.getName() + " (Con)", s7, false)));
                     ProxyManager.getInstance().registerMidletClass(jadmidletentry.getClassName(), s7);
                  }
               }
            }
         }

         this.midletTreeModel.reload();
         this.expandAll();
         this.updateMidletSelection();
      }
   }

   public void refreshProxies() {
      this.proxyListModel.clear();
      List list = ProxyManager.getInstance().getProxies();

      for (int i = 0; i < list.size(); i++) {
         this.proxyListModel.addElement(list.get(i));
      }
   }

   public void addProxy() {
      ProxyEditDialog proxyeditdialog = new ProxyEditDialog(this, null);
      proxyeditdialog.setVisible(true);
      if (proxyeditdialog.isSaved()) {
         ProxyManager.getInstance().addProxy(proxyeditdialog.getProxyInfo());
         Config.saveProxies();
         this.refreshProxies();
      }
   }

   public void recursiveSetSelected(DefaultMutableTreeNode node, boolean selected) {
      if (node.getUserObject() instanceof ProxyDialog.CheckBoxNode) {
         ProxyDialog.CheckBoxNode proxydialog$checkboxnode = (ProxyDialog.CheckBoxNode)node.getUserObject();
         proxydialog$checkboxnode.setSelected(selected);
         this.handleAssignmentChange(proxydialog$checkboxnode);
      }

      for (int i = 0; i < node.getChildCount(); i++) {
         this.recursiveSetSelected((DefaultMutableTreeNode)node.getChildAt(i), selected);
      }
   }

   public JPanel createMidletPanel() {
      JPanel jpanel = new JPanel(new BorderLayout());
      jpanel.setBorder(BorderFactory.createTitledBorder("Gán Proxy cho từng Tab"));
      this.midletTree = new JTree(new DefaultMutableTreeNode("Root"));

      try {
         this.midletTree.setRootVisible(false);
      } catch (Throwable throwable) {
      }

      this.midletTree.setCellRenderer(new ProxyDialog.CheckBoxNodeRenderer());
      this.midletTree.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent event9) {
            int i = event9.getX();
            int j = event9.getY();
            int k = ProxyDialog.this.midletTree.getRowForLocation(i, j);
            if (k == -1) {
               TreePath treepath = ProxyDialog.this.midletTree.getClosestPathForLocation(i, j);
               if (treepath != null) {
                  Rectangle rectangle = ProxyDialog.this.midletTree.getPathBounds(treepath);
                  if (rectangle != null && j >= rectangle.y && j <= rectangle.y + rectangle.height) {
                     k = ProxyDialog.this.midletTree.getRowForPath(treepath);
                  }
               }
            }

            TreePath treepath1 = ProxyDialog.this.midletTree.getPathForRow(k);
            if (treepath1 != null) {
               DefaultMutableTreeNode defaultmutabletreenode = (DefaultMutableTreeNode)treepath1.getLastPathComponent();
               if (defaultmutabletreenode.getUserObject() instanceof ProxyDialog.CheckBoxNode) {
                  ProxyDialog.CheckBoxNode proxydialog$checkboxnode = (ProxyDialog.CheckBoxNode)defaultmutabletreenode.getUserObject();
                  boolean flag = !proxydialog$checkboxnode.isSelected();
                  ProxyDialog.this.recursiveSetSelected(defaultmutabletreenode, flag);
                  ProxyDialog.this.refreshMidlets();
               }
            }
         }
      });
      this.midletTreeModel = (DefaultTreeModel)this.midletTree.getModel();
      jpanel.add(new JScrollPane(this.midletTree), "Center");
      return jpanel;
   }

   public JPanel createProxyPanel() {
      JPanel jpanel = new JPanel(new BorderLayout());
      jpanel.setBorder(BorderFactory.createTitledBorder("Proxies"));
      this.proxyListModel = new DefaultListModel();
      this.proxyList = new JList(this.proxyListModel);

      try {
         this.proxyList.setSelectionMode(2);
      } catch (Throwable throwable) {
      }

      this.proxyList.setCellRenderer(new ProxyDialog.ProxyListRenderer());
      this.proxyList.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent event8) {
            int i = ProxyDialog.this.proxyList.locationToIndex(event8.getPoint());
            if (i != -1) {
               ProxyInfo proxyinfo = (ProxyInfo)ProxyDialog.this.proxyListModel.getElementAt(i);
               if (event8.getX() < 25) {
                  proxyinfo.setEnabled(!proxyinfo.isEnabled());
                  ProxyDialog.this.proxyList.repaint();
                  Config.saveProxies();
                  ProxyManager.getInstance().triggerGlobalReconnect();
               }
            }
         }
      });
      this.proxyList.addListSelectionListener(new ListSelectionListener() {
         @Override
         public void valueChanged(ListSelectionEvent event) {
            if (!event.getValueIsAdjusting()) {
               ProxyDialog.this.selectedProxy = (ProxyInfo)ProxyDialog.this.proxyList.getSelectedValue();
               ProxyDialog.this.refreshMidlets();
            }
         }
      });
      jpanel.add(new JScrollPane(this.proxyList), "Center");
      JPanel jpanel1 = new JPanel(new GridLayout(3, 1, 2, 2));
      JPanel jpanel2 = new JPanel(new GridLayout(1, 2, 2, 2));
      JButton jbutton = new JButton("Add");
      jbutton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event7) {
            ProxyDialog.this.addProxy();
         }
      });
      JButton jbutton1 = new JButton("Edit");
      jbutton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event6) {
            ProxyDialog.this.editProxy();
         }
      });
      jpanel2.add(jbutton);
      jpanel2.add(jbutton1);
      JPanel jpanel3 = new JPanel(new GridLayout(1, 2, 2, 2));
      JButton jbutton2 = new JButton("Delete");
      jbutton2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event5) {
            ProxyDialog.this.deleteProxy();
         }
      });
      JButton jbutton3 = new JButton("Check");
      jbutton3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event4) {
            ProxyDialog.this.checkConnection();
         }
      });
      jpanel3.add(jbutton2);
      jpanel3.add(jbutton3);
      JButton jbutton4 = new JButton("Import List (.txt)");
      jbutton4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event3) {
            ProxyDialog.this.importProxies();
         }
      });
      jpanel1.add(jpanel2);
      jpanel1.add(jpanel3);
      jpanel1.add(jbutton4);
      jpanel.add(jpanel1, "South");
      return jpanel;
   }

   public void updateMidletSelection() {
      this.clearTreeSelection((DefaultMutableTreeNode)this.midletTreeModel.getRoot());
      if (this.selectedProxy != null) {
         this.updateTreeSelection((DefaultMutableTreeNode)this.midletTreeModel.getRoot());
      }

      this.midletTree.repaint();
   }

   public void expandAll() {
      for (int i = 0; i < this.midletTree.getRowCount(); i++) {
         this.midletTree.expandRow(i);
      }
   }

   @Override
   public void setVisible(boolean shown) {
      if (shown) {
         this.refreshProxies();
         this.refreshMidlets();
      }

      super.setVisible(shown);
   }

   public ProxyDialog(Main mainFrame) {
      super(mainFrame, "Proxy Management", false);
      this.main = mainFrame;

      try {
         this.setResizable(false);
      } catch (Throwable throwable) {
      }

      Container container = this.getContentPane();
      container.setLayout(new BorderLayout());
      this.setSize(800, 500);
      this.setLocationRelativeTo(mainFrame);
      JPanel jpanel = new JPanel(new GridLayout(1, 2, 10, 0));
      jpanel.add(this.createProxyPanel());
      jpanel.add(this.createMidletPanel());
      container.add(jpanel, "Center");
      JPanel jpanel1 = new JPanel(new FlowLayout(2));
      JButton jbutton = new JButton("Close");
      jbutton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event2) {
            ProxyDialog.this.dispose();
         }
      });
      jpanel1.add(jbutton);
      container.add(jpanel1, "South");
      this.refreshProxies();
      this.refreshMidlets();
   }

   public void deleteProxy() {
      Object[] aobject = this.proxyList.getSelectedValues();
      if (aobject != null && aobject.length != 0) {
         int i = JOptionPane.showConfirmDialog(this, "Delete " + aobject.length + " proxy(ies)?", "Confirm", 0);
         if (i == 0) {
            for (int j = 0; j < aobject.length; j++) {
               ProxyInfo proxyinfo = (ProxyInfo)aobject[j];
               ProxyManager.getInstance().removeProxy(proxyinfo.getId());
            }

            Config.saveProxies();
            this.selectedProxy = null;
            this.refreshProxies();
            this.refreshMidlets();
         }
      } else {
         JOptionPane.showMessageDialog(this, "Please select one or more proxies to delete.");
      }
   }

   public void updateTreeSelection(DefaultMutableTreeNode node) {
      if (node.getUserObject() instanceof ProxyDialog.CheckBoxNode) {
         ProxyDialog.CheckBoxNode proxydialog$checkboxnode = (ProxyDialog.CheckBoxNode)node.getUserObject();
         if ("ALL_TABS".equals(proxydialog$checkboxnode.getId())) {
            List list = this.main != null && this.main.multiScreenPanel != null ? this.main.multiScreenPanel.getAllSlots() : Collections.EMPTY_LIST;
            boolean flag = this.selectedProxy != null && !list.isEmpty();

            for (int i = 0; i < list.size(); i++) {
               EmulatorSlotPanel emulatorslotpanel = (EmulatorSlotPanel)list.get(i);
               String s = ProxyManager.getInstance().getAssignedProxyId("slot_" + emulatorslotpanel.getSlotId());
               if (this.selectedProxy == null || !this.selectedProxy.getId().equals(s)) {
                  flag = false;
                  break;
               }
            }

            proxydialog$checkboxnode.setSelected(flag);
         } else {
            String s1 = ProxyManager.getInstance().getAssignedProxyId(proxydialog$checkboxnode.getId());
            proxydialog$checkboxnode.setSelected(this.selectedProxy != null && this.selectedProxy.getId().equals(s1));
         }
      }

      for (int j = 0; j < node.getChildCount(); j++) {
         this.updateTreeSelection((DefaultMutableTreeNode)node.getChildAt(j));
      }
   }

   public void handleAssignmentChange(ProxyDialog.CheckBoxNode node) {
      if (this.selectedProxy != null && node != null && !"ALL_TABS".equals(node.getId())) {
         if (node.isSelected()) {
            ProxyManager.getInstance().assignProxy(node.getId(), this.selectedProxy.getId());
         } else {
            String s = ProxyManager.getInstance().getAssignedProxyId(node.getId());
            if (this.selectedProxy.getId().equals(s)) {
               ProxyManager.getInstance().assignProxy(node.getId(), null);
            }
         }

         Config.saveProxies();
         if (node.getId() != null && node.getId().startsWith("slot_")) {
            try {
               int i = Integer.parseInt(node.getId().substring(5));
               ProxyManager.getInstance().triggerSlotReconnect(i);
               if (this.main != null && this.main.multiScreenPanel != null) {
                  EmulatorSlotPanel emulatorslotpanel = this.main.multiScreenPanel.getSlotPanel(i);
                  if (emulatorslotpanel != null) {
                     emulatorslotpanel.updateProxyStatus();
                  }
               }
            } catch (Exception exception) {
            }
         }
      }
   }

   public void clearTreeSelection(DefaultMutableTreeNode node) {
      if (node.getUserObject() instanceof ProxyDialog.CheckBoxNode) {
         ((ProxyDialog.CheckBoxNode)node.getUserObject()).setSelected(false);
      }

      for (int i = 0; i < node.getChildCount(); i++) {
         this.clearTreeSelection((DefaultMutableTreeNode)node.getChildAt(i));
      }
   }

   public void checkConnection() {
      if (this.selectedProxy == null) {
         JOptionPane.showMessageDialog(this, "Please select a proxy to check.");
      } else {
         new Thread(new Runnable() {
            @Override
            public void run() {
               try {
                  final ProxyInfo proxyinfo = ProxyDialog.this.selectedProxy;
                  Proxy proxy;
                  if (proxyinfo.getType() == ProxyInfo.Type.SOCKS5) {
                     proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(proxyinfo.getHost(), proxyinfo.getPort()));
                  } else {
                     proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyinfo.getHost(), proxyinfo.getPort()));
                  }

                  if (proxyinfo.getUsername() != null && !proxyinfo.getUsername().isEmpty()) {
                     Authenticator.setDefault(new Authenticator() {
                        @Override
                        public PasswordAuthentication getPasswordAuthentication() {
                           return new PasswordAuthentication(proxyinfo.getUsername(), proxyinfo.getPassword().toCharArray());
                        }
                     });
                  }

                  URL url = new URL("http://www.google.com");
                  HttpURLConnection httpurlconnection = (HttpURLConnection)url.openConnection(proxy);
                  httpurlconnection.setConnectTimeout(5000);
                  httpurlconnection.connect();
                  final int i = httpurlconnection.getResponseCode();
                  SwingUtilities.invokeLater(new Runnable() {
                     @Override
                     public void run() {
                        JOptionPane.showMessageDialog(ProxyDialog.this, "Connection successful! Response code: " + i);
                     }
                  });
               } catch (Exception exception) {
                  SwingUtilities.invokeLater(new Runnable() {
                     @Override
                     public void run() {
                        JOptionPane.showMessageDialog(ProxyDialog.this, "Connection failed: " + exception.getMessage());
                     }
                  });
               }
            }
         }).start();
      }
   }

   public static class CheckBoxNode {
      public String text;
      public String id;
      public boolean selected;

      public boolean isSelected() {
         return this.selected;
      }

      public String getText() {
         return this.text;
      }

      public void setSelected(boolean checked) {
         this.selected = checked;
      }

      @Override
      public String toString() {
         return this.text;
      }

      public CheckBoxNode(String str, String str2, boolean flag2) {
         this.text = str;
         this.id = str2;
         this.selected = flag2;
      }

      public String getId() {
         return this.id;
      }
   }

   private static class CheckBoxNodeRenderer extends JCheckBox implements TreeCellRenderer {
      public CheckBoxNodeRenderer() {
         this.setOpaque(true);
      }

      @Override
      public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected, boolean expanded, boolean leaf, int row, boolean hasFocus) {
         DefaultMutableTreeNode defaultmutabletreenode = (DefaultMutableTreeNode)value;
         Object object = defaultmutabletreenode.getUserObject();
         if (object instanceof ProxyDialog.CheckBoxNode) {
            ProxyDialog.CheckBoxNode proxydialog$checkboxnode = (ProxyDialog.CheckBoxNode)object;
            this.setText(proxydialog$checkboxnode.getText());
            this.setSelected(proxydialog$checkboxnode.isSelected());
         } else {
            this.setText(value.toString());
            this.setSelected(false);
         }

         if (selected) {
            this.setBackground(UIManager.getColor("Tree.selectionBackground"));
            this.setForeground(UIManager.getColor("Tree.selectionForeground"));
         } else {
            this.setBackground(tree.getBackground());
            this.setForeground(tree.getForeground());
         }

         return this;
      }
   }

   private static class ProxyListRenderer extends JPanel implements ListCellRenderer {
      public JCheckBox checkBox = new JCheckBox();
      public JLabel label = new JLabel();

      public ProxyListRenderer() {
         this.setLayout(new BorderLayout());
         this.add(this.checkBox, "West");
         this.add(this.label, "Center");
      }

      @Override
      public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
         ProxyInfo proxyinfo = (ProxyInfo)value;
         this.checkBox.setSelected(proxyinfo.isEnabled());
         this.label.setText(proxyinfo.toString());
         if (isSelected) {
            this.setBackground(list.getSelectionBackground());
            this.setForeground(list.getSelectionForeground());
            this.checkBox.setBackground(list.getSelectionBackground());
            this.label.setForeground(list.getSelectionForeground());
         } else {
            this.setBackground(list.getBackground());
            this.setForeground(list.getForeground());
            this.checkBox.setBackground(list.getBackground());
            this.label.setForeground(list.getForeground());
         }

         return this;
      }
   }
}
