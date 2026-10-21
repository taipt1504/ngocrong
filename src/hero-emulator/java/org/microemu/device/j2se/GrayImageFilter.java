package org.microemu.device.j2se;

import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Color;

public class GrayImageFilter extends java.awt.image.RGBImageFilter {
   public double Yb;
   public double Rg;
   public double Rb;
   public double Rr;
   public double Yr;
   public double Yg;

   @Override
   public int filterRGB(int x, int y, int rgb) {
      x = rgb & 0xFF000000;
      y = rgb >>> 16 & 0xFF;
      int i = rgb >>> 8 & 0xFF;
      rgb &= 255;
      if ((rgb = (int)(this.Yr * y + this.Yg * i + this.Yb * rgb) % 256) > 255) {
         rgb = 255;
      }

      Color color = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
      y = (int)(this.Rr * rgb) + color.getRed();
      i = (int)(this.Rg * rgb) + color.getGreen();
      rgb = (int)(this.Rb * rgb) + color.getBlue();
      return x | y << 16 | i << 8 | rgb;
   }

   public GrayImageFilter() {
      this(0.2126, 0.7152, 0.0722);
   }

   public GrayImageFilter(double redWeight, double greenWeight, double blueWeight) {
      this.Yr = redWeight;
      this.Yg = greenWeight;
      this.Yb = blueWeight;
      this.canFilterIndexColorModel = true;
      Color color = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor();
      Color color1 = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
      this.Rr = (color.getRed() - color1.getRed()) / 256.0;
      this.Rg = (color.getGreen() - color1.getGreen()) / 256.0;
      this.Rb = (color.getBlue() - color1.getBlue()) / 256.0;
   }
}
