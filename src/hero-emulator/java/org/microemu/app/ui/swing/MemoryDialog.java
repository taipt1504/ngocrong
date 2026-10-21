package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.util.MemoryManager;

public class MemoryDialog extends JDialog implements MemoryManager.MemoryListener {
   public SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
   public Main main;
   public JLabel lblCurrentCpu;
   public JCheckBox chkAutoClean;
   public JTextField txtThreshold;
   public JLabel lblLastClean;
   public JLabel lblCurrentRam;
   public JTextField txtInterval;

   public void loadValues() {
      MemoryManager memorymanager = MemoryManager.getInstance();
      this.chkAutoClean.setSelected(memorymanager.isAutoClean());
      this.txtThreshold.setText(String.valueOf(memorymanager.getThresholdMB()));
      this.txtInterval.setText(String.valueOf(memorymanager.getIntervalMs()));
      this.updateMemoryDisplay();
   }

   public void saveValues() {
      int i;
      try {
         i = Integer.parseInt(this.txtThreshold.getText().trim());
         if (i < 0) {
            throw new NumberFormatException();
         }
      } catch (NumberFormatException numberformatexception) {
         JOptionPane.showMessageDialog(this, "Ngưỡng HEAP (MB) phải là số nguyên không âm (nhập 0 để tắt)!", "Lỗi nhập liệu", 0);
         this.txtThreshold.requestFocus();
         return;
      }

      long j;
      try {
         j = Long.parseLong(this.txtInterval.getText().trim());
         if (j < 0L) {
            throw new NumberFormatException();
         }
      } catch (NumberFormatException numberformatexception1) {
         JOptionPane.showMessageDialog(this, "Khoảng thời gian (ms) phải là số nguyên không âm (nhập 0 để tắt)!", "Lỗi nhập liệu", 0);
         this.txtInterval.requestFocus();
         return;
      }

      MemoryManager memorymanager = MemoryManager.getInstance();
      memorymanager.setAutoClean(this.chkAutoClean.isSelected());
      memorymanager.setThresholdMB(i);
      memorymanager.setIntervalMs(j);
      Config.saveMemoryConfig();
      memorymanager.removeListener(this);
      this.setVisible(false);
   }

   public void updateMemoryDisplay() {
      Runtime runtime = Runtime.getRuntime();
      double d0 = MemoryManager.getInstance().getProcessCpu();
      long i = (runtime.totalMemory() - runtime.freeMemory()) / 1048576L;
      long j = runtime.totalMemory() / 1048576L;
      long k = runtime.maxMemory() / 1048576L;
      this.onMemoryUpdate(d0, i, j, k);
   }

   @Override
   public void setVisible(boolean visible) {
      if (visible) {
         this.loadValues();
         MemoryManager.getInstance().addListener(this);
      } else {
         MemoryManager.getInstance().removeListener(this);
      }

      super.setVisible(visible);
   }

   public void initComponents() {
      JPanel jpanel = new JPanel(new BorderLayout(10, 10));
      jpanel.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
      JPanel jpanel1 = new JPanel(new GridBagLayout());
      jpanel1.setBorder(BorderFactory.createTitledBorder("Cài đặt dọn dẹp tự động"));
      GridBagConstraints gridbagconstraints = new GridBagConstraints();
      gridbagconstraints.insets = new Insets(6, 8, 6, 8);
      gridbagconstraints.fill = 2;
      this.chkAutoClean = new JCheckBox("Bật tự động dọn dẹp bộ nhớ");
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.gridwidth = 2;
      gridbagconstraints.anchor = 17;
      jpanel1.add(this.chkAutoClean, gridbagconstraints);
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 1;
      gridbagconstraints.gridwidth = 1;
      gridbagconstraints.weightx = 0.0;
      jpanel1.add(new JLabel("Ngưỡng bộ nhớ HEAP (MB, 0 = tắt):"), gridbagconstraints);
      this.txtThreshold = new JTextField(10);
      gridbagconstraints.gridx = 1;
      gridbagconstraints.gridy = 1;
      gridbagconstraints.weightx = 1.0;
      jpanel1.add(this.txtThreshold, gridbagconstraints);
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 2;
      gridbagconstraints.weightx = 0.0;
      jpanel1.add(new JLabel("Khoảng thời gian (ms, 0 = tắt):"), gridbagconstraints);
      this.txtInterval = new JTextField(10);
      gridbagconstraints.gridx = 1;
      gridbagconstraints.gridy = 2;
      gridbagconstraints.weightx = 1.0;
      jpanel1.add(this.txtInterval, gridbagconstraints);
      JPanel jpanel2 = new JPanel(new GridBagLayout());
      jpanel2.setBorder(BorderFactory.createTitledBorder("Thông tin tài nguyên hệ thống"));
      GridBagConstraints gridbagconstraints1 = new GridBagConstraints();
      gridbagconstraints1.insets = new Insets(5, 8, 5, 8);
      gridbagconstraints1.anchor = 17;
      gridbagconstraints1.fill = 2;
      gridbagconstraints1.weightx = 1.0;
      this.lblCurrentCpu = new JLabel("CPU đang dùng: 0.0%");
      gridbagconstraints1.gridx = 0;
      gridbagconstraints1.gridy = 0;
      jpanel2.add(this.lblCurrentCpu, gridbagconstraints1);
      this.lblCurrentRam = new JLabel("HEAP đang dùng: Đang tải...");
      gridbagconstraints1.gridx = 0;
      gridbagconstraints1.gridy = 1;
      jpanel2.add(this.lblCurrentRam, gridbagconstraints1);
      this.lblLastClean = new JLabel("Lần dọn gần nhất: Chưa thực hiện");
      gridbagconstraints1.gridx = 0;
      gridbagconstraints1.gridy = 2;
      jpanel2.add(this.lblLastClean, gridbagconstraints1);
      JPanel jpanel3 = new JPanel(new BorderLayout(0, 8));
      jpanel3.add(jpanel1, "North");
      jpanel3.add(jpanel2, "Center");
      jpanel.add(jpanel3, "Center");
      JPanel jpanel4 = new JPanel(new FlowLayout(2, 8, 4));
      JButton jbutton = new JButton("Dọn dẹp ngay");
      jbutton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event4) {
            long i = MemoryManager.getInstance().cleanMemory();
            MemoryDialog.this.lblLastClean.setText("Lần dọn gần nhất: " + MemoryDialog.this.dateFormat.format(new Date()) + " (Đã giải phóng ~" + i + " MB)");
            JOptionPane.showMessageDialog(MemoryDialog.this, "Đã hoàn thành dọn dẹp bộ nhớ và xóa log!\nGiải phóng: ~" + i + " MB HEAP.", "Thông báo", 1);
         }
      });
      jpanel4.add(jbutton);
      JButton jbutton1 = new JButton("Lưu & Áp dụng");
      jbutton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event3) {
            MemoryDialog.this.saveValues();
         }
      });
      jpanel4.add(jbutton1);
      JButton jbutton2 = new JButton("Đóng");
      jbutton2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event2) {
            MemoryManager.getInstance().removeListener(MemoryDialog.this);
            MemoryDialog.this.setVisible(false);
         }
      });
      jpanel4.add(jbutton2);
      jpanel.add(jpanel4, "South");
      this.setContentPane(jpanel);
   }

   @Override
   public void onMemoryUpdate(double cpuPercent, long usedMB, long allocatedMB, long maxMB) {
      this.lblCurrentCpu.setText("CPU đang dùng: " + String.format(Locale.US, "%.1f%%", cpuPercent));
      this.lblCurrentRam.setText("HEAP đang dùng: " + usedMB + " MB / Cấp phát: " + allocatedMB + " MB (Tối đa: " + maxMB + " MB)");
      long i = MemoryManager.getInstance().getLastCleanTime();
      if (i > 0L) {
         this.lblLastClean.setText("Lần dọn gần nhất: " + this.dateFormat.format(new Date(i)));
      }
   }

   public MemoryDialog(Main owner) {
      super(owner, "Quản lý bộ nhớ", false);
      this.main = owner;
      this.initComponents();
      this.loadValues();
      MemoryManager.getInstance().addListener(this);
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent event) {
            MemoryManager.getInstance().removeListener(MemoryDialog.this);
         }
      });
      this.pack();
      this.setResizable(false);
      this.setLocationRelativeTo(owner);
   }
}
