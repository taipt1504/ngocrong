package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;

public abstract class Layer {
   public int y;
   public boolean visible;
   public int x;
   public int width;
   public int height;

   public final int getHeight() {
      return this.height;
   }

   public final int getX() {
      return this.x;
   }

   public void setPosition(int posX, int posY) {
      synchronized (this) {
         this.x = posX;
         this.y = posY;
      }
   }

   public abstract void paint(Graphics g);

   public final boolean isVisible() {
      return this.visible;
   }

   public final int getY() {
      return this.y;
   }

   public void move(int dx, int dy) {
      synchronized (this) {
         this.x += dx;
         this.y += dy;
      }
   }

   public Layer(int posX, int posY, int layerWidth, int layerHeight, boolean isVisible) {
      this.setSize(layerWidth, layerHeight);
      this.setPosition(posX, posY);
      this.setVisible(isVisible);
   }

   public final int getWidth() {
      return this.width;
   }

   public void setSize(int layerWidth, int layerHeight) {
      if (layerWidth > 0 && layerHeight > 0) {
         this.width = layerWidth;
         this.height = layerHeight;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setVisible(boolean isVisible) {
      this.visible = isVisible;
   }
}
