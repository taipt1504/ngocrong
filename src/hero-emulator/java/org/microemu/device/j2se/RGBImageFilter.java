package org.microemu.device.j2se;

import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Color;

public class RGBImageFilter extends java.awt.image.RGBImageFilter {
   public Color backgroundColor;
   public Color foregroundColor;
   public double Rr;
   public double Rg;
   public double Rb;

   @Override
   public int filterRGB(int x, int y, int rgb) {
      x = rgb & 0xFF000000;
      y = rgb >>> 16 & 0xFF;
      int i = rgb >>> 8 & 0xFF;
      rgb &= 255;
      if (this.Rr > 0.0) {
         y = (int)(y * this.Rr) / 255 + this.backgroundColor.getRed();
      } else {
         y = (int)(y * -this.Rr) / 255 + this.foregroundColor.getRed();
      }

      if (this.Rr > 0.0) {
         i = (int)(i * this.Rg) / 255 + this.backgroundColor.getGreen();
      } else {
         i = (int)(i * -this.Rg) / 255 + this.foregroundColor.getGreen();
      }

      if (this.Rr > 0.0) {
         rgb = (int)(rgb * this.Rb) / 255 + this.backgroundColor.getBlue();
      } else {
         rgb = (int)(rgb * -this.Rb) / 255 + this.foregroundColor.getBlue();
      }

      return x | y << 16 | i << 8 | rgb;
   }

   public RGBImageFilter() {
      this.canFilterIndexColorModel = true;
      this.backgroundColor = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor();
      this.foregroundColor = ((J2SEDeviceDisplay)DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
      this.Rr = this.foregroundColor.getRed() - this.backgroundColor.getRed();
      this.Rg = this.foregroundColor.getGreen() - this.backgroundColor.getGreen();
      this.Rb = this.foregroundColor.getBlue() - this.backgroundColor.getBlue();
   }
}
