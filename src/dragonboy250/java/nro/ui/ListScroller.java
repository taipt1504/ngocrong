package nro.ui;

import nro.GameCanvas;
import nro.util.Res;

public final class ListScroller {
   public int[] pointerDownLastY = new int[3];
   public int xPos;
   public int yPos;
   public int width;
   public int height;
   public int cmyLim;
   public int cmy;
   public int pointerDownFirstY;
   public int cmdy;
   public int cmtoY;
   public int cmRun;
   public int selected;
   public int pointerDownTime;
   public boolean isDownWhenRunning;
   public int cmvy;
   public boolean pointerIsDowning;

   public ListScroller(int x, int y, int w, int h, int nItem, int itemSize, int itemPerLine, boolean isStyleUpDown) {
      this.xPos = x;
      this.yPos = y;
      this.width = w;
      this.height = h;
      this.cmyLim = 0;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }
   }

   public ListScroller() {
   }

   public final void updateKey() {
      if (this.cmyLim > 0) {
         if (GameCanvas.isPointerDown) {
            if (!this.pointerIsDowning && GameCanvas.isPointerHoldInRect(this.xPos, this.yPos, this.width, this.height)) {
               for (int k = 0; k < this.pointerDownLastY.length; k++) {
                  this.pointerDownLastY[k] = GameCanvas.py;
               }

               this.pointerDownFirstY = GameCanvas.py;
               this.pointerIsDowning = true;
               this.isDownWhenRunning = this.cmRun != 0;
               this.cmRun = 0;
            } else if (this.pointerIsDowning) {
               this.pointerDownTime++;
               if (this.pointerDownTime > 5 && this.pointerDownFirstY == GameCanvas.py && !this.isDownWhenRunning) {
                  this.pointerDownFirstY = -1000;
               }

               int i;
               if ((i = GameCanvas.py - this.pointerDownLastY[0]) != 0 && this.selected != -1) {
                  this.selected = -1;
               }

               for (int j = this.pointerDownLastY.length - 1; j > 0; j--) {
                  this.pointerDownLastY[j] = this.pointerDownLastY[j - 1];
               }

               this.pointerDownLastY[0] = GameCanvas.py;
               this.cmtoY -= i;
               if (this.cmtoY < 0) {
                  this.cmtoY = 0;
               }

               if (this.cmtoY > this.cmyLim) {
                  this.cmtoY = this.cmyLim;
               }

               if (this.cmy < 0 || this.cmy > this.cmyLim) {
                  i /= 2;
               }

               this.cmy -= i;
            }
         }

         if (GameCanvas.isPointerClick && this.pointerIsDowning) {
            int l = GameCanvas.py - this.pointerDownLastY[0];
            GameCanvas.isPointerClick = false;
            if (Res.abs(l) < 20 && Res.abs(GameCanvas.py - this.pointerDownFirstY) < 20 && !this.isDownWhenRunning && GameCanvas.isPointerSelect) {
               this.cmRun = 0;
               this.cmtoY = this.cmy;
               this.pointerDownFirstY = -1000;
               this.pointerDownTime = 0;
            } else if (this.selected != -1 && this.pointerDownTime > 5) {
               this.pointerDownTime = 0;
            } else if (this.selected == -1 && !this.isDownWhenRunning) {
               if (this.cmy < 0) {
                  this.cmtoY = 0;
               } else if (this.cmy > this.cmyLim) {
                  this.cmtoY = this.cmyLim;
               } else {
                  int i1;
                  byte b0;
                  if ((
                        i1 = GameCanvas.py
                           - this.pointerDownLastY[0]
                           + (this.pointerDownLastY[0] - this.pointerDownLastY[1])
                           + (this.pointerDownLastY[1] - this.pointerDownLastY[2])
                     )
                     > 10) {
                     b0 = 10;
                  } else if (i1 < -10) {
                     b0 = -10;
                  } else {
                     b0 = 0;
                  }

                  this.cmRun = -b0 * 100;
               }
            }

            this.pointerIsDowning = false;
            this.pointerDownTime = 0;
            GameCanvas.isPointerClick = false;
         }

         if (this.cmy <= 0) {
            this.cmy = 0;
         }

         if (this.cmy >= this.cmyLim) {
            this.cmy = this.cmyLim;
         }
      }
   }

   public final void updateCamera() {
      if (this.cmRun != 0 && !this.pointerIsDowning) {
         this.cmtoY = this.cmtoY + this.cmRun / 100;
         if (this.cmtoY < 0) {
            this.cmtoY = 0;
         } else if (this.cmtoY > this.cmyLim) {
            this.cmtoY = this.cmyLim;
         } else {
            this.cmy = this.cmtoY;
         }

         this.cmRun = this.cmRun * 9 / 10;
         if (this.cmRun < 100 && this.cmRun > -100) {
            this.cmRun = 0;
         }
      }

      if (this.cmy != this.cmtoY && !this.pointerIsDowning) {
         this.cmvy = this.cmtoY - this.cmy << 2;
         this.cmdy = this.cmdy + this.cmvy;
         this.cmy = this.cmy + (this.cmdy >> 4);
         this.cmdy &= 15;
      }
   }
}
