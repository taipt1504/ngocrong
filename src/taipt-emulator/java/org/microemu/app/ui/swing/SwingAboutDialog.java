package org.microemu.app.ui.swing;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import org.microemu.app.Main;

public class SwingAboutDialog extends SwingDialogPanel {
   public JLabel iconLabel;
   public JLabel textLabel;

   public SwingAboutDialog() throws Throwable {
      this.setLayout(new GridBagLayout());
      GridBagConstraints gridbagconstraints;
      (gridbagconstraints = new GridBagConstraints()).ipadx = 10;
      gridbagconstraints.ipady = 10;
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 0;
      this.iconLabel = new JLabel();
      this.add(this.iconLabel, gridbagconstraints);
      this.iconLabel.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().getImage(Main.class.getResource("/org/microemu/icon.png"))));
      gridbagconstraints.gridx = 1;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.weightx = 1.0;
      gridbagconstraints.gridwidth = 0;
      this.textLabel = new JLabel(Main.TITLE);
      this.textLabel.setFont(new Font("Default", 1, 18));
      this.add(this.textLabel, gridbagconstraints);
      gridbagconstraints.gridy = 1;
      gridbagconstraints.weightx = 0.0;
      gridbagconstraints.gridwidth = 0;
      gridbagconstraints.anchor = 17;
      this.add(new JLabel("Version: 1.0.0"), gridbagconstraints);
      gridbagconstraints.gridy = 2;
      gridbagconstraints.weightx = 0.0;
      gridbagconstraints.gridwidth = 0;
      gridbagconstraints.anchor = 17;
      this.add(new JLabel(Main.ABOUT), gridbagconstraints);
      gridbagconstraints.gridy = 3;
      gridbagconstraints.weightx = 0.0;
      gridbagconstraints.gridwidth = 0;
      this.add(new JLabel("Copyright (C) 2026 TaiPT.DEV"), gridbagconstraints);
   }
}
