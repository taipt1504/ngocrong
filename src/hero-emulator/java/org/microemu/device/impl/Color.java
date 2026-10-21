package org.microemu.device.impl;

public class Color {
   public int value;

   public int getGreen() {
      return this.value >> 8 & 0xFF;
   }

   public Color(int rgb) {
      this.value = rgb;
   }

   public int getBlue() {
      return this.value & 0xFF;
   }

   public int getRed() {
      return this.value >> 16 & 0xFF;
   }

   public int getRGB() {
      return this.value;
   }
}
