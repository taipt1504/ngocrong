package nro.ui;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.Effect2;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.model.InfoItem;
import nro.model.Npc;
import nro.screen.GameScr;
import nro.screen.mScreen;
import nro.util.Res;
import nro.util.StaticObj;
import nro.util.mSystem;

public final class ChatPopup extends Effect2 implements IActionListener {
   public static int numSlot = 7;
   public static ChatPopup serverChatPopUp;
   public static int cmyText;
   public static ChatPopup currChatPopup;
   public static boolean isHavePetNpc;
   public static long curr;
   public static int performDelay;
   public static String nextMultiChatPopUp;
   public static long last;
   public static Scroll scr;
   public static Npc nextChar;
   public int sayWidth = 100;
   public byte starSlot = 0;
   public byte maxStarSlot = 0;
   public boolean[] starCuongHoa = new boolean[20];
   public int nMaxslot_duoi = 0;
   public int nMaxslot_tren = 0;
   public int nStarSlotBottom = 0;
   public boolean isClip = false;
   public int pxx = 0;
   public int pressedY = 0;
   public Image imgStar;
   public int strY;
   public int delay;
   public int sayRun;
   public int cy;
   public int ch;
   public Command cmdMsg1;
   public Npc c;
   public String[] says;
   public int currentLine;
   public int lim;
   public Command cmdNextLine;
   public Command cmdMsg2;
   public int iconID;
   public String[] lines;
   public int cx;
   public int second;

   public static void addChatPopupMultiLine(String chat, int howLong, Npc npc) {
      GameScr.info1.addInfo(chat, 0);
   }

   public static void addNextPopUpMultiLine(String strNext, Npc next) {
      nextMultiChatPopUp = strNext;
      nextChar = next;
      if (currChatPopup == null) {
         addChatPopupMultiLine(nextMultiChatPopUp, 100000, nextChar);
         nextMultiChatPopUp = null;
         nextChar = null;
      }
   }

   public final void perform(int idAction, Object p) {
      if (idAction == 1000) {
         try {
            TaiptMidlet.instance.platformRequest((String)p);
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         TaiptMidlet.instance.notifyDestroyed();
         GameCanvas.endDlg();
      }

      if (idAction == 1001) {
         scr = null;
         Char.chatPopup = null;
         serverChatPopUp = null;
         GameScr.info1.isUpdate = true;
         Char.isLockKey = false;
         if (isHavePetNpc) {
            GameScr.info1.info.time = 0;
            GameScr.info1.info.info.speed = 10;
         }
      }

      if (idAction == 8000) {
         if (performDelay > 0) {
            return;
         }

         int i = currChatPopup.currentLine;
         if (++i >= currChatPopup.lines.length) {
            Char.chatPopup = null;
            currChatPopup = null;
            GameScr.info1.isUpdate = true;
            Char.isLockKey = false;
            if (nextMultiChatPopUp != null) {
               addChatPopupMultiLine(nextMultiChatPopUp, 100000, nextChar);
               nextMultiChatPopUp = null;
               nextChar = null;
               return;
            }

            if (isHavePetNpc) {
               GameScr.info1.info.time = 0;

               for (int j = 0; j < GameScr.info1.info.infoWaitToShow.size(); j++) {
                  if (((InfoItem)GameScr.info1.info.infoWaitToShow.elementAt(j)).speed == 10000000) {
                     ((InfoItem)GameScr.info1.info.infoWaitToShow.elementAt(j)).speed = 10;
                  }
               }
            }

            return;
         }

         ChatPopup chatpopup;
         (chatpopup = addChatPopup(currChatPopup.lines[i], currChatPopup.delay, currChatPopup.c)).currentLine = i;
         chatpopup.lines = currChatPopup.lines;
         chatpopup.cmdNextLine = currChatPopup.cmdNextLine;
         currChatPopup = chatpopup;
      }
   }

   public void doKeyText(int type) {
      if ((cmyText += type * 12) < 0) {
         cmyText = 0;
      }

      if (cmyText > this.lim) {
         cmyText = this.lim;
      }
   }

   public static ChatPopup addChatPopup(String chat, int howLong, Npc npc) {
      Res.outz("ADD POP");
      Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");
      performDelay = nro.hook.ui.UiWaits.CHAT_POPUP; // Control Manager: UI (client-ui.md)
      ChatPopup chatpopup;
      (chatpopup = new ChatPopup()).sayWidth = GameCanvas.w - 30 - (GameCanvas.menu.showMenu ? GameCanvas.menu.menuX : 0);
      if (chatpopup.sayWidth > 320) {
         chatpopup.sayWidth = 320;
      }

      if (chat.length() < 10) {
         chatpopup.sayWidth = 64;
      }

      if (GameCanvas.w == 128) {
         chatpopup.sayWidth = 128;
      }

      chatpopup.says = mFont.tahoma_7_red.splitFontArray(chat, chatpopup.sayWidth - 10);
      chatpopup.delay = howLong;
      chatpopup.c = npc;
      Char.chatPopup = chatpopup;
      chatpopup.ch = 15 - chatpopup.sayRun + chatpopup.says.length * 12 + 10;
      if (chatpopup.ch > GameCanvas.h - 80) {
         chatpopup.ch = GameCanvas.h - 80;
      }

      Effect2.vEffect2.addElement(chatpopup);
      isHavePetNpc = false;
      if (npc != null && npc.charID == 5) {
         isHavePetNpc = true;
         GameScr.info1.addInfo("", 1);
      }

      curr = last = mSystem.currentTimeMillis();
      return chatpopup;
   }

   public static void addBigMessage(String chat, int howLong, Npc npc) {
      String[] astring = new String[]{chat};
      if (npc.charID != 5 && GameScr.info1.isDone) {
         GameScr.info1.isUpdate = false;
      }

      Char.isLockKey = true;
      (serverChatPopUp = addChatPopup(astring[0], 100000, npc)).strY = 5;
      serverChatPopUp.cx = GameCanvas.w / 2 - serverChatPopUp.sayWidth / 2 - 1;
      serverChatPopUp.cy = GameCanvas.h - 20 - serverChatPopUp.ch;
      serverChatPopUp.currentLine = 0;
      serverChatPopUp.lines = astring;
      (scr = new Scroll())
         .setStyle(
            serverChatPopUp.says.length,
            12,
            serverChatPopUp.cx,
            serverChatPopUp.cy - serverChatPopUp.strY + 12,
            serverChatPopUp.sayWidth + 2,
            serverChatPopUp.ch - 25,
            true,
            1
         );
      SoundMn.gI();
   }

   public final void paintRada(mGraphics g, int offsetY) {
      int i = this.cx;
      int j = this.cy;
      int k = this.sayWidth;
      int l = g.getTranslateX();
      int i1 = g.getTranslateY();
      g.translate(0, -offsetY);
      if (i > 0 && j > 0 || GameCanvas.panel.isShow) {
         offsetY = -1;

         for (int j1 = 0; j1 < this.says.length; j1++) {
            if (this.says[j1].startsWith("--")) {
               g.setColor(16777215);
               g.fillRect(i + 10, this.cy + this.sayRun + j1 * 12 - 6, k - 20, 1);
            } else {
               mFont mfont = mFont.tahoma_7_white;
               int k1 = 2;
               String s = this.says[j1];
               int l1;
               if (this.says[j1].startsWith("|")) {
                  String[] astring;
                  if ((astring = Res.split(this.says[j1], "|", 0)).length == 3) {
                     s = astring[2];
                  }

                  if (astring.length == 4) {
                     s = astring[3];
                     k1 = Integer.parseInt(astring[2]);
                  }

                  offsetY = l1 = Integer.parseInt(astring[1]);
               } else {
                  l1 = offsetY;
               }

               switch (l1) {
                  case -1:
                     mfont = mFont.tahoma_7_white;
                     break;
                  case 0:
                     mfont = mFont.tahoma_7b_white;
                     break;
                  case 1:
                     mfont = mFont.tahoma_7b_green;
                     break;
                  case 2:
                     mfont = mFont.tahoma_7b_red;
               }

               if (this.says[j1].startsWith("<")) {
                  String[] astring1 = Res.split(Res.split(this.says[j1], "<", 0)[1], ">", 1);
                  if (this.second == 0) {
                     this.second = Integer.parseInt(astring1[1]);
                  } else if ((curr = mSystem.currentTimeMillis()) - last >= 1000L) {
                     last = curr;
                     this.second--;
                  }

                  s = this.second + " " + astring1[2];
                  mfont.drawString(g, s, this.cx + this.sayWidth / 2, this.cy + this.sayRun + j1 * 12 - this.strY, k1);
               } else {
                  if (k1 == 2) {
                     mfont.drawString(g, s, this.cx + this.sayWidth / 2, this.cy + this.sayRun + j1 * 12 - this.strY, k1);
                  }

                  if (k1 == 1) {
                     mfont.drawString(g, s, this.cx + this.sayWidth - 5, this.cy + this.sayRun + j1 * 12 - this.strY, k1);
                  }
               }
            }
         }

         GameCanvas.resetTrans(g);
         g.translate(l, i1);
      }
   }

   public final void paint(mGraphics g) {
      if (!GameScr.gI().activeRongThan || !GameScr.gI().isUseFreez) {
         GameCanvas.resetTrans(g);
         int i = this.cx;
         int j = this.cy;
         int k = this.sayWidth + 2;
         int l = this.ch;
         if (i > 0 && j > 0 || GameCanvas.panel.isShow) {
            if (this.c != null) {
               byte b0;
               if (GameCanvas.gameTick % 10 > 2) {
                  b0 = 0;
               } else {
                  b0 = 1;
               }

               SmallImage.drawSmallImage(g, this.c.avatar, this.cx + 14, this.cy + b0, 0, StaticObj.BOTTOM_LEFT);
            }

            if (this.iconID != 0) {
               byte b1;
               if (GameCanvas.gameTick % 10 > 2) {
                  b1 = 0;
               } else {
                  b1 = 1;
               }

               SmallImage.drawSmallImage(g, this.iconID, this.cx + k / 2, this.cy + this.ch - 15 + b1, 0, StaticObj.VCENTER_HCENTER);
            }

            PopUp.paintPopUp(g, i, j, k, l, 16777215, false);
            if (scr != null) {
               g.setClip(i, j, k, l - 16);
               g.translate(0, -scr.cmy);
            }

            int j2 = 0;
            int i1 = 0;
            if (this.isClip) {
               j2 = g.getTranslateX();
               i1 = g.getTranslateY();
               g.setClip(i, j + 1, k, l - 17);
               g.translate(0, -cmyText);
            }

            int j1 = -1;

            for (int k1 = 0; k1 < this.says.length; k1++) {
               if (this.says[k1].startsWith("--")) {
                  g.setColor(0);
                  g.fillRect(i + 10, this.cy + this.sayRun + k1 * 12 + 6, k - 20, 1);
               } else {
                  mFont mfont = mFont.tahoma_7;
                  int l1 = 2;
                  String s = this.says[k1];
                  int i2;
                  if (this.says[k1].startsWith("|")) {
                     String[] astring;
                     if ((astring = Res.split(this.says[k1], "|", 0)).length == 3) {
                        s = astring[2];
                     }

                     if (astring.length == 4) {
                        s = astring[3];
                        l1 = Integer.parseInt(astring[2]);
                     }

                     j1 = i2 = Integer.parseInt(astring[1]);
                  } else {
                     i2 = j1;
                  }

                  switch (i2) {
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
                        break;
                     case 8:
                        mfont = mFont.tahoma_7b_yellow;
                        break;
                     case 9:
                        mfont = mFont.tahoma_7b_yellow;
                  }

                  if (this.says[k1].startsWith("<")) {
                     String[] astring1 = Res.split(Res.split(this.says[k1], "<", 0)[1], ">", 1);
                     if (this.second == 0) {
                        this.second = Integer.parseInt(astring1[1]);
                     } else if ((curr = mSystem.currentTimeMillis()) - last >= 1000L) {
                        last = curr;
                        this.second--;
                     }

                     s = this.second + " " + astring1[2];
                     mfont.drawString(g, s, this.cx + this.sayWidth / 2, this.cy + this.sayRun + k1 * 12 - this.strY + 12, l1);
                  } else {
                     if (l1 == 2) {
                        mfont.drawString(g, s, this.cx + this.sayWidth / 2, this.cy + this.sayRun + k1 * 12 - this.strY + 12, l1);
                     }

                     if (l1 == 1) {
                        mfont.drawString(g, s, this.cx + this.sayWidth - 5, this.cy + this.sayRun + k1 * 12 - this.strY + 12, l1);
                     }
                  }
               }
            }

            if (this.isClip) {
               GameCanvas.resetTrans(g);
               g.translate(j2, i1);
            }

            if (this.maxStarSlot > 4) {
               this.nMaxslot_tren = (this.maxStarSlot + 1) / 2;
               this.nMaxslot_duoi = this.maxStarSlot - this.nMaxslot_tren;
               int[] aint = new int[this.maxStarSlot];
               int[] aint1 = new int[this.maxStarSlot];

               for (int i3 = 0; i3 < this.nMaxslot_tren; i3++) {
                  g.drawImage(Panel.imgMaxStar, i + k / 2 - this.nMaxslot_tren * 20 / 2 + i3 * 20 + mGraphics.getImageWidth(Panel.imgMaxStar), j + l - 17, 3);
                  aint[i3] = i + k / 2 - this.nMaxslot_tren * 20 / 2 + i3 * 20 + mGraphics.getImageWidth(Panel.imgMaxStar);
                  aint1[i3] = j + l - 17;
               }

               for (int j3 = 0; j3 < this.nMaxslot_duoi; j3++) {
                  g.drawImage(Panel.imgMaxStar, i + k / 2 - this.nMaxslot_duoi * 20 / 2 + j3 * 20 + mGraphics.getImageWidth(Panel.imgMaxStar), j + l - 8, 3);
                  aint[this.nMaxslot_tren + j3] = i + k / 2 - this.nMaxslot_duoi * 20 / 2 + j3 * 20 + mGraphics.getImageWidth(Panel.imgMaxStar);
                  aint1[this.nMaxslot_tren + j3] = j + l - 8;
               }

               Res.err(this.maxStarSlot + "maxStarSlot");
               if (this.maxStarSlot >= 7) {
                  for (int k3 = 7; k3 < this.maxStarSlot; k3++) {
                     if (this.starCuongHoa[k3]) {
                        g.drawImage(Panel.imgStarCH, aint[k3], aint1[k3], 3);
                     }
                  }
               }

               if (this.starSlot > 0) {
                  this.imgStar = Panel.imgStar;
                  if (this.starSlot < this.nMaxslot_tren) {
                     for (int j4 = 0; j4 < this.starSlot; j4++) {
                        g.drawImage(this.imgStar, i + k / 2 - this.nMaxslot_tren * 20 / 2 + j4 * 20 + mGraphics.getImageWidth(this.imgStar), j + l - 17, 3);
                     }
                  } else {
                     this.nStarSlotBottom = this.starSlot - this.nMaxslot_tren;

                     for (int l3 = 0; l3 < this.nMaxslot_tren; l3++) {
                        g.drawImage(this.imgStar, i + k / 2 - this.nMaxslot_tren * 20 / 2 + l3 * 20 + mGraphics.getImageWidth(this.imgStar), j + l - 17, 3);
                     }

                     for (int i4 = 0; i4 < this.nStarSlotBottom; i4++) {
                        if (i4 + this.nMaxslot_tren >= numSlot) {
                           this.imgStar = Panel.imgStar8;
                        }

                        g.drawImage(this.imgStar, i + k / 2 - this.nMaxslot_duoi * 20 / 2 + i4 * 20 + mGraphics.getImageWidth(this.imgStar), j + l - 8, 3);
                     }
                  }
               }
            } else {
               for (int k2 = 0; k2 < this.maxStarSlot; k2++) {
                  g.drawImage(Panel.imgMaxStar, i + k / 2 - this.maxStarSlot * 20 / 2 + k2 * 20 + mGraphics.getImageWidth(Panel.imgMaxStar), j + l - 13, 3);
               }

               if (this.starSlot > 0) {
                  for (int l2 = 0; l2 < this.starSlot; l2++) {
                     g.drawImage(Panel.imgStar, i + k / 2 - this.maxStarSlot * 20 / 2 + l2 * 20 + mGraphics.getImageWidth(Panel.imgStar), j + l - 13, 3);
                  }
               }
            }

            g.translate(-g.getTranslateX(), -g.getTranslateY());
            g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
            if (this.cmdNextLine != null) {
               Paint.paintCmdBar(g, (Command)null, this.cmdNextLine, (Command)null);
            }

            if (this.cmdMsg1 != null) {
               Paint.paintCmdBar(g, this.cmdMsg1, (Command)null, this.cmdMsg2);
            }
         }
      }
   }

   public static ChatPopup addChatPopupWithIcon(String chat, int howLong, Npc npc, int idIcon) {
      Res.outz("ADD POP");
      Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");
      performDelay = nro.hook.ui.UiWaits.CHAT_POPUP; // Control Manager: UI (client-ui.md)
      ChatPopup chatpopup;
      (chatpopup = new ChatPopup()).sayWidth = GameCanvas.w - 30 - (GameCanvas.menu.showMenu ? GameCanvas.menu.menuX : 0);
      if (chatpopup.sayWidth > 320) {
         chatpopup.sayWidth = 320;
      }

      if (chat.length() < 10) {
         chatpopup.sayWidth = 64;
      }

      if (GameCanvas.w == 128) {
         chatpopup.sayWidth = 128;
      }

      chatpopup.says = mFont.tahoma_7_red.splitFontArray(chat, chatpopup.sayWidth - 10);
      chatpopup.delay = 100000;
      chatpopup.c = npc;
      chatpopup.iconID = 5820;
      Char.chatPopup = chatpopup;
      chatpopup.ch = 15 - chatpopup.sayRun + chatpopup.says.length * 12 + 10;
      if (chatpopup.ch > GameCanvas.h - 80) {
         chatpopup.ch = GameCanvas.h - 80;
      }

      Effect2.vEffect2.addElement(chatpopup);
      isHavePetNpc = false;
      if (npc != null && npc.charID == 5) {
         isHavePetNpc = true;
         GameScr.info1.addInfo("", 1);
      }

      chatpopup.ch += 15;
      curr = last = mSystem.currentTimeMillis();
      return chatpopup;
   }

   public final void updateKey() {
      if (this.isClip) {
         if (GameCanvas.keyPressed[8]) {
            GameCanvas.keyPressed[8] = false;
            this.doKeyText(1);
         }

         if (GameCanvas.keyPressed[2]) {
            GameCanvas.keyPressed[2] = false;
            this.doKeyText(-1);
         }

         if (GameCanvas.isPointerHoldIn(this.cx, 0, this.sayWidth + 2, this.ch)) {
            if (GameCanvas.isPointerMove) {
               if (this.pressedY == 0) {
                  this.pressedY = GameCanvas.py;
               }

               this.pxx = this.pressedY - GameCanvas.py;
               if (this.pxx != 0) {
                  cmyText = cmyText + this.pxx;
                  this.pressedY = GameCanvas.py;
               }

               if (cmyText < 0) {
                  cmyText = 0;
               }

               if (cmyText > this.lim) {
                  cmyText = this.lim;
               }
            } else {
               this.pressedY = 0;
               this.pressedY = 0;
            }
         }
      }

      if (scr != null) {
         if (GameCanvas.isTouch) {
            scr.updateKey();
         }

         if (GameCanvas.keyHold[2]) {
            Scroll scroll = scr;
            scroll.cmtoY -= 12;
            if (scr.cmtoY < 0) {
               scr.cmtoY = 0;
            }
         }

         if (GameCanvas.keyHold[8]) {
            GameCanvas.keyPressed[8] = false;
            Scroll scroll1 = scr;
            scroll1.cmtoY += 12;
            if (scr.cmtoY > scr.cmyLim) {
               scr.cmtoY = scr.cmyLim;
            }
         }
      }

      if (GameCanvas.keyPressed[5] || mScreen.getCmdPointerLast(GameCanvas.currentScreen.center)) {
         GameCanvas.keyPressed[5] = false;
         mScreen.keyTouch = -1;
         if (this.cmdNextLine != null) {
            this.cmdNextLine.performAction();
         } else if (this.cmdMsg1 != null) {
            this.cmdMsg1.performAction();
         } else if (this.cmdMsg2 != null) {
            this.cmdMsg2.performAction();
         }
      }

      if (scr == null || !scr.pointerIsDowning) {
         if (this.cmdMsg1 != null && (GameCanvas.keyPressed[12] || GameCanvas.keyPressed[5] || mScreen.getCmdPointerLast(this.cmdMsg1))) {
            GameCanvas.keyPressed[12] = false;
            GameCanvas.keyPressed[5] = false;
            GameCanvas.isPointerClick = false;
            GameCanvas.isPointerJustRelease = false;
            this.cmdMsg1.performAction();
            mScreen.keyTouch = -1;
         }

         if (this.cmdMsg2 != null && (GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(this.cmdMsg2))) {
            GameCanvas.keyPressed[13] = false;
            GameCanvas.isPointerClick = false;
            GameCanvas.isPointerJustRelease = false;
            this.cmdMsg2.performAction();
            mScreen.keyTouch = -1;
         }
      }
   }

   public final void update() {
      if (scr != null) {
         GameScr.info1.isUpdate = false;
         scr.updatecm();
      } else {
         GameScr.info1.isUpdate = true;
      }

      if (GameCanvas.menu.showMenu) {
         this.strY = 0;
         this.cx = GameCanvas.w / 2 - this.sayWidth / 2 - 1;
         this.cy = nro.hook.ui.UiMenuV.popupTop(GameCanvas.menu, this.ch); // Control Manager: UI (client-ui.md)
      } else {
         this.strY = 0;
         if (GameScr.gI().right == null && GameScr.gI().left == null && GameScr.gI().center == null && this.cmdNextLine == null && this.cmdMsg1 == null) {
            this.cx = GameCanvas.w / 2 - this.sayWidth / 2 - 1;
            this.cy = GameCanvas.h - 5 - this.ch;
         } else {
            this.strY = 5;
            this.cx = GameCanvas.w / 2 - this.sayWidth / 2 - 1;
            this.cy = GameCanvas.h - 20 - this.ch;
         }
      }

      if (this.delay > 0) {
         this.delay--;
      }

      if (performDelay > 0) {
         performDelay--;
      } else {
         GameScr.info1.info.time = 0;

         for (int i = 0; i < GameScr.info1.info.infoWaitToShow.size(); i++) {
            if (((InfoItem)GameScr.info1.info.infoWaitToShow.elementAt(i)).speed != 70) {
               ((InfoItem)GameScr.info1.info.infoWaitToShow.elementAt(i)).speed = 10;
            }
         }
      }

      if (this.sayRun > 1) {
         this.sayRun--;
      }

      if (this.c != null && Char.chatPopup != null && Char.chatPopup != this || this.c != null && Char.chatPopup == null || this.delay <= 0) {
         Effect2.vEffect2Outside.removeElement(this);
         Effect2.vEffect2.removeElement(this);
      }
   }
}
