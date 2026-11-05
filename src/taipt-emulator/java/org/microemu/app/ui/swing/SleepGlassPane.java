package org.microemu.app.ui.swing;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.microemu.app.Main;

public class SleepGlassPane extends JPanel {
   public final Main mainFrame;
   public final JLabel lblMessage;
   public final JLabel lblCpuRam;
   public final JLabel lblSubText;
   /** The tabs' play info and the JVM line (SleepInfo), refreshed every second while asleep. */
   public final JLabel lblInfo;

   public void updateCpuRam(String statusText) {
      if (this.lblCpuRam != null && statusText != null) {
         this.lblCpuRam.setText(statusText);
      }
   }

   /** One line per tab, then the JVM line; HTML-escaped (names come from the game). */
   public void updateInfo(String jvm, String[] tabs) {
      StringBuilder sb = new StringBuilder("<html><div style='text-align:center'>");
      for (String t : tabs) {
         sb.append(escape(t)).append("<br>");
      }

      sb.append("<span style='color:#8c96aa'>").append(escape(jvm)).append("</span></div></html>");
      this.lblInfo.setText(sb.toString());
   }

   private static String escape(String s) {
      return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
   }

   public SleepGlassPane(final Main main) {
      this.mainFrame = main;
      this.setOpaque(true);
      this.setBackground(Color.BLACK);
      this.setLayout(new GridBagLayout());
      GridBagConstraints gridbagconstraints = new GridBagConstraints();
      gridbagconstraints.gridx = 0;
      gridbagconstraints.gridy = 0;
      gridbagconstraints.insets = new Insets(8, 8, 8, 8);
      gridbagconstraints.anchor = 10;
      this.lblMessage = new JLabel("Ấn phím bất kì hoặc click chuột để trở lại game", 0);
      this.lblMessage.setFont(new Font("Tahoma", 1, 17));
      this.lblMessage.setForeground(new Color(230, 235, 245));
      this.add(this.lblMessage, gridbagconstraints);
      gridbagconstraints.gridy = 1;
      gridbagconstraints.insets = new Insets(10, 8, 4, 8);
      this.lblCpuRam = new JLabel("CPU: 0.0% | HEAP: 0MB / 0MB", 0);
      this.lblCpuRam.setFont(new Font("Tahoma", 1, 14));
      this.lblCpuRam.setForeground(new Color(0, 220, 130));
      this.add(this.lblCpuRam, gridbagconstraints);
      gridbagconstraints.gridy = 2;
      gridbagconstraints.insets = new Insets(4, 8, 4, 8);
      this.lblInfo = new JLabel("", 0);
      this.lblInfo.setFont(new Font("Tahoma", 0, 13));
      this.lblInfo.setForeground(new Color(200, 210, 225));
      this.add(this.lblInfo, gridbagconstraints);
      gridbagconstraints.gridy = 3;
      gridbagconstraints.insets = new Insets(4, 8, 8, 8);
      this.lblSubText = new JLabel("Chế độ tiết kiệm năng lượng đang hoạt động", 0);
      this.lblSubText.setFont(new Font("Tahoma", 0, 12));
      this.lblSubText.setForeground(new Color(130, 135, 150));
      this.add(this.lblSubText, gridbagconstraints);
      this.setFocusable(true);
      MouseAdapter mouseadapter = new MouseAdapter() {
         @Override
         public void mousePressed(MouseEvent event3) {
            main.wakeUpFromSleep();
         }
      };
      this.addMouseListener(mouseadapter);
      this.addMouseMotionListener(mouseadapter);
      this.addKeyListener(new KeyAdapter() {
         @Override
         public void keyPressed(KeyEvent event2) {
            main.wakeUpFromSleep();
         }
      });
   }

   @Override
   public void paintComponent(Graphics g) {
      g.setColor(Color.BLACK);
      g.fillRect(0, 0, this.getWidth(), this.getHeight());
      super.paintComponent(g);
   }
}
