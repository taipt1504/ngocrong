package org.microemu.app.ui.swing;

import java.awt.Rectangle;

public class XYConstraints implements Cloneable {
   public int x;
   public int y;
   public int width;
   public int height;

   public int getHeight() {
      return this.height;
   }

   public int getX() {
      return this.x;
   }

   public void setY(int newY) {
      this.y = newY;
   }

   @Override
   public boolean equals(Object that) {
      XYConstraints xyconstraints;
      return !(that instanceof XYConstraints)
         ? false
         : (xyconstraints = (XYConstraints)that).x == this.x
            && xyconstraints.y == this.y
            && xyconstraints.width == this.width
            && xyconstraints.height == this.height;
   }

   @Override
   public int hashCode() {
      return this.x ^ this.y * 37 ^ this.width * 43 ^ this.height * 47;
   }

   public XYConstraints(Rectangle bounds) {
      this.x = bounds.x;
      this.y = bounds.y;
      this.width = bounds.width;
      this.height = bounds.height;
   }

   @Override
   public String toString() {
      return "XYConstraints[" + this.x + "," + this.y + "," + this.width + "," + this.height + "]";
   }

   public void setHeight(int newHeight) {
      this.height = newHeight;
   }

   public void setX(int newX) {
      this.x = newX;
   }

   public int getY() {
      return this.y;
   }

   @Override
   public Object clone() {
      return new XYConstraints(this.x, this.y, this.width, this.height);
   }

   public void setWidth(int newWidth) {
      this.width = newWidth;
   }

   public int getWidth() {
      return this.width;
   }

   public XYConstraints(int originX, int originY, int boxWidth, int boxHeight) {
      this.x = originX;
      this.y = originY;
      this.width = boxWidth;
      this.height = boxHeight;
   }

   public XYConstraints() {
      this(0, 0, 0, 0);
   }
}
