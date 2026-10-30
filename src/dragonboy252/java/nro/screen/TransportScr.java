package nro.screen;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.net.Controller;
import nro.net.Service;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.util.Res;
import nro.util.mResources;
import nro.util.mSystem;

public final class TransportScr extends mScreen implements IActionListener {
   public static Image ship = mSystem.load("/mainImage/myTexture2dfutherShip.png");
   public static Image taungam = mSystem.load("/mainImage/taungam.png");
   public static TransportScr instance;
   public int speed = 5;
   public int n = 20;
   public int[] posX = new int[this.n];
   public int[] posY = new int[this.n];
   public int[] posX2;
   public int[] posY2;
   public short time;
   public short maxTime;
   public boolean transNow;
   public long curr;
   public byte type;
   public long last;
   public boolean isSpeed;
   public int currSpeed;
   public int cmx;

   public TransportScr() {
      for (int i = 0; i < this.n; i++) {
         this.posX[i] = Res.random(0, GameCanvas.w);
         this.posY[i] = i * (GameCanvas.h / this.n);
      }

      this.posX2 = new int[this.n];
      this.posY2 = new int[this.n];

      for (int j = 0; j < this.n; j++) {
         this.posX2[j] = Res.random(0, GameCanvas.w);
         this.posY2[j] = j * (GameCanvas.h / this.n);
      }
   }

   public final void perform(int idAction, Object p) {
      if (idAction == 1) {
         GameCanvas.startYesNoDlg(mResources.confirmGoFuture, new Command(mResources.YES, this, 2, null), new Command(mResources.NO, this, 3, null));
      }

      if (idAction == 2 && Char.myCharz().checkLuong() > 0) {
         this.isSpeed = true;
         GameCanvas.endDlg();
         super.center = null;
      }

      if (idAction == 3) {
         GameCanvas.endDlg();
      }
   }

   public final void updateKey() {
      super.updateKey();
   }

   public static TransportScr gI() {
      if (instance == null) {
         instance = new TransportScr();
      }

      return instance;
   }

   public final void update() {
      if (this.type == 0) {
         if (!this.isSpeed) {
            this.currSpeed = GameCanvas.w / 2 * this.time / this.maxTime;
         }
      } else {
         this.currSpeed += 2;
      }

      Controller.isStopReadMessage = false;
      this.cmx = (((GameCanvas.w / 2 + this.cmx) / 2 + this.cmx) / 2 + this.cmx) / 2;
      if (this.type == 1) {
         this.cmx = 0;
      }

      for (int i = 0; i < this.n; i++) {
         int[] aint = this.posX;
         aint[i] -= this.speed / 2;
         if (this.posX[i] < -20) {
            this.posX[i] = GameCanvas.w;
         }
      }

      for (int j = 0; j < this.n; j++) {
         int[] aint1 = this.posX2;
         aint1[j] -= this.speed;
         if (this.posX2[j] < -20) {
            this.posX2[j] = GameCanvas.w;
         }
      }

      if (GameCanvas.gameTick % 3 == 0) {
         this.speed = this.speed + (this.isSpeed ? 2 : 1);
      }

      if (this.speed > (this.isSpeed ? 80 : 25)) {
         this.speed = this.isSpeed ? 80 : 25;
      }

      this.curr = System.currentTimeMillis();
      if (this.curr - this.last >= 1000L) {
         this.time++;
         this.last = this.curr;
      }

      if (this.isSpeed) {
         this.currSpeed += 3;
      }

      if (this.currSpeed >= GameCanvas.w / 2 + 30 && !this.transNow) {
         this.transNow = true;
         Service.gI().transportNow();
      }

      super.update();
   }

   public final void switchToMe() {
      this.isSpeed = false;
      this.transNow = false;
      if (Char.myCharz().checkLuong() > 0 && this.type == 0) {
         super.center = new Command(mResources.speedUp, this, 1, null);
      } else {
         super.center = null;
      }

      this.currSpeed = 0;
      super.switchToMe();
   }

   public final void paint(mGraphics g) {
      g.setColor(this.type == 0 ? 0 : 3056895);
      g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);

      for (int i = 0; i < this.n; i++) {
         g.setColor(this.type == 0 ? 14802654 : 11140863);
         g.fillRect(this.posX[i], this.posY[i], 10, 2);
      }

      if (this.type == 0) {
         g.drawRegion(ship, 0, 0, 72, 95, 7, this.cmx + this.currSpeed, GameCanvas.h / 2, 3);
      }

      if (this.type == 1) {
         g.drawRegion(taungam, 0, 0, 144, 79, 2, this.cmx + this.currSpeed, GameCanvas.h / 2, 3);
      }

      for (int j = 0; j < this.n; j++) {
         g.setColor(this.type == 0 ? 14935011 : 7536127);
         g.fillRect(this.posX2[j], this.posY2[j], 18, 3);
      }

      super.paint(g);
   }
}
