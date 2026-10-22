package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Sprite extends Layer {
   public static final int TRANS_ROT90 = 5;
   public static final int TRANS_MIRROR = 2;
   public static final int TRANS_MIRROR_ROT180 = 1;
   public static final int TRANS_ROT180 = 3;
   public static final int TRANS_ROT270 = 6;
   public static final int TRANS_MIRROR_ROT90 = 7;
   public static final int TRANS_NONE = 0;
   public static final int TRANS_MIRROR_ROT270 = 4;
   public Image img;
   public int cols;
   public int rows;
   public int collY;
   public int collX;
   public int collWidth;
   public int collHeight;
   public int frame;
   public int refY;
   public int[] sequence;
   public int[] rgbDataAux;
   public int transform;
   public int refX;
   public int[] rgbData;

   public int getRawFrameCount() {
      return this.cols * this.rows;
   }

   public int getFrameSequenceLength() {
      return this.sequence == null ? this.rows * this.cols : this.sequence.length;
   }

   public int getRefPixelY() {
      return this.getY() + this.refY;
   }

   public final boolean collidesWith(Image image, int iX, int iY, boolean pixelLevel) {
      if (image == null) {
         throw new IllegalArgumentException();
      } else if (!this.isVisible()) {
         return false;
      } else {
         return pixelLevel ? this.collidesWithPixelLevel(image, iX, iY) : this.collidesWith(image, iX, iY);
      }
   }

   public void setTransform(int newTransform) {
      if (this.transform != newTransform) {
         int i = this.getWidth();
         int j = this.getHeight();
         int k = this.transform;
         int l;
         int i1;
         switch (newTransform) {
            case 0:
               l = this.refX;
               i1 = this.refY;
               break;
            case 1:
               l = i - this.refX;
               i1 = j - this.refY;
               break;
            case 2:
               l = i - this.refX;
               i1 = this.refY;
               break;
            case 3:
               l = this.refX;
               i1 = j - this.refY;
               break;
            case 4:
               l = j - this.refY;
               i1 = this.refX;
               break;
            case 5:
               l = j - this.refY;
               i1 = i - this.refX;
               break;
            case 6:
               l = this.refY;
               i1 = this.refX;
               break;
            case 7:
               l = this.refY;
               i1 = i - this.refX;
               break;
            default:
               throw new IllegalArgumentException();
         }

         switch (k) {
            case 0:
               k = this.refX;
               i = this.refY;
               break;
            case 1:
               k = i - this.refX;
               i = j - this.refY;
               break;
            case 2:
               k = i - this.refX;
               i = this.refY;
               break;
            case 3:
               k = this.refX;
               i = j - this.refY;
               break;
            case 4:
               k = j - this.refY;
               i = this.refX;
               break;
            case 5:
               k = j - this.refY;
               i -= this.refX;
               break;
            case 6:
               k = this.refY;
               i = this.refX;
               break;
            case 7:
               k = this.refY;
               i -= this.refX;
               break;
            default:
               return;
         }

         this.move(k - l, i - i1);
         this.transform = newTransform;
      }
   }

   public void defineReferencePixel(int pixelX, int pixelY) {
      this.refX = pixelX;
      this.refY = pixelY;
   }

   public final int getFrame() {
      return this.frame;
   }

   public void setRefPixelPosition(int posX, int posY) {
      int i = this.getWidth();
      int j = this.getHeight();
      int k;
      switch (this.transform) {
         case 0:
            k = this.refX;
            i = this.refY;
            break;
         case 1:
            k = i - this.refX;
            i = j - this.refY;
            break;
         case 2:
            k = i - this.refX;
            i = this.refY;
            break;
         case 3:
            k = this.refX;
            i = j - this.refY;
            break;
         case 4:
            k = j - this.refY;
            i = this.refX;
            break;
         case 5:
            k = j - this.refY;
            i -= this.refX;
            break;
         case 6:
            k = this.refY;
            i = this.refX;
            break;
         case 7:
            k = this.refY;
            i -= this.refX;
            break;
         default:
            return;
      }

      this.setPosition(posX - k, posY - i);
   }

   public Sprite(Image image, int frameWidth, int frameHeight) {
      super(0, 0, frameWidth, frameHeight, true);
      if (image.getWidth() % frameWidth == 0 && image.getHeight() % frameHeight == 0) {
         this.img = image;
         this.cols = image.getWidth() / frameWidth;
         this.rows = image.getHeight() / frameHeight;
         this.collX = this.collY = 0;
         this.collWidth = frameWidth;
         this.collHeight = frameHeight;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Sprite(Sprite sprite) {
      super(sprite.getX(), sprite.getY(), sprite.getWidth(), sprite.getHeight(), sprite.isVisible());
      this.frame = sprite.frame;
      this.sequence = sprite.sequence;
      this.refX = sprite.refX;
      this.refY = sprite.refY;
      this.cols = sprite.cols;
      this.rows = sprite.rows;
      this.transform = sprite.transform;
      this.img = sprite.img;
      this.collX = sprite.collX;
      this.collY = sprite.collY;
      this.collWidth = sprite.collWidth;
      this.collHeight = sprite.collHeight;
   }

   public final boolean collidesWith(Sprite otherSprite, boolean pixelLevel) {
      if (otherSprite == null) {
         throw new NullPointerException();
      } else if (otherSprite.isVisible() && this.isVisible()) {
         return pixelLevel ? this.collidesWithPixelLevel(otherSprite, 0, 0) : this.collidesWith(otherSprite, 0, 0);
      } else {
         return false;
      }
   }

   public void setImage(Image image, int frameWidth, int frameHeight) {
      synchronized (this) {
         int i = this.getWidth();
         int j = this.getHeight();
         int k = image.getWidth();
         int l = image.getHeight();
         this.setSize(frameWidth, frameHeight);
         if (image.getWidth() % frameWidth == 0 && image.getHeight() % frameHeight == 0) {
            this.img = image;
            int i1 = this.cols * this.rows;
            this.cols = image.getWidth() / frameWidth;
            this.rows = image.getHeight() / frameHeight;
            if (this.rows * this.cols < i1) {
               this.sequence = null;
               this.frame = 0;
            }

            if (frameWidth != this.getWidth() || frameHeight != this.getHeight()) {
               this.defineCollisionRectangle(0, 0, frameWidth, frameHeight);
               this.rgbData = this.rgbDataAux = null;
               if (this.transform != 0) {
                  int j1;
                  switch (this.transform) {
                     case 1:
                        j1 = k - i;
                        frameWidth = l - j;
                        break;
                     case 2:
                        j1 = k - i;
                        frameWidth = 0;
                        break;
                     case 3:
                        j1 = 0;
                        frameWidth = l - j;
                        break;
                     case 4:
                        j1 = l - j;
                        frameWidth = 0;
                        break;
                     case 5:
                        j1 = l - j;
                        frameWidth = k - i;
                        break;
                     case 6:
                        j1 = 0;
                        frameWidth = 0;
                        break;
                     case 7:
                        j1 = 0;
                        frameWidth = k - i;
                        break;
                     default:
                        return;
                  }

                  this.move(j1, frameWidth);
               }
            }
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public void nextFrame() {
      if (this.frame == (this.sequence == null ? this.rows * this.cols : this.sequence.length) - 1) {
         this.frame = 0;
      } else {
         this.frame++;
      }
   }

   public void prevFrame() {
      if (this.frame == 0) {
         this.frame = (this.sequence == null ? this.rows * this.cols : this.sequence.length) - 1;
      } else {
         this.frame--;
      }
   }

   public void setFrameSequence(int[] frameSequence) {
      if (frameSequence == null) {
         this.sequence = null;
      } else {
         int i = this.rows * this.cols - 1;
         int j;
         if ((j = frameSequence.length) == 0) {
            throw new IllegalArgumentException();
         }

         for (int k = 0; k < j; k++) {
            int l;
            if ((l = frameSequence[k]) > i || l < 0) {
               throw new ArrayIndexOutOfBoundsException();
            }
         }

         this.sequence = frameSequence;
         this.frame = 0;
      }
   }

   public final boolean collidesWith(TiledLayer layer, boolean pixelLevel) {
      if (layer == null) {
         throw new NullPointerException();
      } else if (!this.isVisible()) {
         return false;
      } else if (layer.isVisible() && this.isVisible()) {
         return pixelLevel ? this.collidesWithPixelLevel(layer, 0, 0) : this.collidesWith(layer, 0, 0);
      } else {
         return false;
      }
   }

   public void defineCollisionRectangle(int rectX, int rectY, int rectWidth, int rectHeight) {
      if (rectWidth >= 0 && rectHeight >= 0) {
         this.collX = rectX;
         this.collY = rectY;
         this.collWidth = rectWidth;
         this.collHeight = rectHeight;
      } else {
         throw new IllegalArgumentException();
      }
   }

   @Override
   public final void paint(Graphics g) {
      if (this.isVisible()) {
         int i = this.sequence == null ? this.frame : this.sequence[this.frame];
         int j = this.getWidth();
         int k = this.getHeight();
         int l = j * (i % this.cols);
         i = k * (i / this.cols);
         g.drawRegion(this.img, l, i, j, k, this.transform, this.getX(), this.getY(), 20);
      }
   }

   public Sprite(Image image) {
      this(image, image.getWidth(), image.getHeight());
   }

   public synchronized boolean collidesWith(Object o, int oX, int oY) {
      int i = 0;
      int j = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      int j1 = 0;
      Sprite sprite = this;
      boolean flag = true;

      while (flag) {
         int j2 = sprite.collX;
         int k1 = sprite.collY;
         int k2 = sprite.collWidth;
         int l2 = sprite.collHeight;
         if (k2 == 0 || l2 == 0) {
            return false;
         }

         int l1;
         int i2;
         int i3;
         switch (sprite.transform) {
            case 0:
               i3 = sprite.getX() + j2;
               k1 += sprite.getY();
               l1 = k2;
               i2 = l2;
               break;
            case 1:
               i3 = sprite.getX() + j2;
               k1 = sprite.getY() + (sprite.getHeight() - k1 - 1) - l2;
               l1 = k2;
               i2 = l2;
               break;
            case 2:
               i3 = sprite.getX() + (sprite.getWidth() - j2 - 1) - k2;
               k1 += sprite.getY();
               l1 = k2;
               i2 = l2;
               break;
            case 3:
               i3 = sprite.getX() + (sprite.getWidth() - j2 - 1) - k2;
               k1 = sprite.getY() + (sprite.getHeight() - k1 - 1) - l2;
               l1 = k2;
               i2 = l2;
               break;
            case 4:
               i3 = sprite.getX() + k1;
               k1 = sprite.getY() + j2;
               l1 = l2;
               i2 = k2;
               break;
            case 5:
               i3 = sprite.getX() + (sprite.getHeight() - k1 - 1) - l2;
               k1 = sprite.getY() + j2;
               l1 = l2;
               i2 = k2;
               break;
            case 6:
               i3 = sprite.getX() + k1;
               k1 = sprite.getY() + (sprite.getWidth() - j2 - 1) - k2;
               l1 = l2;
               i2 = k2;
               break;
            case 7:
               i3 = sprite.getX() + (sprite.getHeight() - k1 - 1) - l2;
               k1 = sprite.getY() + (sprite.getWidth() - j2 - 1) - k2;
               l1 = l2;
               i2 = k2;
               break;
            default:
               return false;
         }

         if (o != sprite) {
            i = i3;
            j = k1;
            k = l1;
            l = i2;
            if (o instanceof Sprite) {
               sprite = (Sprite)o;
            } else if (o instanceof TiledLayer) {
               flag = false;
               TiledLayer tiledlayer;
               oX = (tiledlayer = (TiledLayer)o).getX();
               oY = tiledlayer.getY();
               i1 = tiledlayer.getWidth();
               j1 = tiledlayer.getHeight();
            } else {
               flag = false;
               Image image;
               i1 = (image = (Image)o).getWidth();
               j1 = image.getHeight();
            }
         } else {
            flag = false;
            oX = i3;
            oY = k1;
            i1 = l1;
            j1 = i2;
         }
      }

      if (i > oX && i >= oX + i1) {
         return false;
      }

      if (i < oX && i + k <= oX) {
         return false;
      }

      if (j > oY && j >= oY + j1) {
         return false;
      }

      if (j < oY && j + l <= oY) {
         return false;
      }

      if (!(o instanceof TiledLayer)) {
         return true;
      }

      TiledLayer tiledlayer1 = (TiledLayer)o;
      int k3;
      int i4;
      if (oX > i) {
         k3 = oX;
         i4 = (oX + i1 < i + k ? oX + i1 : i + k) - oX;
      } else {
         k3 = i;
         i4 = (i + k < oX + i1 ? i + k : oX + i1) - i;
      }

      int l3;
      int j4;
      if (oY > j) {
         l3 = oY;
         j4 = (oY + j1 < j + l ? oY + j1 : j + l) - oY;
      } else {
         l3 = j;
         j4 = (j + l < oY + j1 ? j + l : oY + j1) - j;
      }

      int k4 = tiledlayer1.getCellWidth();
      int l4 = tiledlayer1.getCellHeight();
      j1 = (k3 - oX) / k4;
      int i5 = (l3 - oY) / l4;
      oX = (k3 - oX + i4 - 1) / k4;
      oY = (l3 - oY + j4 - 1) / l4;

      for (int j5 = i5; j5 <= oY; j5++) {
         for (int j3 = j1; j3 <= oX; j3++) {
            if ((j = tiledlayer1.getCell(j3, j5)) < 0) {
               j = tiledlayer1.getAnimatedTile(j);
            }

            if (j != 0) {
               return true;
            }
         }
      }

      return false;
   }

   public synchronized boolean collidesWithPixelLevel(Object o, int oX, int oY) {
      boolean flag = true;
      Sprite sprite = this;
      int i = 0;
      int j = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      int j1 = 0;

      while (flag) {
         if (sprite.collX >= sprite.getWidth()
            || sprite.collX + sprite.collWidth <= 0
            || sprite.collY >= sprite.getHeight()
            || sprite.collY + sprite.collHeight <= 0) {
            return false;
         }

         int k1 = sprite.collX >= 0 ? sprite.collX : 0;
         int l1 = sprite.collY >= 0 ? sprite.collY : 0;
         int i2 = sprite.collX + sprite.collWidth < sprite.getWidth() ? sprite.collX + sprite.collWidth - k1 : sprite.getWidth() - k1;
         int j2 = sprite.collY + sprite.collHeight < sprite.getHeight() ? sprite.collY + sprite.collHeight - l1 : sprite.getHeight() - l1;
         int k2;
         int l2;
         int i3;
         int j3;
         switch (sprite.transform) {
            case 0:
               k2 = sprite.getX() + k1;
               l2 = sprite.getY() + l1;
               i3 = i2;
               j3 = j2;
               break;
            case 1:
               k2 = sprite.getX() + k1;
               l2 = sprite.getY() + (sprite.getHeight() - l1 - 1) - j2;
               i3 = i2;
               j3 = j2;
               break;
            case 2:
               k2 = sprite.getX() + (sprite.getWidth() - k1 - 1) - i2;
               l2 = sprite.getY() + l1;
               i3 = i2;
               j3 = j2;
               break;
            case 3:
               k2 = sprite.getX() + (sprite.getWidth() - k1 - 1) - i2;
               l2 = sprite.getY() + (sprite.getHeight() - l1 - 1) - j2;
               i3 = i2;
               j3 = j2;
               break;
            case 4:
               k2 = sprite.getX() + l1;
               l2 = sprite.getY() + k1;
               i3 = j2;
               j3 = i2;
               break;
            case 5:
               k2 = sprite.getX() + (sprite.getHeight() - l1) - j2;
               l2 = sprite.getY() + k1;
               i3 = j2;
               j3 = i2;
               break;
            case 6:
               k2 = sprite.getX() + l1;
               l2 = sprite.getY() + (sprite.getWidth() - k1) - i2;
               i3 = j2;
               j3 = i2;
               break;
            case 7:
               k2 = sprite.getX() + (sprite.getHeight() - l1) - j2;
               l2 = sprite.getY() + (sprite.getWidth() - k1) - i2;
               i3 = j2;
               j3 = i2;
               break;
            default:
               return false;
         }

         if (o != sprite) {
            i = k2;
            j = l2;
            k = i3;
            l = j3;
            if (o instanceof Sprite) {
               sprite = (Sprite)o;
            } else if (o instanceof TiledLayer) {
               flag = false;
               TiledLayer tiledlayer;
               oX = (tiledlayer = (TiledLayer)o).getX();
               oY = tiledlayer.getY();
               i1 = tiledlayer.getWidth();
               j1 = tiledlayer.getHeight();
            } else {
               flag = false;
               Image image1;
               i1 = (image1 = (Image)o).getWidth();
               j1 = image1.getHeight();
            }
         } else {
            flag = false;
            oX = k2;
            oY = l2;
            i1 = i3;
            j1 = j3;
         }
      }

      if (i > oX && i >= oX + i1) {
         return false;
      }

      if (i < oX && i + k <= oX) {
         return false;
      }

      if (j > oY && j >= oY + j1) {
         return false;
      }

      if (j < oY && j + l <= oY) {
         return false;
      }

      int l7;
      int j8;
      if (oX > i) {
         l7 = oX;
         j8 = (oX + i1 < i + k ? oX + i1 : i + k) - oX;
      } else {
         l7 = i;
         j8 = (i + k < oX + i1 ? i + k : oX + i1) - i;
      }

      int i8;
      int k8;
      if (oY > j) {
         i8 = oY;
         k8 = (oY + j1 < j + l ? oY + j1 : j + l) - oY;
      } else {
         i8 = j;
         k8 = (j + l < oY + j1 ? j + l : oY + j1) - j;
      }

      int l8 = 0;
      int i9 = 0;
      int j9 = 0;
      int k9 = 0;
      j1 = 0;
      i = 0;
      j = this.sequence == null ? this.frame : this.sequence[this.frame];
      k = this.getWidth();
      l = this.getHeight();
      i1 = k * (j % this.rows);
      j = l * (j / this.rows);
      if (this.rgbData == null) {
         this.rgbData = new int[k * l];
         this.rgbDataAux = new int[k * l];
      }

      sprite = this;
      flag = true;
      int[] aint = this.rgbData;

      while (flag) {
         int k3;
         int l3;
         int i4;
         switch (sprite.transform) {
            case 0:
               sprite.img.getRGB(aint, 0, j8, i1 + l7 - sprite.getX(), j + i8 - sprite.getY(), j8, k8);
               k3 = 0;
               l3 = 1;
               i4 = 0;
               break;
            case 1:
               sprite.img.getRGB(aint, 0, j8, i1 + l7 - sprite.getX(), j + l - (i8 - sprite.getY()) - k8 - 1, j8, k8);
               k3 = (k8 - 1) * j8;
               l3 = 1;
               i4 = -(j8 << 1);
               break;
            case 2:
               sprite.img.getRGB(aint, 0, j8, i1 + k - (l7 - sprite.getX()) - j8 - 1, j + i8 - sprite.getY(), j8, k8);
               k3 = j8 - 1;
               l3 = -1;
               i4 = j8 << 1;
               break;
            case 3:
               sprite.img.getRGB(aint, 0, j8, i1 + k - (l7 - sprite.getX()) - j8 - 1, j + l - (i8 - sprite.getY()) - k8 - 1, j8, k8);
               k3 = k8 * j8 - 1;
               l3 = -1;
               i4 = 0;
               break;
            case 4:
               sprite.img.getRGB(aint, 0, k8, i1 + i8 - sprite.getY(), j + l7 - sprite.getX(), k8, j8);
               k3 = 0;
               l3 = k8;
               i4 = -(k8 * j8) + 1;
               break;
            case 5:
               sprite.img.getRGB(aint, 0, k8, i1 + i8 - sprite.getY(), j + l - (l7 - sprite.getX()) - j8, k8, j8);
               k3 = (j8 - 1) * k8;
               l3 = -k8;
               i4 = k8 * j8 + 1;
               break;
            case 6:
               sprite.img.getRGB(aint, 0, k8, i1 + k - (i8 - sprite.getY()) - k8, j + l7 - sprite.getX(), k8, j8);
               k3 = k8 - 1;
               l3 = k8;
               i4 = -(k8 * j8) - 1;
               break;
            case 7:
               sprite.img.getRGB(aint, 0, k8, i1 + k - (i8 - sprite.getY()) - k8, j + l - (l7 - sprite.getX()) - j8, k8, j8);
               k3 = k8 * j8 - 1;
               l3 = -k8;
               i4 = k8 * j8 - 1;
               break;
            default:
               return false;
         }

         if (o == sprite) {
            flag = false;
            i = k3;
            j1 = i4;
            k9 = l3;
         } else {
            j9 = k3;
            i9 = i4;
            l8 = l3;
            if (o instanceof Sprite) {
               sprite = (Sprite)o;
               aint = this.rgbDataAux;
               j = sprite.sequence == null ? sprite.frame : sprite.sequence[sprite.frame];
               k = sprite.getWidth();
               l = sprite.getHeight();
               i1 = k * (j % sprite.rows);
               j = l * (j / sprite.rows);
            } else if (!(o instanceof TiledLayer)) {
               flag = false;
               Image image2;
               (image2 = (Image)o).getRGB(this.rgbDataAux, 0, j8, l7 - oX, i8 - oY, j8, k8);
               i = 0;
               k9 = 1;
               j1 = 0;
            } else {
               flag = false;
               TiledLayer tiledlayer1;
               Image image = (tiledlayer1 = (TiledLayer)o).img;
               i = 0;
               k9 = 1;
               j1 = 0;
               l3 = tiledlayer1.getCellWidth();
               i4 = tiledlayer1.getCellHeight();
               int j4 = (l7 - oX) / l3;
               int k4 = (i8 - oY) / i4;
               int l4 = (l7 - oX + j8 - 1) / l3;
               int i5 = (i8 - oY + k8 - 1) / i4;

               for (int j5 = k4; j5 <= i5; j5++) {
                  for (int k5 = j4; k5 <= l4; k5++) {
                     int l5;
                     if ((l5 = tiledlayer1.getCell(k5, j5)) < 0) {
                        l5 = tiledlayer1.getAnimatedTile(l5);
                     }

                     int i6 = k5 == j4 ? (l7 - oX) % l3 : 0;
                     int j6 = j5 == k4 ? (i8 - oY) % i4 : 0;
                     int k6 = k5 == l4 ? (l7 + j8 - oX - 1) % l3 : l3 - 1;
                     int l6 = j5 == i5 ? (i8 + k8 - oY - 1) % i4 : i4 - 1;
                     int i7 = (j5 - k4) * i4 * j8 + (k5 - j4) * l3 - (k5 == j4 ? 0 : (l7 - oX) % l3) - (j5 == k4 ? 0 : (i8 - oY) % i4) * j8;
                     if (l5 != 0) {
                        l5--;
                        int l10 = image.getWidth() / tiledlayer1.getCellWidth();
                        int i11 = l3 * (l5 % l10);
                        l5 = l5 / l10 * i4;
                        image.getRGB(this.rgbDataAux, i7, j8, i11 + i6, l5 + j6, k6 - i6 + 1, l6 - j6 + 1);
                     } else {
                        for (int j7 = j6; j7 <= l6; i7 += j8 - (k6 - i6 + 1)) {
                           for (int k7 = i6; k7 <= k6; i7++) {
                              this.rgbDataAux[i7] = 0;
                              k7++;
                           }

                           j7++;
                        }
                     }
                  }
               }
            }
         }
      }

      for (int l9 = 0; l9 < k8; i += j1) {
         for (int i10 = 0; i10 < j8; i += k9) {
            int j10 = this.rgbData[j9];
            int k10 = this.rgbDataAux[i];
            if ((j10 & k10) >> 24 == -1) {
               return true;
            }

            i10++;
            j9 += l8;
         }

         l9++;
         j9 += i9;
      }

      return false;
   }

   public int getRefPixelX() {
      return this.getX() + this.refX;
   }

   public void setFrame(int sequenceIndex) {
      int i = this.sequence == null ? this.rows * this.cols : this.sequence.length;
      if (sequenceIndex >= 0 && sequenceIndex < i) {
         this.frame = sequenceIndex;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }
}
