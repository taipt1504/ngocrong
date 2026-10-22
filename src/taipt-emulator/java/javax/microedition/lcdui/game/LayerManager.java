package javax.microedition.lcdui.game;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class LayerManager {
   public Vector layers = new Vector();
   public int viewY;
   public int viewX;
   public int viewH;
   public int viewW;

   public LayerManager() {
      this.viewX = this.viewY = 0;
      this.viewW = this.viewH = Integer.MAX_VALUE;
   }

   public void remove(Layer layer) {
      synchronized (this) {
         if (layer == null) {
            throw new NullPointerException();
         }

         this.layers.remove(layer);
      }
   }

   public void append(Layer layer) {
      synchronized (this) {
         if (layer == null) {
            throw new NullPointerException();
         }

         this.layers.add(layer);
      }
   }

   public Layer getLayerAt(int i) {
      return (Layer)this.layers.get(i);
   }

   public void paint(Graphics g, int x, int y) {
      synchronized (this) {
         if (g == null) {
            throw new NullPointerException();
         }

         int i = g.getClipX();
         int j = g.getClipY();
         int k = g.getClipWidth();
         int l = g.getClipHeight();
         g.translate(x - this.viewX, y - this.viewY);
         g.clipRect(this.viewX, this.viewY, this.viewW, this.viewH);
         int i1 = this.getSize();

         while (--i1 >= 0) {
            Layer layer;
            if ((layer = this.getLayerAt(i1)).isVisible()) {
               layer.paint(g);
            }
         }

         g.translate(-x + this.viewX, -y + this.viewY);
         g.setClip(i, j, k, l);
      }
   }

   public void insert(Layer layer, int i) {
      synchronized (this) {
         if (layer == null) {
            throw new NullPointerException();
         }

         this.layers.insertElementAt(layer, i);
      }
   }

   public void setViewWindow(int x, int y, int width, int height) {
      synchronized (this) {
         if (width >= 0 && height >= 0) {
            this.viewX = x;
            this.viewY = y;
            this.viewW = width;
            this.viewH = height;
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public int getSize() {
      return this.layers.size();
   }
}
