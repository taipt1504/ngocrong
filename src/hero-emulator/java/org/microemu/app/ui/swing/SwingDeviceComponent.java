package org.microemu.app.ui.swing;

import emu.SwingDeviceComponentMouseListener;
import emu.SwingDeviceComponentMouseMotionListener;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.ImageObserver;
import java.io.IOException;
import javax.swing.JPanel;
import javax.swing.UIManager;
import org.microemu.DisplayComponent;
import org.microemu.MIDletBridge;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Polygon;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.Shape;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEImmutableImage;
import org.microemu.device.j2se.J2SEInputMethod;
import org.microemu.device.j2se.J2SEMutableImage;
import org.microemu.log.Logger;

public class SwingDeviceComponent extends JPanel implements KeyListener {
   public SwingDisplayComponent dc = new SwingDisplayComponent(this);
   public boolean mouseButtonDown = false;
   public boolean showMouseCoordinates = false;
   public MouseAdapter mouseListener = new SwingDeviceComponentMouseListener(this);
   public MouseMotionListener mouseMotionListener = new SwingDeviceComponentMouseMotionListener(this);
   public J2SEButton overButton;
   public int pressedY;
   public Graphics offg;
   public J2SEButton prevOverButton;
   public int pressedX;
   public J2SEButton pressedButton;
   public Image offi;

   public MouseMotionListener getDefaultMouseMotionListener() {
      return this.mouseMotionListener;
   }

   public static int setPressedY(SwingDeviceComponent component, int value) {
      return component.pressedY = value;
   }

   public void repaint(Rectangle r) {
      this.repaint(r.x, r.y, r.width, r.height);
   }

   public void init() {
      this.dc.init();
      this.remove(this.dc);
      Rectangle rectangle = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getDisplayRectangle();
      this.add(this.dc, new XYConstraints(rectangle.x, rectangle.y, -1, -1));
      this.revalidate();
   }

   public static int getPressedY(SwingDeviceComponent component) {
      return component.pressedY;
   }

   @Override
   public void paintComponent(Graphics g) {
      if (this.offg == null
         || this.offi.getWidth((ImageObserver)null) != this.getSize().width
         || this.offi.getHeight((ImageObserver)null) != this.getSize().height) {
         this.offi = new J2SEMutableImage(this.getSize().width, this.getSize().height).getImage();
         this.offg = this.offi.getGraphics();
      }

      Dimension dimension = this.getSize();
      this.offg.setColor(UIManager.getColor("text"));

      try {
         this.offg.fillRect(0, 0, dimension.width, dimension.height);
      } catch (NullPointerException nullpointerexception) {
      }

      Device device;
      if ((device = DeviceFactory.getDevice()) == null) {
         g.drawRect(0, 0, this.getWidth() - 1, this.getHeight() - 1);
      } else if (!((DeviceDisplayImpl)device.getDeviceDisplay()).isResizable()) {
         this.offg.drawImage(((J2SEImmutableImage)device.getNormalImage()).getImage(), 0, 0, this);
         if (this.prevOverButton != null) {
            Shape shape;
            if ((shape = this.prevOverButton.getShape()) != null) {
               drawImageInShape(this.offg, ((J2SEImmutableImage)device.getNormalImage()).getImage(), shape);
            }

            this.prevOverButton = null;
         }

         Shape shape1;
         if (this.overButton != null && (shape1 = this.overButton.getShape()) != null) {
            drawImageInShape(this.offg, ((J2SEImmutableImage)device.getOverImage()).getImage(), shape1);
         }

         if (this.pressedButton != null && (shape1 = this.pressedButton.getShape()) != null) {
            drawImageInShape(this.offg, ((J2SEImmutableImage)device.getPressedImage()).getImage(), shape1);
         }

         g.drawImage(this.offi, 0, 0, (ImageObserver)null);
      }
   }

   public static boolean setMouseButtonDown(SwingDeviceComponent component, boolean value) {
      return component.mouseButtonDown = value;
   }

   public static boolean getShowMouseCoordinates(SwingDeviceComponent component) {
      return false;
   }

   public DisplayComponent getDisplayComponent() {
      return this.dc;
   }

   @Override
   public void keyPressed(KeyEvent ev) {
      if (MIDletBridge.getCurrentMIDlet() != null) {
         J2SEInputMethod j2seinputmethod = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod();
         if (ev.getKeyCode() != 86 || (ev.getModifiers() & 2) == 0) {
            switch (ev.getKeyCode()) {
               case 0:
                  if (ev.getKeyChar() == 0) {
                     return;
                  }
               default:
                  char c0 = 0;
                  if (ev.getKeyChar() >= ' ' && ev.getKeyChar() != '\uffff') {
                     c0 = ev.getKeyChar();
                  }

                  J2SEButton j2sebutton;
                  try {
                     if ((j2sebutton = j2seinputmethod.getButton(ev)) != null) {
                        this.pressedButton = j2sebutton;
                        if (ev.getKeyCode() >= 96 && ev.getKeyCode() <= 105) {
                           c0 = 0;
                        }

                        if (ev.getKeyCode() >= 112 && ev.getKeyCode() <= 123) {
                           c0 = 0;
                        }

                        Shape shape;
                        if ((shape = j2sebutton.getShape()) != null) {
                           this.repaint(shape.getBounds());
                        }
                     }
                  } catch (Throwable throwable1) {
                     throw new RuntimeException(throwable1);
                  }

                  try {
                     j2seinputmethod.buttonPressed(j2sebutton, c0);
                     return;
                  } catch (Throwable throwable) {
                     throw new RuntimeException(throwable);
                  }
               case 16:
               case 17:
               case 18:
            }
         } else {
            Transferable transferable;
            if ((transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null)) != null) {
               try {
                  Object object;
                  if ((object = transferable.getTransferData(DataFlavor.stringFlavor)) instanceof String) {
                     j2seinputmethod.clipboardPaste((String)object);
                  }

                  return;
               } catch (UnsupportedFlavorException unsupportedflavorexception) {
                  Logger.error(unsupportedflavorexception);
                  return;
               } catch (IOException ioexception) {
                  Logger.error(ioexception);
               }
            }
         }
      }
   }

   public static int getPressedX(SwingDeviceComponent component) {
      return component.pressedX;
   }

   public static boolean getMouseButtonDown(SwingDeviceComponent component) {
      return component.mouseButtonDown;
   }

   public SwingDeviceComponent() {
      this.setLayout(new XYLayout());
      this.addMouseListener(this.mouseListener);
      this.addMouseMotionListener(this.mouseMotionListener);
   }

   @Override
   public Dimension getPreferredSize() {
      Device device;
      if ((device = DeviceFactory.getDevice()) == null) {
         return new Dimension(0, 0);
      }

      DeviceDisplayImpl devicedisplayimpl;
      if ((devicedisplayimpl = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay()).isResizable()) {
         return new Dimension(devicedisplayimpl.getFullWidth(), devicedisplayimpl.getFullHeight());
      }

      javax.microedition.lcdui.Image image = device.getNormalImage();
      return new Dimension(image.getWidth(), image.getHeight());
   }

   public static void callA(SwingDeviceComponent component, Rectangle area) {
      component.repaint(area);
   }

   public MouseListener getDefaultMouseListener() {
      return this.mouseListener;
   }

   public static void drawImageInShape(Graphics g, Image image, Shape shape) {
      java.awt.Shape shape1 = g.getClip();
      if (shape instanceof Polygon) {
         java.awt.Polygon polygon = new java.awt.Polygon(((Polygon)shape).xpoints, ((Polygon)shape).ypoints, ((Polygon)shape).npoints);
         g.setClip(polygon);
      }

      Rectangle rectangle = shape.getBounds();
      g.drawImage(
         image,
         rectangle.x,
         rectangle.y,
         rectangle.x + rectangle.width,
         rectangle.y + rectangle.height,
         rectangle.x,
         rectangle.y,
         rectangle.x + rectangle.width,
         rectangle.y + rectangle.height,
         (ImageObserver)null
      );
      g.setClip(shape1);
   }

   @Override
   public void keyReleased(KeyEvent ev) {
      if (MIDletBridge.getCurrentMIDlet() != null) {
         switch (ev.getKeyCode()) {
            case 0:
               if (ev.getKeyChar() == 0) {
                  return;
               }
            default:
               J2SEInputMethod j2seinputmethod = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod();
               char c0 = 0;
               if (ev.getKeyChar() >= ' ' && ev.getKeyChar() != '\uffff') {
                  c0 = ev.getKeyChar();
               }

               if (ev.getKeyCode() >= 96 && ev.getKeyCode() <= 105) {
                  c0 = 0;
               }

               if (ev.getKeyCode() >= 112 && ev.getKeyCode() <= 123) {
                  c0 = 0;
               }

               try {
                  j2seinputmethod.buttonReleased(j2seinputmethod.getButton(ev), c0);
               } catch (Throwable throwable) {
                  throw new RuntimeException(throwable);
               }

               this.prevOverButton = this.pressedButton;
               this.pressedButton = null;
               Shape shape;
               if (this.prevOverButton != null && (shape = this.prevOverButton.getShape()) != null) {
                  this.repaint(shape.getBounds());
               }

               return;
            case 16:
            case 17:
            case 18:
         }
      }
   }

   public void switchShowMouseCoordinates() {
      if (this.dc != null) {
         this.dc.switchShowMouseCoordinates();
      }
   }

   public static int setPressedX(SwingDeviceComponent component, int value) {
      return component.pressedX = value;
   }

   @Override
   public void keyTyped(KeyEvent ev) {
      if (MIDletBridge.getCurrentMIDlet() != null) {
         try {
            J2SEInputMethod j2seinputmethod;
            J2SEButton j2sebutton;
            if ((j2sebutton = (j2seinputmethod = (J2SEInputMethod)DeviceFactory.getDevice().getInputMethod()).getButton(ev)) != null) {
               j2seinputmethod.buttonTyped(j2sebutton);
            }
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }
      }
   }
}
