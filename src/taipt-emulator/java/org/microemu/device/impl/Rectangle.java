package org.microemu.device.impl;

public class Rectangle extends Shape {
   public int x;
   public int y;
   public int width;
   public int height;
   public boolean initialized;

   @Override
   public Rectangle getBounds() {
      return this;
   }

   public Rectangle(Rectangle rect) {
      this.x = rect.x;
      this.y = rect.y;
      this.width = rect.width;
      this.height = rect.height;
      this.initialized = false;
   }

   @Override
   public boolean contains(int pointX, int pointY) {
      return pointX >= this.x && pointX < this.x + this.width && pointY >= this.y && pointY < this.y + this.height;
   }

   public Rectangle(int originX, int originY, int rectWidth, int rectHeight) {
      this.x = originX;
      this.y = originY;
      this.width = rectWidth;
      this.height = rectHeight;
      this.initialized = true;
   }

   public void add(int newx, int newy) {
      if (this.initialized) {
         if (newx < this.x) {
            this.width = this.width + (this.x - newx);
            this.x = newx;
         } else if (newx > this.x + this.width) {
            this.width = newx - this.x;
         }

         if (newy < this.y) {
            this.height = this.height + (this.y - newy);
            this.y = newy;
            return;
         }

         if (newy > this.y + this.height) {
            this.height = newy - this.y;
            return;
         }
      } else {
         this.x = newx;
         this.y = newy;
         this.initialized = true;
      }
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(this.x).append(",").append(this.y).append(" ").append(this.width).append("x").append(this.height);
      return stringbuffer.toString();
   }

   public Rectangle() {
      this.initialized = false;
   }
}
