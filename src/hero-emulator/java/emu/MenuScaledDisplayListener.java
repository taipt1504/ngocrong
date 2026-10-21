package emu;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.j2se.J2SEMutableImage;

public final class MenuScaledDisplayListener implements ActionListener {
   public final Main main;
   public DisplayRepaintListener repaintListener;

   public static MouseWheelEvent scaleMouseWheelEvent(MenuScaledDisplayListener listener, MouseWheelEvent event, int scale) {
      return new MouseWheelEvent(
         event.getComponent(),
         event.getID(),
         event.getWhen(),
         event.getModifiers(),
         event.getX() / scale,
         event.getY() / scale,
         event.getClickCount(),
         event.isPopupTrigger(),
         event.getScrollType(),
         event.getScrollAmount(),
         event.getWheelRotation()
      );
   }

   public MenuScaledDisplayListener(Main mainFrame) {
      this.main = mainFrame;
   }

   @Override
   public final void actionPerformed(ActionEvent e) {
      JCheckBoxMenuItem jcheckboxmenuitem;
      if ((jcheckboxmenuitem = (JCheckBoxMenuItem)e.getSource()).isSelected()) {
         for (int i = 0; i < Main.getZoomLevels(this.main).length; i++) {
            if (Main.getZoomLevels(this.main)[i] != e.getSource()) {
               Main.getZoomLevels(this.main)[i].setSelected(false);
            }
         }

         int j = Integer.parseInt(e.getActionCommand());
         if (Main.getScaledDisplayFrame(this.main) != null) {
            this.main.getActiveDisplayComponent().removeDisplayRepaintListener(this.repaintListener);
            Main.getScaledDisplayFrame(this.main).dispose();
         }

         String s = "";
         if (this.main.multiScreenPanel != null && this.main.multiScreenPanel.getActiveSlot() != null) {
            s = " - Tab " + this.main.multiScreenPanel.getActiveSlot().getSlotId();
         }

         Main.setScaledDisplayFrame(this.main, new JFrame(this.main.getTitle() + s));
         Main.getScaledDisplayFrame(this.main).setContentPane(new JLabel(new ImageIcon()));
         this.repaintListener = new MainScaledDisplayRepaintListener(this, j);
         Main.getScaledDisplayFrame(this.main).addWindowListener(new MainScaledDisplayCloseListener(this, jcheckboxmenuitem));
         Main.getScaledDisplayFrame(this.main).getContentPane().addMouseListener(new ScaledDisplayMouseListener(this, j));
         Main.getScaledDisplayFrame(this.main).getContentPane().addMouseMotionListener(new ScaledDisplayMouseMotionListener(this, j));
         Main.getScaledDisplayFrame(this.main).getContentPane().addMouseWheelListener(new ScaledDisplayMouseWheelListener(this, j));
         Main.getScaledDisplayFrame(this.main).addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
               if (MenuScaledDisplayListener.this.main.multiScreenPanel != null) {
                  MenuScaledDisplayListener.this.main.multiScreenPanel.keyReleased(e);
               }
            }

            @Override
            public void keyPressed(KeyEvent e) {
               if (MenuScaledDisplayListener.this.main.multiScreenPanel != null) {
                  MenuScaledDisplayListener.this.main.multiScreenPanel.keyPressed(e);
               }
            }

            @Override
            public void keyTyped(KeyEvent e) {
               if (MenuScaledDisplayListener.this.main.multiScreenPanel != null) {
                  MenuScaledDisplayListener.this.main.multiScreenPanel.keyTyped(e);
               }
            }
         });
         this.updateScaledImage(j, Main.getScaledDisplayFrame(this.main));
         this.main.getActiveDisplayComponent().addDisplayRepaintListener(this.repaintListener);
         Main.getScaledDisplayFrame(this.main).setIconImage(this.main.getIconImage());
         Main.getScaledDisplayFrame(this.main).setResizable(false);
         Point point = this.main.getLocation();
         Dimension dimension = this.main.getSize();
         Rectangle rectangle = Config.getWindow("scaledDisplay", new Rectangle(point.x + dimension.width, point.y, 0, 0));
         Main.getScaledDisplayFrame(this.main).setLocation(rectangle.x, rectangle.y);
         Config.setWindow(
            "scaledDisplay", new Rectangle(Main.getScaledDisplayFrame(this.main).getX(), Main.getScaledDisplayFrame(this.main).getY(), 0, 0), false
         );
         Main.getScaledDisplayFrame(this.main).pack();
         Main.getScaledDisplayFrame(this.main).setVisible(true);
      } else {
         this.main.getActiveDisplayComponent().removeDisplayRepaintListener(this.repaintListener);
         Main.getScaledDisplayFrame(this.main).dispose();
      }
   }

   public void updateScaledImage(int scale, JFrame frame) {
      J2SEMutableImage j2semutableimage = (J2SEMutableImage)this.main.getActiveDisplayComponent().getScaledDisplayImage(scale);
      ((ImageIcon)((JLabel)frame.getContentPane()).getIcon()).setImage(j2semutableimage.getImage());
      ((JLabel)frame.getContentPane()).repaint();
   }

   public static MouseEvent scaleMouseEvent(MenuScaledDisplayListener listener, MouseEvent event, int scale) {
      return new MouseEvent(
         event.getComponent(),
         event.getID(),
         event.getWhen(),
         event.getModifiers(),
         event.getX() / scale,
         event.getY() / scale,
         event.getClickCount(),
         event.isPopupTrigger(),
         event.getButton()
      );
   }

   public static void accessUpdateScaledImage(MenuScaledDisplayListener listener, int scale, JFrame frame) {
      listener.updateScaledImage(scale, frame);
   }
}
