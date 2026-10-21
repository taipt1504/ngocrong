package org.microemu.device.j2se;

import org.microemu.device.DeviceFactory;

public class BWImageFilter extends java.awt.image.RGBImageFilter {
   public double Yr;
   public double Yb;
   public double Yg;

   @Override
   public int filterRGB(int x, int y, int rgb) {
      x = rgb & 0xFF000000;
      y = rgb >>> 16 & 0xFF;
      int i = rgb >>> 8 & 0xFF;
      rgb &= 255;
      return (int)(this.Yr * y + this.Yg * i + this.Yb * rgb) > 127
         ? x | ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor().getRGB()
         : x | ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor().getRGB();
   }

   public BWImageFilter() {
      this(0.2126, 0.7152, 0.0722);
   }

   public BWImageFilter(double redWeight, double greenWeight, double blueWeight) {
      this.Yr = redWeight;
      this.Yg = greenWeight;
      this.Yb = blueWeight;
      this.canFilterIndexColorModel = true;
   }
}
