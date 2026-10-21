package org.microemu.app.ui.swing;

import emu.SwingSelectDevicePanelAddListener;
import emu.SwingSelectDevicePanelRemoveListener;
import emu.SwingSelectDevicePanelSelectionListener;
import emu.SwingSelectDevicePanelSetDefaultListener;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionListener;
import org.microemu.EmulatorContext;
import org.microemu.app.Config;
import org.microemu.app.util.DeviceEntry;

public class SwingSelectDevicePanel extends SwingDialogPanel {
   public static Class class$org$microemu$device$j2se$J2SEDevice;
   public ActionListener btAddListener = new SwingSelectDevicePanelAddListener(this);
   public ActionListener btRemoveListener = new SwingSelectDevicePanelRemoveListener(this);
   public ActionListener btDefaultListener = new SwingSelectDevicePanelSetDefaultListener(this);
   public ListSelectionListener listSelectionListener = new SwingSelectDevicePanelSelectionListener(this);
   public EmulatorContext emulatorContext;
   public DefaultListModel lsDevicesModel;
   public JList lsDevices;
   public JScrollPane spDevices;
   public JButton btAdd;
   public JButton btRemove;
   public JButton btDefault;

   public static JButton getBtRemove(SwingSelectDevicePanel panel) {
      return panel.btRemove;
   }

   public DeviceEntry getSelectedDeviceEntry() {
      return (DeviceEntry)this.lsDevices.getSelectedValue();
   }

   public static DefaultListModel getLsDevicesModel(SwingSelectDevicePanel panel) {
      return panel.lsDevicesModel;
   }

   public SwingSelectDevicePanel(EmulatorContext context) {
      this.emulatorContext = context;
      this.setLayout(new BorderLayout());
      this.setBorder(new TitledBorder(new EtchedBorder(), "Installed devices"));
      this.lsDevicesModel = new DefaultListModel();
      this.lsDevices = new JList(this.lsDevicesModel);
      this.lsDevices.setSelectionMode(0);
      this.lsDevices.addListSelectionListener(this.listSelectionListener);
      this.spDevices = new JScrollPane(this.lsDevices);
      this.add(this.spDevices, "Center");
      JPanel jpanel = new JPanel();
      this.btAdd = new JButton("Add...");
      this.btAdd.addActionListener(this.btAddListener);
      this.btRemove = new JButton("Remove");
      this.btRemove.addActionListener(this.btRemoveListener);
      this.btDefault = new JButton("Set emu.as default");
      this.btDefault.addActionListener(this.btDefaultListener);
      jpanel.add(this.btAdd);
      jpanel.add(this.btRemove);
      jpanel.add(this.btDefault);
      this.add(jpanel, "South");
      Enumeration enumeration = Config.getDeviceEntries().elements();

      while (enumeration.hasMoreElements()) {
         DeviceEntry deviceentry = (DeviceEntry)enumeration.nextElement();
         this.lsDevicesModel.addElement(deviceentry);
         if (deviceentry.isDefaultDevice()) {
            this.lsDevices.setSelectedValue(deviceentry, true);
         }
      }
   }

   public static EmulatorContext getEmulatorContext(SwingSelectDevicePanel panel) {
      return panel.emulatorContext;
   }

   public static JList getLsDevices(SwingSelectDevicePanel panel) {
      return panel.lsDevices;
   }

   public static JButton getBtDefault(SwingSelectDevicePanel panel) {
      return panel.btDefault;
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
