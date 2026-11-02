package org.microemu.app.ui.swing;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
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
   /** the front image: the last whole frame, what the Swing thread draws (client-ui.md 4.5) */
   public J2SEMutableImage displayImage = null;
   /** the back image the game thread paints into, then swaps with the front under swapLock */
   public J2SEMutableImage backImage;
   public Graphics frontGraphics;
   /** render scale of the front and the back image: real pixels per logical pixel */
   public int frontScale = 1;
   public int backScale = 1;
   /** the game's logical screen, fixed when the first frame is painted (GameCanvas.w/h never change in a session) */
   public int logicalWidth;
   public int logicalHeight;
   /** the image being painted, for getDisplayImage() during the paint (J2SEDisplayGraphics.drawRGB writes to it) */
   public volatile J2SEMutableImage paintTarget;
   /** held only to swap the images and while the Swing thread draws the front, never for a whole game paint */
   public final Object swapLock = new Object();
   /** the largest render scale (client-ui.md 3.1.5) */
   public static final int MAX_SCALE = 3;
   /** "Mịn" (SlotView.setDisplay): bilinear at every scale, not only when shrunk */
   public static volatile boolean smooth;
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
         long perfW0 = EmuPerf.start();
         synchronized (this.swapLock) {
            EmuPerf.end("emu.paint.wait", perfW0);
            J2SEMutableImage front = this.displayImage;
            if (front != null) {
               int k = front.getWidth();
               int l = front.getHeight();
               if (k > 0 && l > 0) {
                  Rectangle rectangle = imageBounds(i, j, k, l);
                  Graphics2D graphics2d = (Graphics2D)g;
                  // whole multiples stay sharp; a slot shown smaller than its image (a small grid tile) is shrunk
                  // with bilinear, which keeps text readable where nearest-neighbor drops pixels
                  graphics2d.setRenderingHint(
                     RenderingHints.KEY_INTERPOLATION,
                     rectangle.width < k || smooth && rectangle.width != k
                        ? RenderingHints.VALUE_INTERPOLATION_BILINEAR : RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
                  );
                  graphics2d.drawImage(front.getImage(), rectangle.x, rectangle.y, rectangle.width, rectangle.height, (ImageObserver)null);
               }
            }
         }
      }

      EmuPerf.end("emu.paint", perfT0);
   }

   /**
    * Render scale for a slot of logical size lw x lh shown in an area aw x ah: the largest whole number that fits,
    * 1 to MAX_SCALE (client-ui.md 3.1.1). The rest of the area is letterbox.
    */
   public static int renderScale(int aw, int ah, int lw, int lh) {
      if (lw <= 0 || lh <= 0) {
         return 1;
      }

      return Math.max(1, Math.min(MAX_SCALE, Math.min(aw / lw, ah / lh)));
   }

   /**
    * Where an image of iw x ih goes in an area aw x ah: a whole multiple, centred, when it fits (letterbox in the
    * area's colour); shrunk to fit, keeping its ratio, when it does not.
    */
   public static Rectangle imageBounds(int aw, int ah, int iw, int ih) {
      if (iw <= 0 || ih <= 0 || aw <= 0 || ah <= 0) {
         return new Rectangle(0, 0, Math.max(1, aw), Math.max(1, ah));
      }

      if (iw <= aw && ih <= ah) {
         int k = Math.min(aw / iw, ah / ih);
         return new Rectangle((aw - iw * k) / 2, (ah - ih * k) / 2, iw * k, ih * k);
      }

      return getDrawBounds(aw, ah, iw, ih);
   }

   /** A point of the area to a logical coordinate: drawn from `from` over `span` real pixels for `logical` units. */
   public static int toLogical(int p, int from, int span, int logical) {
      int v = span > 0 ? (int)Math.floor((double)(p - from) * logical / span) : p - from;
      return Math.max(0, Math.min(logical - 1, v));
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
      J2SEMutableImage target = this.paintTarget;
      return target != null ? target : this.displayImage;
   }

   public void init() {
      synchronized (this) {
         synchronized (this.swapLock) {
            this.displayImage = null;
         }

         this.backImage = null;
         this.logicalWidth = 0;
         this.logicalHeight = 0;
         this.initialPressedSoftButton = null;
      }
   }

   public Point translateToGameCoords(int screenX, int screenY) {
      int i = this.getWidth();
      int j = this.getHeight();
      J2SEMutableImage front;
      int scale;
      synchronized (this.swapLock) {
         front = this.displayImage;
         scale = this.frontScale;
      }

      if (front != null && i > 0 && j > 0 && front.getWidth() > 0 && front.getHeight() > 0) {
         int k = front.getWidth();
         int l = front.getHeight();
         Rectangle rectangle = imageBounds(i, j, k, l);
         return new Point(toLogical(screenX, rectangle.x, rectangle.width, k / scale), toLogical(screenY, rectangle.y, rectangle.height, l / scale));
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
               if (this.logicalWidth <= 0 || this.logicalHeight <= 0) {
                  this.logicalWidth = device1.getDeviceDisplay().getFullWidth();
                  this.logicalHeight = device1.getDeviceDisplay().getFullHeight();
               }

               int lw = this.logicalWidth;
               int lh = this.logicalHeight;
               int s = renderScale(this.getWidth(), this.getHeight(), lw, lh);
               boolean whole = x <= 0 && y <= 0 && x + width >= lw && y + height >= lh;
               if (this.backImage == null || this.backScale != s || this.backImage.getWidth() != lw * s || this.backImage.getHeight() != lh * s) {
                  this.backImage = new J2SEMutableImage(lw * s, lh * s);
                  this.displayGraphics = this.backImage.getImage().getGraphics();
                  this.backScale = s;
               }

               Graphics2D back = (Graphics2D)this.displayGraphics;
               back.setTransform(new AffineTransform());
               back.setClip(null);
               J2SEMutableImage front = this.displayImage;
               if (front != null && this.frontScale == s && front.getWidth() == lw * s && front.getHeight() == lh * s) {
                  // the back image holds the frame before last: start from the last one, so a paint that draws
                  // nothing (a hidden slot between its paints, ManagerHook.shouldPaint) or only a part shows the
                  // last frame, as the single image did. The Swing thread only reads the front, so no lock here.
                  long perfC0 = EmuPerf.start();
                  back.drawImage(front.getImage(), 0, 0, (ImageObserver)null);
                  EmuPerf.end("emu.frame.copy", perfC0);
               } else if (!whole) {
                  x = 0;
                  y = 0;
                  width = lw;
                  height = lh;
               }

               back.scale(s, s);
               back.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
               Device device = DeviceFactory.getDevice();
               this.paintTarget = this.backImage;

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
                  this.paintTarget = null;
                  DeviceFactory.setThreadDevice(device);
               }

               J2SEMutableImage j2semutableimage;
               synchronized (this.swapLock) {
                  j2semutableimage = this.backImage;
                  this.backImage = this.displayImage;
                  this.displayImage = j2semutableimage;
                  Graphics graphics = this.frontGraphics;
                  this.frontGraphics = this.displayGraphics;
                  this.displayGraphics = graphics;
                  int k = this.frontScale;
                  this.frontScale = this.backScale;
                  this.backScale = k;
               }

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
