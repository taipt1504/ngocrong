package org.microemu.device.impl;

public abstract class Shape implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      return super.clone();
   }

   public abstract Rectangle getBounds();

   public abstract boolean contains(int pointX, int pointY);
}
