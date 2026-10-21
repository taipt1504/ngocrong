package org.microemu.device.impl;

public class Polygon extends Shape {
   public int npoints;
   public int[] xpoints;
   public Rectangle bounds = new Rectangle();
   public int[] ypoints;

   public void addPoint(int x, int y) {
      if (this.npoints > 0) {
         int[] aint = this.xpoints;
         int[] aint1 = this.ypoints;
         this.xpoints = new int[this.npoints + 1];
         System.arraycopy(aint, 0, this.xpoints, 0, this.npoints);
         this.ypoints = new int[this.npoints + 1];
         System.arraycopy(aint1, 0, this.ypoints, 0, this.npoints);
      } else {
         this.xpoints = new int[1];
         this.ypoints = new int[1];
      }

      this.npoints++;
      this.xpoints[this.npoints - 1] = x;
      this.ypoints[this.npoints - 1] = y;
      this.bounds.add(x, y);
   }

   public Polygon(Polygon other) {
      this(other.xpoints, other.ypoints, other.npoints);
   }

   @Override
   public Rectangle getBounds() {
      return this.bounds;
   }

   public Polygon() {
   }

   @Override
   public boolean contains(int x, int y) {
      if (!this.getBounds().contains(x, y)) {
         return false;
      }

      boolean flag = false;
      int i = 0;

      for (int j = this.npoints - 1; i < this.npoints; j = i++) {
         if ((this.ypoints[i] <= y && y < this.ypoints[j] || this.ypoints[j] <= y && y < this.ypoints[i])
            && x < (double)(this.xpoints[j] - this.xpoints[i]) * (y - this.ypoints[i]) / (this.ypoints[j] - this.ypoints[i]) + this.xpoints[i]) {
            flag = !flag;
         }
      }

      return flag;
   }

   public Polygon(int[] xCoords, int[] yCoords, int pointCount) {
      this.xpoints = new int[pointCount];
      this.ypoints = new int[pointCount];
      this.npoints = pointCount;
      System.arraycopy(xCoords, 0, this.xpoints, 0, pointCount);
      System.arraycopy(yCoords, 0, this.ypoints, 0, pointCount);

      for (int i = 0; i < pointCount; i++) {
         this.bounds.add(xCoords[i], yCoords[i]);
      }
   }
}
