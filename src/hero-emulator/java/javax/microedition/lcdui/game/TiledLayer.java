package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class TiledLayer extends Layer {
   public Image img;
   public final int cols;
   public final int rows;
   public int tileWidth;
   public int tileHeight;
   public int numStaticTiles;
   public int[][] tiles;
   public int[] animatedTiles;
   public int numAnimatedTiles;

   public void setAnimatedTile(int index, int staticTileIndex) {
      synchronized (this) {
         if ((index = -index - 1) < 0 || index >= this.numAnimatedTiles) {
            throw new IndexOutOfBoundsException();
         }

         if (staticTileIndex >= 0 && staticTileIndex <= this.numStaticTiles) {
            this.animatedTiles[index] = staticTileIndex;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public void fillCells(int col, int row, int numCols, int numRows, int index) {
      synchronized (this) {
         if (numCols >= 0 && numRows >= 0) {
            if (row >= 0 && col >= 0 && col + numCols <= this.cols && row + numRows <= this.rows) {
               if (-index - 1 < this.numAnimatedTiles && index <= this.numStaticTiles) {
                  numRows += row;
                  numCols += col;

                  for (int j = row; j < numRows; j++) {
                     for (int i = col; i < numCols; i++) {
                        this.tiles[j][i] = index;
                     }
                  }
               } else {
                  throw new IndexOutOfBoundsException();
               }
            } else {
               throw new IndexOutOfBoundsException();
            }
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   @Override
   public final void paint(Graphics g) {
      synchronized (this) {
         if (this.isVisible()) {
            int i = this.getX();
            int j = this.getY();
            int k = this.getColumns();
            int l = this.getRows();
            int i1 = this.getCellWidth();
            int j1 = this.getCellHeight();
            g.getClipX();
            g.getClipY();
            g.getClipWidth();
            g.getClipHeight();
            int k1 = i;
            int l1 = this.img.getWidth() / i1;
            this.img.getHeight();

            for (int i2 = 0; i2 < l; j += j1) {
               i = k1;

               for (int j2 = 0; j2 < k; i += i1) {
                  int k2;
                  if ((k2 = this.getCell(j2, i2)) < 0) {
                     k2 = this.getAnimatedTile(k2);
                  }

                  if (k2 != 0) {
                     int l2 = i1 * (--k2 % l1);
                     k2 = k2 / l1 * j1;
                     g.drawRegion(this.img, l2, k2, i1, j1, 0, i, j, 20);
                  }

                  j2++;
               }

               i2++;
            }
         }
      }
   }

   public final int getColumns() {
      return this.cols;
   }

   public final int getCellWidth() {
      return this.tileWidth;
   }

   public int getCell(int col, int row) {
      return this.tiles[row][col];
   }

   public int createAnimatedTile(int staticTileIndex) {
      synchronized (this) {
         if (staticTileIndex >= 0 && staticTileIndex <= this.numStaticTiles) {
            if (this.numAnimatedTiles == this.animatedTiles.length) {
               int[] aint = new int[this.numAnimatedTiles + 6];
               System.arraycopy(this.animatedTiles, 0, aint, 0, this.numAnimatedTiles);
               this.animatedTiles = aint;
            }

            this.animatedTiles[this.numAnimatedTiles] = staticTileIndex;
            this.numAnimatedTiles++;
            return -this.numAnimatedTiles;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public void setCell(int col, int row, int index) {
      synchronized (this) {
         if (-index - 1 < this.numAnimatedTiles && index <= this.numStaticTiles) {
            this.tiles[row][col] = index;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public void setStaticTileSet(Image image, int newTileWidth, int newTileHeight) {
      synchronized (this) {
         if (this.img == null) {
            throw new NullPointerException();
         }

         if (newTileHeight > 0 && newTileWidth > 0) {
            if (this.img.getWidth() % newTileWidth == 0 && this.img.getHeight() % newTileHeight == 0) {
               int i = this.img.getWidth() / this.getCellWidth() * (this.img.getHeight() / this.getCellHeight());
               int j = this.cols * newTileWidth;
               int k = this.rows * newTileHeight;
               this.setSize(j, k);
               this.img = this.img;
               this.tileWidth = newTileWidth;
               this.tileHeight = newTileHeight;
               if (i >= this.numStaticTiles) {
                  this.numStaticTiles = i;
               } else {
                  this.numStaticTiles = i;
                  this.animatedTiles = new int[5];
                  this.numAnimatedTiles = 0;
                  this.fillCells(0, 0, this.getColumns(), this.getRows(), 0);
               }
            } else {
               throw new IllegalArgumentException();
            }
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public int getAnimatedTile(int index) {
      synchronized (this) {
         if ((index = -index - 1) >= 0 && index < this.numAnimatedTiles) {
            return this.animatedTiles[index];
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public final int getRows() {
      return this.rows;
   }

   public final int getCellHeight() {
      return this.tileHeight;
   }

   public TiledLayer(int columnCount, int rowCount, Image image, int cellWidth, int cellHeight) {
      super(0, 0, columnCount * cellWidth, rowCount * cellHeight, true);
      if (image == null) {
         throw new NullPointerException();
      }

      if (columnCount > 0 && rowCount > 0 && cellHeight > 0 && cellWidth > 0) {
         if (image.getWidth() % cellWidth == 0 && image.getHeight() % cellHeight == 0) {
            this.img = image;
            this.cols = columnCount;
            this.rows = rowCount;
            this.tileWidth = cellWidth;
            this.tileHeight = cellHeight;
            this.numStaticTiles = image.getWidth() / cellWidth * (image.getHeight() / cellHeight);
            this.tiles = new int[rowCount][columnCount];
            this.animatedTiles = new int[5];
            this.numAnimatedTiles = 0;
         } else {
            throw new IllegalArgumentException();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }
}
