package nro.screen;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.Arrowpaint;
import nro.effect.BackgroudEffect;
import nro.effect.DartInfo;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.Effect2;
import nro.effect.EffectCharPaint;
import nro.effect.EffectInfoPaint;
import nro.effect.EffectManager;
import nro.effect.Effect_End;
import nro.effect.ServerEffect;
import nro.effect.SkillInfoPaint;
import nro.effect.SkillPaint;
import nro.gfx.FrameImage;
import nro.gfx.ImgByName;
import nro.gfx.Part;
import nro.gfx.PartImage;
import nro.gfx.Point;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.BgItem;
import nro.map.MovePoint;
import nro.map.Teleport;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.ModInfoOverlay;
import nro.mod.ModSettingInput;
import nro.mod.TaiptMenu;
import nro.mod.TaiptMod;
import nro.mod.auto.BossNotify;
import nro.mod.auto.HideObjects;
import nro.mod.auto.ReduceGraphics;
import nro.mod.xmap.XmapStep;
import nro.model.BigBoss;
import nro.model.BigBoss2;
import nro.model.Char;
import nro.model.ClanObject;
import nro.model.IMapObject;
import nro.model.InfoPhuBan;
import nro.model.Item;
import nro.model.ItemMap;
import nro.model.ItemOptionTemplate;
import nro.model.ItemTime;
import nro.model.MagicTree;
import nro.model.Mob;
import nro.model.MobCapcha;
import nro.model.NClass;
import nro.model.Npc;
import nro.model.PKFlag;
import nro.model.Skill;
import nro.model.SkillOptionTemplate;
import nro.model.SkillTemplate;
import nro.model.Skills;
import nro.net.Controller;
import nro.net.Message;
import nro.net.Service;
import nro.ui.ChatPopup;
import nro.ui.ChatTextField;
import nro.ui.Command;
import nro.ui.GamePad;
import nro.ui.IActionListener;
import nro.ui.IChatable;
import nro.ui.InfoDlg;
import nro.ui.InfoMe;
import nro.ui.Panel;
import nro.ui.PopUp;
import nro.ui.PopUpYesNo;
import nro.ui.Scroll;
import nro.ui.TField;
import nro.util.MyVector;
import nro.util.NinjaUtil;
import nro.util.Res;
import nro.util.Rms;
import nro.util.StaticObj;
import nro.util.mResources;
import nro.util.mSystem;

public final class GameScr extends mScreen implements IChatable {
   public static boolean isPaintOther = false;
   public static boolean isLoadAllData = false;
   public static MyVector vClan = new MyVector("vClan");
   public static MyVector vFriend = new MyVector("vFriend");
   public static MyVector vEnemies = new MyVector("vEnemies");
   public static MyVector vCharInMap = new MyVector("vCharInMap");
   public static MyVector vItemMap = new MyVector("vItemMap");
   public static MyVector vMobAttack = new MyVector("vMobAttack");
   public static MyVector vMob = new MyVector("vMob");
   public static MyVector vNpc = new MyVector("vNpc");
   public static MyVector vFlag = new MyVector("vFlag");
   public static int indexSelect = 0;
   public static int indexRow = -1;
   public static int indexMenu = 0;
   public static Scroll scrInfo = new Scroll();
   public static Scroll scrMain = new Scroll();
   public static boolean unusedFlag1 = false;
   public static boolean unusedFlag2 = false;
   public static boolean unusedFlag3 = false;
   public static boolean unusedFlag4 = false;
   public static boolean unusedFlag5 = false;
   public static boolean unusedFlag6 = false;
   public static boolean unusedFlag7 = false;
   public static boolean isHaveSelectSkill = false;
   public static boolean unusedFlag8 = false;
   public static boolean unusedFlag9 = false;
   public static boolean unusedFlag10 = false;
   public static boolean unusedFlag11 = false;
   public static boolean unusedFlag12 = false;
   public static boolean unusedFlag13 = false;
   public static boolean unusedFlag14 = false;
   public static boolean unusedFlag15 = false;
   public static boolean unusedFlag16 = false;
   public static boolean unusedFlag17 = false;
   public static boolean unusedFlag18 = false;
   public static boolean unusedFlag19 = false;
   public static boolean unusedFlag20 = false;
   public static boolean unusedFlag21 = false;
   public static boolean unusedFlag22 = false;
   public static boolean unusedFlag23 = false;
   public static boolean unusedFlag24 = false;
   public static boolean unusedFlag25 = false;
   public static boolean unusedFlag26 = false;
   public static boolean unusedFlag27 = false;
   public static boolean unusedFlag28 = false;
   public static boolean unusedFlag29 = false;
   public static boolean unusedFlag30 = false;
   public static int isPaintRada;
   public static boolean unusedFlag31 = false;
   public static boolean unusedFlag32 = false;
   public static boolean unusedFlag33 = false;
   public static boolean unusedFlag34 = false;
   public static boolean unusedFlag35 = false;
   public static boolean unusedFlag36 = false;
   public static boolean unusedFlag37 = false;
   public static boolean unusedFlag38 = false;
   public static Image imgRoomStat = mSystem.load("/mainImage/myTexture2dstat.png");
   public static Image frBarPow20 = mSystem.load("/mainImage/myTexture2dlineColor20.png");
   public static Image frBarPow21 = mSystem.load("/mainImage/myTexture2dlineColor21.png");
   public static Image frBarPow22 = mSystem.load("/mainImage/myTexture2dlineColor22.png");
   public static Image frBarPow0 = mSystem.load("/mainImage/myTexture2dlineColor00.png");
   public static Image frBarPow1 = mSystem.load("/mainImage/myTexture2dlineColor01.png");
   public static Image frBarPow2 = mSystem.load("/mainImage/myTexture2dlineColor02.png");
   public static byte loadMeActive = 0;
   public static InfoMe info1 = new InfoMe();
   public static InfoMe info2 = new InfoMe();
   public static GamePad gamePad = new GamePad();
   public static int isAnalog = 0;
   public static Image imgPveBar0 = mSystem.load("/mainImage/i_pve_bar_0.png");
   public static FrameImage fraPveBar0 = new FrameImage(mSystem.load("/mainImage/i_pve_bar_0.png"), 6, 15);
   public static FrameImage fraPveBar1 = new FrameImage(mSystem.load("/mainImage/i_pve_bar_1.png"), 38, 21);
   public static Image imgVS = mSystem.load("/mainImage/i_vs.png");
   public static Image imgCharLife = mSystem.load("/mainImage/i_charlife.png");
   public static Image imgPveHp = mSystem.load("/mainImage/i_hp.png");
   public static Image imgKhung = mSystem.load("/mainImage/i_khung.png");
   public static Image imgLbtn = mSystem.load("/mainImage/myTexture2dbtnl.png");
   public static Image imgLbtnFocus = mSystem.load("/mainImage/myTexture2dbtnlf.png");
   public static Image imgLbtnFocus2 = mSystem.load("/mainImage/myTexture2dbtnl2.png");
   public static Image imgLbtn2 = mSystem.load("/mainImage/myTexture2dbtnlf2.png");
   public static Image imgPanel = mSystem.load("/mainImage/myTexture2dpanel.png");
   public static Image imgPanel2 = mSystem.load("/mainImage/panel2.png");
   public static Image imgHP = mSystem.load("/mainImage/myTexture2dHP.png");
   public static Image imgSP = mSystem.load("/mainImage/SP.png");
   public static Image imgHPLost = mSystem.load("/mainImage/myTexture2dhpLost.png");
   public static Image imgMPLost = mSystem.load("/mainImage/myTexture2dmpLost.png");
   public static Image arrItemBag = mSystem.load("/mainImage/myTexture2dMP.png");
   public static Image imgSkill = mSystem.load("/mainImage/myTexture2dskill.png");
   public static Image imgSkill2 = mSystem.load("/mainImage/myTexture2dskill2.png");
   public static Image imgMenu = mSystem.load("/mainImage/myTexture2dmenu.png");
   public static Image imgFocus = mSystem.load("/mainImage/myTexture2dfocus.png");
   public static Image imgHpTmDo = mSystem.load("/mainImage/tm-do.png");
   public static Image imgHpTmVang = mSystem.load("/mainImage/tm-vang.png");
   public static Image imgHP_tm_xam = mSystem.load("/mainImage/tm-xam.png");
   public static Image imgHP_tm_vang = mSystem.load("/mainImage/tm-xanh.png");
   public static Image imgChat;
   public static Image imgChat2;
   public static Image imgFocus2;
   public static Image imgPea0;
   public static Image fd_Image_3;
   public static Image imgAnalog1;
   public static Image imgAnalog2;
   public static Image imgPea2;
   public static Image imgPea3;
   public static Image imgFire0;
   public static Image imgFire1;
   public static Image imgPeaAlt0;
   public static Image imgPeaAlt1;
   public static Image imgPeaAlt2;
   public static Image imgPeaAlt3;
   public static byte vcData;
   public static byte vcMap;
   public static byte vcSkill;
   public static byte vcItem;
   public static Skill[] keySkill;
   public static Skill[] onScreenSkill;
   public static Image imgTrans;
   public static int fireCount;
   public static Image imgNut;
   public static Image imgNutF;
   public static boolean isPaint;
   public static int[] shakeX;
   public static int[] shakeY;
   public static MyVector textTime;
   public static Image arrow;
   public static int[] flyTextX;
   public static int[] flyTextY;
   public static int[] flyTextDx;
   public static int[] flyTextDy;
   public static int[] flyTextState;
   public static String[] flyTextString;
   public static int[] flyTextYTo;
   public static int[] flyTime;
   public static int[] flyTextColor;
   public static int popupW;
   public static int popupH;
   public static boolean unusedPopupFlag;
   public static boolean isShowDebugInfo;
   public static Vector vChatVip;
   public static int ctTeamB;
   public static int nTop;
   public static int ctTeamTotal;
   public static MyVector vCtTop;
   public static int ctTopCount;
   public static boolean isBag30Usable;
   public static int luckyRollSeconds;
   public static int gH23;
   public static int gW23;
   public static int yC;
   public static byte isNewMember;
   public static int smoothRemainder;
   public static long charMoveEndTime;
   public static int cmtoY;
   public static DartInfo[] darts;
   public static int[] splashY;
   public static long luckyLastTick;
   public static int xSkill;
   public static int countEff;
   public static long hpBarW;
   public static int ySkill;
   public static int wSkill;
   public static int[] yS;
   public static EffectCharPaint[] efs;
   public static int yTG;
   public static int yHP;
   public static int[] splashF;
   public static byte vsData;
   public static int xHP;
   public static int gW2;
   public static long luckyNowTick;
   public static int gssx;
   public static boolean hasCapsuleSpecial;
   public static boolean isAutoPlaySuspended;
   public static int gssw;
   public static int mpBarW;
   public static int tickMove;
   public static String ctTeamName;
   public static int[] tasks;
   public static int[] splashX;
   public static int waitMax;
   public static int cmyLim;
   public static long charMoveStartTime;
   public static boolean canAutoPlay;
   public static boolean isNewClanMessage;
   public static InfoPhuBan infoPhuBan;
   public static int xC;
   public static long deltaTime;
   public static int gH2;
   public static int shock_scr;
   public static Part[] parts;
   public static int smoothValue;
   public static boolean isPaintCt;
   public static int gW6;
   public static NClass[] nClass;
   public static Char currentCharViewInfo;
   public static int gssy;
   public static boolean isAutoPlay;
   public static int popupX;
   public static Arrowpaint[] arrs;
   public static int cmx;
   public static int gW;
   public static int[] splashDir;
   public static long ctTimeEnd;
   public static int gssye;
   public static int[] xS;
   public static int cmy;
   public static int yTouchBar;
   public static int gssxe;
   public static long[] exps;
   public static byte ctFloor;
   public static int gssh;
   public static int disXC;
   public static GameScr instance;
   public static byte mabuHpBar;
   public static boolean hasCapsuleNormal;
   public static int lockTick;
   public static int spBarW;
   public static byte vsSkill;
   public static int cmxLim;
   public static boolean isPaintChatVip;
   public static int yF;
   public static int[] mapTasks;
   public static int popupY;
   public static int[] splashState;
   public static Image[] imgSplash;
   public static int hpPotion;
   public static SkillPaint[] sks;
   public static int xF;
   public static int smoothTarget;
   public static int cmtoX;
   public static int csPadMaxH;
   public static int gH;
   public static int xTG;
   public static byte vsMap;
   public static int smoothStep;
   public static int cmvx;
   public static int cmvy;
   public static byte vsItem;
   public static Image imgCapcha;
   public static int waitCount;
   public static int cmdBarH;
   public static int cmdy;
   public static int cmdx;
   public int tMenuDelay = 0;
   public int unusedTypeTrade = 0;
   public int unusedTypeTradeOrder = 0;
   public int unusedIndexItemUse = -1;
   public boolean isRongThanXuatHien = false;
   public boolean isRongNamek = false;
   public boolean isSuperPower = false;
   public int nSkill = 0;
   public int selectedIndexSkill = -1;
   public int touchedSkillIndex = -1;
   public int runArrow = 0;
   public int doubleClickCooldown = 0;
   public boolean isFireWorks;
   public String luckyRoundInfo;
   public Command cmdMenu;
   public Command cmdFocus;
   public Command cmdDoiCo;
   public Command cmdLogout;
   public Command cmdChatWorld;
   public Command cmdInfoLog;
   public boolean isLastClickOnObject;
   public boolean unusedLockKey;
   public int chatVipWidth;
   public byte percentMabu;
   public int ptLastDownY;
   public int tMabuEff;
   public int ptFirstDownY;
   public int[] maxPlayer;
   public boolean isClickOnLand;
   public int updateTick;
   public int superPowerSpeed;
   public int[] luckyRollTicks;
   public int rongThanY;
   public boolean isInjureMp;
   public int xClick;
   public Mob mobCapcha;
   public long dHP;
   public int secondVS;
   public int ptFirstDownX;
   public boolean startChat;
   public boolean isInjureHp;
   public int[] zones;
   public String[] rankName1;
   public boolean isChangingCameraMode;
   public long twMp;
   public Skill lastSkill;
   public int luckyRollTimer;
   public int lastClickCmy;
   public int tFreeze;
   public int[] luckyRollSpeeds;
   public int zoneRongThan;
   public int rongThanX;
   public int auto;
   public long lastFireKeyTime;
   public long curr;
   public long twHp;
   public String keyInput;
   public int[] pts;
   public int autoPlayDelay;
   public boolean isMeCallRongThan;
   public int[] rank1;
   public int mapRongThan;
   public int[] luckyDisplayDigits;
   public int xPower;
   public boolean isPointerDowning;
   public int yClick;
   public MagicTree magicTree;
   public boolean isClickMoveEffect;
   public String luckyResultMsg;
   public long lastClickTime;
   public int[] numPlayer;
   public PopUpYesNo popUpYesNo;
   public long last;
   public int mautroi;
   public SkillOptionTemplate[] sOptionTemplates;
   public long firstClickTime;
   public long secondClickTime;
   public int flareTime;
   public int ptLastDownX;
   public long lastUsePotion;
   public ItemOptionTemplate[] iOptionTemplates;
   public int lastClickCmx;
   public int luckyRollIndex;
   public boolean isWaitDoubleClick;
   public int superPowerRadius;
   public boolean mabuEff;
   public String capchaKeys;
   public int[] rank2;
   public int ptDownTime;
   public String[] rankName2;
   public int[] keyCapcha;
   public boolean flareFindFocus;
   public int[] luckyNumbers;
   public long dMP;
   public boolean isFreez;
   public Command cmdDead;
   public boolean isUseFreez;
   public int chatVipX;
   public int[] luckyRollDelays;
   public String[] luckyRoundInfoLines;
   public boolean activeRongThan;
   public int imgScrW;
   public int yPower;

   public final void onKSkill(byte[] kSkillID) {
      Res.outz("GET KEYSKILL!");
      keySkill = new Skill[10];
      if (kSkillID == null) {
         Res.outz("LOAD DEFAULT KEY SKILL");

         for (int i = 0; i < keySkill.length && i < Char.myCharz().vSkillFight.size(); i++) {
            Skill skill = (Skill)Char.myCharz().vSkillFight.elementAt(i);
            keySkill[i] = skill;
         }

         sendKeySkill();
      } else {
         for (int j = 0; j < kSkillID.length; j++) {
            for (int k = 0; k < Char.myCharz().vSkillFight.size(); k++) {
               Skill skill1;
               if ((skill1 = (Skill)Char.myCharz().vSkillFight.elementAt(k)).template.id == kSkillID[j]) {
                  keySkill[j] = skill1;
                  break;
               }
            }
         }
      }
   }

   public final void activeRongThanEff(boolean isMe) {
      this.activeRongThan = true;
      this.isUseFreez = true;
      this.isMeCallRongThan = true;
      if (isMe) {
         EffecMn.addEff(new Effect(20, Char.myCharz().cx, Char.myCharz().cy - 77, 2, 8, 1));
      }
   }

   public static void paintBlackSky(mGraphics g) {
      if (!GameCanvas.lowGraphic) {
         g.fillTrans(imgTrans, 0, 0, GameCanvas.w, GameCanvas.h);
      }
   }

   public static void setPopupSize(int w, int h) {
      if (GameCanvas.w == 128 || GameCanvas.h <= 208) {
         w = 126;
         h = 160;
      }

      popupW = w;
      popupH = h;
      popupX = gW2 - w / 2;
      popupY = gH2 - h / 2;
      if (GameCanvas.isTouch) {
         if (GameCanvas.h <= 240) {
            popupY -= 10;
         }

         if (GameCanvas.isTouch && !GameCanvas.isTouchControlSmallScreen && GameCanvas.currentScreen instanceof GameScr) {
            popupW = 310;
            popupX = gW / 2 - popupW / 2;
         }
      }

      if (popupY < -10) {
         popupY = -10;
      }

      if (GameCanvas.h > 208 && popupY < 0) {
         popupY = 0;
      }

      if (GameCanvas.h == 208 && popupY < 10) {
         popupY = 10;
      }
   }

   public void pickItem() {
      if (Char.myCharz().itemFocus != null) {
         if (Char.myCharz().cx < Char.myCharz().itemFocus.x) {
            Char.myCharz().cdir = 1;
         } else {
            Char.myCharz().cdir = -1;
         }

         int i = Math.abs(Char.myCharz().cx - Char.myCharz().itemFocus.x);
         int j = Math.abs(Char.myCharz().cy - Char.myCharz().itemFocus.y);
         if (i <= 40 && j < 40) {
            GameCanvas.clearKeyHold();
            GameCanvas.clearKeyPressed();
            if (Char.myCharz().itemFocus.template.id != 673) {
               Service.gI().pickItem(Char.myCharz().itemFocus.itemMapID);
               return;
            }

            Npc npc = new Npc(5, 0, -100, 100, 5, info1.charId[Char.myCharz().cgender][2]);
            Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");
            String s = mResources.confirmPickItem;
            String[] astring = new String[]{mResources.YES, mResources.NO};
            Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");
            npc.idItem = 673;
            gI();
            createMenu(astring, npc);
            ChatPopup.addChatPopupWithIcon(s, 100000, npc, 5820);
            return;
         }

         Char.myCharz().currentMovePoint = new MovePoint(Char.myCharz().itemFocus.x, Char.myCharz().itemFocus.y);
         Char.myCharz().endMovePointCommand = new Command((String)null, (IActionListener)null, 8002, null);
         GameCanvas.clearKeyHold();
         GameCanvas.clearKeyPressed();
      }
   }

   public boolean checkSkillValid() {
      if (Char.myCharz().myskill == null
         || (Char.myCharz().myskill.template.manaUseType == 1 || Char.myCharz().cMP >= Char.myCharz().myskill.manaUse)
            && (Char.myCharz().myskill.template.manaUseType != 1 || Char.myCharz().cMP >= Char.myCharz().cMPFull * Char.myCharz().myskill.manaUse / 100L)) {
         if (Char.myCharz().myskill == null || Char.myCharz().myskill.template.maxPoint > 0 && Char.myCharz().myskill.point == 0) {
            GameCanvas.startOKDlg(mResources.skillNotUpgraded);
            return false;
         } else {
            return true;
         }
      } else {
         info1.addInfo(mResources.notEnoughKi, 0);
         this.auto = 0;
         return false;
      }
   }

   public static void loadImg() {
      TileMap.loadWaterImages();
   }

   public static boolean isPointInRect(int px, int py, int rectX, int rectY, int rectW, int rectH) {
      return px >= rectX && px <= rectX + rectW && py >= rectY && py <= rectY + rectH;
   }

   public void addCharFocusMenu() {
      this.auto = 0;
      GameCanvas.clearKeyHold();
      if (Char.myCharz().charFocus.charID >= 0 && Char.myCharz().charID >= 0) {
         MyVector myvector = GameCanvas.panel.vPlayerMenu;
         if (GameCanvas.panel.vPlayerMenu.size() <= 0) {
            if (Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId > 1) {
               myvector.addElement(new Command(mResources.makeFriend, 11112, Char.myCharz().charFocus));
               myvector.addElement(new Command(mResources.trade, 11113, Char.myCharz().charFocus));
            }

            if (Char.myCharz().clan != null && Char.myCharz().role < 2 && Char.myCharz().charFocus.clanID == -1) {
               myvector.addElement(new Command(mResources.playerMenuOptions[4], 110391));
            }

            if (Char.myCharz().charFocus.statusMe == 14 || Char.myCharz().charFocus.statusMe == 5) {
               Char.myCharz();
            } else if (Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId >= 14) {
               myvector.addElement(new Command(mResources.playerMenuOptions[0], 2003));
            }

            if (Char.myCharz().clan != null
               && Char.myCharz().clan.ID == Char.myCharz().charFocus.clanID
               && Char.myCharz().charFocus.statusMe != 14
               && Char.myCharz().taskMaint != null
               && Char.myCharz().taskMaint.taskId >= 14) {
               myvector.addElement(new Command(mResources.playerMenuOptions[1], 2004));
            }

            int i = Char.myCharz().nClass.skillTemplates.length;

            for (int j = 0; j < i; j++) {
               SkillTemplate skilltemplate = Char.myCharz().nClass.skillTemplates[j];
               Skill skill;
               if ((skill = Char.myCharz().getSkill(skilltemplate)) != null && skilltemplate.isBuffToPlayer() && skill.point > 0) {
                  myvector.addElement(new Command(skilltemplate.name, 12004, skill));
               }
            }
         }
      }
   }

   public final void chatVip(String chatVip) {
      if (!this.startChat) {
         this.chatVipWidth = mFont.tahoma_7b_yellowSmall.getWidth(chatVip);
         this.chatVipX = GameCanvas.w;
         this.startChat = true;
      }

      if (chatVip.startsWith("!")) {
         chatVip = chatVip.substring(1, chatVip.length());
         this.isFireWorks = true;
      }

      vChatVip.addElement(chatVip);
      BossNotify.onServerChat(chatVip);
   }

   public final void paint(mGraphics g) {
      countEff = 0;
      if (isPaint) {
         if (this.isFreez && !HideObjects.hideTdhs || this.isUseFreez && ChatPopup.currChatPopup == null) {
            this.tFreeze++;
            if (this.tFreeze < 30 && this.tFreeze >= 0 && GameCanvas.gameTick % 4 == 0
               || this.tFreeze >= 30 && this.tFreeze <= 50 && GameCanvas.gameTick % 3 == 0
               || this.tFreeze > 50) {
               g.setColor(16777215);
               g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
               if (this.tFreeze > 50) {
                  if (this.isUseFreez) {
                     this.isUseFreez = false;
                     this.tFreeze = 0;
                     if (this.activeRongThan) {
                        this.callRongThan(this.rongThanX, this.rongThanY);
                     } else {
                        this.isRongThanXuatHien = false;
                        EffecMn.removeEff(17);
                        if (this.isRongNamek) {
                           this.isRongNamek = false;
                           EffecMn.removeEff(25);
                        }
                     }
                  }

                  this.paintInfoBar(g);
                  g.translate(-cmx, -cmy);
                  g.translate(0, GameCanvas.transY);
                  Char.myCharz().paint(g);
                  mSystem.paintFlyText(g);
                  resetTranslate(g);
                  this.paintTouchControl(g);
                  return;
               }

               return;
            }
         }

         GameCanvas.paintBGGameScr(g);
         if ((this.isRongThanXuatHien || this.isFireWorks) && TileMap.bgID != 3) {
            paintBlackSky(g);
         }

         if (shock_scr > 0) {
            g.translate(-cmx + shakeX[shock_scr % shakeX.length], -cmy + shakeY[shock_scr % shakeY.length]);
            shock_scr--;
         } else {
            g.translate(-cmx, -cmy);
         }

         if (!HideObjects.hideBombQckk && this.isSuperPower) {
            int i = GameCanvas.gameTick % 3 == 0 ? 3 : -3;
            g.translate(i, 0);
         }

         BackgroudEffect.paintFarAll(g);
         EffecMn.paintLayer1(g);
         TileMap.paintOutTilemap(g);
         TileMap.paintTilemap(g);

         for (int l1 = 0; l1 < vCharInMap.size(); l1++) {
            Char c0;
            if ((c0 = (Char)vCharInMap.elementAt(l1)).isMabuHold && TileMap.mapID == 128) {
               c0.paintHead(g, c0.cx, c0.cy, 0);
            }
         }

         if (Char.myCharz().isMabuHold && TileMap.mapID == 128) {
            Char.myCharz().paintHead(g, Char.myCharz().cx, Char.myCharz().cy, 0);
         }

         paintBgItem(g, 2);
         if (Char.myCharz().cmdMenu != null && GameCanvas.isTouch) {
            if (mScreen.keyTouch == 20) {
               g.drawImage(imgChat2, Char.myCharz().cmdMenu.x + cmx, Char.myCharz().cmdMenu.y + cmy, 3);
            } else {
               g.drawImage(imgChat, Char.myCharz().cmdMenu.x + cmx, Char.myCharz().cmdMenu.y + cmy, 3);
            }
         }

         BackgroudEffect.paintBehindTile(g);
         EffectManager.lowEffects.paintAll(g);

         for (int i2 = 0; i2 < Effect2.vEffectFeet.size(); i2++) {
            ((Effect2)Effect2.vEffectFeet.elementAt(i2)).paint(g);
         }

         for (int j2 = 0; j2 < Teleport.vTeleport.size(); j2++) {
            ((Teleport)Teleport.vTeleport.elementAt(j2)).paintHole(g);
         }

         for (int k2 = 0; k2 < vNpc.size(); k2++) {
            Npc npc;
            if ((npc = (Npc)vNpc.elementAt(k2)).cHP > 0L) {
               npc.paintShadow(g);
            }
         }

         for (int l2 = 0; l2 < vNpc.size(); l2++) {
            ((Npc)vNpc.elementAt(l2)).paint(g);
         }

         g.translate(0, GameCanvas.transY);

         for (int i3 = 0; i3 < vCharInMap.size(); i3++) {
            Char c1 = null;

            try {
               c1 = (Char)vCharInMap.elementAt(i3);
            } catch (Exception exception5) {
            }

            if (c1 != null && (!GameCanvas.panel.isShow || !GameCanvas.panel.isTypeShop()) && c1.isShadown) {
               c1.paintShadow(g);
            }
         }

         Char.myCharz().paintShadow(g);
         EffecMn.paintLayer2(g);

         for (int j3 = 0; !HideObjects.hideMob && j3 < vMob.size(); j3++) {
            ((Mob)vMob.elementAt(j3)).paint(g);
         }

         for (int k3 = 0; k3 < Teleport.vTeleport.size(); k3++) {
            ((Teleport)Teleport.vTeleport.elementAt(k3)).paint(g);
         }

         for (int l3 = 0; l3 < vCharInMap.size(); l3++) {
            Char c2 = null;

            try {
               c2 = (Char)vCharInMap.elementAt(l3);
            } catch (Exception exception4) {
            }

            if (c2 != null && (!GameCanvas.panel.isShow || !GameCanvas.panel.isTypeShop())) {
               c2.paint(g);
            }
         }

         Char.myCharz().paint(g);
         if (Char.myCharz().skillPaint != null && Char.myCharz().skillInfoPaint() != null && Char.myCharz().indexSkill < Char.myCharz().skillInfoPaint().length
            )
          {
            Char.myCharz().paintCharWithSkill(g);
            Char.myCharz().paintMount(g);
         }

         for (int i4 = 0; i4 < vCharInMap.size(); i4++) {
            Char c3 = null;

            try {
               c3 = (Char)vCharInMap.elementAt(i4);
            } catch (Exception exception3) {
            }

            if (c3 != null
               && (!GameCanvas.panel.isShow || !GameCanvas.panel.isTypeShop())
               && c3.skillPaint != null
               && c3.skillInfoPaint() != null
               && c3.indexSkill < c3.skillInfoPaint().length) {
               c3.paintCharWithSkill(g);
               c3.paintMount(g);
            }
         }

         for (int j4 = 0; !HideObjects.hideItem && j4 < vItemMap.size(); j4++) {
            ((ItemMap)vItemMap.elementAt(j4)).paint(g);
         }

         g.translate(0, -GameCanvas.transY);
         mGraphics mgraphics = g;

         for (int k4 = 0; k4 < 2; k4++) {
            if (splashState[k4] != -1) {
               if (splashDir[k4] == 1) {
                  mgraphics.drawImage(imgSplash[splashF[k4]], splashX[k4], splashY[k4], 3);
               } else {
                  mgraphics.drawRegion(
                     imgSplash[splashF[k4]],
                     0,
                     0,
                     mGraphics.getImageWidth(imgSplash[splashF[k4]]),
                     mGraphics.getImageHeight(imgSplash[splashF[k4]]),
                     2,
                     splashX[k4],
                     splashY[k4],
                     3
                  );
               }
            }
         }

         mgraphics = g;

         for (int l4 = 0; l4 < Effect2.vEffect2.size(); l4++) {
            Effect2 effect2;
            if ((effect2 = (Effect2)Effect2.vEffect2.elementAt(l4)) != null && !(effect2 instanceof ChatPopup)) {
               effect2.paint(mgraphics);
            }
         }

         if (!GameCanvas.lowGraphic) {
            for (int i5 = 0; i5 < Effect2.vAnimateEffect.size(); i5++) {
               ((Effect2)Effect2.vAnimateEffect.elementAt(i5)).paint(mgraphics);
            }
         }

         for (int j5 = 0; j5 < Effect2.vEffect2Outside.size(); j5++) {
            ((Effect2)Effect2.vEffect2Outside.elementAt(j5)).paint(mgraphics);
         }

         paintBgItem(g, 3);

         for (int k5 = 0; k5 < vNpc.size(); k5++) {
            ((Npc)vNpc.elementAt(k5)).paintOverlay(g);
         }

         if (!ReduceGraphics.enabled) {
            EffecMn.paintLayer3(g);
         }

         for (int l5 = 0; l5 < vNpc.size(); l5++) {
            Npc npc1;
            if ((npc1 = (Npc)vNpc.elementAt(l5)) != null && npc1.chatInfo != null) {
               npc1.chatInfo.paint(g, npc1.cx, npc1.cy - npc1.ch - GameCanvas.transY, npc1.cdir);
            }
         }

         for (int i6 = 0; i6 < vCharInMap.size(); i6++) {
            Char c4 = null;

            try {
               c4 = (Char)vCharInMap.elementAt(i6);
            } catch (Exception exception2) {
            }

            if (c4 != null && c4.chatInfo != null) {
               c4.chatInfo.paint(g, c4.cx, c4.cy - c4.ch, c4.cdir);
            }
         }

         if (Char.myCharz().chatInfo != null) {
            Char.myCharz().chatInfo.paint(g, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch, Char.myCharz().cdir);
         }

         if (!ReduceGraphics.enabled) {
            EffectManager.mid2Effects.paintAll(g);
         }

         if (!ReduceGraphics.enabled) {
            EffectManager.midEffects.paintAll(g);
         }

         if (!ReduceGraphics.enabled) {
            BackgroudEffect.paintFront(g);
         }

         for (int j6 = 0; !ReduceGraphics.enabled && j6 < TileMap.vCurrItem.size(); j6++) {
            BgItem bgitem;
            if ((bgitem = (BgItem)TileMap.vCurrItem.elementAt(j6)).idImage != -1 && bgitem.layer > 3) {
               bgitem.paint(g);
            }
         }

         PopUp.paintAll(g);
         if (TileMap.mapID == 120) {
            if (this.percentMabu != 100) {
               int k6 = this.percentMabu * mGraphics.getImageWidth(imgHPLost) / 100;
               g.drawImage(imgHPLost, TileMap.pxw / 2 - mGraphics.getImageWidth(imgHPLost) / 2, 220, 0);
               g.setClip(TileMap.pxw / 2 - mGraphics.getImageWidth(imgHPLost) / 2, 220, k6, 10);
               g.drawImage(imgHP, TileMap.pxw / 2 - mGraphics.getImageWidth(imgHPLost) / 2, 220, 0);
               g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
            }

            if (this.mabuEff) {
               this.tMabuEff++;
               if (GameCanvas.gameTick % 3 == 0) {
                  EffecMn.addEff(new Effect(19, Res.random(TileMap.pxw / 2 - 50, TileMap.pxw / 2 + 50), 340, 2, 1, -1));
               }

               if (GameCanvas.gameTick % 15 == 0) {
                  EffecMn.addEff(new Effect(18, Res.random(TileMap.pxw / 2 - 5, TileMap.pxw / 2 + 5), Res.random(300, 320), 2, 1, -1));
               }

               if (this.tMabuEff == 100) {
                  this.activeSuperPower(TileMap.pxw / 2, 300);
               }

               if (this.tMabuEff == 110) {
                  this.tMabuEff = 0;
                  this.mabuEff = false;
               }
            }
         }

         BackgroudEffect.paintFog(g);
         boolean flag = true;

         for (int l6 = 0; l6 < BackgroudEffect.vBgEffect.size(); l6++) {
            if (((BackgroudEffect)BackgroudEffect.vBgEffect.elementAt(l6)).typeEff == 0) {
               flag = false;
               break;
            }
         }

         if (mGraphics.zoomLevel <= 1) {
            flag = false;
         }

         if (flag && !this.isRongThanXuatHien) {
            int i7;
            if ((i7 = TileMap.pxw / (mGraphics.getImageWidth(TileMap.imgLight) + 50)) <= 0) {
               i7 = 1;
            }

            if (TileMap.tileID != 28) {
               for (int j = 0; j < i7; j++) {
                  int k = 100 + j * (mGraphics.getImageWidth(TileMap.imgLight) + 50) - cmx / 2;
                  int l = mGraphics.getImageWidth(TileMap.imgLight);
                  if (k + l >= cmx && k <= cmx + GameCanvas.w && -20 + mGraphics.getImageHeight(TileMap.imgLight) >= cmy && -20 <= cmy + GameCanvas.h) {
                     g.drawImage(TileMap.imgLight, 100 + j * (mGraphics.getImageWidth(TileMap.imgLight) + 50) - cmx / 2, -20, 0);
                  }
               }
            }
         }

         mSystem.paintFlyText(g);
         mgraphics = g;

         try {
            byte b1;
            if (ChatPopup.currChatPopup == null && (b1 = getTaskNpcId()) != -1) {
               Npc npc2 = null;

               for (int k8 = 0; k8 < vNpc.size(); k8++) {
                  Npc npc3;
                  if ((npc3 = (Npc)vNpc.elementAt(k8)).template.npcTemplateId == b1) {
                     if (npc2 == null) {
                        npc2 = npc3;
                     } else if (Res.abs(npc3.cx - Char.myCharz().cx) < Res.abs(npc2.cx - Char.myCharz().cx)) {
                        npc2 = npc3;
                     }
                  }
               }

               if (npc2 != null
                  && npc2.statusMe != 15
                  && (npc2.cx <= cmx || npc2.cx >= cmx + gW || npc2.cy <= cmy || npc2.cy >= cmy + gH)
                  && GameCanvas.gameTick % 10 >= 5) {
                  int l8 = npc2.cx - Char.myCharz().cx;
                  int j10 = npc2.cy - Char.myCharz().cy;
                  int i1 = 0;
                  int j1 = 0;
                  byte b0 = 0;
                  if (l8 > 0 && j10 >= 0) {
                     if (Res.abs(l8) >= Res.abs(j10)) {
                        i1 = gW - 10;
                        j1 = gH / 2 + 30;
                        if (GameCanvas.isTouch) {
                           j1 = gH / 2 + 10;
                        }

                        b0 = 0;
                     } else {
                        i1 = gW / 2;
                        j1 = gH - 10;
                        b0 = 5;
                     }
                  } else if (l8 >= 0 && j10 < 0) {
                     if (Res.abs(l8) >= Res.abs(j10)) {
                        i1 = gW - 10;
                        j1 = gH / 2 + 30;
                        if (GameCanvas.isTouch) {
                           j1 = gH / 2 + 10;
                        }

                        b0 = 0;
                     } else {
                        i1 = gW / 2;
                        j1 = 10;
                        b0 = 6;
                     }
                  }

                  if (l8 < 0 && j10 >= 0) {
                     if (Res.abs(l8) >= Res.abs(j10)) {
                        b1 = 10;
                        j1 = gH / 2 + 30;
                        if (GameCanvas.isTouch) {
                           j1 = gH / 2 + 10;
                        }

                        b0 = 3;
                     } else {
                        i1 = gW / 2;
                        j1 = gH - 10;
                        b0 = 5;
                     }
                  } else if (l8 <= 0 && j10 < 0) {
                     if (Res.abs(l8) >= Res.abs(j10)) {
                        b1 = 10;
                        j1 = gH / 2 + 30;
                        if (GameCanvas.isTouch) {
                           j1 = gH / 2 + 10;
                        }

                        b0 = 3;
                     } else {
                        i1 = gW / 2;
                        j1 = 10;
                        b0 = 6;
                     }
                  }

                  resetTranslate(mgraphics);
                  mgraphics.drawRegion(arrow, 0, 0, 13, 16, b0, b1, j1, StaticObj.VCENTER_HCENTER);
               }
            }
         } catch (Exception exception6) {
         }

         if (!isPaintOther && isPaintRada == 1 && !GameCanvas.panel.isShow) {
            this.paintInfoBar(g);
            ModInfoOverlay.paintModInfo(g);
         }

         resetTranslate(g);
         mgraphics = g;
         g.setColor(8421504);
         g.fillRect(0, GameCanvas.h - 2, GameCanvas.w, 2);
         int j7 = (int)(Char.myCharz().cLevelPercent * GameCanvas.w / 10000L);
         g.setColor(16777215);
         g.fillRect(0, GameCanvas.h - 2, j7, 2);
         g.setColor(0);
         j7 = GameCanvas.w / 10;

         for (int k7 = 1; k7 < 10; k7++) {
            mgraphics.fillRect(k7 * j7, GameCanvas.h - 2, 1, 2);
         }

         if (!isPaintOther) {
            g.translate(-g.getTranslateX(), -g.getTranslateY());
            if ((TileMap.mapID == 128 || TileMap.mapID == 127) && mabuHpBar != 0) {
               g.setColor(0);
               g.fillRect(3, 88, 54, 8);
               g.setColor(16711680);
               g.setClip(5, 90, mabuHpBar, 4);
               g.fillRect(5, 90, 50, 4);
               g.setClip(0, 0, 3000, 3000);
               mFont.tahoma_7b_white.drawString(g, "Mabu", 30, 98, 2, mFont.tahoma_7b_dark);
            }

            if (Char.myCharz().isFusion) {
               Char.myCharz().tFusion++;
               if (GameCanvas.gameTick % 3 == 0) {
                  g.setColor(16777215);
                  g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
               }

               if (Char.myCharz().tFusion >= 100) {
                  Char.myCharz().removeFusion();
               }
            }

            for (int l7 = 0; l7 < vCharInMap.size(); l7++) {
               Char c5 = null;

               try {
                  c5 = (Char)vCharInMap.elementAt(l7);
               } catch (Exception exception1) {
               }

               if (c5 != null && c5.isFusion && Char.isCharInScreen(c5)) {
                  c5.tFusion++;
                  if (GameCanvas.gameTick % 3 == 0) {
                     g.setColor(16777215);
                     g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
                  }

                  if (c5.tFusion >= 100) {
                     c5.removeFusion();
                  }
               }
            }

            resetTranslate(g);
            this.paintTouchControl(g);
            resetTranslate(g);
            if (GameCanvas.isTouch && GameCanvas.isTouchControl && !this.isNotPaintTouchControl()) {
               resetTranslate(g);
               if (!TileMap.isOfflineMap() && !this.isVS()) {
                  if (mScreen.keyTouch == 15) {
                     g.drawImage(imgChat2, xC + 17, yC + 17, 3);
                  } else {
                     g.drawImage(imgChat, xC + 17, yC + 17, 3);
                  }
               }
            }

            resetTranslate(g);
            if (vChatVip.size() != 0 && isPaintChatVip) {
               g.setClip(0, GameCanvas.h - 13, GameCanvas.w, 15);
               g.fillRect(0, GameCanvas.h - 13, GameCanvas.w, 15, 0);
               String s = (String)vChatVip.elementAt(0);
               mFont.tahoma_7b_yellowSmall.drawString(g, s, this.chatVipX, GameCanvas.h - 12, 0);
            }

            if (!GameCanvas.panel.isShow
               && GameCanvas.currentDialog == null
               && ChatPopup.currChatPopup == null
               && ChatPopup.serverChatPopUp == null
               && GameCanvas.currentScreen.equals(instance)) {
               super.paint(g);
            }

            resetTranslate(g);
            int i8 = 100 + (Char.vItemTime.size() != 0 ? textTime.size() * 12 : 0);
            if (Char.myCharz().clan != null) {
               int i9 = 0;
               int k10 = 0;
               int l10 = (GameCanvas.h - 100 - 60) / 12;

               for (int j11 = 0; j11 < vCharInMap.size(); j11++) {
                  Char c6;
                  if ((c6 = (Char)vCharInMap.elementAt(j11)).clanID != -1 && c6.clanID == Char.myCharz().clan.ID) {
                     if (c6.isOutOfScreenX() && c6.cx < Char.myCharz().cx) {
                        int k1 = l10;
                        if (Char.vItemTime.size() != 0) {
                           k1 = l10 - textTime.size();
                        }

                        if (i9 <= k1) {
                           mFont.tahoma_7_green.drawString(g, c6.cName, 20, i8 - 12 + i9 * 12, 0, mFont.tahoma_7_grey);
                           c6.paintHp(g, 10, i8 + i9 * 12 - 5);
                           i9++;
                        }
                     } else if (c6.isOutOfScreenX() && c6.cx > Char.myCharz().cx && k10 <= l10) {
                        mFont.tahoma_7_green.drawString(g, c6.cName, GameCanvas.w - 25, i8 - 12 + k10 * 12, 1, mFont.tahoma_7_grey);
                        c6.paintHp(g, GameCanvas.w - 15, i8 + k10 * 12 - 5);
                        k10++;
                     }
                  }
               }
            }

            ChatTextField.gI().paint(g);
            if (isNewClanMessage && !GameCanvas.panel.isShow && GameCanvas.gameTick % 4 == 0) {
               g.drawImage(ItemMap.imageFlare, this.cmdMenu.x + 15, this.cmdMenu.y + 30, 33);
            }

            if (this.isSuperPower) {
               this.superPowerSpeed += 5;
               if (this.superPowerRadius >= 0) {
                  this.superPowerRadius = this.superPowerRadius + this.superPowerSpeed;
               }

               if (this.superPowerRadius < 0) {
                  this.superPowerRadius--;
                  if (this.superPowerRadius == -20) {
                     this.isSuperPower = false;
                     this.superPowerRadius = 0;
                     this.superPowerSpeed = 0;
                  }
               } else if ((this.xPower - this.superPowerRadius > 0 || this.superPowerRadius < TileMap.pxw) && this.superPowerRadius > 0) {
                  if (!HideObjects.hideBombQckk) {
                     g.setColor(16777215);
                     if (!GameCanvas.lowGraphic && mSystem.clientType != 3 && mSystem.clientType != 5) {
                        g.fillArg(
                           this.xPower - this.superPowerRadius,
                           this.yPower - this.superPowerRadius,
                           2 * this.superPowerRadius,
                           2 * this.superPowerRadius,
                           0,
                           360
                        );
                     } else {
                        g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
                     }
                  }
               } else {
                  this.superPowerRadius = -1;
               }
            }

            for (int j9 = 0; j9 < Char.vItemTime.size(); j9++) {
               ItemTime itemtime = (ItemTime)Char.vItemTime.elementAt(j9);
               int i11 = this.cmdMenu.x + 32 + j9 * 24;
               byte b2 = 55;
               int k11 = i11;
               ItemTime itemtime1 = itemtime;
               SmallImage.drawSmallImage(g, itemtime1.idIcon, k11, 55, 0, 3);
               String s1 = itemtime1.minute + "'";
               if (itemtime1.minute == 0) {
                  s1 = itemtime1.second + "s";
               }

               mFont.tahoma_7b_white.drawString(g, s1, k11, 70, 2, mFont.tahoma_7b_dark);
            }

            for (int k9 = 0; k9 < textTime.size(); k9++) {
               ((ItemTime)textTime.elementAt(k9))
                  .paintText(g, this.cmdMenu.x + (Char.vItemTime.size() != 0 ? 5 : 25), (Char.vItemTime.size() != 0 ? 90 : 45) + k9 * 12);
            }

            this.paintLuckyNumber(g);
            if (mResources.language == 1) {
               long l9 = mSystem.currentTimeMillis() - deltaTime;
               mFont mfont = mFont.tahoma_7b_white;
               Calendar calendar;
               (calendar = Calendar.getInstance()).setTime(new Date(l9 + 25200000L));
               i8 = calendar.get(11);
               int l11 = calendar.get(12);
               mfont.drawString(g, i8 + "h" + l11 + "m", 10, GameCanvas.h - 65, 0, mFont.tahoma_7b_dark);
            }

            if (!this.luckyRoundInfo.equals("")) {
               for (int i10 = 0; i10 < this.luckyRoundInfoLines.length; i10++) {
                  mFont.tahoma_7b_white.drawString(g, this.luckyRoundInfoLines[i10], 5, 85 + i10 * 18, 0, mFont.tahoma_7b_dark);
               }
            }
         }

         int j8 = GameCanvas.hw;
         if (GameCanvas.hw > 200) {
            j8 = 200;
         }

         paintPhuBanBar(g, 0 + GameCanvas.w / 2, 0, j8);
         EffectManager.hiEffects.paintAll(g);
         if (ctTimeEnd > mSystem.currentTimeMillis() && TileMap.mapID == 170 && isPaintCt && ctTeamTotal / 2 > 0) {
            try {
               this.paint_board_CT(g, 0 + GameCanvas.w / 2, 0);
            } catch (Exception exception) {
            }
         }

         if (TileMap.mapID == 172) {
            new StringBuffer(String.valueOf(mResources.wait)).append("  ").append(waitCount).append("/").append(waitMax).toString();
            mFont.tahoma_7b_dark.drawString(g, mResources.wait + "  " + waitCount + "/" + waitMax, GameCanvas.w - 10, 40, 1);
         }
      }
   }

   public final void onChatFromMe(String text, String to) {
      ChatTextField.gI().isShow = false;
      if (!ModSettingInput.handleInput(text)) {
         if (to.equals(mResources.chat_player)) {
            if (info2.playerID != Char.myCharz().charID) {
               Service.gI().chatPlayer(text, info2.playerID);
            }
         } else if (!text.equals("")) {
            if (text.equals("pingABCD")) {
               Service.gI().sendCheckController();
               Service.gI().sendCheckMap();
               isShowDebugInfo = !isShowDebugInfo;
            }

            if (text.equals("icon")) {
               Res.isIcon = !Res.isIcon;
            }

            if (text.equals("big")) {
               Res.isBig = !Res.isBig;
            }

            Service.gI().chat(text);
         }
      }
   }

   public static boolean isBagFull() {
      for (int i = Char.myCharz().arrItemBag.length - 1; i >= 0; i--) {
         if (Char.myCharz().arrItemBag[i] == null) {
            return false;
         }
      }

      return true;
   }

   public IMapObject findClickToItem(int px, int py) {
      IMapObject imapobject = null;
      int i = 0;
      MyVector[] amyvector = new MyVector[]{vMob, vNpc, vItemMap, vCharInMap};

      for (int j = 0; j < amyvector.length; j++) {
         for (int k = 0; k < amyvector[j].size(); k++) {
            IMapObject imapobject1;
            Mob mob;
            if (!(imapobject1 = (IMapObject)amyvector[j].elementAt(k)).isInvisible()
               && (!(imapobject1 instanceof Mob) || !(mob = (Mob)imapobject1).isMobMe || !mob.equals(Char.myCharz().mobMe))) {
               int l = imapobject1.getX();
               int i1 = imapobject1.getY();
               int j1 = imapobject1.getW();
               int k1 = imapobject1.getH();
               if (isPointInRect(px, py, l - j1 / 2 - 30, i1 - k1 - 30, j1 + 60, k1 + 60)) {
                  if (imapobject == null) {
                     imapobject = imapobject1;
                     i = Res.abs(px - l) + Res.abs(py - i1);
                     if (j == 1) {
                        return imapobject1;
                     }
                  } else if ((l = Res.abs(px - l) + Res.abs(py - i1)) < i) {
                     imapobject = imapobject1;
                     i = l;
                  }
               }
            }
         }
      }

      return imapobject;
   }

   public final boolean isRongThanMenu() {
      return this.isMeCallRongThan;
   }

   public final void startPvpCountdown() {
      this.curr = this.last = System.currentTimeMillis();
      this.secondVS = 180;
   }

   public void doubleClickToObj(IMapObject obj) {
      this.doDoubleClickToObj(obj);
   }

   public void paintInfoBar(mGraphics g) {
      if (!Char.isLoadingMap) {
         resetTranslate(g);
         if (TileMap.mapID == 130 && findCharVS1() != null && this.findCharVS2() != null) {
            g.translate(GameCanvas.w / 2 - 62, 0);
            this.paintImageBar(g, true, findCharVS1());
            g.translate(-(GameCanvas.w / 2 - 65), 0);
            this.paintImageBarRight(g, this.findCharVS2());
            findCharVS1().paintHead(g, 137, 25, 0);
            this.findCharVS2().paintHead(g, GameCanvas.w - 15 - 122, 25, 2);
         } else if (this.isVS() && Char.myCharz().charFocus != null) {
            g.translate(GameCanvas.w / 2 - 62, 0);
            this.paintImageBar(g, true, Char.myCharz().charFocus);
            g.translate(-(GameCanvas.w / 2 - 65), 0);
            this.paintImageBarRight(g, Char.myCharz());
            Char.myCharz().paintHead(g, 137, 25, 0);
            Char.myCharz().charFocus.paintHead(g, GameCanvas.w - 15 - 122, 25, 2);
         } else if (isShowPhuBanInfo() && GameCanvas.w <= 320) {
            Char c0 = Char.myCharz();
            boolean flag = true;
            flag = true;
            g.drawImage(imgKhung, 1, 1, 0);
            int j = imgPveHp.getWidth();
            int k = imgPveHp.getHeight() / 2;
            int l;
            if ((l = (int)(c0.cHP * j / c0.cHPFull)) <= 0) {
               l = 1;
            } else if (l > j) {
               l = j;
            }

            g.drawRegion(imgPveHp, 0, k, l, k, 0, 4, 20, 0);
            if ((l = (int)(c0.cMP * j / c0.cMPFull)) <= 0) {
               l = 1;
            } else if (l > j) {
               l = j;
            }

            g.drawRegion(imgPveHp, 0, 0, l, k, 0, 4, 26, 0);
            l = 1 + imgKhung.getWidth() / 2 + 1;
            mFont.tahoma_7_green2.drawString(g, c0.cName, l, 5, 2);
            if (c0.mobFocus != null) {
               if (c0.mobFocus.getTemplate() != null) {
                  mFont.tahoma_7_green2.drawString(g, c0.mobFocus.getTemplate().name, l, 33, 2);
               }
            } else if (c0.npcFocus != null) {
               mFont.tahoma_7_green2.drawString(g, c0.npcFocus.template.name, l, 33, 2);
            } else if (c0.charFocus != null) {
               mFont.tahoma_7_green2.drawString(g, c0.charFocus.cName, l, 33, 2);
            }
         } else {
            this.paintImageBar(g, true, Char.myCharz());
            if (Char.myCharz().isInEnterOfflinePoint() != null || Char.myCharz().isInEnterOnlinePoint() != null) {
               mFont.tahoma_7_green2.drawString(g, mResources.enter, this.imgScrW / 2, 8, 2);
            } else if (Char.myCharz().mobFocus != null) {
               if (Char.myCharz().mobFocus.getTemplate() != null) {
                  int i = this.imgScrW / 2;
                  mFont.tahoma_7_green2.drawString(g, Char.myCharz().mobFocus.getTemplate().name, i, 9, 2);
               }

               if (Char.myCharz().mobFocus.templateId != 0) {
                  mFont.tahoma_7_green2.drawString(g, NinjaUtil.getMoneys(Char.myCharz().mobFocus.hp), this.imgScrW / 2, 22, 2);
               }
            } else if (Char.myCharz().npcFocus != null) {
               int i1 = this.imgScrW / 2;
               mFont.tahoma_7_green2.drawString(g, Char.myCharz().npcFocus.template.name, i1, 9, 2);
               if (Char.myCharz().npcFocus.template.npcTemplateId == 4) {
                  mFont.tahoma_7_green2.drawString(g, gI().magicTree.currPeas + "/" + gI().magicTree.maxPeas, this.imgScrW / 2, 22, 2);
               }
            } else if (Char.myCharz().charFocus != null) {
               int j1 = this.imgScrW / 2;
               mFont.tahoma_7_green2.drawString(g, Char.myCharz().charFocus.cName, j1, 9, 2);
               mFont.tahoma_7_green2.drawString(g, NinjaUtil.getMoneys(Char.myCharz().charFocus.cHP), this.imgScrW / 2, 22, 2);
            } else {
               int k1 = this.imgScrW / 2;
               mFont.tahoma_7_green2.drawString(g, Char.myCharz().cName, k1, 9, 2);
               mFont.tahoma_7_green2.drawString(g, NinjaUtil.getMoneys(Char.myCharz().cPower), this.imgScrW / 2, 22, 2);
            }
         }

         g.translate(-g.getTranslateX(), -g.getTranslateY());
         if (this.isVS() && this.secondVS > 0) {
            this.curr = System.currentTimeMillis();
            if (this.curr - this.last >= 1000L) {
               this.last = System.currentTimeMillis();
               this.secondVS--;
            }

            mFont.tahoma_7b_white.drawString(g, String.valueOf(this.secondVS), GameCanvas.w / 2, 13, 2, mFont.tahoma_7b_dark);
         }

         if (this.flareFindFocus) {
            g.drawImage(ItemMap.imageFlare, 40, 35, 33);
            this.flareTime--;
            if (this.flareTime < 0) {
               this.flareTime = 0;
               this.flareFindFocus = false;
            }
         }
      }
   }

   public static void addEffectEnd(int type, int subtype, int typePaint, int x, int y, int levelPaint, int dir, short timeRemove, Point[] listObj) {
      addEffList(new Effect_End(type, subtype, typePaint, x, y, levelPaint, dir, timeRemove, listObj));
   }

   public static void clearGameScr() {
      instance = null;
   }

   public void doUseHP() {
      long i;
      if (!Char.myCharz().stone && !Char.myCharz().blindEff && Char.myCharz().holdEffID <= 0 && (i = System.currentTimeMillis()) - this.lastUsePotion >= 10000L
         )
       {
         if (!Char.myCharz().useBeanFromBag()) {
            info1.addInfo(mResources.outOfMagicBean, 0);
         } else {
            ServerEffect.addServerEffect(11, Char.myCharz(), 5);
            ServerEffect.addServerEffect(104, Char.myCharz(), 4);
            this.lastUsePotion = i;
            SoundMn.gI();
         }
      }
   }

   public final void hideRongThanEff() {
      this.activeRongThan = false;
      this.isUseFreez = true;
      this.isMeCallRongThan = false;
   }

   public void paintLuckyNumber(mGraphics g) {
      if (this.luckyRollTimer != 0) {
         String s = "";

         for (int i = 0; i < this.luckyNumbers.length; i++) {
            s = s + this.luckyDisplayDigits[i] + " ";
         }

         PopUp.paintPopUp(g, 20, 45, 95, 35, 16777215, false);
         mFont.tahoma_7b_dark.drawString(g, mResources.luckyNumber, 68, 50, 2);
         mFont.tahoma_7b_dark.drawString(g, s, 68, 65, 2);
      }
   }

   public final void loadGameScr() {
      if (imgSplash == null) {
         imgSplash = new Image[3];

         for (int i = 0; i < 3; i++) {
            imgSplash[i] = mSystem.load("/e/sp" + i + ".png");
         }
      }

      splashX = new int[2];
      splashY = new int[2];
      splashState = new int[2];
      splashF = new int[2];
      splashDir = new int[2];
      splashState[0] = splashState[1] = -1;
      this.imgScrW = 84;
      hpBarW = 66L;
      mpBarW = 59;
      spBarW = 61;
   }

   public static void addEffectEnd_Target(int type, int subtype, int typePaint, Char charUse, Point target, int levelPaint, short timeRemove, short range) {
      addEffList(new Effect_End(type, subtype, typePaint, charUse.clone(), target, levelPaint, timeRemove, range));
   }

   public static void sortSkill() {
      for (int i = 0; i < Char.myCharz().vSkillFight.size() - 1; i++) {
         Skill skill = (Skill)Char.myCharz().vSkillFight.elementAt(i);

         for (int j = i + 1; j < Char.myCharz().vSkillFight.size(); j++) {
            Skill skill1;
            if ((skill1 = (Skill)Char.myCharz().vSkillFight.elementAt(j)).template.id < skill.template.id) {
               Skill skill2 = skill;
               skill = skill1;
               Char.myCharz().vSkillFight.setElementAt(skill1, i);
               Char.myCharz().vSkillFight.setElementAt(skill2, j);
            }
         }
      }
   }

   public final void openUIZone(Message message) {
      InfoDlg.hide();

      try {
         this.zones = new int[message.reader().readByte()];
         this.pts = new int[this.zones.length];
         this.numPlayer = new int[this.zones.length];
         this.maxPlayer = new int[this.zones.length];
         this.rank1 = new int[this.zones.length];
         this.rankName1 = new String[this.zones.length];
         this.rank2 = new int[this.zones.length];
         this.rankName2 = new String[this.zones.length];

         for (int i = 0; i < this.zones.length; i++) {
            this.zones[i] = message.reader().readByte();
            this.pts[i] = message.reader().readByte();
            this.numPlayer[i] = message.reader().readByte();
            this.maxPlayer[i] = message.reader().readByte();
            if (message.reader().readByte() == 1) {
               this.rankName1[i] = message.reader().readUTF();
               this.rank1[i] = message.reader().readInt();
               this.rankName2[i] = message.reader().readUTF();
               this.rank2[i] = message.reader().readInt();
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void doSetKeySkill(SkillTemplate skillTemplate) {
      Res.outz("DO SET KEY SKILL");
      Skill skill = Char.myCharz().getSkill(skillTemplate);
      String[] astring = TField.isQwerty ? mResources.assignKeyQwerty : mResources.assignKeyNumpad;
      MyVector myvector = new MyVector("");
      int i = GameCanvas.isTouch ? 10 : 5;
      if (i > keySkill.length) {
         i = keySkill.length;
      }

      for (int j = 0; j < i; j++) {
         Object[] aobject;
         (aobject = new Object[2])[0] = skill;
         aobject[1] = String.valueOf(j);
         myvector.addElement(new Command(astring[j], 11121, aobject));
      }

      GameCanvas.menu.startAt(myvector);
   }

   public final void showPvpInvite(int charId, String content, byte inviteType) {
      Char c0;
      if ((c0 = findCharInMap(charId)) != null) {
         if (inviteType == 3) {
            this.startYesNoPopUp(content, new Command(mResources.OK, 2000, c0), new Command(mResources.CLOSE, 2009, c0));
         }

         if (inviteType == 4) {
            this.startYesNoPopUp(content, new Command(mResources.OK, 2005, c0), new Command(mResources.CLOSE, 2009, c0));
         }
      }
   }

   public static int getTaskMapId() {
      int i;
      if (Char.myCharz().taskMaint == null) {
         i = -1;
      } else {
         i = mapTasks[Char.myCharz().taskMaint.index];
      }

      return i;
   }

   public static void resetAllvector() {
      Teleport.vTeleport.removeAllElements();
      vCharInMap.removeAllElements();
      vItemMap.removeAllElements();
      Effect2.vEffect2.removeAllElements();
      Effect2.vAnimateEffect.removeAllElements();
      Effect2.vEffect2Outside.removeAllElements();
      Effect2.vEffectFeet.removeAllElements();
      Effect2.vEffect3.removeAllElements();
      vMobAttack.removeAllElements();
      vMob.removeAllElements();
      vNpc.removeAllElements();
      Char.myCharz().vMovePoints.removeAllElements();
   }

   public static final void loadCamera(int x, int y) {
      gW = GameCanvas.w;
      cmdBarH = 39;
      gH = GameCanvas.h;
      if ((csPadMaxH = GameCanvas.h / 6) < 48) {
         csPadMaxH = 48;
      }

      gW2 = gW >> 1;
      gH2 = gH >> 1;
      gW23 = gH - 120;
      gH23 = (gH << 1) / 3;
      gW6 = gW / 6;
      gssw = gW / TileMap.size + 2;
      gssh = gH / TileMap.size + 2;
      if (gW % 24 != 0) {
         gssw++;
      }

      cmxLim = (TileMap.tmw - 1) * TileMap.size - gW;
      cmyLim = (TileMap.tmh - 1) * TileMap.size - gH;
      if (x == -1 && y == -1) {
         cmx = cmtoX = Char.myCharz().cx - gW2 + gW6 * Char.myCharz().cdir;
         cmy = cmtoY = Char.myCharz().cy - gH23 - 1;
      } else {
         cmx = cmtoX = x - gW23 + gW6 * Char.myCharz().cdir;
         cmy = cmtoY = y - gH23 - 1;
      }

      if (cmx < 24) {
         cmtoX = 24;
         cmx = 24;
      }

      if (cmx > cmxLim) {
         cmx = cmtoX = cmxLim;
      }

      if (cmy < 0) {
         cmtoY = 0;
         cmy = 0;
      }

      if (cmy > cmyLim) {
         cmy = cmtoY = cmyLim;
      }

      if ((gssx = cmx / TileMap.size - 1) < 0) {
         gssx = 0;
      }

      gssy = cmy / TileMap.size;
      gssxe = gssx + gssw;
      gssye = gssy + gssh;
      if (gssy < 0) {
         gssy = 0;
      }

      if (gssye > TileMap.tmh - 1) {
         gssye = TileMap.tmh - 1;
      }

      if ((TileMap.countx = gssxe - gssx << 2) > TileMap.tmw) {
         TileMap.countx = TileMap.tmw;
      }

      if ((TileMap.county = gssye - gssy << 2) > TileMap.tmh) {
         TileMap.county = TileMap.tmh;
      }

      if ((TileMap.gssx = (Char.myCharz().cx - 2 * gW) / TileMap.size) < 0) {
         TileMap.gssx = 0;
      }

      if ((TileMap.gssxe = TileMap.gssx + TileMap.countx) > TileMap.tmw) {
         TileMap.gssxe = TileMap.tmw;
      }

      if ((TileMap.gssy = (Char.myCharz().cy - 2 * gH) / TileMap.size) < 0) {
         TileMap.gssy = 0;
      }

      if ((TileMap.gssye = TileMap.gssy + TileMap.county) > TileMap.tmh) {
         TileMap.gssye = TileMap.tmh;
      }

      ChatTextField.gI().parentScreen = instance;
      ChatTextField.gI().tfChat.y = GameCanvas.h - 35 - ChatTextField.gI().tfChat.height;
      ChatTextField.gI().initChatTextField();
      if (GameCanvas.isTouch) {
         yTouchBar = gH - 88;
         xC = gW - 40;
         yC = 2;
         if (GameCanvas.w <= 240) {
            xC = gW - 35;
            yC = 5;
         }

         xF = gW - 55;
         yF = yTouchBar + 35;
         xTG = gW - 37;
         yTG = yTouchBar - 1;
         if (GameCanvas.w >= 450) {
            yTG -= 12;
            yHP -= 7;
            xF -= 10;
            yF -= 5;
            xTG -= 10;
         }
      }

      setSkillBarPostion();
      disXC = GameCanvas.w > 200 ? 40 : 30;
      Panel panel;
      boolean flag;
      if (Rms.loadRMSInt("viewchat") == -1) {
         panel = GameCanvas.panel;
         flag = true;
      } else {
         panel = GameCanvas.panel;
         flag = Rms.loadRMSInt("viewchat") == 1;
      }

      panel.isViewChatServer = flag;
   }

   public final void actionPerform(int idAction, Object p) {
      Res.outz("PERFORM WITH ID = " + idAction);
      switch (idAction) {
         case 1:
            GameCanvas.endDlg();
            return;
         case 2:
            GameCanvas.menu.showMenu = false;
            return;
         case 2000:
            this.popUpYesNo = null;
            if ((Char)p == null) {
               Service.gI().player_vs_player((byte)1, (byte)3, -1);
               return;
            }

            Service.gI().player_vs_player((byte)1, (byte)3, ((Char)p).charID);
            Service.gI().charMove();
            return;
         case 2001:
            GameCanvas.endDlg();
            return;
         case 2003:
            GameCanvas.endDlg();
            InfoDlg.showWait();
            Service.gI().player_vs_player((byte)0, (byte)3, Char.myCharz().charFocus.charID);
            return;
         case 2004:
            GameCanvas.endDlg();
            Service.gI().player_vs_player((byte)0, (byte)4, Char.myCharz().charFocus.charID);
            return;
         case 2005:
            GameCanvas.endDlg();
            this.popUpYesNo = null;
            if ((Char)p == null) {
               Service.gI().player_vs_player((byte)1, (byte)4, -1);
               return;
            }

            Service.gI().player_vs_player((byte)1, (byte)4, ((Char)p).charID);
            return;
         case 2006:
            GameCanvas.endDlg();
            Service.gI().player_vs_player((byte)2, (byte)4, Char.myCharz().charFocus.charID);
            return;
         case 2007:
            GameCanvas.endDlg();
         case 12006:
            TaiptMidlet.instance.exit();
            break;
         case 2009:
            this.popUpYesNo = null;
            return;
         case 8002:
            this.doFire(false, true);
            GameCanvas.clearKeyHold();
            GameCanvas.clearKeyPressed();
            return;
         case 11000:
            GameCanvas.panel.setTypeMain();
            GameCanvas.panel.show();
            return;
         case 11001:
            Char.myCharz().findNextFocusByKey();
            return;
         case 11002:
            GameCanvas.panel.hide();
            return;
         case 11038:
            MyVector myvector;
            (myvector = new MyVector("")).addElement(new Command(mResources.deadOptions[1], 110381));
            myvector.addElement(new Command(mResources.deadOptions[2], 110382));
            myvector.addElement(new Command(mResources.deadOptions[3], 110383));
            GameCanvas.menu.startAt(myvector);
            return;
         case 11057:
            Effect2.vEffect2Outside.removeAllElements();
            Effect2.vEffect2.removeAllElements();
            Npc npc;
            if ((npc = (Npc)p).idItem == 0) {
               Service.gI().confirmMenu((short)npc.template.npcTemplateId, (byte)GameCanvas.menu.menuSelectedItem);
               return;
            }

            if (GameCanvas.menu.menuSelectedItem == 0) {
               Service.gI().pickItem(npc.idItem);
               return;
            }
            break;
         case 11059:
            Skill skill = onScreenSkill[this.selectedIndexSkill];
            this.doUseSkill(skill, false);
            super.center = null;
            return;
         case 11067:
            if (TileMap.zoneID != 0) {
               Service.gI().requestChangeZone(0);
               InfoDlg.showWait();
               return;
            }

            info1.addInfo(mResources.alreadyInZone, 0);
            return;
         case 11111:
            if (Char.myCharz().charFocus == null) {
               return;
            }

            InfoDlg.showWait();
            if (GameCanvas.panel.vPlayerMenu.size() <= 0) {
               Char.myCharz();
               this.addCharFocusMenu();
            }

            GameCanvas.panel.setTypePlayerMenu(Char.myCharz().charFocus);
            GameCanvas.panel.show();
            Service.gI().getPlayerMenu(Char.myCharz().charFocus.charID);
            Service.gI().requestPlayerInfo(Char.myCharz().charFocus.charID);
            return;
         case 11112:
            Char c0 = (Char)p;
            Service.gI().friend((byte)1, c0.charID);
            return;
         case 11113:
            Char c1;
            if ((c1 = (Char)p) != null) {
               Service.gI().giaodich((byte)0, c1.charID, (byte)-1, -1);
               return;
            }
            break;
         case 11114:
            this.popUpYesNo = null;
            Char c2;
            if ((c2 = (Char)p) == null) {
               return;
            }

            Service.gI().giaodich((byte)1, c2.charID, (byte)-1, -1);
            return;
         case 11115:
            if (Char.myCharz().charFocus == null) {
               return;
            }

            InfoDlg.showWait();
            Service.gI().playerMenuAction(Char.myCharz().charFocus.charID, (short)Char.myCharz().charFocus.menuSelect);
            return;
         case 11120:
            Object[] aobject;
            Skill skill1 = (Skill)(aobject = (Object[])p)[0];
            int i = Integer.parseInt((String)aobject[1]);

            for (int k = 0; k < onScreenSkill.length; k++) {
               if (onScreenSkill[k] == skill1) {
                  onScreenSkill[k] = null;
               }
            }

            onScreenSkill[i] = skill1;
            sendOnScreenSkill();
            return;
         case 11121:
            Object[] aobject1;
            Skill skill2 = (Skill)(aobject1 = (Object[])p)[0];
            int j = Integer.parseInt((String)aobject1[1]);

            for (int l = 0; l < keySkill.length; l++) {
               if (keySkill[l] == skill2) {
                  keySkill[l] = null;
               }
            }

            keySkill[j] = skill2;
            sendKeySkill();
            return;
         case 12000:
            Service.gI().getClan((byte)1, -1, (String)null);
            return;
         case 12001:
            GameCanvas.endDlg();
            return;
         case 12002:
            GameCanvas.endDlg();
            ClanObject clanobject = (ClanObject)p;
            Service.gI().clanInvite((byte)1, -1, clanobject.clanID, clanobject.code);
            this.popUpYesNo = null;
            return;
         case 12003:
            ClanObject clanobject1 = (ClanObject)p;
            GameCanvas.endDlg();
            Service.gI().clanInvite((byte)2, -1, clanobject1.clanID, clanobject1.code);
            this.popUpYesNo = null;
            return;
         case 12004:
            Skill skill3 = (Skill)p;
            this.doUseSkill(skill3, true);
            Char.myCharz();
            return;
         case 12005:
            if (GameCanvas.serverScr == null) {
               GameCanvas.serverScr = new ServerScr();
            }

            GameCanvas.serverScr.switchToMe();
            GameCanvas.endDlg();
            return;
         case 110001:
            GameCanvas.panel.setTypeMain();
            GameCanvas.panel.show();
            return;
         case 110004:
            GameCanvas.menu.showMenu = false;
            return;
         case 110382:
            Service.gI().returnTownFromDead();
            return;
         case 110383:
            Service.gI().wakeUpFromDead();
            return;
         case 110391:
            Service.gI().clanInvite((byte)0, Char.myCharz().charFocus.charID, -1, -1);
            return;
         case 888351:
            Service.gI().petStatus((byte)5);
            GameCanvas.endDlg();
            return;
      }
   }

   public static boolean isShowPhuBanInfo() {
      return TileMap.isPhuBanMap() && infoPhuBan.typePB == 0;
   }

   public void useHP() {
      this.doUseHP();
   }

   public final void onOSkill(byte[] oSkillID) {
      Res.outz("GET ONSCREENSKILL!");
      onScreenSkill = new Skill[10];
      if (oSkillID == null) {
         Res.outz("null");
         Res.outz("LOAD DEFAULT ONSCREEN SKILL");

         for (int i = 0; i < onScreenSkill.length && i < Char.myCharz().vSkillFight.size(); i++) {
            Skill skill = (Skill)Char.myCharz().vSkillFight.elementAt(i);
            onScreenSkill[i] = skill;
         }

         sendOnScreenSkill();
      } else {
         for (int j = 0; j < oSkillID.length; j++) {
            for (int k = 0; k < Char.myCharz().vSkillFight.size(); k++) {
               Skill skill1;
               if ((skill1 = (Skill)Char.myCharz().vSkillFight.elementAt(k)).template.id == oSkillID[j]) {
                  onScreenSkill[j] = skill1;
                  break;
               }
            }
         }
      }
   }

   public static void addEffList(Effect_End effect) {
      if (effect.levelPaint == 0) {
         EffectManager.addHiEffect(effect);
      } else if (effect.levelPaint == 1) {
         EffectManager.addMidEffect(effect);
      } else if (effect.levelPaint == 2) {
         EffectManager.addMid2Effect(effect);
      } else {
         EffectManager.addLowEffect(effect);
      }
   }

   public void paintTouchControl(mGraphics g) {
      if (this.mobCapcha != null) {
         mGraphics mgraphics = g;
         GameScr gamescr = this;
         MobCapcha.paint(g, Char.myCharz().cx, Char.myCharz().cy);
         g.translate(-g.getTranslateX(), -g.getTranslateY());
         if (!GameCanvas.menu.showMenu && !GameCanvas.panel.isShow && ChatPopup.currChatPopup == null && GameCanvas.isTouch) {
            for (int i = 0; i < gamescr.capchaKeys.length(); i++) {
               int j = (GameCanvas.w - gamescr.capchaKeys.length() * disXC) / 2 + i * disXC + disXC / 2;
               if (gamescr.keyCapcha[i] == -1) {
                  mgraphics.drawImage(imgNut, j, GameCanvas.h - 25, 3);
                  mFont.tahoma_7b_dark.drawString(mgraphics, String.valueOf(gamescr.capchaKeys.charAt(i)), j, GameCanvas.h - 30, 2);
               } else {
                  mgraphics.drawImage(imgNutF, j, GameCanvas.h - 25, 3);
                  mFont.tahoma_7b_green2.drawString(mgraphics, String.valueOf(gamescr.capchaKeys.charAt(i)), j, GameCanvas.h - 30, 2);
               }
            }
         }
      } else if (GameCanvas.currentDialog == null
         && ChatPopup.currChatPopup == null
         && !GameCanvas.menu.showMenu
         && !GameCanvas.panel.isShow
         && Char.myCharz().taskMaint.taskId != 0
         && !ChatTextField.gI().isShow
         && GameCanvas.currentScreen != MoneyCharge.instance) {
         long j2 = mSystem.currentTimeMillis() - this.lastUsePotion;
         int k2 = 0;
         if (j2 < 10000L) {
            k2 = (int)(j2 * 20L / 10000L);
         }

         if (!GameCanvas.isTouch) {
            g.drawImage(mScreen.keyTouch == 10 ? imgSkill2 : imgSkill, xSkill + xHP - 1, yHP - 1, 0);
            SmallImage.drawSmallImage(g, 542, xSkill + xHP + 3, yHP + 3, 0, 0);
            mFont.number_gray.drawString(g, "" + hpPotion, xSkill + xHP + 22, yHP + 15, 1);
            if (j2 < 10000L) {
               g.setColor(2721889);
               k2 = (int)(j2 * 20L / 10000L);
               g.fillRect(xSkill + xHP + 3, yHP + 3 + k2, 20, 20 - k2);
            }
         } else if (Char.myCharz().statusMe != 14) {
            if (gamePad.isSmallGamePad) {
               if (isAnalog != 1) {
                  g.setColor(9670800);
                  g.fillRect(xHP + 9, yHP + 10 + 10, 22, 20);
                  g.setColor(16777215);
                  g.fillRect(xHP + 9, yHP + 10 + (k2 != 0 ? 20 - k2 : 0) + 10, 22, k2 != 0 ? k2 : 20);
                  g.drawImage(mScreen.keyTouch == 10 ? fd_Image_3 : imgPea0, xHP, yHP + 10, 0);
                  mFont.tahoma_7_red.drawString(g, "" + hpPotion, xHP + 20, yHP + 15 + 10, 2);
                  if (isBag30Usable) {
                     g.drawImage(mScreen.keyTouch == 14 ? imgPeaAlt1 : imgPeaAlt0, xHP + 5, yHP - 6 - 40 + 10, 0);
                  } else if (hasCapsuleSpecial) {
                     g.drawImage(mScreen.keyTouch == 14 ? imgNut : imgNutF, xHP + 5, yHP - 6 - 40 + 10, 0);
                     SmallImage.drawSmallImage(g, 1088, xHP - 7 + 5, yHP - 6 - 40 - 7 + 10, 0, 0);
                  } else if (hasCapsuleNormal) {
                     g.drawImage(mScreen.keyTouch == 14 ? imgNut : imgNutF, xHP + 5, yHP - 6 - 40 + 10, 0);
                     SmallImage.drawSmallImage(g, 1087, xHP - 7 + 5, yHP - 6 - 40 - 7 + 10, 0, 0);
                  }
               } else if (isAnalog == 1) {
                  g.drawImage(mScreen.keyTouch == 10 ? imgSkill2 : imgSkill, xSkill + xHP - 1, yHP - 1 + 10, 0);
                  SmallImage.drawSmallImage(g, 542, xSkill + xHP + 3, yHP + 3 + 10, 0, 0);
                  mFont.number_gray.drawString(g, "" + hpPotion, xSkill + xHP + 22, yHP + 13 + 10, 1);
                  if (j2 < 10000L) {
                     g.setColor(2721889);
                     k2 = (int)(j2 * 20L / 10000L);
                     g.fillRect(xSkill + xHP + 3, yHP + 3 + k2 + 10, 20, 20 - k2);
                  }

                  if (isBag30Usable) {
                     g.drawImage(mScreen.keyTouch == 14 ? imgPeaAlt3 : imgPeaAlt2, xHP + 20 + 5, yHP + 20 - 6 - 40 + 10, 3);
                  } else if (hasCapsuleSpecial) {
                     g.drawImage(mScreen.keyTouch == 14 ? imgNutF : imgNut, xHP + 20 + 5, yHP + 20 - 6 - 40 + 10, 3);
                     SmallImage.drawSmallImage(g, 1088, xHP + 20 - 7 + 5, yHP + 20 - 6 - 40 - 7 + 10, 0, 0);
                  } else if (hasCapsuleNormal) {
                     g.drawImage(mScreen.keyTouch == 14 ? imgNutF : imgNut, xHP + 20 + 5, yHP + 20 - 6 - 40 + 10, 3);
                     SmallImage.drawSmallImage(g, 1087, xHP + 20 - 7 + 5, yHP + 20 - 6 - 40 - 7 + 10, 0, 0);
                  }
               }
            } else if (isAnalog != 1) {
               g.setColor(9670800);
               g.fillRect(xHP + 9, yHP + 10 - 6, 22, 20);
               g.setColor(16777215);
               g.fillRect(xHP + 9, yHP + 10 + (k2 != 0 ? 20 - k2 : 0) - 6, 22, k2 != 0 ? k2 : 20);
               g.drawImage(mScreen.keyTouch == 10 ? fd_Image_3 : imgPea0, xHP, yHP - 6, 0);
               mFont.tahoma_7_red.drawString(g, "" + hpPotion, xHP + 20, yHP + 15 - 6, 2);
               if (isBag30Usable) {
                  g.drawImage(mScreen.keyTouch == 14 ? imgPeaAlt1 : imgPeaAlt0, xHP, yHP - 6 - 40, 0);
               } else if (hasCapsuleSpecial) {
                  g.drawImage(mScreen.keyTouch == 14 ? imgNutF : imgNut, xHP + 20, yHP + 20 - 6 - 40, 3);
                  SmallImage.drawSmallImage(g, 1088, xHP + 20 - 7, yHP + 20 - 6 - 40 - 7, 0, 0);
               } else if (hasCapsuleNormal) {
                  g.drawImage(mScreen.keyTouch == 14 ? imgNutF : imgNut, xHP + 20, yHP + 20 - 6 - 40, 3);
                  SmallImage.drawSmallImage(g, 1087, xHP + 20 - 7, yHP + 20 - 6 - 40 - 7, 0, 0);
               }
            } else {
               g.setColor(9670800);
               g.fillRect(xHP + 10, yHP + 10 - 6 + 10, 20, 18);
               g.setColor(16777215);
               g.fillRect(xHP + 10, yHP + 10 + (k2 != 0 ? 20 - k2 : 0) - 6 + 10, 20, k2 != 0 ? k2 : 18);
               g.drawImage(mScreen.keyTouch == 10 ? imgPea3 : imgPea2, xHP + 20, yHP + 20 - 6 + 10, 3);
               mFont.tahoma_7_red.drawString(g, "" + hpPotion, xHP + 20, yHP + 15 - 6 + 10, 2);
               if (isBag30Usable) {
                  g.drawImage(mScreen.keyTouch == 14 ? imgPeaAlt3 : imgPeaAlt2, xHP + 20 + 5, yHP + 20 - 6 - 40 + 10, 3);
               } else if (hasCapsuleSpecial) {
                  g.drawImage(mScreen.keyTouch == 14 ? imgNutF : imgNut, xHP + 20 + 5, yHP + 20 - 6 - 40 + 10, 3);
                  SmallImage.drawSmallImage(g, 1088, xHP + 20 - 7 + 5, yHP + 20 - 6 - 40 - 7 + 10, 0, 0);
               } else if (hasCapsuleNormal) {
                  g.drawImage(mScreen.keyTouch == 14 ? imgNutF : imgNut, xHP + 20 + 5, yHP + 20 - 6 - 40 + 10, 3);
                  SmallImage.drawSmallImage(g, 1087, xHP + 20 - 7 + 5, yHP + 20 - 6 - 40 - 7 + 10, 0, 0);
               }
            }
         }

         if (isHaveSelectSkill) {
            Skill[] askill = GameCanvas.isTouch ? onScreenSkill : keySkill;
            if (!GameCanvas.isTouch) {
               g.setColor(11152401);
               g.fillRect(xSkill + xHP + 2, yHP - 10 + 6, 20, 10);
               mFont.tahoma_7_white.drawString(g, "*", xSkill + xHP + 12, yHP - 8 + 6, 2);
            }

            int k = GameCanvas.isTouch ? this.nSkill : askill.length;

            for (int l = 0; l < k; l++) {
               Skill skill;
               if ((skill = askill[l]) != Char.myCharz().myskill) {
                  g.drawImage(imgSkill, xSkill + xS[l] - 1, yS[l] - 1, 0);
               }

               if (skill != null) {
                  if (skill == Char.myCharz().myskill) {
                     g.drawImage(imgSkill2, xSkill + xS[l] - 1, yS[l] - 1, 0);
                     if (GameCanvas.isTouch) {
                        g.drawRegion(Mob.imgHP, 0, 12, 9, 6, 0, xSkill + xS[l] + 8, yS[l] - 7, 0);
                     }
                  }

                  int i1 = xSkill + xS[l] + 13;
                  int j1 = yS[l] + 13;
                  int k1 = i1;
                  SmallImage.drawSmallImage(g, skill.template.iconId, k1, j1, 0, StaticObj.VCENTER_HCENTER);
                  long l1;
                  if ((l1 = System.currentTimeMillis() - skill.lastTimeUseThisSkill) < skill.coolDown) {
                     g.setColor(2721889);
                     if (skill.paintCanNotUseSkill && GameCanvas.gameTick % 6 > 2) {
                        g.setColor(876862);
                     }

                     int i2 = (int)(l1 * 20L / skill.coolDown);
                     g.fillRect(k1 - 10, j1 - 10 + i2, 20, 20 - i2);
                     mFont.tahoma_7_yellow.drawString(g, skill.strTimeRemain(skill.coolDown - l1), k1, j1 + 1, 2, mFont.tahoma_7);
                  } else {
                     skill.paintCanNotUseSkill = false;
                  }

                  if (l == this.selectedIndexSkill && GameCanvas.gameTick % 10 > 5 || l == this.touchedSkillIndex) {
                     g.drawImage(ItemMap.imageFlare, xSkill + xS[l] + 13, yS[l] + 14, 3);
                  }
               }
            }
         }

         if (isAnalog != 0 && Char.myCharz().statusMe != 14) {
            g.drawImage(mScreen.keyTouch == 5 ? imgFire1 : imgFire0, xF + 20, yF + 20, 3);
            gamePad.paint(g);
            g.drawImage(mScreen.keyTouch == 13 ? imgFocus2 : imgFocus, xTG + 20, yTG + 20, 3);
         }
      }
   }

   public static Npc getNpcTask() {
      for (int i = 0; i < vNpc.size(); i++) {
         Npc npc;
         if ((npc = (Npc)vNpc.elementAt(i)).template.npcTemplateId == getTaskNpcId()) {
            return npc;
         }
      }

      return null;
   }

   public void paint_board_CT(mGraphics g, int x, int y) {
      if (x > GameCanvas.w - 85) {
         x = GameCanvas.w - 85;
      }

      if (x < mGraphics.getImageWidth(imgKhung) + 85 + 10) {
         x = mGraphics.getImageWidth(imgKhung) + 85 + 10;
      }

      mGraphics.getImageHeight(imgCharLife);
      y = fraPveBar1.frameWidth;
      int i = 85 - y / 2;
      int j = x - 85 + 3;
      int k = x + y / 2;
      int l;
      int i1 = (l = i - fraPveBar0.frameWidth) / fraPveBar0.frameWidth;
      if (l % fraPveBar0.frameWidth > 0) {
         i1++;
      }

      for (int j1 = 0; j1 < i1; j1++) {
         if (j1 < i1 - 1) {
            g._drawRegion(imgPveBar0, 0, 15, mGraphics.getImageWidth(imgPveBar0), 15, 2, j + fraPveBar0.frameWidth + j1 * fraPveBar0.frameWidth, 3, 20);
         } else {
            g._drawRegion(imgPveBar0, 0, 15, mGraphics.getImageWidth(imgPveBar0), 15, 2, j + l, 3, 20);
         }

         if (j1 < i1 - 1) {
            g._drawRegion(imgPveBar0, 0, 15, mGraphics.getImageWidth(imgPveBar0), 15, 2, k + j1 * fraPveBar0.frameWidth, 3, 20);
         } else {
            g._drawRegion(imgPveBar0, 0, 15, mGraphics.getImageWidth(imgPveBar0), 15, 2, k + l - fraPveBar0.frameWidth, 3, 20);
         }
      }

      fraPveBar0.drawFrame(0, j, 3, 2, 0, g);
      fraPveBar0.drawFrame(0, k + l, 3, 0, 0, g);
      int l1;
      if ((l1 = nTop * 100 / (ctTeamTotal / 2) * 66 / 100) > 0) {
         if (l1 < 6) {
            l1 = 6;
         }

         g.setClip(j, 3, l1, 15);
      }

      if (nTop > 0) {
         for (int k1 = 0; k1 < 11; k1++) {
            if (k1 == 0) {
               g._drawRegion(imgPveBar0, 0, 60, mGraphics.getImageWidth(imgPveBar0), 15, 2, j, 3, 20);
            } else {
               g._drawRegion(imgPveBar0, 0, 75, mGraphics.getImageWidth(imgPveBar0), 15, 2, j + k1 * 6, 3, 20);
            }
         }
      }

      GameCanvas.resetTrans(g);
      i1 = ctTeamB * 100 / (ctTeamTotal / 2) * 66 / 100;
      if (66 - (66 - i1) > 0) {
         if (i1 < 6) {
            i1 = 6;
         }

         g.setClip(k + 66 - i1, 3, 66 - (66 - i1), 15);
      }

      if (ctTeamB > 0) {
         for (int i2 = 0; i2 < 11; i2++) {
            if (i2 == 0) {
               g._drawRegion(imgPveBar0, 0, 30, mGraphics.getImageWidth(imgPveBar0), 15, 0, k + l, 3, 20);
            } else {
               g._drawRegion(imgPveBar0, 0, 45, mGraphics.getImageWidth(imgPveBar0), 15, 0, k + l - i2 * 6, 3, 20);
            }
         }
      }

      GameCanvas.resetTrans(g);
      fraPveBar1.drawFrame(0, x - y / 2 + 1, 0, 0, 0, g);
      String s = NinjaUtil.getTime((int)((ctTimeEnd - mSystem.currentTimeMillis()) / 1000L));
      mFont.tahoma_7b_yellow.drawString(g, s, j + 85 - 2, 5, 2);
      mFont.tahoma_7_grey.drawString(g, "Tầng " + ctFloor, j + 85 - 3, 0 + fraPveBar1.frameHeight, 2);
      i = mFont.tahoma_7b_red.getWidth(String.valueOf(nTop));
      mFont.tahoma_7b_blue.drawString(g, String.valueOf(nTop), x - y / 2 - i, 3 + fraPveBar1.frameHeight, 0);
      SmallImage.drawSmallImage(g, 2325, x - y / 2 - i - 15, 3 + fraPveBar1.frameHeight, 2, 20);
      i = mFont.tahoma_7b_red.getWidth(String.valueOf(ctTeamB));
      mFont.tahoma_7b_red.drawString(g, String.valueOf(ctTeamB), x + y / 2, 3 + fraPveBar1.frameHeight, 0);
      SmallImage.drawSmallImage(g, 2323, x + y / 2 + i + 3, 3 + fraPveBar1.frameHeight, 0, 20);
      mFont.tahoma_7b_dark.getWidth("#01 AAAAAAAAAA");
      paintCtTop(g, 40);
      GameCanvas.resetTrans(g);
   }

   public static Char findCharInMap(int charId) {
      for (int i = 0; i < vCharInMap.size(); i++) {
         Char c0;
         if ((c0 = (Char)vCharInMap.elementAt(i)).charID == charId) {
            return c0;
         }
      }

      return null;
   }

   public final void startLuckyNumberRoll(String numbers, String resultMsg) {
      String s = numbers;
      this.luckyNumbers = new int[numbers.length()];
      this.luckyDisplayDigits = new int[numbers.length()];
      this.luckyRollSpeeds = new int[numbers.length()];
      this.luckyRollTicks = new int[numbers.length()];
      this.luckyRollDelays = new int[numbers.length()];

      for (int i = 0; i < s.length(); i++) {
         this.luckyNumbers[i] = Short.parseShort(s.substring(i, i + 1));
         this.luckyDisplayDigits[i] = Res.random(0, 11);
         this.luckyRollSpeeds[i] = 1;
         this.luckyRollDelays[i] = 0;
      }

      this.luckyRollTimer = 100;
      this.luckyRollIndex = 0;
      this.luckyResultMsg = resultMsg;
      luckyLastTick = luckyNowTick = mSystem.currentTimeMillis();
   }

   public final void setLuckyRoundInfo(String info) {
      this.luckyRoundInfo = info;
      this.luckyRoundInfoLines = mFont.tahoma_7.splitFontArray(this.luckyRoundInfo, 500);
   }

   public static final void startFlyText(String flyString, int x, int y, int dx, int dy, int color) {
      dx = -1;

      for (int i = 0; i < 5; i++) {
         if (flyTextState[i] == -1) {
            dx = i;
            break;
         }
      }

      if (dx != -1) {
         flyTextColor[dx] = color;
         flyTextString[dx] = flyString;
         flyTextX[dx] = x;
         flyTextY[dx] = y;
         flyTextDx[dx] = 0;
         flyTextDy[dx] = dy < 0 ? -5 : 5;
         flyTextState[dx] = 0;
         flyTime[dx] = 0;
         flyTextYTo[dx] = 10;

         for (int j = 0; j < 5; j++) {
            if (flyTextState[j] != -1 && dx != j && flyTextDy[dx] < 0 && Res.abs(flyTextX[dx] - flyTextX[j]) <= 20 && flyTextYTo[dx] == flyTextYTo[j]) {
               int[] aint = flyTextYTo;
               aint[dx] += 10;
            }
         }
      }
   }

   public void useSkillNotFocus(Skill skill) {
      this.doUseSkillNotFocus(skill);
   }

   public static void doSetOnScreenSkill(SkillTemplate skillTemplate) {
      Res.outz("DO SET ONSCREEN SKILL");
      Skill skill = Char.myCharz().getSkill(skillTemplate);
      MyVector myvector = new MyVector("");
      int i = GameCanvas.isTouch ? 10 : 5;
      if (i > onScreenSkill.length) {
         i = onScreenSkill.length;
      }

      for (int j = 0; j < i; j++) {
         Object[] aobject;
         (aobject = new Object[2])[0] = skill;
         aobject[1] = String.valueOf(j);
         Command command = new Command(mResources.putInSlot + (j + 1), 11120, aobject);
         if (onScreenSkill[j] != null) {
            command.isPlaySoundButton = true;
         }

         myvector.addElement(command);
      }

      GameCanvas.menu.startAt(myvector);
   }

   public static void createMenu(String[] menuItems, Npc npc) {
      MyVector myvector = new MyVector("");

      for (int i = 0; i < menuItems.length; i++) {
         myvector.addElement(new Command(menuItems[i], 11057, npc));
      }

      GameCanvas.menu.startAt(myvector);
   }

   public Char findCharVS2() {
      for (int i = 0; i < vCharInMap.size(); i++) {
         Char c0;
         if ((c0 = (Char)vCharInMap.elementAt(i)).cTypePk != 0 && c0 != findCharVS1()) {
            return c0;
         }
      }

      return null;
   }

   public static final boolean startSplash(int x, int y, int dir) {
      int i = splashState[0] == -1 ? 0 : 1;
      if (splashState[i] != -1) {
         return false;
      }

      splashState[i] = 0;
      splashDir[i] = dir;
      splashX[i] = x;
      splashY[i] = y;
      return true;
   }

   public void updateKeyTouchCapcha() {
      if (!this.isNotPaintTouchControl()) {
         for (int i = 0; i < this.capchaKeys.length(); i++) {
            this.keyCapcha[i] = -1;
            if (GameCanvas.isTouchControl) {
               int j = (GameCanvas.w - this.capchaKeys.length() * disXC) / 2;
               int k = this.capchaKeys.length() * disXC;
               int l = GameCanvas.h - 40;
               int i1 = disXC;
               if (GameCanvas.isPointerHoldIn(j, l, k, i1)) {
                  j = (GameCanvas.px - j) / disXC;
                  if (i == j) {
                     this.keyCapcha[i] = 1;
                  }

                  if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease && i == j) {
                     char[] achar = this.keyInput.toCharArray();
                     MyVector myvector = new MyVector("");

                     for (int j1 = 0; j1 < achar.length; j1++) {
                        myvector.addElement(String.valueOf(achar[j1]));
                     }

                     myvector.removeElementAt(0);
                     myvector.insertElementAt(String.valueOf(this.capchaKeys.charAt(i)), myvector.size());
                     this.keyInput = "";

                     for (int k1 = 0; k1 < myvector.size(); k1++) {
                        this.keyInput = this.keyInput + ((String)myvector.elementAt(k1)).toUpperCase();
                     }

                     Service.gI().mobCapcha(this.capchaKeys.charAt(i));
                  }
               }
            }
         }
      }
   }

   public static boolean isMeCanAttackMob(Mob mob) {
      if (mob == null) {
         return false;
      } else if (Char.myCharz().cTypePk == 5) {
         return true;
      } else if (Char.myCharz().isAttacPlayerStatus() && !mob.isMobMe) {
         return false;
      } else if (Char.myCharz().mobMe != null && mob.equals(Char.myCharz().mobMe)) {
         return false;
      } else {
         Char c0;
         // only a pet mob (mobMe) carries its owner's char id as mobId; for a map mob the index matched any player
         // with that id and hid the mob (Đảo Balê, Vũ trụ 15: mob 5 never attacked while char 5 was in the zone)
         if (!mob.isMobMe || (c0 = findCharInMap(mob.mobId)) == null) {
            return true;
         } else {
            return c0.cTypePk == 5 ? true : Char.myCharz().isMeCanAttackOtherPlayer(c0);
         }
      }
   }

   public static void resetTranslate(mGraphics g) {
      g.translate(-g.getTranslateX(), -g.getTranslateY());
      g.setClip(0, -200, GameCanvas.w, 200 + GameCanvas.h);
   }

   public void selectSkill(Skill skill, boolean isShortcut) {
      this.doSelectSkill(skill, isShortcut);
   }

   public final void giaodich(int playerID) {
      Char c0;
      if ((c0 = findCharInMap(playerID)) != null) {
         this.startYesNoPopUp(c0.cName + mResources.want_to_trade, new Command(mResources.YES, 11114, c0), new Command(mResources.NO, 2009, c0));
      }
   }

   public static void updateCharFlagImage(int charId, byte cflag) {
      if (vFlag.size() == 0) {
         Service.gI().getFlag((byte)2, cflag);
         Res.outz("getFlag1");
      } else if (charId == Char.myCharz().charID) {
         Res.outz("my cflag: isme");
         Char.myCharz();
         if (Char.isPKFlagLoaded(cflag)) {
            Res.outz("my cflag: true");

            for (int i = 0; i < vFlag.size(); i++) {
               PKFlag pkflag;
               if ((pkflag = (PKFlag)vFlag.elementAt(i)) != null && pkflag.cflag == cflag) {
                  Res.outz("my cflag: cflag==");
                  Char.myCharz().flagImage = pkflag.imageId;
               }
            }

            return;
         }

         Char.myCharz();
         if (!Char.isPKFlagLoaded(cflag)) {
            Res.outz("my cflag: false");
            Service.gI().getFlag((byte)2, cflag);
            return;
         }
      } else {
         Res.outz("my cflag: not me");
         if (findCharInMap(charId) != null) {
            findCharInMap(charId);
            if (Char.isPKFlagLoaded(cflag)) {
               Res.outz("my cflag: true");

               for (int j = 0; j < vFlag.size(); j++) {
                  PKFlag pkflag1;
                  if ((pkflag1 = (PKFlag)vFlag.elementAt(j)) != null && pkflag1.cflag == cflag) {
                     Res.outz("my cflag: cflag==");
                     findCharInMap(charId).flagImage = pkflag1.imageId;
                  }
               }

               return;
            }

            findCharInMap(charId);
            if (!Char.isPKFlagLoaded(cflag)) {
               Res.outz("my cflag: false");
               Service.gI().getFlag((byte)2, cflag);
            }
         }
      }
   }

   public static void readSkill() {
      DataInputStream datainputstream = null;

      try {
         short short1 = (datainputstream = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NR_skill")))).readShort();
         sks = new SkillPaint[Skills.skills.size()];

         for (int i = 0; i < short1; i++) {
            short short2;
            if ((short2 = datainputstream.readShort()) == 1111) {
               short2 = (short)(short1 - 1);
            }

            sks[short2] = new SkillPaint();
            sks[short2].id = short2;
            sks[short2].effectHappenOnMob = datainputstream.readShort();
            if (sks[short2].effectHappenOnMob <= 0) {
               sks[short2].effectHappenOnMob = 80;
            }

            datainputstream.readByte();
            sks[short2].skillStand = new SkillInfoPaint[datainputstream.readByte()];

            for (int j = 0; j < sks[short2].skillStand.length; j++) {
               sks[short2].skillStand[j] = new SkillInfoPaint();
               sks[short2].skillStand[j].status = datainputstream.readByte();
               sks[short2].skillStand[j].effS0Id = datainputstream.readShort();
               sks[short2].skillStand[j].e0dx = datainputstream.readShort();
               sks[short2].skillStand[j].e0dy = datainputstream.readShort();
               sks[short2].skillStand[j].effS1Id = datainputstream.readShort();
               sks[short2].skillStand[j].e1dx = datainputstream.readShort();
               sks[short2].skillStand[j].e1dy = datainputstream.readShort();
               sks[short2].skillStand[j].effS2Id = datainputstream.readShort();
               sks[short2].skillStand[j].e2dx = datainputstream.readShort();
               sks[short2].skillStand[j].e2dy = datainputstream.readShort();
               sks[short2].skillStand[j].arrowId = datainputstream.readShort();
               sks[short2].skillStand[j].adx = datainputstream.readShort();
               sks[short2].skillStand[j].ady = datainputstream.readShort();
            }

            sks[short2].skillfly = new SkillInfoPaint[datainputstream.readByte()];

            for (int k = 0; k < sks[short2].skillfly.length; k++) {
               sks[short2].skillfly[k] = new SkillInfoPaint();
               sks[short2].skillfly[k].status = datainputstream.readByte();
               sks[short2].skillfly[k].effS0Id = datainputstream.readShort();
               sks[short2].skillfly[k].e0dx = datainputstream.readShort();
               sks[short2].skillfly[k].e0dy = datainputstream.readShort();
               sks[short2].skillfly[k].effS1Id = datainputstream.readShort();
               sks[short2].skillfly[k].e1dx = datainputstream.readShort();
               sks[short2].skillfly[k].e1dy = datainputstream.readShort();
               sks[short2].skillfly[k].effS2Id = datainputstream.readShort();
               sks[short2].skillfly[k].e2dx = datainputstream.readShort();
               sks[short2].skillfly[k].e2dy = datainputstream.readShort();
               sks[short2].skillfly[k].arrowId = datainputstream.readShort();
               sks[short2].skillfly[k].adx = datainputstream.readShort();
               sks[short2].skillfly[k].ady = datainputstream.readShort();
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         try {
            datainputstream.close();
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }
      }

      Res.outz("READ SKILL DONE");
   }

   public static byte getTaskNpcId() {
      byte b0 = 0;
      if (Char.myCharz().taskMaint == null) {
         b0 = -1;
      } else {
         int i = tasks.length;
         if (Char.myCharz().taskMaint.index <= i - 1) {
            b0 = (byte)tasks[Char.myCharz().taskMaint.index];
         }
      }

      return b0;
   }

   public static void paintBgItem(mGraphics g, int layer) {
      for (int i = 0; i < TileMap.vCurrItem.size(); i++) {
         BgItem bgitem;
         if ((bgitem = (BgItem)TileMap.vCurrItem.elementAt(i)).idImage != -1 && bgitem.layer == layer) {
            bgitem.paint(g);
         }
      }

      if (TileMap.mapID == 48 && layer == 3 && GameCanvas.bgW != null && GameCanvas.bgW[0] != 0) {
         for (int j = 0; j < TileMap.pxw / GameCanvas.bgW[0] + 1; j++) {
            g.drawImage(GameCanvas.imgBG[0], j * GameCanvas.bgW[0], TileMap.pxh - GameCanvas.bgH[0] - 70, 0);
         }
      }
   }

   public final void readPart() {
      DataInputStream datainputstream = null;

      try {
         short short1;
         parts = new Part[short1 = (datainputstream = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NR_part")))).readShort()];

         for (int i = 0; i < short1; i++) {
            byte b0 = datainputstream.readByte();
            parts[i] = new Part(b0);

            for (int j = 0; j < parts[i].pi.length; j++) {
               parts[i].pi[j] = new PartImage();
               parts[i].pi[j].id = datainputstream.readShort();
               parts[i].pi[j].dx = datainputstream.readByte();
               parts[i].pi[j].dy = datainputstream.readByte();
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         try {
            datainputstream.close();
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }
      }

      SmallImage.init();
   }

   public static void setSkillBarPostion() {
      Skill[] askill;
      xS = new int[(askill = GameCanvas.isTouch ? onScreenSkill : keySkill).length];
      yS = new int[askill.length];
      wSkill = 30;
      if (GameCanvas.w <= 320) {
         ySkill = gH - wSkill - 6;
         xSkill = gW2 - askill.length * wSkill / 2 - 25;
      } else {
         wSkill = 40;
         xSkill = 10;
         ySkill = GameCanvas.h - wSkill + 7;
      }

      int i = askill.length;
      if (askill.length > 5) {
         i = (askill.length + 1) / 2;
      }

      int j = (GameCanvas.w - i * wSkill) / 2;

      for (int k = 0; k < xS.length; k++) {
         int l = k;
         int i1 = ySkill;
         if (askill.length > 5 && k >= i) {
            l = k - i;
            i1 = ySkill - 32;
         }

         xS[k] = j - xSkill + l * wSkill;
         yS[k] = i1;
      }

      xHP = askill.length * wSkill;
      yHP = ySkill;
      if (GameCanvas.isTouch) {
         xSkill = 17;
         ySkill = GameCanvas.h - 40;
         if (gamePad.isSmallGamePad && isAnalog == 1) {
            xHP = askill.length * wSkill;
            yHP = ySkill;
         } else {
            xHP = GameCanvas.w - 45;
            yHP = GameCanvas.h - 45;
         }

         if (isAnalog != 0) {
            xTG = xF = GameCanvas.w - 45;
            if (gamePad.isLargeGamePad) {
               xSkill = gamePad.wZone + 20;
               wSkill = 35;
               xHP = xF - 45;
            } else if (gamePad.isMediumGamePad) {
               xHP = xF - 45;
            }

            yTG = (yF = GameCanvas.h - 45) - 45;
         }

         int k1 = (GameCanvas.w - i * wSkill) / 2;

         for (int l1 = 0; l1 < xS.length; l1++) {
            int i2 = l1;
            int j1 = ySkill;
            if (xS.length > 5 && l1 >= i) {
               i2 = l1 - i;
               j1 = ySkill - 32;
            }

            xS[l1] = k1 - xSkill + i2 * wSkill;
            yS[l1] = j1;
         }
      }
   }

   public static void readArrow() {
      DataInputStream datainputstream = null;

      try {
         short short1;
         arrs = new Arrowpaint[short1 = (datainputstream = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NR_arrow")))).readShort()];

         for (int i = 0; i < short1; i++) {
            arrs[i] = new Arrowpaint();
            datainputstream.readShort();
            arrs[i].imgId[0] = datainputstream.readShort();
            arrs[i].imgId[1] = datainputstream.readShort();
            arrs[i].imgId[2] = datainputstream.readShort();
         }

         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         try {
            datainputstream.close();
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }
      }
   }

   public final void onCSkill(byte[] cSkillID) {
      Res.outz("GET CURRENTSKILL!");
      if (cSkillID != null && cSkillID.length != 0) {
         for (int i = 0; i < Char.myCharz().vSkillFight.size(); i++) {
            Skill skill;
            if ((skill = (Skill)Char.myCharz().vSkillFight.elementAt(i)).template.id == cSkillID[0]) {
               Char.myCharz().myskill = skill;
               break;
            }
         }
      } else if (Char.myCharz().vSkillFight.size() > 0) {
         Char.myCharz().myskill = (Skill)Char.myCharz().vSkillFight.elementAt(0);
      }

      if (Char.myCharz().myskill != null) {
         Service.gI().selectSkill(Char.myCharz().myskill.template.id);
         Char.myCharz();
      }
   }

   public static GameScr gI() {
      if (instance == null) {
         instance = new GameScr();
      }

      return instance;
   }

   public final void updateKey() {
      if (!Controller.isStopReadMessage && !Char.myCharz().isTeleport && !Char.myCharz().isSkillSpecial) {
         TaiptMenu.gI().update();
         if (!InfoDlg.isLock) {
            label1129:
            if (GameCanvas.isTouch && !ChatTextField.gI().isShow && !GameCanvas.menu.showMenu && !this.isNotPaintTouchControl()) {
               mScreen.keyTouch = -1;
               if (GameCanvas.isTouchControl) {
                  if (GameCanvas.isPointerHoldIn(0, 0, 60, 50) && GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                     if (Char.myCharz().cmdMenu != null) {
                        Char.myCharz().cmdMenu.performAction();
                     }

                     Char.myCharz().currentMovePoint = null;
                     GameCanvas.clearAllPointerEvent();
                     this.flareFindFocus = true;
                     this.flareTime = 5;
                     break label1129;
                  }

                  if (!TileMap.isOfflineMap() && GameCanvas.isPointerHoldIn(xC, yC, 34, 34)) {
                     mScreen.keyTouch = 15;
                     GameCanvas.isNewPointerPress = false;
                     this.isPointerDowning = false;
                     ChatTextField.gI().strChat = mResources.chat;
                     if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                        ChatTextField.gI().startChat("");
                        SoundMn.gI();
                        Char.myCharz().currentMovePoint = null;
                        GameCanvas.clearAllPointerEvent();
                        break label1129;
                     }
                  }

                  if (Char.myCharz().cmdMenu != null && GameCanvas.isPointerHoldIn(Char.myCharz().cmdMenu.x - 17, Char.myCharz().cmdMenu.y - 17, 34, 34)) {
                     mScreen.keyTouch = 20;
                     GameCanvas.isNewPointerPress = false;
                     this.isPointerDowning = false;
                     if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                        GameCanvas.clearAllPointerEvent();
                        Char.myCharz().cmdMenu.performAction();
                        break label1129;
                     }
                  }

                  if (isAnalog != 0 && Char.myCharz().statusMe != 14) {
                     if (GameCanvas.isPointerHoldIn(xF, yF, 40, 40)) {
                        mScreen.keyTouch = 5;
                        if (GameCanvas.isPointerJustRelease) {
                           GameCanvas.keyPressed[5] = true;
                           GameCanvas.isPointerJustRelease = false;
                           GameCanvas.isNewPointerPress = false;
                           GameCanvas.isPointerClick = false;
                        }
                     }

                     gamePad.update();
                     if (GameCanvas.isPointerHoldIn(xTG, yTG, 34, 34)) {
                        mScreen.keyTouch = 13;
                        GameCanvas.isNewPointerPress = false;
                        this.isPointerDowning = false;
                        if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                           Char.myCharz().findNextFocusByKey();
                           GameCanvas.isPointerJustRelease = false;
                           GameCanvas.isNewPointerPress = false;
                           GameCanvas.isPointerClick = false;
                        }
                     }
                  }

                  if ((isAnalog == 0 ? GameCanvas.isPointerHoldIn(xHP, yHP + 10, 40, 40) : GameCanvas.isPointerHoldIn(xHP, yHP + 10, 34, 34))
                     && Char.myCharz().statusMe != 14
                     && this.mobCapcha == null) {
                     mScreen.keyTouch = 10;
                     GameCanvas.isNewPointerPress = false;
                     this.isPointerDowning = false;
                     if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                        GameCanvas.keyPressed[10] = true;
                        GameCanvas.isPointerJustRelease = false;
                        GameCanvas.isNewPointerPress = false;
                        GameCanvas.isPointerClick = false;
                     }
                  }

                  if ((
                        isAnalog == 0
                           ? GameCanvas.isPointerHoldIn(xHP + 5, yHP - 6 - 40 + 10, 40, 40)
                           : GameCanvas.isPointerHoldIn(xHP + 5, yHP - 6 - 34 + 10, 34, 34)
                     )
                     && Char.myCharz().statusMe != 14
                     && this.mobCapcha == null) {
                     if (isBag30Usable) {
                        mScreen.keyTouch = 14;
                        GameCanvas.isNewPointerPress = false;
                        this.isPointerDowning = false;
                        if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                           GameCanvas.keyPressed[14] = true;
                           GameCanvas.isPointerJustRelease = false;
                           GameCanvas.isNewPointerPress = false;
                           GameCanvas.isPointerClick = false;
                           isBag30Usable = false;
                           Service.gI().useItem((byte)-1, (byte)-1, (byte)-1, (short)-1);
                        }
                     } else if (hasCapsuleSpecial) {
                        mScreen.keyTouch = 14;
                        GameCanvas.isNewPointerPress = false;
                        this.isPointerDowning = false;
                        if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                           GameCanvas.keyPressed[14] = true;
                           GameCanvas.isPointerJustRelease = false;
                           GameCanvas.isNewPointerPress = false;
                           GameCanvas.isPointerClick = false;

                           for (int i = 0; i < Char.myCharz().arrItemBag.length; i++) {
                              Item item;
                              if ((item = Char.myCharz().arrItemBag[i]) != null) {
                                 Res.err("find " + item.template.id);
                                 if (item.template.id == 194 && (hasCapsuleSpecial = item.quantity > 0)) {
                                    Service.gI().useItem((byte)0, (byte)1, (byte)i, (short)-1);
                                    break;
                                 }
                              }
                           }
                        }
                     } else if (hasCapsuleNormal) {
                        mScreen.keyTouch = 14;
                        GameCanvas.isNewPointerPress = false;
                        this.isPointerDowning = false;
                        if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                           GameCanvas.keyPressed[14] = true;
                           GameCanvas.isPointerJustRelease = false;
                           GameCanvas.isNewPointerPress = false;
                           GameCanvas.isPointerClick = false;

                           for (int j1 = 0; j1 < Char.myCharz().arrItemBag.length; j1++) {
                              Item item1;
                              if ((item1 = Char.myCharz().arrItemBag[j1]) != null && item1.template.id == 193 && (hasCapsuleNormal = item1.quantity > 0)) {
                                 Service.gI().useItem((byte)0, (byte)1, (byte)j1, (short)-1);
                                 break;
                              }
                           }
                        }
                     }
                  }
               }

               if (this.mobCapcha != null) {
                  this.updateKeyTouchCapcha();
               } else if (isHaveSelectSkill) {
                  if (this.isCharging()) {
                     break label1129;
                  }

                  this.touchedSkillIndex = -1;
                  boolean flag = false;
                  if (onScreenSkill.length > 5
                     && (
                        GameCanvas.isPointerHoldIn(xSkill + xS[0] - wSkill / 2 + 12, yS[0] - wSkill / 2 + 12, 5 * wSkill, wSkill)
                           || GameCanvas.isPointerHoldIn(xSkill + xS[5] - wSkill / 2 + 12, yS[5] - wSkill / 2 + 12, 5 * wSkill, wSkill)
                     )) {
                     flag = true;
                  }

                  if (flag
                     || GameCanvas.isPointerHoldIn(xSkill + xS[0] - wSkill / 2 + 12, yS[0] - wSkill / 2 + 12, 5 * wSkill, wSkill)
                     || !GameCanvas.isTouchControl
                        && GameCanvas.isPointerHoldIn(xSkill + xS[0] - wSkill / 2 + 12, yS[0] - wSkill / 2 + 12, wSkill, onScreenSkill.length * wSkill)) {
                     GameCanvas.isNewPointerPress = false;
                     this.isPointerDowning = false;
                     int l1 = (GameCanvas.pxLast - (xSkill + xS[0] - wSkill / 2 + 12)) / wSkill;
                     if (flag && GameCanvas.pyLast < yS[0]) {
                        l1 += 5;
                     }

                     this.touchedSkillIndex = l1;
                     if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                        GameCanvas.isPointerJustRelease = false;
                        GameCanvas.isNewPointerPress = false;
                        GameCanvas.isPointerClick = false;
                        this.selectedIndexSkill = l1;
                        if (this.selectedIndexSkill > onScreenSkill.length - 1) {
                           this.selectedIndexSkill = onScreenSkill.length - 1;
                        }

                        Skill skill;
                        if ((skill = onScreenSkill[this.selectedIndexSkill]) != null) {
                           this.doSelectSkill(skill, true);
                        }
                     }
                  }
               }

               if (GameCanvas.isPointerJustRelease) {
                  if (GameCanvas.keyHold[1] || GameCanvas.keyHold[2] || GameCanvas.keyHold[3] || GameCanvas.keyHold[4] || GameCanvas.keyHold[6]) {
                     GameCanvas.isPointerJustRelease = false;
                  }

                  GameCanvas.keyHold[1] = false;
                  GameCanvas.keyHold[2] = false;
                  GameCanvas.keyHold[3] = false;
                  GameCanvas.keyHold[4] = false;
                  GameCanvas.keyHold[6] = false;
               }
            }

            long k1 = System.currentTimeMillis();
            if (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[4] || GameCanvas.keyPressed[6] || GameCanvas.keyPressed[1] || GameCanvas.keyPressed[3]) {
               this.auto = 0;
               isAutoPlay = false;
            }

            if (GameCanvas.keyPressed[5]) {
               if (this.auto == 0) {
                  if (k1 - this.lastFireKeyTime < 800L
                     && (
                        Char.myCharz().myskill == null
                           || (Char.myCharz().myskill.template.manaUseType == 1 || Char.myCharz().cMP >= Char.myCharz().myskill.manaUse)
                              && (
                                 Char.myCharz().myskill.template.manaUseType != 1
                                    || Char.myCharz().cMP >= Char.myCharz().cMPFull * Char.myCharz().myskill.manaUse / 100L
                              )
                     )
                     && Char.myCharz().myskill != null
                     && (Char.myCharz().myskill.template.maxPoint <= 0 || Char.myCharz().myskill.point != 0)
                     && (
                        Char.myCharz().mobFocus != null
                           || Char.myCharz().charFocus != null && Char.myCharz().isMeCanAttackOtherPlayer(Char.myCharz().charFocus)
                     )) {
                     this.auto = 10;
                     GameCanvas.keyPressed[5] = false;
                  }
               } else {
                  this.auto = 0;
                  GameCanvas.keyPressed[4] = GameCanvas.keyPressed[6] = false;
               }

               this.lastFireKeyTime = k1;
            }

            label1076: {
               if (GameCanvas.gameTick % 5 == 0 && this.auto > 0 && Char.myCharz().currentMovePoint == null) {
                  if (Char.myCharz().myskill != null && (Char.myCharz().myskill.template.isUseAlone() || Char.myCharz().myskill.paintCanNotUseSkill)) {
                     break label1076;
                  }

                  if (Char.myCharz().mobFocus != null
                        && Char.myCharz().mobFocus.status != 1
                        && Char.myCharz().mobFocus.status != 0
                        && Char.myCharz().charFocus == null
                     || Char.myCharz().charFocus != null && Char.myCharz().isMeCanAttackOtherPlayer(Char.myCharz().charFocus)) {
                     if (Char.myCharz().myskill.paintCanNotUseSkill) {
                        break label1076;
                     }

                     this.doFire(false, true);
                  }
               }

               if (this.auto > 1) {
                  this.auto--;
               }
            }

            if (ChatPopup.currChatPopup != null) {
               Command command = ChatPopup.currChatPopup.cmdNextLine;
               if ((GameCanvas.keyPressed[5] || mScreen.getCmdPointerLast(command)) && command != null) {
                  GameCanvas.isPointerJustRelease = false;
                  GameCanvas.keyPressed[5] = false;
                  mScreen.keyTouch = -1;
                  if (command != null) {
                     command.performAction();
                  }
               }
            } else if (!ChatTextField.gI().isShow) {
               if ((GameCanvas.keyPressed[12] || mScreen.getCmdPointerLast(GameCanvas.currentScreen.left)) && super.left != null) {
                  GameCanvas.isPointerJustRelease = false;
                  GameCanvas.isPointerClick = false;
                  GameCanvas.keyPressed[12] = false;
                  mScreen.keyTouch = -1;
                  if (super.left != null) {
                     super.left.performAction();
                  }
               }

               if ((GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(GameCanvas.currentScreen.right)) && super.right != null) {
                  GameCanvas.isPointerJustRelease = false;
                  GameCanvas.isPointerClick = false;
                  GameCanvas.keyPressed[13] = false;
                  mScreen.keyTouch = -1;
                  if (super.right != null) {
                     super.right.performAction();
                  }
               }

               if ((GameCanvas.keyPressed[5] || mScreen.getCmdPointerLast(GameCanvas.currentScreen.center)) && super.center != null) {
                  GameCanvas.isPointerJustRelease = false;
                  GameCanvas.keyPressed[5] = false;
                  mScreen.keyTouch = -1;
                  if (super.center != null) {
                     super.center.performAction();
                  }
               }
            } else {
               if (ChatTextField.gI().left != null
                  && (GameCanvas.keyPressed[12] || mScreen.getCmdPointerLast(ChatTextField.gI().left))
                  && ChatTextField.gI().left != null) {
                  ChatTextField.gI().left.performAction();
               }

               if (ChatTextField.gI().right != null
                  && (GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(ChatTextField.gI().right))
                  && ChatTextField.gI().right != null) {
                  ChatTextField.gI().right.performAction();
               }

               if (ChatTextField.gI().center != null
                  && (GameCanvas.keyPressed[5] || mScreen.getCmdPointerLast(ChatTextField.gI().center))
                  && ChatTextField.gI().center != null) {
                  ChatTextField.gI().center.performAction();
               }
            }

            if (Char.myCharz().currentMovePoint != null) {
               for (int i2 = 0; i2 < GameCanvas.keyPressed.length; i2++) {
                  if (GameCanvas.keyPressed[i2]) {
                     Char.myCharz().currentMovePoint = null;
                     break;
                  }
               }
            }

            if (ChatTextField.gI().isShow && GameCanvas.keyAsciiPress != 0) {
               ChatTextField.gI().keyPressed(GameCanvas.keyAsciiPress);
               GameCanvas.keyAsciiPress = 0;
            } else if (!GameCanvas.menu.showMenu && !Char.isLockKey) {
               if (GameCanvas.keyPressed[10]) {
                  GameCanvas.keyPressed[10] = false;
                  this.doUseHP();
                  GameCanvas.clearKeyPressed();
               }

               if (GameCanvas.keyPressed[11] && this.mobCapcha == null) {
                  if (this.popUpYesNo != null) {
                     this.popUpYesNo.cmdYes.performAction();
                  } else if (info2.info.info != null && info2.info.info.charInfo != null) {
                     GameCanvas.panel.setTypeMessage();
                     GameCanvas.panel.show();
                  }

                  GameCanvas.keyPressed[11] = false;
                  GameCanvas.clearKeyPressed();
               }

               if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 32) {
                  this.doUseHP();
                  GameCanvas.keyAsciiPress = 0;
                  GameCanvas.clearKeyPressed();
               }

               if (TaiptMod.hotkeyEnabled) {
                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 99) {
                     int j2 = Item.findBagIndexByTemplateId((short)193);
                     int j = Item.findBagIndexByTemplateId((short)194);
                     if (j2 != -1) {
                        Service.gI().useItem((byte)0, (byte)1, (byte)j2, (short)-1);
                        return;
                     }

                     if (j != -1) {
                        Service.gI().useItem((byte)0, (byte)1, (byte)j, (short)-1);
                        return;
                     }

                     info1.addInfo("Không có Capsule", 0);
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 98) {
                     int k2 = Item.findBagIndexByTemplateId((short)454);
                     int i3 = Item.findBagIndexByTemplateId((short)921);
                     if (k2 != -1) {
                        Service.gI().useItem((byte)0, (byte)1, (byte)k2, (short)-1);
                        return;
                     }

                     if (i3 != -1) {
                        Service.gI().useItem((byte)0, (byte)1, (byte)i3, (short)-1);
                        return;
                     }

                     info1.addInfo("Không có Bông tai", 0);
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 122) {
                     Service.gI().openUIZone();
                     GameCanvas.panel.setTypeZone();
                     GameCanvas.panel.show();
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 106) {
                     XmapStep.goLeft();
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 107) {
                     XmapStep.goCenter();
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 108) {
                     XmapStep.goRight();
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 103) {
                     TaiptMod.getInstance().handleChatCommand("g");
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 115) {
                     TaiptMod.keyPressHint.show();
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }

                  if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 120) {
                     TaiptMod.getInstance().handleChatCommand("xmap");
                     GameCanvas.keyAsciiPress = 0;
                     GameCanvas.clearKeyPressed();
                  }
               }

               if (GameCanvas.keyAsciiPress != 0 && TField.isQwerty && GameCanvas.keyAsciiPress == 109) {
                  TaiptMenu.gI().showMainMenu();
                  GameCanvas.keyAsciiPress = 0;
                  GameCanvas.clearKeyPressed();
               }

               if (GameCanvas.keyPressed[10] && this.mobCapcha == null) {
                  GameCanvas.keyPressed[10] = false;
                  boolean flag1 = true;
                  info2.timeDelay = 10;
                  GameCanvas.clearKeyPressed();
               }

               if (!gamePad.disableCheckDrag() && isAnalog != 1) {
                  Char.myCharz().cmtoChar = true;
                  if (GameCanvas.isNewPointerPress) {
                     GameCanvas.isNewPointerPress = false;
                     this.isPointerDowning = true;
                     this.ptDownTime = 0;
                     this.ptLastDownX = this.ptFirstDownX = GameCanvas.px;
                     this.ptLastDownY = this.ptFirstDownY = GameCanvas.py;
                  }

                  if (this.isPointerDowning) {
                     int l2 = GameCanvas.px - this.ptLastDownX;
                     int j3 = GameCanvas.py - this.ptLastDownY;
                     if (!this.isChangingCameraMode && (Res.abs(GameCanvas.px - this.ptFirstDownX) > 15 || Res.abs(GameCanvas.py - this.ptFirstDownY) > 15)) {
                        this.isChangingCameraMode = true;
                     }

                     this.ptLastDownX = GameCanvas.px;
                     this.ptLastDownY = GameCanvas.py;
                     this.ptDownTime++;
                     if (this.isChangingCameraMode) {
                        Char.myCharz().cmtoChar = false;
                        cmx -= l2;
                        cmy -= j3;
                        int k;
                        if (cmx < 24 && (k = (24 - cmx) / 3) != 0) {
                           cmx += l2 - l2 / k;
                        }

                        if (cmx < 24) {
                           cmx = 24;
                        }

                        if (cmx > cmxLim && (k = (cmx - cmxLim) / 3) != 0) {
                           cmx += l2 - l2 / k;
                        }

                        if (cmx > cmxLim) {
                           cmx = cmxLim;
                        }

                        if (cmy < 0 && (k = (0 - cmy) / 3) != 0) {
                           cmy += j3 - j3 / k;
                        }

                        if (cmy < 0) {
                           cmy = 0;
                        }

                        if (cmy > cmyLim) {
                           cmy = cmyLim;
                        }

                        cmtoX = cmx;
                        cmtoY = cmy;
                     }
                  }

                  if (this.isPointerDowning && GameCanvas.isPointerJustRelease) {
                     this.isPointerDowning = false;
                     this.isChangingCameraMode = false;
                     if (Res.abs(GameCanvas.px - this.ptFirstDownX) > 15 || Res.abs(GameCanvas.py - this.ptFirstDownY) > 15) {
                        GameCanvas.isPointerJustRelease = false;
                     }
                  }
               }

               if (!Char.myCharz().isFlyAndCharge && !this.isCharging()) {
                  if (this.popUpYesNo != null && this.popUpYesNo.cmdYes != null && this.popUpYesNo.cmdYes.isPointerPressInside()) {
                     this.popUpYesNo.cmdYes.performAction();
                  } else {
                     boolean flag2;
                     label963: {
                        if (this.mobCapcha != null) {
                           int k3 = (GameCanvas.w - 5 * disXC) / 2;
                           int l4 = 5 * disXC;
                           int l = GameCanvas.h - 40;
                           int i1 = disXC;
                           if (GameCanvas.isPointerHoldIn(k3, l, l4, i1)) {
                              flag2 = true;
                              break label963;
                           }
                        }

                        flag2 = false;
                     }

                     if (!flag2) {
                        k1 = System.currentTimeMillis();
                        if (this.lastClickTime != 0L) {
                           this.lastClickTime = 0L;
                           GameCanvas.isNewPointerPress = false;
                           if (!this.isLastClickOnObject) {
                              int l3 = GameCanvas.px + this.lastClickCmx;
                              int i5 = GameCanvas.py + this.lastClickCmy;
                              if (!this.isClickPopUp(l3, i5) && !this.isClickInfo2(l3, i5)) {
                                 this.checkClickMoveTo(l3, i5);
                              }

                              GameCanvas.isPointerJustRelease = false;
                              this.isWaitDoubleClick = true;
                              this.firstClickTime = mSystem.currentTimeMillis();
                           }
                        }

                        if (this.isWaitDoubleClick) {
                           this.secondClickTime = mSystem.currentTimeMillis();
                           label956:
                           if (this.secondClickTime - this.firstClickTime < 300L && GameCanvas.isPointerJustRelease) {
                              this.isWaitDoubleClick = false;
                              int i4 = GameCanvas.px + this.lastClickCmx;
                              int j5 = GameCanvas.py + this.lastClickCmy;
                              Char.myCharz();
                              IMapObject imapobject;
                              if ((imapobject = this.findClickToItem(i4, j5)) != null) {
                                 if (!(imapobject instanceof Mob) || isMeCanAttackMob((Mob)imapobject)) {
                                    if (this.checkClickToBotton(imapobject) || !imapobject.equals(Char.myCharz().npcFocus) && this.mobCapcha != null) {
                                       break label956;
                                    }

                                    Char c3;
                                    if ((
                                          !Char.myCharz().isAttacPlayerStatus()
                                             || Char.myCharz().charFocus == null
                                             || imapobject.equals(Char.myCharz().charFocus)
                                             || imapobject.equals(Char.myCharz().charFocus.mobMe)
                                             || !(imapobject instanceof Char)
                                             || (c3 = (Char)imapobject).cTypePk == 5
                                             || c3.isAttacPlayerStatus()
                                       )
                                       && (TileMap.mapID != 51 || !imapobject.equals(Char.myCharz().npcFocus))) {
                                       this.doDoubleClickToObj(imapobject);
                                       break label956;
                                    }
                                 }
                              } else if (this.isClickPopUp(i4, j5) || this.isClickInfo2(i4, j5)) {
                                 break label956;
                              }

                              this.checkClickMoveTo(i4, j5);
                           }
                        }

                        if (GameCanvas.isPointerJustRelease) {
                           boolean flag4;
                           label1294: {
                              int k5 = GameCanvas.px + cmx;
                              int i6 = GameCanvas.py + cmy;
                              Char.myCharz();
                              IMapObject imapobject1;
                              if ((imapobject1 = this.findClickToItem(k5, i6)) != null) {
                                 Char c0;
                                 if (Char.myCharz().isAttacPlayerStatus()
                                    && Char.myCharz().charFocus != null
                                    && !imapobject1.equals(Char.myCharz().charFocus)
                                    && !imapobject1.equals(Char.myCharz().charFocus.mobMe)
                                    && imapobject1 instanceof Char
                                    && (c0 = (Char)imapobject1).cTypePk != 5
                                    && !c0.isAttacPlayerStatus()) {
                                    this.checkClickMoveTo(k5, i6);
                                 } else {
                                    if (Char.myCharz().mobFocus == imapobject1 || Char.myCharz().itemFocus == imapobject1) {
                                       this.doDoubleClickToObj(imapobject1);
                                       flag4 = true;
                                       break label1294;
                                    }

                                    if (TileMap.mapID == 51 && imapobject1.equals(Char.myCharz().npcFocus)) {
                                       this.checkClickMoveTo(k5, i6);
                                    } else {
                                       if (Char.myCharz().skillPaint != null
                                          || Char.myCharz().arr != null
                                          || Char.myCharz().dart != null
                                          || Char.myCharz().skillInfoPaint() != null) {
                                          flag4 = false;
                                          break label1294;
                                       }

                                       Char.myCharz().focusManualTo(imapobject1);
                                       imapobject1.stopMoving();
                                    }
                                 }
                              }

                              flag4 = false;
                           }

                           this.isLastClickOnObject = flag4;
                           this.lastClickTime = k1;
                           this.lastClickCmx = cmx;
                           this.lastClickCmy = cmy;
                           GameCanvas.isPointerJustRelease = false;
                        }
                     }
                  }
               }

               if (Char.myCharz().cmdMenu != null && Char.myCharz().cmdMenu.isPointerPressInside()) {
                  Char.myCharz().cmdMenu.performAction();
               }

               if (Char.myCharz().skillPaint == null) {
                  if (Char.myCharz().statusMe == 1) {
                     if (GameCanvas.keyPressed[5]) {
                        GameCanvas.keyPressed[5] = false;
                        this.doFire(false, false);
                     } else if (GameCanvas.keyHold[2]) {
                        if (!Char.myCharz().isLockMove) {
                           boolean flag3 = false;
                           if (Char.myCharz().cx - Char.myCharz().cxSend != 0 || Char.myCharz().cy - Char.myCharz().cySend != 0) {
                              Service.gI().charMove();
                           }

                           Char.myCharz().cvy = -10;
                           Char.myCharz().cvx = 0;
                           Char.myCharz().statusMe = 3;
                           Char.myCharz().cp1 = 0;
                        }
                     } else if (GameCanvas.keyHold[4]) {
                        isAutoPlay = false;
                        Char.myCharz().unusedMoveFlag = false;
                        if (Char.myCharz().cdir == 1) {
                           Char.myCharz().cdir = -1;
                        } else if (!Char.myCharz().isLockMove) {
                           if (Char.myCharz().cx - Char.myCharz().cxSend != 0) {
                              Service.gI().charMove();
                           }

                           Char.myCharz().statusMe = 2;
                           Char.myCharz().cvx = -Char.myCharz().cspeed;
                        }

                        Char.myCharz().holder = false;
                     } else if (GameCanvas.keyHold[6]) {
                        isAutoPlay = false;
                        Char.myCharz().unusedMoveFlag = false;
                        if (Char.myCharz().cdir == -1) {
                           Char.myCharz().cdir = 1;
                        } else if (!Char.myCharz().isLockMove) {
                           if (Char.myCharz().cx - Char.myCharz().cxSend != 0) {
                              Service.gI().charMove();
                           }

                           Char.myCharz().statusMe = 2;
                           Char.myCharz().cvx = Char.myCharz().cspeed;
                        }

                        Char.myCharz().holder = false;
                     }
                  } else if (Char.myCharz().statusMe == 2) {
                     if (GameCanvas.keyPressed[5]) {
                        GameCanvas.keyPressed[5] = false;
                        this.doFire(false, true);
                     } else if (!GameCanvas.keyHold[2]) {
                        if (GameCanvas.keyHold[4]) {
                           isAutoPlay = false;
                           if (Char.myCharz().cdir == 1) {
                              Char.myCharz().cdir = -1;
                           } else {
                              Char c1 = Char.myCharz();
                              int j4 = -Char.myCharz().cspeed;
                              Char.myCharz();
                              c1.cvx = j4;
                           }
                        } else if (GameCanvas.keyHold[6]) {
                           isAutoPlay = false;
                           if (Char.myCharz().cdir == -1) {
                              Char.myCharz().cdir = 1;
                           } else {
                              Char c2 = Char.myCharz();
                              int k4 = Char.myCharz().cspeed;
                              Char.myCharz();
                              c2.cvx = k4;
                           }
                        }
                     } else {
                        if (Char.myCharz().cx - Char.myCharz().cxSend != 0 || Char.myCharz().cy - Char.myCharz().cySend != 0) {
                           Service.gI().charMove();
                        }

                        Char.myCharz().cvy = -10;
                        Char.myCharz().statusMe = 3;
                        Char.myCharz().cp1 = 0;
                     }
                  } else if (Char.myCharz().statusMe == 3) {
                     isAutoPlay = false;
                     if (GameCanvas.keyPressed[5]) {
                        GameCanvas.keyPressed[5] = false;
                        this.doFire(false, true);
                     }

                     if (!GameCanvas.keyHold[4] && (!GameCanvas.keyHold[1] || this.mobCapcha != null)) {
                        if (GameCanvas.keyHold[6] || GameCanvas.keyHold[3] && this.mobCapcha == null) {
                           if (Char.myCharz().cdir == -1) {
                              Char.myCharz().cdir = 1;
                           } else {
                              Char.myCharz().cvx = Char.myCharz().cspeed;
                           }
                        }
                     } else if (Char.myCharz().cdir == 1) {
                        Char.myCharz().cdir = -1;
                     } else {
                        Char.myCharz().cvx = -Char.myCharz().cspeed;
                     }

                     if ((GameCanvas.keyHold[2] || (GameCanvas.keyHold[1] || GameCanvas.keyHold[3]) && this.mobCapcha == null)
                        && Char.myCharz().canFly
                        && Char.myCharz().cMP > 0L
                        && Char.myCharz().cp1 < 8
                        && Char.myCharz().cvy > -4) {
                        Char.myCharz().cp1++;
                        Char.myCharz().cvy = -7;
                     }
                  } else if (Char.myCharz().statusMe == 4) {
                     if (GameCanvas.keyPressed[5]) {
                        GameCanvas.keyPressed[5] = false;
                        this.doFire(false, true);
                     }

                     if (GameCanvas.keyHold[2] && Char.myCharz().cMP > 0L && Char.myCharz().canFly) {
                        isAutoPlay = false;
                        if ((Char.myCharz().cx - Char.myCharz().cxSend != 0 || Char.myCharz().cy - Char.myCharz().cySend != 0)
                           && (Res.abs(Char.myCharz().cx - Char.myCharz().cxSend) > 96 || Res.abs(Char.myCharz().cy - Char.myCharz().cySend) > 24)) {
                           Service.gI().charMove();
                        }

                        Char.myCharz().cvy = -10;
                        Char.myCharz().statusMe = 3;
                        Char.myCharz().cp1 = 0;
                     }

                     if (GameCanvas.keyHold[4]) {
                        isAutoPlay = false;
                        if (Char.myCharz().cdir == 1) {
                           Char.myCharz().cdir = -1;
                        } else {
                           Char.myCharz().cp1++;
                           Char.myCharz().cvx = -Char.myCharz().cspeed;
                           if (Char.myCharz().cp1 > 5 && Char.myCharz().cvy > 6) {
                              Char.myCharz().statusMe = 10;
                              Char.myCharz().cp1 = 0;
                              Char.myCharz().cvy = 0;
                           }
                        }
                     } else if (GameCanvas.keyHold[6]) {
                        isAutoPlay = false;
                        if (Char.myCharz().cdir == -1) {
                           Char.myCharz().cdir = 1;
                        } else {
                           Char.myCharz().cp1++;
                           Char.myCharz().cvx = Char.myCharz().cspeed;
                           if (Char.myCharz().cp1 > 5 && Char.myCharz().cvy > 6) {
                              Char.myCharz().statusMe = 10;
                              Char.myCharz().cp1 = 0;
                              Char.myCharz().cvy = 0;
                           }
                        }
                     }
                  } else if (Char.myCharz().statusMe == 10) {
                     if (GameCanvas.keyPressed[5]) {
                        GameCanvas.keyPressed[5] = false;
                        this.doFire(false, true);
                     }

                     if (Char.myCharz().canFly && Char.myCharz().cMP > 0L) {
                        if (!GameCanvas.keyHold[2]) {
                           if (GameCanvas.keyHold[4]) {
                              isAutoPlay = false;
                              if (Char.myCharz().cdir == 1) {
                                 Char.myCharz().cdir = -1;
                              } else {
                                 Char.myCharz().cvx = -(Char.myCharz().cspeed + 1);
                              }
                           } else if (GameCanvas.keyHold[6]) {
                              if (Char.myCharz().cdir == -1) {
                                 Char.myCharz().cdir = 1;
                              } else {
                                 Char.myCharz().cvx = Char.myCharz().cspeed + 1;
                              }
                           }
                        } else {
                           isAutoPlay = false;
                           if ((Char.myCharz().cx - Char.myCharz().cxSend != 0 || Char.myCharz().cy - Char.myCharz().cySend != 0)
                              && (Res.abs(Char.myCharz().cx - Char.myCharz().cxSend) > 96 || Res.abs(Char.myCharz().cy - Char.myCharz().cySend) > 24)) {
                              Service.gI().charMove();
                           }

                           Char.myCharz().cvy = -10;
                           Char.myCharz().statusMe = 3;
                           Char.myCharz().cp1 = 0;
                        }
                     }
                  } else if (Char.myCharz().statusMe == 7) {
                     if (GameCanvas.keyPressed[5]) {
                        GameCanvas.keyPressed[5] = false;
                     }

                     if (GameCanvas.keyHold[4]) {
                        isAutoPlay = false;
                        if (Char.myCharz().cdir == 1) {
                           Char.myCharz().cdir = -1;
                        } else {
                           Char.myCharz().cvx = -Char.myCharz().cspeed + 2;
                        }
                     } else if (GameCanvas.keyHold[6]) {
                        isAutoPlay = false;
                        if (Char.myCharz().cdir == -1) {
                           Char.myCharz().cdir = 1;
                        } else {
                           Char.myCharz().cvx = Char.myCharz().cspeed - 2;
                        }
                     }
                  }

                  if (GameCanvas.keyPressed[8] && GameCanvas.keyAsciiPress != 56) {
                     GameCanvas.keyPressed[8] = false;
                     Char.myCharz().delayFall = 0;
                  }

                  if (GameCanvas.keyPressed[10]) {
                     GameCanvas.keyPressed[10] = false;
                     this.doUseHP();
                  }

                  if (GameCanvas.keyAsciiPress != 0) {
                     if (this.mobCapcha == null) {
                        if (TField.isQwerty) {
                           if (GameCanvas.keyAsciiPress == 113) {
                              if (keySkill[0] != null) {
                                 this.doSelectSkill(keySkill[0], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 119) {
                              if (keySkill[1] != null) {
                                 this.doSelectSkill(keySkill[1], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 101) {
                              if (keySkill[2] != null) {
                                 this.doSelectSkill(keySkill[2], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 114) {
                              if (keySkill[3] != null) {
                                 this.doSelectSkill(keySkill[3], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 116) {
                              if (keySkill[4] != null) {
                                 this.doSelectSkill(keySkill[4], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 121) {
                              if (keySkill[5] != null) {
                                 this.doSelectSkill(keySkill[5], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 117) {
                              if (keySkill[6] != null) {
                                 this.doSelectSkill(keySkill[6], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 105) {
                              if (keySkill[7] != null) {
                                 this.doSelectSkill(keySkill[7], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 111) {
                              if (keySkill[8] != null) {
                                 this.doSelectSkill(keySkill[8], true);
                              }
                           } else if (GameCanvas.keyAsciiPress == 112) {
                              if (keySkill[9] != null) {
                                 this.doSelectSkill(keySkill[9], true);
                              }
                           } else if (GameCanvas.keyAsciiPress != 50 && GameCanvas.keyAsciiPress != 53) {
                              ModSettingInput.resetChatField();
                              ChatTextField.gI().startChat(GameCanvas.keyAsciiPress, this, "");
                           }
                        } else if (!GameCanvas.isMoveNumberPad) {
                           ModSettingInput.resetChatField();
                           ChatTextField.gI().startChat(GameCanvas.keyAsciiPress, this, "");
                        } else if (GameCanvas.keyAsciiPress == 55) {
                           if (keySkill[0] != null) {
                              this.doSelectSkill(keySkill[0], true);
                           }
                        } else if (GameCanvas.keyAsciiPress == 56) {
                           if (keySkill[1] != null) {
                              this.doSelectSkill(keySkill[1], true);
                           }
                        } else if (GameCanvas.keyAsciiPress == 57) {
                           if (keySkill[2] != null) {
                              this.doSelectSkill(keySkill[2], true);
                           }
                        } else if (GameCanvas.keyAsciiPress == 49) {
                           if (keySkill[3] != null) {
                              this.doSelectSkill(keySkill[3], true);
                           }
                        } else if (GameCanvas.keyAsciiPress == 51) {
                           if (keySkill[4] != null) {
                              this.doSelectSkill(keySkill[4], true);
                           }
                        } else if (GameCanvas.keyAsciiPress == 48) {
                           ChatTextField.gI().startChat("");
                        }
                     } else {
                        char[] achar = this.keyInput.toCharArray();
                        MyVector myvector = new MyVector("");

                        for (int l5 = 0; l5 < achar.length; l5++) {
                           myvector.addElement(String.valueOf(achar[l5]));
                        }

                        myvector.removeElementAt(0);
                        String s;
                        if ((s = String.valueOf((char)GameCanvas.keyAsciiPress)).equals("") || s == null || s.equals("\n")) {
                           s = "-";
                        }

                        myvector.insertElementAt(s, myvector.size());
                        this.keyInput = "";

                        for (int j6 = 0; j6 < myvector.size(); j6++) {
                           this.keyInput = this.keyInput + ((String)myvector.elementAt(j6)).toUpperCase();
                        }

                        Service.gI().mobCapcha((char)GameCanvas.keyAsciiPress);
                     }

                     GameCanvas.keyAsciiPress = 0;
                  }

                  GameCanvas.clearKeyPressed();
               }
            }
         }
      }
   }

   public static void paintPhuBanBar(mGraphics g, int x, int y, int width) {
      if (infoPhuBan != null && !isPaintOther && isPaintRada == 1 && !GameCanvas.panel.isShow && isShowPhuBanInfo()) {
         if (width < fraPveBar1.frameWidth + (fraPveBar0.frameWidth << 2)) {
            width = fraPveBar1.frameWidth + (fraPveBar0.frameWidth << 2);
         }

         if (x > GameCanvas.w - width / 2) {
            x = GameCanvas.w - width / 2;
         }

         if (x < mGraphics.getImageWidth(imgKhung) + width / 2 + 10) {
            x = mGraphics.getImageWidth(imgKhung) + width / 2 + 10;
         }

         y = fraPveBar0.frameHeight;
         int i = y + 0 + mGraphics.getImageHeight(imgCharLife) / 2 + 2;
         int j = fraPveBar1.frameWidth;
         int k = width / 2 - j / 2;
         width = x - width / 2;
         int l = x + j / 2;
         int i1;
         int j1 = (i1 = k - fraPveBar0.frameWidth) / fraPveBar0.frameWidth;
         if (i1 % fraPveBar0.frameWidth > 0) {
            j1++;
         }

         for (int k1 = 0; k1 < j1; k1++) {
            if (k1 < j1 - 1) {
               fraPveBar0.drawFrame(1, width + fraPveBar0.frameWidth + k1 * fraPveBar0.frameWidth, 3, 0, 0, g);
            } else {
               fraPveBar0.drawFrame(1, width + i1, 3, 0, 0, g);
            }

            if (k1 < j1 - 1) {
               fraPveBar0.drawFrame(1, l + k1 * fraPveBar0.frameWidth, 3, 0, 0, g);
            } else {
               fraPveBar0.drawFrame(1, l + i1 - fraPveBar0.frameWidth, 3, 0, 0, g);
            }
         }

         fraPveBar0.drawFrame(0, width, 3, 2, 0, g);
         fraPveBar0.drawFrame(0, l + i1, 3, 0, 0, g);
         if (infoPhuBan.pointTeam1 > 0) {
            byte b1 = 2;
            byte b0 = 3;
            if (infoPhuBan.colorTeam1 == 4) {
               b1 = 4;
               b0 = 5;
            }

            int l1;
            if ((l1 = infoPhuBan.pointTeam1 * k / infoPhuBan.maxPoint) < 0) {
               l1 = 0;
            }

            if (l1 > k) {
               l1 = k;
            }

            g.setClip(width + k - l1, 3, l1, y);

            for (int i2 = 0; i2 < j1; i2++) {
               if (i2 < j1 - 1) {
                  fraPveBar0.drawFrame(b0, width + fraPveBar0.frameWidth + i2 * fraPveBar0.frameWidth, 3, 0, 0, g);
               } else {
                  fraPveBar0.drawFrame(b0, width + i1, 3, 0, 0, g);
               }
            }

            fraPveBar0.drawFrame(b1, width, 3, 2, 0, g);
            GameCanvas.resetTrans(g);
         }

         if (infoPhuBan.pointTeam2 > 0) {
            byte b2 = 2;
            byte b3 = 3;
            if (infoPhuBan.colorTeam2 == 4) {
               b2 = 4;
               b3 = 5;
            }

            int k2;
            if ((k2 = infoPhuBan.pointTeam2 * k / infoPhuBan.maxPoint) < 0) {
               k2 = 0;
            }

            if (k2 > k) {
               k2 = k;
            }

            g.setClip(l, 3, k2, y);

            for (int l2 = 0; l2 < j1; l2++) {
               if (l2 < j1 - 1) {
                  fraPveBar0.drawFrame(b3, l + l2 * fraPveBar0.frameWidth, 3, 0, 0, g);
               } else {
                  fraPveBar0.drawFrame(b3, l + i1 - fraPveBar0.frameWidth, 3, 0, 0, g);
               }
            }

            fraPveBar0.drawFrame(b2, l + i1, 3, 0, 0, g);
            GameCanvas.resetTrans(g);
         }

         fraPveBar1.drawFrame(0, x - j / 2, 0, 0, 0, g);
         String s = mSystem.getTimeCountDown(infoPhuBan.timeStart, infoPhuBan.maxTime, true, false);
         mFont.tahoma_7b_yellow.drawString(g, s, x + 1, 0 + fraPveBar1.frameHeight / 2 - mFont.tahoma_7b_green2.getWidth() / 2, 2);
         Panel.setTextColor(infoPhuBan.colorTeam1, 1).drawStringBd(g, infoPhuBan.nameTeam1, x - 5, i + 5, 1, mFont.tahoma_7b_dark);
         Panel.setTextColor(infoPhuBan.colorTeam2, 1).drawStringBd(g, infoPhuBan.nameTeam2, x + 5, i + 5, 0, mFont.tahoma_7b_dark);
         if (infoPhuBan.typePB != 0) {
            int j2 = 0 + y / 2 - 2;
            mFont.bigNumber_While.drawString(g, "" + infoPhuBan.pointTeam1, width + k / 2, j2, 2);
            mFont.bigNumber_While.drawString(g, "" + infoPhuBan.pointTeam2, l + k / 2, j2, 2);
         }

         g.drawImage(imgVS, x, 0 + fraPveBar1.frameHeight + 2, 3);
         if (infoPhuBan.typePB == 0) {
            paintCharLives(g, infoPhuBan.maxLife, infoPhuBan.lifeTeam1, x - 13, infoPhuBan.lifeTeam2, x + 13, i);
         }
      }
   }

   public final void switchToMe() {
      ServerListScreen.isWait = false;
      if (BackgroudEffect.isHaveRain()) {
         SoundMn.gI();
      }

      LoginScr.isContinueToLogin = false;
      Char.isLoadingMap = false;
      if (!isPaintOther) {
         Service.gI().finishLoadMap();
      }

      if (TileMap.isTrainingMap() && CreateCharScr.isCreateChar) {
         CreateCharScr.isCreateChar = false;
         super.right = null;
      }

      info1.isUpdate = true;
      info2.isUpdate = true;
      isLoadAllData = true;
      this.updateTick = 0;
      isPaintOther = false;
      super.switchToMe();
   }

   public final void callRongThan(int x, int y) {
      Res.outz("VE RONG THAN O VI TRI x= " + x + " y=" + y);
      this.doiMauTroi();
      EffecMn.addEff(new Effect(this.isRongNamek ? 25 : 17, x, y - 77, 2, -1, 1));
   }

   public static void sendKeySkill() {
      byte[] abyte = new byte[keySkill.length];

      for (int i = 0; i < keySkill.length; i++) {
         if (keySkill[i] == null) {
            abyte[i] = -1;
         } else {
            abyte[i] = keySkill[i].template.id;
         }
      }

      Service.gI().changeOnKeyScr(abyte);
   }

   public final void doiMauTroi() {
      this.isRongThanXuatHien = true;
      this.mautroi = mGraphics.blendColor(0.4F, 0, GameCanvas.colorTop[GameCanvas.colorTop.length - 1]);
   }

   public void checkClickMoveTo(int x, int y) {
      if (!gamePad.disableClickMove()) {
         Char.myCharz();
         if (x < TileMap.pxw && x > TileMap.pxw - 32) {
            Char.myCharz().currentMovePoint = new MovePoint(TileMap.pxw, y);
         } else if (x < 32 && x > 0) {
            Char.myCharz().currentMovePoint = new MovePoint(0, y);
         } else {
            this.xClick = x;
            this.yClick = y;
            this.isClickOnLand = false;
            Char.myCharz().delayFall = 0;
            x = Char.myCharz().canFly && Char.myCharz().cMP > 0L ? 0 : 1000;
            if (this.yClick <= Char.myCharz().cy || Res.abs(this.xClick - Char.myCharz().cx) >= 12) {
               for (int b0 = 0; b0 < x + 60 && this.yClick + b0 < TileMap.pxh - 24; b0 += 24) {
                  if (TileMap.tileTypeAt(this.xClick, this.yClick + b0, 2)) {
                     this.yClick = TileMap.tileYofPixel(this.yClick + b0);
                     this.isClickOnLand = true;
                     break;
                  }
               }

               for (int b1 = 0; b1 < x + 40; b1 += 24) {
                  if (TileMap.tileTypeAt(this.xClick, this.yClick - b1, 2)) {
                     this.yClick = TileMap.tileYofPixel(this.yClick - b1);
                     this.isClickOnLand = true;
                     break;
                  }
               }

               this.isClickMoveEffect = true;
               Char.myCharz().delayFall = 0;
               if (!this.isClickOnLand && this.yClick < Char.myCharz().cy - 50) {
                  Char.myCharz().delayFall = 20;
               }

               this.auto = 0;
               if (Char.myCharz().holder) {
                  Char.myCharz().removeHoleEff();
               }

               Char.myCharz().currentMovePoint = new MovePoint(this.xClick, this.yClick);
               Char.myCharz().cdir = Char.myCharz().cx - Char.myCharz().currentMovePoint.xEnd > 0 ? -1 : 1;
               Char.myCharz().endMovePointCommand = null;
               isAutoPlay = false;
            }
         }
      }
   }

   public void startYesNoPopUp(String info, Command cmdYes, Command cmdNo) {
      this.popUpYesNo = new PopUpYesNo();
      this.popUpYesNo.setPopUp(info, cmdYes, cmdNo);
   }

   public static void paintOngMauPercent(Image img0, Image img1, Image img2, float x, float y, int size, float pixelPercent, mGraphics g) {
      size = g.getClipX();
      int i = g.getClipY();
      int j = g.getClipWidth();
      int k = g.getClipHeight();
      g.setClip((int)x, (int)y, (int)pixelPercent, 13);

      for (int l = 0; l < 4; l++) {
         g.drawImage(img1, x + (l + 1) * 15, y, 0);
      }

      g.drawImage(img0, x, y, 0);
      g.drawImage(img1, x + 100.0F - 30.0F, y, 0);
      g.drawImage(img2, x + 100.0F - 15.0F, y, 0);
      g.setClip(size, i, j, k);
   }

   public void doUseSkill(Skill skill, boolean isShortcut) {
      if (TileMap.mapID != 112 && TileMap.mapID != 113 || Char.myCharz().cTypePk != 0) {
         if (Char.myCharz().isSelectingSkillUseAlone()) {
            this.doUseSkillNotFocus(skill);
         } else {
            this.selectedIndexSkill = -1;
            if (skill != null) {
               Service.gI().selectSkill(skill.template.id);
               this.resetButton();
               Char.myCharz().myskill = skill;
               this.doFire(isShortcut, true);
            }
         }
      }
   }

   public boolean isClickPopUp(int x, int y) {
      for (int i = 0; i < PopUp.vPopups.size(); i++) {
         PopUp popup = (PopUp)PopUp.vPopups.elementAt(i);
         if (isPointInRect(x, y, popup.cx, popup.cy, popup.cw, popup.ch)) {
            if (popup.cy <= 24 && TileMap.isInAirMap() && Char.myCharz().cTypePk != 0) {
               return false;
            }

            if (popup.isPaint) {
               popup.doClick(10);
               return true;
            }
         }
      }

      return false;
   }

   public void paintImageBarRight(mGraphics g, Char c) {
      int i = (int)(c.cHP * hpBarW / c.cHPFull);
      int j = (int)(c.cMP * mpBarW / c.cMPFull);
      int k = (int)(this.dHP * hpBarW / c.cHPFull);
      int l = (int)(this.dMP * mpBarW / c.cMPFull);
      g.setClip(GameCanvas.w / 2 + 58 - mGraphics.getImageWidth(imgPanel), 0, 95, 100);
      g._drawRegion(imgPanel, 0, 0, mGraphics.getImageWidth(imgPanel), mGraphics.getImageHeight(imgPanel), 2, GameCanvas.w / 2 + 60, 0, 24);
      g.setClip((int)(GameCanvas.w / 2 + 60 - 83 - hpBarW + hpBarW - k), 5, k, 10);
      g.drawImage(imgHPLost, GameCanvas.w / 2 + 60 - 83, 5, 24);
      g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      g.setClip((int)(GameCanvas.w / 2 + 60 - 83 - hpBarW + hpBarW - i), 5, i, 10);
      g.drawImage(imgHP, GameCanvas.w / 2 + 60 - 83, 5, 24);
      g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      g.setClip((int)(GameCanvas.w / 2 + 60 - 83 - mpBarW + hpBarW - l), 20, l, 6);
      g.drawImage(imgMPLost, GameCanvas.w / 2 + 60 - 83, 20, 24);
      g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      g.setClip((int)(GameCanvas.w / 2 + 60 - 83 - mpBarW + hpBarW - j), 20, j, 6);
      g.drawImage(arrItemBag, GameCanvas.w / 2 + 60 - 83, 20, 24);
      g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
   }

   public final void onCancelChat() {
      ModSettingInput.closeIfModInput();
   }

   public void doFire(boolean isFireByShortCut, boolean skipWaypoint) {
      if (Char.myCharz().charFocus != null
         && Char.myCharz().charFocus.cy >= Char.myCharz().cy + 48
         && TileMap.tileTypeAt(Char.myCharz().cx, Char.myCharz().cy, 2)) {
         this.auto = 0;
         Char.myCharz().currentMovePoint = null;
         Char.isLockKey = false;
         Char.myCharz().isLockMove = false;
      } else {
         Res.outz("do fire");
         fireCount++;
         Waypoint waypoint = Char.myCharz().isInEnterOfflinePoint();
         Waypoint waypoint1 = Char.myCharz().isInEnterOnlinePoint();
         if (skipWaypoint
            || waypoint == null
            || Char.myCharz().mobFocus != null && (Char.myCharz().mobFocus == null || Char.myCharz().mobFocus.templateId != 0)) {
            if (skipWaypoint
               || waypoint1 == null
               || Char.myCharz().mobFocus != null && (Char.myCharz().mobFocus == null || Char.myCharz().mobFocus.templateId != 0)) {
               if ((TileMap.mapID != 51 || Char.myCharz().npcFocus == null) && Char.myCharz().statusMe != 14) {
                  Char.myCharz().cvx = Char.myCharz().cvy = 0;
                  if (Char.myCharz().isSelectingSkillUseAlone() && Char.myCharz().focusToAttack()) {
                     if (this.checkSkillValid()) {
                        Char.myCharz();
                        Char.myCharz();
                        Char.useSelectedSkill();
                     }
                  } else {
                     boolean flag;
                     if (this.checkClickToBotton(Char.myCharz().charFocus)) {
                        flag = false;
                     } else if (this.checkClickToBotton(Char.myCharz().mobFocus)) {
                        flag = false;
                     } else if (this.checkClickToBotton(Char.myCharz().npcFocus)) {
                        flag = false;
                     } else if (ChatTextField.gI().isShow) {
                        flag = false;
                     } else {
                        label473: {
                           if (!InfoDlg.isLock) {
                              Char.myCharz();
                              if (!Char.isLockKey) {
                                 if (Char.myCharz().myskill != null && Char.myCharz().myskill.template.id == 6 && Char.myCharz().itemFocus != null) {
                                    this.pickItem();
                                    flag = false;
                                 } else if (Char.myCharz().myskill != null
                                    && Char.myCharz().myskill.template.type == 2
                                    && Char.myCharz().npcFocus == null
                                    && Char.myCharz().myskill.template.id != 6) {
                                    flag = this.checkSkillValid();
                                 } else if (Char.myCharz().skillPaint == null
                                    && (
                                       Char.myCharz().mobFocus != null
                                          || Char.myCharz().npcFocus != null
                                          || Char.myCharz().charFocus != null
                                          || Char.myCharz().itemFocus != null
                                    )) {
                                    if (Char.myCharz().mobFocus != null) {
                                       if (Char.myCharz().mobFocus.isBigBoss() && Char.myCharz().mobFocus.status == 4) {
                                          Char.myCharz().mobFocus = null;
                                          Char.myCharz().currentMovePoint = null;
                                       }

                                       isAutoPlay = true;
                                       if (!isMeCanAttackMob(Char.myCharz().mobFocus)) {
                                          flag = false;
                                          break label473;
                                       }

                                       if (this.mobCapcha != null) {
                                          flag = false;
                                          break label473;
                                       }

                                       if (Char.myCharz().myskill == null) {
                                          flag = false;
                                          break label473;
                                       }

                                       if (Char.myCharz().isSelectingSkillUseAlone()) {
                                          flag = false;
                                          break label473;
                                       }

                                       int j1 = -1;
                                       int l1 = Res.abs(Char.myCharz().cx - cmx) * mGraphics.zoomLevel;
                                       if (Char.myCharz().charFocus != null) {
                                          j1 = Res.abs(Char.myCharz().cx - Char.myCharz().charFocus.cx) * mGraphics.zoomLevel;
                                       } else if (Char.myCharz().mobFocus != null) {
                                          j1 = Res.abs(Char.myCharz().cx - Char.myCharz().mobFocus.x) * mGraphics.zoomLevel;
                                       }

                                       if ((
                                             Char.myCharz().mobFocus.status == 1
                                                || Char.myCharz().mobFocus.status == 0
                                                || Char.myCharz().myskill.template.type == 4
                                                || j1 == -1
                                                || j1 > l1
                                          )
                                          && Char.myCharz().myskill.template.type == 4) {
                                          if (Char.myCharz().mobFocus.x < Char.myCharz().cx) {
                                             Char.myCharz().cdir = -1;
                                          } else {
                                             Char.myCharz().cdir = 1;
                                          }

                                          this.doSelectSkill(Char.myCharz().myskill, true);
                                       }

                                       if (!this.checkSkillValid()) {
                                          flag = false;
                                          break label473;
                                       }

                                       if (Char.myCharz().cx < Char.myCharz().mobFocus.getX()) {
                                          Char.myCharz().cdir = 1;
                                       } else {
                                          Char.myCharz().cdir = -1;
                                       }

                                       int k2 = Math.abs(Char.myCharz().cx - Char.myCharz().mobFocus.getX());
                                       l1 = Math.abs(Char.myCharz().cy - Char.myCharz().mobFocus.getY());
                                       Char.myCharz().cvx = 0;
                                       if (k2 > Char.myCharz().myskill.dx || l1 > Char.myCharz().myskill.dy) {
                                          boolean flag4 = false;
                                          if (Char.myCharz().mobFocus instanceof BigBoss || Char.myCharz().mobFocus instanceof BigBoss2) {
                                             flag4 = true;
                                          }

                                          j1 = (Char.myCharz().myskill.dx - (flag4 ? 50 : 20)) * (Char.myCharz().cx > Char.myCharz().mobFocus.getX() ? 1 : -1);
                                          if (k2 <= Char.myCharz().myskill.dx) {
                                             j1 = 0;
                                          }

                                          Char.myCharz().currentMovePoint = new MovePoint(Char.myCharz().mobFocus.getX() + j1, Char.myCharz().mobFocus.getY());
                                          Char.myCharz().endMovePointCommand = new Command((String)null, (IActionListener)null, 8002, null);
                                          GameCanvas.clearKeyHold();
                                          GameCanvas.clearKeyPressed();
                                          flag = false;
                                          break label473;
                                       }

                                       if (Char.myCharz().myskill.template.id != 20) {
                                          if (l1 > k2
                                             && Res.abs(Char.myCharz().cy - Char.myCharz().mobFocus.getY()) > 30
                                             && Char.myCharz().mobFocus.getTemplate().type == 4) {
                                             Char.myCharz().currentMovePoint = new MovePoint(
                                                Char.myCharz().cx + Char.myCharz().cdir, Char.myCharz().mobFocus.getY()
                                             );
                                             Char.myCharz().endMovePointCommand = new Command((String)null, (IActionListener)null, 8002, null);
                                             GameCanvas.clearKeyHold();
                                             GameCanvas.clearKeyPressed();
                                             flag = false;
                                             break label473;
                                          }

                                          byte b1 = 20;
                                          boolean flag2 = false;
                                          if (Char.myCharz().mobFocus instanceof BigBoss || Char.myCharz().mobFocus instanceof BigBoss2) {
                                             flag2 = true;
                                          }

                                          if (Char.myCharz().myskill.dx > 100) {
                                             b1 = 60;
                                             if (k2 < 20) {
                                                Char.myCharz().setAfterImage(Char.myCharz().cx, Char.myCharz().cy, 10);
                                             }
                                          }

                                          Res.outz("dt= " + b1);
                                          boolean flag5 = false;
                                          if ((TileMap.tileTypeAtPixel(Char.myCharz().cx, Char.myCharz().cy + 3) & 2) == 2) {
                                             int l = Char.myCharz().cx > Char.myCharz().mobFocus.getX() ? 1 : -1;
                                             if ((TileMap.tileTypeAtPixel(Char.myCharz().mobFocus.getX() + b1 * l, Char.myCharz().cy + 3) & 2) != 2) {
                                                flag5 = true;
                                             }
                                          }

                                          if (k2 <= b1 && !flag5) {
                                             if (Char.myCharz().cx > Char.myCharz().mobFocus.getX()) {
                                                int l2 = Char.myCharz().mobFocus.getX() + b1 + (skipWaypoint ? 30 : 0);
                                                k2 = Char.myCharz().mobFocus.getX();
                                                flag2 = false;

                                                while (k2 < l2) {
                                                   if (TileMap.tileTypeAtPixel(k2, Char.myCharz().cy + 3) == 8
                                                      || TileMap.tileTypeAtPixel(k2, Char.myCharz().cy + 3) == 4) {
                                                      flag2 = true;
                                                      break;
                                                   }

                                                   k2 += 24;
                                                }

                                                if (skipWaypoint) {
                                                   Char.myCharz().cx = k2 - 24;
                                                } else {
                                                   Char.myCharz().cx = l2;
                                                }

                                                Char.myCharz().cdir = -1;
                                             } else {
                                                int i3 = Char.myCharz().mobFocus.getX() - b1 - (skipWaypoint ? 30 : 0);
                                                k2 = Char.myCharz().mobFocus.getX();
                                                flag2 = false;

                                                while (k2 > i3) {
                                                   if (TileMap.tileTypeAtPixel(k2, Char.myCharz().cy + 3) == 8
                                                      || TileMap.tileTypeAtPixel(k2, Char.myCharz().cy + 3) == 4) {
                                                      flag2 = true;
                                                      break;
                                                   }

                                                   k2 -= 24;
                                                }

                                                if (skipWaypoint) {
                                                   Char.myCharz().cx = k2 + 24;
                                                } else {
                                                   Char.myCharz().cx = i3;
                                                }

                                                Char.myCharz().cdir = 1;
                                             }

                                             Service.gI().charMove();
                                          }

                                          GameCanvas.clearKeyHold();
                                          GameCanvas.clearKeyPressed();
                                       }
                                    } else {
                                       if (Char.myCharz().npcFocus != null) {
                                          if (Char.myCharz().npcFocus.isHideNpc) {
                                             flag = false;
                                          } else {
                                             if (Char.myCharz().cx < Char.myCharz().npcFocus.cx) {
                                                Char.myCharz().cdir = 1;
                                             } else {
                                                Char.myCharz().cdir = -1;
                                             }

                                             if (Char.myCharz().cx < Char.myCharz().npcFocus.cx) {
                                                Char.myCharz().npcFocus.cdir = -1;
                                             } else {
                                                Char.myCharz().npcFocus.cdir = 1;
                                             }

                                             int i1 = Math.abs(Char.myCharz().cx - Char.myCharz().npcFocus.cx);
                                             if (Math.abs(Char.myCharz().cy - Char.myCharz().npcFocus.cy) > 40) {
                                                Char.myCharz().cy = Char.myCharz().npcFocus.cy - 40;
                                             }

                                             if (i1 < 60) {
                                                GameCanvas.clearKeyHold();
                                                GameCanvas.clearKeyPressed();
                                                if (this.tMenuDelay == 0) {
                                                   if (Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId == 0) {
                                                      if (Char.myCharz().taskMaint.index < 4 && Char.myCharz().npcFocus.template.npcTemplateId == 4) {
                                                         flag = false;
                                                         break label473;
                                                      }

                                                      if (Char.myCharz().taskMaint.index < 3 && Char.myCharz().npcFocus.template.npcTemplateId == 3) {
                                                         flag = false;
                                                         break label473;
                                                      }
                                                   }

                                                   this.tMenuDelay = 50;
                                                   InfoDlg.showWait();
                                                   Service.gI().charMove();
                                                   Service.gI().openMenu(Char.myCharz().npcFocus.template.npcTemplateId);
                                                }
                                             } else {
                                                int k1 = (20 + Res.r.nextInt(20)) * (Char.myCharz().cx > Char.myCharz().npcFocus.cx ? 1 : -1);
                                                Char.myCharz().currentMovePoint = new MovePoint(Char.myCharz().npcFocus.cx + k1, Char.myCharz().cy);
                                                Char.myCharz().endMovePointCommand = new Command((String)null, (IActionListener)null, 8002, null);
                                                GameCanvas.clearKeyHold();
                                                GameCanvas.clearKeyPressed();
                                             }

                                             flag = false;
                                          }
                                          break label473;
                                       }

                                       if (Char.myCharz().charFocus != null) {
                                          if (this.mobCapcha != null) {
                                             flag = false;
                                             break label473;
                                          }

                                          if (Char.myCharz().cx < Char.myCharz().charFocus.cx) {
                                             Char.myCharz().cdir = 1;
                                          } else {
                                             Char.myCharz().cdir = -1;
                                          }

                                          int i = Math.abs(Char.myCharz().cx - Char.myCharz().charFocus.cx);
                                          int j = Math.abs(Char.myCharz().cy - Char.myCharz().charFocus.cy);
                                          if (!Char.myCharz().isMeCanAttackOtherPlayer(Char.myCharz().charFocus)
                                             && !Char.myCharz().isSelectingSkillBuffToPlayer()) {
                                             if (i < 60 && j < 40) {
                                                Char.myCharz();
                                                this.addCharFocusMenu();
                                                if (!GameCanvas.isTouch
                                                   && Char.myCharz().charFocus.charID >= 0
                                                   && TileMap.mapID != 51
                                                   && TileMap.mapID != 52
                                                   && this.popUpYesNo == null) {
                                                   GameCanvas.panel.setTypePlayerMenu(Char.myCharz().charFocus);
                                                   GameCanvas.panel.show();
                                                   Service.gI().getPlayerMenu(Char.myCharz().charFocus.charID);
                                                   Service.gI().requestPlayerInfo(Char.myCharz().charFocus.charID);
                                                }
                                             } else {
                                                int j2 = (20 + Res.r.nextInt(20)) * (Char.myCharz().cx > Char.myCharz().charFocus.cx ? 1 : -1);
                                                Char.myCharz().currentMovePoint = new MovePoint(Char.myCharz().charFocus.cx + j2, Char.myCharz().charFocus.cy);
                                                Char.myCharz().endMovePointCommand = new Command((String)null, (IActionListener)null, 8002, null);
                                                GameCanvas.clearKeyHold();
                                                GameCanvas.clearKeyPressed();
                                             }

                                             flag = false;
                                             break label473;
                                          }

                                          if (Char.myCharz().myskill == null) {
                                             flag = false;
                                             break label473;
                                          }

                                          if (!this.checkSkillValid()) {
                                             flag = false;
                                             break label473;
                                          }

                                          if (Char.myCharz().cx < Char.myCharz().charFocus.cx) {
                                             Char.myCharz().cdir = 1;
                                          } else {
                                             Char.myCharz().cdir = -1;
                                          }

                                          Char.myCharz().cvx = 0;
                                          if (i > Char.myCharz().myskill.dx || j > Char.myCharz().myskill.dy) {
                                             int i2 = (Char.myCharz().myskill.dx - 20) * (Char.myCharz().cx > Char.myCharz().charFocus.cx ? 1 : -1);
                                             if (i <= Char.myCharz().myskill.dx) {
                                                i2 = 0;
                                             }

                                             Char.myCharz().currentMovePoint = new MovePoint(Char.myCharz().charFocus.cx + i2, Char.myCharz().charFocus.cy);
                                             Char.myCharz().endMovePointCommand = new Command((String)null, (IActionListener)null, 8002, null);
                                             GameCanvas.clearKeyHold();
                                             GameCanvas.clearKeyPressed();
                                             flag = false;
                                             break label473;
                                          }

                                          if (Char.myCharz().myskill.template.id != 20) {
                                             byte b0 = 20;
                                             if (Char.myCharz().myskill.dx > 60) {
                                                b0 = 60;
                                                if (i < 20) {
                                                   Char.myCharz().setAfterImage(Char.myCharz().cx, Char.myCharz().cy, 10);
                                                }
                                             }

                                             boolean flag1 = false;
                                             if ((TileMap.tileTypeAtPixel(Char.myCharz().cx, Char.myCharz().cy + 3) & 2) == 2) {
                                                int k = Char.myCharz().cx > Char.myCharz().charFocus.cx ? 1 : -1;
                                                if ((TileMap.tileTypeAtPixel(Char.myCharz().charFocus.cx + b0 * k, Char.myCharz().cy + 3) & 2) != 2) {
                                                   flag1 = true;
                                                }
                                             }

                                             if (i <= b0 && !flag1) {
                                                if (Char.myCharz().cx > Char.myCharz().charFocus.cx) {
                                                   Char.myCharz().cx = Char.myCharz().charFocus.cx + b0;
                                                   Char.myCharz().cdir = -1;
                                                } else {
                                                   Char.myCharz().cx = Char.myCharz().charFocus.cx - b0;
                                                   Char.myCharz().cdir = 1;
                                                }

                                                Service.gI().charMove();
                                             }

                                             GameCanvas.clearKeyHold();
                                             GameCanvas.clearKeyPressed();
                                          }
                                       } else if (Char.myCharz().itemFocus != null) {
                                          this.pickItem();
                                          flag = false;
                                          break label473;
                                       }
                                    }

                                    flag = true;
                                 } else {
                                    flag = false;
                                 }
                                 break label473;
                              }
                           }

                           flag = false;
                        }
                     }

                     if (flag) {
                        if (!Char.myCharz().isUseChargeSkill() || !Char.myCharz().focusToAttack()) {
                           boolean flag3 = TileMap.tileTypeAt(Char.myCharz().cx, Char.myCharz().cy, 2);
                           Char.myCharz().setSkillPaint(sks[Char.myCharz().myskill.skillId], flag3 ? 0 : 1);
                           if (flag3) {
                              Char.myCharz().delayFall = 20;
                           }

                           Char.myCharz();
                        } else if (this.checkSkillValid()) {
                           Char.myCharz();
                           Char.myCharz().useChargeSkillIfReady();
                        } else {
                           Char.myCharz().stopUseChargeSkill();
                        }
                     }
                  }

                  if (Char.myCharz().isSelectingSkillBuffToPlayer()) {
                     this.auto = 0;
                  }
               }
            } else {
               waypoint1.popup.command.performAction();
            }
         } else {
            waypoint.popup.command.performAction();
         }
      }
   }

   public final boolean isVS() {
      return TileMap.isVoDaiMap() && (Char.myCharz().cTypePk != 0 || TileMap.mapID == 130 && findCharVS1() != null && this.findCharVS2() != null);
   }

   public static void readDart() {
      DataInputStream datainputstream = null;

      try {
         short short1;
         darts = new DartInfo[short1 = (datainputstream = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NR_dart")))).readShort()];

         for (int i = 0; i < short1; i++) {
            darts[i] = new DartInfo();
            datainputstream.readShort();
            darts[i].nUpdate = datainputstream.readShort();
            darts[i].va = datainputstream.readShort() << 8;
            darts[i].xdPercent = datainputstream.readShort();
            short short2 = datainputstream.readShort();
            darts[i].tail = new short[short2];

            for (int j = 0; j < short2; j++) {
               darts[i].tail[j] = datainputstream.readShort();
            }

            short2 = datainputstream.readShort();
            darts[i].tailBorder = new short[short2];

            for (int l = 0; l < short2; l++) {
               darts[i].tailBorder[l] = datainputstream.readShort();
            }

            short2 = datainputstream.readShort();
            darts[i].xd2 = new short[short2];

            for (int i1 = 0; i1 < short2; i1++) {
               darts[i].xd2[i1] = datainputstream.readShort();
            }

            short2 = datainputstream.readShort();
            darts[i].xd1 = new short[short2];

            for (int j1 = 0; j1 < short2; j1++) {
               darts[i].xd1[j1] = datainputstream.readShort();
            }

            short2 = datainputstream.readShort();
            darts[i].head = new short[short2][];

            for (int k1 = 0; k1 < short2; k1++) {
               short short3 = datainputstream.readShort();
               darts[i].head[k1] = new short[short3];

               for (int k = 0; k < short3; k++) {
                  darts[i].head[k1][k] = datainputstream.readShort();
               }
            }

            short2 = datainputstream.readShort();
            darts[i].headBorder = new short[short2][];

            for (int l1 = 0; l1 < short2; l1++) {
               short short4 = datainputstream.readShort();
               darts[i].headBorder[l1] = new short[short4];

               for (int i2 = 0; i2 < short4; i2++) {
                  darts[i].headBorder[l1][i2] = datainputstream.readShort();
               }
            }
         }

         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         try {
            datainputstream.close();
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }
      }
   }

   public final void activeSuperPower(int x, int y) {
      if (!this.isSuperPower) {
         SoundMn.gI();
         Res.outz("ACTIVE SUPER POWER");
         this.isSuperPower = true;
         this.superPowerRadius = 0;
         this.superPowerSpeed = 0;
         this.xPower = x - cmx;
         this.yPower = y - cmy;
      }
   }

   public boolean isNotPaintTouchControl() {
      if (!GameCanvas.isTouchControl && GameCanvas.currentScreen == gI()) {
         return true;
      } else if (!GameCanvas.isTouch) {
         return true;
      } else if (ChatTextField.gI().isShow) {
         return true;
      } else {
         return InfoDlg.isShow
            ? true
            : GameCanvas.currentDialog != null || ChatPopup.currChatPopup != null || GameCanvas.menu.showMenu || GameCanvas.panel.isShow;
      }
   }

   public static Char findCharVS1() {
      for (int i = 0; i < vCharInMap.size(); i++) {
         Char c0;
         if ((c0 = (Char)vCharInMap.elementAt(i)).cTypePk != 0) {
            return c0;
         }
      }

      return null;
   }

   public static void readEfect() {
      DataInputStream datainputstream = null;

      try {
         short short1;
         efs = new EffectCharPaint[short1 = (datainputstream = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NR_effect")))).readShort()];

         for (int i = 0; i < short1; i++) {
            efs[i] = new EffectCharPaint();
            datainputstream.readShort();
            efs[i].arrEfInfo = new EffectInfoPaint[datainputstream.readByte()];

            for (int j = 0; j < efs[i].arrEfInfo.length; j++) {
               efs[i].arrEfInfo[j] = new EffectInfoPaint();
               efs[i].arrEfInfo[j].idImg = datainputstream.readShort();
               efs[i].arrEfInfo[j].dx = datainputstream.readByte();
               efs[i].arrEfInfo[j].dy = datainputstream.readByte();
            }
         }

         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         try {
            datainputstream.close();
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }
      }
   }

   public static Mob findMobInMap(int mobId) {
      for (int i = 0; i < vMob.size(); i++) {
         Mob mob;
         if ((mob = (Mob)vMob.elementAt(i)).mobId == mobId) {
            return mob;
         }
      }

      return null;
   }

   public static boolean isMapFize() {
      return TileMap.mapID >= 63;
   }

   public final void update() {
      TaiptMod.getInstance().update();
      if (GameCanvas.gameTick % 100 == 0 && TileMap.mapID == 137) {
         shock_scr = 30;
      }

      if (isAutoPlay && GameCanvas.gameTick % 20 == 0) {
         if (this.autoPlayDelay > 0) {
            this.autoPlayDelay--;
         }

         if (canAutoPlay
            && !isAutoPlaySuspended
            && Char.myCharz().statusMe != 14
            && Char.myCharz().statusMe != 5
            && !Char.myCharz().isCharge
            && !Char.myCharz().isFlyAndCharge
            && !Char.myCharz().isUseChargeSkill()) {
            boolean flag = false;

            for (int i = 0; i < vMob.size(); i++) {
               Mob mob;
               if ((mob = (Mob)vMob.elementAt(i)).status != 0 && mob.status != 1) {
                  flag = true;
               }
            }

            if (flag) {
               boolean flag1 = false;

               for (int l5 = 0; l5 < Char.myCharz().arrItemBag.length; l5++) {
                  Item item;
                  if ((item = Char.myCharz().arrItemBag[l5]) != null && item.template.type == 6) {
                     flag1 = true;
                     break;
                  }
               }

               if (!flag1 && GameCanvas.gameTick % 150 == 0) {
                  Service.gI().requestPean();
               }

               if (Char.myCharz().cHP <= Char.myCharz().cHPFull * 20L / 100L || Char.myCharz().cMP <= Char.myCharz().cMPFull * 20L / 100L) {
                  this.doUseHP();
               }

               if (Char.myCharz().mobFocus == null || Char.myCharz().mobFocus != null && Char.myCharz().mobFocus.isMobMe) {
                  for (int i6 = 0; i6 < vMob.size(); i6++) {
                     Mob mob1;
                     if ((mob1 = (Mob)vMob.elementAt(i6)).status != 0 && mob1.status != 1 && mob1.hp > 0L && !mob1.isMobMe) {
                        Char.myCharz().cx = mob1.x;
                        Char.myCharz().cy = mob1.y;
                        Char.myCharz().mobFocus = mob1;
                        Service.gI().charMove();
                        Res.outz("focus 1 con bossssssssssssssssssssssssssssssssssssssssssssssssss");
                        break;
                     }
                  }
               } else if (Char.myCharz().mobFocus.hp <= 0L || Char.myCharz().mobFocus.status == 1 || Char.myCharz().mobFocus.status == 0) {
                  Char.myCharz().mobFocus = null;
               }

               if (Char.myCharz().mobFocus != null
                  && this.autoPlayDelay == 0
                  && (
                     Char.myCharz().skillInfoPaint() == null
                        || Char.myCharz().indexSkill >= Char.myCharz().skillInfoPaint().length
                        || Char.myCharz().dart == null
                        || Char.myCharz().arr == null
                  )) {
                  Skill skill = null;
                  if (GameCanvas.isTouch) {
                     for (int j6 = 0; j6 < onScreenSkill.length; j6++) {
                        if (onScreenSkill[j6] != null
                           && !onScreenSkill[j6].paintCanNotUseSkill
                           && onScreenSkill[j6].template.id != 10
                           && onScreenSkill[j6].template.id != 11
                           && onScreenSkill[j6].template.id != 14
                           && onScreenSkill[j6].template.id != 23
                           && onScreenSkill[j6].template.id != 7
                           && Char.myCharz().skillInfoPaint() == null
                           && !onScreenSkill[j6].template.isSkillSpec()) {
                           long j;
                           if (onScreenSkill[j6].template.manaUseType == 2) {
                              j = 1L;
                           } else if (onScreenSkill[j6].template.manaUseType != 1) {
                              j = onScreenSkill[j6].manaUse;
                           } else {
                              j = onScreenSkill[j6].manaUse * Char.myCharz().cMPFull / 100L;
                           }

                           if (Char.myCharz().cMP >= j) {
                              if (skill == null) {
                                 skill = onScreenSkill[j6];
                              } else if (skill.coolDown < onScreenSkill[j6].coolDown) {
                                 skill = onScreenSkill[j6];
                              }
                           }
                        }
                     }

                     if (skill != null) {
                        this.doSelectSkill(skill, true);
                        this.doDoubleClickToObj(Char.myCharz().mobFocus);
                     }
                  } else {
                     for (int k6 = 0; k6 < keySkill.length; k6++) {
                        if (keySkill[k6] != null
                           && !keySkill[k6].paintCanNotUseSkill
                           && keySkill[k6].template.id != 10
                           && keySkill[k6].template.id != 11
                           && keySkill[k6].template.id != 14
                           && keySkill[k6].template.id != 23
                           && keySkill[k6].template.id != 7
                           && Char.myCharz().skillInfoPaint() == null) {
                           long l6;
                           if (keySkill[k6].template.manaUseType == 2) {
                              l6 = 1L;
                           } else if (keySkill[k6].template.manaUseType != 1) {
                              l6 = keySkill[k6].manaUse;
                           } else {
                              l6 = keySkill[k6].manaUse * Char.myCharz().cMPFull / 100L;
                           }

                           if (Char.myCharz().cMP >= l6) {
                              if (skill == null) {
                                 skill = keySkill[k6];
                              } else if (skill.coolDown < keySkill[k6].coolDown) {
                                 skill = keySkill[k6];
                              }
                           }
                        }
                     }

                     if (skill != null) {
                        this.doSelectSkill(skill, true);
                        this.doDoubleClickToObj(Char.myCharz().mobFocus);
                     }
                  }
               }
            }
         }
      }

      GameScr gamescr = this;
      if (this.luckyRollTimer != 0) {
         if ((luckyNowTick = System.currentTimeMillis()) - luckyLastTick > 1000L) {
            luckyLastTick = System.currentTimeMillis();
            luckyRollSeconds++;
         }

         if (luckyRollSeconds > 20) {
            for (int k = 0; k < gamescr.luckyNumbers.length; k++) {
               gamescr.luckyDisplayDigits[k] = gamescr.luckyNumbers[k];
            }

            gamescr.luckyRollTimer--;
            if (gamescr.luckyRollTimer == 0) {
               gamescr.luckyRoundInfo = "";
               info1.addInfo(gamescr.luckyResultMsg, 0);
               luckyRollSeconds = 0;
            }
         } else if (this.luckyRollIndex > this.luckyNumbers.length - 1) {
            this.luckyRollTimer--;
            if (this.luckyRollTimer == 0) {
               this.luckyRoundInfo = "";
               info1.addInfo(this.luckyResultMsg, 0);
            }
         } else {
            if (this.luckyRollIndex < this.luckyDisplayDigits.length) {
               if (this.luckyRollSpeeds[this.luckyRollIndex] == 15) {
                  if (this.luckyDisplayDigits[this.luckyRollIndex] == this.luckyNumbers[this.luckyRollIndex] - 1) {
                     this.luckyRollDelays[this.luckyRollIndex] = 10;
                  }

                  if (this.luckyDisplayDigits[this.luckyRollIndex] == this.luckyNumbers[this.luckyRollIndex]) {
                     this.luckyRollSpeeds[this.luckyRollIndex] = -1;
                     this.luckyRollIndex++;
                  }
               } else if (GameCanvas.gameTick % 5 == 0) {
                  this.luckyRollSpeeds[this.luckyRollIndex]++;
               }
            }

            for (int l = 0; l < gamescr.luckyNumbers.length; l++) {
               if (gamescr.luckyRollSpeeds[l] != -1) {
                  gamescr.luckyRollTicks[l]++;
                  if (gamescr.luckyRollTicks[l] > gamescr.luckyRollSpeeds[l] + gamescr.luckyRollDelays[l]) {
                     gamescr.luckyRollTicks[l] = 0;
                     gamescr.luckyDisplayDigits[l]++;
                     if (gamescr.luckyDisplayDigits[l] >= 10) {
                        gamescr.luckyDisplayDigits[l] = 0;
                     }
                  }
               }
            }
         }
      }

      SmallImage.update();
      this.updateTick++;
      if (this.updateTick == 100) {
         this.updateTick = 0;
      }

      try {
         if (LoginScr.isContinueToLogin) {
            LoginScr.isContinueToLogin = false;
         }

         if (tickMove == 1) {
            charMoveStartTime = System.currentTimeMillis();
         }

         if (tickMove == 100) {
            tickMove = 0;
            int i1 = (int)((charMoveEndTime = System.currentTimeMillis()) - charMoveStartTime) / 1000;
            Service.gI().checkMMove(i1);
         }

         if (lockTick > 0 && --lockTick == 0) {
            Controller.isStopReadMessage = false;
         }

         if (!isPaintOther) {
            if (cmx != cmtoX || cmy != cmtoY) {
               cmvx = cmtoX - cmx << 2;
               cmvy = cmtoY - cmy << 2;
               cmdx = cmdx + cmvx;
               cmx = cmx + (cmdx >> 4);
               cmdx &= 15;
               cmdy = cmdy + cmvy;
               cmy = cmy + (cmdy >> 4);
               cmdy &= 15;
               if (cmx < 24) {
                  cmx = 24;
               }

               if (cmx > cmxLim) {
                  cmx = cmxLim;
               }

               if (cmy < 0) {
                  cmy = 0;
               }

               if (cmy > cmyLim) {
                  cmy = cmyLim;
               }
            }

            if ((gssx = cmx / TileMap.size - 1) < 0) {
               gssx = 0;
            }

            gssy = cmy / TileMap.size;
            gssxe = gssx + gssw;
            gssye = gssy + gssh;
            if (gssy < 0) {
               gssy = 0;
            }

            if (gssye > TileMap.tmh - 1) {
               gssye = TileMap.tmh - 1;
            }

            if ((TileMap.gssx = (Char.myCharz().cx - 2 * gW) / TileMap.size) < 0) {
               TileMap.gssx = 0;
            }

            if ((TileMap.gssxe = TileMap.gssx + TileMap.countx) > TileMap.tmw) {
               TileMap.gssx = (TileMap.gssxe = TileMap.tmw) - TileMap.countx;
            }

            if ((TileMap.gssy = (Char.myCharz().cy - 2 * gH) / TileMap.size) < 0) {
               TileMap.gssy = 0;
            }

            if ((TileMap.gssye = TileMap.gssy + TileMap.county) > TileMap.tmh) {
               TileMap.gssy = (TileMap.gssye = TileMap.tmh) - TileMap.county;
            }

            scrMain.updatecm();
            scrInfo.updatecm();
         }

         ChatTextField.gI().update();

         for (int j1 = 0; j1 < vCharInMap.size(); j1++) {
            ((Char)vCharInMap.elementAt(j1)).update();
         }

         for (int k1 = 0; k1 < Teleport.vTeleport.size(); k1++) {
            ((Teleport)Teleport.vTeleport.elementAt(k1)).update();
         }

         Char.myCharz().update();
         if (Char.myCharz().statusMe == 1 && GameCanvas.gameTick % 100 == 0) {
            System.gc();
         }

         if (this.popUpYesNo != null) {
            this.popUpYesNo.update();
         }

         EffecMn.update();

         for (int l1 = 0; l1 < vMob.size(); l1++) {
            ((Mob)vMob.elementAt(l1)).update();
         }

         for (int i2 = 0; i2 < vNpc.size(); i2++) {
            ((Npc)vNpc.elementAt(i2)).update();
         }

         this.nSkill = onScreenSkill.length;

         for (int j2 = onScreenSkill.length - 1; j2 >= 0; j2--) {
            if (onScreenSkill[j2] != null) {
               this.nSkill = j2 + 1;
               break;
            }

            this.nSkill--;
         }

         setSkillBarPostion();
         GameCanvas.gI().updateDust();

         for (int k2 = 0; k2 < 5; k2++) {
            if (flyTextState[k2] != -1) {
               if (flyTextState[k2] > flyTextYTo[k2]) {
                  flyTime[k2]++;
                  if (flyTime[k2] == 25) {
                     flyTime[k2] = 0;
                     flyTextState[k2] = -1;
                     flyTextYTo[k2] = 0;
                     flyTextDx[k2] = 0;
                     flyTextX[k2] = 0;
                  }
               } else {
                  int[] aint = flyTextState;
                  aint[k2] += Res.abs(flyTextDy[k2]);
                  aint = flyTextX;
                  aint[k2] += flyTextDx[k2];
                  aint = flyTextY;
                  aint[k2] += flyTextDy[k2];
               }
            }
         }

         PopUp.updateAll();

         for (int l2 = 0; l2 < 2; l2++) {
            if (splashState[l2] != -1) {
               splashState[l2]++;
               int[] aint1 = splashX;
               aint1[l2] += splashDir[l2] << 2;
               splashY[l2]--;
               if (splashState[l2] >= 6) {
                  splashState[l2] = -1;
               } else {
                  splashF[l2] = (splashState[l2] >> 1) % 3;
               }
            }
         }

         if (smoothValue != smoothTarget) {
            smoothStep = smoothTarget - smoothValue << 2;
            smoothRemainder = smoothRemainder + smoothStep;
            smoothValue = smoothValue + (smoothRemainder >> 4);
            smoothRemainder &= 15;
         }

         if (Math.abs(smoothTarget - smoothValue) < 15 && smoothValue < 0) {
            smoothTarget = 0;
         }

         if (Math.abs(smoothTarget - smoothValue) < 15 && smoothValue > 0) {
            smoothTarget = 0;
         }

         if (this.doubleClickCooldown > 0) {
            this.doubleClickCooldown--;
         }

         if (this.isClickMoveEffect) {
            this.isClickMoveEffect = false;
            IMapObject imapobject;
            if ((imapobject = this.findClickToItem(this.xClick, this.yClick)) == null
               || imapobject != null && imapobject.equals(Char.myCharz().npcFocus) && TileMap.mapID == 51) {
               ServerEffect.addServerEffect(134, this.xClick, this.yClick + GameCanvas.transY / 2, 3);
            }
         }

         for (int i3 = 0; i3 < vItemMap.size(); i3++) {
            ((ItemMap)vItemMap.elementAt(i3)).update();
         }

         for (int j3 = Effect2.vRemoveEffect2.size() - 1; j3 >= 0; j3--) {
            Effect2.vEffect2.removeElement(Effect2.vRemoveEffect2.elementAt(j3));
            Effect2.vRemoveEffect2.removeElementAt(j3);
         }

         for (int k3 = 0; k3 < Effect2.vEffect2.size(); k3++) {
            ((Effect2)Effect2.vEffect2.elementAt(k3)).update();
         }

         for (int l3 = 0; l3 < Effect2.vEffect2Outside.size(); l3++) {
            ((Effect2)Effect2.vEffect2Outside.elementAt(l3)).update();
         }

         for (int i4 = 0; i4 < Effect2.vAnimateEffect.size(); i4++) {
            ((Effect2)Effect2.vAnimateEffect.elementAt(i4)).update();
         }

         for (int j4 = 0; j4 < Effect2.vEffectFeet.size(); j4++) {
            ((Effect2)Effect2.vEffectFeet.elementAt(j4)).update();
         }

         for (int k4 = 0; k4 < Effect2.vEffect3.size(); k4++) {
            ((Effect2)Effect2.vEffect3.elementAt(k4)).update();
         }

         BackgroudEffect.updateEff();
         info1.update();
         info2.update();
         if (currentCharViewInfo != null && !currentCharViewInfo.equals(Char.myCharz())) {
            currentCharViewInfo.update();
         }

         this.runArrow++;
         if (this.runArrow > 3) {
            this.runArrow = 0;
         }

         if (this.isInjureHp) {
            this.twHp++;
            if (this.twHp == 20L) {
               this.twHp = 0L;
               this.isInjureHp = false;
            }
         } else if (this.dHP > Char.myCharz().cHP) {
            long l4;
            if ((l4 = this.dHP - Char.myCharz().cHP >> 1) < 1L) {
               l4 = 1L;
            }

            this.dHP -= l4;
         } else {
            this.dHP = Char.myCharz().cHP;
         }

         if (this.isInjureMp) {
            this.twMp++;
            if (this.twMp == 20L) {
               this.twMp = 0L;
               this.isInjureMp = false;
            }
         } else if (this.dMP > Char.myCharz().cMP) {
            long i5;
            if ((i5 = this.dMP - Char.myCharz().cMP >> 1) < 1L) {
               i5 = 1L;
            }

            this.dMP -= i5;
         } else {
            this.dMP = Char.myCharz().cMP;
         }

         if (this.tMenuDelay > 0) {
            this.tMenuDelay--;
         }

         if (this.isRongThanMenu()) {
            while (this.rongThanY - 100 < cmy) {
               cmy--;
            }
         }

         for (int j5 = 0; j5 < Char.vItemTime.size(); j5++) {
            ((ItemTime)Char.vItemTime.elementAt(j5)).update();
         }

         for (int k5 = 0; k5 < textTime.size(); k5++) {
            ((ItemTime)textTime.elementAt(k5)).update();
         }

         if (this.startChat) {
            this.chatVipX -= 2;
            if (this.chatVipX < -this.chatVipWidth) {
               this.chatVipX = GameCanvas.w;
               vChatVip.removeElementAt(0);
               if (vChatVip.size() == 0) {
                  this.isFireWorks = false;
                  this.startChat = false;
               } else {
                  this.chatVipWidth = mFont.tahoma_7b_white.getWidth((String)vChatVip.elementAt(0));
               }
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      if (GameCanvas.gameTick % 4000 == 1000) {
         ImgByName.checkDelHash(ImgByName.hashImagePath, 10);
      }

      EffectManager.updateAllEffects();
   }

   public static Npc findNPCInMap(short id) {
      for (int i = 0; i < vNpc.size(); i++) {
         Npc npc;
         if ((npc = (Npc)vNpc.elementAt(i)).template.npcTemplateId == id) {
            return npc;
         }
      }

      return null;
   }

   public boolean isCharging() {
      return Char.myCharz().isFlyAndCharge
         || Char.myCharz().isUseSkillAfterCharge
         || Char.myCharz().isStandAndCharge
         || Char.myCharz().isWaitMonkey
         || this.isSuperPower
         || Char.myCharz().isFreez && !HideObjects.hideTdhs;
   }

   public static void paintCtTop(mGraphics g, int y) {
      String s = "#01 nnnnnnnnnnnn";
      int i = mFont.tahoma_7.getWidth(s);
      i = GameCanvas.w - i - 20;

      for (int j = 0; j < ctTopCount; j++) {
         mFont mfont = mFont.tahoma_7_white;
         if (j == 0) {
            mfont = mFont.tahoma_7_red;
         } else if (j == 1) {
            mfont = mFont.tahoma_7_yellow;
         } else if (j == 2) {
            mfont = mFont.tahoma_7_blue;
         }

         if (j == ctTopCount - 1) {
            mfont = mFont.tahoma_7_green;
         }

         String[] astring = Res.split((String)vCtTop.elementAt(j), "|", 0);
         int[] aint = new int[]{0, 18};

         for (int k = 0; k < 2; k++) {
            mfont.drawString(g, astring[k], i + aint[k], 40 + j * mFont.tahoma_7.getWidth(), 0, mFont.tahoma_7);
         }
      }

      GameCanvas.resetTrans(g);
      GameCanvas.resetTrans(g);
   }

   public boolean isClickInfo2(int x, int y) {
      if (this.equals(info2) && gI().popUpYesNo != null) {
         return false;
      }

      if (info2.info.info != null && info2.info.info.charInfo != null) {
         int i = Res.abs(info2.cmx) + info2.info.X - 40;
         int j = Res.abs(info2.cmy) + info2.info.Y;
         if (isPointInRect(x - cmx, y - cmy, i, j, 200, info2.info.H)) {
            int b0 = 10;
            info2.timeDelay = 10;
            return true;
         }
      }

      return false;
   }

   public final void keyPress(int keyCode) {
      super.keyPress(keyCode);
   }

   public void doSelectSkill(Skill skill, boolean isShortcut) {
      if (!Char.myCharz().isCreateDark && !this.isCharging() && Char.myCharz().taskMaint.taskId > 1) {
         Char.myCharz().myskill = skill;
         if (this.lastSkill != skill && this.lastSkill != null) {
            Service.gI().selectSkill(skill.template.id);
            this.resetButton();
            this.lastSkill = skill;
            this.selectedIndexSkill = -1;
            gI().auto = 0;
         } else if (Char.myCharz().isSkillSpec()) {
            Res.outz(">>>use skill spec: " + skill.template.id);
            Char.myCharz().sendNewAttack(skill.template.id);
            this.resetButton();
            this.lastSkill = skill;
            this.selectedIndexSkill = -1;
            gI().auto = 0;
         } else if (Char.myCharz().isSelectingSkillUseAlone()) {
            Res.outz("use skill not focus");
            this.doUseSkillNotFocus(skill);
            this.lastSkill = skill;
         } else {
            this.selectedIndexSkill = -1;
            if (skill != null) {
               Res.outz("only select skill");
               if (this.lastSkill != skill) {
                  Service.gI().selectSkill(skill.template.id);
                  this.resetButton();
               }

               if (Char.myCharz().charFocus == null && Char.myCharz().isSelectingSkillBuffToPlayer()) {
                  Res.outz("return o day");
                  return;
               }

               if (Char.myCharz().focusToAttack()) {
                  this.doFire(true, true);
               }

               this.lastSkill = skill;
            }
         }
      }
   }

   public static void sendOnScreenSkill() {
      byte[] abyte = new byte[onScreenSkill.length];

      for (int i = 0; i < onScreenSkill.length; i++) {
         if (onScreenSkill[i] == null) {
            abyte[i] = -1;
         } else {
            abyte[i] = onScreenSkill[i].template.id;
         }
      }

      Service.gI().changeOnKeyScr(abyte);
   }

   static {
      new MyVector("vPtMap");
      new MyVector("vSet");
      new MyVector("vItemUpGrade");
      mSystem.load("/mainImage/i_pve_bar_1.png");
      if (GameCanvas.isTouch) {
         mSystem.load("/mainImage/myTexture2darrow.png");
         mSystem.load("/mainImage/myTexture2darrow2.png");
         imgChat = mSystem.load("/mainImage/myTexture2dchat.png");
         imgChat2 = mSystem.load("/mainImage/myTexture2dchat2.png");
         imgFocus2 = mSystem.load("/mainImage/myTexture2dfocus2.png");
         imgPea0 = mSystem.load("/mainImage/myTexture2dPea0.png");
         fd_Image_3 = mSystem.load("/mainImage/myTexture2dPea1.png");
         imgAnalog1 = mSystem.load("/mainImage/myTexture2danalog1.png");
         imgAnalog2 = mSystem.load("/mainImage/myTexture2danalog2.png");
         imgPea2 = mSystem.load("/mainImage/myTexture2dPea2.png");
         imgPea3 = mSystem.load("/mainImage/myTexture2dPea3.png");
         imgFire0 = mSystem.load("/mainImage/myTexture2dfirebtn0.png");
         imgFire1 = mSystem.load("/mainImage/myTexture2dfirebtn1.png");
      }

      imgPeaAlt0 = mSystem.load("/mainImage/myTexture2dPea_0.png");
      imgPeaAlt1 = mSystem.load("/mainImage/myTexture2dPea_1.png");
      imgPeaAlt2 = mSystem.load("/mainImage/myTexture2dPea_2.png");
      imgPeaAlt3 = mSystem.load("/mainImage/myTexture2dPea_3.png");
      isAnalog = Rms.loadRMSInt("analog") == 1 ? 1 : 0;
      gamePad = new GamePad();
      byte[] abyte = Rms.loadRMS("NRdataVersion");
      byte[] abyte1 = Rms.loadRMS("NRmapVersion");
      byte[] abyte2 = Rms.loadRMS("NRskillVersion");
      byte[] abyte3 = Rms.loadRMS("NRitemVersion");
      if (abyte != null) {
         vcData = abyte[0];
      }

      if (abyte1 != null) {
         vcMap = abyte1[0];
      }

      if (abyte2 != null) {
         vcSkill = abyte2[0];
      }

      if (abyte3 != null) {
         vcItem = abyte3[0];
      }

      keySkill = new Skill[10];
      onScreenSkill = new Skill[10];
      imgTrans = mSystem.load("/bg/trans.png");
      fireCount = 0;
      imgNut = mSystem.load("/mainImage/myTexture2dnut.png");
      imgNutF = mSystem.load("/mainImage/myTexture2dnutF.png");
      isPaint = true;
      shakeX = new int[]{1, -1, 1, -1};
      shakeY = new int[]{1, -1, -1, 1};
      textTime = new MyVector("");
      arrow = mSystem.load("/mainImage/myTexture2darrow3.png");
      flyTextX = new int[5];
      flyTextY = new int[5];
      flyTextDx = new int[5];
      flyTextDy = new int[5];
      flyTextState = new int[5];
      flyTextString = new String[5];
      flyTextYTo = new int[5];
      flyTime = new int[5];
      flyTextColor = new int[8];

      for (int i = 0; i < 5; i++) {
         flyTextState[i] = -1;
      }

      popupW = 140;
      popupH = 160;
      unusedPopupFlag = false;
      isShowDebugInfo = false;
      vChatVip = new Vector();
      ctTeamB = 50;
      nTop = 50;
      ctTeamTotal = 100;
      vCtTop = new MyVector("");
      ctTopCount = 1;
      isBag30Usable = false;
   }

   public GameScr() {
      int[] aint = new int[]{-1, -1};
      this.isFireWorks = false;
      this.luckyRoundInfo = "";
      new Command("", 11021);
      this.cmdMenu = new Command("  ", 11000);
      this.cmdFocus = new Command("", 11001);
      this.cmdMenu.img = imgMenu;
      this.cmdMenu.w = mGraphics.getImageWidth(this.cmdMenu.img) + 20;
      this.cmdMenu.playClickSound = false;
      this.cmdFocus.img = imgFocus;
      if (GameCanvas.isTouch) {
         this.cmdMenu.x = 0;
         this.cmdMenu.y = 50;
         this.cmdFocus = null;
      } else {
         this.cmdMenu.x = 0;
         this.cmdMenu.y = gH - 30;
         this.cmdFocus.x = gW - 32;
         this.cmdFocus.y = gH - 32;
      }

      super.right = this.cmdFocus;
      isPaintRada = 1;
      if (GameCanvas.isTouch) {
         isHaveSelectSkill = true;
      }

      this.cmdDoiCo = new Command("Đổi cờ", GameCanvas.gI(), 100001, null);
      this.cmdLogout = new Command("Logout", GameCanvas.gI(), 100002, null);
      this.cmdChatWorld = new Command("chat world", GameCanvas.gI(), 100003, null);
      this.cmdInfoLog = new Command("InfoLog", GameCanvas.gI(), 100004, null);
      this.cmdDoiCo.setType();
      this.cmdLogout.setType();
      this.cmdChatWorld.setType();
      this.cmdInfoLog.setType();
      this.cmdChatWorld.x = GameCanvas.w - this.cmdChatWorld.w;
      this.cmdInfoLog.x = GameCanvas.w - this.cmdInfoLog.w;
      this.cmdLogout.x = GameCanvas.w - this.cmdLogout.w;
      this.cmdDoiCo.x = GameCanvas.w - this.cmdDoiCo.w;
      this.cmdChatWorld.y = this.cmdChatWorld.h + mFont.tahoma_7_white.getWidth();
      this.cmdInfoLog.y = (this.cmdChatWorld.h << 1) + mFont.tahoma_7_white.getWidth();
      this.cmdLogout.y = this.cmdChatWorld.h * 3 + mFont.tahoma_7_white.getWidth();
      this.cmdDoiCo.y = (this.cmdChatWorld.h << 2) + mFont.tahoma_7_white.getWidth();
   }

   public static void paintCharLives(mGraphics g, int maxLife, int lifeTeam1, int x1, int lifeTeam2, int x2, int y) {
      if (imgCharLife != null) {
         int i = mGraphics.getImageHeight(imgCharLife) / 2;

         for (int j = 0; j < maxLife; j++) {
            byte b0 = 0;
            if (j < lifeTeam1) {
               b0 = 1;
            }

            g.drawRegion(imgCharLife, 0, b0 * i, mGraphics.getImageWidth(imgCharLife), i, 0, x1 - j * (i + 1), y, 3);
         }

         for (int k = 0; k < maxLife; k++) {
            byte b1 = 0;
            if (k < lifeTeam2) {
               b1 = 1;
            }

            g.drawRegion(imgCharLife, 0, b1 * i, mGraphics.getImageWidth(imgCharLife), i, 0, x2 + k * (i + 1), y, 3);
         }
      }
   }

   public void paintImageBar(mGraphics g, boolean isLeft, Char c) {
      if (c != null) {
         int i;
         int j;
         int k;
         if (c.charID == Char.myCharz().charID) {
            k = (int)(this.dHP * hpBarW / c.cHPFull);
            i = (int)(this.dMP * mpBarW / c.cMPFull);
            j = (int)(c.cHP * hpBarW / c.cHPFull);
         } else {
            k = (int)(c.cHPShow * hpBarW / c.cHPFull);
            i = c.perCentMp * mpBarW / 100;
            j = (int)(c.cHP * hpBarW / c.cHPFull);
         }

         if (Char.myCharz().secondPower > 0) {
            int l = Char.myCharz().powerPoint * spBarW / Char.myCharz().maxPowerPoint;
            g.drawImage(imgPanel2, 58, 29, 0);
            g.setClip(83, 31, l, 10);
            g.drawImage(imgSP, 83, 31, 0);
            g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
            mFont.tahoma_7_white.drawString(g, Char.myCharz().strInfo + ":" + Char.myCharz().powerPoint + "/" + Char.myCharz().maxPowerPoint, 115, 29, 2);
         }

         if (c.charID != Char.myCharz().charID) {
            g.setClip(mGraphics.getImageWidth(imgPanel) - 95, 0, 95, 100);
         }

         g.drawImage(imgPanel, 0, 0, 0);
         g.setClip(83, 5, k, 10);
         g.drawImage(imgHPLost, 83, 5, 0);
         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         g.setClip(83, 5, j, 10);
         g.drawImage(imgHP, 83, 5, 0);
         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         g.setClip(83, 20, i, 6);
         g.drawImage(imgMPLost, 83, 20, 0);
         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         g.setClip(83, 20, i, 6);
         g.drawImage(arrItemBag, 83, 20, 0);
         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         if (Char.myCharz().cMP == 0L && GameCanvas.gameTick % 10 > 5) {
            g.setClip(83, 20, 2, 6);
            g.drawImage(imgMPLost, 83, 20, 0);
            g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         }
      }
   }

   public static boolean isMapDoanhTrai() {
      return TileMap.mapID >= 53 && TileMap.mapID <= 62;
   }

   public boolean checkClickToBotton(IMapObject Object) {
      if (Object == null) {
         return false;
      }

      int i = Object.getY();
      int j = Char.myCharz().cy;
      if (i < j) {
         while (i < j) {
            j -= 5;
            if (TileMap.tileTypeAt(Char.myCharz().cx, j, 8192)) {
               this.auto = 0;
               Char.myCharz();
               Char.myCharz().currentMovePoint = null;
               return true;
            }
         }
      }

      return false;
   }

   public void doUseSkillNotFocus(Skill skill) {
      if ((TileMap.mapID != 112 && TileMap.mapID != 113 || Char.myCharz().cTypePk != 0) && this.checkSkillValid()) {
         this.selectedIndexSkill = -1;
         if (skill != null) {
            Service.gI().selectSkill(skill.template.id);
            this.resetButton();
            Char.myCharz().myskill = skill;
            Char.myCharz();
            Char.useSelectedSkill();
            Char.myCharz();
            this.auto = 0;
         }
      }
   }

   public final void clanInvite(String strInvite, int clanID, int code) {
      ClanObject clanobject;
      (clanobject = new ClanObject()).code = code;
      clanobject.clanID = clanID;
      this.startYesNoPopUp(strInvite, new Command(mResources.YES, 12002, clanobject), new Command(mResources.NO, 12003, clanobject));
   }

   public static void readOk() {
      try {
         Res.outz("<readOk><vsData<" + vsData + "==" + vcData);
         Res.outz("<readOk><vsMap<" + vsMap + "==" + vcMap);
         Res.outz("<readOk><vsSkill<" + vsSkill + "==" + vcSkill);
         Res.outz("<readOk><vsItem<" + vsItem + "==" + vcItem);
         if (vsData == vcData && vsMap == vcMap && vsSkill == vcSkill && vsItem == vcItem) {
            Res.outz(vsData + "," + vsMap + "," + vsSkill + "," + vsItem);
            gI();
            readDart();
            gI();
            readEfect();
            gI();
            readArrow();
            gI();
            readSkill();
            Service.gI().clientOk();
            return;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public final void resetButton() {
      GameCanvas.menu.showMenu = false;
      ChatTextField chattextfield;
      (chattextfield = ChatTextField.gI()).tfChat.setText("");
      chattextfield.isShow = false;
      ChatTextField.gI().center = null;
      this.unusedLockKey = false;
      this.unusedTypeTrade = 0;
      indexMenu = 0;
      indexSelect = 0;
      this.unusedIndexItemUse = -1;
      indexRow = -1;
      this.unusedTypeTrade = this.unusedTypeTradeOrder = 0;
      if (Char.myCharz().cHP > 0L && Char.myCharz().statusMe != 14 && Char.myCharz().statusMe != 5) {
         isHaveSelectSkill = true;
      } else {
         if (Char.myCharz().meDead) {
            this.cmdDead = new Command(mResources.deadOptions[0], 11038);
            super.center = this.cmdDead;
            Char.myCharz().cHP = 0L;
         }

         isHaveSelectSkill = false;
      }

      Scroll scroll = scrMain;
      scrMain.cmtoX = 0;
      scroll.cmtoY = 0;
      scroll.cmx = 0;
      scroll.cmy = 0;
      scroll.cmvx = 0;
      scroll.cmvy = 0;
      scroll.cmdx = 0;
      scroll.cmdy = 0;
      scroll.cmxLim = 0;
      scroll.cmyLim = 0;
      scroll.width = 0;
      scroll.height = 0;
   }

   public static Mob findMobInMap(byte mobIndex) {
      return (Mob)vMob.elementAt(mobIndex);
   }

   public void doDoubleClickToObj(IMapObject obj) {
      if ((obj.equals(Char.myCharz().npcFocus) || this.mobCapcha == null) && !this.checkClickToBotton(obj)) {
         int i = 0;
         if (obj != null && this.doubleClickCooldown <= 0) {
            this.doubleClickCooldown = 10;
            i = obj.getX();
            byte b0;
            if ((i = Res.abs(Char.myCharz().cx - i)) <= 80) {
               b0 = 1;
            } else if (i > 80 && i <= 200) {
               b0 = 2;
            } else if (i > 200 && i <= 400) {
               b0 = 3;
            } else {
               b0 = 4;
            }

            if (!obj.equals(Char.myCharz().mobFocus)
               && (!obj.equals(Char.myCharz().charFocus) || !Char.myCharz().isMeCanAttackOtherPlayer(Char.myCharz().charFocus))) {
               if (obj.equals(Char.myCharz().npcFocus) || obj.equals(Char.myCharz().itemFocus) || obj.equals(Char.myCharz().charFocus)) {
                  ServerEffect.addServerEffect(136, obj.getX(), obj.getY(), b0);
               }
            } else {
               ServerEffect.addServerEffect(135, obj.getX(), obj.getY(), b0);
            }
         }

         Char.myCharz();
         Char.myCharz().currentMovePoint = null;
         Char.myCharz().cvx = Char.myCharz().cvy = 0;
         obj.stopMoving();
         this.auto = 10;
         this.doFire(false, true);
         this.xClick = obj.getX();
         this.yClick = obj.getY();
         this.isClickOnLand = false;
         this.isClickMoveEffect = true;
      }
   }
}
