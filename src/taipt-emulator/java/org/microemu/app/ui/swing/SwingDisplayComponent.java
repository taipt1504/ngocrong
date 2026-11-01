package org.microemu.app.ui.swing;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelListener;
import java.awt.image.ImageObserver;
import java.util.Enumeration;
import javax.swing.JComponent;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.Device;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEMutableImage;

public class SwingDisplayComponent extends JComponent implements DisplayComponent {
   public DisplayAccess slotDisplayAccess;
   public Graphics displayGraphics;
   public SwingDeviceComponent deviceComponent;
   public Device slotDevice;
   public SoftButton initialPressedSoftButton;
   public boolean showMouseCoordinates;
   public MouseWheelListener mouseWheelListener;
   public MouseMotionListener mouseMotionListener;
   public MouseAdapter mouseListener;
   public J2SEMutableImage displayImage = null;
   public DisplayRepaintListener displayRepaintListener;
   public Point pressedPoint;

   public static SwingDeviceComponent getDeviceComponent(SwingDisplayComponent component) {
      return component.deviceComponent;
   }

   @Override
   public void paintComponent(Graphics g) {
      long perfT0 = EmuPerf.start();
      int i = this.getWidth();
      int j = this.getHeight();
      if (i > 0 && j > 0) {
         g.setColor(new Color(18, 20, 26));
         g.fillRect(0, 0, i, j);
         if (this.displayImage != null) {
            long perfW0 = EmuPerf.start();
            synchronized (this.displayImage) {
               EmuPerf.end("emu.paint.wait", perfW0);
               int k = this.displayImage.getWidth();
               int l = this.displayImage.getHeight();
               if (k > 0 && l > 0) {
                  Rectangle rectangle = getDrawBounds(i, j, k, l);
                  Graphics2D graphics2d = (Graphics2D)g;
                  graphics2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                  graphics2d.drawImage(this.displayImage.getImage(), rectangle.x, rectangle.y, rectangle.width, rectangle.height, (ImageObserver)null);
               }
            }
         }
      }

      EmuPerf.end("emu.paint", perfT0);
   }

   public DisplayAccess getSlotDisplayAccess() {
      return this.slotDisplayAccess;
   }

   public static Point getPressedPoint(SwingDisplayComponent component) {
      return component.pressedPoint;
   }

   public static SoftButton setInitialPressedSoftButton(SwingDisplayComponent component, SoftButton softButton) {
      return component.initialPressedSoftButton = softButton;
   }

   public MouseMotionListener getMouseMotionListener() {
      return this.mouseMotionListener;
   }

   @Override
   public Dimension getPreferredSize() {
      Device device;
      return (device = DeviceFactory.getDevice()) == null
         ? new Dimension(0, 0)
         : new Dimension(device.getDeviceDisplay().getFullWidth(), device.getDeviceDisplay().getFullHeight());
   }

   public SwingDisplayComponent() {
      this((SwingDeviceComponent)null);
   }

   public MouseAdapter getMouseListener() {
      return this.mouseListener;
   }

   public MutableImage getScaledDisplayImage(int zoom) {
      return this.displayImage.scale(zoom);
   }

   public void setSlotDevice(Device device) {
      this.slotDevice = device;
   }

   @Override
   public void removeDisplayRepaintListener(DisplayRepaintListener l) {
      if (this.displayRepaintListener == l) {
         this.displayRepaintListener = null;
      }
   }

   public static J2SEButton callGetDevice(SwingDisplayComponent component, ButtonName buttonName) {
      ButtonName buttonname = buttonName;
      Enumeration enumeration = DeviceFactory.getDevice().getButtons().elements();

      while (enumeration.hasMoreElements()) {
         J2SEButton j2sebutton;
         if ((j2sebutton = (J2SEButton)enumeration.nextElement()).getFunctionalName() == buttonname) {
            return j2sebutton;
         }
      }

      return null;
   }

   public static Rectangle getDrawBounds(int areaWidth, int areaHeight, int imageWidth, int imageHeight) {
      if (areaWidth > 0 && areaHeight > 0 && imageWidth > 0 && imageHeight > 0) {
         double d0 = Math.min((double)areaWidth / imageWidth, (double)areaHeight / imageHeight);
         int i = (int)Math.round(imageWidth * d0);
         int j = (int)Math.round(imageHeight * d0);
         if (i <= 0) {
            i = 1;
         }

         if (j <= 0) {
            j = 1;
         }

         int k = (areaWidth - i) / 2;
         int l = (areaHeight - j) / 2;
         return new Rectangle(k, l, i, j);
      } else {
         return new Rectangle(0, 0, Math.max(1, areaWidth), Math.max(1, areaHeight));
      }
   }

   public static Point setPressedPoint(SwingDisplayComponent component, Point point) {
      return component.pressedPoint = point;
   }

   public static Point deviceCoordinate(DeviceDisplay deviceDisplay, Point p) {
      if (deviceDisplay.isFullScreenMode()) {
         return p;
      }

      org.microemu.device.impl.Rectangle rectangle = ((J2SEDeviceDisplay)deviceDisplay).getDisplayPaintable();
      return new Point(p.x - rectangle.x, p.y - rectangle.y);
   }

   public static SoftButton getInitialPressedSoftButton(SwingDisplayComponent component) {
      return component.initialPressedSoftButton;
   }

   public void setSlotDisplayAccess(DisplayAccess access) {
      this.slotDisplayAccess = access;
   }

   @Override
   public MutableImage getDisplayImage() {
      return this.displayImage;
   }

   public void init() {
      synchronized (this) {
         this.displayImage = null;
         this.initialPressedSoftButton = null;
      }
   }

   public Point translateToGameCoords(int screenX, int screenY) {
      int i = this.getWidth();
      int j = this.getHeight();
      int k = this.displayImage != null ? this.displayImage.getWidth() : i;
      int l = this.displayImage != null ? this.displayImage.getHeight() : j;
      if (i > 0 && j > 0 && k > 0 && l > 0) {
         Rectangle rectangle = getDrawBounds(i, j, k, l);
         int i1 = screenX - rectangle.x;
         int j1 = screenY - rectangle.y;
         int k1 = rectangle.width > 0 && k > 0 ? (int)Math.round((double)i1 * k / rectangle.width) : i1;
         int l1 = rectangle.height > 0 && l > 0 ? (int)Math.round((double)j1 * l / rectangle.height) : j1;
         if (k1 < 0) {
            k1 = 0;
         }

         if (k1 >= k) {
            k1 = k - 1;
         }

         if (l1 < 0) {
            l1 = 0;
         }

         if (l1 >= l) {
            l1 = l - 1;
         }

         return new Point(k1, l1);
      } else {
         return new Point(screenX, screenY);
      }
   }

   public MouseWheelListener getMouseWheelListener() {
      return this.mouseWheelListener;
   }

   public SwingDisplayComponent(SwingDeviceComponent parentComponent) {
      this.showMouseCoordinates = false;
      this.pressedPoint = new Point();
      this.mouseListener = new SwingDisplayComponentMouseListener(this);
      this.mouseMotionListener = new SwingDisplayComponentMouseMotionListener(this);
      this.mouseWheelListener = new SlotMouseWheelListener(this);
      this.slotDisplayAccess = null;
      this.slotDevice = null;
      this.deviceComponent = parentComponent;
      this.setFocusable(false);
      this.addMouseListener(this.mouseListener);
      this.addMouseMotionListener(this.mouseMotionListener);
      this.addMouseWheelListener(this.mouseWheelListener);
   }

   @Override
   public void repaintRequest(int x, int y, int width, int height) {
      DisplayAccess displayaccess = this.slotDisplayAccess;
      MIDletAccess midletaccess;
      if (displayaccess == null && (midletaccess = MIDletBridge.getMIDletAccess()) != null) {
         displayaccess = midletaccess.getDisplayAccess();
      }

      if (displayaccess != null && displayaccess.getCurrent() != null) {
         Device device1 = this.slotDevice;
         if (device1 == null) {
            device1 = DeviceFactory.getDevice();
         }

         if (device1 != null) {
            J2SEDeviceDisplay j2sedevicedisplay = (J2SEDeviceDisplay)device1.getDeviceDisplay();
            synchronized (this) {
               if (this.displayImage == null) {
                  this.displayImage = new J2SEMutableImage(device1.getDeviceDisplay().getFullWidth(), device1.getDeviceDisplay().getFullHeight());
                  this.displayGraphics = this.displayImage.getImage().getGraphics();
               }

               synchronized (this.displayImage) {
                  Device device = DeviceFactory.getDevice();

                  try {
                     DeviceFactory.setThreadDevice(device1);
                     j2sedevicedisplay.paintDisplayable(this.displayGraphics, x, y, width, height);
                     boolean flag = false;
                     if (this.slotDisplayAccess != null) {
                        flag = this.slotDisplayAccess.isFullScreenMode();
                     } else {
                        flag = j2sedevicedisplay.isFullScreenMode();
                     }

                     if (!flag) {
                        j2sedevicedisplay.paintControls(this.displayGraphics);
                     }
                  } finally {
                     DeviceFactory.setThreadDevice(device);
                  }
               }

               J2SEMutableImage j2semutableimage = this.displayImage;
               if (this.displayRepaintListener != null) {
                  this.displayRepaintListener.repaintInvoked(j2semutableimage);
               }
            }

            this.repaint();
         }
      }
   }

   @Override
   public void addDisplayRepaintListener(DisplayRepaintListener l) {
      this.displayRepaintListener = l;
   }

   public Device getSlotDevice() {
      return this.slotDevice;
   }

   public void switchShowMouseCoordinates() {
      this.showMouseCoordinates = !this.showMouseCoordinates;
      this.repaint();
   }

   public static boolean getShowMouseCoordinates(SwingDisplayComponent component) {
      return component.showMouseCoordinates;
   }
}
