package org.microemu.app.ui.swing;

import static org.junit.Assert.assertEquals;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;

import org.junit.Test;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;
import org.microemu.device.ui.DisplayableUI;

/**
 * The back image (docs/design/client-ui.md 4.5): the front always shows the last frame the game painted, also when a
 * paint draws nothing (a hidden slot between its paints, ManagerHook.shouldPaint) or only a part.
 */
public class BackBufferTest {
   /** A slot screen that fills everything with color, or draws nothing when color is -1. */
   static final class Screen implements DisplayAccess {
      int color = -1;
      final Displayable current = new Displayable(null) {
         @Override
         public void paint(Graphics g) {
         }
      };

      public void paint(Graphics g) {
         if (color >= 0) {
            g.setColor(color);
            g.fillRect(-100, -100, 10000, 10000);
         }
      }

      public Displayable getCurrent() {
         return current;
      }

      public boolean isFullScreenMode() {
         return true;
      }

      public void sizeChanged() {
      }

      public void setCurrent(Displayable d) {
      }

      public void keyPressed(int keyCode) {
      }

      public void serviceRepaints() {
      }

      public void keyRepeated(int keyCode) {
      }

      public void clean() {
      }

      public DisplayableUI getCurrentUI() {
         return null;
      }

      public void pointerReleased(int x, int y) {
      }

      public void keyReleased(int keyCode) {
      }

      public void pointerDragged(int x, int y) {
      }

      public void repaint() {
      }

      public void commandAction(Command c, Displayable d) {
      }

      public Display getDisplay() {
         return null;
      }

      public void pointerPressed(int x, int y) {
      }
   }

   static final class Context implements EmulatorContext {
      final SwingDisplayComponent component;
      final DeviceDisplay display = new J2SEDeviceDisplay(this);
      final FontManager fonts = new J2SEFontManager();
      final InputMethod input = new J2SEInputMethod();

      Context(SwingDisplayComponent component) {
         this.component = component;
      }

      public boolean platformRequest(String url) {
         return false;
      }

      public DisplayComponent getDisplayComponent() {
         return component;
      }

      public DeviceDisplay getDeviceDisplay() {
         return display;
      }

      public InputStream getResourceAsStream(String name) {
         return null;
      }

      public InputMethod getDeviceInputMethod() {
         return input;
      }

      public FontManager getDeviceFontManager() {
         return fonts;
      }
   }

   private static int frontPixel(SwingDisplayComponent c) {
      return ((BufferedImage)c.displayImage.getImage()).getRGB(5, 5) & 0xFFFFFF;
   }

   @Test
   public void aPaintThatDrawsNothingKeepsShowingTheLastFrameAtEveryScale() throws Exception {
      System.setProperty("java.awt.headless", "true");
      for (int s = 1; s <= 3; s++) {
         SwingDisplayComponent c = new SwingDisplayComponent(null);
         DeviceImpl device = DeviceImpl.create(new Context(c), BackBufferTest.class.getClassLoader(), "org/microemu/device/resizable/device.xml",
            J2SEDevice.class);
         ((J2SEDeviceDisplay)device.getDeviceDisplay()).setDisplayRectangle(new Rectangle(0, 0, 480, 320));
         DeviceFactory.setDevice(device);
         c.setSlotDevice(device);
         Screen screen = new Screen();
         c.setSlotDisplayAccess(screen);
         c.setSize(480 * s + 10, 320 * s + 10);

         screen.color = 0x112233;
         c.repaintRequest(0, 0, 480, 320);
         screen.color = 0x445566;
         c.repaintRequest(0, 0, 480, 320);
         assertEquals(480 * s, c.displayImage.getWidth());
         assertEquals(s, c.frontScale);
         assertEquals(0x445566, frontPixel(c));
         screen.color = -1; // gated paints: nothing drawn
         for (int i = 0; i < 3; i++) {
            c.repaintRequest(0, 0, 480, 320);
            assertEquals("s=" + s + " skipped paint " + i, 0x445566, frontPixel(c));
         }

         screen.color = 0x778899;
         c.repaintRequest(0, 0, 480, 320);
         assertEquals(0x778899, frontPixel(c));
         // the copy that keeps it: one frame copy per paint, timed for the report
         screen.color = -1;
         int n = 200;
         long t0 = System.nanoTime();
         for (int i = 0; i < n; i++) {
            c.repaintRequest(0, 0, 480, 320);
         }

         System.out.println("[perf] emu.frame (copy + empty paint + swap) 480x320 s=" + s + " avg=" + (System.nanoTime() - t0) / 1000L / n + "us");
         assertEquals(0x778899, frontPixel(c));
      }
   }
}
