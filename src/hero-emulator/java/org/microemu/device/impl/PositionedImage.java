package org.microemu.device.impl;

import javax.microedition.lcdui.Image;

public class PositionedImage {
   public Image image;
   public Rectangle rectangle;

   public PositionedImage(Image img, Rectangle rect) {
      this.image = img;
      this.rectangle = rect;
   }

   public Image getImage() {
      return this.image;
   }

   public Rectangle getRectangle() {
      return this.rectangle;
   }
}
