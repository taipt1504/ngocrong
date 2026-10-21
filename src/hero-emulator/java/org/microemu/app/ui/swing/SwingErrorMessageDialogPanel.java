package org.microemu.app.ui.swing;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.io.PrintWriter;
import java.io.StringWriter;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import org.microemu.app.ui.MessageListener;

public class SwingErrorMessageDialogPanel extends SwingDialogPanel implements MessageListener {
   public Frame parent;
   public JLabel iconLabel;
   public JLabel textLabel;
   public JTextArea stackTraceArea;
   public JScrollPane stackTracePane;

   public SwingErrorMessageDialogPanel(Frame parentFrame) {
      this.parent = parentFrame;
      this.setLayout(new GridBagLayout());
      GridBagConstraints gridbagconstraints;
      (gridbagconstraints = new GridBagConstraints()).ipadx = 10;
      gridbagconstraints.ipady = 10;
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 0;
      this.iconLabel = new JLabel();
      this.add(this.iconLabel, gridbagconstraints);
      gridbagconstraints.gridx = 1;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.weightx = 1.0;
      this.textLabel = new JLabel();
      this.add(this.textLabel, gridbagconstraints);
      this.stackTraceArea = new JTextArea();
      this.stackTraceArea.setEditable(false);
      this.stackTracePane = new JScrollPane(this.stackTraceArea);
      this.stackTracePane.setPreferredSize(new Dimension(250, 250));
   }

   @Override
   public void showMessage(int level, String title, String text, Throwable throwable) {
      switch (level) {
         case 0:
            this.iconLabel.setIcon(UIManager.getIcon("OptionPane.errorIcon"));
            break;
         case 2:
            this.iconLabel.setIcon(UIManager.getIcon("OptionPane.warningIcon"));
            break;
         default:
            this.iconLabel.setIcon(UIManager.getIcon("OptionPane.informationIcon"));
      }

      this.textLabel.setText(text);
      if (throwable != null) {
         StringWriter stringwriter = new StringWriter();
         throwable.printStackTrace(new PrintWriter(stringwriter));
         this.stackTraceArea.setText(stringwriter.toString());
         this.stackTraceArea.setCaretPosition(0);
         GridBagConstraints gridbagconstraints;
         (gridbagconstraints = new GridBagConstraints()).fill = 1;
         gridbagconstraints.gridx = 0;
         gridbagconstraints.gridy = 1;
         gridbagconstraints.gridwidth = 2;
         gridbagconstraints.weightx = 1.0;
         gridbagconstraints.weighty = 1.0;
         this.add(this.stackTracePane, gridbagconstraints);
      }

      SwingDialogWindow.show(this.parent, title, this, false);
      if (throwable != null) {
         this.remove(this.stackTracePane);
      }
   }
}
