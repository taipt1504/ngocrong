package nro.ui;

import nro.GameCanvas;
import nro.util.Res;

public final class Scroll {
   public int[] pointerDownLastX = new int[3];
   public boolean styleUPDOWN = true;
   public int cmxLim;
   public int cmRun;
   public boolean pointerIsDowning;
   public int cmtoY;
   public int cmvy;
   public int cmvx;
   public int yPos;
   public int cmdy;
   public int selectedItem;
   public int height;
   public int pointerDownFirstX;
   public int cmx;
   public int cmtoX;
   public int cmdx;
   public int cmyLim;
   public int cmy;
   public int pointerDownTime;
   public boolean isDownWhenRunning;
   public int itemPerLine;
   public int itemSize;
   public int xPos;
   public int width;

   public final void setStyle(int nItem, int ITEM_SIZE, int x, int y, int w, int h, boolean isStyleUpDown, int ITEM_PER_LINE) {
      this.xPos = x;
      this.yPos = y;
      this.itemSize = ITEM_SIZE;
      this.width = w;
      this.height = h;
      this.styleUPDOWN = true;
      this.itemPerLine = 1;
      x = nItem;
      this.cmyLim = x * ITEM_SIZE - h;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      if (this.cmxLim < 0) {
         this.cmxLim = 0;
      }
   }

   public final void moveTo(int to) {
      if (this.styleUPDOWN) {
         to -= (this.height - this.itemSize) / 2;
         this.cmtoY = to;
         if (this.cmtoY < 0) {
            this.cmtoY = 0;
         }

         if (this.cmtoY > this.cmyLim) {
            this.cmtoY = this.cmyLim;
            return;
         }
      } else {
         to -= (this.width - this.itemSize) / 2;
         this.cmtoX = to;
         if (this.cmtoX < 0) {
            this.cmtoX = 0;
         }

         if (this.cmtoX > this.cmxLim) {
            this.cmtoX = this.cmxLim;
         }
      }
   }

   public final void updatecm() {
      if (this.cmRun != 0 && !this.pointerIsDowning) {
         if (this.styleUPDOWN) {
            this.cmtoY = this.cmtoY + this.cmRun / 100;
            if (this.cmtoY < 0) {
               this.cmtoY = 0;
            } else if (this.cmtoY > this.cmyLim) {
               this.cmtoY = this.cmyLim;
            } else {
               this.cmy = this.cmtoY;
            }
         } else {
            this.cmtoX = this.cmtoX + this.cmRun / 100;
            if (this.cmtoX < 0) {
               this.cmtoX = 0;
            } else if (this.cmtoX > this.cmxLim) {
               this.cmtoX = this.cmxLim;
            } else {
               this.cmx = this.cmtoX;
            }
         }

         this.cmRun = this.cmRun * 9 / 10;
         if (this.cmRun < 100 && this.cmRun > -100) {
            this.cmRun = 0;
         }
      }

      if (this.cmx != this.cmtoX && !this.pointerIsDowning) {
         this.cmvx = this.cmtoX - this.cmx << 2;
         this.cmdx = this.cmdx + this.cmvx;
         this.cmx = this.cmx + (this.cmdx >> 4);
         this.cmdx &= 15;
      }

      if (this.cmy != this.cmtoY && !this.pointerIsDowning) {
         this.cmvy = this.cmtoY - this.cmy << 2;
         this.cmdy = this.cmdy + this.cmvy;
         this.cmy = this.cmy + (this.cmdy >> 4);
         this.cmdy &= 15;
      }
   }

   public final ScrollResult updateKey() {
      if (this.styleUPDOWN) {
         int k1 = 0;
         Scroll scroll1 = this;
         int l1 = this.xPos;
         int i2 = this.yPos;
         int j2 = this.width;
         int l2 = this.height;
         if (GameCanvas.isPointerDown) {
            if (!this.pointerIsDowning && GameCanvas.isPointerHoldInRect(l1, i2, j2, l2)) {
               for (int j3 = 0; j3 < scroll1.pointerDownLastX.length; j3++) {
                  scroll1.pointerDownLastX[0] = GameCanvas.py;
               }

               scroll1.pointerDownFirstX = GameCanvas.py;
               scroll1.pointerIsDowning = true;
               scroll1.selectedItem = -1;
               scroll1.isDownWhenRunning = scroll1.cmRun != 0;
               scroll1.cmRun = 0;
            } else if (this.pointerIsDowning) {
               this.pointerDownTime++;
               if (this.pointerDownTime > 5 && this.pointerDownFirstX == GameCanvas.py && !this.isDownWhenRunning) {
                  this.pointerDownFirstX = -1000;
                  if (this.itemPerLine > 1) {
                     j2 = (this.cmtoY + GameCanvas.py - i2) / this.itemSize;
                     k1 = (this.cmtoX + GameCanvas.px - l1) / this.itemSize;
                     this.selectedItem = j2 * this.itemPerLine + k1;
                  } else {
                     this.selectedItem = (this.cmtoY + GameCanvas.py - i2) / this.itemSize;
                  }
               }

               if ((j2 = GameCanvas.py - this.pointerDownLastX[0]) != 0 && this.selectedItem != -1) {
                  this.selectedItem = -1;
               }

               for (int i3 = this.pointerDownLastX.length - 1; i3 > 0; i3--) {
                  scroll1.pointerDownLastX[i3] = scroll1.pointerDownLastX[i3 - 1];
               }

               scroll1.pointerDownLastX[0] = GameCanvas.py;
               scroll1.cmtoY -= j2;
               if (scroll1.cmtoY < 0) {
                  scroll1.cmtoY = 0;
               }

               if (scroll1.cmtoY > scroll1.cmyLim) {
                  scroll1.cmtoY = scroll1.cmyLim;
               }

               if (scroll1.cmy < 0 || scroll1.cmy > scroll1.cmyLim) {
                  j2 /= 2;
               }

               scroll1.cmy -= j2;
            }
         }

         boolean flag1 = false;
         if (GameCanvas.isPointerJustRelease && scroll1.pointerIsDowning) {
            k1 = GameCanvas.py - scroll1.pointerDownLastX[0];
            GameCanvas.isPointerJustRelease = false;
            if (Res.abs(k1) < 20 && Res.abs(GameCanvas.py - scroll1.pointerDownFirstX) < 20 && !scroll1.isDownWhenRunning) {
               scroll1.cmRun = 0;
               scroll1.cmtoY = scroll1.cmy;
               scroll1.pointerDownFirstX = -1000;
               if (scroll1.itemPerLine > 1) {
                  k1 = (scroll1.cmtoY + GameCanvas.py - i2) / scroll1.itemSize;
                  l1 = (scroll1.cmtoX + GameCanvas.px - l1) / scroll1.itemSize;
                  scroll1.selectedItem = k1 * scroll1.itemPerLine + l1;
               } else {
                  scroll1.selectedItem = (scroll1.cmtoY + GameCanvas.py - i2) / scroll1.itemSize;
               }

               scroll1.pointerDownTime = 0;
               flag1 = true;
            } else if (scroll1.selectedItem != -1 && scroll1.pointerDownTime > 5) {
               scroll1.pointerDownTime = 0;
               flag1 = true;
            } else if (scroll1.selectedItem == -1 && !scroll1.isDownWhenRunning) {
               if (scroll1.cmy < 0) {
                  scroll1.cmtoY = 0;
               } else if (scroll1.cmy > scroll1.cmyLim) {
                  scroll1.cmtoY = scroll1.cmyLim;
               } else {
                  byte b0;
                  if ((
                        k1 = GameCanvas.py
                           - scroll1.pointerDownLastX[0]
                           + (scroll1.pointerDownLastX[0] - scroll1.pointerDownLastX[1])
                           + (scroll1.pointerDownLastX[1] - scroll1.pointerDownLastX[2])
                     )
                     > 10) {
                     b0 = 10;
                  } else if (k1 < -10) {
                     b0 = -10;
                  } else {
                     b0 = 0;
                  }

                  scroll1.cmRun = -b0 * 100;
               }
            }

            scroll1.pointerIsDowning = false;
            scroll1.pointerDownTime = 0;
            GameCanvas.isPointerJustRelease = false;
         }

         ScrollResult scrollresult;
         (scrollresult = new ScrollResult()).selected = scroll1.selectedItem;
         scrollresult.isDowning = flag1;
         scrollresult.isFinish = scroll1.pointerIsDowning;
         return scrollresult;
      } else {
         Scroll scroll = this;
         int i = this.xPos;
         int j = this.yPos;
         int k = this.width;
         int l = this.height;
         if (GameCanvas.isPointerDown) {
            if (!this.pointerIsDowning && GameCanvas.isPointerHoldInRect(i, j, k, l)) {
               for (int k2 = 0; k2 < scroll.pointerDownLastX.length; k2++) {
                  scroll.pointerDownLastX[0] = GameCanvas.px;
               }

               scroll.pointerDownFirstX = GameCanvas.px;
               scroll.pointerIsDowning = true;
               scroll.selectedItem = -1;
               scroll.isDownWhenRunning = scroll.cmRun != 0;
               scroll.cmRun = 0;
            } else if (this.pointerIsDowning) {
               this.pointerDownTime++;
               if (this.pointerDownTime > 5 && this.pointerDownFirstX == GameCanvas.px && !this.isDownWhenRunning) {
                  this.pointerDownFirstX = -1000;
                  this.selectedItem = (this.cmtoX + GameCanvas.px - i) / this.itemSize;
               }

               int i1;
               if ((i1 = GameCanvas.px - this.pointerDownLastX[0]) != 0 && this.selectedItem != -1) {
                  this.selectedItem = -1;
               }

               for (int j1 = this.pointerDownLastX.length - 1; j1 > 0; j1--) {
                  scroll.pointerDownLastX[j1] = scroll.pointerDownLastX[j1 - 1];
               }

               scroll.pointerDownLastX[0] = GameCanvas.px;
               scroll.cmtoX -= i1;
               if (scroll.cmtoX < 0) {
                  scroll.cmtoX = 0;
               }

               if (scroll.cmtoX > scroll.cmxLim) {
                  scroll.cmtoX = scroll.cmxLim;
               }

               if (scroll.cmx < 0 || scroll.cmx > scroll.cmxLim) {
                  i1 /= 2;
               }

               scroll.cmx -= i1;
            }
         }

         boolean flag = false;
         if (GameCanvas.isPointerJustRelease && scroll.pointerIsDowning) {
            l = GameCanvas.px - scroll.pointerDownLastX[0];
            GameCanvas.isPointerJustRelease = false;
            if (Res.abs(l) < 20 && Res.abs(GameCanvas.px - scroll.pointerDownFirstX) < 20 && !scroll.isDownWhenRunning) {
               scroll.cmRun = 0;
               scroll.cmtoX = scroll.cmx;
               scroll.pointerDownFirstX = -1000;
               scroll.selectedItem = (scroll.cmtoX + GameCanvas.px - i) / scroll.itemSize;
               scroll.pointerDownTime = 0;
               flag = true;
            } else if (scroll.selectedItem != -1 && scroll.pointerDownTime > 5) {
               scroll.pointerDownTime = 0;
               flag = true;
            } else if (scroll.selectedItem == -1 && !scroll.isDownWhenRunning) {
               if (scroll.cmx < 0) {
                  scroll.cmtoX = 0;
               } else if (scroll.cmx > scroll.cmxLim) {
                  scroll.cmtoX = scroll.cmxLim;
               } else {
                  byte b1;
                  if ((
                        i = GameCanvas.px
                           - scroll.pointerDownLastX[0]
                           + (scroll.pointerDownLastX[0] - scroll.pointerDownLastX[1])
                           + (scroll.pointerDownLastX[1] - scroll.pointerDownLastX[2])
                     )
                     > 10) {
                     b1 = 10;
                  } else if (i < -10) {
                     b1 = -10;
                  } else {
                     b1 = 0;
                  }

                  scroll.cmRun = -b1 * 100;
               }
            }

            scroll.pointerIsDowning = false;
            scroll.pointerDownTime = 0;
            GameCanvas.isPointerJustRelease = false;
         }

         ScrollResult scrollresult1;
         (scrollresult1 = new ScrollResult()).selected = scroll.selectedItem;
         scrollresult1.isDowning = flag;
         scrollresult1.isFinish = scroll.pointerIsDowning;
         return scrollresult1;
      }
   }
}
