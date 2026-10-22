package nro.screen;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.Position;
import nro.model.Char;
import nro.model.ItemOption;
import nro.model.Mob;
import nro.ui.ChatPopup;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mResources;

public final class Info_RadaScr {
   public int[] frames = new int[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1};
   public int frameIndex = 0;
   public MyVector vEffect = new MyVector("");
   public byte level;
   public Mob mobInfo;
   public ChatPopup cp;
   public String info;
   public int id;
   public long timeRequest;
   public byte rank;
   public Char charInfo;
   public byte maxAmount;
   public String name;
   public int idIcon;
   public byte isUse;
   public byte amount;
   public ItemOption[] itemOption;
   public byte type;
   public int no;

   public final void SetAmount(byte newAmount, byte max_amount) {
      this.amount = newAmount;
      this.maxAmount = max_amount;
   }

   public final void addItemDetail() {
      this.cp = new ChatPopup();
      String s = "";
      s = s + "\n|6|" + this.info;
      s = s + "\n--";
      if (this.itemOption != null) {
         int i = 0;

         while (true) {
            int j = 0;

            for (int k = 0; k < this.itemOption.length; k++) {
               if (!this.itemOption[k].getOptionString().equals("") && i == this.itemOption[k].activeCard) {
                  j++;
                  break;
               }
            }

            if (j == 0) {
               break;
            }

            if (i == 0) {
               s = s + "\n|6|2|--" + mResources.unlock + "--";
            } else {
               s = s + "\n|6|2|--" + mResources.equip + " Lv." + i + "--";
            }

            for (int l = 0; l < this.itemOption.length; l++) {
               String s1;
               if (!(s1 = this.itemOption[l].getOptionString()).equals("") && i == this.itemOption[l].activeCard) {
                  String s2 = "1";
                  if (this.level == 0) {
                     s2 = "2";
                  } else if (this.itemOption[l].activeCard != 0) {
                     if (this.isUse == 0) {
                        s2 = "2";
                     } else if (this.level < this.itemOption[l].activeCard) {
                        s2 = "2";
                     }
                  }

                  s = s + "\n|" + s2 + "|1|" + s1;
               }
            }

            if (j != 0) {
               i++;
            }
         }
      }

      ChatPopup chatpopup = this.cp;
      this.cp.sayWidth = RadarScr.wText;
      chatpopup.cx = RadarScr.xText;
      chatpopup.says = mFont.tahoma_7.splitFontArray(s, chatpopup.sayWidth - 8);
      chatpopup.delay = 10000000;
      chatpopup.c = null;
      chatpopup.ch = chatpopup.says.length * 12;
      chatpopup.cy = RadarScr.yText;
      chatpopup.strY = 10;
      chatpopup.lim = chatpopup.ch - RadarScr.hText;
      if (chatpopup.lim < 0) {
         chatpopup.lim = 0;
      }
   }

   public final void setLevel(byte newLevel) {
      this.level = newLevel;
      this.addItemDetail();
   }

   public static Info_RadaScr GetInfo(MyVector vec, int infoId) {
      if (vec != null) {
         for (int i = 0; i < vec.size(); i++) {
            Info_RadaScr info_radascr;
            if ((info_radascr = (Info_RadaScr)vec.elementAt(i)) != null && info_radascr.id == infoId) {
               return info_radascr;
            }
         }
      }

      return null;
   }

   public final void paintEffect(mGraphics g, int x, int y) {
      Info_RadaScr info_radascr = this;
      if (this.amount == this.maxAmount && this.vEffect.size() == 0) {
         int i = Res.random(1, 5);

         for (int j = 0; j < i; j++) {
            Position position;
            (position = new Position()).x = Res.random(5, 25);
            position.y = Res.random(5, 25);
            position.delay = j * Res.random(0, 8);
            position.count = 0;
            position.frame = -1;
            info_radascr.vEffect.addElement(position);
         }
      }

      for (int k = 0; k < this.vEffect.size(); k++) {
         Position position1;
         if ((position1 = (Position)this.vEffect.elementAt(k)) != null) {
            if (position1.count < position1.delay) {
               position1.count++;
            }

            if (position1.count >= position1.delay) {
               position1.frame = GameCanvas.gameTick / 3 % (RadarScr.fraImgSmall.nFrame + 1);
               if (position1.frame >= RadarScr.fraImgSmall.nFrame) {
                  this.vEffect.removeElementAt(k);
                  k--;
               } else {
                  RadarScr.fraImgSmall.drawFrame(position1.frame, x + position1.x, y + position1.y, 0, 3, g);
               }
            }
         }
      }
   }

   public final void setUse(byte useState) {
      this.isUse = useState;
      this.addItemDetail();
   }
}
