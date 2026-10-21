package emu;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class ImageStringItem extends javax.microedition.lcdui.Item {
   public StringComponent stringComponent;
   public Image img;

   @Override
   public int getHeight() {
      return this.img != null && this.img.getHeight() > this.stringComponent.getHeight() ? this.img.getHeight() : this.stringComponent.getHeight();
   }

   public final void invertPaint(boolean inverted) {
      this.stringComponent.invertPaint(inverted);
   }

   @Override
   public int paint(Graphics g) {
      if (this.stringComponent == null) {
         return 0;
      }

      if (this.img != null) {
         g.drawImage(this.img, 0, 0, 20);
         g.translate(this.img.getWidth() + 2, 0);
      }

      int i = this.stringComponent.paint(g);
      if (this.img != null) {
         g.translate(-this.img.getWidth() - 2, 0);
      }

      return i;
   }

   public ImageStringItem(String label, Image image, String text) {
      super(label);
      this.stringComponent = new StringComponent(text);
      this.setImage(image);
   }

   public final void setText(String text) {
      this.stringComponent.setText(text);
   }

   public void setImage(Image image) {
      this.img = image;
      if (this.img != null) {
         this.stringComponent.setWidthDecreaser(image.getWidth() + 2);
      }
   }
}
