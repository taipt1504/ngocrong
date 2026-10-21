package org.microemu.app.ui.swing;

import emu.LogTableCellRenderer;
import emu.RecordStoreManagerDialogChangeStoreListener;
import emu.RecordStoreManagerDialogRecordListener;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.microemu.app.Common;

public class RecordStoreManagerDialog extends JFrame {
   public static Class class$java$lang$Object;
   public SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss.S");
   public JLabel recordStoreTypeLabel = new JLabel();
   public JLabel suiteNameLabel = new JLabel();
   public RecordStoreChangePanel recordStoreChangePanel = null;
   public DefaultTableModel modelTable = new DefaultTableModel();
   public JTable logTable = new JTable(this.modelTable);
   public JScrollPane logScrollPane = new JScrollPane(this.logTable);
   public ActionListener recordStoreTypeChangeListener = new RecordStoreManagerDialogChangeStoreListener(this);
   public Common common;

   public static DefaultTableModel getModelTable(RecordStoreManagerDialog dialog) {
      return dialog.modelTable;
   }

   public static JTable getLogTable(RecordStoreManagerDialog dialog) {
      return dialog.logTable;
   }

   public static RecordStoreChangePanel setRecordStoreChangePanel(RecordStoreManagerDialog dialog, RecordStoreChangePanel changePanel) {
      return dialog.recordStoreChangePanel = changePanel;
   }

   public static SimpleDateFormat getDateFormat(RecordStoreManagerDialog dialog) {
      return dialog.dateFormat;
   }

   public RecordStoreManagerDialog(Frame owner, Common appCommon) throws Throwable {
      super("Record Store Manager");
      this.common = appCommon;
      this.setIconImage(owner.getIconImage());
      this.setFocusableWindowState(false);
      this.setLayout(new BorderLayout());
      this.refresh();
      JButton jbutton;
      (jbutton = new JButton("Change...")).addActionListener(this.recordStoreTypeChangeListener);
      JPanel jpanel;
      (jpanel = new JPanel()).setLayout(new GridBagLayout());
      GridBagConstraints gridbagconstraints;
      (gridbagconstraints = new GridBagConstraints()).insets = new Insets(3, 3, 3, 3);
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.gridwidth = 1;
      gridbagconstraints.gridheight = 1;
      gridbagconstraints.fill = 0;
      gridbagconstraints.weightx = 0.0;
      gridbagconstraints.weighty = 0.0;
      jpanel.add(new JLabel("Record store type:"), gridbagconstraints);
      gridbagconstraints.gridx = 1;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.gridwidth = 1;
      gridbagconstraints.gridheight = 1;
      gridbagconstraints.fill = 2;
      gridbagconstraints.weightx = 1.0;
      gridbagconstraints.weighty = 0.0;
      jpanel.add(this.recordStoreTypeLabel, gridbagconstraints);
      gridbagconstraints.gridx = 2;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.gridwidth = 1;
      gridbagconstraints.gridheight = 1;
      gridbagconstraints.fill = 0;
      gridbagconstraints.weightx = 0.0;
      gridbagconstraints.weighty = 0.0;
      jpanel.add(jbutton, gridbagconstraints);
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 1;
      gridbagconstraints.gridwidth = 1;
      gridbagconstraints.gridheight = 1;
      gridbagconstraints.fill = 0;
      gridbagconstraints.weightx = 0.0;
      gridbagconstraints.weighty = 0.0;
      jpanel.add(new JLabel("Suite name:"), gridbagconstraints);
      gridbagconstraints.gridx = 1;
      gridbagconstraints.gridy = 1;
      gridbagconstraints.gridwidth = 1;
      gridbagconstraints.gridheight = 1;
      gridbagconstraints.fill = 2;
      gridbagconstraints.weightx = 1.0;
      gridbagconstraints.weighty = 0.0;
      jpanel.add(this.suiteNameLabel, gridbagconstraints);
      this.modelTable.addColumn("Timestamp");
      this.modelTable.addColumn("Action type");
      this.modelTable.addColumn("Record store name");
      this.modelTable.addColumn("Details");
      this.logTable
         .setDefaultRenderer(
            class$java$lang$Object == null ? (class$java$lang$Object = class$("java.lang.Object")) : class$java$lang$Object, new LogTableCellRenderer(this)
         );
      this.logTable.setShowGrid(false);
      this.logScrollPane.setAutoscrolls(true);
      JTabbedPane jtabbedpane;
      (jtabbedpane = new JTabbedPane()).addTab("Log view", this.logScrollPane);
      this.getContentPane().add(jpanel, "North");
      this.getContentPane().add(jtabbedpane, "Center");
   }

   public static RecordStoreChangePanel getRecordStoreChangePanel(RecordStoreManagerDialog dialog) {
      return dialog.recordStoreChangePanel;
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static Common getCommon(RecordStoreManagerDialog dialog) {
      return dialog.common;
   }

   public void refresh() {
      this.recordStoreTypeLabel.setText(this.common.getRecordStoreManager().getName());
      this.suiteNameLabel.setText(this.common.getLauncher().getSuiteName());
      this.common.getRecordStoreManager().setRecordListener(new RecordStoreManagerDialogRecordListener(this));
   }
}
