package nro.ui;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.Effect2;
import nro.effect.ServerEffect2;
import nro.gfx.ClanImage;
import nro.gfx.Part;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.PetHelper;
import nro.model.Archivement;
import nro.model.Char;
import nro.model.Clan;
import nro.model.ClanMessage;
import nro.model.GameInfo;
import nro.model.InfoItem;
import nro.model.Item;
import nro.model.ItemMap;
import nro.model.ItemObject;
import nro.model.ItemOption;
import nro.model.Member;
import nro.model.Mob;
import nro.model.NapTien;
import nro.model.Npc;
import nro.model.Skill;
import nro.model.SkillTemplate;
import nro.model.TopInfo;
import nro.net.Service;
import nro.net.Session_ME;
import nro.screen.GameScr;
import nro.screen.LoginScr;
import nro.screen.MoneyCharge;
import nro.screen.RadarScr;
import nro.screen.ServerListScreen;
import nro.screen.mScreen;
import nro.util.MyVector;
import nro.util.NinjaUtil;
import nro.util.Res;
import nro.util.Rms;
import nro.util.StaticObj;
import nro.util.mResources;
import nro.util.mSystem;

public final class Panel implements IActionListener, IChatable {
   public static Image imgMap = mSystem.load("/img/map" + TileMap.planetID + ".png");
   public static Image imgBantay = mSystem.load("/mainImage/myTexture2dbantay.png");
   public static Image imgTienHoa = mSystem.load("/mainImage/myTexture2dimgMoney.png");
   public static Image imgTicket = mSystem.load("/mainImage/myTexture2dimgDiamond.png");
   public static Image imgLuong = mSystem.load("/mainImage/luongkhoa.png");
   public static Image imgUp = mSystem.load("/mainImage/myTexture2dup.png");
   public static Image imgDown = mSystem.load("/mainImage/myTexture2ddown.png");
   public static Image imgStar = mSystem.load("/mainImage/star.png");
   public static Image imgMaxStar = mSystem.load("/mainImage/starE.png");
   public static Image imgStar8 = mSystem.load("/mainImage/star8.png");
   public static Image imgStarCH = mSystem.load("/mainImage/starCH.png");
   public static Image imgNew = mSystem.load("/mainImage/new.png");
   public static Image imgXu = mSystem.load("/mainImage/ticket12.png");
   public static String[] strTool = new String[]{
      mResources.gameInfo, mResources.changeFlag, mResources.changeZone, mResources.worldChat, mResources.account, mResources.option, mResources.changeAccount
   };
   public static String[] strCauhinh = new String[]{
      GameCanvas.isPlaySound ? mResources.sound : mResources.sound2,
      mResources.highGraphics,
      mResources.virtualKeyboard2,
      mGraphics.zoomLevel > 1 ? mResources.smallScreen : mResources.largeScreen
   };
   public static String[] strAccount = new String[]{
      mResources.protectCode, mResources.friends, mResources.enemies, mResources.message, mResources.forumAndTopup
   };
   public static String[] strAuto = new String[]{mResources.autoRevive};
   public static int graphics = 0;
   public static String[][] boxTabName = new String[][]{mResources.itemBoxTwoLine, mResources.inventoryTwoLine};
   public static String[][] boxCombine = new String[][]{mResources.combineTwoLine, mResources.inventoryTwoLine};
   public static String[][] boxZone = new String[][]{mResources.zoneTwoLine};
   public static String[][] boxMap = new String[][]{mResources.mapTwoLine};
   public static String[][] boxGD = new String[][]{mResources.inventoryTwoLine, mResources.itemGiveTwoLine, mResources.itemReceiveTwoLine};
   public static String[][] boxPet = mResources.petTabNames;
   public static byte BOX_BAG = 0;
   public static byte BAG_BOX = 1;
   public static byte BODY_BOX = 3;
   public static byte BAG_BODY = 4;
   public static byte BODY_BAG = 5;
   public static byte BAG_PET = 6;
   public static byte PET_BAG = 7;
   public static int[] mapIdTraidat = new int[]{21, 0, 1, 2, 24, 3, 4, 5, 6, 27, 28, 29, 30, 42, 47, 46};
   public static int[] mapXTraidat = new int[]{39, 42, 105, 93, 61, 93, 142, 165, 210, 100, 165, 220, 233, 10, 125, 125};
   public static int[] mapYTraidat = new int[]{28, 60, 48, 96, 88, 131, 136, 95, 32, 200, 189, 167, 120, 110, 20, 20};
   public static int[] mapIdNamek = new int[]{22, 7, 8, 9, 25, 11, 12, 13, 10, 31, 32, 33, 34, 43};
   public static int[] mapXNamek = new int[]{55, 30, 93, 80, 24, 149, 219, 220, 233, 170, 148, 195, 148, 10};
   public static int[] mapYNamek = new int[]{136, 84, 69, 34, 25, 42, 32, 110, 192, 70, 106, 156, 210, 57};
   public static int[] mapIdSaya = new int[]{23, 14, 15, 16, 26, 17, 18, 20, 19, 35, 36, 37, 38, 44};
   public static int[] mapXSaya = new int[]{90, 95, 144, 234, 231, 122, 176, 158, 205, 54, 105, 159, 231, 27};
   public static int[] mapYSaya = new int[]{10, 43, 20, 36, 69, 87, 112, 167, 160, 151, 173, 207, 194, 29};
   public static int[][] mapId = new int[][]{mapIdTraidat, mapIdNamek, mapIdSaya};
   public static int[][] mapX = new int[][]{mapXTraidat, mapXNamek, mapXSaya};
   public static int[][] mapY = new int[][]{mapYTraidat, mapYNamek, mapYSaya};
   public static int WIDTH_PANEL = 240;
   public static boolean canNapTien = false;
   public static long[] critPotentialCost = new long[]{
      50000000L,
      250000000L,
      1250000000L,
      5000000000L,
      15000000000L,
      30000000000L,
      45000000000L,
      60000000000L,
      75000000000L,
      90000000000L,
      110000000000L,
      130000000000L,
      150000000000L,
      170000000000L
   };
   public static String strWantToBuy = "";
   public static boolean isPaintMap = true;
   public static MyVector vGameInfo = new MyVector("");
   public static int[] sizeUpgradeEff = new int[]{2, 1, 1};
   public static int nsize = 1;
   public static int[][] colorUpgradeEffect = new int[][]{
      {16777215, 15000805, 13487823, 11711155, 9671828, 7895160},
      {61952, 58624, 52224, 45824, 39168, 32768},
      {13500671, 12058853, 10682572, 9371827, 7995545, 6684800},
      {16744192, 15037184, 13395456, 11753728, 10046464, 8404992},
      {37119, 33509, 28108, 24499, 21145, 17536},
      {16776192, 15063040, 12635136, 11776256, 10063872, 8290304},
      {16711680, 15007744, 13369344, 11730944, 10027008, 8388608}
   };
   public static String[] contenInfo;
   public static short specialImage;
   public static String specialInfo;
   public MyVector vItemCombine = new MyVector("");
   public Command cmdSelect = new Command(mResources.SELECT, 0);
   public String[][][] tabName;
   public MyVector logChat;
   public MyVector vPlayerMenu;
   public MyVector vFriend;
   public MyVector vMyGD;
   public MyVector vFriendGD;
   public MyVector vTop;
   public MyVector vEnemy;
   public MyVector vFlag;
   public MyVector vPlayerMenu_id;
   public int position;
   public int typeShop;
   public int timeShow;
   public boolean isBoxClan;
   public int[] pointerDownLastX;
   public int pa2;
   public boolean isDraggingMap;
   public int pX;
   public int pY;
   public int keyTouchCombine;
   public int keyTouchMapButton;
   public int keyTouchTab;
   public String[][] clansOption;
   public String clanInfo;
   public String clanReport;
   public String[] strStatus;
   public int paintShopStep;
   public int[] zoneColor;
   public int unusedInt1;
   public Item unusedItem;
   public int unusedInt2;
   public int unusedInt3;
   public int unusedInt4;
   public int yPaint;
   public byte combineSuccess;
   public boolean isCompleteEffCombine;
   public boolean isPaintCombine;
   public boolean isDoneCombine;
   public byte size_tab;
   public boolean unusedFlag;
   public Command left;
   public Item currItem;
   public boolean isFriendLock;
   public int xS;
   public boolean isClanOption;
   public boolean isLock;
   public int countR;
   public int delayKigui;
   public String[][] mainTabName;
   public int W;
   public int idIcon;
   public int cmyLim;
   public int countWait;
   public short iconID3;
   public int xstart;
   public int hasUse;
   public int[] maxPageShop;
   public boolean isViewChatServer;
   public int infoSelect;
   public int cmdx;
   public Char charMenu;
   public Clan currClan;
   public String[] planetNames;
   public int friendMoneyGD;
   public int[] currClanOption;
   public Member currMem;
   public int cmvy;
   public int pa1;
   public int[] partID;
   public int newSelected;
   public int cmdy;
   public boolean isDownWhenRunning;
   public short[] iconIDCombine;
   public int[] cmyLast;
   public int wScroll;
   public int yScroll;
   public boolean isShow;
   public int xc1;
   public ChatPopup cp;
   public Clan[] clans;
   public int yS;
   public boolean justRelease;
   public MyVector myMember;
   public int cmRun;
   public boolean isAccept;
   public Char charInfo;
   public String[] combineInfo;
   public boolean isChangeZone;
   public int speed;
   public int type;
   public int cmvx;
   public int currentListLength;
   public String[] combineTopInfo;
   public int xMap;
   public int cmxMapLim;
   public int TAB_W;
   public boolean isSpeedCombine;
   public int rS;
   public boolean isKiguiLuong;
   public Image imgO3;
   public Image imgO1;
   public boolean isThachDau;
   public int cmtoY;
   public String[] mapNames;
   public int[] lastTabIndex;
   public ChatTextField chatTField;
   public int waitToPerform;
   public boolean isClose;
   public String[][] specialTabName;
   public int[] yArgS;
   public short iconID1;
   public int ystart;
   public short iconID2;
   public int cmxLim;
   public int[] lastSelect;
   public String[][] shopTabName;
   public int H;
   public int typeCombine;
   public Image imgO0;
   public int hScroll;
   public int[] currPageShop;
   public boolean pointerIsDowning;
   public boolean isSelectPlayerMenu;
   public int xScroll;
   public int cmxMap;
   public MyVector member;
   public int angleS;
   public int angleO;
   public int cmx;
   public String topName;
   public int TAB_W_NEW;
   public int xMove;
   public String[][] currentTabName;
   public int countUpdate;
   public Scroll scroll;
   public int cmtoX;
   public int[] yDotS;
   public int cSelected;
   public boolean isSearchClan;
   public int time;
   public int idNPC;
   public int cmyMap;
   public boolean isMessage;
   public int selected;
   public int moneyGD;
   public int Y;
   public int pointerDownFirstX;
   public int[] xDotS;
   public ClanMessage currMess;
   public int yMap;
   public int[] xArgS;
   public int yMove;
   public int currInfoItem;
   public TabClanIcon tabIcon;
   public boolean isViewMember;
   public int iDotS;
   public boolean isKiguiXu;
   public int ITEM_HEIGHT;
   public int iAngleS;
   public Image imgO2;
   public int X;
   public int startTabPos;
   public int pointerDownTime;
   public int indexRowMax;
   public int cmy;
   public int currentTabIndex;

   public void inputClanSlogan() {
      this.chatTField.strChat = mResources.inputClanSlogan;
      this.chatTField.tfChat.name = mResources.inputClanSlogan;
      this.chatTField.to = "";
      this.chatTField.isShow = true;
      this.chatTField.tfChat.isFocus = true;
      this.chatTField.tfChat.setIputType(0);
      if (GameCanvas.isTouch) {
         this.chatTField.tfChat.doChangeToTextBox();
      }
   }

   public void doFireChangeFlag() {
      if (this.selected >= 0) {
         MyVector myvector = new MyVector("");
         this.currInfoItem = this.selected;
         myvector.addElement(new Command(mResources.changeFlag, this, 10030, null));
         myvector.addElement(new Command(mResources.close, this, 10031, null));
         GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
      }
   }

   public boolean isTabInven() {
      return this.type == 0 && this.currentTabIndex == 1 || this.type == 7 && this.currentTabIndex == 0;
   }

   public void updateKeyScrollView() {
      if (this.currentListLength > 0) {
         boolean flag = false;
         if (this.invGrid && (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[8])) {
            // the bag grid: up and down move one list row (worn items) or one row of cells
            flag = true;
            int cols = this.invCols();
            int rows = this.invRows;
            if (GameCanvas.keyPressed[2]) {
               if (this.selected > rows + cols) {
                  this.selected -= cols;
               } else if (this.selected > rows) {
                  this.selected = rows;
               } else {
                  this.selected = Math.max(0, this.selected - 1);
               }
            } else {
               this.selected = this.selected < rows ? this.selected + 1
                  : Math.min(this.selected <= rows ? rows + 1 : this.selected + cols, this.currentListLength - 1);
            }

            this.lastSelect[this.currentTabIndex] = this.selected;
            this.cSelected = 0;
         } else if (this.zoneGrid && this.type == 3
            && (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[8] || GameCanvas.keyPressed[4] || GameCanvas.keyPressed[6])) {
            // the zone grid: up and down move one row of cells, left and right one cell (the one tab has nothing to switch)
            flag = true;
            this.selected = GameCanvas.keyPressed[4] || GameCanvas.keyPressed[6]
               ? nro.hook.ui.UiZoneGrid.side(this.selected, GameCanvas.keyPressed[4], this.currentListLength)
               : nro.hook.ui.UiZoneGrid.step(this.selected, GameCanvas.keyPressed[2], this.wScroll, this.currentListLength);
            this.lastSelect[this.currentTabIndex] = this.selected;
            this.cSelected = 0;
         } else if (GameCanvas.keyPressed[2]) {
            flag = true;
            this.selected--;
            if (this.type == 24) {
               this.selected -= 2;
               if (this.selected < 0) {
                  this.selected = 0;
               }
            } else if (this.selected < 0) {
               if (this.equals(GameCanvas.panel) && this.typeShop == 2 && this.currentTabIndex <= 3 && this.maxPageShop[this.currentTabIndex] > 1) {
                  InfoDlg.showWait();
                  if (this.currPageShop[this.currentTabIndex] <= 0) {
                     Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, this.maxPageShop[this.currentTabIndex] - 1, -1);
                     return;
                  }

                  Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, this.currPageShop[this.currentTabIndex] - 1, -1);
                  return;
               }

               this.selected = this.currentListLength - 1;
               if (this.isClanOption) {
                  this.selected = -1;
               }

               if (this.size_tab > 0) {
                  this.selected = -1;
               }
            }

            this.lastSelect[this.currentTabIndex] = this.selected;
            this.cSelected = 0;
            this.getCurrClanOtion();
         } else if (GameCanvas.keyPressed[8]) {
            flag = true;
            this.selected++;
            if (this.type == 24) {
               this.selected += 2;
               if (this.selected > this.currentListLength - 1) {
                  this.selected = this.currentListLength - 1;
               }
            } else if (this.selected > this.currentListLength - 1) {
               if (this.equals(GameCanvas.panel) && this.typeShop == 2 && this.currentTabIndex <= 3 && this.maxPageShop[this.currentTabIndex] > 1) {
                  InfoDlg.showWait();
                  if (this.currPageShop[this.currentTabIndex] >= this.maxPageShop[this.currentTabIndex] - 1) {
                     Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, 0, -1);
                     return;
                  }

                  Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, this.currPageShop[this.currentTabIndex] + 1, -1);
                  return;
               }

               this.selected = 0;
            }

            this.lastSelect[this.currentTabIndex] = this.selected;
            this.cSelected = 0;
            this.getCurrClanOtion();
         }

         if (flag) {
            this.cmtoY = (this.invGrid ? this.invRowY(this.selected)
               : this.zoneGrid && this.type == 3 || this.shopGrid() ? nro.hook.ui.UiZoneGrid.rowY(this.selected, this.wScroll) : this.selected * this.ITEM_HEIGHT) - this.hScroll / 2;
            if (this.cmtoY > this.cmyLim) {
               this.cmtoY = this.cmyLim;
            }

            if (this.cmtoY < 0) {
               this.cmtoY = 0;
            }

            this.cmy = this.cmtoY;
         }

         if (GameCanvas.isPointerDown) {
            this.justRelease = false;
            if (!this.pointerIsDowning && GameCanvas.isPointerHoldInRect(this.xScroll, this.yScroll, this.wScroll, this.hScroll)) {
               for (int k = 0; k < this.pointerDownLastX.length; k++) {
                  this.pointerDownLastX[0] = GameCanvas.py;
               }

               this.pointerDownFirstX = GameCanvas.py;
               this.pointerIsDowning = true;
               this.selected = this.listIndexAt(GameCanvas.px, GameCanvas.py);
               this.isDownWhenRunning = this.cmRun != 0;
               this.cmRun = 0;
            } else if (this.pointerIsDowning) {
               this.pointerDownTime++;
               if (this.pointerDownTime > 5 && this.pointerDownFirstX == GameCanvas.py && !this.isDownWhenRunning) {
                  this.pointerDownFirstX = -1000;
                  this.selected = this.listIndexAt(GameCanvas.px, GameCanvas.py);
                  if (this.selected >= this.currentListLength) {
                     this.selected = -1;
                  }

                  this.checkOptionSelect();
               }

               int i;
               if ((i = GameCanvas.py - this.pointerDownLastX[0]) != 0 && this.selected != -1) {
                  this.selected = -1;
                  this.cSelected = -1;
               }

               for (int j = this.pointerDownLastX.length - 1; j > 0; j--) {
                  this.pointerDownLastX[j] = this.pointerDownLastX[j - 1];
               }

               this.pointerDownLastX[0] = GameCanvas.py;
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

         if (GameCanvas.isPointerJustRelease && this.pointerIsDowning) {
            this.justRelease = true;
            int l = GameCanvas.py - this.pointerDownLastX[0];
            GameCanvas.isPointerJustRelease = false;
            if (Res.abs(l) < 20 && Res.abs(GameCanvas.py - this.pointerDownFirstX) < 20 && !this.isDownWhenRunning) {
               this.cmRun = 0;
               this.cmtoY = this.cmy;
               this.pointerDownFirstX = -1000;
               this.selected = this.listIndexAt(GameCanvas.px, GameCanvas.py);
               if (this.selected >= this.currentListLength) {
                  this.selected = -1;
               }

               this.checkOptionSelect();
               this.pointerDownTime = 0;
               nro.hook.ui.UiBag.tap(this); // Control Manager: UI
               this.waitToPerform = 10;
               SoundMn.gI();
            } else if (this.selected != -1 && this.pointerDownTime > 5) {
               this.pointerDownTime = 0;
               this.waitToPerform = 1;
            } else if (this.selected == -1 && !this.isDownWhenRunning) {
               if (this.cmy < 0) {
                  this.cmtoY = 0;
               } else if (this.cmy > this.cmyLim) {
                  this.cmtoY = this.cmyLim;
               } else {
                  byte b0;
                  int i1;
                  if ((
                        i1 = GameCanvas.py
                           - this.pointerDownLastX[0]
                           + (this.pointerDownLastX[0] - this.pointerDownLastX[1])
                           + (this.pointerDownLastX[1] - this.pointerDownLastX[2])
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

            if ((this.isTabInven() || this.type == 13) && GameCanvas.py < this.yScroll + 21) {
               this.selected = 0;
               this.updateKeyInvenTab();
            }

            this.pointerIsDowning = false;
            this.pointerDownTime = 0;
            GameCanvas.isPointerJustRelease = false;
         }
      }
   }

   public void setTabSpecialSkill() {
      this.ITEM_HEIGHT = 24;
      this.currentListLength = Char.myCharz().infoSpeacialSkill[this.currentTabIndex].length;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmtoX = 0;
   }

   public final void setTypeShop(int shopType) {
      this.type = 1;
      this.setType(0);
      this.setTabShop();
      this.currentTabIndex = 0;
      this.typeShop = shopType;
   }

   public void paintNapTien(mGraphics g) {
      g.setColor(16711680);
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      String[] astring = NapTien.productNames;
      String[] astring1 = NapTien.productPrices;

      for (int i = 0; i < astring1.length; i++) {
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll;
         int i1 = this.ITEM_HEIGHT - 1;
         int j1 = this.xScroll;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g._fillRect(j, k, l, i1);
            mFont.tahoma_7_grey.drawString(g, astring[i], j1 + 5, k + 6, 0);
            mFont.tahoma_7_grey.drawString(g, astring1[i], j + l - 2, k + 6, 1);
         }
      }

      this.paintScrollArrow(g);
   }

   public void addSkillDetail(SkillTemplate tp, Skill skill, Skill nextSkill) {
      String s = "|0|" + tp.name;

      for (int i = 0; i < tp.description.length; i++) {
         s = s + "\n|4|" + tp.description[i];
      }

      String s3 = s + "\n--";
      String s1;
      if (skill != null) {
         String s2 = s3
            + "\n|2|"
            + mResources.cap_do
            + ": "
            + skill.point
            + "\n|5|"
            + NinjaUtil.replace(tp.damInfo, "#", String.valueOf(skill.damage))
            + "\n|5|"
            + mResources.KI_consume
            + skill.manaUse
            + (tp.manaUseType == 1 ? "%" : "")
            + "\n|5|"
            + mResources.cooldown
            + ": "
            + skill.strTimeReplay()
            + "s\n--";
         if (skill.point == tp.maxPoint) {
            s1 = s2 + "\n|0|" + mResources.maxLevelReached;
         } else {
            if (!skill.template.isSkillSpec()) {
               s2 = s2 + "\n|1|" + mResources.nextLevelNeed + Res.formatNumber2(nextSkill.powRequire) + " " + mResources.potential;
            }

            s1 = s2 + "\n|4|" + NinjaUtil.replace(tp.damInfo, "#", String.valueOf(nextSkill.damage));
         }
      } else {
         s1 = s3
            + "\n|2|"
            + mResources.notLearned
            + "\n|1|"
            + mResources.toLearnNeed
            + Res.formatNumber2(nextSkill.powRequire)
            + " "
            + mResources.potential
            + "\n|4|"
            + NinjaUtil.replace(tp.damInfo, "#", String.valueOf(nextSkill.damage))
            + "\n|4|"
            + mResources.KI_consume
            + nextSkill.manaUse
            + (tp.manaUseType == 1 ? "%" : "")
            + "\n|4|"
            + mResources.cooldown
            + ": "
            + nextSkill.strTimeReplay()
            + "s";
      }

      this.currItem = null;
      this.partID = null;
      this.charInfo = null;
      this.popUpDetailInit(this.cp = new ChatPopup(), s1);
      this.idIcon = 0;
   }

   public static int getXMapTask() {
      if (Char.myCharz().taskMaint == null) {
         return -1;
      }

      for (int i = 0; i < mapId[TileMap.planetID].length; i++) {
         if (GameScr.mapTasks[Char.myCharz().taskMaint.index] == mapId[TileMap.planetID][i]) {
            return mapX[TileMap.planetID][i];
         }
      }

      return -1;
   }

   public void paintAccount(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < strAccount.length; i++) {
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 1;
         int i1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g.fillRect(j, k, l, i1);
            mFont.tahoma_7b_dark.drawString(g, strAccount[i], this.xScroll + this.wScroll / 2, k + 6, 2);
         }
      }

      this.paintScrollArrow(g);
   }

   public void addSkillDetail2(int statIndex) {
      String s = "";
      int i = 0;
      if (this.selected == 0) {
         i = Char.myCharz().cHPGoc + 1000;
      }

      if (this.selected == 1) {
         i = Char.myCharz().cMPGoc + 1000;
      }

      if (this.selected == 2) {
         i = Char.myCharz().cDamGoc * Char.myCharz().expForOneAdd;
      }

      if (this.selected == 3) {
         i = 500000 + Char.myCharz().cDefGoc * 100000;
      }

      String s1 = "|5|2|" + mResources.USE + " " + i + " " + mResources.potential;
      if (statIndex == 0) {
         s1 = s1 + "\n|5|2|" + mResources.to_gain_20hp;
      }

      if (statIndex == 1) {
         s1 = s1 + "\n|5|2|" + mResources.add20BaseMp;
      }

      if (statIndex == 2) {
         s1 = s1 + "\n|5|2|" + mResources.add1BasePower;
      }

      if (statIndex == 3) {
         s1 = s1 + "\n|5|2|" + mResources.add1BasePower;
      }

      this.currItem = null;
      this.partID = null;
      this.charInfo = null;
      this.idIcon = -1;
      this.popUpDetailInit(this.cp = new ChatPopup(), s1);
   }

   public final void setTypeSpecialSkill() {
      this.type = 25;
      this.setType(0);
      this.setTabSpecialSkill();
      this.currentTabIndex = 0;
   }

   public final void show() {
      if (GameCanvas.isTouch) {
         this.left.x = nro.hook.ui.UiLayout.closeX(this.position, this.X, this.W); // Control Manager: UI (client-ui.md)
         this.left.y = 3;
      } else {
         this.left.x = GameCanvas.w - 19;
         this.left.y = GameCanvas.h - 19;
      }

      this.left.playClickSound = false;
      ChatPopup.currChatPopup = null;
      InfoDlg.hide();
      this.timeShow = nro.hook.ui.UiWaits.PANEL_LOCK; // Control Manager: UI (client-ui.md)
      this.isShow = true;
      this.isClose = false;
      SoundMn.gI();
      if (this.isTypeShop()) {
         Char.myCharz().setPartOld();
      }

      System.gc();
   }

   public void paintMapTrans(mGraphics g) {
      g.setColor(16711680);
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < this.mapNames.length; i++) {
         int j = this.yScroll + i * this.ITEM_HEIGHT;
         int k = this.ITEM_HEIGHT - 1;
         if (j - this.cmy <= this.yScroll + this.hScroll && j - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g.fillRect(this.xScroll, j, this.wScroll, k);
            mFont.tahoma_7b_blue.drawString(g, this.mapNames[i], 5, j + 1, 0);
            mFont.tahoma_7_grey.drawString(g, this.planetNames[i], 5, j + 11, 0);
         }
      }

      this.paintScrollArrow(g);
   }

   public final void setTabGiaoDich(boolean isMe) {
      this.currentListLength = isMe ? this.vMyGD.size() + 3 : this.vFriendGD.size() + 3;
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }
   }

   public final void setTypeArchivement() {
      this.currentListLength = Char.myCharz().arrArchive.length;
      this.setType(0);
      this.type = 9;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         boolean flag1 = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
   }

   public Panel() {
      String[][][] astring = new String[][][]{
         (String[][])null,
         (String[][])null,
         boxTabName,
         boxZone,
         boxMap,
         (String[][])null,
         (String[][])null,
         {{""}},
         {{""}},
         {{""}},
         {{""}},
         {{""}},
         boxCombine,
         boxGD,
         {{""}},
         {{""}},
         {{""}},
         {{""}},
         {{""}},
         {{""}},
         {{""}},
         boxPet,
         {{""}},
         {{""}},
         {{""}},
         {{""}},
         {{""}}
      };
      this.tabName = new String[100][][];

      for (int i = 0; i < 100; i++) {
         if (i < astring.length) {
            this.tabName[i] = astring[i];
         } else {
            this.tabName[i] = new String[][]{{""}};
         }
      }

      this.logChat = new MyVector("");
      this.vPlayerMenu = new MyVector("");
      this.vFriend = new MyVector("");
      this.vMyGD = new MyVector("");
      this.vFriendGD = new MyVector("");
      this.vTop = new MyVector("");
      this.vEnemy = new MyVector("");
      this.vFlag = new MyVector("");
      this.vPlayerMenu_id = new MyVector("");
      this.position = 0;
      this.typeShop = -1;
      this.timeShow = 0;
      this.isBoxClan = false;
      this.pointerDownLastX = new int[3];
      this.pa2 = 0;
      this.isDraggingMap = false;
      this.pX = GameCanvas.pxLast + this.cmxMap;
      this.pY = GameCanvas.pyLast + this.cmxLim;
      this.keyTouchCombine = -1;
      this.keyTouchMapButton = -1;
      this.keyTouchTab = -1;
      this.clansOption = new String[][]{mResources.findClanTwoLine, mResources.createClanTwoLine};
      this.clanInfo = "";
      this.clanReport = "";
      this.strStatus = new String[]{mResources.follow, mResources.defend, mResources.attack, mResources.goHome, mResources.fusion, mResources.permanentFusion};
      this.paintShopStep = 0;
      this.zoneColor = new int[]{43520, 14743570, 14155776};
      this.unusedInt1 = 0;
      this.unusedItem = null;
      this.unusedInt2 = 140;
      this.unusedInt3 = -1;
      this.unusedInt4 = 0;
      this.yPaint = 0;
      this.combineSuccess = -1;
      this.isCompleteEffCombine = true;
      this.isPaintCombine = false;
      this.isDoneCombine = true;
      this.size_tab = 0;
      this.unusedFlag = false;
      this.init();
      this.left = new Command("", this, 1003, null);
      this.left.img = mSystem.load("/mainImage/myTexture2dbtX.png");
      this.left.cmdClosePanel = true;
      this.currItem = null;
   }

   public void doFireLogMessage() {
      if (this.selected == 0) {
         Rms.saveRMSInt("viewchat", (this.isViewChatServer = !this.isViewChatServer) ? 1 : 0);
         if (GameCanvas.isTouch) {
            this.selected = -1;
         }
      } else if (this.selected >= 0 && this.logChat.size() != 0) {
         MyVector myvector = new MyVector("");
         this.currInfoItem = this.selected - 1;
         myvector.addElement(new Command(mResources.chat, this, 8001, this.logChat.elementAt(this.currInfoItem)));
         myvector.addElement(new Command(mResources.makeFriend, this, 8003, this.logChat.elementAt(this.currInfoItem)));
         GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
         InfoItem infoitem = (InfoItem)this.logChat.elementAt(this.selected - 1);
         this.popUpDetailInit(this.cp = new ChatPopup(), "|0|1|" + infoitem.charInfo.cName + "\n\n--\n|5|" + Res.split(infoitem.s, "|", 0)[2]);
         this.charInfo = infoitem.charInfo;
         this.currItem = null;
      }
   }

   public static boolean isInventorySelectBody(int selectIndex, int page, Item[] items) {
      selectIndex = selectIndex - 1 + page * 20;
      return page == 0 && selectIndex < items.length;
   }

   public final void setTypeMain() {
      this.setType(this.type = 0);
      if (this.currentTabIndex == 1) {
         this.setTabInventory(true);
      }

      if (this.currentTabIndex == 2) {
         this.setTabSkill();
      }

      if (this.currentTabIndex == 3) {
         if (this.mainTabName.length == 4) {
            this.setTabTool();
         } else {
            this.setTabClans();
         }
      }

      if (this.currentTabIndex == 4) {
         this.setTabTool();
      }
   }

   public void paintPlayerMenu(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < this.vPlayerMenu.size(); i++) {
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 1;
         int i1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            Command command = (Command)this.vPlayerMenu.elementAt(i);
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g._fillRect(j, k, l, i1);
            if (command.caption2.equals("")) {
               mFont.tahoma_7b_dark.drawString(g, command.caption, this.xScroll + this.wScroll / 2, k + 6, 2);
            } else {
               mFont.tahoma_7b_dark.drawString(g, command.caption, this.xScroll + this.wScroll / 2, k + 1, 2);
               mFont.tahoma_7b_dark.drawString(g, command.caption2, this.xScroll + this.wScroll / 2, k + 11, 2);
            }
         }
      }

      this.paintScrollArrow(g);
   }

   public void doFireTool() {
      if (this.selected >= 0) {
         if (SoundMn.isShowDeleteAccount && this.selected == strTool.length - 1) {
            Service.gI().sendDelAcc();
         } else if (!Char.myCharz().havePet) {
            switch (nro.hook.ui.UiMenus.toolCase(this.selected)) { // Control Manager: UI (client-ui.md)
               case 0:
                  this.openRadar();
                  return;
               case 1:
                  Service.gI().openMenu(54);
                  return;
               case 2:
                  this.setTypeGameInfo();
                  return;
               case 3:
                  Service.gI().getFlag((byte)0, (byte)-1);
                  InfoDlg.showWait();
                  return;
               case 4:
                  if (Char.myCharz().statusMe == 14) {
                     GameCanvas.startOKDlg(mResources.can_not_do_when_die);
                     return;
                  }

                  Service.gI().openUIZone();
                  GameCanvas.panel.setTypeZone();
                  GameCanvas.panel.show();
                  return;
               case 5:
                  GameCanvas.endDlg();
                  if (Char.myCharz().checkLuong() < 5) {
                     GameCanvas.startOKDlg(mResources.notEnoughNgocWorldChat);
                     return;
                  }

                  if (this.chatTField == null) {
                     this.chatTField = new ChatTextField();
                     this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                     this.chatTField.initChatTextField();
                     this.chatTField.parentScreen = GameCanvas.panel;
                  }

                  this.chatTField.strChat = mResources.world_channel_5_luong;
                  this.chatTField.tfChat.name = mResources.chat;
                  this.chatTField.to = "";
                  this.chatTField.isShow = true;
                  this.chatTField.tfChat.setIputType(0);
                  if (GameCanvas.isTouch) {
                     this.chatTField.tfChat.doChangeToTextBox();
                     return;
                  }
                  break;
               case 6:
                  this.setTypeAccount();
                  return;
               case 7:
                  this.setTypeOption();
                  return;
               case 8:
                  LoginScr.backToRegister();
                  return;
               case 9:
                  if (GameCanvas.loginScr.isLogin2) {
                     SoundMn.gI();
                     SoundMn.backToRegister();
                     return;
                  }
            }
         } else {
            switch (nro.hook.ui.UiMenus.toolCase(this.selected)) { // Control Manager: UI (client-ui.md)
               case 0:
                  this.openRadar();
                  return;
               case 1:
                  Service.gI().openMenu(54);
                  return;
               case 2:
                  this.setTypeGameInfo();
                  return;
               case 3:
                  InfoDlg.showWait();
                  Service.gI().petInfo();
                  this.timeShow = 20;
                  PetHelper.openPetPanel();
                  return;
               case 4:
                  Service.gI().getFlag((byte)0, (byte)-1);
                  InfoDlg.showWait();
                  return;
               case 5:
                  if (Char.myCharz().statusMe == 14) {
                     GameCanvas.startOKDlg(mResources.can_not_do_when_die);
                     return;
                  }

                  Service.gI().openUIZone();
                  GameCanvas.panel.setTypeZone();
                  GameCanvas.panel.show();
                  return;
               case 6:
                  GameCanvas.endDlg();
                  if (Char.myCharz().checkLuong() < 5) {
                     GameCanvas.startOKDlg(mResources.notEnoughNgocWorldChat);
                     return;
                  }

                  if (this.chatTField == null) {
                     this.chatTField = new ChatTextField();
                     this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                     this.chatTField.initChatTextField();
                     this.chatTField.parentScreen = GameCanvas.panel;
                  }

                  this.chatTField.strChat = mResources.world_channel_5_luong;
                  this.chatTField.tfChat.name = mResources.chat;
                  this.chatTField.to = "";
                  this.chatTField.isShow = true;
                  this.chatTField.tfChat.setIputType(0);
                  if (GameCanvas.isTouch) {
                     this.chatTField.tfChat.doChangeToTextBox();
                     return;
                  }
                  break;
               case 7:
                  this.setTypeAccount();
                  return;
               case 8:
                  this.setTypeOption();
                  return;
               case 9:
                  LoginScr.backToRegister();
                  return;
               case 10:
                  if (GameCanvas.loginScr.isLogin2) {
                     SoundMn.gI();
                     SoundMn.backToRegister();
                  }
            }
         }
      }
   }

   public static void paintOptSlotItem(mGraphics g, int optionId, int param, int x, int y, int w, int h) {
      if (optionId == 102 && param > ChatPopup.numSlot) {
         int j2 = getColorItemUpgrade(param);
         param -= ChatPopup.numSlot;
         int b1 = j2;
         int i = param;
         int b0 = 34;
         j2 = y;

         try {
            int j = ((b0 << 1) + (h << 1)) / i;
            nsize = sizeUpgradeEff.length;
            if (i > 4) {
               nsize = 2;
            }

            for (int k = 0; k < i; k++) {
               for (int l = 0; l < nsize; l++) {
                  int i1 = sizeUpgradeEff[l] > 1 ? (sizeUpgradeEff[l] >> 1) + 1 : 1;
                  int j1;
                  int k1 = x
                     + (
                        (j1 = (GameCanvas.gameTick - (l << 2) + j * k) % ((b0 << 1) + (h << 1))) >= 0 && j1 < b0
                           ? j1 % b0
                           : (b0 <= j1 && j1 < b0 + h ? b0 - i1 : (b0 + h <= j1 && j1 < (b0 << 1) + h ? b0 - (j1 - h) % b0 - i1 : 0))
                     );
                  int l1;
                  int i2 = j2
                     + (
                        (l1 = (GameCanvas.gameTick - (l << 2) + j * k) % ((b0 << 1) + (h << 1))) >= 0 && l1 < b0
                           ? 0
                           : (b0 <= l1 && l1 < b0 + h ? l1 % b0 : (b0 + h <= l1 && l1 < (b0 << 1) + h ? h - i1 : h - (l1 - (b0 << 1)) % h - i1))
                     );
                  g.setColor(colorUpgradeEffect[b1][l]);
                  g.fillRect(k1, i2, sizeUpgradeEff[l], sizeUpgradeEff[l]);
               }
            }
         } catch (Exception exception) {
         }
      }
   }

   public void paintCharInfo(mGraphics g, Char c) {
      mFont.tahoma_7b_white.drawString(g, (GameScr.isNewMember != 1 ? "" : "       ") + c.cName, this.X + 60, 4, 0, mFont.tahoma_7b_dark);
      if (GameScr.isNewMember == 1) {
         SmallImage.drawSmallImage(g, 5427, this.X + 55, 4, 0, 0);
      }

      if (c.cMaxStamina > 0) {
         mFont.tahoma_7_yellow.drawString(g, mResources.vitality, this.X + 60, 16, 0, mFont.tahoma_7_grey);
         g.drawImage(GameScr.imgMPLost, this.X + 95, 19, 0);
         g.setClip(95, this.X + 19, c.cStamina * mGraphics.getImageWidth(GameScr.arrItemBag) / c.cMaxStamina, 20);
         g.drawImage(GameScr.arrItemBag, this.X + 95, 19, 0);
      }

      g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      if (c.cPower > 0L) {
         mFont.tahoma_7_yellow.drawString(g, c.me ? c.getStrLevel() : c.currStrLevel, this.X + 60, 27, 0, mFont.tahoma_7_grey);
      }

      mFont.tahoma_7_yellow.drawString(g, mResources.power + ": " + NinjaUtil.getMoneys(c.cPower), this.X + 60, 38, 0, mFont.tahoma_7_grey);
   }

   public void checkOptionSelect() {
      try {
         if (this.type == 0 && this.currentTabIndex == 3 && this.mainTabName.length == 5) {
            if (this.selected == -1) {
               return;
            }

            int i = 0;
            if (this.selected == 0) {
               i = this.xScroll + this.wScroll / 2 - this.clansOption.length * this.TAB_W / 2;
               this.cSelected = (GameCanvas.px - i) / this.TAB_W;
            } else {
               this.currMess = this.getCurrMessage();
               if (this.currMess != null && this.currMess.option != null) {
                  i = this.xScroll + this.wScroll - 2 - this.currMess.option.length * 40;
                  this.cSelected = (GameCanvas.px - i) / 40;
               }
            }

            if (GameCanvas.px < i) {
               this.cSelected = -1;
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void paintSpecialSkill(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      g.setColor(0);
      if (this.currentListLength != 0) {
         int i;
         if ((i = (this.cmy + this.hScroll) / 24 + 1) < this.hScroll / 24 + 1) {
            i = this.hScroll / 24 + 1;
         }

         if (i > this.currentListLength) {
            i = this.currentListLength;
         }

         int j;
         if ((j = this.cmy / 24) >= i) {
            j = i - 1;
         }

         if (j < 0) {
            j = 0;
         }

         for (int k = j; k < i; k++) {
            int l = this.xScroll;
            int i1 = this.yScroll + k * this.ITEM_HEIGHT;
            int j1 = this.ITEM_HEIGHT - 1;
            int k1 = this.xScroll + 24;
            int l1 = this.yScroll + k * this.ITEM_HEIGHT;
            int i2 = this.wScroll - 24;
            int j2 = this.ITEM_HEIGHT - 1;
            g.setColor(k == this.selected ? 16383818 : 15196114);
            g._fillRect(k1, l1, i2, j2);
            g.setColor(k == this.selected ? 9541120 : 9993045);
            g._fillRect(l, i1, 24, j1);
            SmallImage.drawSmallImage(g, Char.myCharz().imgSpeacialSkill[this.currentTabIndex][k], l + 12, i1 + j1 / 2, 0, 3);
            String[] astring = mFont.tahoma_7_grey.splitFontArray(Char.myCharz().infoSpeacialSkill[this.currentTabIndex][k], 140);

            for (int k2 = 0; k2 < astring.length; k2++) {
               mFont.tahoma_7_grey.drawString(g, astring[k2], k1 + 5, l1 + 1 + k2 * 11, 0);
            }
         }

         this.paintScrollArrow(g);
      }
   }

   public final void setTabKiGui() {
      this.ITEM_HEIGHT = 24;
      if (Char.myCharz().arrItemShop != null && Char.myCharz().arrItemShop[4] != null) {
         this.currentListLength = Char.myCharz().arrItemShop[4].length;
      } else {
         this.currentListLength = 0;
      }

      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmtoX = 0;
   }

   public final void chatTFUpdateKey() {
      if (this.chatTField != null && this.chatTField.isShow) {
         if (this.chatTField.left != null && (GameCanvas.keyPressed[12] || mScreen.getCmdPointerLast(this.chatTField.left)) && this.chatTField.left != null) {
            this.chatTField.left.performAction();
         }

         if (this.chatTField.right != null && (GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(this.chatTField.right)) && this.chatTField.right != null) {
            this.chatTField.right.performAction();
         }

         if (this.chatTField.center != null
            && (GameCanvas.keyPressed[5] || mScreen.getCmdPointerLast(this.chatTField.center))
            && this.chatTField.center != null) {
            this.chatTField.center.performAction();
         }

         if (this.chatTField.isShow && GameCanvas.keyAsciiPress != 0) {
            this.chatTField.keyPressed(GameCanvas.keyAsciiPress);
            GameCanvas.keyAsciiPress = 0;
         }

         GameCanvas.clearKeyHold();
         GameCanvas.clearKeyPressed();
      }
   }

   public void paintTask(mGraphics g) {
      int i = GameCanvas.h > 300 ? 20 : 15;
      if (isPaintMap) {
         GameScr.gI();
         if (!GameScr.isMapDoanhTrai()) {
            GameScr.gI();
            if (!GameScr.isMapFize()) {
               g.drawImage(
                  this.keyTouchMapButton == 1 ? GameScr.imgLbtnFocus : GameScr.imgLbtn, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll - i, 3
               );
               mFont.tahoma_7b_dark.drawString(g, mResources.map, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll - (i + 5), 2);
            }
         }
      }

      this.xstart = this.xScroll + 5;
      this.ystart = this.yScroll + 14;
      this.yPaint = this.ystart;
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll - 35);
      if (this.scroll != null) {
         if (this.scroll.cmy > 0) {
            g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 1, this.xScroll + this.wScroll - 12, this.yScroll + 3, 0);
         }

         if (this.scroll.cmy < this.scroll.cmyLim) {
            g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, this.xScroll + this.wScroll - 12, this.yScroll + this.hScroll - 45, 0);
         }

         g.translate(0, -this.scroll.cmy);
      }

      this.indexRowMax = 0;
      boolean flag = false;
      if (Char.myCharz().taskMaint != null) {
         for (int i1 = 0; i1 < Char.myCharz().taskMaint.names.length; i1++) {
            mFont.tahoma_7_grey.drawString(g, Char.myCharz().taskMaint.names[i1], this.xScroll + this.wScroll / 2, this.yPaint - 5 + i1 * 12, 2);
            this.indexRowMax++;
         }

         this.yPaint = this.yPaint + (Char.myCharz().taskMaint.names.length - 1) * 12;
         int j1 = 0;

         for (int k1 = 0; k1 < Char.myCharz().taskMaint.subNames.length; k1++) {
            if (Char.myCharz().taskMaint.subNames[k1] != null) {
               label192: {
                  j1 = k1;
                  String s2 = "- " + Char.myCharz().taskMaint.subNames[k1];
                  String s1;
                  int l;
                  int b1;
                  mFont mfontxxxxxx;
                  mGraphics mgraphics;
                  if (Char.myCharz().taskMaint.counts[k1] != -1) {
                     if (Char.myCharz().taskMaint.index == k1) {
                        if (Char.myCharz().taskMaint.counts[k1] != 1) {
                           s2 = s2 + " (" + Char.myCharz().taskMaint.count + "/" + Char.myCharz().taskMaint.counts[k1] + ")";
                        }

                        if (Char.myCharz().taskMaint.count != Char.myCharz().taskMaint.counts[k1]) {
                           mFont mfontx = mFont.tahoma_7_grey;
                           if (!flag) {
                              flag = true;
                              mFont mfontxx = mFont.tahoma_7_blue;
                              mfontxx.drawString(
                                 g,
                                 s2,
                                 this.xstart + 5 + (mfontxx == mFont.tahoma_7_blue && GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0),
                                 this.yPaint += 12,
                                 0
                              );
                              break label192;
                           }

                           mfontx.drawString(
                              g,
                              "- ...",
                              this.xstart + 5 + (mfontx == mFont.tahoma_7_blue && GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0),
                              this.yPaint += 12,
                              0
                           );
                           break label192;
                        }

                        mfontxxxxxx = mFont.tahoma_7;
                        mgraphics = g;
                        s1 = s2;
                        l = this.xstart;
                        b1 = 5;
                     } else {
                        if (Char.myCharz().taskMaint.index <= k1) {
                           if (Char.myCharz().taskMaint.counts[k1] != 1) {
                              s2 = s2 + " 0/" + Char.myCharz().taskMaint.counts[k1];
                           }

                           mFont mfontx = mFont.tahoma_7_grey;
                           if (!flag) {
                              flag = true;
                              mFont mfontxx = mFont.tahoma_7_blue;
                              mfontxx.drawString(
                                 g,
                                 s2,
                                 this.xstart + 5 + (mfontxx == mFont.tahoma_7_blue && GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0),
                                 this.yPaint += 12,
                                 0
                              );
                              break label192;
                           }

                           mfontx.drawString(
                              g,
                              "- ...",
                              this.xstart + 5 + (mfontx == mFont.tahoma_7_blue && GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0),
                              this.yPaint += 12,
                              0
                           );
                           break label192;
                        }

                        if (Char.myCharz().taskMaint.counts[k1] != 1) {
                           s2 = s2 + " (" + Char.myCharz().taskMaint.counts[k1] + "/" + Char.myCharz().taskMaint.counts[k1] + ")";
                        }

                        mfontxxxxxx = mFont.tahoma_7_white;
                        mgraphics = g;
                        s1 = s2;
                        l = this.xstart;
                        b1 = 5;
                     }
                  } else if (Char.myCharz().taskMaint.index > k1) {
                     mfontxxxxxx = mFont.tahoma_7_white;
                     mgraphics = g;
                     s1 = s2;
                     l = this.xstart;
                     b1 = 5;
                  } else {
                     mFont mfontx = mFont.tahoma_7_grey;
                     if (!flag) {
                        flag = true;
                        mFont mfontxx = mFont.tahoma_7_blue;
                        mfontxx.drawString(
                           g,
                           s2,
                           this.xstart + 5 + (mfontxx == mFont.tahoma_7_blue && GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0),
                           this.yPaint += 12,
                           0
                        );
                        break label192;
                     }

                     mfontxxxxxx = mfontx;
                     mgraphics = g;
                     s1 = "- ...";
                     l = this.xstart + 5;
                     b1 = (mfontx == mFont.tahoma_7_blue && GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0);
                  }

                  mfontxxxxxx.drawString(mgraphics, s1, l + b1, this.yPaint += 12, 0);
               }

               this.indexRowMax++;
            } else if (Char.myCharz().taskMaint.index <= k1) {
               String s3 = "- " + Char.myCharz().taskMaint.subNames[j1];
               mFont mfontxx = mFont.tahoma_7_grey;
               if (!flag) {
                  flag = true;
                  mfontxx = mFont.tahoma_7_blue;
               }

               mfontxx.drawString(
                  g,
                  s3,
                  this.xstart + 5 + (mfontxx == mFont.tahoma_7_blue && GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0),
                  this.yPaint += 12,
                  0
               );
            }
         }

         this.yPaint += 5;

         for (int l1 = 0; l1 < Char.myCharz().taskMaint.details.length; l1++) {
            mFont.tahoma_7_green2.drawString(g, Char.myCharz().taskMaint.details[l1], this.xstart + 5, this.yPaint += 12, 0);
            this.indexRowMax++;
         }
      } else {
         int j = GameScr.getTaskMapId();
         byte b0 = GameScr.getTaskNpcId();
         String s;
         if (j == -3 || b0 == -3) {
            s = mResources.findNpcForQuest[3];
         } else if (Char.myCharz().taskMaint == null && Char.myCharz().ctaskId == 9 && Char.myCharz().nClass.classId == 0) {
            s = mResources.joinClassForQuest;
         } else {
            if (b0 < 0 || j < 0) {
               return;
            }

            s = mResources.findNpcForQuest[0] + Npc.npcTemplates[b0].name + mResources.findNpcForQuest[1] + TileMap.mapNames[j] + mResources.findNpcForQuest[2];
         }

         String[] astring = mFont.tahoma_7_white.splitFontArray(s, 150);

         for (int k = 0; k < astring.length; k++) {
            if (k == 0) {
               mFont.tahoma_7_white.drawString(g, astring[k], this.xstart + 5, this.yPaint = this.ystart, 0);
            } else {
               mFont.tahoma_7_white.drawString(g, astring[k], this.xstart + 5, this.yPaint += 12, 0);
            }
         }
      }

      if (this.scroll == null) {
         (this.scroll = new Scroll()).setStyle(this.indexRowMax, 12, this.xScroll, this.yScroll, this.wScroll, this.hScroll - i - 40, true, 1);
      }
   }

   public final void initTabClans() {
      if (this.isSearchClan) {
         this.currentListLength = this.clans == null ? 2 : this.clans.length + 2;
         this.clanInfo = mResources.clanList;
      } else if (this.isViewMember) {
         this.clanReport = "";
         this.currentListLength = (this.member == null ? this.myMember.size() : this.member.size()) + 2;
         this.clanInfo = mResources.member + " " + (this.currClan != null ? this.currClan.name : Char.myCharz().clan.name);
      } else if (this.isMessage) {
         this.currentListLength = ClanMessage.vMessage.size() + 2;
         this.clanInfo = mResources.message;
         this.clanReport = "";
      }

      if (Char.myCharz().clan == null) {
         this.clansOption = new String[][]{mResources.findClanTwoLine, mResources.createClanTwoLine};
      } else if (!this.isViewMember) {
         if (this.myMember.size() > 1) {
            this.clansOption = new String[][]{mResources.clanChatTwoLine, mResources.requestBeanTwoLine, mResources.memberTwoLine};
         } else {
            this.clansOption = new String[][]{mResources.memberTwoLine};
         }
      } else if (Char.myCharz().role > 0) {
         this.clansOption = new String[][]{mResources.messageTwoLine, mResources.leaveClanTwoLine};
      } else if (this.myMember.size() > 1) {
         this.clansOption = new String[][]{mResources.messageTwoLine, mResources.leaveClanTwoLine, mResources.sloganTwoLine, mResources.iconTwoLine};
      } else {
         this.clansOption = new String[][]{mResources.messageTwoLine, mResources.sloganTwoLine, mResources.iconTwoLine};
      }

      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }
   }

   public final void setTabMessage() {
      this.currentListLength = this.logChat.size() + 1;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public void paintShop(mGraphics g) {
      try {
         if (this.type == 1 && this.currentTabIndex == this.currentTabName.length - 1 && GameCanvas.panel2 == null && this.typeShop != 2) {
            this.paintInventory(g);
         } else {
            g.setColor(16711680);
            g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
            if (this.typeShop == 2 && this.equals(GameCanvas.panel)) {
               if (this.currentTabIndex <= 3 && GameCanvas.isTouch) {
                  if (this.cmy < -50) {
                     GameCanvas.paintShukiren(this.xScroll + this.wScroll / 2, this.yScroll + 30, g);
                  } else if (this.cmy < 0) {
                     mFont.tahoma_7_grey.drawString(g, mResources.pullDownToLoadMore, this.xScroll + this.wScroll / 2, this.yScroll + 15, 2);
                  } else if (this.cmyLim >= 0) {
                     if (this.cmy > this.cmyLim + 50) {
                        GameCanvas.paintShukiren(this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll - 30, g);
                     } else if (this.cmy > this.cmyLim) {
                        mFont.tahoma_7_grey.drawString(g, mResources.pullUpToLoadMore, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll - 25, 2);
                     }
                  }
               }

               if (Char.myCharz().arrItemShop[this.currentTabIndex].length == 0 && this.type != 17) {
                  mFont.tahoma_7_grey.drawString(g, mResources.noItemForSale, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll / 2 - 10, 2);
                  return;
               }
            }

            g.translate(0, -this.cmy);
            Item[] aitem = Char.myCharz().arrItemShop[this.currentTabIndex];
            if (this.typeShop == 2 && (this.currentTabIndex == 4 || this.type == 17) && (aitem = Char.myCharz().arrItemShop[4]).length == 0) {
               mFont.tahoma_7_grey.drawString(g, mResources.noItemForSale, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll / 2 - 10, 2);
            } else if (this.shopGrid()) {
               this.paintShopGrid(g, aitem); // the items as a grid of cells (client-ui.md 3.3.1)
               this.paintScrollArrow(g);
            } else {
               int i = aitem.length;

               for (int j = 0; j < i; j++) {
                  int k = this.xScroll + 26;
                  int l = this.yScroll + j * this.ITEM_HEIGHT;
                  int i1 = this.wScroll - 26;
                  int j1 = this.ITEM_HEIGHT - 1;
                  int k1 = this.xScroll;
                  int l1 = this.yScroll + j * this.ITEM_HEIGHT;
                  int i2 = this.ITEM_HEIGHT - 1;
                  if (l - this.cmy <= this.yScroll + this.hScroll && l - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
                     g.setColor(j == this.selected ? 16383818 : 15196114);
                     g._fillRect(k, l, i1, j1);
                     g.setColor(j == this.selected ? 9541120 : 9993045);
                     g._fillRect(k1, l1, 24, i2);
                     Item item;
                     if ((item = aitem[j]) != null) {
                        String s = "";
                        mFont mfontxxxxxx = mFont.tahoma_7_green2;
                        if (item.isMe != 0
                           && this.typeShop == 2
                           && this.currentTabIndex <= 3
                           && !this.equals(GameCanvas.panel2)
                           && item.template.name.length() < 20) {
                           mfontxxxxxx = mFont.tahoma_7b_green;
                        }

                        if (item.itemOption != null) {
                           for (int j2 = 0; j2 < item.itemOption.length; j2++) {
                              if (item.itemOption[j2].optionTemplate.id == 72) {
                                 s = " [+" + item.itemOption[j2].param + "]";
                              }

                              if (item.itemOption[j2].optionTemplate.id == 41) {
                                 if (item.itemOption[j2].param == 1) {
                                    mfontxxxxxx = GetFont(0);
                                 } else if (item.itemOption[j2].param == 2) {
                                    mfontxxxxxx = GetFont(2);
                                 } else if (item.itemOption[j2].param == 3) {
                                    mfontxxxxxx = GetFont(8);
                                 } else if (item.itemOption[j2].param == 4) {
                                    mfontxxxxxx = GetFont(7);
                                 }
                              }
                           }
                        }

                        mfontxxxxxx.drawString(g, item.template.name + s, k + 5, l + 1, 0);
                        String s1 = "";
                        if (item.itemOption != null && item.itemOption.length > 0) {
                           if (item.itemOption[0] != null && item.itemOption[0].optionTemplate.id != 102 && item.itemOption[0].optionTemplate.id != 107) {
                              s1 = s1 + item.itemOption[0].getOptionString();
                           }

                           mFont mfontx = mFont.tahoma_7_blue;
                           if (item.compare < 0 && item.template.type != 5) {
                              mfontx = mFont.tahoma_7_red;
                           }

                           if (this.typeShop == 2 && item.itemOption.length > 1 && item.buyType != -1) {
                              s1 = s1;
                           }

                           if (this.typeShop != 2 || this.typeShop == 2 && item.buyType <= 1) {
                              mfontx.drawString(g, s1, k + 5, l + 11, 0);
                           }
                        }

                        if (item.buySpec > 0) {
                           SmallImage.drawSmallImage(g, item.iconSpec, k + i1 - 7, l + 9, 0, 3);
                           mFont.tahoma_7b_blue.drawString(g, Res.formatNumber2(item.buySpec), k + i1 - 15, l + 1, 1);
                        }

                        if (item.buyCoin != 0 || item.buyGold != 0) {
                           if (this.typeShop != 2 && item.powerRequire == 0L) {
                              if (item.buyCoin > 0 && item.buyGold > 0) {
                                 if (item.buyCoin > 0) {
                                    g.drawImage(imgTienHoa, k + i1 - 7, l + 7, 3);
                                    mFont.tahoma_7b_yellow.drawString(g, Res.formatNumber2(item.buyCoin), k + i1 - 15, l + 1, 1);
                                 }

                                 if (item.buyGold > 0) {
                                    g.drawImage(imgTicket, k + i1 - 7, l + 7 + 11, 3);
                                    mFont.tahoma_7b_green.drawString(g, Res.formatNumber2(item.buyGold), k + i1 - 15, l + 12, 1);
                                 }
                              } else {
                                 if (item.buyCoin > 0) {
                                    g.drawImage(imgTienHoa, k + i1 - 7, l + 7, 3);
                                    mFont.tahoma_7b_yellow.drawString(g, Res.formatNumber2(item.buyCoin), k + i1 - 15, l + 1, 1);
                                 }

                                 if (item.buyGold > 0) {
                                    g.drawImage(imgTicket, k + i1 - 7, l + 7, 3);
                                    mFont.tahoma_7b_green.drawString(g, Res.formatNumber2(item.buyGold), k + i1 - 15, l + 1, 1);
                                 }
                              }
                           }

                           if (this.typeShop == 2 && this.currentTabIndex <= 3 && !this.equals(GameCanvas.panel2)) {
                              if (item.buyCoin > 0 && item.buyGold > 0) {
                                 if (item.buyCoin > 0) {
                                    g.drawImage(imgTienHoa, k + i1 - 7, l + 7, 3);
                                    mFont mfontx;
                                    if (Char.myCharz().xu < item.buyCoin) {
                                       mfontx = mFont.tahoma_7b_red;
                                    } else {
                                       mfontx = mFont.tahoma_7b_yellow;
                                    }

                                    mfontx.drawString(g, Res.formatNumber(item.buyCoin), k + i1 - 15, l + 1, 1);
                                 }

                                 if (item.buyGold > 0) {
                                    g.drawImage(imgTicket, k + i1 - 7, l + 7 + 11, 3);
                                    mFont mfontx;
                                    if (Char.myCharz().luong < item.buyGold) {
                                       mfontx = mFont.tahoma_7b_red;
                                    } else {
                                       mfontx = mFont.tahoma_7b_green;
                                    }

                                    mfontx.drawString(g, Res.formatNumber(item.buyGold), k + i1 - 15, l + 12, 1);
                                 }
                              } else {
                                 if (item.buyCoin > 0) {
                                    g.drawImage(imgTienHoa, k + i1 - 7, l + 7, 3);
                                    mFont mfontx;
                                    if (Char.myCharz().xu < item.buyCoin) {
                                       mfontx = mFont.tahoma_7b_red;
                                    } else {
                                       mfontx = mFont.tahoma_7b_yellow;
                                    }

                                    mfontx.drawString(g, Res.formatNumber(item.buyCoin), k + i1 - 15, l + 1, 1);
                                 }

                                 if (item.buyGold > 0) {
                                    g.drawImage(imgTicket, k + i1 - 7, l + 7, 3);
                                    mFont mfontx;
                                    if (Char.myCharz().luong < item.buyGold) {
                                       mfontx = mFont.tahoma_7b_red;
                                    } else {
                                       mfontx = mFont.tahoma_7b_green;
                                    }

                                    mfontx.drawString(g, Res.formatNumber(item.buyGold), k + i1 - 15, l + 1, 1);
                                 }

                                 try {
                                    mFont mfontx = mFont.tahoma_7b_green;
                                    if (!Char.myCharz().cName.equals(item.nameNguoiKyGui)) {
                                       mfontx = mFont.tahoma_7b_green;
                                    }

                                    mfontx.drawString(g, item.nameNguoiKyGui, k + i1, l + 1 + mFont.tahoma_7b_red.getWidth(), 1);
                                 } catch (Exception exception) {
                                 }
                              }
                           }
                        }

                        SmallImage.drawSmallImage(g, item.template.iconID, k1 + 12, l1 + i2 / 2, 0, 3);
                        nro.hook.ui.UiItemCell.quantity(g, item, k1 + 24, l1 + i2); // Control Manager: UI (a pill under the quantity)
                        nro.hook.ui.UiItemCell.time(g, item, k1 + 23, l1 + 1); // Control Manager: UI (time left)

                        if (item.newItem && GameCanvas.gameTick % 10 > 5) {
                           g.drawImage(imgNew, k1 + 12, l + 19, 3);
                        }
                     }

                     if (this.typeShop == 2 && (this.equals(GameCanvas.panel2) || this.currentTabIndex == 4) && item.buyType != 0) {
                        if (item.buyType == 1) {
                           mFont.tahoma_7_green.drawString(g, mResources.selling, k + i1 - 5, l + 1, 1);
                           if (item.buyCoin != -1) {
                              g.drawImage(imgTienHoa, k + i1 - 7, l + 19, 3);
                              mFont.tahoma_7b_yellow.drawString(g, Res.formatNumber(item.buyCoin), k + i1 - 15, l + 13, 1);
                           } else if (item.buyGold != -1) {
                              g.drawImage(imgLuong, k + i1 - 7, l + 17, 3);
                              mFont.tahoma_7b_red.drawString(g, Res.formatNumber(item.buyGold), k + i1 - 15, l + 11, 1);
                           }
                        } else if (item.buyType == 2) {
                           mFont.tahoma_7b_blue.drawString(g, mResources.sold, k + i1 - 5, l + 1, 1);
                           if (item.buyCoin != -1) {
                              g.drawImage(imgTienHoa, k + i1 - 7, l + 17, 3);
                              mFont.tahoma_7b_yellow.drawString(g, Res.formatNumber(item.buyCoin), k + i1 - 15, l + 11, 1);
                           } else if (item.buyGold != -1) {
                              g.drawImage(imgLuong, k + i1 - 7, l + 17, 3);
                              mFont.tahoma_7b_red.drawString(g, Res.formatNumber(item.buyGold), k + i1 - 15, l + 11, 1);
                           }
                        }
                     }

                     this.paintShopStep = 7;
                  }
               }

               this.paintShopStep = 8;
               this.paintScrollArrow(g);
               this.paintShopStep = 9;
            }
         }
      } catch (Exception exception1) {
         exception1.printStackTrace();
         System.out.println("tt >>:" + this.paintShopStep);
      }
   }

   public final int getCompare(Item item) {
      if (item == null) {
         return -1;
      }

      if (!item.isTypeBody()) {
         return 0;
      }

      if (item.itemOption == null) {
         return -1;
      }

      ItemOption itemoption;
      if ((itemoption = item.itemOption[0]).optionTemplate.id == 22) {
         itemoption.optionTemplate = GameScr.gI().iOptionTemplates[6];
         ItemOption itemoption1 = itemoption;
         itemoption1.param *= 1000;
      }

      if (itemoption.optionTemplate.id == 23) {
         itemoption.optionTemplate = GameScr.gI().iOptionTemplates[7];
         ItemOption itemoption3 = itemoption;
         itemoption3.param *= 1000;
      }

      Item item1 = null;

      for (int i = 0; i < Char.myCharz().arrItemBody.length; i++) {
         Item item1x = Char.myCharz().arrItemBody[i];
         if (itemoption.optionTemplate.id == 22) {
            itemoption.optionTemplate = GameScr.gI().iOptionTemplates[6];
            ItemOption itemoption2 = itemoption;
            itemoption2.param *= 1000;
         }

         if (itemoption.optionTemplate.id == 23) {
            itemoption.optionTemplate = GameScr.gI().iOptionTemplates[7];
            ItemOption itemoption4 = itemoption;
            itemoption4.param *= 1000;
         }

         if (item1x != null && item1x.itemOption != null && item1x.template.type == item.template.type) {
            item1 = item1x;
            break;
         }
      }

      if (item1 == null) {
         Res.outz("5");
         return itemoption.param;
      }

      int j;
      if (item1 != null && item1.itemOption != null) {
         j = itemoption.param - item1.itemOption[0].param;
      } else {
         j = itemoption.param;
      }

      return j;
   }

   public final void setTypePetMain() {
      this.type = 21;
      if (GameCanvas.panel2 != null) {
         boxPet = mResources.petTabNamesShort;
      } else {
         boxPet = mResources.petTabNames;
      }

      this.tabName[21] = boxPet;
      if (Char.myCharz().cgender == 1) {
         this.strStatus = new String[]{
            mResources.follow, mResources.defend, mResources.attack, mResources.goHome, mResources.fusion, mResources.permanentFusion
         };
      } else {
         this.strStatus = new String[]{mResources.follow, mResources.defend, mResources.attack, mResources.goHome, mResources.fusion};
      }

      this.setType(2);
      if (this.currentTabIndex == 0) {
         this.setTabPetInventory();
      }

      if (this.currentTabIndex == 1) {
         this.setTabPetStatus();
      }

      if (this.currentTabIndex == 2) {
         this.setTabInventory(true);
      }
   }

   public static mFont GetFont(int color) {
      mFont mfont = mFont.tahoma_7;
      switch (color) {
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
      }

      return mfont;
   }

   public ClanMessage getCurrMessage() {
      if (this.selected < 2) {
         return null;
      } else {
         return this.selected > ClanMessage.vMessage.size() + 1 ? null : (ClanMessage)ClanMessage.vMessage.elementAt(this.selected - 2);
      }
   }

   public final void onChatFromMe(String text, String to) {
      {
         if (this.chatTField.tfChat.getText() == null || this.chatTField.tfChat.getText().equals("") || text.equals("") || text == null) {
            this.chatTField.isShow = false;
         } else if (this.chatTField.strChat.equals(mResources.inputClanName)) {
            InfoDlg.showWait();
            this.chatTField.isShow = false;
            Service.gI().searchClan(text);
         } else if (this.chatTField.strChat.equals(mResources.clanChat)) {
            InfoDlg.showWait();
            this.chatTField.isShow = false;
            Service.gI().clanMessage(0, text, -1);
         } else if (this.chatTField.strChat.equals(mResources.inputNewClanName)) {
            if (this.chatTField.tfChat.getText() == "") {
               GameScr.info1.addInfo(mResources.pleaseInputClanName, 0);
            } else {
               if (this.tabIcon == null) {
                  this.tabIcon = new TabClanIcon();
               }

               this.tabIcon.name = this.chatTField.tfChat.getText();
               this.tabIcon.show(false);
               this.chatTField.isShow = false;
            }
         } else if (this.chatTField.strChat.equals(mResources.inputClanSlogan)) {
            if (this.chatTField.tfChat.getText() == "") {
               GameScr.info1.addInfo(mResources.pleaseInputClanSlogan, 0);
            } else {
               Service.gI().getClan((byte)4, Char.myCharz().clan.imgID, this.chatTField.tfChat.getText());
               this.chatTField.isShow = false;
            }
         } else if (this.chatTField.strChat.equals(mResources.inputProtectCode)) {
            try {
               int i = Integer.parseInt(this.chatTField.tfChat.getText());
               this.chatTField.isShow = false;
               this.chatTField.tfChat.setIputType(0);
               this.hide();
               if (this.chatTField.tfChat.getText().length() == 6 && !this.chatTField.tfChat.getText().equals("")) {
                  Service.gI().setLockInventory(i);
                  this.chatTField.isShow = false;
                  this.chatTField.tfChat.setIputType(0);
                  this.hide();
               } else {
                  GameCanvas.startOKDlg(mResources.protectCodeLength6);
               }
            } catch (Exception exception4) {
               GameCanvas.startOKDlg(mResources.ALERT_PRIVATE_PASS_2);
            }
         } else if (this.chatTField.strChat.equals(mResources.world_channel_5_luong)) {
            if (!this.chatTField.tfChat.getText().equals("")) {
               Service.gI().chatGlobal(this.chatTField.tfChat.getText());
               this.chatTField.isShow = false;
               this.hide();
            }
         } else if (this.chatTField.strChat.equals(mResources.chat_player)) {
            this.chatTField.isShow = false;
            InfoItem infoitem = null;
            if (this.type == 8) {
               infoitem = (InfoItem)this.logChat.elementAt(this.currInfoItem);
            } else if (this.type == 11) {
               infoitem = (InfoItem)this.vFriend.elementAt(this.currInfoItem);
            }

            if (infoitem.charInfo.charID != Char.myCharz().charID) {
               Service.gI().chatPlayer(text, infoitem.charInfo.charID);
            }
         } else if (this.chatTField.strChat.equals(mResources.inputTradeQuantity)) {
            int j;
            try {
               j = Integer.parseInt(this.chatTField.tfChat.getText());
            } catch (Exception exception3) {
               GameCanvas.startOKDlg(mResources.wrongQuantityInput);
               this.chatTField.isShow = false;
               this.chatTField.tfChat.setIputType(0);
               return;
            }

            if (j > 0 && j <= this.currItem.quantity) {
               this.currItem.isSelect = true;
               Item item;
               (item = new Item()).template = this.currItem.template;
               item.quantity = j;
               item.indexUI = this.currItem.indexUI;
               item.itemOption = this.currItem.itemOption;
               GameCanvas.panel.vMyGD.addElement(item);
               Service.gI().giaodich((byte)2, -1, (byte)item.indexUI, item.quantity);
               this.chatTField.isShow = false;
               this.chatTField.tfChat.setIputType(0);
            } else {
               GameCanvas.startOKDlg(mResources.wrongQuantityInput);
               this.chatTField.isShow = false;
               this.chatTField.tfChat.setIputType(0);
            }
         } else if (this.chatTField.strChat == mResources.inputTradeMoney) {
            int k;
            try {
               k = Integer.parseInt(this.chatTField.tfChat.getText());
            } catch (Exception exception2) {
               GameCanvas.startOKDlg(mResources.wrongMoneyInput);
               this.chatTField.isShow = false;
               this.chatTField.tfChat.setIputType(0);
               return;
            }

            if (k > Char.myCharz().xu) {
               GameCanvas.startOKDlg(mResources.notEnoughMoneyRetry);
               this.chatTField.isShow = false;
               this.chatTField.tfChat.setIputType(0);
            } else {
               this.moneyGD = k;
               Service.gI().giaodich((byte)2, -1, (byte)-1, k);
               this.chatTField.isShow = false;
               this.chatTField.tfChat.setIputType(0);
            }
         } else if (this.chatTField.strChat.equals(mResources.sellForGold)) {
            try {
               Service.gI().kigui((byte)0, this.currItem.itemId, (byte)0, Integer.parseInt(this.chatTField.tfChat.getText()), 1);
            } catch (Exception exception1) {
               GameCanvas.startOKDlg(mResources.wrongMoneyInput);
            }

            this.chatTField.isShow = false;
         } else if (this.chatTField.strChat.equals(mResources.sellForGold + " ")) {
            try {
               Service.gI().kigui((byte)0, this.currItem.itemId, (byte)0, Integer.parseInt(this.chatTField.tfChat.getText()), this.currItem.quantilyToBuy);
            } catch (Exception exception) {
               GameCanvas.startOKDlg(mResources.wrongMoneyInput);
            }

            this.chatTField.isShow = false;
         } else if (this.chatTField.strChat.equals(mResources.sellForNgoc)) {
            this.doNotiRuby(0);
            this.chatTField.isShow = false;
         } else if (this.chatTField.strChat.equals(mResources.sellForNgoc + "  ")) {
            this.doNotiRuby(1);
            this.chatTField.isShow = false;
         } else if (this.chatTField.strChat.equals(mResources.inputQuantity + " ")) {
            this.currItem.quantilyToBuy = Integer.parseInt(this.chatTField.tfChat.getText());
            if (this.currItem.quantilyToBuy > this.currItem.quantity) {
               GameCanvas.startOKDlg(mResources.wrongQuantityInput);
            } else {
               this.isKiguiXu = true;
               this.chatTField.isShow = false;
            }
         } else if (this.chatTField.strChat.equals(mResources.inputQuantity + "  ")) {
            this.currItem.quantilyToBuy = Integer.parseInt(this.chatTField.tfChat.getText());
            if (this.currItem.quantilyToBuy > this.currItem.quantity) {
               GameCanvas.startOKDlg(mResources.wrongQuantityInput);
               return;
            }

            this.isKiguiLuong = true;
            this.chatTField.isShow = false;
         }
      }
   }

   /**
    * The bag (worn items as the stock list rows, then the bag) as one M x N grid instead of pages of 20 rows (Control Manager request,
    * docs/control-manager/enhance-plan.md 3): the header shows how full the bag is, a cell holds the icon, its level
    * and quantity; the name and options appear in the detail popup when a cell is chosen. Selection indexes are the
    * list's (0 = header, 1.. = items), so every action on an item works as before.
    */
   public void paintInventory(mGraphics g) {
      Item[] bag = Char.myCharz().arrItemBag;
      this.paintItemGrid(g, Char.myCharz().arrItemBody, bag, "Hành trang " + used(bag) + "/" + bag.length, 89 - 10);
   }

   private static int used(Item[] items) {
      int n = 0;
      for (int i = 0; i < items.length; i++) {
         if (items[i] != null) n++;
      }

      return n;
   }

   /**
    * Items under a fixed header bar at headerY: first (worn items) as the stock list rows, then second as one M x N
    * grid. List index 0 is the header, 1..first.length the rows, then the cells, as the paged list had them.
    */
   private void paintItemGrid(mGraphics g, Item[] aitem, Item[] aitem1, String header, int headerY) {
      this.invGrid = true;
      this.invRows = aitem.length;
      g.setColor(16711680);
      int count = aitem.length + aitem1.length;
      this.currentListLength = this.invListLength(count);
      this.TAB_W_NEW = this.wScroll;
      int k = this.selected == 0 ? (GameCanvas.gameTick % 10 < 7 ? -1 : 0) : 0;
      g.setColor(16383818);
      g.fillRect(this.xScroll, k + headerY, this.wScroll - 1, 21);
      g.setColor(13524492);
      g.fillRect(this.xScroll, k + headerY + 21 - 3, this.wScroll - 1, 3);
      mFont.tahoma_7b_dark.drawString(g, header, this.xScroll + this.wScroll / 2, k + headerY + 2, 2);
      g.setClip(this.xScroll, this.yScroll + 21, this.wScroll, this.hScroll - 21);
      g.translate(0, -this.cmy);
      int cols = this.invCols();
      int cell = this.invCell();

      try {
         for (int k3 = 1; k3 < this.currentListLength; k3++) {
            if (k3 <= aitem.length) {
               int ry = this.yScroll + k3 * this.ITEM_HEIGHT;
               if (ry - this.cmy <= this.yScroll + this.hScroll && ry - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
                  this.paintItemRow(g, aitem[k3 - 1], k3, ry);
               }

               continue;
            }

            int idx = k3 - 1 - aitem.length;
            int x = this.xScroll + idx % cols * cell;
            int y = this.yScroll + this.ITEM_HEIGHT * (aitem.length + 1) + idx / cols * cell;
            if (y - this.cmy > this.yScroll + this.hScroll || y - this.cmy < this.yScroll - cell) {
               continue;
            }

            Item item = aitem1[idx];
            int bg = k3 == this.selected ? 16383818 : 15723751;
            if (item != null && item.itemOption != null) {
               for (int l2 = 0; l2 < item.itemOption.length; l2++) {
                  byte b0 = getColorItemUpgrade(item.itemOption[l2].param);
                  if (item.itemOption[l2].optionTemplate.id == 72 && item.itemOption[l2].param > 0 && getColorItemBg(b0) != -1) {
                     bg = getColorItemBg(b0);
                  }
               }
            }

            g.setColor(bg);
            g._fillRect(x + 1, y + 1, cell - 2, cell - 2);
            g.setColor(k3 == this.selected ? 9541120 : 11837316);
            g.drawRect(x + 1, y + 1, cell - 3, cell - 3);
            if (item == null) {
               continue;
            }

            if (item.isSelect && GameCanvas.panel.type == 12) {
               g.setColor(k3 == this.selected ? 7040779 : 6047789);
               g._fillRect(x + 2, y + 2, cell - 4, cell - 4);
            }

            SmallImage.drawSmallImage(g, item.template.iconID, x + cell / 2, y + cell / 2, 0, 3);
            String level = "";
            if (item.itemOption != null) {
               for (int j4 = 0; j4 < item.itemOption.length; j4++) {
                  if (item.itemOption[j4].optionTemplate.id == 72) {
                     level = "+" + item.itemOption[j4].param;
                  }

                  this.paintOptItem(g, item.itemOption[j4].optionTemplate.id, x + 1, y + 1, cell - 2);
                  paintOptSlotItem(g, item.itemOption[j4].optionTemplate.id, item.itemOption[j4].param, x + 1, y + 1, cell - 2, cell - 2);
               }
            }

            if (level.length() > 0) {
               mFont.tahoma_7_green2.drawString(g, level, x + 3, y + 2, 0);
            }

            nro.hook.ui.UiItemCell.quantity(g, item, x + cell - 3, y + cell - 3); // Control Manager: UI (a pill under the quantity)
            nro.hook.ui.UiItemCell.time(g, item, x + cell - 3, y + 3); // Control Manager: UI (time left)
         }
      } catch (Exception exception) {
      }

      this.paintScrollArrow(g);
   }

   /** One worn item as the stock list row: icon box, name with level, first options. */
   private void paintItemRow(mGraphics g, Item item, int k3, int l) {
      int l3 = this.xScroll + 36;
      int i1 = this.wScroll - 36;
      int j1 = this.ITEM_HEIGHT - 1;
      int k1 = this.xScroll;
      g.setColor(k3 == this.selected ? 16383818 : 15196114);
      g._fillRect(l3, l, i1, j1);
      g.setColor(k3 == this.selected ? 9541120 : 9993045);
      if (item != null && item.itemOption != null) {
         for (int l2 = 0; l2 < item.itemOption.length; l2++) {
            byte b0 = getColorItemUpgrade(item.itemOption[l2].param);
            if (item.itemOption[l2].optionTemplate.id == 72 && item.itemOption[l2].param > 0 && getColorItemBg(b0) != -1) {
               g.setColor(getColorItemBg(b0));
            }
         }
      }

      g._fillRect(k1, l, 34, j1);
      if (item == null) {
         return;
      }

      if (item.isSelect && GameCanvas.panel.type == 12) {
         g.setColor(k3 == this.selected ? 7040779 : 6047789);
         g._fillRect(k1, l, 34, j1);
      }

      String s = "";
      if (item.itemOption != null) {
         for (int i4 = 0; i4 < item.itemOption.length; i4++) {
            if (item.itemOption[i4].optionTemplate.id == 72) {
               s = " [+" + item.itemOption[i4].param + "]";
            }
         }
      }

      Item.paintItemIdName(g, item, s, l3, l, l3 + i1);
      if (item.itemOption != null) {
         String s1 = "";
         if (item.itemOption.length > 0
            && item.itemOption[0] != null
            && item.itemOption[0].optionTemplate.id != 102
            && item.itemOption[0].optionTemplate.id != 107) {
            s1 = s1 + item.itemOption[0].getOptionString();
         }

         if (item.itemOption.length > 1 && item.itemOption[1] != null && item.itemOption[1].optionTemplate.id != 102
            && item.itemOption[1].optionTemplate.id != 107) {
            s1 = s1 + "," + item.itemOption[1].getOptionString();
         }

         (item.compare < 0 && item.template.type != 5 ? mFont.tahoma_7_red : mFont.tahoma_7_blue).drawString(g, s1, l3 + 5, l + 11, 0);
      }

      SmallImage.drawSmallImage(g, item.template.iconID, k1 + 17, l + j1 / 2, 0, 3);
      if (item.itemOption != null) {
         for (int j4 = 0; j4 < item.itemOption.length; j4++) {
            this.paintOptItem(g, item.itemOption[j4].optionTemplate.id, k1, l, j1);
         }

         for (int k4 = 0; k4 < item.itemOption.length; k4++) {
            paintOptSlotItem(g, item.itemOption[k4].optionTemplate.id, item.itemOption[k4].param, k1, l, 34, j1);
         }
      }

      nro.hook.ui.UiItemCell.quantity(g, item, k1 + 34, l + j1); // Control Manager: UI (a pill under the quantity)
      nro.hook.ui.UiItemCell.time(g, item, k1 + 33, l + 1); // Control Manager: UI (time left)
   }

   /**
    * The shop's items as a grid (client-ui.md 3.3.1, UiShopGrid): the new HUD, an NPC shop (not Ký gửi, whose pages
    * load by dragging past the list's edge), a tab of items (not the bag tab). Touch, keys and the menu's place follow
    * the cells; a cell is the list index the stock row was, so the tap opens the same buy menu.
    */
   public boolean shopGrid() {
      return this.type == 1 && this.currentTabName != null
         && nro.hook.ui.UiShopGrid.on(this.type, this.typeShop, this.currentTabIndex, this.currentTabName.length, GameCanvas.panel2 == null);
   }

   /** The shop's items as cells (UiZoneGrid's geometry): icon, level, the price under it; the name is in the detail. */
   private void paintShopGrid(mGraphics g, Item[] aitem) {
      int cols = nro.hook.ui.UiZoneGrid.cols(this.wScroll);
      int cell = nro.hook.ui.UiZoneGrid.cell(this.wScroll);
      for (int j = 0; j < aitem.length; j++) {
         int x = this.xScroll + j % cols * cell;
         int y = this.yScroll + j / cols * cell;
         if (y - this.cmy > this.yScroll + this.hScroll || y - this.cmy < this.yScroll - cell) {
            continue;
         }

         Item item = aitem[j];
         int bg = j == this.selected ? 16383818 : 15723751;
         if (item != null && item.itemOption != null) {
            for (int l2 = 0; l2 < item.itemOption.length; l2++) {
               byte b0 = getColorItemUpgrade(item.itemOption[l2].param);
               if (item.itemOption[l2].optionTemplate.id == 72 && item.itemOption[l2].param > 0 && getColorItemBg(b0) != -1) {
                  bg = getColorItemBg(b0);
               }
            }
         }

         g.setColor(bg);
         g._fillRect(x + 1, y + 1, cell - 2, cell - 2);
         g.setColor(j == this.selected ? 9541120 : 11837316);
         g.drawRect(x + 1, y + 1, cell - 3, cell - 3);
         if (item == null) {
            continue;
         }

         SmallImage.drawSmallImage(g, item.template.iconID, x + cell / 2, y + cell / 2 - 5, 0, 3);
         String level = "";
         if (item.itemOption != null) {
            for (int j4 = 0; j4 < item.itemOption.length; j4++) {
               if (item.itemOption[j4].optionTemplate.id == 72) {
                  level = "+" + item.itemOption[j4].param;
               }
            }
         }

         if (level.length() > 0) {
            mFont.tahoma_7_green2.drawString(g, level, x + 3, y + 2, 0);
         }

         nro.hook.ui.UiItemCell.time(g, item, x + cell - 3, y + 3); // Control Manager: UI (time left)
         int kind = nro.hook.ui.UiShopGrid.priceKind(item.buySpec, item.buyGold, item.buyCoin, item.powerRequire);
         if (kind != nro.hook.ui.UiShopGrid.NONE) {
            long price = kind == nro.hook.ui.UiShopGrid.SPEC ? item.buySpec : kind == nro.hook.ui.UiShopGrid.GEM ? item.buyGold : item.buyCoin;
            mFont pf = kind == nro.hook.ui.UiShopGrid.SPEC ? mFont.tahoma_7b_blue : kind == nro.hook.ui.UiShopGrid.GEM ? mFont.tahoma_7b_green : mFont.tahoma_7b_yellow;
            pf.drawString(g, Res.formatNumber2(price), x + cell / 2, y + cell - 13, 2);
         }

         if (item.newItem && GameCanvas.gameTick % 10 > 5) {
            g.drawImage(imgNew, x + cell / 2, y + cell - 6, 3);
         }
      }
   }

   /** The bag grid is shown (set by paintInventory, cleared at each paint): touch and keys work on cells. */
   public boolean invGrid;

   /** The zone panel (type 3) shows UiZoneGrid's grid (set by setTabZone): touch and keys work on cells. */
   public boolean zoneGrid;

   /** List rows (worn items) above the grid: list indexes 1..invRows are rows, the next ones cells. */
   private int invRows;

   private int invCols() {
      return Math.max(4, this.wScroll / 38);
   }

   private int invCell() {
      return this.wScroll / this.invCols();
   }

   /** One page holding every body and bag item: list length (header + items). */
   private int invListLength(int count) {
      this.size_tab = 1;
      this.newSelected = 0;
      return count + 1;
   }

   /** Height of the header, rows list rows and the grid of the other count - rows items. */
   private int invContentHeight(int rows, int count) {
      this.invRows = rows;
      return this.ITEM_HEIGHT * (rows + 1) + (count - rows + this.invCols() - 1) / this.invCols() * this.invCell();
   }

   /** Top of a list index's row or cell within the scrolled content (0 for the header). */
   private int invRowY(int index) {
      if (index <= this.invRows) {
         return index <= 0 ? 0 : index * this.ITEM_HEIGHT;
      }

      return this.ITEM_HEIGHT * (this.invRows + 1) + (index - 1 - this.invRows) / this.invCols() * this.invCell();
   }

   /** Height of a list index's row or cell. */
   private int invItemHeight(int index) {
      return index <= this.invRows ? this.ITEM_HEIGHT : this.invCell();
   }

   /** The list index under a point: a row of the list, or a cell of the bag grid (-1 beside the grid). */
   public int listIndexAt(int px, int py) {
      if (this.zoneGrid && this.type == 3 || this.shopGrid()) {
         return nro.hook.ui.UiZoneGrid.indexAt(px - this.xScroll, this.cmtoY + py - this.yScroll, this.wScroll, this.currentListLength);
      }

      if (!this.invGrid) {
         return (this.cmtoY + py - this.yScroll) / this.ITEM_HEIGHT;
      }

      int y = this.cmtoY + py - this.yScroll - this.ITEM_HEIGHT;
      if (y < 0) {
         return 0;
      }

      if (y < this.invRows * this.ITEM_HEIGHT) {
         return y / this.ITEM_HEIGHT + 1;
      }

      y -= this.invRows * this.ITEM_HEIGHT;
      int col = (px - this.xScroll) / this.invCell();
      if (px < this.xScroll || col >= this.invCols()) {
         return -1;
      }

      return y / this.invCell() * this.invCols() + col + 1 + this.invRows;
   }

   public void paintClans(mGraphics g) {
      try {
         g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
         g.translate(-this.cmx, -this.cmy);
         g.setColor(0);
         int i = this.xScroll + this.wScroll / 2 - this.clansOption.length * this.TAB_W / 2;
         if (this.currentListLength == 2) {
            mFont.tahoma_7_green2
               .drawString(g, this.clanReport, this.xScroll + this.wScroll / 2, this.yScroll + 24 + this.hScroll / 2 - mFont.tahoma_7.getWidth() / 2, 2);
            if (this.isMessage && this.myMember.size() == 1) {
               for (int j = 0; j < mResources.fd_array_2.length; j++) {
                  mFont.tahoma_7b_dark
                     .drawString(
                        g,
                        mResources.fd_array_2[j],
                        this.xScroll + this.wScroll / 2,
                        this.yScroll + 24 + this.hScroll / 2 - mResources.fd_array_2.length * 12 / 2 + j * 12,
                        2
                     );
               }
            }
         }

         if (this.isMessage) {
            this.currentListLength = ClanMessage.vMessage.size() + 2;
         }

         for (int l2 = 0; l2 < this.currentListLength; l2++) {
            int k = this.xScroll;
            int l = this.yScroll + l2 * this.ITEM_HEIGHT;
            int i1 = this.ITEM_HEIGHT - 1;
            int j1 = this.xScroll + 24;
            int k1 = this.yScroll + l2 * this.ITEM_HEIGHT;
            int l1 = this.wScroll - 24;
            int i2 = this.ITEM_HEIGHT - 1;
            if (k1 - this.cmy <= this.yScroll + this.hScroll && k1 - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
               if (l2 == 0) {
                  for (int i3 = 0; i3 < this.clansOption.length; i3++) {
                     g.setColor(i3 == this.cSelected && l2 == this.selected ? 16383818 : 15723751);
                     g._fillRect(i + i3 * this.TAB_W, k1, this.TAB_W - 1, 23);

                     for (int j3 = 0; j3 < this.clansOption[i3].length; j3++) {
                        mFont.tahoma_7_grey.drawString(g, this.clansOption[i3][j3], i + i3 * this.TAB_W + this.TAB_W / 2, this.yScroll + j3 * 11, 2);
                     }
                  }
               } else if (l2 == 1) {
                  g.setColor(l2 == this.selected ? 16383818 : 15196114);
                  g._fillRect(this.xScroll, k1, this.wScroll, i2);
                  if (this.clanInfo != null) {
                     mFont.tahoma_7b_dark.drawString(g, this.clanInfo, this.xScroll + this.wScroll / 2, k1 + 6, 2);
                  }
               } else if (this.isSearchClan) {
                  if (this.clans != null && this.clans.length != 0) {
                     g.setColor(l2 == this.selected ? 16383818 : 15196114);
                     g._fillRect(j1, k1, l1, i2);
                     g.setColor(l2 == this.selected ? 9541120 : 9993045);
                     g._fillRect(k, l, 24, i1);
                     if (ClanImage.isExistClanImage(this.clans[l2 - 2].imgID)) {
                        if (ClanImage.getClanImage((short)this.clans[l2 - 2].imgID).idImage != null) {
                           SmallImage.createImage(
                              g, ClanImage.getClanImage((short)this.clans[l2 - 2].imgID).idImage[0], k + 12, l + i1 / 2, 0, StaticObj.VCENTER_HCENTER
                           );
                        }
                     } else {
                        ClanImage clanimage;
                        (clanimage = new ClanImage()).ID = this.clans[l2 - 2].imgID;
                        if (!ClanImage.isExistClanImage(clanimage.ID)) {
                           ClanImage.getClanImage(clanimage);
                        }
                     }

                     mFont.tahoma_7b_green2
                        .drawString(
                           g, this.clans[l2 - 2].name.length() > 17 ? this.clans[l2 - 2].name.substring(0, 17) + "..." : this.clans[l2 - 2].name, j1 + 5, k1, 0
                        );
                     mFont.tahoma_7_blue.drawString(g, this.clans[l2 - 2].slogan, j1 + 5, k1 + 11, 0);
                     mFont.tahoma_7_green2.drawString(g, this.clans[l2 - 2].currMember + "/" + this.clans[l2 - 2].maxMember, j1 + l1 - 5, k1, 1);
                  }
               } else if (this.isViewMember) {
                  g.setColor(l2 == this.selected ? 16383818 : 15196114);
                  g._fillRect(j1, k1, l1, i2);
                  g.setColor(l2 == this.selected ? 9541120 : 9993045);
                  g._fillRect(k, l, 24, i1);
                  Member memberx;
                  if ((memberx = (Member)(this.member != null ? this.member.elementAt(l2 - 2) : this.myMember.elementAt(l2 - 2))).headIcon != -1) {
                     SmallImage.drawSmallImage(g, memberx.headIcon, k, l, 0, 0);
                  } else {
                     Part part = GameScr.parts[memberx.head];
                     SmallImage.drawSmallImage(
                        g, part.pi[Char.CharInfo[0][0][0]].id, k + part.pi[Char.CharInfo[0][0][0]].dx, l + 3 + part.pi[Char.CharInfo[0][0][0]].dy, 0, 0
                     );
                  }

                  g.setClip(this.xScroll, this.yScroll + this.cmy, this.wScroll, this.hScroll);
                  mFont mfont = mFont.tahoma_7b_dark;
                  if (memberx.role == 0) {
                     mfont = mFont.tahoma_7b_red;
                  } else if (memberx.role == 1) {
                     mfont = mFont.tahoma_7b_green;
                  } else if (memberx.role == 2) {
                     mfont = mFont.tahoma_7b_green2;
                  }

                  mfont.drawString(g, memberx.name, j1 + 5, k1, 0);
                  mFont.tahoma_7_blue.drawString(g, mResources.power + ": " + memberx.powerPoint, j1 + 5, k1 + 11, 0);
                  SmallImage.drawSmallImage(g, 7223, j1 + l1 - 7, k1 + 12, 0, 3);
                  mFont.tahoma_7_green2.drawString(g, "" + memberx.clanPoint, j1 + l1 - 15, k1 + 6, 1);
               } else if (this.isMessage && ClanMessage.vMessage.size() != 0) {
                  ClanMessage clanmessage = (ClanMessage)ClanMessage.vMessage.elementAt(l2 - 2);
                  g.setColor(l2 == this.selected && clanmessage.option == null ? 16383818 : 15196114);
                  g._fillRect(k, l, l1 + 24, i2);
                  clanmessage.paint(g, k, l);
                  if (clanmessage.option != null) {
                     int j2 = this.xScroll + this.wScroll - 2 - clanmessage.option.length * 40;

                     for (int k2 = 0; k2 < clanmessage.option.length; k2++) {
                        if (k2 == this.cSelected && l2 == this.selected) {
                           g.drawImage(GameScr.imgLbtn2, j2 + k2 * 40 + 20, k1 + i2 / 2, StaticObj.VCENTER_HCENTER);
                           mFont.tahoma_7b_green2.drawString(g, clanmessage.option[k2], j2 + k2 * 40 + 20, k1 + 6, 2);
                        } else {
                           g.drawImage(GameScr.imgLbtnFocus2, j2 + k2 * 40 + 20, k1 + i2 / 2, StaticObj.VCENTER_HCENTER);
                           mFont.tahoma_7b_dark.drawString(g, clanmessage.option[k2], j2 + k2 * 40 + 20, k1 + 6, 2);
                        }
                     }
                  }
               }
            }
         }

         this.paintScrollArrow(g);
      } catch (Exception exception) {
      }
   }

   public final void hideNow() {
      if (this.timeShow > 0) {
         this.isClose = false;
      } else {
         this.cp = null;
         if (this.isTypeShop() || TileMap.mapID == 45) {
            Char.myCharz().resetPartTemp();
         }

         if (this.chatTField != null && this.type == 13 && this.chatTField.isShow) {
            this.chatTField = null;
         }

         if (this.type == 13 && !this.isAccept) {
            Service.gI().giaodich((byte)3, -1, (byte)-1, -1);
         }

         SoundMn.gI();
         GameScr.isPaint = true;
         TileMap.lastPlanetId = -1;
         imgMap = null;
         System.gc();
         this.isClanOption = false;
         this.isClose = true;
         this.cleanCombine();
         Hint.clickNpc();
         GameCanvas.panel2 = null;
         GameCanvas.clearAllPointerEvent();
         GameCanvas.clearKeyPressed();
         boolean flag = false;
         this.pointerDownFirstX = 0;
         this.pointerDownTime = 0;
         this.pointerIsDowning = false;
         this.isShow = false;
         if ((Char.myCharz().cHP <= 0L || Char.myCharz().statusMe == 14 || Char.myCharz().statusMe == 5) && Char.myCharz().meDead) {
            GameScr.gI().center = new Command(mResources.deadOptions[0], 11038, GameScr.gI());
            Char.myCharz().cHP = 0L;
         }

         System.gc();
      }
   }

   public final void setTabClans() {
      GameScr.isNewClanMessage = false;
      this.ITEM_HEIGHT = 24;
      if (this.lastSelect != null && this.lastSelect[3] == 0) {
         this.lastSelect[3] = -1;
      }

      this.currentListLength = 2;
      if (Char.myCharz().clan != null) {
         this.isMessage = true;
         this.isViewMember = false;
         this.isSearchClan = false;
      } else {
         this.isMessage = false;
         this.isViewMember = false;
         this.isSearchClan = true;
      }

      if (Char.myCharz().clan != null) {
         this.currentListLength = ClanMessage.vMessage.size() + 2;
      }

      this.initTabClans();
      this.cSelected = -1;
      if (this.chatTField == null) {
         this.chatTField = new ChatTextField();
         this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
         this.chatTField.initChatTextField();
         this.chatTField.parentScreen = GameCanvas.panel;
      }

      if (Char.myCharz().clan == null) {
         this.clanReport = mResources.findingClan;
         Service.gI().searchClan("");
      }

      this.selected = this.lastSelect[this.currentTabIndex];
      if (GameCanvas.isTouch) {
         this.selected = -1;
      }
   }

   public void doFireInventory() {
      Res.outz("fire inventory");
      if (Char.myCharz().statusMe == 14) {
         GameCanvas.startOKDlg(mResources.can_not_do_when_die);
      } else if (this.selected != -1) {
         if (this.selected == 0) {
            this.setNewSelected(Char.myCharz().arrItemBody.length + Char.myCharz().arrItemBag.length, false, false);
         } else {
            this.currItem = null;
            MyVector myvector = new MyVector("");
            if (!isInventorySelectBody(this.selected, this.newSelected, Char.myCharz().arrItemBody)) {
               Item item;
               if ((item = Char.myCharz().arrItemBag[getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody)]) != null) {
                  this.currItem = item;
                  if (GameCanvas.panel.type == 12) {
                     myvector.addElement(new Command(mResources.use_for_combine, this, 6000, this.currItem));
                  } else if (GameCanvas.panel.type == 13) {
                     myvector.addElement(new Command(mResources.use_for_trade, this, 7000, this.currItem));
                  } else if (item.isTypeBody()) {
                     myvector.addElement(new Command(mResources.USE, this, 2000, this.currItem));
                     if (Char.myCharz().havePet) {
                        myvector.addElement(new Command(mResources.giveToPet, this, 2005, this.currItem));
                     }
                  } else {
                     myvector.addElement(new Command(mResources.USE, this, 2001, this.currItem));
                  }
               }
            } else {
               Item item1;
               if ((item1 = Char.myCharz().arrItemBody[getInventorySelectBody(this.selected, this.newSelected)]) != null) {
                  this.currItem = item1;
                  myvector.addElement(new Command(mResources.GETOUT, this, 2002, this.currItem));
               }
            }

            if (this.currItem != null) {
               Char.myCharz().setPartTemp(this.currItem.headTemp, this.currItem.bodyTemp, this.currItem.legTemp, this.currItem.bagTemp);
               if (GameCanvas.panel.type != 12 && GameCanvas.panel.type != 13) {
                  if (this.position == 0) {
                     myvector.addElement(new Command(mResources.MOVEOUT, this, 2003, this.currItem));
                  }

                  if (this.position == 1) {
                     myvector.addElement(new Command(mResources.sell, this, 3002, this.currItem));
                  }
               }


               if (GameCanvas.panel.type != 12 && GameCanvas.panel.type != 13) {
                  nro.hook.ui.ItemMenu.bag(myvector, this.currItem); // Control Manager: MOD DP 250's item rows
               }

               GameCanvas.menu.startAt(myvector, this.X, (this.invGrid ? this.invRowY(this.selected) + this.invItemHeight(this.selected)
                  : (this.selected + 1) * this.ITEM_HEIGHT) - this.cmy + this.yScroll);
               nro.hook.ui.UiBag.opened(this, myvector); // double tap uses the item (client-ui.md 3.3.2)
               this.addItemDetail(this.currItem);
            } else {
               this.cp = null;
            }
         }
      }
   }

   public static int getInventorySelectBag(int selectIndex, int page, Item[] items) {
      return selectIndex - 1 + page * 20 - items.length;
   }

   public static mFont setTextColor(int id, int style) {
      switch (id) {
         case 0:
            return mFont.tahoma_7b_white;
         case 1:
            return mFont.tahoma_7b_green;
         case 2:
         default:
            return mFont.tahoma_7b_white;
         case 3:
            return mFont.tahoma_7_yellowSmall;
         case 4:
            return mFont.tahoma_7b_blue;
         case 5:
            return mFont.tahoma_7b_yellow;
         case 6:
            return mFont.tahoma_7b_red;
         case 7:
            return mFont.tahoma_7b_dark;
      }
   }

   public Member getCurrMember() {
      if (this.selected < 2) {
         return null;
      } else if (this.selected > (this.member != null ? this.member.size() : this.myMember.size()) + 1) {
         return null;
      } else {
         return this.member != null ? (Member)this.member.elementAt(this.selected - 2) : (Member)this.myMember.elementAt(this.selected - 2);
      }
   }

   public final void update() {
      if (this.chatTField != null && this.chatTField.isShow) {
         this.chatTField.update();
      } else if (this.isKiguiXu) {
         this.delayKigui++;
         if (this.delayKigui == 10) {
            this.delayKigui = 0;
            this.isKiguiXu = false;
            this.chatTField.tfChat.setText("");
            this.chatTField.strChat = mResources.sellForGold + " ";
            this.chatTField.tfChat.name = mResources.inputMoney;
            this.chatTField.to = "";
            this.chatTField.isShow = true;
            this.chatTField.tfChat.setIputType(1);
            this.chatTField.tfChat.setMaxTextLenght(10);
            if (GameCanvas.isTouch) {
               this.chatTField.tfChat.doChangeToTextBox();
            }
         }
      } else if (this.isKiguiLuong) {
         this.delayKigui++;
         if (this.delayKigui == 10) {
            this.delayKigui = 0;
            this.isKiguiLuong = false;
            this.chatTField.tfChat.setText("");
            this.chatTField.strChat = mResources.sellForNgoc + "  ";
            this.chatTField.tfChat.name = mResources.inputMoney;
            this.chatTField.to = "";
            this.chatTField.isShow = true;
            this.chatTField.tfChat.setIputType(1);
            this.chatTField.tfChat.setMaxTextLenght(10);
            if (GameCanvas.isTouch) {
               this.chatTField.tfChat.doChangeToTextBox();
            }
         }
      } else {
         if (this.scroll != null) {
            this.scroll.updatecm();
         }

         if (this.tabIcon != null && this.tabIcon.isShow) {
            TabClanIcon tabclanicon = this.tabIcon;
            if (TabClanIcon.scrMain != null) {
               TabClanIcon.scrMain.updatecm();
            }

            if (tabclanicon.cmx != tabclanicon.cmtoX) {
               tabclanicon.cmvx = tabclanicon.cmtoX - tabclanicon.cmx << 2;
               TabClanIcon tabclanicon1 = tabclanicon;
               tabclanicon1.cmdx = tabclanicon1.cmdx + tabclanicon.cmvx;
               TabClanIcon tabclanicon2 = tabclanicon;
               tabclanicon2.cmx = tabclanicon2.cmx + (tabclanicon.cmdx >> 3);
               TabClanIcon tabclanicon3 = tabclanicon;
               tabclanicon3.cmdx &= 15;
            }

            if (Math.abs(tabclanicon.cmtoX - tabclanicon.cmx) < 10) {
               tabclanicon.cmx = tabclanicon.cmtoX;
            }

            if (tabclanicon.cmx >= tabclanicon.x + tabclanicon.w - 10 && tabclanicon.cmtoX >= tabclanicon.x + tabclanicon.w - 10) {
               tabclanicon.isShow = false;
            }
         } else {
            this.moveCamera();
            if (this.waitToPerform > 0) {
               this.waitToPerform--;
               if (this.waitToPerform == 0) {
                  this.lastSelect[this.currentTabIndex] = this.selected;
                  switch (this.type) {
                     case 0:
                        try {
                           if (this.currentTabIndex == 0) {
                              this.setTypeMap();
                           }

                           if (this.currentTabIndex == 1) {
                              this.doFireInventory();
                           }

                           if (this.currentTabIndex == 2 && this.selected >= 0) {
                              if (Char.myCharz().statusMe == 14) {
                                 GameCanvas.startOKDlg(mResources.can_not_do_when_die);
                              } else if (this.selected != 0
                                 && this.selected != 1
                                 && this.selected != 2
                                 && this.selected != 3
                                 && this.selected != 4
                                 && this.selected != 5) {
                                 SkillTemplate skilltemplate = Char.myCharz().nClass.skillTemplates[this.selected - 6];
                                 Skill skill = Char.myCharz().getSkill(skilltemplate);
                                 Skill skill1 = null;
                                 MyVector myvector9 = new MyVector("");
                                 if (skill != null) {
                                    if (skill.point == skilltemplate.maxPoint) {
                                       myvector9.addElement(new Command(mResources.assignShortcut, this, 9003, skill.template));
                                       myvector9.addElement(new Command(mResources.CLOSE, 2));
                                    } else {
                                       skill1 = skilltemplate.skills[skill.point];
                                       myvector9.addElement(new Command(mResources.UPGRADE, this, 9002, skill1));
                                       myvector9.addElement(new Command(mResources.assignShortcut, this, 9003, skill.template));
                                    }

                                 } else {
                                    skill1 = skilltemplate.skills[0];
                                    myvector9.addElement(new Command(mResources.learn, this, 9004, skill1));
                                 }

                                 GameCanvas.menu.startAt(myvector9, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                 this.addSkillDetail(skilltemplate, skill, skill1);
                              } else {
                                 label616: {
                                    long i2 = Char.myCharz().cTiemNang;
                                    int i = Char.myCharz().cHPGoc;
                                    int j = Char.myCharz().cMPGoc;
                                    int k = Char.myCharz().cDamGoc;
                                    int l = Char.myCharz().cDefGoc;
                                    Char.myCharz();
                                    if (this.selected == 0) {
                                       if (i2 < Char.myCharz().cHPGoc + 1000) {
                                          GameCanvas.startCancelDlg(
                                             mResources.youOnlyHave + Char.myCharz().cTiemNang + mResources.tiemNangTrainMore + (Char.myCharz().cHPGoc + 1000)
                                          );
                                          break label616;
                                       }

                                       if (i2 > i && i2 < 10 * (2 * (i + 1000) + 180) / 2) {
                                          GameCanvas.startYesNoDlg(
                                             mResources.confirmUse
                                                + (i + 1000)
                                                + mResources.tiemNangToAddTo
                                                + Char.myCharz().hpFrom1000TiemNang
                                                + mResources.hpQuestion,
                                             new Command(mResources.increase, this, 9000, null),
                                             new Command(mResources.CANCEL, this, 4007, null)
                                          );
                                          break label616;
                                       }

                                       if (i2 >= 10 * (2 * (i + 1000) + 180) / 2 && i2 < 100 * (2 * (i + 1000) + 1980) / 2) {
                                          MyVector myvector;
                                          (myvector = new MyVector(""))
                                             .addElement(
                                                new Command(
                                                   mResources.increase
                                                      + "\n"
                                                      + Char.myCharz().hpFrom1000TiemNang
                                                      + mResources.hp
                                                      + "\n-"
                                                      + Res.formatNumber(i + 1000),
                                                   this,
                                                   9000,
                                                   null
                                                )
                                             );
                                          myvector.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 10 * Char.myCharz().hpFrom1000TiemNang
                                                   + mResources.hp
                                                   + "\n-"
                                                   + Res.formatNumber(10 * (2 * (i + 1000) + 180) / 2),
                                                this,
                                                9006,
                                                null
                                             )
                                          );
                                          GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addSkillDetail2(this.selected);
                                       }

                                       if (i2 >= 100 * (2 * (i + 1000) + 1980) / 2) {
                                          MyVector myvector10;
                                          (myvector10 = new MyVector(""))
                                             .addElement(
                                                new Command(
                                                   mResources.increase
                                                      + "\n"
                                                      + Char.myCharz().hpFrom1000TiemNang
                                                      + mResources.hp
                                                      + "\n-"
                                                      + Res.formatNumber(i + 1000),
                                                   this,
                                                   9000,
                                                   null
                                                )
                                             );
                                          myvector10.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 10 * Char.myCharz().hpFrom1000TiemNang
                                                   + mResources.hp
                                                   + "\n-"
                                                   + Res.formatNumber(10 * (2 * (i + 1000) + 180) / 2),
                                                this,
                                                9006,
                                                null
                                             )
                                          );
                                          myvector10.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 100 * Char.myCharz().hpFrom1000TiemNang
                                                   + mResources.hp
                                                   + "\n-"
                                                   + Res.formatNumber(100 * (2 * (i + 1000) + 1980) / 2),
                                                this,
                                                9007,
                                                null
                                             )
                                          );
                                          GameCanvas.menu.startAt(myvector10, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addSkillDetail2(this.selected);
                                       }
                                    }

                                    if (this.selected == 1) {
                                       if (Char.myCharz().cTiemNang < Char.myCharz().cMPGoc + 1000) {
                                          GameCanvas.startOKDlg(
                                             mResources.youOnlyHave + Char.myCharz().cTiemNang + mResources.tiemNangTrainMore + (Char.myCharz().cMPGoc + 1000)
                                          );
                                          break label616;
                                       }

                                       if (i2 > j && i2 < 10 * (2 * (j + 1000) + 180) / 2) {
                                          GameCanvas.startYesNoDlg(
                                             mResources.confirmUse
                                                + (j + 1000)
                                                + mResources.tiemNangToAddTo
                                                + Char.myCharz().mpFrom1000TiemNang
                                                + mResources.kiQuestion,
                                             new Command(mResources.increase, this, 9000, null),
                                             new Command(mResources.CANCEL, this, 4007, null)
                                          );
                                          break label616;
                                       }

                                       if (i2 >= 10 * (2 * (j + 1000) + 180) / 2 && i2 < 100 * (2 * (j + 1000) + 1980) / 2) {
                                          MyVector myvector11;
                                          (myvector11 = new MyVector(""))
                                             .addElement(
                                                new Command(
                                                   mResources.increase
                                                      + "\n"
                                                      + Char.myCharz().mpFrom1000TiemNang
                                                      + mResources.ki
                                                      + "\n-"
                                                      + Res.formatNumber(i + 1000),
                                                   this,
                                                   9000,
                                                   null
                                                )
                                             );
                                          myvector11.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 10 * Char.myCharz().mpFrom1000TiemNang
                                                   + mResources.ki
                                                   + "\n-"
                                                   + Res.formatNumber(10 * (2 * (i + 1000) + 180) / 2),
                                                this,
                                                9006,
                                                null
                                             )
                                          );
                                          GameCanvas.menu.startAt(myvector11, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addSkillDetail2(this.selected);
                                       }

                                       if (i2 >= 100 * (2 * (j + 1000) + 1980) / 2) {
                                          MyVector myvector12;
                                          (myvector12 = new MyVector(""))
                                             .addElement(
                                                new Command(
                                                   mResources.increase
                                                      + "\n"
                                                      + Char.myCharz().mpFrom1000TiemNang
                                                      + mResources.ki
                                                      + "\n-"
                                                      + Res.formatNumber(j + 1000),
                                                   this,
                                                   9000,
                                                   null
                                                )
                                             );
                                          myvector12.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 10 * Char.myCharz().mpFrom1000TiemNang
                                                   + mResources.ki
                                                   + "\n-"
                                                   + Res.formatNumber(10 * (2 * (j + 1000) + 180) / 2),
                                                this,
                                                9006,
                                                null
                                             )
                                          );
                                          myvector12.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 100 * Char.myCharz().mpFrom1000TiemNang
                                                   + mResources.ki
                                                   + "\n-"
                                                   + Res.formatNumber(100 * (2 * (j + 1000) + 1980) / 2),
                                                this,
                                                9007,
                                                null
                                             )
                                          );
                                          GameCanvas.menu.startAt(myvector12, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addSkillDetail2(this.selected);
                                       }
                                    }

                                    if (this.selected == 2) {
                                       if (Char.myCharz().cTiemNang < Char.myCharz().cDamGoc * Char.myCharz().expForOneAdd) {
                                          GameCanvas.startOKDlg(mResources.youOnlyHave + Char.myCharz().cTiemNang + mResources.tiemNangTrainMore + k * 100);
                                          break label616;
                                       }

                                       if (i2 > k && i2 < 10 * (k * 2 + 9) / 2 * Char.myCharz().expForOneAdd) {
                                          GameCanvas.startYesNoDlg(
                                             mResources.confirmUse
                                                + k * 100
                                                + mResources.tiemNangToAddTo
                                                + Char.myCharz().damFrom1000TiemNang
                                                + mResources.damageQuestion,
                                             new Command(mResources.increase, this, 9000, null),
                                             new Command(mResources.CANCEL, this, 4007, null)
                                          );
                                          break label616;
                                       }

                                       if (i2 >= 10 * (k * 2 + 9) / 2 * Char.myCharz().expForOneAdd
                                          && i2 < 100 * (k * 2 + 99) / 2 * Char.myCharz().expForOneAdd) {
                                          MyVector myvector13;
                                          (myvector13 = new MyVector(""))
                                             .addElement(
                                                new Command(
                                                   mResources.increase
                                                      + "\n"
                                                      + Char.myCharz().damFrom1000TiemNang
                                                      + "\n"
                                                      + mResources.damage
                                                      + "\n-"
                                                      + Res.formatNumber(k * 100),
                                                   this,
                                                   9000,
                                                   null
                                                )
                                             );
                                          myvector13.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 10 * Char.myCharz().damFrom1000TiemNang
                                                   + "\n"
                                                   + mResources.damage
                                                   + "\n-"
                                                   + Res.formatNumber(10 * (k * 2 + 9) / 2 * Char.myCharz().expForOneAdd),
                                                this,
                                                9006,
                                                null
                                             )
                                          );
                                          GameCanvas.menu.startAt(myvector13, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addSkillDetail2(this.selected);
                                       }

                                       if (i2 >= 100 * (k * 2 + 99) / 2 * Char.myCharz().expForOneAdd) {
                                          MyVector myvector14;
                                          (myvector14 = new MyVector(""))
                                             .addElement(
                                                new Command(
                                                   mResources.increase
                                                      + "\n"
                                                      + Char.myCharz().damFrom1000TiemNang
                                                      + "\n"
                                                      + mResources.damage
                                                      + "\n-"
                                                      + Res.formatNumber(k * 100),
                                                   this,
                                                   9000,
                                                   null
                                                )
                                             );
                                          myvector14.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 10 * Char.myCharz().damFrom1000TiemNang
                                                   + "\n"
                                                   + mResources.damage
                                                   + "\n-"
                                                   + Res.formatNumber(10 * (k * 2 + 9) / 2 * Char.myCharz().expForOneAdd),
                                                this,
                                                9006,
                                                null
                                             )
                                          );
                                          myvector14.addElement(
                                             new Command(
                                                mResources.increase
                                                   + "\n"
                                                   + 100 * Char.myCharz().damFrom1000TiemNang
                                                   + "\n"
                                                   + mResources.damage
                                                   + "\n-"
                                                   + Res.formatNumber(100 * (k * 2 + 99) / 2 * Char.myCharz().expForOneAdd),
                                                this,
                                                9007,
                                                null
                                             )
                                          );
                                          GameCanvas.menu.startAt(myvector14, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addSkillDetail2(this.selected);
                                       }
                                    }

                                    if (this.selected == 3) {
                                       if (Char.myCharz().cTiemNang < 50000 + Char.myCharz().cDefGoc * 1000) {
                                          GameCanvas.startOKDlg(
                                             mResources.youOnlyHave
                                                + NinjaUtil.getMoneys(Char.myCharz().cTiemNang)
                                                + mResources.tiemNangTrainMore
                                                + NinjaUtil.getMoneys(50000 + Char.myCharz().cDefGoc * 1000)
                                          );
                                       } else {
                                          long k2 = 1L * (2 * (l + 5)) / 2L * 100000L;
                                          long j1 = 10L * (2 * (l + 5) + 9) / 2L * 100000L;
                                          long k1 = 100L * (2 * (l + 5) + 99) / 2L * 100000L;
                                          mResources.confirmUse = mResources.increase;
                                          MyVector myvector1;
                                          (myvector1 = new MyVector(""))
                                             .addElement(
                                                new Command(mResources.confirmUse + "\n1 " + mResources.armor + "\n" + Res.formatNumber(k2), this, 9000, null)
                                             );
                                          myvector1.addElement(
                                             new Command(mResources.confirmUse + "\n10 " + mResources.armor + "\n" + Res.formatNumber(j1), this, 9006, null)
                                          );
                                          myvector1.addElement(
                                             new Command(mResources.confirmUse + "\n100 " + mResources.armor + "\n" + Res.formatNumber(k1), this, 9007, null)
                                          );
                                          GameCanvas.menu.startAt(myvector1, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addSkillDetail2(this.selected);
                                       }
                                    } else if (this.selected == 4) {
                                       int l2;
                                       if ((l2 = Char.myCharz().cCriticalGoc) > critPotentialCost.length - 1) {
                                          l2 = critPotentialCost.length - 1;
                                       }

                                       long i1 = critPotentialCost[l2];
                                       if (Char.myCharz().cTiemNang < i1) {
                                          GameCanvas.startOKDlg(
                                             mResources.youOnlyHave
                                                + Res.formatNumber(Char.myCharz().cTiemNang)
                                                + mResources.tiemNangTrainMore
                                                + Res.formatNumber(i1)
                                          );
                                       } else {
                                          GameCanvas.startYesNoDlg(
                                             mResources.confirmUse
                                                + Res.formatNumber2(i1)
                                                + mResources.tiemNangToAddTo
                                                + Char.myCharz().criticalFrom1000Tiemnang
                                                + mResources.critQuestion,
                                             new Command(mResources.increase, this, 9000, null),
                                             new Command(mResources.CANCEL, this, 4007, null)
                                          );
                                       }
                                    } else if (this.selected == 5) {
                                       Service.gI().speacialSkill((byte)0);
                                    }
                                 }
                              }
                           }

                           if (this.currentTabIndex == 3) {
                              if (this.mainTabName.length == 4) {
                                 this.doFireTool();
                              } else {
                                 this.partID = null;
                                 this.charInfo = null;
                                 if (this.selected < 0) {
                                    this.cSelected = -1;
                                 } else {
                                    if (Char.myCharz().clan == null) {
                                       if (this.selected == 0) {
                                          if (this.cSelected == 0) {
                                             this.chatTField.strChat = mResources.inputClanName;
                                             this.chatTField.tfChat.name = mResources.clanName;
                                             this.chatTField.to = "";
                                             this.chatTField.isShow = true;
                                             this.chatTField.tfChat.isFocus = true;
                                             this.chatTField.tfChat.setIputType(0);
                                             if (GameCanvas.isTouch) {
                                                this.chatTField.tfChat.doChangeToTextBox();
                                             }
                                          } else if (this.cSelected == 1) {
                                             InfoDlg.showWait();
                                             this.chatTField.strChat = mResources.inputNewClanName;
                                             this.chatTField.tfChat.name = mResources.inputClanName;
                                             this.chatTField.to = "";
                                             this.chatTField.isShow = true;
                                             this.chatTField.tfChat.setIputType(0);
                                             if (GameCanvas.isTouch) {
                                                this.chatTField.tfChat.doChangeToTextBox();
                                             }

                                             Service.gI().getClan((byte)1, -1, (String)null);
                                          }
                                       } else if (this.selected != -1) {
                                          if (this.selected == 1) {
                                             if (this.isSearchClan) {
                                                Service.gI().searchClan("");
                                             } else if (this.isViewMember && this.currClan != null) {
                                                GameCanvas.startYesNoDlg(
                                                   mResources.confirmJoinClan + this.currClan.name,
                                                   new Command(mResources.YES, this, 4000, this.currClan),
                                                   new Command(mResources.NO, this, 4005, this.currClan)
                                                );
                                             }
                                          } else if (this.isSearchClan) {
                                             this.currClan = this.getCurrClan();
                                             if (this.currClan != null) {
                                                MyVector myvector7;
                                                (myvector7 = new MyVector("")).addElement(new Command(mResources.joinClan, this, 4000, this.currClan));
                                                myvector7.addElement(new Command(mResources.viewMembers, this, 4001, this.currClan));
                                                GameCanvas.menu.startAt(myvector7, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                                this.addClanDetail(this.getCurrClan());
                                             }
                                          } else if (this.isViewMember) {
                                             this.currMem = this.getCurrMember();
                                             if (this.currMem != null) {
                                                MyVector myvector8;
                                                (myvector8 = new MyVector("")).addElement(new Command(mResources.CLOSE, this, 8000, this.currClan));
                                                GameCanvas.menu.startAt(myvector8, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                                GameCanvas.menu.startAt(myvector8, 0, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                                this.addClanMemberDetail(this.currMem);
                                             }
                                          }
                                       }
                                    } else if (this.selected == 0) {
                                       if (this.isMessage) {
                                          if (this.cSelected == 0) {
                                             if (this.myMember.size() > 1) {
                                                this.chatTField.strChat = mResources.clanChat;
                                                this.chatTField.tfChat.name = mResources.chat;
                                                this.chatTField.to = "";
                                                this.chatTField.isShow = true;
                                                this.chatTField.tfChat.isFocus = true;
                                                this.chatTField.tfChat.setIputType(0);
                                                if (GameCanvas.isTouch) {
                                                   this.chatTField.tfChat.doChangeToTextBox();
                                                }
                                             } else {
                                                this.member = null;
                                                this.isSearchClan = false;
                                                this.isViewMember = true;
                                                this.isMessage = false;
                                                this.currentListLength = this.myMember.size() + 2;
                                                this.initTabClans();
                                             }
                                          }

                                          if (this.cSelected == 1) {
                                             Service.gI().clanMessage(1, null, -1);
                                          }

                                          if (this.cSelected == 2) {
                                             this.member = null;
                                             this.isSearchClan = false;
                                             this.isViewMember = true;
                                             this.isMessage = false;
                                             this.currentListLength = this.myMember.size() + 2;
                                             this.initTabClans();
                                             this.getCurrClanOtion();
                                          }
                                       } else if (this.isViewMember) {
                                          if (this.cSelected == 0) {
                                             this.isSearchClan = false;
                                             this.isViewMember = false;
                                             this.isMessage = true;
                                             this.currentListLength = ClanMessage.vMessage.size() + 2;
                                             this.initTabClans();
                                          }

                                          if (this.cSelected == 1) {
                                             if (this.myMember.size() > 1) {
                                                Service.gI().leaveClan();
                                             } else {
                                                this.inputClanSlogan();
                                             }
                                          }

                                          if (this.cSelected == 2) {
                                             if (this.myMember.size() > 1) {
                                                this.inputClanSlogan();
                                             } else {
                                                Service.gI().getClan((byte)3, -1, (String)null);
                                             }
                                          }

                                          if (this.cSelected == 3) {
                                             Service.gI().getClan((byte)3, -1, (String)null);
                                          }
                                       }
                                    } else if (this.selected == 1) {
                                       if (this.isSearchClan) {
                                          Service.gI().searchClan("");
                                       }
                                    } else if (this.isSearchClan) {
                                       this.currClan = this.getCurrClan();
                                       if (this.currClan != null) {
                                          MyVector myvector6;
                                          (myvector6 = new MyVector("")).addElement(new Command(mResources.viewMembers, this, 4001, this.currClan));
                                          GameCanvas.menu.startAt(myvector6, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addClanDetail(this.getCurrClan());
                                       }
                                    } else if (this.isViewMember) {
                                       Res.outz("TOI DAY 1");
                                       this.currMem = this.getCurrMember();
                                       if (this.currMem != null) {
                                          MyVector myvector5 = new MyVector("");
                                          Res.outz("TOI DAY 2");
                                          if (this.member != null) {
                                             myvector5.addElement(new Command(mResources.CLOSE, this, 8000, null));
                                             Res.outz("TOI DAY 3");
                                          } else if (this.myMember != null) {
                                             Res.outz("TOI DAY 4");
                                             Res.outz("my role= " + Char.myCharz().role);
                                             if (Char.myCharz().charID == this.currMem.id || Char.myCharz().role == 2) {
                                                myvector5.addElement(new Command(mResources.CLOSE, this, 8000, this.currMem));
                                             }

                                             if (Char.myCharz().role < 2 && Char.myCharz().charID != this.currMem.id) {
                                                if (this.currMem.role == 0 || this.currMem.role == 1) {
                                                   myvector5.addElement(new Command(mResources.CLOSE, this, 8000, this.currMem));
                                                }

                                                if (this.currMem.role == 2) {
                                                   myvector5.addElement(new Command(mResources.promoteDeputy, this, 5002, this.currMem));
                                                }

                                                if (Char.myCharz().role == 0) {
                                                   myvector5.addElement(new Command(mResources.promoteLeader, this, 5001, this.currMem));
                                                   if (this.currMem.role == 1) {
                                                      myvector5.addElement(new Command(mResources.demote, this, 5003, this.currMem));
                                                   }
                                                }
                                             }

                                             if (Char.myCharz().role < this.currMem.role) {
                                                myvector5.addElement(new Command(mResources.kickMember, this, 5004, this.currMem));
                                             }
                                          }

                                          GameCanvas.menu.startAt(myvector5, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                          this.addClanMemberDetail(this.currMem);
                                       }
                                    } else if (this.isMessage) {
                                       this.currMess = this.getCurrMessage();
                                       if (this.currMess != null) {
                                          if (this.currMess.type == 0) {
                                             MyVector myvector4;
                                             (myvector4 = new MyVector("")).addElement(new Command(mResources.CLOSE, this, 8000, this.currMess));
                                             GameCanvas.menu.startAt(myvector4, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                                             this.addMessageDetail(this.currMess);
                                          } else if (this.currMess.type == 1) {
                                             if (this.currMess.playerId != Char.myCharz().charID && this.cSelected != -1) {
                                                Service.gI().clanDonate(this.currMess.id);
                                             }
                                          } else if (this.currMess.type == 2 && this.currMess.option != null) {
                                             if (this.cSelected == 0) {
                                                Service.gI().joinClan(this.currMess.id, (byte)1);
                                             } else if (this.cSelected == 1) {
                                                Service.gI().joinClan(this.currMess.id, (byte)0);
                                             }
                                          }
                                       }
                                    }

                                    if (GameCanvas.isTouch) {
                                       this.cSelected = -1;
                                       this.selected = -1;
                                    }
                                 }
                              }
                           }

                           if (this.currentTabIndex == 4) {
                              this.doFireTool();
                           }
                        } catch (Exception exception) {
                           exception.printStackTrace();
                        }
                        break;
                     case 1:
                     case 17:
                        this.currItem = null;
                        if (this.selected < 0) {
                           break;
                        }

                        MyVector myvector3 = new MyVector("");
                        if (this.currentTabIndex < this.currentTabName.length - (GameCanvas.panel2 == null ? 1 : 0) && this.type != 17) {
                           this.currItem = Char.myCharz().arrItemShop[this.currentTabIndex][this.selected];
                           if (this.currItem != null) {
                              if (this.currItem.isBuySpec) {
                                 if (this.currItem.buySpec > 0) {
                                    myvector3.addElement(
                                       new Command(mResources.buyWith + "\n" + Res.formatNumber(this.currItem.buySpec), this, 3005, this.currItem)
                                    );
                                 }
                              } else if (this.typeShop == 4) {
                                 myvector3.addElement(new Command(mResources.receive, this, 30001, this.currItem));
                                 myvector3.addElement(new Command(mResources.delete, this, 30002, this.currItem));
                                 myvector3.addElement(new Command(mResources.receiveAll, this, 30003, this.currItem));
                              } else if (this.currItem.buyCoin == 0 && this.currItem.buyGold == 0) {
                                 if (this.currItem.powerRequire != 0L) {
                                    myvector3.addElement(
                                       new Command(
                                          mResources.learnWith + "\n" + Res.formatNumber2(this.currItem.powerRequire) + " \n" + mResources.potential,
                                          this,
                                          3004,
                                          this.currItem
                                       )
                                    );
                                 } else {
                                    myvector3.addElement(new Command(mResources.receive + "\n" + mResources.free, this, 3000, this.currItem));
                                 }
                              } else if (this.typeShop == 8) {
                                 if (this.currItem.buyCoin > 0) {
                                    myvector3.addElement(
                                       new Command(
                                          mResources.buyWith + "\n" + Res.formatNumber(this.currItem.buyCoin) + "\n" + mResources.gold,
                                          this,
                                          30001,
                                          this.currItem
                                       )
                                    );
                                 }

                                 if (this.currItem.buyGold > 0) {
                                    myvector3.addElement(
                                       new Command(
                                          mResources.buyWith + "\n" + Res.formatNumber(this.currItem.buyGold) + "\n" + mResources.ngoc,
                                          this,
                                          30002,
                                          this.currItem
                                       )
                                    );
                                 }
                              } else if (this.typeShop != 2) {
                                 if (this.currItem.buyCoin > 0) {
                                    myvector3.addElement(
                                       new Command(
                                          mResources.buyWith + "\n" + Res.formatNumber(this.currItem.buyCoin) + "\n" + mResources.gold,
                                          this,
                                          3000,
                                          this.currItem
                                       )
                                    );
                                 }

                                 if (this.currItem.buyGold > 0) {
                                    myvector3.addElement(
                                       new Command(
                                          mResources.buyWith + "\n" + Res.formatNumber(this.currItem.buyGold) + "\n" + mResources.ngoc,
                                          this,
                                          3001,
                                          this.currItem
                                       )
                                    );
                                 }

                                 nro.hook.ui.ItemMenu.shop(myvector3, this.currItem); // Control Manager: MOD DP 250's "Mua nhiều"
                              } else {
                                 if (this.currItem.buyCoin != -1) {
                                    myvector3.addElement(
                                       new Command(
                                          mResources.buyWith + "\n" + Res.formatNumber(this.currItem.buyCoin) + "\n" + mResources.gold,
                                          this,
                                          10016,
                                          this.currItem
                                       )
                                    );
                                 }

                                 if (this.currItem.buyGold != -1) {
                                    myvector3.addElement(
                                       new Command(
                                          mResources.buyWith + "\n" + Res.formatNumber(this.currItem.buyGold) + "\n" + mResources.ngoc,
                                          this,
                                          10017,
                                          this.currItem
                                       )
                                    );
                                 }
                              }
                           }
                        } else if (this.typeShop == 0) {
                           if (this.selected == 0) {
                              this.setNewSelected(Char.myCharz().arrItemBody.length + Char.myCharz().arrItemBag.length, false, false);
                           } else {
                              this.currItem = null;
                              if (!isInventorySelectBody(this.selected, this.newSelected, Char.myCharz().arrItemBody)) {
                                 Item item;
                                 if ((item = Char.myCharz().arrItemBag[getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody)])
                                    != null) {
                                    this.currItem = item;
                                 }
                              } else {
                                 Item item1;
                                 if ((item1 = Char.myCharz().arrItemBody[getInventorySelectBody(this.selected, this.newSelected)]) != null) {
                                    this.currItem = item1;
                                 }
                              }

                              if (this.currItem != null) {
                                 myvector3.addElement(new Command(mResources.sell, this, 3002, this.currItem));
                              }
                           }
                        } else {
                           if (this.type == 17) {
                              this.currItem = Char.myCharz().arrItemShop[4][this.selected];
                           } else {
                              this.currItem = Char.myCharz().arrItemShop[this.currentTabIndex][this.selected];
                           }

                           if (this.currItem.buyType == 0) {
                              if (this.currItem.isHaveOption(87)) {
                                 myvector3.addElement(new Command(mResources.sellForNgocTwoLine, this, 10013, this.currItem));
                              } else {
                                 myvector3.addElement(new Command(mResources.sellForGoldTwoLine, this, 10012, this.currItem));
                              }
                           } else if (this.currItem.buyType == 1) {
                              myvector3.addElement(new Command(mResources.cancelConsignTwoLine, this, 10014, this.currItem));
                              myvector3.addElement(new Command(mResources.upTop, this, 10018, this.currItem));
                           } else if (this.currItem.buyType == 2) {
                              myvector3.addElement(new Command(mResources.receiveMoney, this, 10015, this.currItem));
                           }
                        }

                        if (this.currItem != null) {
                           Char.myCharz().setPartTemp(this.currItem.headTemp, this.currItem.bodyTemp, this.currItem.legTemp, this.currItem.bagTemp);
                           GameCanvas.menu.startAt(myvector3, this.X, (this.shopGrid() ? nro.hook.ui.UiZoneGrid.rowY(this.selected, this.wScroll) + nro.hook.ui.UiZoneGrid.cell(this.wScroll)
                              : (this.selected + 1) * this.ITEM_HEIGHT) - this.cmy + this.yScroll);
                           this.addItemDetail(this.currItem);
                        } else {
                           this.cp = null;
                        }
                        break;
                     case 2:
                        this.doFireBox();
                        break;
                     case 3:
                        this.doFireZone();
                        break;
                     case 4:
                        if (imgMap != null) {
                           imgMap = null;
                        }

                        TileMap.lastPlanetId = -1;
                        System.gc();
                        SmallImage.loadBigRMS();
                        this.setTypeMain();
                        boolean flag1 = false;
                        this.cmtoX = 0;
                        this.cmx = 0;
                     case 5:
                     case 6:
                     case 22:
                     case 24:
                     case 25:
                     case 27:
                     case 28:
                     case 29:
                     case 30:
                     case 31:
                     case 32:
                     case 33:
                     case 34:
                     case 35:
                     case 36:
                     case 37:
                     case 38:
                     case 39:
                     case 40:
                     case 41:
                     case 42:
                     case 43:
                     case 44:
                     case 45:
                     case 46:
                     case 47:
                     case 48:
                     case 49:
                     case 50:
                     default:
                        break;
                     case 7:
                        if (this.equals(GameCanvas.panel2) && GameCanvas.panel.type == 2) {
                           this.doFireBox();
                           return;
                        }

                        this.doFireInventory();
                        break;
                     case 8:
                        this.doFireLogMessage();
                        break;
                     case 9:
                        this.doFireArchivement();
                        break;
                     case 10:
                        if (this.selected != -1) {
                           this.isSelectPlayerMenu = true;
                           this.hide();
                        }
                        break;
                     case 11:
                        this.doFireFriend();
                        break;
                     case 12:
                        this.doFireCombine();
                        break;
                     case 13:
                        this.doFireGiaoDich();
                        break;
                     case 14:
                        this.doFireZone();
                        break;
                     case 15:
                        this.doFireTop();
                        break;
                     case 16:
                        this.doFireEnemy();
                        break;
                     case 18:
                        this.doFireChangeFlag();
                        break;
                     case 19:
                        this.doFireOption();
                        break;
                     case 20:
                        this.doFireAccount();
                        break;
                     case 21:
                        if (this.currentTabIndex == 0) {
                           if (this.selected == -1 || this.selected > Char.myPetz().arrItemBody.length - 1) {
                              break;
                           }

                           MyVector myvector2 = new MyVector("");
                           this.currItem = Char.myPetz().arrItemBody[this.selected];
                           if (this.currItem != null) {
                              myvector2.addElement(new Command(mResources.MOVEOUT, this, 2006, this.currItem));
                              GameCanvas.menu.startAt(myvector2, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                              this.addItemDetail(this.currItem);
                           } else {
                              this.cp = null;
                           }
                        }

                        if (this.currentTabIndex == 1 && this.selected != -1) {
                           if (this.selected == 5) {
                              GameCanvas.startYesNoDlg(mResources.confirmPermanentFusion, new Command(mResources.YES, 888351), new Command(mResources.NO, 2001));
                           } else {
                              Service.gI().petStatus((byte)this.selected);
                              if (this.selected < 4) {
                                 Char.myPetz().petStatus = (byte)this.selected;
                              }
                           }
                        }

                        if (this.currentTabIndex == 2) {
                           this.doFireInventory();
                        }
                        break;
                     case 23:
                        if (this.selected != -1) {
                           this.infoSelect = this.selected;
                           ((GameInfo)vGameInfo.elementAt(this.infoSelect)).hasRead = true;
                           Rms.saveRMSInt(String.valueOf(((GameInfo)vGameInfo.elementAt(this.infoSelect)).id), 1);
                           contenInfo = mFont.tahoma_7_grey.splitFontArray(((GameInfo)vGameInfo.elementAt(this.infoSelect)).content, this.wScroll - 40);
                           this.currentListLength = contenInfo.length;
                           this.ITEM_HEIGHT = 16;
                           this.selected = GameCanvas.isTouch ? -1 : 0;
                           this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
                           if (this.cmyLim < 0) {
                              this.cmyLim = 0;
                           }

                           if (this.cmy < 0) {
                              boolean flag = false;
                              this.cmtoY = 0;
                              this.cmy = 0;
                           }

                           if (this.cmy > this.cmyLim) {
                              int l1 = this.cmyLim;
                              this.cmtoY = l1;
                              this.cmy = l1;
                           }

                           this.type = 24;
                           this.setType(0);
                        }
                        break;
                     case 26:
                        if (this.selected != -1) {
                           GameCanvas.panel.hide();
                        }
                        break;
                     case 51:
                        if (this.selected != -1) {
                           this.isSelectPlayerMenu = true;
                           this.hide();
                        }
                  }
               }
            }

            for (int j2 = 0; j2 < ClanMessage.vMessage.size(); j2++) {
               ((ClanMessage)ClanMessage.vMessage.elementAt(j2)).update();
            }

            this.updateCombineEff();
         }
      }
   }

   public final void setTypeCombine() {
      this.type = 12;
      if (GameCanvas.w > 2 * WIDTH_PANEL) {
         boxCombine = new String[][]{mResources.combineTwoLine};
      } else {
         boxCombine = new String[][]{mResources.combineTwoLine, mResources.inventoryTwoLine};
      }

      this.tabName[this.type] = boxCombine;
      this.setType(0);
      if (this.currentTabIndex == 0) {
         this.setTabCombine();
      }

      if (this.currentTabIndex == 1) {
         this.setTabInventory(true);
      }

      if (GameCanvas.w > 2 * WIDTH_PANEL) {
         (GameCanvas.panel2 = new Panel()).tabName[7] = new String[][]{{""}};
         GameCanvas.panel2.setTypeBodyOnly();
         GameCanvas.panel2.show();
      }

      this.combineSuccess = -1;
      this.isDoneCombine = true;
   }

   public void setDotStar() {
      for (int i = 0; i < this.yArgS.length; i++) {
         if (this.angleS >= 360) {
            this.angleS -= 360;
         }

         if (this.angleS < 0) {
            this.angleS += 360;
         }

         this.yArgS[i] = Res.abs(this.rS * Res.sin(this.angleS) / 1024);
         this.xArgS[i] = Res.abs(this.rS * Res.cos(this.angleS) / 1024);
         if (this.angleS < 90) {
            this.xDotS[i] = this.xS + this.xArgS[i];
            this.yDotS[i] = this.yS - this.yArgS[i];
         } else if (this.angleS >= 90 && this.angleS < 180) {
            this.xDotS[i] = this.xS - this.xArgS[i];
            this.yDotS[i] = this.yS - this.yArgS[i];
         } else if (this.angleS >= 180 && this.angleS < 270) {
            this.xDotS[i] = this.xS - this.xArgS[i];
            this.yDotS[i] = this.yS + this.yArgS[i];
         } else {
            this.xDotS[i] = this.xS + this.xArgS[i];
            this.yDotS[i] = this.yS + this.yArgS[i];
         }

         this.angleS = this.angleS - this.iAngleS;
      }
   }

   public void setTabTool() {
      SoundMn.gI();
      SoundMn.getSoundOption();
      strTool = nro.hook.ui.UiMenus.zoneFirst(strTool, mResources.changeZone); // Control Manager: UI
      this.currentListLength = strTool.length;
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }
   }

   public void addMessageDetail(ClanMessage cm) {
      this.cp = new ChatPopup();
      String s = "|0|" + cm.playerName + "\n|1|" + Member.getRole(cm.role);

      for (int i = 0; i < this.myMember.size(); i++) {
         Member memberx = (Member)this.myMember.elementAt(i);
         if (cm.playerId == memberx.id) {
            s = s
               + "\n|5|"
               + mResources.clan_capsuledonate
               + ": "
               + memberx.clanPoint
               + "\n|5|"
               + mResources.clan_capsuleself
               + ": "
               + memberx.curClanPoint
               + "\n|4|"
               + mResources.give_pea
               + ": "
               + memberx.donate
               + mResources.time
               + "\n|4|"
               + mResources.receive_pea
               + ": "
               + memberx.receive_donate
               + mResources.time;
            this.partID = new int[]{memberx.head, memberx.leg, memberx.body};
            break;
         }
      }

      String s1 = s + "\n--";

      for (int j = 0; j < cm.chat.length; j++) {
         s1 = s1 + "\n" + cm.chat[j];
      }

      if (cm.type == 1) {
         s1 = s1 + "\n|6|" + mResources.received + " " + cm.recieve + "/" + cm.maxCap;
      }

      this.popUpDetailInit(this.cp, s1);
      this.charInfo = null;
   }

   public void paintFlagChange(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      g.setColor(0);

      for (int i = 0; i < this.currentListLength; i++) {
         int j = this.xScroll + 26;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 26;
         int i1 = this.ITEM_HEIGHT - 1;
         int j1 = this.xScroll;
         int k1 = this.yScroll + i * this.ITEM_HEIGHT;
         int l1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g._fillRect(j, k, l, i1);
            g.setColor(i == this.selected ? 9541120 : 9993045);
            g._fillRect(j1, k1, 24, l1);
            Item item;
            if ((item = (Item)this.vFlag.elementAt(i)) != null) {
               mFont.tahoma_7_green2.drawString(g, item.template.name, j + 5, k + 1, 0);
               String s = "";
               if (item.itemOption != null && item.itemOption.length > 0) {
                  if (item.itemOption[0] != null && item.itemOption[0].optionTemplate.id != 102 && item.itemOption[0].optionTemplate.id != 107) {
                     s = s + item.itemOption[0].getOptionString();
                  }

                  mFont.tahoma_7_blue.drawString(g, s, j + 5, k + 11, 0);
                  SmallImage.drawSmallImage(g, item.template.iconID, j1 + 12, k1 + l1 / 2, 0, 3);
               }
            }
         }
      }

      this.paintScrollArrow(g);
   }

   public final void init() {
      this.pX = GameCanvas.pxLast + this.cmxMap;
      this.pY = GameCanvas.pyLast + this.cmxLim;
      this.lastTabIndex = new int[this.tabName.length];

      for (int i = 0; i < this.lastTabIndex.length; i++) {
         this.lastTabIndex[i] = -1;
      }
   }

   public final void setTabCombine() {
      this.currentListLength = this.vItemCombine.size() + 1;
      this.ITEM_HEIGHT = 24;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 9;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmtoX = 0;
   }

   public void setTabSkill() {
      this.ITEM_HEIGHT = 30;
      this.currentListLength = Char.myCharz().nClass.skillTemplates.length + 6;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         this.cmy = this.cmyLim;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
   }

   public void paintTools(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < strTool.length; i++) {
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 1;
         int i1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g.fillRect(j, k, l, i1);
            mFont.tahoma_7b_dark.drawString(g, strTool[i], this.xScroll + this.wScroll / 2, k + 6, 2);
            if (strTool[i].equals(mResources.gameInfo)) {
               for (int j1 = 0; j1 < vGameInfo.size(); j1++) {
                  if (!((GameInfo)vGameInfo.elementAt(j1)).hasRead) {
                     if (GameCanvas.gameTick % 20 > 10) {
                        g.drawImage(imgNew, j + 10, k + 10, 3);
                     }
                     break;
                  }
               }
            }
         }
      }

      this.paintScrollArrow(g);
   }

   public static int getColorItemBg(int id) {
      switch (id) {
         case 1:
            return 2786816;
         case 2:
            return 7078041;
         case 3:
            return 12537346;
         case 4:
            return 1269146;
         case 5:
            return 13279744;
         case 6:
            return 11599872;
         default:
            return -1;
      }
   }

   public void paintPetInventory(mGraphics g) {
      g.setColor(16711680);
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      Item[] aitem = Char.myPetz().arrItemBody;
      Skill[] askill = Char.myPetz().arrPetSkill;

      for (int i = 0; i < aitem.length + askill.length; i++) {
         boolean flag = i < aitem.length;
         int j = i - aitem.length;
         int k = this.xScroll + 36;
         int l = this.yScroll + i * this.ITEM_HEIGHT;
         int i1 = this.wScroll - 36;
         int j1 = this.ITEM_HEIGHT - 1;
         int k1 = this.xScroll;
         int l1 = this.yScroll + i * this.ITEM_HEIGHT;
         int i2 = this.ITEM_HEIGHT - 1;
         if (l - this.cmy <= this.yScroll + this.hScroll && l - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            Item item = flag ? aitem[i] : null;
            g.setColor(i == this.selected ? 16383818 : (flag ? 15196114 : 15723751));
            g._fillRect(k, l, i1, j1);
            g.setColor(i == this.selected ? 9541120 : (flag ? 9993045 : 11837316));
            if (item != null) {
               for (int j2 = 0; j2 < item.itemOption.length; j2++) {
                  byte b0;
                  if (item.itemOption[j2].optionTemplate.id == 72
                     && item.itemOption[j2].param > 0
                     && getColorItemBg(b0 = getColorItemUpgrade(item.itemOption[j2].param)) != -1) {
                     int k2 = this.selected;
                     g.setColor(getColorItemBg(b0));
                  }
               }
            }

            g._fillRect(k1, l1, 34, i2);
            if (item != null && item.isSelect && GameCanvas.panel.type == 12) {
               g.setColor(i == this.selected ? 7040779 : 6047789);
               g._fillRect(k1, l1, 34, i2);
            }

            if (item == null) {
               if (!flag) {
                  Skill skill = askill[j];
                  g.drawImage(GameScr.imgSkill, k1 + 17, l1 + i2 / 2, 3);
                  if (skill.template != null) {
                     mFont.tahoma_7_blue.drawString(g, skill.template.name, k + 5, l + 1, 0);
                     mFont.tahoma_7_green2.drawString(g, mResources.level + ": " + skill.point, k + 5, l + 11, 0);
                     SmallImage.drawSmallImage(g, skill.template.iconId, k1 + 17, l1 + i2 / 2, 0, 3);
                  } else {
                     mFont.tahoma_7_green2.drawString(g, skill.moreInfo, k + 5, l + 5, 0);
                     SmallImage.drawSmallImage(g, GameScr.efs[98].arrEfInfo[0].idImg, k1 + 17, l1 + i2 / 2, 0, 3);
                  }
               }
            } else {
               String s = "";
               mFont mfont = mFont.tahoma_7_green2;
               if (item.itemOption != null) {
                  for (int i3 = 0; i3 < item.itemOption.length; i3++) {
                     if (item.itemOption[i3].optionTemplate.id == 72) {
                        s = " [+" + item.itemOption[i3].param + "]";
                     }

                     if (item.itemOption[i3].optionTemplate.id == 41) {
                        if (item.itemOption[i3].param == 1) {
                           GetFont(0);
                        } else if (item.itemOption[i3].param == 2) {
                           GetFont(2);
                        } else if (item.itemOption[i3].param == 3) {
                           GetFont(8);
                        } else if (item.itemOption[i3].param == 4) {
                           GetFont(7);
                        }
                     }
                  }
               }

               Item.paintItemIdName(g, item, s, k, l, k + i1);
               String s1 = "";
               if (item.itemOption != null) {
                  if (item.itemOption.length > 0
                     && item.itemOption[0] != null
                     && item.itemOption[0].optionTemplate.id != 102
                     && item.itemOption[0].optionTemplate.id != 107) {
                     s1 = s1 + item.itemOption[0].getOptionString();
                  }

                  mFont mfontx = mFont.tahoma_7_blue;
                  if (item.compare < 0 && item.template.type != 5) {
                     mfontx = mFont.tahoma_7_red;
                  }

                  if (item.itemOption.length > 1) {
                     for (int l2 = 1; l2 < 2; l2++) {
                        if (item.itemOption[l2] != null && item.itemOption[l2].optionTemplate.id != 102 && item.itemOption[l2].optionTemplate.id != 107) {
                           s1 = s1 + "," + item.itemOption[l2].getOptionString();
                        }
                     }
                  }

                  mfontx.drawString(g, s1, k + 5, l + 11, 0);
               }

               SmallImage.drawSmallImage(g, item.template.iconID, k1 + 17, l1 + i2 / 2, 0, 3);
               if (item.itemOption != null) {
                  for (int j3 = 0; j3 < item.itemOption.length; j3++) {
                     this.paintOptItem(g, item.itemOption[j3].optionTemplate.id, k1, l1, i2);
                  }

                  for (int k3 = 0; k3 < item.itemOption.length; k3++) {
                     paintOptSlotItem(g, item.itemOption[k3].optionTemplate.id, item.itemOption[k3].param, k1, l1, 34, i2);
                  }
               }

               nro.hook.ui.UiItemCell.quantity(g, item, k1 + 34, l1 + i2); // Control Manager: UI (a pill under the quantity)
               nro.hook.ui.UiItemCell.time(g, item, k1 + 33, l1 + 1); // Control Manager: UI (time left)
            }
         }
      }

      this.paintScrollArrow(g);
   }

   public void paintGiaoDich(mGraphics g, boolean isMe) {
      g.setColor(16711680);
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      MyVector myvector = isMe ? this.vMyGD : this.vFriendGD;

      for (int i = 0; i < this.currentListLength; i++) {
         int j = this.xScroll + 36;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 36;
         int i1 = this.ITEM_HEIGHT - 1;
         int j1 = this.xScroll;
         int k1 = this.yScroll + i * this.ITEM_HEIGHT;
         int l1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            if (i == this.currentListLength - 1) {
               if (isMe) {
                  g.setColor(15196114);
                  g._fillRect(j1, k, this.wScroll, i1);
                  if (!this.isLock) {
                     if (!this.isFriendLock) {
                        mFont.tahoma_7_grey.drawString(g, mResources.opponent + mResources.not_lock_trade, this.xScroll + this.wScroll / 2, k + i1 / 2 - 4, 2);
                     } else {
                        mFont.tahoma_7_grey.drawString(g, mResources.opponent + mResources.locked_trade, this.xScroll + this.wScroll / 2, k + i1 / 2 - 4, 2);
                     }
                  } else if (this.isFriendLock) {
                     g.setColor(15196114);
                     g._fillRect(j1, k, this.wScroll, i1);
                     g.drawImage(i == this.selected ? GameScr.imgLbtn2 : GameScr.imgLbtnFocus2, this.xScroll + this.wScroll - 5, k + 2, StaticObj.TOP_RIGHT);
                     (i == this.selected ? mFont.tahoma_7b_green2 : mFont.tahoma_7b_dark)
                        .drawString(g, mResources.done, this.xScroll + this.wScroll - 22, k + 7, 2);
                     mFont.tahoma_7_grey.drawString(g, mResources.opponent + mResources.locked_trade, this.xScroll + 5, k + i1 / 2 - 4, 0);
                  } else {
                     mFont.tahoma_7_grey.drawString(g, mResources.opponent + mResources.not_lock_trade, this.xScroll + this.wScroll / 2, k + i1 / 2 - 4, 2);
                  }
               }
            } else if (i == this.currentListLength - 2) {
               if (isMe) {
                  g.setColor(15196114);
                  g._fillRect(j1, k, this.wScroll, i1);
                  if (!this.isAccept) {
                     if (!this.isLock) {
                        g.drawImage(i == this.selected ? GameScr.imgLbtn2 : GameScr.imgLbtnFocus2, this.xScroll + this.wScroll - 5, k + 2, StaticObj.TOP_RIGHT);
                        (i == this.selected ? mFont.tahoma_7b_green2 : mFont.tahoma_7b_dark)
                           .drawString(g, mResources.mlock, this.xScroll + this.wScroll - 22, k + 7, 2);
                        mFont.tahoma_7_grey.drawString(g, mResources.you + mResources.not_lock_trade, this.xScroll + 5, k + i1 / 2 - 4, 0);
                     } else {
                        g.drawImage(i == this.selected ? GameScr.imgLbtn2 : GameScr.imgLbtnFocus2, this.xScroll + this.wScroll - 5, k + 2, StaticObj.TOP_RIGHT);
                        (i == this.selected ? mFont.tahoma_7b_green2 : mFont.tahoma_7b_dark)
                           .drawString(g, mResources.CANCEL, this.xScroll + this.wScroll - 22, k + 7, 2);
                        mFont.tahoma_7_grey.drawString(g, mResources.you + mResources.locked_trade, this.xScroll + 5, k + i1 / 2 - 4, 0);
                     }
                  }
               } else if (!this.isFriendLock) {
                  mFont.tahoma_7b_dark.drawString(g, mResources.not_lock_trade_upper, this.xScroll + this.wScroll / 2, k + i1 / 2 - 4, 2);
               } else {
                  mFont.tahoma_7b_dark.drawString(g, mResources.locked_trade_upper, this.xScroll + this.wScroll / 2, k + i1 / 2 - 4, 2);
               }
            } else if (i == this.currentListLength - 3) {
               mGraphics mgraphicsxx;
               int j3;
               if (this.isLock) {
                  mgraphicsxx = g;
                  j3 = 13748667;
               } else {
                  mgraphicsxx = g;
                  j3 = i == this.selected ? 16383818 : 15196114;
               }

               mgraphicsxx.setColor(j3);
               g._fillRect(j, k, l, i1);
               mGraphics mgraphicsx;
               int k3;
               if (this.isLock) {
                  mgraphicsx = g;
                  k3 = 13748667;
               } else {
                  mgraphicsx = g;
                  k3 = i == this.selected ? 7300181 : 9993045;
               }

               mgraphicsx.setColor(k3);
               g._fillRect(j1, k1, 34, l1);
               g.drawImage(imgTienHoa, j1 + 17, k1 + l1 / 2, 3);
               mFont.tahoma_7_green2.drawString(g, NinjaUtil.getMoneys(isMe ? this.moneyGD : this.friendMoneyGD) + " " + mResources.gold, j + 5, k + 11, 0);
               mFont.tahoma_7_green.drawString(g, mResources.tradeMoney, j + 5, k, 0);
            } else {
               if (myvector.size() == 0) {
                  return;
               }

               mGraphics mgraphicsxxxx;
               int i2;
               if (this.isLock) {
                  mgraphicsxxxx = g;
                  i2 = 13748667;
               } else {
                  mgraphicsxxxx = g;
                  i2 = i == this.selected ? 16383818 : 15196114;
               }

               mgraphicsxxxx.setColor(i2);
               g._fillRect(j, k, l, i1);
               mGraphics mgraphicsx;
               int j2;
               if (this.isLock) {
                  mgraphicsx = g;
                  j2 = 13748667;
               } else {
                  mgraphicsx = g;
                  j2 = i == this.selected ? 9541120 : 9993045;
               }

               mgraphicsx.setColor(j2);
               Item item = (Item)myvector.elementAt(i);
               if (item != null) {
                  for (int k2 = 0; k2 < item.itemOption.length; k2++) {
                     byte b0;
                     if (item.itemOption[k2].optionTemplate.id == 72
                        && item.itemOption[k2].param > 0
                        && getColorItemBg(b0 = getColorItemUpgrade(item.itemOption[k2].param)) != -1) {
                        mGraphics mgraphicsxx;
                        int l2;
                        if (this.isLock) {
                           mgraphicsxx = g;
                           l2 = 13748667;
                        } else {
                           mgraphicsxx = g;
                           int i3 = this.selected;
                           l2 = getColorItemBg(b0);
                        }

                        mgraphicsxx.setColor(l2);
                     }
                  }
               }

               g._fillRect(j1, k1, 34, l1);
               if (item != null) {
                  String s = "";
                  mFont mfont = mFont.tahoma_7_green2;
                  if (item.itemOption != null) {
                     for (int l3 = 0; l3 < item.itemOption.length; l3++) {
                        if (item.itemOption[l3].optionTemplate.id == 72) {
                           s = " [+" + item.itemOption[l3].param + "]";
                        }

                        if (item.itemOption[l3].optionTemplate.id == 41) {
                           if (item.itemOption[l3].param == 1) {
                              mfont = GetFont(0);
                           } else if (item.itemOption[l3].param == 2) {
                              mfont = GetFont(2);
                           } else if (item.itemOption[l3].param == 3) {
                              mfont = GetFont(8);
                           } else if (item.itemOption[l3].param == 4) {
                              mfont = GetFont(7);
                           }
                        }
                     }
                  }

                  mfont.drawString(g, item.template.name + s, j + 5, k + 1, 0);
                  String s1 = "";
                  if (item.itemOption != null) {
                     if (item.itemOption.length > 0 && item.itemOption[0] != null) {
                        s1 = s1 + item.itemOption[0].getOptionString();
                     }

                     mFont mfontx = mFont.tahoma_7_blue;
                     if (item.compare < 0 && item.template.type != 5) {
                        mfontx = mFont.tahoma_7_red;
                     }

                     if (item.itemOption.length > 1) {
                        for (int k4 = 1; k4 < item.itemOption.length; k4++) {
                           if (item.itemOption[k4] != null && item.itemOption[k4].optionTemplate.id != 102 && item.itemOption[k4].optionTemplate.id != 107) {
                              s1 = s1 + "," + item.itemOption[k4].getOptionString();
                           }
                        }
                     }

                     mfontx.drawString(g, s1, j + 5, k + 11, 0);
                  }

                  SmallImage.drawSmallImage(g, item.template.iconID, j1 + 17, k1 + l1 / 2, 0, 3);
                  if (item.itemOption != null) {
                     for (int i4 = 0; i4 < item.itemOption.length; i4++) {
                        this.paintOptItem(g, item.itemOption[i4].optionTemplate.id, j1, k1, l1);
                     }

                     for (int j4 = 0; j4 < item.itemOption.length; j4++) {
                        paintOptSlotItem(g, item.itemOption[j4].optionTemplate.id, item.itemOption[j4].param, j1, k1, 34, l1);
                     }
                  }

                  nro.hook.ui.UiItemCell.quantity(g, item, j1 + 34, k1 + l1); // Control Manager: UI (a pill under the quantity)
                  nro.hook.ui.UiItemCell.time(g, item, j1 + 33, k1 + 1); // Control Manager: UI (time left)
               }
            }
         }
      }

      this.paintScrollArrow(g);
   }

   public final void setTabPlayerMenu() {
      this.ITEM_HEIGHT = 24;
      this.currentListLength = this.vPlayerMenu.size();
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmtoX = 0;
   }

   public final void setTypeMapTrans() {
      this.type = 14;
      this.setType(0);
      this.ITEM_HEIGHT = 24;
      this.currentListLength = this.mapNames.length;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      boolean flag = false;
      this.cmtoY = 0;
      this.cmy = 0;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public void setTypeAccount() {
      this.type = 20;
      this.setType(0);
      if (mSystem.clientType == 5) {
         strAccount = new String[]{mResources.protectCode, mResources.friends, mResources.enemies, mResources.message};
         if (GameScr.canAutoPlay) {
            strAccount = new String[]{mResources.protectCode, mResources.friends, mResources.enemies, mResources.message, mResources.autoFunction};
         }
      } else {
         strAccount = new String[]{mResources.protectCode, mResources.friends, mResources.enemies, mResources.message, mResources.forumAndTopup};
         if (GameScr.canAutoPlay) {
            strAccount = new String[]{
               mResources.protectCode, mResources.friends, mResources.enemies, mResources.message, mResources.forumAndTopup, mResources.autoFunction
            };
         }

         if ((mSystem.clientType == 2 || mSystem.clientType == 7) && mResources.language != 2) {
            strAccount = new String[]{mResources.protectCode, mResources.friends, mResources.enemies, mResources.message, mResources.forumAndTopup};
            if (GameScr.canAutoPlay) {
               strAccount = new String[]{
                  mResources.protectCode, mResources.friends, mResources.enemies, mResources.message, mResources.forumAndTopup, mResources.autoFunction
               };
            }
         }
      }

      this.currentListLength = strAccount.length;
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public final void hide() {
      if (this.timeShow > 0) {
         this.isClose = false;
      } else {
         this.cp = null;
         if (this.isTypeShop() || TileMap.mapID == 45) {
            Char.myCharz().resetPartTemp();
         }

         if (this.chatTField != null && this.type == 13 && this.chatTField.isShow) {
            this.chatTField = null;
         }

         if (this.type == 13 && !this.isAccept) {
            Service.gI().giaodich((byte)3, -1, (byte)-1, -1);
         }

         if (this.type == 15) {
            Service.gI().sendThachDau(-1);
         }

         SoundMn.gI();
         GameScr.isPaint = true;
         TileMap.lastPlanetId = -1;
         if (imgMap != null) {
            imgMap = null;
         }

         System.gc();
         this.isClanOption = false;
         if (this.type != 4) {
            if (this.type == 24) {
               this.setTypeGameInfo();
            } else if (this.type == 23) {
               this.setTypeMain();
            } else if (this.type != 3 && this.type != 14) {
               if (this.type == 18 || this.type == 19 || this.type == 20 || this.type == 21) {
                  this.setTypeMain();
                  boolean flag3 = false;
                  this.cmtoX = 0;
                  this.cmx = 0;
               } else if (this.type != 8 && this.type != 11 && this.type != 16) {
                  this.isClose = true;
               } else {
                  this.setTypeAccount();
                  boolean flag2 = false;
                  this.cmtoX = 0;
                  this.cmx = 0;
               }
            } else if (this.isChangeZone) {
               this.isClose = true;
            } else {
               this.setTypeMain();
               boolean flag1 = false;
               this.cmtoX = 0;
               this.cmx = 0;
            }
         } else {
            this.setTypeMain();
            boolean flag = false;
            this.cmtoX = 0;
            this.cmx = 0;
         }

         Hint.clickNpc();
         GameCanvas.panel2 = null;
         GameCanvas.clearAllPointerEvent();
         GameCanvas.clearKeyPressed();
         GameCanvas.isFocusPanel2 = false;
         boolean flag4 = false;
         this.pointerDownFirstX = 0;
         this.pointerDownTime = 0;
         this.pointerIsDowning = false;
         if ((Char.myCharz().cHP <= 0L || Char.myCharz().statusMe == 14 || Char.myCharz().statusMe == 5) && Char.myCharz().meDead) {
            GameScr.gI().center = new Command(mResources.deadOptions[0], 11038, GameScr.gI());
            Char.myCharz().cHP = 0L;
         }
      }
   }

   public void paintMap(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(-this.cmxMap, -this.cmxLim);
      g.drawImage(imgMap, this.xScroll, this.yScroll, 0);
      SmallImage.drawSmallImage(g, GameScr.parts[Char.myCharz().head].pi[Char.CharInfo[0][0][0]].id, this.xMap, this.yMap + 5, 0, 3);
      byte b0 = 2;
      if (this.xMap <= 40) {
         b0 = 0;
      }

      if (this.xMap >= 220) {
         b0 = 1;
      }

      mFont.tahoma_7b_yellow.drawString(g, TileMap.mapName, this.xMap, this.yMap - 12, b0, mFont.tahoma_7_grey);
      int i = -1;
      if (GameScr.getTaskMapId() != -1) {
         for (int j = 0; j < mapId[TileMap.planetID].length; j++) {
            if (mapId[TileMap.planetID][j] == GameScr.getTaskMapId()) {
               i = j;
               break;
            }

            i = 4;
         }

         if (GameCanvas.gameTick % 4 > 0) {
            g.drawImage(ItemMap.imageFlare, this.xScroll + mapX[TileMap.planetID][i], this.yScroll + mapY[TileMap.planetID][i], 3);
         }
      }

      if (!GameCanvas.isTouch) {
         g.drawImage(imgBantay, this.xMove, this.yMove, StaticObj.TOP_RIGHT);

         for (int i1 = 0; i1 < mapX[TileMap.planetID].length; i1++) {
            int k = mapX[TileMap.planetID][i1] + this.xScroll;
            int l = mapY[TileMap.planetID][i1] + this.yScroll;
            if (Res.inRect(k - 15, l - 15, 30, 30, this.xMove, this.yMove)) {
               byte b1 = 2;
               if (k <= 20) {
                  b1 = 0;
               }

               if (k >= 220) {
                  b1 = 1;
               }

               mFont.tahoma_7b_yellow.drawString(g, TileMap.mapNames[mapId[TileMap.planetID][i1]], k, l - 12, b1, mFont.tahoma_7_grey);
               break;
            }
         }
      } else if (!this.isDraggingMap) {
         for (int j1 = 0; j1 < mapX[TileMap.planetID].length; j1++) {
            int k1 = mapX[TileMap.planetID][j1] + this.xScroll;
            int l1 = mapY[TileMap.planetID][j1] + this.yScroll;
            if (Res.inRect(k1 - 15, l1 - 15, 30, 30, this.pX, this.pY)) {
               byte b2 = 2;
               if (k1 <= 30) {
                  b2 = 0;
               }

               if (k1 >= 220) {
                  b2 = 1;
               }

               g.drawImage(imgBantay, k1, l1, StaticObj.TOP_RIGHT);
               mFont.tahoma_7b_yellow.drawString(g, TileMap.mapNames[mapId[TileMap.planetID][j1]], k1, l1 - 12, b2, mFont.tahoma_7_grey);
               break;
            }
         }
      }

      g.translate(-g.getTranslateX(), -g.getTranslateY());
      if (i != -1) {
         if (mapX[TileMap.planetID][i] + this.xScroll < this.cmxMap) {
            g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 5, this.xScroll + 5, this.yScroll + this.hScroll / 2 - 4, 0);
         }

         if (this.cmxMap + this.wScroll < mapX[TileMap.planetID][i] + this.xScroll) {
            g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 6, this.xScroll + this.wScroll - 5, this.yScroll + this.hScroll / 2 - 4, StaticObj.TOP_RIGHT);
         }

         if (mapY[TileMap.planetID][i] < this.cmxLim) {
            g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 1, this.xScroll + this.wScroll / 2, this.yScroll + 5, StaticObj.TOP_CENTER);
         }

         if (mapY[TileMap.planetID][i] > this.cmxLim + this.hScroll) {
            g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll - 5, StaticObj.BOTTOM_HCENTER);
         }
      }
   }

   public void paintSkill(mGraphics g) {
      g.setColor(16711680);
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      int i = Char.myCharz().nClass.skillTemplates.length;

      for (int j = 0; j < i + 6; j++) {
         int k = this.xScroll + 30;
         int l = this.yScroll + j * this.ITEM_HEIGHT;
         int i1 = this.wScroll - 30;
         int j1 = this.ITEM_HEIGHT - 1;
         int k1 = this.xScroll;
         int l1 = this.yScroll + j * this.ITEM_HEIGHT;
         if (l - this.cmy <= this.yScroll + this.hScroll && l - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(j == this.selected ? 16383818 : 15196114);
            if (j == 5) {
               g.setColor(j == this.selected ? 16776068 : 16765060);
            }

            g.fillRect(k, l, i1, j1);
            g.drawImage(GameScr.imgSkill, k1, l1, 0);
            if (j == 0) {
               SmallImage.drawSmallImage(g, 567, k1 + 4, l1 + 4, 0, 0);
               mFont.tahoma_7b_blue.drawString(g, mResources.hp + " " + mResources.root + ": " + NinjaUtil.getMoneys(Char.myCharz().cHPGoc), k + 5, l + 3, 0);
               mFont.tahoma_7_green2
                  .drawString(
                     g,
                     NinjaUtil.getMoneys(Char.myCharz().cHPGoc + 1000)
                        + " "
                        + mResources.potential
                        + ": "
                        + mResources.increaseLower
                        + " "
                        + Char.myCharz().hpFrom1000TiemNang,
                     k + 5,
                     l + 15,
                     0
                  );
            }

            if (j == 1) {
               SmallImage.drawSmallImage(g, 569, k1 + 4, l1 + 4, 0, 0);
               mFont.tahoma_7b_blue.drawString(g, mResources.ki + " " + mResources.root + ": " + NinjaUtil.getMoneys(Char.myCharz().cMPGoc), k + 5, l + 3, 0);
               mFont.tahoma_7_green2
                  .drawString(
                     g,
                     NinjaUtil.getMoneys(Char.myCharz().cMPGoc + 1000)
                        + " "
                        + mResources.potential
                        + ": "
                        + mResources.increaseLower
                        + " "
                        + Char.myCharz().mpFrom1000TiemNang,
                     k + 5,
                     l + 15,
                     0
                  );
            }

            if (j == 2) {
               SmallImage.drawSmallImage(g, 568, k1 + 4, l1 + 4, 0, 0);
               mFont.tahoma_7b_blue
                  .drawString(g, mResources.damage + " " + mResources.root + ": " + NinjaUtil.getMoneys(Char.myCharz().cDamGoc), k + 5, l + 3, 0);
               mFont.tahoma_7_green2
                  .drawString(
                     g,
                     NinjaUtil.getMoneys(Char.myCharz().cDamGoc * 100)
                        + " "
                        + mResources.potential
                        + ": "
                        + mResources.increaseLower
                        + " "
                        + Char.myCharz().damFrom1000TiemNang,
                     k + 5,
                     l + 15,
                     0
                  );
            }

            if (j == 3) {
               SmallImage.drawSmallImage(g, 721, k1 + 4, l1 + 4, 0, 0);
               mFont.tahoma_7b_blue
                  .drawString(g, mResources.armor + " " + mResources.root + ": " + NinjaUtil.getMoneys(Char.myCharz().cDefGoc), k + 5, l + 3, 0);
               mFont.tahoma_7_green2
                  .drawString(
                     g,
                     NinjaUtil.getMoneys(500000 + Char.myCharz().cDefGoc * 100000)
                        + " "
                        + mResources.potential
                        + ": "
                        + mResources.increaseLower
                        + " "
                        + Char.myCharz().defFrom1000TiemNang,
                     k + 5,
                     l + 15,
                     0
                  );
            }

            if (j == 4) {
               SmallImage.drawSmallImage(g, 719, k1 + 4, l1 + 4, 0, 0);
               String s = mResources.critical + " " + mResources.root + ": " + Char.myCharz().cCriticalGoc + "%";
               int i2;
               if ((i2 = Char.myCharz().cCriticalGoc) > critPotentialCost.length - 1) {
                  i2 = critPotentialCost.length - 1;
               }

               long j2 = critPotentialCost[i2];
               mFont.tahoma_7b_blue.drawString(g, s, k + 5, l + 3, 0);
               mFont.tahoma_7_green2
                  .drawString(
                     g,
                     Res.formatNumber(j2) + " " + mResources.potential + ": " + mResources.increaseLower + " " + Char.myCharz().criticalFrom1000Tiemnang,
                     k + 5,
                     l + 15,
                     0
                  );
            }

            if (j == 5) {
               if (specialInfo != null) {
                  SmallImage.drawSmallImage(g, specialImage, k1 + 4, l1 + 4, 0, 0);
                  String[] astring = mFont.tahoma_7.splitFontArray(specialInfo, 120);

                  for (int i3 = 0; i3 < astring.length; i3++) {
                     mFont.tahoma_7_green2.drawString(g, astring[i3], k + 5, l + 3 + i3 * 12, 0);
                  }
               } else {
                  mFont.tahoma_7_green2.drawString(g, "", k + 5, l + 9, 0);
               }
            }

            if (j >= 6) {
               SkillTemplate skilltemplate = Char.myCharz().nClass.skillTemplates[j - 6];
               SmallImage.drawSmallImage(g, skilltemplate.iconId, k1 + 4, l1 + 4, 0, 0);
               Skill skill;
               if ((skill = Char.myCharz().getSkill(skilltemplate)) != null) {
                  mFont.tahoma_7b_blue.drawString(g, skilltemplate.name, k + 5, l + 3, 0);
                  mFont.tahoma_7_blue.drawString(g, mResources.level + ": " + skill.point, k + i1 - 5, l + 3, 1);
                  if (skill.point == skilltemplate.maxPoint) {
                     mFont.tahoma_7_green2.drawString(g, mResources.maxLevelReached, k + 5, l + 15, 0);
                  } else if (skill.template.isSkillSpec()) {
                     String s3 = mResources.proficiency + ": ";
                     int j3 = mFont.tahoma_7_green2.getWidth(s3) + k + 5;
                     int k2 = l + 15;
                     mFont.tahoma_7_green2.drawString(g, s3, k + 5, k2, 0);
                     mFont mfont = mFont.tahoma_7_green2;
                     StringBuffer stringbuffer = new StringBuffer("(");
                     String s2;
                     if (skill.curExp / 10 >= 100) {
                        s2 = "MAX";
                     } else if (skill.curExp % 10 == 0) {
                        s2 = skill.curExp / 10 + "%";
                     } else {
                        s2 = skill.curExp / 10 + "." + skill.curExp % 10 % 10 + "%";
                     }

                     mfont.drawString(g, stringbuffer.append(s2).append(")").toString(), k + i1 - 5, k2, 1);
                     k2 += 4;
                     g.setColor(7169134);
                     g.fillRect(j3, k2, 50, 5);
                     int l2 = skill.curExp * 50 / 1000;
                     g.setColor(11992374);
                     g.fillRect(j3, k2, l2, 5);
                  } else {
                     mFont.tahoma_7_green2
                        .drawString(
                           g,
                           mResources.level
                              + " "
                              + (skill.point + 1)
                              + " "
                              + mResources.need
                              + " "
                              + Res.formatNumber(skilltemplate.skills[skill.point].powRequire)
                              + " "
                              + mResources.potential,
                           k + 5,
                           l + 15,
                           0
                        );
                  }
               } else {
                  Skill skill1 = skilltemplate.skills[0];
                  String s1 = mResources.need_upper + " " + Res.formatNumber(skill1.powRequire) + " " + mResources.potential_to_learn;
                  if (skill1.template.id == 24 || skill1.template.id == 25 || skill1.template.id == 26) {
                     s1 = mResources.need_upper + " " + Res.formatNumber(skill1.powRequire) + " " + mResources.tiemNangToWhisToLearn;
                  }

                  mFont.tahoma_7b_green.drawString(g, skilltemplate.name, k + 5, l + 3, 0);
                  mFont.tahoma_7_green2.drawString(g, s1, k + 5, l + 15, 0);
               }
            }
         }
      }

      this.paintScrollArrow(g);
   }

   public void doNotiRuby(int notiType) {
      try {
         this.currItem.kiguiPrice = Integer.parseInt(this.chatTField.tfChat.getText());
      } catch (Exception exception) {
         GameCanvas.startOKDlg(mResources.wrongMoneyInput);
         this.chatTField.isShow = false;
         return;
      }

      GameCanvas.startYesNoDlg(
         mResources.notiRuby, new Command(mResources.YES, this, notiType == 0 ? 11000 : 11001, null), new Command(mResources.NO, this, 11002, null)
      );
   }

   public void setTypeAuto() {
      this.type = 22;
      this.setType(0);
      this.currentListLength = strAuto.length;
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public final void itemRequest(byte itemAction, String info, byte where, byte index) {
      GameCanvas.endDlg();
      ItemObject itemobject;
      (itemobject = new ItemObject()).type = itemAction;
      itemobject.id = index;
      itemobject.where = where;
      GameCanvas.startYesNoDlg(info, new Command(mResources.YES, this, 2004, itemobject), new Command(mResources.NO, this, 4005, null));
   }

   public final void openTabClanIcon() {
      if (this.tabIcon == null) {
         this.tabIcon = new TabClanIcon();
      }

      this.tabIcon.name = this.chatTField.tfChat.getText();
      this.tabIcon.show(false);
      this.chatTField.isShow = false;
   }

   public void doFireArchivement() {
      if (this.selected >= 0 && Char.myCharz().arrArchive[this.selected].isFinish && !Char.myCharz().arrArchive[this.selected].isRecieve) {
         if (!GameCanvas.isTouch) {
            Service.gI().getArchivemnt(this.selected);
            return;
         }

         if (GameCanvas.px > this.xScroll + this.wScroll - 40) {
            Service.gI().getArchivemnt(this.selected);
         }
      }
   }

   public void paintGameSubInfo(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < contenInfo.length; i++) {
         int j;
         if ((j = this.yScroll + i * 15) - this.cmy <= this.yScroll + this.hScroll && j - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            mFont.tahoma_7b_dark.drawString(g, contenInfo[i], this.xScroll + 5, j + 6, 0);
         }
      }

      this.paintScrollArrow(g);
   }

   public void paintZone(mGraphics g) {
      g.setColor(16711680);
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      int[] aint = GameScr.gI().zones;
      int[] aint1 = GameScr.gI().pts;
      if (this.zoneGrid) {
         this.paintZoneGrid(g, aint, aint1);
         return;
      }

      for (int i = 0; i < aint1.length; i++) {
         int j = this.xScroll + 36;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 36;
         int i1 = this.ITEM_HEIGHT - 1;
         int j1 = this.xScroll;
         int k1 = this.yScroll + i * this.ITEM_HEIGHT;
         int l1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g._fillRect(j, k, l, i1);
            g.setColor(this.zoneColor[aint1[i]]);
            g._fillRect(j1, k1, 34, l1);
            if (aint[i] != -1) {
               if (aint1[i] != 1) {
                  mFont.tahoma_7_yellow.drawString(g, String.valueOf(aint[i]), j1 + 17, k + 6, 2);
               } else {
                  mFont.tahoma_7_grey.drawString(g, String.valueOf(aint[i]), j1 + 17, k + 6, 2);
               }

               mFont.tahoma_7_green2.drawString(g, GameScr.gI().numPlayer[i] + "/" + GameScr.gI().maxPlayer[i], j + 5, k + 6, 0);
            }

            if (GameScr.gI().rankName1[i] != null) {
               mFont.tahoma_7_grey.drawString(g, GameScr.gI().rankName1[i] + "(Top " + GameScr.gI().rank1[i] + ")", j + l - 2, k + 1, 1);
               mFont.tahoma_7_grey.drawString(g, GameScr.gI().rankName2[i] + "(Top " + GameScr.gI().rank2[i] + ")", j + l - 2, k + 11, 1);
            }

         }
      }

      this.paintScrollArrow(g);
   }

   /** The zone list as a grid (client-ui.md 3.3.1, UiZoneGrid; hud = Mới): number, players / max, fullness colour. */
   private void paintZoneGrid(mGraphics g, int[] aint, int[] aint1) {
      int cols = nro.hook.ui.UiZoneGrid.cols(this.wScroll);
      int cell = nro.hook.ui.UiZoneGrid.cell(this.wScroll);

      for (int i = 0; i < aint1.length; i++) {
         int x = this.xScroll + i % cols * cell;
         int y = this.yScroll + i / cols * cell;
         if (y - this.cmy > this.yScroll + this.hScroll || y - this.cmy < this.yScroll - cell) {
            continue;
         }

         g.setColor(i == this.selected ? 16383818 : 15196114);
         g._fillRect(x + 1, y + 1, cell - 2, cell - 2);
         g.setColor(this.zoneColor[aint1[i]]);
         g._fillRect(x + 1, y + cell - 7, cell - 2, 6);
         boolean here = aint[i] == TileMap.zoneID;
         g.setColor(here ? 9541120 : i == this.selected ? 9541120 : 11837316);
         g.drawRect(x + 1, y + 1, cell - 3, cell - 3);
         if (here) {
            g.drawRect(x + 2, y + 2, cell - 5, cell - 5);
         }

         if (aint[i] != -1) {
            (aint1[i] != 1 ? mFont.tahoma_7b_dark : mFont.tahoma_7_grey).drawString(g, String.valueOf(aint[i]), x + cell / 2, y + 4, 2);
            mFont.tahoma_7_green2.drawString(g, GameScr.gI().numPlayer[i] + "/" + GameScr.gI().maxPlayer[i], x + cell / 2, y + 16, 2);
         }
      }

      this.paintScrollArrow(g);
   }

   public static void paintMapInfo(mGraphics g) {
      mFont.tahoma_7b_white.drawString(g, mResources.planetNames[TileMap.planetID], 60, 4, 0);
      String s = "";
      if (TileMap.mapID >= 135 && TileMap.mapID <= 138) {
         s = " " + mResources.floor + TileMap.zoneID;
      }

      mFont.tahoma_7_yellow.drawString(g, TileMap.mapName + s, 60, 16, 0);
      mFont.tahoma_7b_white.drawString(g, mResources.questLocation + ": ", 60, 27, 0);
      if (GameScr.getTaskMapId() >= 0 && GameScr.getTaskMapId() <= TileMap.mapNames.length - 1) {
         mFont.tahoma_7_yellow.drawString(g, TileMap.mapNames[GameScr.getTaskMapId()], 60, 38, 0);
      } else {
         mFont.tahoma_7_yellow.drawString(g, mResources.any, 60, 38, 0);
      }
   }

   public void getCurrClanOtion() {
      this.isClanOption = false;
      if (this.type == 0 && this.mainTabName.length == 5 && this.currentTabIndex == 3) {
         this.isClanOption = false;
         if (this.selected == 0) {
            this.currClanOption = new int[this.clansOption.length];
            int i = 0;

            while (i < this.currClanOption.length) {
               this.currClanOption[i] = i++;
            }

            if (!this.isViewMember) {
               this.isClanOption = true;
            }
         } else if (this.selected != 1) {
            if (this.isSearchClan) {
               return;
            }

            if (this.selected > 0) {
               this.currClanOption = new int[1];
               int j = 0;

               while (j < this.currClanOption.length) {
                  this.currClanOption[j] = j++;
               }

               this.isClanOption = true;
            }
         }
      }
   }

   public final void setTypeMessage() {
      this.type = 8;
      this.setType(0);
      this.ITEM_HEIGHT = 24;
      this.setTabMessage();
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.currentTabIndex = 0;
   }

   public void addClanMemberDetail(Member m) {
      String s = "|0|1|" + m.name;
      String s1 = "\n|2|1|";
      if (m.role == 0) {
         s1 = "\n|7|1|";
      }

      if (m.role == 1) {
         s1 = "\n|1|1|";
      }

      if (m.role == 2) {
         s1 = "\n|0|1|";
      }

      this.popUpDetailInit(
         this.cp = new ChatPopup(),
         s
            + s1
            + Member.getRole(m.role)
            + "\n|2|1|"
            + mResources.power
            + ": "
            + m.powerPoint
            + "\n--\n|5|"
            + mResources.clan_capsuledonate
            + ": "
            + m.clanPoint
            + "\n|5|"
            + mResources.clan_capsuleself
            + ": "
            + m.curClanPoint
            + "\n|4|"
            + mResources.give_pea
            + ": "
            + m.donate
            + mResources.time
            + "\n|4|"
            + mResources.receive_pea
            + ": "
            + m.receive_donate
            + mResources.time
            + "\n|6|"
            + mResources.join_date
            + ": "
            + m.joinTime
      );
      this.partID = new int[]{m.head, m.leg, m.body};
      this.currItem = null;
      this.charInfo = null;
   }

   public void doFireEnemy() {
      if (this.selected >= 0 && this.vEnemy.size() != 0) {
         MyVector myvector = new MyVector("");
         this.currInfoItem = this.selected;
         myvector.addElement(new Command(mResources.revenge, this, 10000, this.vEnemy.elementAt(this.currInfoItem)));
         myvector.addElement(new Command(mResources.delete, this, 10001, this.vEnemy.elementAt(this.currInfoItem)));
         GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
         this.addLogMessage((InfoItem)this.vEnemy.elementAt(this.selected));
      }
   }

   public void paintScrollArrow(mGraphics g) {
      g.translate(-g.getTranslateX(), -g.getTranslateY());
      if (this.cmy > 24 && this.currentListLength > 0 || this.equals(GameCanvas.panel) && this.typeShop == 2 && this.maxPageShop[this.currentTabIndex] > 1) {
         g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 1, this.xScroll + this.wScroll - 12, this.yScroll + 3, 0);
      }

      if (this.cmy < this.cmyLim && this.currentListLength > 0
         || this.equals(GameCanvas.panel) && this.typeShop == 2 && this.maxPageShop[this.currentTabIndex] > 1) {
         g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, this.xScroll + this.wScroll - 12, this.yScroll + this.hScroll - 8, 0);
      }
   }

   public final void setTypeBodyOnly() {
      this.type = 7;
      this.setType(1);
      this.setTabInventory(true);
      this.currentTabIndex = 0;
   }

   public final void setTypeEnemy() {
      this.type = 16;
      this.setType(0);
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.currentListLength = this.vEnemy.size();
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      if (this.selected > this.currentListLength - 1) {
         this.selected = this.currentListLength - 1;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public void popUpDetailInit(ChatPopup popup, String chat) {
      popup.isClip = false;
      popup.sayWidth = 180;
      popup.cx = 3 + this.X - (this.X == 0 ? 0 : Res.abs(popup.sayWidth - this.W) + 8);
      popup.says = mFont.tahoma_7_red.splitFontArray(chat, popup.sayWidth - 10);
      popup.delay = 10000000;
      popup.c = null;
      popup.sayRun = 7;
      popup.ch = 15 - popup.sayRun + popup.says.length * 12 + 10;
      if (popup.ch > GameCanvas.h - 80) {
         popup.ch = GameCanvas.h - 80;
         popup.lim = popup.says.length * 12 - popup.ch + 17;
         if (popup.lim < 0) {
            popup.lim = 0;
         }

         ChatPopup.cmyText = 0;
         popup.isClip = true;
      }

      popup.cy = nro.hook.ui.UiDetail.top(this, popup, GameCanvas.menu.menuY - popup.ch); // Control Manager: UI (client-ui.md)

      while (popup.cy < 10) {
         popup.cy++;
         Menu menu = GameCanvas.menu;
         menu.menuY++;
      }

      popup.strY = 10;
   }

   public void paintOption(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < strCauhinh.length; i++) {
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 1;
         int i1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g.fillRect(j, k, l, i1);
            mFont.tahoma_7b_dark.drawString(g, strCauhinh[i], this.xScroll + 25, k + 6, 0);
         }
      }

      this.paintScrollArrow(g);
   }

   public void moveCamera() {
      if (this.timeShow > 0) {
         this.timeShow--;
      }

      if (this.justRelease && this.equals(GameCanvas.panel) && this.typeShop == 2 && this.maxPageShop[this.currentTabIndex] > 1) {
         if (this.cmy < -50) {
            InfoDlg.showWait();
            this.justRelease = false;
            if (this.currPageShop[this.currentTabIndex] <= 0) {
               Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, this.maxPageShop[this.currentTabIndex] - 1, -1);
            } else {
               Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, this.currPageShop[this.currentTabIndex] - 1, -1);
            }
         } else if (this.cmy > this.cmyLim + 50) {
            this.justRelease = false;
            InfoDlg.showWait();
            if (this.currPageShop[this.currentTabIndex] >= this.maxPageShop[this.currentTabIndex] - 1) {
               Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, 0, -1);
            } else {
               Service.gI().kigui((byte)4, -1, (byte)this.currentTabIndex, this.currPageShop[this.currentTabIndex] + 1, -1);
            }
         }
      }

      if (this.cmx != this.cmtoX && !this.pointerIsDowning) {
         this.cmvx = (this.cmtoX - this.cmx) * nro.hook.ui.UiWaits.SLIDE_GAIN; // Control Manager: UI (client-ui.md)
         this.cmdx = this.cmdx + this.cmvx;
         this.cmx = this.cmx + (this.cmdx >> 3);
         this.cmdx &= 15;
      }

      if (Math.abs(this.cmtoX - this.cmx) < 10) {
         this.cmx = this.cmtoX;
      }

      if (this.isClose) {
         this.isClose = false;
         this.cmtoX = this.wScroll;
      }

      if (this.cmtoX >= this.wScroll - 10 && this.cmx >= this.wScroll - 10 && this.position == 0) {
         this.isShow = false;
         this.cleanCombine();
         if (this.isChangeZone) {
            this.isChangeZone = false;
            if (Char.myCharz().cHP > 0L && Char.myCharz().statusMe != 14) {
               InfoDlg.showWait();
               if (this.type == 3) {
                  Service.gI().requestChangeZone(this.selected);
               } else if (this.type == 14) {
                  Service.gI().requestMapSelect(this.selected);
               }
            }
         }

         if (this.isSelectPlayerMenu) {
            this.isSelectPlayerMenu = false;
            int i = this.vPlayerMenu.size() - this.vPlayerMenu_id.size();
            if (Char.myCharz().charFocus != null && this.selected >= 0 && this.selected < this.vPlayerMenu.size()) {
               if (this.selected - i < 0) {
                  Char.myCharz().charFocus.menuSelect = this.selected;
               } else if (this.selected - i >= 0 && this.selected - i < this.vPlayerMenu_id.size()) {
                  Char.myCharz().charFocus.menuSelect = Short.parseShort((String)this.vPlayerMenu_id.elementAt(this.selected - i));
               }
            }

            if (this.selected >= 0 && this.selected < this.vPlayerMenu.size()) {
               ((Command)this.vPlayerMenu.elementAt(this.selected)).performAction();
            }
         }

         if (!this.isShow) {
            this.vPlayerMenu.removeAllElements();
            this.vPlayerMenu_id.removeAllElements();
            this.charMenu = null;
         }
      }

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

      this.cmyLast[this.currentTabIndex] = this.cmy;
   }

   public void setTabInventory(boolean resetSelect) {
      int count = Char.myCharz().arrItemBody.length + Char.myCharz().arrItemBag.length;
      this.currentListLength = this.invListLength(count);
      this.ITEM_HEIGHT = 24;
      this.cmyLim = this.invContentHeight(Char.myCharz().arrItemBody.length, count) - this.hScroll;
      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         boolean flag1 = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (resetSelect) {
         this.selected = GameCanvas.isTouch ? -1 : 0;
      }
   }

   public final void perform(int idAction, Object p) {
      if (idAction == 9999) {
         Service.gI().sendThachDau(((TopInfo)p).pId);
      } else if (idAction == 170391) {
         Rms.clearAll();
         if (mGraphics.zoomLevel > 1) {
            Rms.saveRMSInt("levelScreenKN", 1);
         } else {
            Rms.saveRMSInt("levelScreenKN", 0);
         }

         TaiptMidlet.instance.exit();
      } else if (idAction == 6001) {
         Item item7;
         (item7 = (Item)p).isSelect = false;
         GameCanvas.panel.vItemCombine.removeElement(item7);
         if (GameCanvas.panel.currentTabIndex == 0) {
            GameCanvas.panel.setTabCombine();
         }
      } else {
         if (idAction == 6000) {
            Item item = (Item)p;

            for (int i = 0; i < GameCanvas.panel.vItemCombine.size(); i++) {
               if (((Item)GameCanvas.panel.vItemCombine.elementAt(i)).template.id == item.template.id) {
                  GameCanvas.startOKDlg(mResources.itemAlreadyAdded);
                  return;
               }
            }

            item.isSelect = true;
            GameCanvas.panel.vItemCombine.addElement(item);
            if (GameCanvas.panel.currentTabIndex == 0) {
               GameCanvas.panel.setTabCombine();
            }
         }

         if (idAction == 7000) {
            if (this.isLock) {
               GameCanvas.startOKDlg(mResources.unlockBeforeTrade);
               return;
            }

            Item item2 = (Item)p;

            for (int j = 0; j < GameCanvas.panel.vMyGD.size(); j++) {
               if (((Item)GameCanvas.panel.vMyGD.elementAt(j)).indexUI == item2.indexUI) {
                  GameCanvas.startOKDlg(mResources.itemAlreadyAdded);
                  return;
               }
            }

            if (item2.quantity > 1) {
               if (this.chatTField == null) {
                  this.chatTField = new ChatTextField();
                  this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                  this.chatTField.initChatTextField();
                  this.chatTField.parentScreen = GameCanvas.panel;
               }

               this.chatTField.strChat = mResources.inputTradeQuantity;
               this.chatTField.tfChat.name = mResources.inputQuantity;
               this.chatTField.to = "";
               this.chatTField.isShow = true;
               this.chatTField.tfChat.setIputType(1);
               if (GameCanvas.isTouch) {
                  this.chatTField.tfChat.doChangeToTextBox();
               }

               return;
            }

            item2.isSelect = true;
            Item item8;
            (item8 = new Item()).template = item2.template;
            item8.itemOption = item2.itemOption;
            item8.indexUI = item2.indexUI;
            GameCanvas.panel.vMyGD.addElement(item8);
            Service.gI().giaodich((byte)2, -1, (byte)item8.indexUI, item8.quantity);
         }

         if (idAction == 7001) {
            Item item6;
            (item6 = (Item)p).isSelect = false;
            GameCanvas.panel.vMyGD.removeElement(item6);
            if (GameCanvas.panel.currentTabIndex == 1) {
               GameCanvas.panel.setTabGiaoDich(true);
            }

            Service.gI().giaodich((byte)4, -1, (byte)item6.indexUI, -1);
         } else if (idAction == 7002) {
            this.isAccept = true;
            GameCanvas.endDlg();
            Service.gI().giaodich((byte)7, -1, (byte)-1, -1);
            this.hide();
         } else if (idAction == 8003) {
            Service.gI().friend((byte)1, ((InfoItem)p).charInfo.charID);
         } else if (idAction == 8002) {
            Service.gI().friend((byte)2, ((InfoItem)p).charInfo.charID);
         } else if (idAction == 8004) {
            Service.gI().gotoPlayer(((InfoItem)p).charInfo.charID);
         } else if (idAction == 8001) {
            Res.outz("chat player");
            InfoItem infoitem = (InfoItem)p;
            if (this.chatTField == null) {
               this.chatTField = new ChatTextField();
               this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
               this.chatTField.initChatTextField();
               this.chatTField.parentScreen = GameCanvas.panel;
            }

            this.chatTField.strChat = mResources.chat_player;
            this.chatTField.tfChat.name = mResources.chatWith + " " + infoitem.charInfo.cName;
            this.chatTField.to = "";
            this.chatTField.isShow = true;
            this.chatTField.tfChat.isFocus = true;
            this.chatTField.tfChat.setIputType(0);
            if (GameCanvas.isTouch) {
               this.chatTField.tfChat.doChangeToTextBox();
            }
         } else if (idAction == 1000) {
            Service.gI().getItem((byte)0, (byte)getInventorySelectBody(this.selected, this.newSelected));
         } else if (idAction == 1001) {
            Service.gI().getItem(BAG_BOX, (byte)getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody));
         } else if (idAction == 1003) {
            this.hide();
         } else if (idAction == 1002) {
            Service.gI().getItem(BODY_BOX, (byte)getInventorySelectBody(this.selected, this.newSelected));
         } else if (idAction == 2011) {
            Service.gI().useItem((byte)1, (byte)2, (byte)getInventorySelectBody(this.selected, this.newSelected), (short)-1);
         } else if (idAction == 2010) {
            Service.gI().useItem((byte)0, (byte)2, (byte)getInventorySelectBody(this.selected, this.newSelected), (short)-1);
            Item item5;
            if ((item5 = (Item)p) != null && (item5.template.id == 193 || item5.template.id == 194)) {
               GameCanvas.panel.hide();
            }
         } else if (idAction == 2000) {
            Service.gI().getItem(BAG_BODY, (byte)getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody));
         } else if (idAction == 2001) {
            Res.outz("use item");
            Item item4 = (Item)p;
            boolean flag2;
            byte b4;
            if (!(flag2 = isInventorySelectBody(this.selected, this.newSelected, Char.myCharz().arrItemBody))) {
               b4 = (byte)getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody);
            } else {
               b4 = (byte)getInventorySelectBody(this.selected, this.newSelected);
            }

            Service.gI().useItem((byte)0, (byte)(flag2 ? 0 : 1), b4, (short)-1);
            if (item4.template.id == 193 || item4.template.id == 194) {
               GameCanvas.panel.hide();
            }
         } else if (idAction == 2002) {
            Service.gI().getItem(BODY_BAG, (byte)getInventorySelectBody(this.selected, this.newSelected));
         } else if (idAction == 2003) {
            Res.outz("remove item");
            boolean flag1;
            byte b2;
            if (!(flag1 = isInventorySelectBody(this.selected, this.newSelected, Char.myCharz().arrItemBody))) {
               b2 = (byte)getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody);
            } else {
               b2 = (byte)getInventorySelectBody(this.selected, this.newSelected);
            }

            Service.gI().useItem((byte)1, (byte)(flag1 ? 0 : 1), b2, (short)-1);
         } else if (idAction == 2004) {
            GameCanvas.endDlg();
            ItemObject itemobject1;
            byte b1 = (byte)(itemobject1 = (ItemObject)p).where;
            byte b3 = (byte)itemobject1.id;
            Service.gI().useItem((byte)(itemobject1.type == 0 ? 3 : 2), b1, b3, (short)-1);
         } else if (idAction == 2005) {
            Service.gI().getItem(BAG_PET, (byte)getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody));
         } else if (idAction == 2006) {
            Char.myPetz();
            Service.gI().getItem(PET_BAG, (byte)this.selected);
         } else if (idAction == 30001) {
            Res.outz("nhan do");
            Service.gI().buyItem((byte)0, this.selected, 0);
         } else if (idAction == 30002) {
            Res.outz("xoa do");
            Service.gI().buyItem((byte)1, this.selected, 0);
         } else if (idAction == 30003) {
            Res.outz("nhan tat");
            Service.gI().buyItem((byte)2, this.selected, 0);
         } else if (idAction == 3000) {
            Res.outz("mua do");
            Service.gI().buyItem((byte)0, ((Item)p).template.id, 0);
         } else if (idAction == 3001) {
            Item item3 = (Item)p;
            GameCanvas.msgdlg.pleaseWait();
            Service.gI().buyItem((byte)1, item3.template.id, 0);
         } else if (idAction == 3002) {
            GameCanvas.endDlg();
            boolean flag;
            byte b0;
            if (!(flag = isInventorySelectBody(this.selected, this.newSelected, Char.myCharz().arrItemBody))) {
               b0 = (byte)getInventorySelectBag(this.selected, this.newSelected, Char.myCharz().arrItemBody);
            } else {
               b0 = (byte)getInventorySelectBody(this.selected, this.newSelected);
            }

            Service.gI().saleItem((byte)0, (byte)(flag ? 0 : 1), b0);
         } else if (idAction == 3003) {
            GameCanvas.endDlg();
            ItemObject itemobject = (ItemObject)p;
            Service.gI().saleItem((byte)1, (byte)itemobject.type, (short)itemobject.id);
         } else if (idAction == 3004) {
            Service.gI().buyItem((byte)3, ((Item)p).template.id, 0);
         } else if (idAction == 3005) {
            Res.outz("mua do");
            Service.gI().buyItem((byte)3, ((Item)p).template.id, 0);
         } else {
            Clan clan;
            if (idAction == 4000 && (clan = (Clan)p) != null) {
               GameCanvas.endDlg();
               Service.gI().clanMessage(2, null, clan.ID);
            } else {
               Clan clan1;
               if (idAction == 4001 && (clan1 = (Clan)p) != null) {
                  InfoDlg.showWait();
                  this.clanReport = mResources.pleaseWait;
                  Service.gI().clanMember(clan1.ID);
               } else if (idAction == 4005) {
                  GameCanvas.endDlg();
               } else if (idAction == 4007) {
                  GameCanvas.endDlg();
               } else if (idAction == 4006) {
                  Service.gI().clanDonate(((ClanMessage)p).id);
               } else if (idAction == 5001) {
                  Service.gI().clanRemote(((Member)p).id, (byte)0);
               } else if (idAction == 5002) {
                  Service.gI().clanRemote(((Member)p).id, (byte)1);
               } else if (idAction == 5003) {
                  Service.gI().clanRemote(((Member)p).id, (byte)2);
               } else if (idAction == 5004) {
                  Service.gI().clanRemote(((Member)p).id, (byte)-1);
               } else if (idAction == 9000) {
                  Service.gI().upPotential(this.selected, 1);
                  GameCanvas.endDlg();
                  InfoDlg.showWait();
               } else if (idAction == 9006) {
                  Service.gI().upPotential(this.selected, 10);
                  GameCanvas.endDlg();
                  InfoDlg.showWait();
               } else if (idAction == 9007) {
                  Service.gI().upPotential(this.selected, 100);
                  GameCanvas.endDlg();
                  InfoDlg.showWait();
               } else if (idAction == 9002) {
                  Skill skill2;
                  if ((skill2 = (Skill)p).template.isSkillSpec()) {
                     GameCanvas.startOKDlg(mResources.updSkill);
                  } else {
                     GameCanvas.startOKDlg(
                        mResources.whenHave + skill2.powRequire + mResources.tiemNangFreeUpgrade + skill2.moreInfo + mResources.buySkillBookFromUron
                     );
                  }
               } else if (idAction == 9003) {
                  if (GameCanvas.isTouch) {
                     GameScr.gI();
                     GameScr.doSetOnScreenSkill((SkillTemplate)p);
                  } else {
                     GameScr.gI();
                     GameScr.doSetKeySkill((SkillTemplate)p);
                  }
               } else if (idAction == 9004) {
                  Skill skill1;
                  if ((skill1 = (Skill)p).template.isSkillSpec()) {
                     GameCanvas.startOKDlg(mResources.learnSkill);
                  } else {
                     GameCanvas.startOKDlg(
                        mResources.whenHave + skill1.powRequire + mResources.tiemNangFreeUpgrade + skill1.moreInfo + mResources.buySkillBookFromUron
                     );
                  }
               } else if (idAction == 10000) {
                  Service.gI().enemy((byte)1, ((InfoItem)p).charInfo.charID);
                  GameCanvas.panel.hideNow();
               } else if (idAction == 10001) {
                  Service.gI().enemy((byte)2, ((InfoItem)p).charInfo.charID);
                  InfoDlg.showWait();
               } else if (idAction == 10012) {
                  if (this.chatTField == null) {
                     this.chatTField = new ChatTextField();
                     this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                     this.chatTField.initChatTextField();
                     this.chatTField.parentScreen = GameCanvas.panel2 == null ? GameCanvas.panel : GameCanvas.panel2;
                  }

                  this.chatTField.tfChat.setIputType(1);
                  this.chatTField.tfChat.setText("");
                  if (this.currItem.quantity == 1) {
                     this.chatTField.strChat = mResources.sellForGold;
                     this.chatTField.tfChat.name = mResources.inputMoney;
                  } else {
                     this.chatTField.strChat = mResources.inputQuantity + " ";
                     this.chatTField.tfChat.name = mResources.inputQuantity;
                  }

                  this.chatTField.tfChat.setMaxTextLenght(10);
                  this.chatTField.to = "";
                  this.chatTField.isShow = true;
                  this.chatTField.tfChat.setIputType(1);
                  if (GameCanvas.isTouch) {
                     this.chatTField.tfChat.doChangeToTextBox();
                  }
               } else if (idAction == 10013) {
                  if (this.chatTField == null) {
                     this.chatTField = new ChatTextField();
                     this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                     this.chatTField.initChatTextField();
                     this.chatTField.parentScreen = GameCanvas.panel2 == null ? GameCanvas.panel : GameCanvas.panel2;
                  }

                  this.chatTField.tfChat.setIputType(1);
                  this.chatTField.tfChat.setText("");
                  if (this.currItem.quantity == 1) {
                     this.chatTField.strChat = mResources.sellForNgoc;
                     this.chatTField.tfChat.name = mResources.inputMoney;
                  } else {
                     this.chatTField.strChat = mResources.inputQuantity + "  ";
                     this.chatTField.tfChat.name = mResources.inputQuantity;
                  }

                  this.chatTField.to = "";
                  this.chatTField.isShow = true;
                  this.chatTField.tfChat.setIputType(1);
                  if (GameCanvas.isTouch) {
                     this.chatTField.tfChat.doChangeToTextBox();
                  }
               } else if (idAction == 10014) {
                  Service.gI().kigui((byte)1, ((Item)p).itemId, (byte)-1, -1, -1);
                  InfoDlg.showWait();
               } else if (idAction == 10015) {
                  Service.gI().kigui((byte)2, ((Item)p).itemId, (byte)-1, -1, -1);
                  InfoDlg.showWait();
               } else if (idAction == 10016) {
                  Item item9 = (Item)p;
                  Service.gI().kigui((byte)3, item9.itemId, (byte)0, item9.buyCoin, -1);
                  InfoDlg.showWait();
               } else if (idAction == 10017) {
                  Item item1 = (Item)p;
                  Service.gI().kigui((byte)3, item1.itemId, (byte)1, item1.buyGold, -1);
                  InfoDlg.showWait();
               } else if (idAction == 10018) {
                  Service.gI().kigui((byte)5, ((Item)p).itemId, (byte)-1, -1, -1);
                  InfoDlg.showWait();
               } else if (idAction == 10019) {
                  Session_ME.gI().close();
                  Rms.saveRMSString(Rms.rmsAcc, "");
                  Rms.saveRMSString(Rms.rmsPass, "");
                  GameCanvas.loginScr.tfPass.setText("");
                  GameCanvas.loginScr.tfUser.setText("");
                  GameCanvas.loginScr.isLogin2 = false;
                  GameCanvas.serverScreen.switchToMe();
                  GameCanvas.endDlg();
                  this.hide();
               } else if (idAction == 10020) {
                  GameCanvas.endDlg();
               } else if (idAction == 10030) {
                  Service.gI().getFlag((byte)1, (byte)this.selected);
                  GameCanvas.panel.hideNow();
               } else if (idAction == 10031) {
                  Session_ME.gI().close();
               } else if (idAction == 11000) {
                  Service.gI().kigui((byte)0, this.currItem.itemId, (byte)1, this.currItem.kiguiPrice, 1);
                  GameCanvas.endDlg();
               } else if (idAction == 11001) {
                  Service.gI().kigui((byte)0, this.currItem.itemId, (byte)1, this.currItem.kiguiPrice, this.currItem.quantilyToBuy);
                  GameCanvas.endDlg();
               } else if (idAction == 11002) {
                  this.chatTField.isShow = false;
                  GameCanvas.endDlg();
               }
            }
         }
      }
   }

   public void doFireZone() {
      if (this.selected != -1) {
         Res.outz("FIRE ZONE");
         nro.hook.ui.UiZone.fire(this); // Control Manager: UI (client-ui.md)
      }
   }

   public final void saleRequest(byte saleType, String info, short id) {
      ItemObject itemobject;
      (itemobject = new ItemObject()).type = saleType;
      itemobject.id = id;
      GameCanvas.startYesNoDlg(info, new Command(mResources.YES, this, 3003, itemobject), new Command(mResources.NO, this, 4005, null));
   }

   public void openRadar() {
      this.hide();
      if (RadarScr.list == null || RadarScr.list.size() == 0) {
         Service.gI().SendRada(0, -1);
      }

      RadarScr.getInstance().switchToMe();
   }

   public void doFireCombine() {
      if (this.currentTabIndex == 0) {
         if (this.selected == -1) {
            return;
         }

         if (this.vItemCombine.size() == 0) {
            return;
         }

         if (this.selected == this.vItemCombine.size()) {
            this.keyTouchCombine = -1;
            this.selected = GameCanvas.isTouch ? -1 : 0;
            InfoDlg.showWait();
            Service.gI().combine((byte)1, this.vItemCombine);
            return;
         }

         if (this.selected > this.vItemCombine.size() - 1) {
            return;
         }

         this.currItem = (Item)GameCanvas.panel.vItemCombine.elementAt(this.selected);
         MyVector myvector;
         (myvector = new MyVector("")).addElement(new Command(mResources.GETOUT, this, 6001, this.currItem));
         if (this.currItem != null) {
            GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
            this.addItemDetail(this.currItem);
         } else {
            this.cp = null;
         }
      }

      if (this.currentTabIndex == 1) {
         this.doFireInventory();
      }
   }

   public final void setTabShop() {
      this.ITEM_HEIGHT = 24;
      if (this.currentTabIndex == this.currentTabName.length - 1 && GameCanvas.panel2 == null && this.typeShop != 2) {
         int count = Char.myCharz().arrItemBody.length + Char.myCharz().arrItemBag.length;
         this.currentListLength = this.invListLength(count);
         this.cmyLim = this.invContentHeight(Char.myCharz().arrItemBody.length, count) - this.hScroll; // the bag grid (paintInventory)
      } else {
         this.currentListLength = Char.myCharz().arrItemShop[this.currentTabIndex].length;
         this.cmyLim = (this.shopGrid() ? nro.hook.ui.UiZoneGrid.height(this.currentListLength, this.wScroll)
            : this.currentListLength * this.ITEM_HEIGHT) - this.hScroll;
      }

      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmtoX = 0;
   }

   public void setTabBox() {
      int count = Char.myCharz().arrItemBox.length;
      this.currentListLength = this.invListLength(count);
      this.ITEM_HEIGHT = 24;
      this.cmyLim = this.invContentHeight(0, count) - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 9;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmtoX = 0;
   }

   public void paintTop(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      g.setColor(0);
      if (this.currentListLength != 0) {
         int i;
         if ((i = (this.cmy + this.hScroll) / 24 + 1) < this.hScroll / 24 + 1) {
            i = this.hScroll / 24 + 1;
         }

         if (i > this.currentListLength) {
            i = this.currentListLength;
         }

         int j;
         if ((j = this.cmy / 24) >= i) {
            j = i - 1;
         }

         if (j < 0) {
            j = 0;
         }

         for (int k = j; k < i; k++) {
            int l = this.xScroll;
            int i1 = this.yScroll + k * this.ITEM_HEIGHT;
            int j1 = this.ITEM_HEIGHT - 1;
            int k1 = this.xScroll + 24;
            int l1 = this.yScroll + k * this.ITEM_HEIGHT;
            int i2 = this.wScroll - 24;
            int j2 = this.ITEM_HEIGHT - 1;
            g.setColor(k == this.selected ? 16383818 : 15196114);
            g.fillRect(k1, l1, i2, j2);
            g.setColor(k == this.selected ? 9541120 : 9993045);
            g.fillRect(l, i1, 24, j1);
            TopInfo topinfo = (TopInfo)this.vTop.elementAt(k);
            if (topinfo.headICON != -1) {
               SmallImage.drawSmallImage(g, topinfo.headICON, l, i1, 0, 0);
            } else {
               Part part = GameScr.parts[topinfo.headID];
               SmallImage.drawSmallImage(g, part.pi[Char.CharInfo[0][0][0]].id, l + part.pi[Char.CharInfo[0][0][0]].dx, i1 + j2 - 1, 0, 36);
            }

            g.setClip(this.xScroll, this.yScroll + this.cmy, this.wScroll, this.hScroll);
            if (topinfo.pId != Char.myCharz().charID) {
               mFont.tahoma_7b_green.drawString(g, topinfo.name, k1 + 5, l1, 0);
            } else {
               mFont.tahoma_7b_red.drawString(g, topinfo.name, k1 + 5, l1, 0);
            }

            mFont.tahoma_7_blue.drawString(g, topinfo.info, k1 + i2 - 5, l1 + 11, 1);
            mFont.tahoma_7_green2.drawString(g, mResources.rank + ": " + topinfo.rank, k1 + 5, l1 + 11, 0);
         }

         this.paintScrollArrow(g);
      }
   }

   public void setTypeGameInfo() {
      this.currentListLength = vGameInfo.size();
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int i = this.cmyLim;
         this.cmtoY = i;
         this.cmy = i;
      }

      this.type = 23;
      this.setType(0);
   }

   public static int getXMap() {
      for (int i = 0; i < mapId[TileMap.planetID].length; i++) {
         if (TileMap.mapID == mapId[TileMap.planetID][i]) {
            return mapX[TileMap.planetID][i];
         }
      }

      return -1;
   }

   public final void setTypeBox() {
      this.type = 2;
      if (GameCanvas.w > 2 * WIDTH_PANEL) {
         boxTabName = new String[][]{mResources.itemBoxTwoLine};
      } else {
         boxTabName = new String[][]{mResources.itemBoxTwoLine, mResources.inventoryTwoLine};
      }

      this.tabName[2] = boxTabName;
      this.setType(0);
      if (this.currentTabIndex == 0) {
         this.setTabBox();
      }

      if (this.currentTabIndex == 1) {
         this.setTabInventory(true);
      }

      if (GameCanvas.w > 2 * WIDTH_PANEL) {
         (GameCanvas.panel2 = new Panel()).tabName[7] = new String[][]{{""}};
         GameCanvas.panel2.setTypeBodyOnly();
         GameCanvas.panel2.show();
      }
   }

   public void addLogMessage(InfoItem info) {
      String s = "|0|1|" + info.charInfo.cName + "\n";
      String s1;
      if (info.isOnline) {
         s1 = s + "|4|1|" + mResources.online;
      } else {
         s1 = s + "|3|1|" + mResources.offline;
      }

      this.popUpDetailInit(this.cp = new ChatPopup(), s1 + "\n--\n|5|" + mResources.power + ": " + info.s);
      this.charInfo = info.charInfo;
      this.currItem = null;
   }

   public final void setTypeTop(byte t) {
      this.type = 15;
      this.setType(0);
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.currentListLength = this.vTop.size();
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      if (this.selected > this.currentListLength - 1) {
         this.selected = this.currentListLength - 1;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
      this.isThachDau = t != 0;
   }

   public void paintLogChat(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      g.setColor(0);
      if (this.logChat.size() == 0) {
         mFont.tahoma_7_green2
            .drawString(g, mResources.noMessage, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll / 2 - mFont.tahoma_7.getWidth() / 2 + 24, 2);
      }

      for (int i = 0; i < this.currentListLength; i++) {
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.ITEM_HEIGHT - 1;
         int i1 = this.xScroll + 24;
         int j1 = this.yScroll + i * this.ITEM_HEIGHT;
         int k1 = this.wScroll - 24;
         int l1 = this.ITEM_HEIGHT - 1;
         if (i == 0) {
            g.setColor(15196114);
            g._fillRect(j, j1, this.wScroll, l1);
            g.drawImage(i == this.selected ? GameScr.imgLbtn2 : GameScr.imgLbtnFocus2, this.xScroll + this.wScroll - 5, j1 + 2, StaticObj.TOP_RIGHT);
            (i == this.selected ? mFont.tahoma_7b_green2 : mFont.tahoma_7b_dark)
               .drawString(g, this.isViewChatServer ? mResources.select2 : mResources.select3, this.xScroll + this.wScroll - 22, j1 + 7, 2);
            mFont.tahoma_7_grey
               .drawString(g, this.isViewChatServer ? mResources.hideWorldChat : mResources.showWorldChat, this.xScroll + 5, j1 + l1 / 2 - 4, 0);
         } else {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g._fillRect(i1, j1, k1, l1);
            g.setColor(i == this.selected ? 9541120 : 9993045);
            g._fillRect(j, k, 24, l);
            InfoItem infoitem;
            if ((infoitem = (InfoItem)this.logChat.elementAt(i - 1)).charInfo.headICON != -1) {
               SmallImage.drawSmallImage(g, infoitem.charInfo.headICON, j, k, 0, 0);
            } else {
               Part part = GameScr.parts[infoitem.charInfo.head];
               SmallImage.drawSmallImage(
                  g, part.pi[Char.CharInfo[0][0][0]].id, j + part.pi[Char.CharInfo[0][0][0]].dx, k + part.pi[Char.CharInfo[0][0][0]].dy, 0, 0
               );
            }

            g.setClip(this.xScroll, this.yScroll + this.cmy, this.wScroll, this.hScroll);
            mFont.tahoma_7b_green2.drawString(g, infoitem.charInfo.cName, i1 + 5, j1, 0);
            if (!infoitem.isChatServer) {
               mFont.tahoma_7_blue.drawString(g, Res.split(infoitem.s, "|", 0)[2], i1 + 5, j1 + 11, 0);
            } else {
               mFont.tahoma_7_red.drawString(g, Res.split(infoitem.s, "|", 0)[2], i1 + 5, j1 + 11, 0);
            }
         }
      }

      this.paintScrollArrow(g);
   }

   public final void paint(mGraphics g) {
      this.invGrid = false; // set again by paintInventory when the bag grid is on screen
      g.translate(-g.getTranslateX(), -g.getTranslateY());
      g.translate(-this.cmx, 0);
      g.translate(this.X, 0);
      if (GameCanvas.panel.combineSuccess != -1) {
         if (this.equals(GameCanvas.panel)) {
            GameScr.gI();
            GameScr.paintBlackSky(g);
            g.translate(-GameScr.cmx, -GameScr.cmy);
            if (this.typeCombine < 3) {
               for (int i = 0; i < GameScr.vNpc.size(); i++) {
                  Npc npc = (Npc)GameScr.vNpc.elementAt(i);
                  if (npc.template.npcTemplateId == this.idNPC) {
                     npc.paint(g);
                     if (npc.chatInfo != null) {
                        npc.chatInfo.paint(g, npc.cx, npc.cy - npc.ch - GameCanvas.transY, npc.cdir);
                     }
                  }
               }
            }

            GameCanvas.resetTrans(g);
            if (GameCanvas.gameTick % 4 == 0) {
               g.drawImage(ItemMap.imageFlare, this.xS - 5, this.yS + 15, 33);
               g.drawImage(ItemMap.imageFlare, this.xS + 5, this.yS + 15, 33);
               g.drawImage(ItemMap.imageFlare, this.xS, this.yS + 15, 33);
            }

            for (int j = 0; j < Effect2.vEffect3.size(); j++) {
               ((Effect2)Effect2.vEffect3.elementAt(j)).paint(g);
            }

            if (GameCanvas.gameTick % 4 == 0) {
               g.drawImage(ItemMap.imageFlare, this.xS, this.yS + 15, 33);
            }

            if (this.typeCombine == 0) {
               for (int k = 0; k < this.yArgS.length; k++) {
                  SmallImage.drawSmallImage(g, this.iconID1, this.xS, this.yS, 0, 3);
                  if (this.isPaintCombine) {
                     SmallImage.drawSmallImage(g, this.iconID2, this.xDotS[k], this.yDotS[k], 0, 3);
                  }
               }
            } else if (this.typeCombine == 1) {
               if (!this.isPaintCombine) {
                  SmallImage.drawSmallImage(g, this.iconID3, this.xS, this.yS, 0, 3);
               } else {
                  for (int l = 0; l < this.yArgS.length; l++) {
                     SmallImage.drawSmallImage(g, this.iconID1, this.xDotS[0], this.yDotS[0], 0, 3);
                     SmallImage.drawSmallImage(g, this.iconID2, this.xDotS[1], this.yDotS[1], 0, 3);
                  }
               }
            } else if (this.typeCombine == 2) {
               if (!this.isPaintCombine) {
                  SmallImage.drawSmallImage(g, this.iconID3, this.xS, this.yS, 0, 3);
               } else {
                  for (int i1 = 0; i1 < this.yArgS.length; i1++) {
                     SmallImage.drawSmallImage(g, this.iconID1, this.xDotS[i1], this.yDotS[i1], 0, 3);
                  }
               }
            } else if (this.typeCombine == 3) {
               if (!this.isPaintCombine) {
                  SmallImage.drawSmallImage(g, this.iconID3, this.xS, this.yS, 0, 3);
               } else {
                  SmallImage.drawSmallImage(g, this.iconID1, this.xS, this.yS, 0, 3);
               }
            } else {
               if (this.typeCombine != 4) {
                  return;
               }

               if (this.isPaintCombine) {
                  for (int j1 = 0; j1 < this.iconIDCombine.length; j1++) {
                     SmallImage.drawSmallImage(g, this.iconIDCombine[j1], this.xDotS[j1], this.yDotS[j1], 0, 3);
                  }

                  return;
               }

               if (this.iconID3 == -1) {
                  return;
               }

               SmallImage.drawSmallImage(g, this.iconID3, this.xS, this.yS, 0, 3);
            }
         }
      } else {
         Paint.paintFrameSimple(this.X, 0, this.W, this.H, g);

         try {
            g.setClip(this.X + 1, 0, this.W - 2, this.yScroll - 2);
            g.setColor(9993045);
            g.fillRect(this.X, 0, this.W - 2, 50);
            switch (this.type) {
               case 0:
                  if (this.currentTabIndex == 0) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                     this.paintMyInfo(g);
                  }

                  if (this.currentTabIndex == 1) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                     this.paintCharStats(g);
                  }

                  if (this.currentTabIndex == 2) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                     mFont.tahoma_7_white.drawString(g, "Top " + Char.myCharz().rank, this.X + 45 + (this.W - 50) / 2, 2, 2);
                     mFont.tahoma_7_yellow.drawString(g, mResources.tiemNang, this.X + 45 + (this.W - 50) / 2, 14, 2);
                     mFont.tahoma_7_white
                        .drawString(
                           g,
                           NinjaUtil.getMoneys(Char.myCharz().cTiemNang),
                           this.X + (GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0) + 45 + (this.W - 50) / 2,
                           26,
                           2
                        );
                     mFont.tahoma_7_yellow
                        .drawString(
                           g,
                           mResources.active + ": " + NinjaUtil.getMoneys(Char.myCharz().cNangdong),
                           this.X + (GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0) + 45 + (this.W - 50) / 2,
                           38,
                           2
                        );
                  }

                  if (this.currentTabIndex == 3) {
                     if (this.mainTabName.length == 5) {
                        if (Char.myCharz().clan == null) {
                           SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), 25, 50, 0, 33);
                           mFont.tahoma_7b_white.drawString(g, mResources.notInClan, (this.wScroll - 50) / 2 + 50, 20, 2);
                        } else if (!this.isViewMember) {
                           Clan clan;
                           if ((clan = Char.myCharz().clan) != null) {
                              SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), 25, 50, 0, 33);
                              mFont.tahoma_7b_white.drawString(g, clan.name, 60, 4, 0, mFont.tahoma_7b_dark);
                              mFont.tahoma_7_yellow.drawString(g, mResources.achievementPoint + ": " + clan.powerPoint, 60, 16, 0, mFont.tahoma_7_grey);
                              mFont.tahoma_7_yellow.drawString(g, mResources.clanCapsuleShort + ": " + clan.clanPoint, 60, 27, 0, mFont.tahoma_7_grey);
                              mFont.tahoma_7_yellow.drawString(g, mResources.level + ": " + clan.level, 60, 38, 0, mFont.tahoma_7_grey);
                              TextInfo.paint(g, clan.slogan, 60, 38, this.wScroll - 70, this.ITEM_HEIGHT, mFont.tahoma_7_yellow);
                           }
                        } else {
                           Clan clan1 = this.currClan != null ? this.currClan : Char.myCharz().clan;
                           SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), 25, 50, 0, 33);
                           mFont.tahoma_7b_white.drawString(g, clan1.name, 60, 4, 0, mFont.tahoma_7b_dark);
                           mFont.tahoma_7_yellow
                              .drawString(g, mResources.member + ": " + clan1.currMember + "/" + clan1.maxMember, 60, 16, 0, mFont.tahoma_7_grey);
                           mFont.tahoma_7_yellow.drawString(g, mResources.clan_leader + ": " + clan1.leaderName, 60, 27, 0, mFont.tahoma_7_grey);
                           TextInfo.paint(g, clan1.slogan, 60, 38, this.wScroll - 70, this.ITEM_HEIGHT, mFont.tahoma_7_yellow);
                        }
                     } else {
                        SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                        paintToolInfo(g);
                     }
                  }

                  if (this.currentTabIndex == 4) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                     paintToolInfo(g);
                  }
                  break;
               case 1:
                  if (this.currentTabIndex == this.currentTabName.length - 1 && GameCanvas.panel2 == null) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  } else if (Char.myCharz().npcFocus != null) {
                     int l2 = this.X + 25;
                     SmallImage.drawSmallImage(g, Char.myCharz().npcFocus.avatar, l2, 50, 0, 33);
                  }

                  if (this.currentTabIndex == this.currentTabName.length - 1 && GameCanvas.panel2 == null) {
                     this.paintMyInfo(g);
                  } else if (this.selected >= 0) {
                     Item item;
                     if (this.currentTabIndex >= 0
                        && this.currentTabIndex <= Char.myCharz().arrItemShop.length - 1
                        && this.selected >= 0
                        && this.selected <= Char.myCharz().arrItemShop[this.currentTabIndex].length - 1
                        && (item = Char.myCharz().arrItemShop[this.currentTabIndex][this.selected]) != null) {
                        if (this.equals(GameCanvas.panel) && this.currentTabIndex <= 3 && this.typeShop == 2) {
                           mFont.tahoma_7b_white
                              .drawString(
                                 g,
                                 mResources.page + " " + (this.currPageShop[this.currentTabIndex] + 1) + "/" + this.maxPageShop[this.currentTabIndex],
                                 this.X + 55,
                                 4,
                                 0
                              );
                        }

                        mFont.tahoma_7b_white.drawString(g, item.template.name, this.X + 55, 24, 0);
                        String s1 = mResources.pow_request + " " + Res.formatNumber2(item.template.strRequire);
                        if (item.template.strRequire > Char.myCharz().cPower) {
                           mFont.tahoma_7_yellow.drawString(g, s1, this.X + 55, 35, 0);
                        } else {
                           mFont.tahoma_7_green.drawString(g, s1, this.X + 55, 35, 0);
                        }
                     }
                  } else if (this.typeShop != 2) {
                     mFont.tahoma_7_white.drawString(g, mResources.hello, this.X + 60, 14, 0);
                     mFont.tahoma_7_white.drawString(g, strWantToBuy, this.X + 60, 26, 0);
                  } else {
                     mFont.tahoma_7_white.drawString(g, mResources.hello, this.X + 60, 5, 0);
                     mFont.tahoma_7_white.drawString(g, strWantToBuy, this.X + 60, 17, 0);
                     mFont.tahoma_7_white
                        .drawString(
                           g,
                           mResources.page + " " + (this.currPageShop[this.currentTabIndex] + 1) + "/" + this.maxPageShop[this.currentTabIndex],
                           this.X + 60,
                           29,
                           0
                        );
                  }
                  break;
               case 2:
                  if (this.currentTabIndex == 0) {
                     SmallImage.drawSmallImage(g, 526, this.X + 25, 50, 0, 33);
                     String s = mResources.used + ": " + this.hasUse + "/" + Char.myCharz().arrItemBox.length + " " + mResources.slot;
                     mFont.tahoma_7b_white.drawString(g, mResources.itemBox, 60, 4, 0);
                     mFont.tahoma_7_yellow.drawString(g, s, 60, 16, 0);
                  }

                  if (this.currentTabIndex == 1) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                     this.paintCharStats(g);
                  }
                  break;
               case 3:
                  SmallImage.drawSmallImage(g, 561, this.X + 25, 50, 0, 33);
                  mFont.tahoma_7b_white.drawString(g, mResources.zone + " " + TileMap.zoneID, 60, 4, 0, mFont.tahoma_7b_dark);
                  mFont.tahoma_7_yellow.drawString(g, TileMap.mapName, 60, 16, 0, mFont.tahoma_7_grey);
                  mFont.tahoma_7b_white.drawString(g, String.valueOf(TileMap.zoneID), 25, 27, 2);
                  break;
               case 4:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  paintMapInfo(g);
               case 5:
               case 6:
               case 27:
               case 28:
               case 29:
               case 30:
               case 31:
               case 32:
               case 33:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               case 45:
               case 46:
               case 47:
               case 48:
               case 49:
               case 50:
               default:
                  break;
               case 7:
               case 17:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 8:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 9:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 10:
                  if (this.charMenu != null) {
                     SmallImage.drawSmallImage(g, this.charMenu.avatarz(), this.X + 25, 50, 0, 33);
                     this.paintCharInfo(g, this.charMenu);
                  }
                  break;
               case 11:
               case 16:
               case 23:
               case 24:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 12:
                  if (this.currentTabIndex == 0) {
                     int k1 = 1410;

                     for (int i2 = 0; i2 < GameScr.vNpc.size(); i2++) {
                        Npc npc1 = (Npc)GameScr.vNpc.elementAt(i2);
                        if (npc1.template.npcTemplateId == this.idNPC) {
                           k1 = npc1.avatar;
                        }
                     }

                     SmallImage.drawSmallImage(g, k1, this.X + 25, 50, 0, 33);
                     if (this.combineTopInfo != null) {
                        for (int j2 = 0; j2 < this.combineTopInfo.length; j2++) {
                           mFont.tahoma_7_white.drawString(g, this.combineTopInfo[j2], this.X + 45 + (this.W - 50) / 2, 5 + j2 * 14, 2);
                        }
                     }
                  }

                  if (this.currentTabIndex == 1) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                     this.paintMyInfo(g);
                  }
                  break;
               case 13:
                  if (this.currentTabIndex == 0 || this.currentTabIndex == 1) {
                     if (this.equals(GameCanvas.panel)) {
                        SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                        mFont.tahoma_7_yellow.drawString(g, mResources.selectItem, 60, 4, 0, mFont.tahoma_7_grey);
                        mFont.tahoma_7_yellow.drawString(g, mResources.lockTrade, 60, 16, 0, mFont.tahoma_7_grey);
                        mFont.tahoma_7_yellow.drawString(g, mResources.waitOpponentLock, 60, 27, 0, mFont.tahoma_7_grey);
                        mFont.tahoma_7_yellow.drawString(g, mResources.pressDoneButton, 60, 38, 0, mFont.tahoma_7_grey);
                     }

                     if (this.equals(GameCanvas.panel2) && this.charMenu != null) {
                        SmallImage.drawSmallImage(g, this.charMenu.avatarz(), this.X + 25, 50, 0, 33);
                        this.paintCharInfo(g, this.charMenu);
                     }
                  }

                  if (this.currentTabIndex == 2 && this.charMenu != null) {
                     SmallImage.drawSmallImage(g, this.charMenu.avatarz(), this.X + 25, 50, 0, 33);
                     this.paintCharInfo(g, this.charMenu);
                  }
                  break;
               case 14:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  paintMapInfo(g);
                  break;
               case 15:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 18:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 19:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  paintToolInfo(g);
                  break;
               case 20:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  paintToolInfo(g);
                  break;
               case 21:
                  if (this.currentTabIndex == 0) {
                     SmallImage.drawSmallImage(g, Char.myPetz().avatarz(), this.X + 25, 50, 0, 33);
                     mFont.tahoma_7_yellow
                        .drawString(g, mResources.power + ": " + NinjaUtil.getMoneys(Char.myPetz().cPower), this.X + 60, 4, 0, mFont.tahoma_7_grey);
                     if (Char.myPetz().cPower > 0L) {
                        mFont.tahoma_7_yellow
                           .drawString(g, Char.myPetz().me ? Char.myPetz().getStrLevel() : Char.myPetz().currStrLevel, this.X + 60, 16, 0, mFont.tahoma_7_grey);
                     }

                     if (Char.myPetz().cDamFull > 0L) {
                        mFont.tahoma_7_yellow.drawString(g, mResources.damage + " :" + Char.myPetz().cDamFull, this.X + 60, 27, 0, mFont.tahoma_7_grey);
                     }

                     if (Char.myPetz().cMaxStamina > 0) {
                        mFont.tahoma_7_yellow.drawString(g, mResources.vitality, this.X + 60, 38, 0, mFont.tahoma_7_grey);
                        g.drawImage(GameScr.imgMPLost, this.X + 100, 41, 0);
                        g.setClip(100, this.X + 41, Char.myPetz().cStamina * mGraphics.getImageWidth(GameScr.arrItemBag) / Char.myPetz().cMaxStamina, 20);
                        g.drawImage(GameScr.arrItemBag, this.X + 100, 41, 0);
                     }

                     g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
                  }

                  if (this.currentTabIndex == 1) {
                     SmallImage.drawSmallImage(g, Char.myPetz().avatarz(), this.X + 25, 50, 0, 33);
                     mFont.tahoma_7b_white.drawString(g, "HP: " + Char.myPetz().cHP + "/" + Char.myPetz().cHPFull, this.X + 60, 4, 0, mFont.tahoma_7b_dark);
                     mFont.tahoma_7b_white.drawString(g, "MP: " + Char.myPetz().cMP + "/" + Char.myPetz().cMPFull, this.X + 60, 16, 0, mFont.tahoma_7b_dark);
                     mFont.tahoma_7_yellow
                        .drawString(
                           g,
                           mResources.critical + ": " + Char.myPetz().cCriticalFull + ", " + mResources.armor + ": " + Char.myPetz().cDefull,
                           this.X + 60,
                           27,
                           0,
                           mFont.tahoma_7_grey
                        );
                     mFont.tahoma_7_yellow
                        .drawString(g, mResources.status + ": " + this.strStatus[Char.myPetz().petStatus], this.X + 60, 38, 0, mFont.tahoma_7_grey);
                  }

                  if (this.currentTabIndex == 2) {
                     SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                     this.paintCharStats(g);
                  }
                  break;
               case 22:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  paintToolInfo(g);
                  break;
               case 25:
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 26:
                  SmallImage.drawSmallImage(g, 561, this.X + 25, 50, 0, 33);
                  SmallImage.drawSmallImage(g, Char.myCharz().avatarz(), this.X + 25, 50, 0, 33);
                  this.paintMyInfo(g);
                  break;
               case 51:
                  this.paintModInfo(g);
            }
         } catch (Exception exception) {
         }

         if (this.type != 13 || this.currentTabIndex != 2 && !this.equals(GameCanvas.panel2)) {
            g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
            g.setColor(11837316);
            g.fillRect(this.X + 1, this.H - 15, this.W - 2, 14);
            g.setColor(13524492);
            g.fillRect(this.X + 1, this.H - 15, this.W - 2, 1);
            g.drawImage(imgTienHoa, this.X + 11, this.H - 7, 3);
            g.drawImage(imgTicket, this.X + 75, this.H - 8, 3);
            int i3 = this.X + 24;
            int j3 = this.H - 13;
            mFont.tahoma_7_yellow.drawString(g, nro.mod.auto.HideObjects.money(Char.myCharz().xuStr), i3, j3, 0, mFont.tahoma_7_grey);
            i3 = this.X + 85;
            j3 = this.H - 13;
            mFont.tahoma_7_yellow.drawString(g, nro.mod.auto.HideObjects.money(Char.myCharz().luongStr), i3, j3, 0, mFont.tahoma_7_grey);
            g.drawImage(imgLuong, this.X + 130, this.H - 8, 3);
            i3 = this.X + 140;
            j3 = this.H - 13;
            mFont.tahoma_7_yellow.drawString(g, nro.mod.auto.HideObjects.money(Char.myCharz().luongKhoaStr), i3, j3, 0, mFont.tahoma_7_grey);
         }

         this.paintTab(g);
         switch (this.type) {
            case 0:
               if (this.currentTabIndex == 0) {
                  this.paintTask(g);
               }

               if (this.currentTabIndex == 1) {
                  this.paintInventory(g);
               }

               if (this.currentTabIndex == 2) {
                  this.paintSkill(g);
               }

               if (this.currentTabIndex == 3) {
                  if (this.mainTabName.length == 4) {
                     this.paintTools(g);
                  } else {
                     this.paintClans(g);
                  }
               }

               if (this.currentTabIndex == 4) {
                  this.paintTools(g);
               }
               break;
            case 1:
               this.paintShop(g);
               break;
            case 2:
               if (this.currentTabIndex == 0) {
                  this.paintBox(g);
               }

               if (this.currentTabIndex == 1) {
                  this.paintInventory(g);
               }
               break;
            case 3:
               this.paintZone(g);
               break;
            case 4:
               this.paintMap(g);
            case 5:
            case 6:
            case 22:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            default:
               break;
            case 7:
               this.paintInventory(g);
               break;
            case 8:
               this.paintLogChat(g);
               break;
            case 9:
               this.paintArchivement(g);
               break;
            case 10:
               this.paintPlayerMenu(g);
               break;
            case 11:
               this.paintFriend(g);
               break;
            case 12:
               if (this.currentTabIndex == 0) {
                  this.paintCombine(g);
               }

               if (this.currentTabIndex == 1) {
                  this.paintInventory(g);
               }
               break;
            case 13:
               if (this.currentTabIndex == 0) {
                  if (this.equals(GameCanvas.panel)) {
                     this.paintInventory(g);
                  } else {
                     this.paintGiaoDich(g, false);
                  }
               }

               if (this.currentTabIndex == 1) {
                  this.paintGiaoDich(g, true);
               }

               if (this.currentTabIndex == 2) {
                  this.paintGiaoDich(g, false);
               }
               break;
            case 14:
               this.paintMapTrans(g);
               break;
            case 15:
               this.paintTop(g);
               break;
            case 16:
               this.paintEnemy(g);
               break;
            case 17:
               this.paintShop(g);
               break;
            case 18:
               this.paintFlagChange(g);
               break;
            case 19:
               this.paintOption(g);
               break;
            case 20:
               this.paintAccount(g);
               break;
            case 21:
               if (this.currentTabIndex == 0) {
                  this.paintPetInventory(g);
               }

               if (this.currentTabIndex == 1) {
                  this.paintPetStatus(g);
               }

               if (this.currentTabIndex == 2) {
                  this.paintInventory(g);
               }
               break;
            case 23:
               this.paintGameInfo(g);
               break;
            case 24:
               this.paintGameSubInfo(g);
               break;
            case 25:
               this.paintSpecialSkill(g);
               break;
            case 26:
               this.paintNapTien(g);
               break;
            case 51:
               this.paintPlayerMenu(g);
         }

         GameScr.resetTranslate(g);
         if (this.cp != null && this.cp.says != null) {
            this.cp.paint(g);
            int l1 = this.cp.cx + 13;
            int k2 = this.cp.cy + 11;
            if (this.type == 15) {
               l1 += 5;
               k2 += 26;
            }

            if (this.type == 0 && this.currentTabIndex == 3) {
               if (this.isSearchClan) {
                  l1 -= 5;
               } else if (this.partID != null || this.charInfo != null) {
                  l1 = this.cp.cx + 21;
                  k2 = this.cp.cy + 40;
               }
            }

            if (this.partID != null) {
               Part part2 = GameScr.parts[this.partID[0]];
               Part part = GameScr.parts[this.partID[1]];
               Part part1 = GameScr.parts[this.partID[2]];
               SmallImage.drawSmallImage(
                  g,
                  part2.pi[Char.CharInfo[0][0][0]].id,
                  l1 + Char.CharInfo[0][0][1] + part2.pi[Char.CharInfo[0][0][0]].dx,
                  k2 - Char.CharInfo[0][0][2] + part2.pi[Char.CharInfo[0][0][0]].dy,
                  0,
                  0
               );
               SmallImage.drawSmallImage(
                  g,
                  part.pi[Char.CharInfo[0][1][0]].id,
                  l1 + Char.CharInfo[0][1][1] + part.pi[Char.CharInfo[0][1][0]].dx,
                  k2 - Char.CharInfo[0][1][2] + part.pi[Char.CharInfo[0][1][0]].dy,
                  0,
                  0
               );
               SmallImage.drawSmallImage(
                  g,
                  part1.pi[Char.CharInfo[0][2][0]].id,
                  l1 + Char.CharInfo[0][2][1] + part1.pi[Char.CharInfo[0][2][0]].dx,
                  k2 - Char.CharInfo[0][2][2] + part1.pi[Char.CharInfo[0][2][0]].dy,
                  0,
                  0
               );
            } else if (this.charInfo != null) {
               this.charInfo.paintCharBody(g, l1 + 5, k2 + 25, 1, 0, true);
            } else if (this.idIcon != -1) {
               SmallImage.drawSmallImage(g, this.idIcon, this.cp.cx + 8, this.cp.cy + 2, 0, 20);
            }

            if (this.currItem != null && this.currItem.template.type != 5) {
               if (this.currItem.compare > 0) {
                  g.drawImage(imgUp, l1 - 7, k2 + 13, 3);
                  mFont.tahoma_7b_green.drawString(g, String.valueOf(Res.abs(this.currItem.compare)), l1 + 1, k2 + 8, 0);
               } else if (this.currItem.compare < 0 && this.currItem.compare != -1) {
                  g.drawImage(imgDown, l1 - 7, k2 + 13, 3);
                  mFont.tahoma_7b_red.drawString(g, String.valueOf(Res.abs(this.currItem.compare)), l1 + 1, k2 + 8, 0);
               }
            }
         }

         if (this.cmx == this.cmtoX && !GameCanvas.menu.showMenu) {
            this.left.paint(g);
         }

         if (this.tabIcon != null && this.tabIcon.isShow) {
            this.tabIcon.paint(g);
         }
      }
   }

   /** The chest as one M x N grid, like the bag (paintItemGrid). */
   public void paintBox(mGraphics g) {
      Item[] box = Char.myCharz().arrItemBox;
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      this.paintItemGrid(g, new Item[0], box, "Rương " + used(box) + "/" + box.length, this.yScroll);
   }

   public void setType(int pos) {
      this.typeShop = -1;
      this.W = WIDTH_PANEL;
      this.H = GameCanvas.h;
      this.X = 0;
      this.Y = 0;
      this.ITEM_HEIGHT = 24;
      this.position = pos;
      if (pos == 0) {
         this.xScroll = 2;
         this.yScroll = this.type == 51 ? 75 : 80;
         this.wScroll = this.W - 4;
         this.hScroll = this.H - (this.yScroll + 16);
         this.cmx = this.wScroll;
         this.cmtoX = 0;
         this.X = 0;
      } else if (pos == 1) {
         this.wScroll = this.W - 4;
         this.xScroll = GameCanvas.w - this.wScroll;
         this.yScroll = 80;
         this.hScroll = this.H - 96;
         this.X = this.xScroll - 2;
         this.cmx = -(GameCanvas.w + this.W);
         this.cmtoX = GameCanvas.w - this.W;
      }

      this.TAB_W = this.W / 5 - 1;
      this.currentTabIndex = 0;
      this.currentTabName = this.tabName[this.type];
      if (this.currentTabName.length < 5) {
         this.TAB_W += 5;
      }

      this.startTabPos = this.xScroll + this.wScroll / 2 - this.currentTabName.length * this.TAB_W / 2;
      this.lastSelect = new int[this.currentTabName.length];
      this.cmyLast = new int[this.currentTabName.length];

      for (int i = 0; i < this.currentTabName.length; i++) {
         this.lastSelect[i] = GameCanvas.isTouch ? -1 : 0;
      }

      if (this.lastTabIndex[this.type] != -1) {
         this.currentTabIndex = this.lastTabIndex[this.type];
      }

      if (this.currentTabIndex < 0) {
         this.currentTabIndex = 0;
      }

      if (this.currentTabIndex > this.currentTabName.length - 1) {
         this.currentTabIndex = this.currentTabName.length - 1;
      }

      this.scroll = null;
   }

   public final void updateRequest(int recieve, int maxCap) {
      this.cp.says[this.cp.says.length - 1] = mResources.received + " " + recieve + "/" + maxCap;
   }

   public void paintOptItem(mGraphics g, int optionId, int x, int y, int h) {
      if (optionId == 34) {
         if (this.imgO0 != null) {
            g.drawImage(this.imgO0, x, y + h - this.imgO0.getHeight(), 0);
         } else {
            this.imgO0 = mSystem.load("/mainImage/o_0.png");
         }

         if (this.imgO1 != null) {
            g.drawImage(this.imgO1, x, y + h - this.imgO1.getHeight(), 0);
         } else {
            this.imgO1 = mSystem.load("/mainImage/o_1.png");
         }
      } else if (optionId == 35) {
         if (this.imgO0 != null) {
            g.drawImage(this.imgO0, x, y + h - this.imgO0.getHeight(), 0);
         } else {
            this.imgO0 = mSystem.load("/mainImage/o_0.png");
         }

         if (this.imgO2 != null) {
            g.drawImage(this.imgO2, x, y + h - this.imgO2.getHeight(), 0);
         } else {
            this.imgO2 = mSystem.load("/mainImage/o_2.png");
         }
      } else if (optionId == 36) {
         if (this.imgO0 != null) {
            g.drawImage(this.imgO0, x, y + h - this.imgO0.getHeight(), 0);
         } else {
            this.imgO0 = mSystem.load("/mainImage/o_0.png");
         }

         if (this.imgO3 != null) {
            g.drawImage(this.imgO3, x, y + h - this.imgO3.getHeight(), 0);
            return;
         }

         this.imgO3 = mSystem.load("/mainImage/o_3.png");
      }
   }

   public final void addChatMessage(InfoItem info) {
      this.logChat.insertElementAt(info, 0);
      if (this.logChat.size() > 20) {
         this.logChat.removeElementAt(this.logChat.size() - 1);
      }
   }

   public void setTypeMap() {
      GameScr.gI();
      if (!GameScr.isMapFize() && isPaintMap) {
         if (Hint.isOnTask(2, 0)) {
            Hint.isViewMap = true;
            GameScr.info1.addInfo(mResources.goToBlinkingQuestPos, 0);
         }

         if (Hint.isOnTask(3, 0)) {
            Hint.isViewPotential = true;
         }

         this.type = 4;
         this.currentTabName = this.tabName[this.type];
         this.startTabPos = this.xScroll + this.wScroll / 2 - this.currentTabName.length * this.TAB_W / 2;
         boolean flag = false;
         this.cmtoX = 0;
         this.cmx = 0;
         if (isPaintMap) {
            if (TileMap.lastPlanetId != TileMap.planetID) {
               Res.outz("LOAD TAM HINH");
               if (mGraphics.zoomLevel == 1) {
                  SmallImage.imgbig = null;
                  GameScr.isPaint = false;
                  System.gc();
               }

               imgMap = mSystem.loadImageRMS("/img/map" + TileMap.planetID + ".png");
               TileMap.lastPlanetId = TileMap.planetID;
            }

            this.cmxMap = getXMap() - this.wScroll / 2;
            this.cmxLim = getYMap() + this.yScroll - (this.yScroll + this.hScroll / 2);
            this.pa1 = this.cmxMap;
            this.pa2 = this.cmxLim;
            this.xc1 = 250 - this.wScroll;
            this.cmyMap = 220 - this.hScroll;
            if (this.xc1 < 0) {
               this.xc1 = 0;
            }

            if (this.cmyMap < 0) {
               this.cmyMap = 0;
            }

            for (int i = 0; i < mapId[TileMap.planetID].length; i++) {
               if (TileMap.mapID == mapId[TileMap.planetID][i]) {
                  this.xMove = mapX[TileMap.planetID][i] + this.xScroll;
                  this.yMove = mapY[TileMap.planetID][i] + this.yScroll + 5;
                  break;
               }
            }

            this.xMap = getXMap() + this.xScroll;
            this.yMap = getYMap() + this.yScroll;
            getXMapTask();
            getYMapTask();
         }
      }
   }

   public final void setTabFriend() {
      this.currentListLength = this.vFriend.size();
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      if (this.selected > this.currentListLength - 1) {
         this.selected = this.currentListLength - 1;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public final void setTypeFriend() {
      this.type = 11;
      this.setType(0);
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.setTabFriend();
   }

   public void setTabPetInventory() {
      this.ITEM_HEIGHT = 30;
      this.currentListLength = Char.myPetz().arrItemBody.length + Char.myPetz().arrPetSkill.length;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         boolean flag1 = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      this.selected = GameCanvas.isTouch ? -1 : 0;
   }

   public void doFireBox() {
      if (this.selected >= 0) {
         this.currItem = null;
         MyVector myvector = new MyVector("");
         if (this.currentTabIndex == 0 && !this.equals(GameCanvas.panel2)) {
            if (this.selected == 0) {
               this.setNewSelected(Char.myCharz().arrItemBox.length, false, true);
            } else {
               Item item;
               if ((item = Char.myCharz().arrItemBox[(byte)getInventorySelectBody(this.selected, this.newSelected)]) != null) {
                  if (this.isBoxClan) {
                     myvector.addElement(new Command(mResources.GETOUT, this, 1000, item));
                     myvector.addElement(new Command(mResources.USE, this, 2010, item));
                  } else if (item.isTypeBody()) {
                     myvector.addElement(new Command(mResources.GETOUT, this, 1000, item));
                  } else {
                     myvector.addElement(new Command(mResources.GETOUT, this, 1000, item));
                  }

                  this.currItem = item;
               }
            }
         }

         if (this.currentTabIndex == 1 || this.equals(GameCanvas.panel2)) {
            if (this.selected == 0) {
               this.setNewSelected(Char.myCharz().arrItemBody.length + Char.myCharz().arrItemBag.length, true, false);
            } else {
               Item[] aitem = Char.myCharz().arrItemBody;
               if (!isInventorySelectBody(this.selected, this.newSelected, aitem)) {
                  Item item1;
                  if ((item1 = Char.myCharz().arrItemBag[(byte)getInventorySelectBag(this.selected, this.newSelected, aitem)]) != null) {
                     myvector.addElement(new Command(mResources.putInBoxTwoLine, this, 1001, item1));
                     if (item1.isTypeBody()) {
                        myvector.addElement(new Command(mResources.USE, this, 2000, item1));
                     } else {
                        myvector.addElement(new Command(mResources.USE, this, 2001, item1));
                     }

                     this.currItem = item1;
                  }
               } else {
                  Item item2;
                  if ((item2 = Char.myCharz().arrItemBody[getInventorySelectBody(this.selected, this.newSelected)]) != null) {
                     myvector.addElement(new Command(mResources.putInBox, this, 1002, item2));
                     this.currItem = item2;
                  }
               }
            }
         }

         if (this.currItem != null) {
            Char.myCharz().setPartTemp(this.currItem.headTemp, this.currItem.bodyTemp, this.currItem.legTemp, this.currItem.bagTemp);
            if (this.isBoxClan) {
               myvector.addElement(new Command(mResources.MOVEOUT, this, 2011, this.currItem));
            }

            GameCanvas.menu.startAt(myvector, this.X, (this.invGrid ? this.invRowY(this.selected) + this.invItemHeight(this.selected)
               : (this.selected + 1) * this.ITEM_HEIGHT) - this.cmy + this.yScroll);
            this.addItemDetail(this.currItem);
         } else {
            this.cp = null;
         }

         this.cmyLim = (this.invGrid ? this.invContentHeight(this.invRows, this.currentListLength - 1) : this.currentListLength * this.ITEM_HEIGHT)
            - this.hScroll;
      }
   }

   public void paintCharStats(mGraphics g) {
      mFont.tahoma_7_yellow.drawString(g, mResources.hp + ": " + Char.myCharz().cHP + " / " + Char.myCharz().cHPFull, this.X + 60, 2, 0, mFont.tahoma_7_grey);
      mFont.tahoma_7_yellow.drawString(g, mResources.ki + ": " + Char.myCharz().cMP + " / " + Char.myCharz().cMPFull, this.X + 60, 14, 0, mFont.tahoma_7_grey);
      mFont.tahoma_7_yellow
         .drawString(
            g,
            mResources.damage + ": " + Char.myCharz().cDamFull + ", " + mResources.critical + ": " + Char.myCharz().cCriticalFull + "%",
            this.X + 60,
            26,
            0,
            mFont.tahoma_7_grey
         );
      mFont.tahoma_7_yellow
         .drawString(
            g,
            mResources.damageReduce + ": " + Char.myCharz().cDamReduce + "%, " + mResources.critDamage + ": " + Char.myCharz().cCritDamage + "%",
            this.X + 60,
            38,
            0,
            mFont.tahoma_7_grey
         );
   }

   public void paintArchivement(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      g.setColor(0);
      if (this.currentListLength == 0) {
         mFont.tahoma_7_green2
            .drawString(g, mResources.noQuest, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll / 2 - mFont.tahoma_7.getWidth() / 2, 2);
      } else if (Char.myCharz().arrArchive != null && Char.myCharz().arrArchive.length == this.currentListLength) {
         for (int i = 0; i < this.currentListLength; i++) {
            int j = this.xScroll;
            int k = this.yScroll + i * this.ITEM_HEIGHT;
            int l = this.wScroll;
            int i1 = this.ITEM_HEIGHT - 1;
            Archivement archivement = Char.myCharz().arrArchive[i];
            g.setColor(
               i == this.selected && (!archivement.isRecieve && !archivement.isFinish || archivement.isRecieve && archivement.isFinish) ? 16383818 : 15196114
            );
            g._fillRect(j, k, l, i1);
            if (archivement != null) {
               if (!archivement.isFinish) {
                  mFont.tahoma_7.drawString(g, archivement.info1, j + 5, k, 0);
                  mFont.tahoma_7_green.drawString(g, archivement.money + " " + mResources.hongNgoc, j + l - 5, k, 1);
                  mFont.tahoma_7_red.drawString(g, archivement.info2, j + 5, k + 11, 0);
               } else if (archivement.isFinish && !archivement.isRecieve) {
                  mFont.tahoma_7.drawString(g, archivement.info1, j + 5, k, 0);
                  mFont.tahoma_7_blue.drawString(g, mResources.completedReward + archivement.money + " " + mResources.hongNgoc, j + 5, k + 11, 0);
                  if (i == this.selected) {
                     mFont.tahoma_7b_green2.drawString(g, mResources.receive, j + l - 20, k + 6, 2);
                     mFont.tahoma_7b_dark.drawString(g, mResources.receive, j + l - 20, k + 6, 2);
                  } else {
                     g.drawImage(GameScr.imgLbtnFocus2, j + l - 20, k + i1 / 2, StaticObj.VCENTER_HCENTER);
                     mFont.tahoma_7b_dark.drawString(g, mResources.receive, j + l - 20, k + 6, 2);
                  }
               } else if (archivement.isFinish && archivement.isRecieve) {
                  mFont.tahoma_7_green.drawString(g, archivement.info1, j + 5, k, 0);
                  mFont.tahoma_7_green.drawString(g, archivement.info2, j + 5, k + 11, 0);
               }
            }
         }

         this.paintScrollArrow(g);
      }
   }

   public void addItemDetail(Item item) {
      this.cp = new ChatPopup();
      String s = "";
      if (item.template.gender != Char.myCharz().cgender) {
         if (item.template.gender == 0) {
            s = s + "\n|7|1|" + mResources.forEarth;
         } else if (item.template.gender == 1) {
            s = s + "\n|7|1|" + mResources.forNamek;
         } else if (item.template.gender == 2) {
            s = s + "\n|7|1|" + mResources.forSaiyan;
         }
      }

      String s1 = "";
      if (item.itemOption != null) {
         for (int i = 0; i < item.itemOption.length; i++) {
            if (item.itemOption[i].optionTemplate.id == 72) {
               s1 = " [+" + item.itemOption[i].param + "]";
            }
         }
      }

      boolean flag = false;
      if (item.itemOption != null) {
         for (int j = 0; j < item.itemOption.length; j++) {
            if (item.itemOption[j].optionTemplate.id == 41) {
               flag = true;
               if (item.itemOption[j].param == 1) {
                  s = s + "|0|1|" + item.template.name + s1;
               }

               if (item.itemOption[j].param == 2) {
                  s = s + "|2|1|" + item.template.name + s1;
               }

               if (item.itemOption[j].param == 3) {
                  s = s + "|8|1|" + item.template.name + s1;
               }

               if (item.itemOption[j].param == 4) {
                  s = s + "|7|1|" + item.template.name + s1;
               }
            }
         }
      }

      if (!flag) {
         s = s + "|0|1|" + item.template.name + s1;
      }

      if (item.itemOption != null) {
         for (int k = 0; k < item.itemOption.length; k++) {
            if (item.itemOption[k].optionTemplate.name.startsWith("$")) {
               String s2 = NinjaUtil.replace(item.itemOption[k].optionTemplate.name, "$", "");
               if (item.itemOption[k].param == 1) {
                  s = s + "\n|1|1|" + s2;
               }

               if (item.itemOption[k].param == 0) {
                  s = s + "\n|0|1|" + s2;
               }
            } else {
               String s4;
               if (!(s4 = item.itemOption[k].getOptionString()).equals("")) {
                  if (item.itemOption[k].optionTemplate.id == 72) {
                     continue;
                  }

                  if (item.itemOption[k].optionTemplate.id == 102) {
                     this.cp.starSlot = (byte)item.itemOption[k].param;
                  } else if (item.itemOption[k].optionTemplate.id == 107) {
                     this.cp.maxStarSlot = (byte)item.itemOption[k].param;
                  } else if (item.itemOption[k].optionTemplate.type > 0) {
                     s = s + "\n|" + item.itemOption[k].optionTemplate.type + "|1|" + s4;
                  } else {
                     s = s + "\n|1|1|" + s4;
                  }
               }
            }

            if (item.itemOption[k].optionTemplate.id == 228 && item.itemOption[k].param > 7) {
               for (int l = 0; l < item.itemOption[k].param - 7; l++) {
                  this.cp.starCuongHoa[l + 7] = true;
               }
            }
         }
      }

      String s3;
      if (this.currItem.template.strRequire > 1) {
         String s5 = mResources.pow_request + ": " + this.currItem.template.strRequire;
         if (this.currItem.template.strRequire > Char.myCharz().cPower) {
            s3 = s + "\n|3|1|" + s5 + "\n|3|1|" + mResources.your_pow + ": " + Char.myCharz().cPower;
         } else {
            s3 = s + "\n|6|1|" + s5;
         }
      } else {
         s3 = s + "\n|6|1|";
      }

      this.currItem.compare = this.getCompare(this.currItem);
      String s6 = s3 + "\n--\n|6|" + item.template.description;
      if (!item.reason.equals("")) {
         if (!item.template.description.equals("")) {
            s6 = s6 + "\n--";
         }

         s6 = s6 + "\n|2|" + item.reason;
      }

      if (this.cp.maxStarSlot > 0) {
         s6 = s6 + "\n\n";
      }

      this.popUpDetailInit(this.cp, s6);
      this.idIcon = item.template.iconID;
      this.partID = null;
      this.charInfo = null;
   }

   public final void setCombineEff(int combineType) {
      this.typeCombine = combineType;
      this.rS = 90;
      if (this.typeCombine == 0) {
         this.iDotS = 5;
         byte b0 = 90;
         this.angleO = 90;
         this.angleS = 90;
         this.speed = 2;

         for (int i = 0; i < this.vItemCombine.size(); i++) {
            Item item;
            if ((item = (Item)this.vItemCombine.elementAt(i)) != null) {
               if (item.template.type == 14) {
                  this.iconID2 = item.template.iconID;
               } else {
                  this.iconID1 = item.template.iconID;
               }
            }
         }
      } else if (this.typeCombine == 1) {
         this.iDotS = 2;
         boolean flag = false;
         this.angleO = 0;
         this.angleS = 0;
         this.speed = 1;

         for (int j = 0; j < this.vItemCombine.size(); j++) {
            Item item1;
            if ((item1 = (Item)this.vItemCombine.elementAt(j)) != null) {
               if (j == 0) {
                  this.iconID1 = item1.template.iconID;
               } else {
                  this.iconID2 = item1.template.iconID;
               }
            }
         }
      } else if (this.typeCombine == 2) {
         this.iDotS = 7;
         byte b1 = 25;
         this.angleO = 25;
         this.angleS = 25;
         this.speed = 1;

         for (int k = 0; k < this.vItemCombine.size(); k++) {
            Item item2;
            if ((item2 = (Item)this.vItemCombine.elementAt(k)) != null) {
               this.iconID1 = item2.template.iconID;
            }
         }
      } else if (this.typeCombine == 3) {
         this.xS = GameCanvas.hw;
         this.yS = GameCanvas.hh;
         this.iDotS = 1;
         boolean flag1 = true;
         this.angleO = 1;
         this.angleS = 1;
         this.speed = 4;

         for (int l = 0; l < this.vItemCombine.size(); l++) {
            Item item3;
            if ((item3 = (Item)this.vItemCombine.elementAt(l)) != null) {
               this.iconID1 = item3.template.iconID;
            }
         }
      } else if (this.typeCombine == 4) {
         this.iDotS = this.vItemCombine.size();
         this.iconIDCombine = new short[this.iDotS];
         byte b2 = 25;
         this.angleO = 25;
         this.angleS = 25;
         this.speed = 1;

         for (int i1 = 0; i1 < this.vItemCombine.size(); i1++) {
            Item item4;
            if ((item4 = (Item)this.vItemCombine.elementAt(i1)) != null) {
               this.iconIDCombine[i1] = item4.template.iconID;
            }
         }
      }

      this.time = 1;
      this.isSpeedCombine = true;
      this.isDoneCombine = false;
      this.isCompleteEffCombine = false;
      this.iAngleS = 360 / this.iDotS;
      this.xArgS = new int[this.iDotS];
      this.yArgS = new int[this.iDotS];
      this.xDotS = new int[this.iDotS];
      this.yDotS = new int[this.iDotS];
      this.setDotStar();
      this.isPaintCombine = true;
      this.countUpdate = 10;
      this.countR = 30;
      this.countWait = 10;
      this.addTextCombineNPC(this.idNPC, mResources.magicSpell);
   }

   public void paintEnemy(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      g.setColor(0);
      if (this.currentListLength == 0) {
         mFont.tahoma_7_green2
            .drawString(g, mResources.noEnemy, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll / 2 - mFont.tahoma_7.getWidth() / 2, 2);
      } else {
         for (int i = 0; i < this.currentListLength; i++) {
            int j = this.xScroll;
            int k = this.yScroll + i * this.ITEM_HEIGHT;
            int l = this.ITEM_HEIGHT - 1;
            int i1 = this.xScroll + 24;
            int j1 = this.yScroll + i * this.ITEM_HEIGHT;
            int k1 = this.wScroll - 24;
            int l1 = this.ITEM_HEIGHT - 1;
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g._fillRect(i1, j1, k1, l1);
            g.setColor(i == this.selected ? 9541120 : 9993045);
            g._fillRect(j, k, 24, l);
            InfoItem infoitem;
            if ((infoitem = (InfoItem)this.vEnemy.elementAt(i)).charInfo.headICON != -1) {
               SmallImage.drawSmallImage(g, infoitem.charInfo.headICON, j, k, 0, 0);
            } else {
               Part part = GameScr.parts[infoitem.charInfo.head];
               SmallImage.drawSmallImage(
                  g, part.pi[Char.CharInfo[0][0][0]].id, j + part.pi[Char.CharInfo[0][0][0]].dx, k + 3 + part.pi[Char.CharInfo[0][0][0]].dy, 0, 0
               );
            }

            g.setClip(this.xScroll, this.yScroll + this.cmy, this.wScroll, this.hScroll);
            if (infoitem.isOnline) {
               mFont.tahoma_7b_green.drawString(g, infoitem.charInfo.cName, i1 + 5, j1, 0);
               mFont.tahoma_7_blue.drawString(g, infoitem.s, i1 + 5, j1 + 11, 0);
            } else {
               mFont.tahoma_7_grey.drawString(g, infoitem.charInfo.cName, i1 + 5, j1, 0);
               mFont.tahoma_7_grey.drawString(g, infoitem.s, i1 + 5, j1 + 11, 0);
            }
         }

         this.paintScrollArrow(g);
      }
   }

   static {
      mSystem.load("/mainImage/myTexture2dbtX.png");
      mSystem.load("/mainImage/star9.png");
      int[] aint = new int[]{2327248, 8982199, 16713222};
      aint = new int[]{4583423, 16719103, 16714764};
   }

   public int checkCurrentListLength(int arrLength) {
      int i = 20;
      int j = arrLength / 20 + (arrLength % 20 > 0 ? 1 : 0);
      this.size_tab = (byte)j;
      if (this.newSelected > j - 1) {
         this.newSelected = j - 1;
      }

      if (arrLength % 20 > 0 && this.newSelected == j - 1) {
         i = arrLength % 20;
      }

      return i + 1;
   }

   public final void setTypeGiaoDich(Char cGD) {
      this.type = 13;
      this.tabName[this.type] = boxGD;
      this.isAccept = false;
      this.isLock = false;
      this.isFriendLock = false;
      this.vMyGD.removeAllElements();
      this.vFriendGD.removeAllElements();
      this.moneyGD = 0;
      this.friendMoneyGD = 0;
      if (GameCanvas.w > 2 * WIDTH_PANEL) {
         (GameCanvas.panel2 = new Panel()).type = 13;
         GameCanvas.panel2.tabName[this.type] = new String[][]{mResources.itemReceiveTwoLine};
         GameCanvas.panel2.setType(1);
         GameCanvas.panel2.setTabGiaoDich(false);
         GameCanvas.panel.tabName[this.type] = new String[][]{mResources.inventoryTwoLine, mResources.itemGiveTwoLine};
         GameCanvas.panel2.show();
         GameCanvas.panel2.charMenu = cGD;
      }

      if (this.equals(GameCanvas.panel)) {
         this.setType(0);
      }

      if (this.currentTabIndex == 0) {
         this.setTabInventory(true);
      }

      if (this.currentTabIndex == 1) {
         this.setTabGiaoDich(true);
      }

      if (this.currentTabIndex == 2) {
         this.setTabGiaoDich(false);
      }

      this.charMenu = cGD;
   }

   public void setNewSelected(int itemCount, boolean resetSelect, boolean isBox) {
      itemCount = itemCount / 20 + (itemCount % 20 > 0 ? 1 : 0);
      int i = this.xScroll;
      this.newSelected = (GameCanvas.px - i) / this.TAB_W_NEW;
      if (this.newSelected > itemCount - 1) {
         this.newSelected = itemCount - 1;
      }

      if (GameCanvas.px < i) {
         this.newSelected = 0;
      }

      if (!isBox) {
         this.setTabInventory(resetSelect);
      } else {
         this.setTabBox();
      }
   }

   public static byte getColorItemUpgrade(int lv) {
      if (lv < 0) {
         return 0;
      }

      switch (lv) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
            return 0;
         case 9:
            return 4;
         case 10:
            return 1;
         case 11:
            return 5;
         case 12:
            return 3;
         case 13:
            return 2;
         default:
            return 6;
      }
   }

   public void setTabZone() {
      this.ITEM_HEIGHT = 24;
      this.currentListLength = GameScr.gI().zones.length;
      this.zoneGrid = nro.hook.ui.UiZoneGrid.on(GameScr.gI().rankName1);
      this.cmyLim = (this.zoneGrid ? nro.hook.ui.UiZoneGrid.height(this.currentListLength, this.wScroll) : this.currentListLength * this.ITEM_HEIGHT)
         - this.hScroll;
      boolean flag = false;
      this.cmtoY = 0;
      this.cmy = 0;
      this.selected = GameCanvas.isTouch ? -1 : 0;
   }

   public void doFireGiaoDich() {
      if (this.currentTabIndex == 0 && this.equals(GameCanvas.panel)) {
         this.doFireInventory();
      } else {
         if (this.currentTabIndex == 0 && this.equals(GameCanvas.panel2) || this.currentTabIndex == 2) {
            if (this.equals(GameCanvas.panel2)) {
               this.currItem = (Item)GameCanvas.panel2.vFriendGD.elementAt(this.selected);
            } else {
               this.currItem = (Item)GameCanvas.panel.vFriendGD.elementAt(this.selected);
            }

            Res.outz("toi day select= " + this.selected);
            MyVector myvector;
            (myvector = new MyVector("")).addElement(new Command(mResources.CLOSE, this, 8000, this.currItem));
            if (this.currItem != null) {
               GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
               this.addItemDetail(this.currItem);
            } else {
               this.cp = null;
            }
         }

         if (this.currentTabIndex == 1) {
            if (this.selected == this.currentListLength - 3) {
               if (this.isLock) {
                  return;
               }

               if (this.chatTField == null) {
                  this.chatTField = new ChatTextField();
                  this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                  this.chatTField.initChatTextField();
                  this.chatTField.parentScreen = GameCanvas.panel;
               }

               this.chatTField.strChat = mResources.inputTradeMoney;
               this.chatTField.tfChat.name = mResources.inputMoney;
               this.chatTField.to = "";
               this.chatTField.isShow = true;
               this.chatTField.tfChat.setIputType(1);
               this.chatTField.tfChat.setMaxTextLenght(10);
               if (GameCanvas.isTouch) {
                  this.chatTField.tfChat.doChangeToTextBox();
               }
            } else if (this.selected == this.currentListLength - 2) {
               if (!this.isAccept) {
                  this.isLock = !this.isLock;
                  if (this.isLock) {
                     Service.gI().giaodich((byte)5, -1, (byte)-1, -1);
                  } else {
                     this.hide();
                     InfoDlg.showWait();
                     Service.gI().giaodich((byte)3, -1, (byte)-1, -1);
                  }
               } else {
                  this.isAccept = false;
               }
            } else if (this.selected == this.currentListLength - 1) {
               if (this.isLock && !this.isAccept && this.isFriendLock) {
                  GameCanvas.startYesNoDlg(
                     mResources.confirmTradeItems, new Command(mResources.YES, this, 7002, null), new Command(mResources.NO, this, 4005, null)
                  );
               }
            } else {
               if (this.isLock) {
                  return;
               }

               this.currItem = (Item)GameCanvas.panel.vMyGD.elementAt(this.selected);
               MyVector myvector1;
               (myvector1 = new MyVector("")).addElement(new Command(mResources.CLOSE, this, 8000, this.currItem));
               if (this.currItem != null) {
                  GameCanvas.menu.startAt(myvector1, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
                  this.addItemDetail(this.currItem);
               } else {
                  this.cp = null;
               }
            }
         }

         if (GameCanvas.isTouch) {
            this.selected = -1;
         }
      }
   }

   public void doFireTop() {
      if (this.selected >= -1) {
         if (this.isThachDau) {
            Service.gI().sendTop(this.topName, (byte)this.selected);
         } else {
            MyVector myvector;
            (myvector = new MyVector("")).addElement(new Command(mResources.playerMenuOptions[0], this, 9999, this.vTop.elementAt(this.selected)));
            GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
            TopInfo topinfo = (TopInfo)this.vTop.elementAt(this.selected);
            this.popUpDetailInit(
               this.cp = new ChatPopup(), "|0|1|" + topinfo.name + "\n|1|Top " + topinfo.rank + "\n|1|" + topinfo.info + "\n|2|" + topinfo.info2
            );
            this.partID = new int[]{topinfo.headID, topinfo.body, topinfo.leg};
            this.currItem = null;
            this.charInfo = null;
         }
      }
   }

   public void paintTab(mGraphics g) {
      if (this.type == 23 || this.type == 24) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.gameInfo, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 20) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.account, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 22) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.autoFunction, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 19) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.option, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 18) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.changeFlag, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 13 && this.equals(GameCanvas.panel2)) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.item_receive2, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 12 && GameCanvas.panel2 != null) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.UPGRADE, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 11) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.friends, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 16) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.enemies, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 15) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, this.topName, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 2 && GameCanvas.panel2 != null) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.itemBox, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 9) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.achievementQuest, this.xScroll + this.wScroll / 2, 59, 2);
      } else if (this.type == 3) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.selectZone, this.startTabPos + this.TAB_W / 2, 59, 2);
      } else if (this.type == 26) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.napNgoc, this.startTabPos + this.TAB_W / 2, 59, 2);
      } else if (this.type == 14) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
         mFont.tahoma_7b_dark.drawString(g, mResources.selectDestination, this.startTabPos + this.TAB_W / 2, 59, 2);
      } else if (this.type == 4) {
         mFont.tahoma_7b_dark.drawString(g, mResources.map, this.startTabPos + this.TAB_W / 2, 59, 2);
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
      } else if (this.type == 7) {
         mFont.tahoma_7b_dark.drawString(g, mResources.equipment, this.startTabPos + this.TAB_W / 2, 59, 2);
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
      } else if (this.type == 17) {
         mFont.tahoma_7b_dark.drawString(g, mResources.consign, this.startTabPos + this.TAB_W / 2, 59, 2);
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
      } else if (this.type == 8) {
         mFont.tahoma_7b_dark.drawString(g, mResources.message, this.startTabPos + this.TAB_W / 2, 59, 2);
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
      } else if (this.type == 10) {
         mFont.tahoma_7b_dark.drawString(g, mResources.whatDoYouWant, this.startTabPos + this.TAB_W / 2, 59, 2);
         g.setColor(13524492);
         g.fillRect(this.X + 1, 78, this.W - 2, 1);
      } else if (this.type == 51) {
         g.setColor(13524492);
         g.fillRect(this.X + 1, 50, this.W - 2, 1);
      } else {
         if (this.currentTabIndex == 3 && this.mainTabName.length != 4) {
            g.translate(-this.cmx, 0);
         }

         for (int i = 0; i < this.currentTabName.length; i++) {
            g.setColor(i == this.currentTabIndex ? 6805896 : 16773296);
            PopUp.paintPopUp(g, this.startTabPos + i * this.TAB_W, 52, this.TAB_W - 1, 25, i == this.currentTabIndex ? 1 : 0, true);
            if (i == this.keyTouchTab) {
               g.drawImage(ItemMap.imageFlare, this.startTabPos + i * this.TAB_W + this.TAB_W / 2, 62, 3);
            }

            mFont mfont = i == this.currentTabIndex ? mFont.tahoma_7_green2 : mFont.tahoma_7_grey;
            if (!this.currentTabName[i][1].equals("")) {
               mfont.drawString(g, this.currentTabName[i][0], this.startTabPos + i * this.TAB_W + this.TAB_W / 2, 53, 2);
               mfont.drawString(g, this.currentTabName[i][1], this.startTabPos + i * this.TAB_W + this.TAB_W / 2, 64, 2);
            } else {
               mfont.drawString(g, this.currentTabName[i][0], this.startTabPos + i * this.TAB_W + this.TAB_W / 2, 59, 2);
            }

            if (this.type == 0 && this.currentTabName.length == 5 && GameScr.isNewClanMessage && GameCanvas.gameTick % 4 == 0) {
               g.drawImage(ItemMap.imageFlare, this.startTabPos + 3 * this.TAB_W + this.TAB_W / 2, 77, 33);
            }
         }

         g.setColor(13524492);
         g.fillRect(1, 78, this.W - 2, 1);
      }
   }

   public void paintPetStatus(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < this.strStatus.length; i++) {
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 1;
         int i1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g.fillRect(j, k, l, i1);
            mFont.tahoma_7b_dark.drawString(g, this.strStatus[i], this.xScroll + this.wScroll / 2, k + 6, 2);
         }
      }

      this.paintScrollArrow(g);
   }

   public void doFireOption() {
      if (this.selected >= 0) {
         switch (this.selected) {
            case 0:
               SoundMn.gI().AuraToolOption();
               return;
            case 1:
               SoundMn.gI().AuraToolOption2();
               return;
            case 2:
               return;
            case 3:
               SoundMn.gI().CaseSizeScr();
               return;
            case 4:
               SoundMn.gI().CaseAnalog();
         }
      }
   }

   public void cleanCombine() {
      for (int i = 0; i < this.vItemCombine.size(); i++) {
         ((Item)this.vItemCombine.elementAt(i)).isSelect = false;
      }

      this.vItemCombine.removeAllElements();
   }

   public void addTextCombineNPC(int npcTemplateId, String text) {
      if (this.typeCombine < 3) {
         for (int i = 0; i < GameScr.vNpc.size(); i++) {
            Npc npc;
            if ((npc = (Npc)GameScr.vNpc.elementAt(i)).template.npcTemplateId == npcTemplateId) {
               npc.addInfo(text);
            }
         }
      }
   }

   public final void setTypeZone() {
      this.type = 3;
      this.setType(0);
      this.setTabZone();
      boolean flag = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public void setTabPetStatus() {
      this.currentListLength = this.strStatus.length;
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }
   }

   public void doFireAccount() {
      if (this.selected >= 0) {
         switch (this.selected) {
            case 0:
               GameCanvas.endDlg();
               if (this.chatTField == null) {
                  this.chatTField = new ChatTextField();
                  this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                  this.chatTField.initChatTextField();
                  this.chatTField.parentScreen = GameCanvas.panel;
               }

               this.chatTField.tfChat.setText("");
               this.chatTField.strChat = mResources.inputProtectCode;
               this.chatTField.tfChat.name = mResources.inputProtectCode;
               this.chatTField.to = "";
               this.chatTField.isShow = true;
               this.chatTField.tfChat.isFocus = true;
               this.chatTField.tfChat.setIputType(1);
               if (GameCanvas.isTouch) {
                  this.chatTField.tfChat.doChangeToTextBox();
                  return;
               }
               break;
            case 1:
               Service.gI().friend((byte)0, -1);
               InfoDlg.showWait();
               return;
            case 2:
               Service.gI().enemy((byte)0, -1);
               InfoDlg.showWait();
               return;
            case 3:
               this.setTypeMessage();
               if (this.chatTField == null) {
                  this.chatTField = new ChatTextField();
                  this.chatTField.tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
                  this.chatTField.initChatTextField();
                  this.chatTField.parentScreen = GameCanvas.panel;
                  return;
               }
               break;
            case 4:
               if (mResources.language == 2) {
                  String s = "http://dragonball.indonaga.com/coda/?username=" + GameCanvas.loginScr.tfUser.getText();
                  this.hideNow();

                  try {
                     TaiptMidlet.instance.platformRequest(s);
                     return;
                  } catch (Exception exception) {
                     exception.toString();
                     return;
                  }
               }

               this.hideNow();
               if (Char.myCharz().taskMaint.taskId <= 10) {
                  GameCanvas.startOKDlg(mResources.finishQuestToTopup);
                  return;
               }

               MoneyCharge.gI().switchToMe();
               return;
            case 5:
               this.setTypeAuto();
         }
      }
   }

   public void setTypeOption() {
      this.type = 19;
      this.setType(0);
      SoundMn.gI();
      SoundMn.getStrOption();
      this.currentListLength = strCauhinh.length;
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public final void setTypePlayerMenu(Char c) {
      this.type = 10;
      this.setType(0);
      this.setTabPlayerMenu();
      this.charMenu = c;
   }

   public static int getYMapTask() {
      if (Char.myCharz().taskMaint == null) {
         return -1;
      }

      for (int i = 0; i < mapId[TileMap.planetID].length; i++) {
         if (GameScr.mapTasks[Char.myCharz().taskMaint.index] == mapId[TileMap.planetID][i]) {
            return mapY[TileMap.planetID][i];
         }
      }

      return -1;
   }

   public void updateCombineEff() {
      this.countUpdate--;
      if (this.countUpdate < 0) {
         this.countUpdate = 0;
      }

      this.countR--;
      if (this.countR < 0) {
         this.countR = 0;
      }

      if (this.countUpdate == 0) {
         if (!this.isCompleteEffCombine) {
            if (this.speed > 0) {
               if (this.combineSuccess != -1) {
                  if (this.typeCombine == 3) {
                     if (GameCanvas.gameTick % 10 == 0) {
                        EffecMn.addEff(new Effect(21, this.xS - 10, this.yS + 25, 4, 1, 1));
                        this.speed--;
                     }
                  } else {
                     if (GameCanvas.gameTick % 2 == 0) {
                        if (this.isSpeedCombine) {
                           if (this.time < 40) {
                              this.time += 2;
                           }
                        } else if (this.time > 10) {
                           this.time -= 2;
                        }
                     }

                     if (this.countR == 0) {
                        if (this.isSpeedCombine) {
                           if (this.rS > 0) {
                              this.rS -= 5;
                           } else if (GameCanvas.gameTick % 10 == 0) {
                              this.isSpeedCombine = false;
                              this.speed--;
                              this.countR = 5;
                              this.countWait = 10;
                           }
                        } else if (this.rS < 90) {
                           this.rS += 5;
                        } else if (GameCanvas.gameTick % 10 == 0) {
                           this.isSpeedCombine = true;
                           this.countR = 10;
                        }
                     }

                     this.angleS = this.angleO;
                     this.angleS = this.angleS - this.time;
                     if (this.angleS >= 360) {
                        this.angleS -= 360;
                     }

                     if (this.angleS < 0) {
                        this.angleS += 360;
                     }

                     this.angleO = this.angleS;
                     this.setDotStar();
                  }
               }
            } else if (GameCanvas.gameTick % 20 == 0) {
               this.isCompleteEffCombine = true;
            }

            if (GameCanvas.gameTick % 20 == 0) {
               if (this.typeCombine != 3) {
                  ServerEffect2.addServerEffect(132, this.xS, this.yS, 2);
               }

               ServerEffect2.addServerEffect(114, this.xS, this.yS + 20, 2);
            }
         } else if (this.isCompleteEffCombine) {
            if (this.combineSuccess == 1) {
               if (this.countWait == 10) {
                  EffecMn.addEff(new Effect(22, this.xS - 3, this.yS + 25, 4, 1, 1));
               }

               this.countWait--;
               if (this.countWait < 0) {
                  this.countWait = 0;
               }

               if (this.rS < 300) {
                  this.rS = Res.abs(this.rS + 10);
                  if (this.rS == 20) {
                     this.addTextCombineNPC(this.idNPC, mResources.betterLuckNextTime);
                  }
               } else if (GameCanvas.gameTick % 20 == 0) {
                  if (GameCanvas.w > 2 * WIDTH_PANEL) {
                     (GameCanvas.panel2 = new Panel()).tabName[7] = new String[][]{{""}};
                     GameCanvas.panel2.setTypeBodyOnly();
                     GameCanvas.panel2.show();
                  }

                  this.combineSuccess = -1;
                  this.isDoneCombine = true;
                  if (this.typeCombine == 4) {
                     GameCanvas.panel.hideNow();
                  }
               }

               this.setDotStar();
               return;
            }

            if (this.combineSuccess == 0) {
               if (this.countWait == 10) {
                  if (this.typeCombine == 2) {
                     EffecMn.addEff(new Effect(20, this.xS - 3, this.yS + 15, 4, 2, 1));
                  } else {
                     EffecMn.addEff(new Effect(21, this.xS - 10, this.yS + 25, 4, 1, 1));
                  }

                  this.addTextCombineNPC(this.idNPC, mResources.congratulations);
                  this.isPaintCombine = false;
               }

               if (!this.isPaintCombine) {
                  this.countWait--;
                  if (this.countWait < -50) {
                     this.countWait = -50;
                     if (this.typeCombine < 3 && GameCanvas.w > 2 * WIDTH_PANEL) {
                        (GameCanvas.panel2 = new Panel()).tabName[7] = new String[][]{{""}};
                        GameCanvas.panel2.setTypeBodyOnly();
                        GameCanvas.panel2.show();
                     }

                     this.combineSuccess = -1;
                     this.isDoneCombine = true;
                     if (this.typeCombine == 4) {
                        GameCanvas.panel.hideNow();
                     }
                  }
               }
            }
         }
      }
   }

   public void addClanDetail(Clan cl) {
      try {
         String s = "|0|" + cl.name;
         String[] astring = mFont.tahoma_7_green.splitFontArray(cl.slogan, this.wScroll - 60);

         for (int i = 0; i < astring.length; i++) {
            s = s + "\n|2|" + astring[i];
         }

         this.popUpDetailInit(
            this.cp = new ChatPopup(),
            s
               + "\n--\n|7|"
               + mResources.clan_leader
               + ": "
               + cl.leaderName
               + "\n|1|"
               + mResources.power_point
               + ": "
               + cl.powerPoint
               + "\n|4|"
               + mResources.member
               + ": "
               + cl.currMember
               + "/"
               + cl.maxMember
               + "\n|4|"
               + mResources.level
               + ": "
               + cl.level
               + "\n|4|"
               + mResources.clan_birthday
               + ": "
               + NinjaUtil.getDate(cl.date)
         );
         this.idIcon = ClanImage.getClanImage((short)cl.imgID).idImage[0];
         this.currItem = null;
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void paintModInfo(mGraphics g) {
      if (GameCanvas.isTouch) {
         this.left.x = this.W + 5;
         this.left.y = 7;
      }

      int i = Char.myCharz().avatarz();
      if (i != -1) {
         SmallImage.drawSmallImage(g, i, 25, 48, 0, 33);
      }

      mFont.tahoma_7b_white.drawString(g, "Dragonboy252 v3.5", 60, 4, 0, mFont.tahoma_7_grey);
      mFont.tahoma_7_yellow.drawString(g, "Tác giả: TaiPT.DEV", 60, 16, 0, mFont.tahoma_7_grey);
      mFont.tahoma_7_yellow.drawString(g, "Phiên bản: 2.5.2", 60, 27, 0, mFont.tahoma_7_grey);
      g.setColor(10066278);
      g.fillRect(1, 51, this.W - 2, 24);
      g.setColor(0);
      g.fillRect(1, 51, this.W - 2, 1);
      g.fillRect(1, 74, this.W - 2, 1);
   }

   public void paintFriend(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      g.setColor(0);
      if (this.currentListLength == 0) {
         mFont.tahoma_7_green2
            .drawString(g, mResources.noFriend, this.xScroll + this.wScroll / 2, this.yScroll + this.hScroll / 2 - mFont.tahoma_7.getWidth() / 2, 2);
      } else {
         for (int i = 0; i < this.currentListLength; i++) {
            int j = this.xScroll;
            int k = this.yScroll + i * this.ITEM_HEIGHT;
            int l = this.ITEM_HEIGHT - 1;
            int i1 = this.xScroll + 24;
            int j1 = this.yScroll + i * this.ITEM_HEIGHT;
            int k1 = this.wScroll - 24;
            int l1 = this.ITEM_HEIGHT - 1;
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g._fillRect(i1, j1, k1, l1);
            g.setColor(i == this.selected ? 9541120 : 9993045);
            g._fillRect(j, k, 24, l);
            InfoItem infoitem = (InfoItem)this.vFriend.elementAt(i);
            if (infoitem.charInfo.headICON != -1) {
               SmallImage.drawSmallImage(g, infoitem.charInfo.headICON, j, k, 0, 0);
            } else {
               Part part = GameScr.parts[infoitem.charInfo.head];
               SmallImage.drawSmallImage(
                  g, part.pi[Char.CharInfo[0][0][0]].id, j + part.pi[Char.CharInfo[0][0][0]].dx, k + 3 + part.pi[Char.CharInfo[0][0][0]].dy, 0, 0
               );
            }

            g.setClip(this.xScroll, this.yScroll + this.cmy, this.wScroll, this.hScroll);
            if (infoitem.isOnline) {
               mFont.tahoma_7b_green.drawString(g, infoitem.charInfo.cName, i1 + 5, j1, 0);
               mFont.tahoma_7_blue.drawString(g, infoitem.s, i1 + 5, j1 + 11, 0);
            } else {
               mFont.tahoma_7_grey.drawString(g, infoitem.charInfo.cName, i1 + 5, j1, 0);
               mFont.tahoma_7_grey.drawString(g, infoitem.s, i1 + 5, j1 + 11, 0);
            }
         }

         this.paintScrollArrow(g);
      }
   }

   public void paintMyInfo(mGraphics g) {
      this.paintCharInfo(g, Char.myCharz());
   }

   public final boolean isTypeShop() {
      return this.type == 1;
   }

   public void paintCombine(mGraphics g) {
      g.setColor(16711680);
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);
      if (this.vItemCombine.size() == 0) {
         if (this.combineInfo != null) {
            for (int i = 0; i < this.combineInfo.length; i++) {
               mFont.tahoma_7b_dark
                  .drawString(
                     g,
                     this.combineInfo[i],
                     this.xScroll + this.wScroll / 2,
                     this.yScroll + this.hScroll / 2 - this.combineInfo.length * 14 / 2 + i * 14 + 5,
                     2
                  );
            }
         }
      } else {
         for (int l2 = 0; l2 < this.vItemCombine.size() + 1; l2++) {
            int j = this.xScroll + 36;
            int k = this.yScroll + l2 * this.ITEM_HEIGHT;
            int l = this.wScroll - 36;
            int i1 = this.ITEM_HEIGHT - 1;
            int j1 = this.xScroll;
            int k1 = this.yScroll + l2 * this.ITEM_HEIGHT;
            int l1 = this.ITEM_HEIGHT - 1;
            if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
               if (l2 == this.vItemCombine.size()) {
                  if (this.vItemCombine.size() > 0) {
                     if (!GameCanvas.isTouch && l2 == this.selected) {
                        g.setColor(16383818);
                        g._fillRect(j1, k, this.wScroll, i1 + 2);
                     }

                     if (l2 == this.selected && this.keyTouchCombine == 1 || !GameCanvas.isTouch && l2 == this.selected) {
                        g.drawImage(GameScr.imgLbtnFocus, this.xScroll + this.wScroll / 2, k + i1 / 2 + 1, StaticObj.VCENTER_HCENTER);
                        mFont.tahoma_7b_green2.drawString(g, mResources.UPGRADE, this.xScroll + this.wScroll / 2, k + i1 / 2 - 4, 2);
                     } else {
                        g.drawImage(GameScr.imgLbtn, this.xScroll + this.wScroll / 2, k + i1 / 2 + 1, StaticObj.VCENTER_HCENTER);
                        mFont.tahoma_7b_dark.drawString(g, mResources.UPGRADE, this.xScroll + this.wScroll / 2, k + i1 / 2 - 4, 2);
                     }
                  }
               } else {
                  g.setColor(l2 == this.selected ? 16383818 : 15196114);
                  g._fillRect(j, k, l, i1);
                  g.setColor(l2 == this.selected ? 9541120 : 9993045);
                  Item item = (Item)this.vItemCombine.elementAt(l2);
                  if (item != null) {
                     for (int i2 = 0; i2 < item.itemOption.length; i2++) {
                        byte b0;
                        if (item.itemOption[i2].optionTemplate.id == 72
                           && item.itemOption[i2].param > 0
                           && getColorItemBg(b0 = getColorItemUpgrade(item.itemOption[i2].param)) != -1) {
                           int j2 = this.selected;
                           g.setColor(getColorItemBg(b0));
                        }
                     }
                  }

                  g._fillRect(j1, k1, 34, l1);
                  if (item != null) {
                     String s = "";
                     mFont mfont = mFont.tahoma_7_green2;
                     if (item.itemOption != null) {
                        for (int i3 = 0; i3 < item.itemOption.length; i3++) {
                           if (item.itemOption[i3].optionTemplate.id == 72) {
                              s = " [+" + item.itemOption[i3].param + "]";
                           }

                           if (item.itemOption[i3].optionTemplate.id == 41) {
                              if (item.itemOption[i3].param == 1) {
                                 mfont = GetFont(0);
                              } else if (item.itemOption[i3].param == 2) {
                                 mfont = GetFont(2);
                              } else if (item.itemOption[i3].param == 3) {
                                 mfont = GetFont(8);
                              } else if (item.itemOption[i3].param == 4) {
                                 mfont = GetFont(7);
                              }
                           }
                        }
                     }

                     mfont.drawString(g, item.template.name + s, j + 5, k + 1, 0);
                     String s1 = "";
                     if (item.itemOption != null) {
                        if (item.itemOption.length > 0
                           && item.itemOption[0] != null
                           && item.itemOption[0].optionTemplate.id != 102
                           && item.itemOption[0].optionTemplate.id != 107) {
                           s1 = s1 + item.itemOption[0].getOptionString();
                        }

                        mFont mfontx = mFont.tahoma_7_blue;
                        if (item.compare < 0 && item.template.type != 5) {
                           mfontx = mFont.tahoma_7_red;
                        }

                        if (item.itemOption.length > 1) {
                           for (int k2 = 1; k2 < item.itemOption.length; k2++) {
                              if (item.itemOption[k2] != null && item.itemOption[k2].optionTemplate.id != 102 && item.itemOption[k2].optionTemplate.id != 107) {
                                 s1 = s1 + "," + item.itemOption[k2].getOptionString();
                              }
                           }
                        }

                        mfontx.drawString(g, s1, j + 5, k + 11, 0);
                     }

                     SmallImage.drawSmallImage(g, item.template.iconID, j1 + 17, k1 + l1 / 2, 0, 3);
                     if (item.itemOption != null) {
                        for (int j3 = 0; j3 < item.itemOption.length; j3++) {
                           this.paintOptItem(g, item.itemOption[j3].optionTemplate.id, j1, k1, l1);
                        }

                        for (int k3 = 0; k3 < item.itemOption.length; k3++) {
                           paintOptSlotItem(g, item.itemOption[k3].optionTemplate.id, item.itemOption[k3].param, j1, k1, 34, l1);
                        }
                     }

                     nro.hook.ui.UiItemCell.quantity(g, item, j1 + 34, k1 + l1); // Control Manager: UI (a pill under the quantity)
                     nro.hook.ui.UiItemCell.time(g, item, j1 + 33, k1 + 1); // Control Manager: UI (time left)
                  }
               }
            }
         }

         this.paintScrollArrow(g);
      }
   }

   public void doFireFriend() {
      if (this.selected >= 0 && this.vFriend.size() != 0) {
         MyVector myvector = new MyVector("");
         this.currInfoItem = this.selected;
         myvector.addElement(new Command(mResources.chat, this, 8001, this.vFriend.elementAt(this.currInfoItem)));
         myvector.addElement(new Command(mResources.delete, this, 8002, this.vFriend.elementAt(this.currInfoItem)));
         myvector.addElement(new Command(mResources.teleportTo, this, 8004, this.vFriend.elementAt(this.currInfoItem)));
         GameCanvas.menu.startAt(myvector, this.X, (this.selected + 1) * this.ITEM_HEIGHT - this.cmy + this.yScroll);
         this.addLogMessage((InfoItem)this.vFriend.elementAt(this.selected));
      }
   }

   public final void updateKey() {
      if ((this.chatTField == null || !this.chatTField.isShow) && GameCanvas.panel.isDoneCombine && !InfoDlg.isShow) {
         if (this.tabIcon != null && this.tabIcon.isShow) {
            TabClanIcon tabclanicon = this.tabIcon;
            if (this.tabIcon.left != null && (GameCanvas.keyPressed[12] || mScreen.getCmdPointerLast(tabclanicon.left))) {
               tabclanicon.left.performAction();
            }

            if (tabclanicon.right != null && (GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(tabclanicon.right))) {
               tabclanicon.right.performAction();
            }

            if (!tabclanicon.isGetName) {
               if (TabClanIcon.scrMain == null) {
                  return;
               }

               if (GameCanvas.isTouch) {
                  TabClanIcon.scrMain.updateKey();
                  tabclanicon.selectIndex = TabClanIcon.scrMain.selectedItem;
               }

               if (GameCanvas.keyPressed[2]) {
                  GameCanvas.keyPressed[2] = false;
                  TabClanIcon tabclanicon1 = tabclanicon;
                  tabclanicon1.selectIndex--;
                  if (tabclanicon.selectIndex < 0) {
                     tabclanicon.selectIndex = tabclanicon.currentListLength - 1;
                  }

                  TabClanIcon.scrMain.moveTo(tabclanicon.selectIndex * TabClanIcon.scrMain.itemSize);
               }

               if (GameCanvas.keyPressed[8]) {
                  GameCanvas.keyPressed[8] = false;
                  TabClanIcon tabclanicon2 = tabclanicon;
                  tabclanicon2.selectIndex++;
                  if (tabclanicon.selectIndex > tabclanicon.currentListLength - 1) {
                     tabclanicon.selectIndex = 0;
                  }

                  TabClanIcon.scrMain.moveTo(tabclanicon.selectIndex * TabClanIcon.scrMain.itemSize);
               }

               if (tabclanicon.selectIndex != -1) {
                  tabclanicon.lastSelect = tabclanicon.selectIndex;
               }
            }

            GameCanvas.clearKeyHold();
            GameCanvas.clearKeyPressed();
         } else if (!this.isClose && this.isShow) {
            if (this.left.isPointerPressInside()) {
               this.left.performAction();
            } else {
               if (GameCanvas.keyPressed[13]) {
                  if (this.type != 4) {
                     this.hide();
                     return;
                  }

                  this.setTypeMain();
                  boolean flag = false;
                  this.cmtoX = 0;
                  this.cmx = 0;
               }

               if (GameCanvas.keyPressed[12] || GameCanvas.keyPressed[5]) {
                  if (this.cmdSelect.idAction > 0) {
                     this.perform(this.cmdSelect.idAction, this.cmdSelect.p);
                  } else {
                     this.waitToPerform = 2;
                  }
               }

               if (this.equals(GameCanvas.panel)
                  && GameCanvas.panel2 == null
                  && GameCanvas.isPointerJustRelease
                  && !GameCanvas.isPointerHoldInRect(this.X, 0, this.W, this.H)
                  && !this.pointerIsDowning) {
                  this.hide();
               } else {
                  if (!this.isClanOption && (this.scroll == null || !this.scroll.pointerIsDowning) && !this.pointerIsDowning) {
                     int i1 = this.currentTabIndex;
                     if (this.size_tab <= 0 || (this.currentTabName.length <= 1 ? this.selected < 0 : this.selected != 0)) {
                        if (GameCanvas.keyPressed[6]) {
                           if (this.isTabInven()) {
                              if (this.selected >= 0) {
                                 this.updateKeyInvenTab();
                              } else {
                                 this.currentTabIndex++;
                                 if (this.currentTabIndex >= this.currentTabName.length) {
                                    if (GameCanvas.panel2 != null) {
                                       this.currentTabIndex = this.currentTabName.length - 1;
                                       GameCanvas.isFocusPanel2 = true;
                                    } else {
                                       this.currentTabIndex = 0;
                                    }
                                 }

                                 this.selected = this.lastSelect[this.currentTabIndex];
                                 this.lastTabIndex[this.type] = this.currentTabIndex;
                              }
                           } else {
                              this.currentTabIndex++;
                              if (this.currentTabIndex >= this.currentTabName.length) {
                                 if (GameCanvas.panel2 != null) {
                                    this.currentTabIndex = this.currentTabName.length - 1;
                                    GameCanvas.isFocusPanel2 = true;
                                 } else {
                                    this.currentTabIndex = 0;
                                 }
                              }

                              this.selected = this.lastSelect[this.currentTabIndex];
                              this.lastTabIndex[this.type] = this.currentTabIndex;
                           }
                        }

                        if (GameCanvas.keyPressed[4]) {
                           this.currentTabIndex--;
                           if (this.currentTabIndex < 0) {
                              this.currentTabIndex = this.currentTabName.length - 1;
                           }

                           if (GameCanvas.isFocusPanel2) {
                              GameCanvas.isFocusPanel2 = false;
                           }

                           this.selected = this.lastSelect[this.currentTabIndex];
                           this.lastTabIndex[this.type] = this.currentTabIndex;
                        }
                     }

                     this.keyTouchTab = -1;
                     if (this.type != 51) {
                        for (int i = 0; i < this.currentTabName.length; i++) {
                           if (GameCanvas.isPointerHoldInRect(this.startTabPos + i * this.TAB_W, 52, this.TAB_W - 1, 25)) {
                              this.keyTouchTab = i;
                              if (GameCanvas.isPointerJustRelease) {
                                 this.currentTabIndex = i;
                                 this.lastTabIndex[this.type] = i;
                                 GameCanvas.isPointerJustRelease = false;
                                 this.selected = this.lastSelect[this.currentTabIndex];
                                 if (i1 == this.currentTabIndex && this.cmRun == 0) {
                                    this.cmtoY = 0;
                                    this.selected = GameCanvas.isTouch ? -1 : 0;
                                 }
                                 break;
                              }
                           }
                        }
                     }

                     if (i1 != this.currentTabIndex) {
                        this.size_tab = 0;
                        SoundMn.gI();
                        switch (this.type) {
                           case 0:
                              if (this.currentTabIndex == 0) {
                                 this.cmxMapLim = 0;
                              }

                              if (this.currentTabIndex == 1) {
                                 this.setTabInventory(true);
                              }

                              if (this.currentTabIndex == 2) {
                                 this.setTabSkill();
                              }

                              if (this.currentTabIndex == 3) {
                                 if (this.mainTabName.length > 4) {
                                    this.setTabClans();
                                 } else {
                                    this.setTabTool();
                                 }
                              }

                              if (this.currentTabIndex == 4) {
                                 this.setTabTool();
                              }
                              break;
                           case 1:
                              this.setTabShop();
                              break;
                           case 2:
                              if (this.currentTabIndex == 0) {
                                 this.setTabBox();
                              }

                              if (this.currentTabIndex == 1) {
                                 this.setTabInventory(true);
                              }
                              break;
                           case 3:
                              this.setTabZone();
                              break;
                           case 12:
                              if (this.currentTabIndex == 0) {
                                 this.setTabCombine();
                              }

                              if (this.currentTabIndex == 1) {
                                 this.setTabInventory(true);
                              }
                              break;
                           case 13:
                              if (this.currentTabIndex == 0) {
                                 if (this.equals(GameCanvas.panel)) {
                                    this.setTabInventory(true);
                                 } else if (this.equals(GameCanvas.panel2)) {
                                    this.setTabGiaoDich(false);
                                 }
                              }

                              if (this.currentTabIndex == 1) {
                                 this.setTabGiaoDich(true);
                              }

                              if (this.currentTabIndex == 2) {
                                 this.setTabGiaoDich(false);
                              }
                              break;
                           case 21:
                              if (this.currentTabIndex == 0) {
                                 this.setTabPetInventory();
                              }

                              if (this.currentTabIndex == 1) {
                                 this.setTabPetStatus();
                              }

                              if (this.currentTabIndex == 2) {
                                 this.setTabInventory(true);
                              }
                              break;
                           case 25:
                              this.setTabSpecialSkill();
                              break;
                           case 51:
                              this.setTabPlayerMenu();
                        }

                        this.selected = this.lastSelect[this.currentTabIndex];
                     }
                  }

                  switch (this.type) {
                     case 0:
                        if (this.currentTabIndex == 0) {
                           if (GameCanvas.keyHold[2]) {
                              this.cmxMapLim -= 5;
                           }

                           if (GameCanvas.keyHold[8]) {
                              this.cmxMapLim += 5;
                           }

                           if (this.cmxMapLim < 0) {
                              this.cmxMapLim = 0;
                           }

                           int k1;
                           if ((k1 = this.indexRowMax * 12 - (this.hScroll - 60)) < 0) {
                              k1 = 0;
                           }

                           if (this.cmxMapLim > k1) {
                              this.cmxMapLim = k1;
                           }

                           if (this.scroll != null) {
                              if (!GameCanvas.isTouch) {
                                 this.scroll.cmy = this.cmxMapLim;
                              }

                              this.scroll.updateKey();
                           }

                           int l1 = this.xScroll + this.wScroll / 2 - 35;
                           int j = this.yScroll + this.hScroll - (GameCanvas.h > 300 ? 20 : 15) - 15;
                           int k = GameCanvas.px;
                           int l = GameCanvas.py;
                           this.keyTouchMapButton = -1;
                           if (isPaintMap) {
                              GameScr.gI();
                              if (!GameScr.isMapDoanhTrai()
                                 && k >= l1
                                 && k <= l1 + 70
                                 && l >= j
                                 && l <= j + 30
                                 && (this.scroll == null || !this.scroll.pointerIsDowning)) {
                                 this.keyTouchMapButton = 1;
                                 if (GameCanvas.isPointerJustRelease) {
                                    SoundMn.gI();
                                    this.waitToPerform = 2;
                                    GameCanvas.clearAllPointerEvent();
                                 }
                              }
                           }

                           GameCanvas.clearKeyPressed();
                           return;
                        }

                        if (this.currentTabIndex == 1) {
                           this.updateKeyInventory();
                        }

                        if (this.currentTabIndex == 2 && !nro.hook.ui.UiSkillDrag.update(this)) { // Control Manager: UI (client-ui.md)
                           this.updateKeyScrollView();
                        }

                        if (this.currentTabIndex == 3) {
                           if (this.mainTabName.length == 4) {
                              this.updateKeyScrollView();
                           } else {
                              this.updateKeyScrollView();
                              if (this.currClanOption != null) {
                                 if (GameCanvas.keyPressed[4]) {
                                    this.currMess = this.getCurrMessage();
                                    this.cSelected--;
                                    if (this.selected == 0 && this.cSelected < 0) {
                                       this.cSelected = this.currClanOption.length - 1;
                                    }

                                    if (this.selected > 1 && this.isMessage && this.currMess.option != null && this.cSelected < 0) {
                                       this.cSelected = this.currMess.option.length - 1;
                                    }
                                 } else if (GameCanvas.keyPressed[6]) {
                                    this.currMess = this.getCurrMessage();
                                    this.cSelected++;
                                    if (this.selected == 0 && this.cSelected > this.currClanOption.length - 1) {
                                       this.cSelected = 0;
                                    }

                                    if (this.selected > 1 && this.isMessage && this.currMess.option != null && this.cSelected > this.currMess.option.length - 1
                                       )
                                     {
                                       this.cSelected = 0;
                                    }
                                 }
                              }
                           }
                        }

                        if (this.currentTabIndex != 4) {
                           break;
                        }
                     case 20:
                        this.updateKeyScrollView();
                        break;
                     case 1:
                     case 17:
                     case 25:
                        if (this.currentTabIndex < this.currentTabName.length - (GameCanvas.panel2 == null ? 1 : 0) && this.type != 17) {
                           this.updateKeyScrollView();
                        } else if (this.typeShop == 0) {
                           this.updateKeyInventory();
                        } else {
                           this.updateKeyScrollView();
                        }
                        break;
                     case 2:
                        this.updateKeyInventory();
                        break;
                     case 3:
                     case 26:
                     case 51:
                        this.updateKeyScrollView();
                        break;
                     case 4:
                        if (GameCanvas.keyHold[2]) {
                           this.yMove -= 5;
                           this.cmxLim = this.yMove - (this.yScroll + this.hScroll / 2);
                           if (this.yMove < this.yScroll) {
                              this.yMove = this.yScroll;
                           }
                        }

                        if (GameCanvas.keyHold[8]) {
                           this.yMove += 5;
                           this.cmxLim = this.yMove - (this.yScroll + this.hScroll / 2);
                           if (this.yMove > this.yScroll + 200) {
                              this.yMove = this.yScroll + 200;
                           }
                        }

                        if (GameCanvas.keyHold[4]) {
                           this.xMove -= 5;
                           this.cmxMap = this.xMove - this.wScroll / 2;
                           if (this.xMove < 16) {
                              this.xMove = 16;
                           }
                        }

                        if (GameCanvas.keyHold[6]) {
                           this.xMove += 5;
                           this.cmxMap = this.xMove - this.wScroll / 2;
                           if (this.xMove > 250) {
                              this.xMove = 250;
                           }
                        }

                        if (GameCanvas.isPointerDown) {
                           this.pointerIsDowning = true;
                           if (!this.isDraggingMap) {
                              this.pa1 = this.cmxMap;
                              this.pa2 = this.cmxLim;
                              this.isDraggingMap = true;
                           }

                           this.cmxMap = this.pa1 + (GameCanvas.pxLast - GameCanvas.px);
                           this.cmxLim = this.pa2 + (GameCanvas.pyLast - GameCanvas.py);
                        }

                        if (GameCanvas.isPointerJustRelease) {
                           this.isDraggingMap = false;
                           GameCanvas.pxLast = GameCanvas.px;
                           GameCanvas.pyLast = GameCanvas.py;
                           this.pX = GameCanvas.pxLast + this.cmxMap;
                           this.pY = GameCanvas.pyLast + this.cmxLim;
                        }

                        if (GameCanvas.isPointerClick) {
                           this.pointerIsDowning = false;
                        }

                        if (this.cmxMap < 0) {
                           this.cmxMap = 0;
                        }

                        if (this.cmxMap > this.xc1) {
                           this.cmxMap = this.xc1;
                        }

                        if (this.cmxLim < 0) {
                           this.cmxLim = 0;
                        }

                        if (this.cmxLim > this.cmyMap) {
                           this.cmxLim = this.cmyMap;
                        }

                        GameCanvas.clearKeyPressed();
                        return;
                     case 5:
                     case 6:
                     case 22:
                     case 27:
                     case 28:
                     case 29:
                     case 30:
                     case 31:
                     case 32:
                     case 33:
                     case 34:
                     case 35:
                     case 36:
                     case 37:
                     case 38:
                     case 39:
                     case 40:
                     case 41:
                     case 42:
                     case 43:
                     case 44:
                     case 45:
                     case 46:
                     case 47:
                     case 48:
                     case 49:
                     case 50:
                     default:
                        break;
                     case 7:
                        this.updateKeyInventory();
                        break;
                     case 8:
                        this.updateKeyScrollView();
                        break;
                     case 9:
                        this.updateKeyScrollView();
                        break;
                     case 10:
                        this.updateKeyScrollView();
                        break;
                     case 11:
                     case 16:
                        this.updateKeyScrollView();
                        break;
                     case 12:
                        if (this.currentTabIndex == 0) {
                           this.updateKeyScrollView();
                           this.keyTouchCombine = -1;
                           if (this.selected == this.vItemCombine.size() && GameCanvas.isPointerClick) {
                              GameCanvas.isPointerClick = false;
                              this.keyTouchCombine = 1;
                           }
                        }

                        if (this.currentTabIndex == 1) {
                           this.updateKeyScrollView();
                        }
                        break;
                     case 13:
                        if (this.currentTabIndex == 0) {
                           if (this.equals(GameCanvas.panel)) {
                              this.updateKeyInventory();
                           }

                           if (this.equals(GameCanvas.panel2)) {
                              this.updateKeyScrollView();
                           }
                        }

                        if (this.currentTabIndex == 1 || this.currentTabIndex == 2) {
                           this.updateKeyScrollView();
                        }
                        break;
                     case 14:
                        this.updateKeyScrollView();
                        break;
                     case 15:
                        this.updateKeyScrollView();
                        break;
                     case 18:
                        this.updateKeyScrollView();
                        break;
                     case 19:
                        this.updateKeyScrollView();
                        break;
                     case 21:
                        if (this.currentTabIndex == 0) {
                           this.updateKeyScrollView();
                        }

                        if (this.currentTabIndex == 1) {
                           this.updateKeyScrollView();
                        }

                        if (this.currentTabIndex == 2) {
                           this.updateKeyScrollView();
                        }
                        break;
                     case 23:
                     case 24:
                        this.updateKeyScrollView();
                  }

                  GameCanvas.clearKeyHold();

                  for (int j1 = 0; j1 < GameCanvas.keyPressed.length; j1++) {
                     GameCanvas.keyPressed[j1] = false;
                  }
               }
            }
         }
      }
   }

   public static int getYMap() {
      for (int i = 0; i < mapId[TileMap.planetID].length; i++) {
         if (TileMap.mapID == mapId[TileMap.planetID][i]) {
            return mapY[TileMap.planetID][i];
         }
      }

      return -1;
   }

   public void updateKeyInventory() {
      this.updateKeyScrollView();
      if (this.selected == 0) {
         this.updateKeyInvenTab();
      }
   }

   public static void paintToolInfo(mGraphics g) {
      mFont.tahoma_7b_white.drawString(g, mResources.dragonBall + " 2.5.2", 60, 4, 0, mFont.tahoma_7b_dark);
      mFont.tahoma_7_yellow.drawString(g, mResources.character + ": " + Char.myCharz().cName, 60, 16, 0, mFont.tahoma_7_grey);
      mFont.tahoma_7_yellow
         .drawString(
            g,
            mResources.serverTitle
               + " "
               + ServerListScreen.nameServer[ServerListScreen.ipSelect]
               + ": "
               + (GameCanvas.loginScr.tfUser.getText().equals("") ? mResources.notRegistered
                  : nro.hook.ui.LoginMask.shown(GameCanvas.loginScr.tfUser.getText())), // Control Manager: LoginMask
            60,
            27,
            0,
            mFont.tahoma_7_grey
         );
   }

   public final void setTypeFlag() {
      this.type = 18;
      this.setType(0);
      this.ITEM_HEIGHT = 24;
      this.selected = GameCanvas.isTouch ? -1 : 0;
      this.currentListLength = this.vFlag.size();
      this.cmyLim = this.currentListLength * this.ITEM_HEIGHT - this.hScroll;
      if (this.cmyLim < 0) {
         this.cmyLim = 0;
      }

      int i = this.cmyLast[this.currentTabIndex];
      this.cmtoY = i;
      this.cmy = i;
      if (this.cmy < 0) {
         boolean flag = false;
         this.cmtoY = 0;
         this.cmy = 0;
      }

      if (this.cmy > this.cmyLim) {
         int j = this.cmyLim;
         this.cmtoY = j;
         this.cmy = j;
      }

      if (this.selected > this.currentListLength - 1) {
         this.selected = this.currentListLength - 1;
      }

      boolean flag1 = false;
      this.cmtoX = 0;
      this.cmx = 0;
   }

   public final void onCancelChat() {
      this.chatTField.tfChat.setIputType(0);
   }

   public void updateKeyInvenTab() {
      if (this.invGrid && this.selected > 0) {
         // the bag grid: left and right move one cell (there are no pages any more)
         if (GameCanvas.keyPressed[4]) {
            this.selected = Math.max(1, this.selected - 1);
         } else if (GameCanvas.keyPressed[6]) {
            this.selected = Math.min(this.currentListLength - 1, this.selected + 1);
         }

         return;
      }

      if (this.selected >= 0) {
         if (GameCanvas.keyPressed[4]) {
            this.newSelected--;
            if (this.newSelected < 0) {
               this.newSelected = 0;
               if (GameCanvas.isFocusPanel2) {
                  GameCanvas.isFocusPanel2 = false;
                  GameCanvas.panel.selected = 0;
               }
            }
         } else if (GameCanvas.keyPressed[6]) {
            this.newSelected++;
            if (this.newSelected > this.size_tab - 1) {
               this.newSelected = this.size_tab - 1;
               if (GameCanvas.panel2 != null) {
                  GameCanvas.isFocusPanel2 = true;
                  GameCanvas.panel2.selected = 0;
               }
            }
         }
      }
   }

   public Clan getCurrClan() {
      if (this.selected < 2) {
         return null;
      } else {
         return this.selected > this.clans.length + 1 ? null : this.clans[this.selected - 2];
      }
   }

   public static int getInventorySelectBody(int selectIndex, int page) {
      return selectIndex - 1 + page * 20;
   }

   public final void setTypeKiGui() {
      this.type = 17;
      this.setType(1);
      this.setTabKiGui();
      this.typeShop = 2;
      this.currentTabIndex = 0;
   }

   public void paintGameInfo(mGraphics g) {
      g.setClip(this.xScroll, this.yScroll, this.wScroll, this.hScroll);
      g.translate(0, -this.cmy);

      for (int i = 0; i < vGameInfo.size(); i++) {
         GameInfo gameinfo = (GameInfo)vGameInfo.elementAt(i);
         int j = this.xScroll;
         int k = this.yScroll + i * this.ITEM_HEIGHT;
         int l = this.wScroll - 1;
         int i1 = this.ITEM_HEIGHT - 1;
         if (k - this.cmy <= this.yScroll + this.hScroll && k - this.cmy >= this.yScroll - this.ITEM_HEIGHT) {
            g.setColor(i == this.selected ? 16383818 : 15196114);
            g.fillRect(j, k, l, i1);
            mFont.tahoma_7b_dark.drawString(g, gameinfo.main, this.xScroll + this.wScroll / 2, k + 6, 2);
            if (!gameinfo.hasRead && GameCanvas.gameTick % 20 > 10) {
               g.drawImage(imgNew, j + 10, k + 10, 3);
            }
         }
      }

      this.paintScrollArrow(g);
   }
}
