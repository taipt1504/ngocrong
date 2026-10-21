package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.UUID;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.microemu.app.util.ProxyInfo;

public class ProxyEditDialog extends JDialog {
   public boolean saved = false;
   public ProxyInfo proxyInfo;
   public JTextField nameField;
   public JComboBox typeCombo;
   public JTextField hostField;
   public JTextField portField;
   public JTextField userField;
   public JPasswordField passField;
   public JCheckBox enabledCheck;

   public ProxyInfo getProxyInfo() {
      return this.proxyInfo;
   }

   public boolean isSaved() {
      return this.saved;
   }

   public boolean validateFields() {
      if (this.nameField.getText().trim().isEmpty()) {
         JOptionPane.showMessageDialog(this, "Please enter a Proxy Name.", "Input Error", 2);
         return false;
      }

      if (this.hostField.getText().trim().isEmpty()) {
         JOptionPane.showMessageDialog(this, "Please enter a Host (IP).", "Input Error", 2);
         return false;
      }

      String s = this.portField.getText().trim();
      if (s.isEmpty()) {
         JOptionPane.showMessageDialog(this, "Please enter a Port.", "Input Error", 2);
         return false;
      }

      try {
         Integer.parseInt(s);
         return true;
      } catch (NumberFormatException numberformatexception) {
         JOptionPane.showMessageDialog(this, "Port must be a number.", "Input Error", 2);
         return false;
      }
   }

   public ProxyEditDialog(JDialog ownerDialog, ProxyInfo proxy) {
      super(ownerDialog, proxy == null ? "Add Proxy" : "Edit Proxy", true);
      this.proxyInfo = proxy;

      try {
         this.setResizable(false);
      } catch (Throwable throwable) {
      }

      Container container = this.getContentPane();
      container.setLayout(new BorderLayout());
      this.setSize(300, 320);
      this.setLocationRelativeTo(ownerDialog);
      JPanel jpanel = new JPanel(new GridLayout(7, 2, 5, 5));
      jpanel.add(new JLabel(" Name:"));
      this.nameField = new JTextField(proxy != null ? proxy.getName() : "");
      jpanel.add(this.nameField);
      jpanel.add(new JLabel(" Type:"));
      this.typeCombo = new JComboBox<>(ProxyInfo.Type.values());
      if (proxy != null) {
         this.typeCombo.setSelectedItem(proxy.getType());
      }

      jpanel.add(this.typeCombo);
      jpanel.add(new JLabel(" Host (IP):"));
      this.hostField = new JTextField(proxy != null ? proxy.getHost() : "");
      jpanel.add(this.hostField);
      jpanel.add(new JLabel(" Port:"));
      this.portField = new JTextField(proxy != null ? String.valueOf(proxy.getPort()) : "8080");
      jpanel.add(this.portField);
      jpanel.add(new JLabel(" User:"));
      this.userField = new JTextField(proxy != null ? proxy.getUsername() : "");
      jpanel.add(this.userField);
      jpanel.add(new JLabel(" Pass:"));
      this.passField = new JPasswordField(proxy != null ? proxy.getPassword() : "");
      jpanel.add(this.passField);
      jpanel.add(new JLabel(" Enabled:"));
      this.enabledCheck = new JCheckBox("", proxy == null || proxy.isEnabled());
      jpanel.add(this.enabledCheck);
      container.add(jpanel, "Center");
      JPanel jpanel1 = new JPanel();
      JButton jbutton = new JButton("OK");
      jbutton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event3) {
            if (ProxyEditDialog.this.validateFields()) {
               if (ProxyEditDialog.this.proxyInfo == null) {
                  ProxyEditDialog.this.proxyInfo = new ProxyInfo();
                  ProxyEditDialog.this.proxyInfo.setId(UUID.randomUUID().toString());
               }

               ProxyEditDialog.this.proxyInfo.setName(ProxyEditDialog.this.nameField.getText().trim());
               ProxyEditDialog.this.proxyInfo.setType((ProxyInfo.Type)ProxyEditDialog.this.typeCombo.getSelectedItem());
               ProxyEditDialog.this.proxyInfo.setHost(ProxyEditDialog.this.hostField.getText().trim());
               ProxyEditDialog.this.proxyInfo.setPort(Integer.parseInt(ProxyEditDialog.this.portField.getText().trim()));
               ProxyEditDialog.this.proxyInfo.setUsername(ProxyEditDialog.this.userField.getText().trim());
               ProxyEditDialog.this.proxyInfo.setPassword(new String(ProxyEditDialog.this.passField.getPassword()));
               ProxyEditDialog.this.proxyInfo.setEnabled(ProxyEditDialog.this.enabledCheck.isSelected());
               ProxyEditDialog.this.saved = true;
               ProxyEditDialog.this.dispose();
            }
         }
      });
      JButton jbutton1 = new JButton("Cancel");
      jbutton1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent event2) {
            ProxyEditDialog.this.dispose();
         }
      });
      jpanel1.add(jbutton);
      jpanel1.add(jbutton1);
      container.add(jpanel1, "South");
   }
}
