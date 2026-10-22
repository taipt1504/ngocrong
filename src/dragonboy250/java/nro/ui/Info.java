package nro.ui;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.model.InfoItem;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mResources;
import nro.util.mSystem;

public final class Info implements IActionListener {
   public static Image gocnhon = mSystem.load("/mainImage/myTexture2dgocnhon.png");
   public MyVector infoWaitToShow = new MyVector("infoWaitToShow");
   public int sayWidth = 100;
   public boolean unusedFlag = false;
   public int H;
   public int time;
   public String[] says;
   public int timeW;
   public int W;
   public int anchorX;
   public int anchorY;
   public int offsetY;
   public InfoItem info;
   public int type;
   public int X;
   public int Y;

   public final void update() {
      if (this.infoWaitToShow.size() != 0 && this.info.timeCount == 0) {
         this.time++;
         if (this.time >= this.info.speed) {
            this.time = 0;
            this.infoWaitToShow.removeElementAt(0);
            if (this.infoWaitToShow.size() == 0) {
               return;
            }

            InfoItem infoitem = (InfoItem)this.infoWaitToShow.firstElement();
            this.info = infoitem;
            this.setInfo();
         }
      }
   }

   public final void setInfo() {
      this.sayWidth = 100;
      if (GameCanvas.w == 128) {
         this.sayWidth = 128;
      }

      int i;
      if (this.info.charInfo != null) {
         this.says = new String[]{this.info.s};
         if (mGraphics.zoomLevel == 1) {
            i = this.says.length;
         } else {
            i = mFont.tahoma_7_whiteSmall.splitFontArray(this.info.s, 120).length;
         }
      } else {
         this.says = mFont.tahoma_7.splitFontArray(this.info.s, this.sayWidth - 10);
         i = this.says.length;
      }

      this.offsetY = 7;
      this.X = this.anchorX - this.sayWidth / 2 - 1;
      this.Y = this.anchorY - 15 + this.offsetY - i * 12 - 15;
      this.W = this.sayWidth + 2 + (this.info.charInfo != null ? 30 : 0);
      this.H = (i + 1) * 12 + 1 + (this.info.charInfo != null ? 5 : 0);
   }

   public final void addInfo(String s, int Type, Char cInfo, boolean isChatServer) {
      this.type = Type;
      if (this.infoWaitToShow.size() > 10) {
         this.infoWaitToShow.removeElementAt(0);
      }

      if (this.infoWaitToShow.size() > 0) {
         s.equals(((InfoItem)this.infoWaitToShow.lastElement()).s);
      }

      InfoItem infoitem = new InfoItem(s);
      if (this.type == 0) {
         infoitem.speed = s.length();
      }

      if (infoitem.speed < 70) {
         infoitem.speed = 70;
      }

      if (this.type == 1) {
         infoitem.speed = 10000000;
      }

      if (this.type == 3) {
         infoitem.speed = 300;
         infoitem.last = mSystem.currentTimeMillis();
         infoitem.timeCount = s.length();
         if (infoitem.timeCount < 15) {
            infoitem.timeCount = 15;
         }

         if (infoitem.timeCount > 100) {
            infoitem.timeCount = 100;
         }

         infoitem.maxTime = infoitem.timeCount;
      }

      if (cInfo != null) {
         infoitem.charInfo = cInfo;
         infoitem.isChatServer = isChatServer;
         GameCanvas.panel.addChatMessage(infoitem);
         if (GameCanvas.isTouch && GameCanvas.panel.isViewChatServer) {
            GameScr.info2.cmdChat = new Command(mResources.chat, this, 1000, infoitem);
         }
      }

      if (cInfo != null && GameCanvas.panel.isViewChatServer || cInfo == null) {
         this.infoWaitToShow.addElement(infoitem);
      }

      if (this.infoWaitToShow.size() == 1) {
         this.info = (InfoItem)this.infoWaitToShow.firstElement();
         this.setInfo();
      }

      if (GameCanvas.isTouch && cInfo != null && GameCanvas.panel.isViewChatServer && GameCanvas.w - 50 > 155 + this.W) {
         GameScr.info2.cmdChat.x = GameCanvas.w - this.W - 50;
         GameScr.info2.cmdChat.y = 35;
      }
   }

   public final void paint(mGraphics g, int x, int y, int dir) {
      if (this.infoWaitToShow.size() != 0) {
         g.translate(x, y);
         if (this.says != null && this.says.length != 0 && this.type != 1) {
            int i = mGraphics.zoomLevel == 1 ? 0 : 10;
            if (this.info.charInfo == null) {
               PopUp.paintPopUp(g, this.X, this.Y, this.W, this.H, 16777215, false);
            } else {
               mSystem.paintBlackStrip(g, this.X - 23, this.Y - i / 2, this.W + 15);
            }

            if (this.info.charInfo == null) {
               g.drawRegion(gocnhon, 0, 0, 9, 8, dir == 1 ? 0 : 2, this.anchorX - 3 + (dir == 1 ? -15 : 20), this.anchorY - 20 + this.offsetY + 2, 17);
            }

            dir = -1;

            for (int j = 0; j < this.says.length; j++) {
               mFont mfont = mFont.tahoma_7;
               String s = this.says[j];
               int k;
               if (this.says[j].startsWith("|")) {
                  String[] astring;
                  if ((astring = Res.split(this.says[j], "|", 0)).length == 3) {
                     s = astring[2];
                  }

                  if (astring.length == 4) {
                     s = astring[3];
                     Integer.parseInt(astring[2]);
                  }

                  dir = k = Integer.parseInt(astring[1]);
               } else {
                  k = dir;
               }

               switch (k) {
                  case -1:
                     mfont = mFont.tahoma_7;
                     break;
                  case 0:
                     mfont = mFont.tahoma_7b_dark;
                     break;
                  case 1:
                     mfont = mFont.tahoma_7b_green;
                     break;
                  case 2:
                     mfont = mFont.tahoma_7b_blue;
                     break;
                  case 3:
                     mfont = mFont.tahoma_7_red;
                     break;
                  case 4:
                     mfont = mFont.tahoma_7_green;
                     break;
                  case 5:
                     mfont = mFont.tahoma_7_blue;
                  case 6:
                  default:
                     break;
                  case 7:
                     mfont = mFont.tahoma_7b_red;
               }

               if (this.info.charInfo == null) {
                  mfont.drawString(g, s, this.anchorX, this.anchorY - 15 + this.offsetY + j * 12 - this.says.length * 12 - 9, 2);
               } else {
                  k = this.X - 23;
                  int k1 = this.Y - i / 2;
                  int l = mSystem.clientType == 1 ? this.W + 28 : this.W + 25;
                  int i1 = this.H + (GameCanvas.isTouch ? 0 : 14) + i;
                  g.setColor(4465169);
                  g.fillRect(k, k1 + i1, l, 2);
                  if ((l = this.info.timeCount * l / this.info.maxTime) < 0) {
                     l = 0;
                  }

                  g.setColor(43758);
                  g.fillRect(k, k1 + i1, l, 2);
                  if (this.info.timeCount == 0) {
                     return;
                  }

                  this.info.charInfo.paintHeadWithXY(g, this.X + 5, this.Y + this.H / 2, 0);
                  if (mGraphics.zoomLevel == 1) {
                     (this.info.isChatServer ? mFont.tahoma_7_yellowSmall : mFont.tahoma_7b_greenSmall)
                        .drawString(g, this.info.charInfo.cName, this.X + 12, this.Y + 3, 0);
                  } else {
                     (this.info.isChatServer ? mFont.tahoma_7_yellowSmall : mFont.tahoma_7b_greenSmall)
                        .drawString(g, this.info.charInfo.cName, this.X + 12, this.Y - 3, 0);
                  }

                  if (!GameCanvas.isTouch) {
                     if (!TField.isQwerty) {
                        mFont.tahoma_7b_green2Small.drawString(g, "Nhấn # để chat", this.X + this.W / 2 + 10, this.Y + this.H, 2);
                     } else {
                        mFont.tahoma_7b_green2Small.drawString(g, "Nhấn Y để chat", this.X + this.W / 2 + 10, this.Y + this.H, 2);
                     }
                  }

                  if (mGraphics.zoomLevel == 1) {
                     TextInfo.paint(g, s, this.X + 14, this.Y + this.H / 2 + 2, this.W - 16, this.H, mFont.tahoma_7_whiteSmall);
                  } else {
                     String[] astring1 = mFont.tahoma_7_whiteSmall.splitFontArray(s, 120);

                     for (int j1 = 0; j1 < astring1.length; j1++) {
                        mFont.tahoma_7_whiteSmall.drawString(g, astring1[j1], this.X + 12, this.Y + 12 + j1 * 12 - 3, 0);
                     }

                     GameCanvas.resetTrans(g);
                  }
               }
            }
         }

         g.translate(-x, -y);
      }
   }

   public final void perform(int idAction, Object p) {
      if (idAction == 1000) {
         ChatTextField chattextfield = ChatTextField.gI();
         GameScr.gI();
         chattextfield.startChat(mResources.chat_player);
      }
   }

   public final void hide() {
      this.says = null;
      this.infoWaitToShow.removeAllElements();
   }
}
