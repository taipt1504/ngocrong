package org.microemu.app.ui.swing;

import emu.SwingDialogWindowButtonListener;
import emu.SwingDialogWindowCloseListener;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

public class SwingDialogWindow {
   public static boolean show(Frame parent, String title, SwingDialogPanel panel, boolean hasCancel) {
      JDialog jdialog;
      (jdialog = new JDialog(parent, title, true)).getContentPane().setLayout(new BorderLayout());
      jdialog.getContentPane().add(panel, "Center");
      JPanel jpanel;
      (jpanel = new JPanel()).add(panel.btOk);
      if (hasCancel) {
         jpanel.add(panel.btCancel);
      }

      JButton jbutton;
      if ((jbutton = panel.getExtraButton()) != null) {
         jpanel.add(jbutton);
      }

      jdialog.getContentPane().add(jpanel, "South");
      jdialog.pack();
      Dimension dimension = jdialog.getSize();
      int i;
      if ((i = parent.getLocation().x + (parent.getWidth() - dimension.width) / 2) < 0) {
         i = 0;
      }

      int j;
      if ((j = parent.getLocation().y + (parent.getHeight() - dimension.height) / 2) < 0) {
         j = 0;
      }

      jdialog.setLocation(i, j);
      SwingDialogWindowButtonListener swingdialogwindowbuttonlistener = new SwingDialogWindowButtonListener(panel, jbutton, jdialog);
      SwingDialogWindowCloseListener swingdialogwindowcloselistener = new SwingDialogWindowCloseListener(panel);
      jdialog.addWindowListener(swingdialogwindowcloselistener);
      panel.btOk.addActionListener(swingdialogwindowbuttonlistener);
      panel.btCancel.addActionListener(swingdialogwindowbuttonlistener);
      if (jbutton != null) {
         jbutton.addActionListener(swingdialogwindowbuttonlistener);
      }

      panel.showNotify();
      jdialog.setVisible(true);
      panel.btOk.removeActionListener(swingdialogwindowbuttonlistener);
      panel.btCancel.removeActionListener(swingdialogwindowbuttonlistener);
      if (jbutton != null) {
         jbutton.removeActionListener(swingdialogwindowbuttonlistener);
      }

      return panel.state;
   }
}
