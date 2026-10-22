package nro.ui;

import nro.GameCanvas;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.mod.auto.AutoOnOff;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.model.InfoItem;
import nro.screen.CrackBallScr;
import nro.screen.GameScr;
import nro.util.Res;
import nro.util.StaticObj;

public final class InfoMe {
   public int[][] charId = new int[3][];
   public Info info = new Info();
   public boolean isUpdate = true;
   public int cmtoX;
   public int cmy;
   public int f;
   public Command cmdChat;
   public int cmdy;
   public int cmx;
   public int cmdx;
   public int timeDelay;
   public int playerID;
   public int dir;
   public int cmvx;
   public int cmtoY;
   public boolean isDone;
   public int tF;
   public int cmvy;

   public final void paint(mGraphics g) {
      if ((!this.equals(GameScr.info2) || !GameScr.gI().isVS())
         && (!this.equals(GameScr.info2) || GameScr.gI().popUpYesNo == null)
         && GameScr.isPaint
         && (GameCanvas.currentScreen == GameScr.gI() || GameCanvas.currentScreen == CrackBallScr.getInstance())
         && ChatPopup.serverChatPopUp == null
         && this.isUpdate
         && !Char.ischangingMap
         && (!GameCanvas.panel.isShow || !this.equals(GameScr.info2))) {
         g.translate(-g.getTranslateX(), -g.getTranslateY());
         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         if (this.info != null) {
            this.info.paint(g, this.cmx, this.cmy, this.dir);
         }

         if (this.info.info != null && this.info.info.charInfo == null && this.charId != null) {
            SmallImage.drawSmallImage(
               g,
               this.charId[Char.myCharz().cgender][this.f],
               this.cmx,
               this.cmy + 3 + (GameCanvas.gameTick % 10 > 5 ? 1 : 0),
               this.dir == 1 ? 0 : 2,
               StaticObj.VCENTER_HCENTER
            );
         }

         g.translate(-g.getTranslateX(), -g.getTranslateY());
      }
   }

   public InfoMe() {
      for (int i = 0; i < this.charId.length; i++) {
         this.charId[i] = new int[3];
      }
   }

   public final void addInfo(String s, int Type) {
      if (!s.startsWith("Chưa thể chuyển")) {
         if (s.indexOf("khu vực này") != -1) {
            XMap.finish();
         }

         AutoOnOff.checkMaintenanceNotice(s);
         s = Res.changeString(s);
         if (this.info.infoWaitToShow.size() <= 0 || !s.equals(((InfoItem)this.info.infoWaitToShow.lastElement()).s)) {
            if (this.info.infoWaitToShow.size() > 10) {
               for (int i = 0; i < 5; i++) {
                  this.info.infoWaitToShow.removeElementAt(0);
               }
            }

            this.info.addInfo(s, Type, (Char)null, false);
            if (this.info.infoWaitToShow.size() == 1) {
               this.cmy = 0;
               this.cmx = Char.myCharz().cx - GameScr.cmx + (Char.myCharz().cdir == 1 ? -20 : 20);
            }

            this.isDone = false;
         }
      }
   }

   public final void addInfoWithChar(String s, Char c, boolean isChatServer) {
      this.playerID = c.charID;
      this.info.addInfo(s, 3, c, isChatServer);
      this.isDone = false;
   }

   public final void update() {
      if (this.info != null && this.info.infoWaitToShow != null && this.info.infoWaitToShow.size() == 0 && this.cmy != -40) {
         this.info.timeW--;
         if (this.info.timeW <= 0) {
            this.cmy = -40;
            this.info.time = 0;
            this.info.infoWaitToShow.removeAllElements();
            this.info.says = null;
            this.info.timeW = 200;
         }
      }

      if ((!this.equals(GameScr.info2) || GameScr.gI().popUpYesNo == null) && this.isUpdate) {
         if (this.cmy != this.cmtoY) {
            this.cmvy = this.cmtoY - this.cmy << 2;
            this.cmdy = this.cmdy + this.cmvy;
            this.cmy = this.cmy + (this.cmdy >> 4);
            this.cmdy &= 15;
         }

         if (this.cmx != this.cmtoX) {
            this.cmvx = this.cmtoX - this.cmx << 2;
            this.cmdx = this.cmdx + this.cmvx;
            this.cmx = this.cmx + (this.cmdx >> 4);
            this.cmdx &= 15;
         }

         this.tF++;
         if (this.tF == 5) {
            this.tF = 0;
            if (this.f == 0) {
               this.f = 1;
            } else {
               this.f = 0;
            }
         }

         if (this.info != null && (this.info == null || this.info.info != null)) {
            if (!this.isDone) {
               if (this.timeDelay > 0) {
                  this.timeDelay--;
                  if (this.timeDelay == 0) {
                     GameCanvas.panel.setTypeMessage();
                     GameCanvas.panel.show();
                  }
               }

               if (GameCanvas.gameTick % 3 == 0) {
                  if (Char.myCharz().cdir == 1) {
                     this.cmtoX = Char.myCharz().cx - 20 - GameScr.cmx;
                  }

                  if (Char.myCharz().cdir == -1) {
                     this.cmtoX = Char.myCharz().cx + 20 - GameScr.cmx;
                  }

                  if (this.cmtoX <= 24) {
                     this.cmtoX = this.cmtoX + this.info.sayWidth / 2;
                  }

                  if (this.cmtoX >= GameCanvas.w - 24) {
                     this.cmtoX = this.cmtoX - this.info.sayWidth / 2;
                  }

                  this.cmtoY = Char.myCharz().cy - 40 - GameScr.cmy;
                  if (this.info.says != null && this.cmtoY < (this.info.says.length + 1) * 12 + 10) {
                     this.cmtoY = (this.info.says.length + 1) * 12 + 10;
                  }

                  if (this.info.info.charInfo != null) {
                     if (GameCanvas.w - 50 > 155 + this.info.W) {
                        this.cmtoX = GameCanvas.w - 60 - this.info.W / 2;
                        this.cmtoY = this.info.H + 10;
                     } else {
                        this.cmtoX = GameCanvas.w - 20 - this.info.W / 2;
                        this.cmtoY = 45 + this.info.H;
                        if (GameCanvas.w > GameCanvas.h || GameCanvas.w < 220) {
                           this.cmtoX = GameCanvas.w - 20 - this.info.W / 2;
                           this.cmtoY = this.info.H + 10;
                        }
                     }
                  }
               }

               if (this.cmx > Char.myCharz().cx - GameScr.cmx) {
                  this.dir = -1;
               } else {
                  this.dir = 1;
               }
            }

            if (this.info.info != null) {
               if (this.info.infoWaitToShow.size() > 1) {
                  if (this.info.info.timeCount == 0) {
                     this.info.time++;
                     if (this.info.time >= this.info.info.speed) {
                        this.info.time = 0;
                        this.info.infoWaitToShow.removeElementAt(0);
                        InfoItem infoitem = (InfoItem)this.info.infoWaitToShow.firstElement();
                        this.info.info = infoitem;
                        this.info.setInfo();
                        return;
                     }
                  } else {
                     this.info.info.curr = System.currentTimeMillis();
                     if (this.info.info.curr - this.info.info.last >= 1000L) {
                        this.info.info.last = System.currentTimeMillis();
                        this.info.info.timeCount--;
                     }

                     if (this.info.info.timeCount == 0) {
                        this.info.infoWaitToShow.removeElementAt(0);
                        if (this.info.infoWaitToShow.size() == 0) {
                           return;
                        }

                        InfoItem infoitem1 = (InfoItem)this.info.infoWaitToShow.firstElement();
                        this.info.info = infoitem1;
                        this.info.setInfo();
                        return;
                     }
                  }
               } else if (this.info.infoWaitToShow.size() == 1) {
                  if (this.info.info.timeCount == 0) {
                     this.info.time++;
                     if (this.info.time >= this.info.info.speed) {
                        this.isDone = true;
                     }

                     if (this.info.time == this.info.info.speed) {
                        this.cmtoY = -40;
                        this.cmtoX = Char.myCharz().cx - GameScr.cmx + (Char.myCharz().cdir == 1 ? -20 : 20);
                     }

                     if (this.info.time >= this.info.info.speed + 20) {
                        this.info.time = 0;
                        this.info.infoWaitToShow.removeAllElements();
                        this.info.says = null;
                        this.info.timeW = 200;
                        return;
                     }
                  } else {
                     this.info.info.curr = System.currentTimeMillis();
                     if (this.info.info.curr - this.info.info.last >= 1000L) {
                        this.info.info.last = System.currentTimeMillis();
                        this.info.info.timeCount--;
                     }

                     if (this.info.info.timeCount == 0) {
                        this.isDone = true;
                        this.cmtoY = -40;
                        this.cmtoX = Char.myCharz().cx - GameScr.cmx + (Char.myCharz().cdir == 1 ? -20 : 20);
                        this.info.time = 0;
                        this.info.infoWaitToShow.removeAllElements();
                        this.info.says = null;
                        this.cmdChat = null;
                     }
                  }
               }
            }
         }
      }
   }
}
