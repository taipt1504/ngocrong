package nro.gfx;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import nro.util.Res;

public final class mGraphics {
   public static int zoomLevel = 1;
   public Graphics cachedTextures;

   public final void setColor(int rgb) {
      this.cachedTextures.setColor(rgb);
   }

   public static int getImageWidth(Image image) {
      return image.getWidth() / zoomLevel;
   }

   public static int getImageHeightSafe(Image img) {
      return img == null ? 0 : img.getHeight() / zoomLevel;
   }

   public final int getTranslateX() {
      return this.cachedTextures.getTranslateX() / zoomLevel;
   }

   public static int getRealImageWidth(Image img) {
      return img.getWidth();
   }

   public static int getImageHeight(Image image) {
      return image.getHeight() / zoomLevel;
   }

   public final void fillRect(int x, int y, int w, int h, int color) {
      x *= zoomLevel;
      y *= zoomLevel;
      w *= zoomLevel;
      h *= zoomLevel;
      this.cachedTextures.setColor(color);
      this.cachedTextures.fillRect(x, y, w, h);
   }

   public final int getClipWidth() {
      return this.cachedTextures.getClipWidth();
   }

   public final void fillRect(int x, int y, int w, int h) {
      x *= zoomLevel;
      y *= zoomLevel;
      w *= zoomLevel;
      h *= zoomLevel;
      this.cachedTextures.fillRect(x, y, w, h);
   }

   public final int getClipX() {
      return this.cachedTextures.getClipX();
   }

   public final void drawLine(int x1, int y1, int x2, int y2) {
      x1 *= zoomLevel;
      y1 *= zoomLevel;
      x2 *= zoomLevel;
      y2 *= zoomLevel;
      this.cachedTextures.drawLine(x1, y1, x2, y2);
   }

   public final void drawImage(Image image, float x, float y, int anchor) {
      int i = anchor;
      float f = y;
      if (image != null) {
         y = x * zoomLevel;
         f *= zoomLevel;
         this.cachedTextures.drawImage(image, (int)y, (int)f, i);
      }
   }

   public final int getClipHeight() {
      return this.cachedTextures.getClipHeight();
   }

   public final void fillArg(int i, int j, int k, int l, int m, int n) {
      i *= zoomLevel;
      j *= zoomLevel;
      k *= zoomLevel;
      l *= zoomLevel;
      this.cachedTextures.fillArc(i, j, k, l, 0, 360);
   }

   public final void setClip(int x, int y, int w, int h) {
      x *= zoomLevel;
      y *= zoomLevel;
      w *= zoomLevel;
      h *= zoomLevel;
      this.cachedTextures.setClip(x, y, w, h);
   }

   public static int getRealImageHeight(Image img) {
      return img.getHeight();
   }

   public final void _fillRect(int x, int y, int w, int h) {
      this.fillRect(x, y, w, h);
   }

   public final void _drawRegion(Image img, int x0, int y0, int w0, int h0, int transform, int x, int y, int anchor) {
      if (img != null) {
         this.drawRegion(img, 0, y0, w0, h0, transform, x, y, anchor);
      }
   }

   public final void translate(int tx, int ty) {
      tx *= zoomLevel;
      ty *= zoomLevel;
      this.cachedTextures.translate(tx, ty);
   }

   public final int getTranslateY() {
      return this.cachedTextures.getTranslateY() / zoomLevel;
   }

   public final int getClipY() {
      return this.cachedTextures.getClipY();
   }

   public final void drawRect(int x, int y, int w, int h) {
      this.fillRect(x, y, 1, h);
      this.fillRect(x + w, y, 1, h);
      this.fillRect(x, y, w, 1);
      this.fillRect(x, y + h, w + 1, 1);
   }

   public final void drawRegion(Image arg0, int x0, int y0, int w0, int h0, int arg5, int x, int y, int arg8) {
      if (arg0 != null) {
         x *= zoomLevel;
         y *= zoomLevel;
         x0 *= zoomLevel;
         y0 *= zoomLevel;
         w0 *= zoomLevel;
         h0 *= zoomLevel;
         this.cachedTextures.drawRegion(arg0, x0, y0, w0, h0, arg5, x, y, arg8);
      }
   }

   public final void drawArc(int x, int y, int w, int h, int startAngle, int arcAngle) {
      x *= zoomLevel;
      y *= zoomLevel;
      w *= zoomLevel;
      h *= zoomLevel;
      startAngle *= zoomLevel;
      arcAngle *= zoomLevel;
      this.cachedTextures.drawArc(x, y, w, h, startAngle, arcAngle);
   }

   public final void drawImage(Image image, int x, int y, int anchor) {
      if (image != null) {
         x *= zoomLevel;
         y *= zoomLevel;
         this.cachedTextures.drawImage(image, x, y, anchor);
      }
   }

   public static int blendColor(float level, int color, int colorBlend) {
      Res.outz("blend color");
      level = colorBlend >> 16 & 0xFF;
      float f = colorBlend >> 8 & 0xFF;
      float f1 = colorBlend & 0xFF;
      level *= 0.4F;
      f *= 0.4F;
      f1 *= 0.4F;
      if (level > 255.0F) {
         level = 255.0F;
      }

      if (level < 0.0F) {
         level = 0.0F;
      }

      if (f > 255.0F) {
         f = 255.0F;
      }

      if (f < 0.0F) {
         f = 0.0F;
      }

      if (f1 < 0.0F) {
         f1 = 0.0F;
      }

      if (f1 > 255.0F) {
         f1 = 255.0F;
      }

      return 0xFF000000 | (int)level << 16 | (int)f << 8 | (int)f1 & 0xFF;
   }

   public final void fillTrans(Image imgTrans, int x, int y, int w, int h) {
      for (int i = 0; i < w / getImageWidth(imgTrans) + 1; i++) {
         for (int j = 0; j < h / getImageHeight(imgTrans) + 1; j++) {
            this.cachedTextures.drawImage(imgTrans, 0 + i * getImageWidth(imgTrans), 0 + j * getImageHeight(imgTrans), 0);
         }
      }
   }

   public final void setStrokeStyle(int style) {
      this.cachedTextures.setStrokeStyle(style);
   }

   public static int getImageWidthSafe(Image img) {
      return img == null ? 0 : img.getWidth() / zoomLevel;
   }
}
