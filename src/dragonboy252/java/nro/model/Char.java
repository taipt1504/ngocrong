package nro.model;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.Arrow;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.EffectChar;
import nro.effect.EffectCharPaint;
import nro.effect.EffectData;
import nro.effect.EffectPaint;
import nro.effect.PlayerDart;
import nro.effect.ServerEffect;
import nro.effect.SkillInfoPaint;
import nro.effect.SkillPaint;
import nro.gfx.ClanImage;
import nro.gfx.FrameImage;
import nro.gfx.Part;
import nro.gfx.Point;
import nro.gfx.Small;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.auto.HideObjects;
import nro.mod.auto.KeepTarget;
import nro.mod.auto.PetFollow;
import nro.mod.auto.ReduceGraphics;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.ChatPopup;
import nro.ui.Command;
import nro.ui.Hint;
import nro.ui.Info;
import nro.ui.InfoDlg;
import nro.ui.Panel;
import nro.ui.PopUp;
import nro.util.MyVector;
import nro.util.NinjaUtil;
import nro.util.Res;
import nro.util.Rms;
import nro.util.StaticObj;
import nro.util.mResources;
import nro.util.mSystem;

public class Char implements IMapObject {
   public static Image eyeTraiDat = mSystem.load("/mainImage/myTexture2dat-trai-dat.png");
   public static Image eyeNamek = mSystem.load("/mainImage/myTexture2dmat-namek.png");
   public static Vector vItemTime = new Vector();
   public static short idNewMount = 30000;
   public static Image imgMount10 = mSystem.load("/mainImage/myTexture2dthucuoi10.png");
   public static Image imgMount20 = mSystem.load("/mainImage/myTexture2dthucuoi20.png");
   public static Image imgMount21 = mSystem.load("/mainImage/myTexture2dthucuoi21.png");
   public static Image imgMount30 = mSystem.load("/mainImage/myTexture2dthucuoi30.png");
   public static Image imgMount11 = mSystem.load("/mainImage/myTexture2dthucuoi11.png");
   public static Image imgMount22 = mSystem.load("/mainImage/myTexture2dthucuoi22.png");
   public static Image imgMount23 = mSystem.load("/mainImage/myTexture2dthucuoi23.png");
   public static Image imgMount31 = mSystem.load("/mainImage/myTexture2dthucuoi31.png");
   public static Image imgDragon = mSystem.load("/mainImage/myTexture2drong.png");
   public static Image imgDragonWing = mSystem.load("/mainImage/myTexture2dcanhrong.png");
   public static final int[][][] CharInfo = new int[][][]{
      {{0, -13, 34}, {1, -8, 10}, {1, -9, 16}, {1, -9, 45}},
      {{0, -13, 35}, {1, -8, 10}, {1, -9, 17}, {1, -9, 46}},
      {{1, -10, 33}, {2, -10, 11}, {2, -8, 16}, {1, -12, 49}},
      {{1, -10, 32}, {3, -12, 10}, {3, -11, 15}, {1, -13, 47}},
      {{1, -10, 34}, {4, -8, 11}, {4, -7, 17}, {1, -12, 47}},
      {{1, -10, 34}, {5, -12, 11}, {5, -9, 17}, {1, -13, 49}},
      {{1, -10, 33}, {6, -10, 10}, {6, -8, 16}, {1, -12, 47}},
      {{0, -9, 36}, {7, -5, 17}, {7, -11, 25}, {1, -8, 49}},
      {{0, -7, 35}, {0, -18, 22}, {7, -10, 25}, {1, -7, 48}},
      {{1, -11, 35}, {10, -3, 25}, {12, -10, 26}, new int[3]},
      {{1, -11, 37}, {11, -3, 25}, {12, -11, 27}, new int[3]},
      {{0, -14, 34}, {12, -8, 21}, {9, -7, 31}, new int[3]},
      {{0, -12, 35}, {8, -5, 14}, {8, -15, 29}, {1, -9, 49}},
      {{1, -9, 34}, {9, -12, 9}, {10, -7, 19}, new int[3]},
      {{1, -13, 34}, {9, -12, 9}, {11, -10, 19}, new int[3]},
      {{1, -8, 32}, {9, -12, 9}, {2, -6, 15}, new int[3]},
      {{1, -8, 32}, {9, -12, 9}, {13, -12, 16}, new int[3]},
      {{0, -10, 31}, {9, -12, 9}, {7, -13, 20}, new int[3]},
      {{0, -11, 32}, {9, -12, 9}, {8, -15, 26}, new int[3]},
      {{0, -9, 33}, {9, -12, 9}, {14, -8, 18}, new int[3]},
      {{0, -11, 33}, {9, -12, 9}, {15, -6, 19}, new int[3]},
      {{0, -16, 31}, {9, -12, 9}, {9, -8, 28}, new int[3]},
      {{0, -14, 34}, {1, -8, 10}, {8, -16, 28}, new int[3]},
      {{0, -8, 36}, {7, -5, 17}, {0, -5, 25}, new int[3]},
      {{0, -9, 31}, {9, -12, 9}, {0, -6, 20}, new int[3]},
      {{2, -9, 36}, {13, -5, 17}, {16, -11, 25}, new int[3]},
      {{1, -9, 34}, {8, -5, 13}, {10, -7, 19}, new int[3]},
      {{1, -13, 34}, {8, -5, 13}, {11, -10, 19}, new int[3]},
      {{1, -8, 32}, {8, -5, 13}, {2, -6, 15}, new int[3]},
      {{1, -8, 32}, {8, -5, 13}, {13, -12, 16}, new int[3]},
      {{0, -9, 33}, {8, -5, 13}, {14, -8, 18}, new int[3]},
      {{0, -11, 33}, {8, -5, 13}, {15, -6, 19}, new int[3]},
      {{0, -16, 32}, {8, -5, 13}, {9, -8, 29}, new int[3]}
   };
   public static boolean isManualFocus = false;
   public static int[][] partAnimFrames = new int[][]{{542, 543}};
   public static boolean isPaintAura = true;
   public static boolean isPaintAura2 = true;
   public static int[][] hatOffsets = new int[][]{
      {5, -7},
      {5, -7},
      {5, -8},
      {5, -7},
      {5, -6},
      {5, -8},
      {5, -7},
      {9, 0},
      {11, 1},
      {4, 0},
      {4, -1},
      {4, 8},
      {6, 5},
      {6, -6},
      {2, -5},
      {7, -8},
      {7, -6},
      {8, 0},
      {7, 5},
      {9, -7},
      {7, -3},
      {2, 8},
      {4, 5},
      {10, -5},
      {9, -5},
      {9, -5},
      {6, -6},
      {2, -5},
      {7, -8},
      {7, -6},
      {9, -7},
      {7, -3}
   };
   public static short[] flyAnimHeadIds = new short[0];
   public static ChatPopup chatPopup;
   public static boolean isLoadingMap;
   public static boolean ischangingMap;
   public static short[] idHead;
   public static FrameImage fraRedEye;
   public static Char myPet;
   public static Char myChar;
   public static short[] idAvatar;
   public static boolean isLockKey;
   public int rank = 0;
   public int cx = 24;
   public int cy = 24;
   public int statusMe = 5;
   public int cdir = 1;
   public int cspeed = 4;
   public String cName = "";
   public int cw = 22;
   public int ch = 32;
   public int chw = 11;
   public int chh = 16;
   public boolean canFly = true;
   public MyVector vSkill = new MyVector("vSkill");
   public MyVector vSkillFight = new MyVector("vSkillFight");
   public MyVector vEffChar = new MyVector("vEff char");
   public boolean canPaintName = true;
   public MyVector focus = new MyVector("focus");
   public int testCharId = -9999;
   public int killCharId = -9999;
   public boolean isShadown = true;
   public MyVector taskOrders = new MyVector("taskOrders");
   public boolean isFreez = false;
   public short idMount = 0;
   public byte[] mountFrames = new byte[]{0, 0, 1, 1, 2, 2, 1, 1};
   public MyVector vMovePoints = new MyVector("vMovePoints");
   public boolean havePet = true;
   public Effect effProtect = null;
   public Effect effCustom = null;
   public int[] newMountFrames = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
   public String strMount = "mount_";
   public int headICON = -1;
   public int indexEff = -1;
   public int indexEffTask = -1;
   public EffectCharPaint eff0 = null;
   public EffectCharPaint eff1 = null;
   public EffectCharPaint eff2 = null;
   public Arrow arr = null;
   public PlayerDart dart = null;
   public boolean isCreateDark = false;
   public boolean isUseSkillAfterCharge = false;
   public boolean isFlyAndCharge = false;
   public boolean isStandAndCharge = false;
   public int chargeCount = 0;
   public long timeStartAura = 0L;
   public int hpBarWidth = 24;
   public int hpBarMaxWidth = 24;
   public int fBag = 0;
   public int headY = 32;
   public int timeFocusToMob = 0;
   public byte defFrom1000TiemNang = 1;
   public byte criticalFrom1000Tiemnang = 1;
   public boolean isWaitMonkey = false;
   public boolean isCheckBanner = true;
   public boolean isSetPos = false;
   public int setPosTick = 0;
   public int perCentMp = 100;
   public int savedHead = -1;
   public int savedBody = -1;
   public int savedLeg = -1;
   public int savedBag = -1;
   public MyVector vEff = new MyVector("vEff");
   public int redEyeFrame = 0;
   public int[] redEyeFramesA = new int[]{-1, -1, -1, -1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, -1, -1, -1, -1};
   public int[] redEyeFramesB = new int[]{-1, -1, -1, -1, 0, 0, 1, 1, 1, 0, 0, 1, 1, 1, 0, 0, 1, 1, 1, -1, -1, -1, -1};
   public int[] redEyeFrames = new int[]{-1, -1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, -1, -1};
   public int partAnimTick = 0;
   public String strAura = "aura_";
   public short idAuraEff = -1;
   public String strEffSetItem = "set_eff_";
   public short idEff_Set_Item = -1;
   public String strHatBack = "hat_sau_";
   public String strHatFront = "hat_truoc_";
   public String strHatSide = "ngang_";
   public short idHat = -1;
   public byte typeFrame = 0;
   public int count_NEW = 0;
   public int stt = 0;
   public boolean isMafuba = false;
   public FrameImage unusedFrameImage = null;
   public byte cTypePk;
   public short expForOneAdd;
   public int pendingGold;
   public byte setPosType;
   public int ySd;
   public int dy0;
   public int cySend;
   public boolean isFlyUp;
   public long holdStartTime;
   public PetFollow petFollow;
   public int i0;
   public MovePoint currentMovePoint;
   public int stunSeconds;
   public int holdSeconds;
   public Npc npcFocus;
   public int clanID;
   public Item[] arrItemBag;
   public int indexSkill;
   public Info chatInfo;
   public long timeEndSkillSpecial;
   public short handPointX;
   public Mob mobMe;
   public int eff5BuffMp;
   public int mountDistance;
   public int menuSelect;
   public byte[] fr_start;
   public int i1;
   public long cHPFull;
   public Skill[] arrPetSkill;
   public int tFusion;
   public boolean isHaveMount;
   public short[] teleportInfo;
   public int eff5BuffHp;
   public FrameImage fraHatFront;
   public long cPower;
   public int xSd;
   public long sleepLastTick;
   public int cp2;
   public boolean isMob;
   public int cxSend;
   public long redEyeNextTime;
   public Char charHold;
   public boolean isMabuHold;
   public boolean blindEff;
   public boolean holder;
   public long blindLastTick;
   public boolean wy;
   public byte mpFrom1000TiemNang;
   public SkillPaint skillPaint;
   public short wdx;
   public int cvyJump;
   public int sType;
   public int monkeySeconds;
   public String luongStr;
   public int mountStartX;
   public NClass nClass;
   public boolean isMask;
   public int freezSeconds;
   public int cvy;
   public byte damFrom1000TiemNang;
   public Mob mobFocus;
   public int head;
   public short yPos;
   public int cf;
   public boolean unusedMoveFlag;
   public byte isMonkey;
   public long cHPShow;
   public Point skillSpecialTarget;
   public int luong;
   public Mob[] attMobs;
   public int body;
   public int mountGender;
   public boolean isCharge;
   public byte role;
   public boolean isPet;
   public long cNangdong;
   public int leg;
   public int frame;
   public String strInfo;
   public Image imgHPtem;
   public boolean isEndMount;
   public Mob mobHold;
   public Part ph;
   public int extraEffSeconds;
   public long cDefull;
   public byte cFlag;
   public int delayFall;
   public boolean cmtoChar;
   public boolean isCrit;
   public Item[][] arrItemShop;
   public short[][] imgSpeacialSkill;
   public int delayHPShowTick;
   public Char charFocus;
   public FrameImage fraEffSetItem1;
   public int afterImageTime;
   public byte cPk;
   public long huytSaoLastTick;
   public int protectSeconds;
   public int dy1;
   public int prevStatusMe;
   public Skill myskill;
   public Archivement[] arrArchive;
   public boolean isTeleport1;
   public int transMount;
   public boolean meDead;
   public int dy2;
   public short cMaxStamina;
   public int bag;
   public String currStrLevel;
   public int yMount;
   public int posDisY;
   public int tMobMeBorn;
   public int cStamina;
   public int frameNewMount;
   public Part pl;
   public int mountBobTick;
   public int charID;
   public boolean isProtectStarted;
   public Item[] arrItemBox;
   public int auraFrame;
   public int tickMod100;
   public int clevel;
   public EffectCharPaint effTask;
   public int wp;
   public long cDamFull;
   public int ty;
   public long cTiemNang;
   public boolean protectEff;
   public long lastSecondPowerTick;
   public int dyMount;
   public int huytSaoSeconds;
   public FrameImage fraHatBackSide;
   public boolean isBlindStarted;
   public boolean isSleepStarted;
   public int cDefGoc;
   public boolean auraDustPending1;
   public boolean telePortSkill;
   public byte petStatus;
   public FrameImage fraEffSetItem0;
   public FrameImage fraHatFrontSide;
   public boolean isMountVip;
   public Part pb;
   public short skillIdSpecial;
   public short handPointY;
   public boolean isHide;
   public int flagImage;
   public short powerPoint;
   public int t;
   public boolean isEventMount;
   public int ctaskId;
   public short secondPower;
   public boolean isTeleport;
   public long cMPFull;
   public int cp1;
   public String[][] infoSpeacialSkill;
   public int luongKhoa;
   public int sleepSeconds;
   public int cMPGoc;
   public boolean auraDustPending2;
   public int cp3;
   public SkillPaint skillPaintRandomPaint;
   public Item[] arrItemBody;
   public byte isInjure;
   public boolean huytSao;
   public Clan clan;
   public int fixedPaintX;
   public long cMP;
   public long extraEffStartTime;
   public int cgender;
   public int xMount;
   public Command endMovePointCommand;
   public boolean hasSendAttack;
   public boolean isDelayHPShow;
   public boolean isFly;
   public NinjaUtil taskMaint;
   public boolean isSpeacialMount;
   public long chargeStartTime;
   public long xu;
   public boolean isStartMount;
   public long chargeNowTime;
   public int cCritDamage;
   public int i2;
   public String luongKhoaStr;
   public int fixedPaintY;
   public byte[] fr_atk;
   public short maxPowerPoint;
   public long lastPowerCheckTime;
   public boolean unusedStandFlag;
   public int cDamReduce;
   public int avatar;
   public boolean isCopy;
   public ItemMap itemFocus;
   public int dx0;
   public int shadowY;
   public EffectPaint[] effPaints;
   public byte[] fr_end;
   public int cHPGoc;
   public boolean isMount;
   public Char[] attChars;
   public boolean sleepEff;
   public int dx2;
   public long protectLastTick;
   public boolean isNhapThe;
   public int cyStartFall;
   public long monkeyLastTick;
   public int shadowX;
   public short xPos;
   public FrameImage fraHatBack;
   public String[] strLevel;
   public String xuStr;
   public EffectCharPaint unusedEffCharPaint;
   public int holdEffID;
   public boolean me;
   public int cvx;
   public int seconds;
   public long damHP;
   public boolean isMonkeyTimerStarted;
   public short wdy;
   public byte hpFrom1000TiemNang;
   public boolean isLockMove;
   public short heldByEffectTick;
   public int speedMount;
   public boolean isInvisiblez;
   public int cCriticalFull;
   public long cHP;
   public int skillTemplateId;
   public int cDamGoc;
   public int dx1;
   public long freezLastTick;
   public boolean isDie;
   public boolean stone;
   public int frameMount;
   public int dxMount;
   public long timeSkillSpecialFire;
   public boolean isFusion;
   public boolean isSkillSpecial;
   public Command cmdMenu;
   public int cCriticalGoc;
   public boolean changePos;
   public int yBobMount;
   public byte countdownTick;
   public boolean isMiniPet;
   public int unusedCycleCounter;
   public long cLevelPercent;

   public final void paintCharBody(mGraphics g, int x, int y, int dir, int frameIndex, boolean isPaintBag) {
      this.ph = GameScr.parts[this.head];
      this.pl = GameScr.parts[this.leg];
      this.pb = GameScr.parts[this.body];
      if (this.bag >= 0 && this.statusMe != 14) {
         if (!ClanImage.idImages.containsKey(String.valueOf(this.bag))) {
            ClanImage.idImages.put(String.valueOf(this.bag), new ClanImage());
            Service.gI().requestBagImage(this.bag);
         } else {
            ClanImage clanimage;
            if ((clanimage = (ClanImage)ClanImage.idImages.get(String.valueOf(this.bag))).idImage != null && isPaintBag) {
               this.paintBag(g, clanimage.idImage, x, y, dir, true);
            }
         }
      }

      byte b3 = 2;
      byte b0 = 24;
      int i = StaticObj.TOP_RIGHT;
      byte b1 = -1;
      if (dir == 1) {
         b3 = 0;
         b0 = 0;
         i = 0;
         b1 = 1;
      }

      if (this.statusMe == 14) {
         if (GameCanvas.gameTick % 4 > 0) {
            g.drawImage(ItemMap.imageFlare, x, y - this.ch - 11, 3);
         }

         int b2 = 0;
         if (this.head == 89
            || this.head == 457
            || this.head == 460
            || this.head == 461
            || this.head == 462
            || this.head == 463
            || this.head == 464
            || this.head == 465
            || this.head == 466) {
            b2 = 15;
         }

         if (this.head == 1291) {
            b2 = 23;
         }

         SmallImage.drawSmallImage(g, 834, x, y - CharInfo[frameIndex][2][2] + this.pb.pi[CharInfo[frameIndex][2][0]].dy - 2 + b2, b3, StaticObj.TOP_CENTER);
         SmallImage.drawSmallImage(g, 79, x, y - this.ch - 8, 0, 33);
         SmallImage.drawSmallImage(
            g,
            this.ph.pi[CharInfo[frameIndex][0][0]].id,
            x + (CharInfo[frameIndex][0][1] + this.ph.pi[CharInfo[frameIndex][0][0]].dx) * b1,
            y - CharInfo[frameIndex][0][2] + this.ph.pi[CharInfo[frameIndex][0][0]].dy,
            b3,
            b0
         );
         this.isHead_2Fr(g, frameIndex, y - CharInfo[frameIndex][2][2] + this.pb.pi[CharInfo[frameIndex][2][0]].dy);
         if (isAnimatedHead(this.head)) {
            Part part = GameScr.parts[this.getAnimatedHeadFrame(this.head)];
            SmallImage.drawSmallImage(
               g,
               part.pi[CharInfo[frameIndex][0][0]].id,
               x + (CharInfo[frameIndex][0][1] + part.pi[CharInfo[frameIndex][0][0]].dx) * b1,
               y - CharInfo[frameIndex][0][2] + part.pi[CharInfo[frameIndex][0][0]].dy,
               b3,
               b0
            );
         } else {
            SmallImage.drawSmallImage(
               g,
               this.ph.pi[CharInfo[frameIndex][0][0]].id,
               x + (CharInfo[frameIndex][0][1] + this.ph.pi[CharInfo[frameIndex][0][0]].dx) * b1,
               y - CharInfo[frameIndex][0][2] + this.ph.pi[CharInfo[frameIndex][0][0]].dy,
               b3,
               b0
            );
         }

         int k = y - CharInfo[frameIndex][2][2] + this.pb.pi[CharInfo[frameIndex][2][0]].dy;
         int j = frameIndex;
         mGraphics mgraphics = g;
         Char c0 = this;

         try {
            if (c0.idHat != -1) {
               if (isSideHatFrame(j)) {
                  if (c0.fraHatFrontSide != null) {
                     c0.fraHatFrontSide
                        .drawFrame(
                           GameCanvas.gameTick / 4 % c0.fraHatFrontSide.nFrame,
                           c0.cx + hatOffsets[j][0] * (c0.cdir == 1 ? 1 : -1),
                           k + hatOffsets[j][1],
                           c0.cdir == 1 ? 0 : 2,
                           33,
                           mgraphics
                        );
                  } else {
                     c0.fraHatFrontSide = mSystem.getFrameImage(c0.strHatFront + c0.strHatSide + c0.idHat);
                  }
               } else if (c0.fraHatFront != null) {
                  c0.fraHatFront
                     .drawFrame(
                        GameCanvas.gameTick / 4 % c0.fraHatFront.nFrame,
                        c0.cx + hatOffsets[j][0] * (c0.cdir == 1 ? 1 : -1),
                        k + hatOffsets[j][1],
                        c0.cdir == 1 ? 0 : 2,
                        33,
                        mgraphics
                     );
               } else {
                  c0.fraHatFront = mSystem.getFrameImage(c0.strHatFront + c0.idHat);
               }
            }
         } catch (Exception exception1) {
         }

         this.paintRedEye(
            g,
            x + (CharInfo[frameIndex][0][1] + this.ph.pi[CharInfo[frameIndex][0][0]].dx) * b1,
            y - CharInfo[frameIndex][0][2] + this.ph.pi[CharInfo[frameIndex][0][0]].dy,
            b3,
            b0
         );
      } else {
         this.isHead_2Fr(g, frameIndex, y - CharInfo[frameIndex][2][2] + this.pb.pi[CharInfo[frameIndex][2][0]].dy);

         try {
            if (isAnimatedHead(this.head)) {
               Part part1 = GameScr.parts[this.getAnimatedHeadFrame(this.head)];
               SmallImage.drawSmallImage(
                  g,
                  part1.pi[CharInfo[frameIndex][0][0]].id,
                  x + (CharInfo[frameIndex][0][1] + part1.pi[CharInfo[frameIndex][0][0]].dx) * b1,
                  y - CharInfo[frameIndex][0][2] + part1.pi[CharInfo[frameIndex][0][0]].dy,
                  b3,
                  b0
               );
            } else {
               SmallImage.drawSmallImage(
                  g,
                  this.ph.pi[CharInfo[frameIndex][0][0]].id,
                  x + (CharInfo[frameIndex][0][1] + this.ph.pi[CharInfo[frameIndex][0][0]].dx) * b1,
                  y - CharInfo[frameIndex][0][2] + this.ph.pi[CharInfo[frameIndex][0][0]].dy,
                  b3,
                  b0
               );
            }

            SmallImage.drawSmallImage(
               g,
               this.pl.pi[CharInfo[frameIndex][1][0]].id,
               x + (CharInfo[frameIndex][1][1] + this.pl.pi[CharInfo[frameIndex][1][0]].dx) * b1,
               y - CharInfo[frameIndex][1][2] + this.pl.pi[CharInfo[frameIndex][1][0]].dy,
               b3,
               b0
            );
            SmallImage.drawSmallImage(
               g,
               this.pb.pi[CharInfo[frameIndex][2][0]].id,
               x + (CharInfo[frameIndex][2][1] + this.pb.pi[CharInfo[frameIndex][2][0]].dx) * b1,
               y - CharInfo[frameIndex][2][2] + this.pb.pi[CharInfo[frameIndex][2][0]].dy,
               b3,
               b0
            );
            this.paintRedEye(
               g,
               x + (CharInfo[frameIndex][0][1] + this.ph.pi[CharInfo[frameIndex][0][0]].dx) * b1,
               y - CharInfo[frameIndex][0][2] + this.ph.pi[CharInfo[frameIndex][0][0]].dy,
               b3,
               b0
            );
         } catch (Exception exception) {
         }
      }

      this.ch = this.isMonkey != 1 && !this.isFusion ? CharInfo[0][0][2] + this.ph.pi[CharInfo[0][0][0]].dy + 10 : 60;
      dir = Res.abs(this.ph.pi[CharInfo[frameIndex][0][0]].dy) >= 22
         ? (this.ph.pi[CharInfo[frameIndex][0][0]].dy < 0 ? this.ph.pi[CharInfo[frameIndex][0][0]].dy + 5 : this.ph.pi[CharInfo[frameIndex][0][0]].dy - 5)
         : this.ph.pi[CharInfo[frameIndex][0][0]].dy;
      this.headY = y - CharInfo[frameIndex][0][2] + dir;
      if (this.statusMe == 1
         && this.charID > 0
         && !this.isMask
         && !this.isUseChargeSkill()
         && !this.isWaitMonkey
         && this.skillPaint == null
         && frameIndex != 23
         && this.bag < 0
         && ((GameCanvas.gameTick + this.charID) % 30 == 0 || this.isFreez)) {
         g.drawImage(this.cgender == 1 ? eyeNamek : eyeTraiDat, x + b1 * -2, y - 32 + (this.cgender == 1 ? 10 : 11) - frameIndex, i);
      }

      if (this.effProtect != null) {
         this.effProtect.paint(g);
      }

      if (this.effCustom != null) {
         this.effCustom.paint(g);
      }

      if (this.cdir == 1) {
         if (this.cFlag != 0 && this.cFlag != -1) {
            int l = this.cx - 10;
            int j1 = this.cy - this.ch;
            boolean flag1 = this.me;
            SmallImage.drawSmallImage(g, this.flagImage, l, j1 - 30 + (GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0), 2, 0);
            return;
         }
      } else if (this.cFlag != 0 && this.cFlag != -1) {
         int i1x = this.cy - this.ch;
         boolean flag = this.me;
         SmallImage.drawSmallImage(g, this.flagImage, this.cx, i1x - 30 + (GameCanvas.gameTick % 20 > 10 ? GameCanvas.gameTick % 4 / 2 : 0), 0, 0);
      }
   }

   public final boolean isPaint() {
      if (this.cy < GameScr.cmy) {
         return false;
      } else if (this.cy > GameScr.cmy + GameScr.gH + 30) {
         return false;
      } else if (this.isOutOfScreenX()) {
         return false;
      } else {
         return this.isSetPos ? false : !this.isFusion;
      }
   }

   public final Waypoint isInEnterOfflinePoint() {
      NinjaUtil ninjautil = myChar.taskMaint;
      if (myChar.taskMaint != null && ninjautil.taskId == 0 && ninjautil.index < 6) {
         return null;
      }

      int i = TileMap.vGo.size();

      for (byte b0 = 0; b0 < i; b0++) {
         Waypoint waypoint = (Waypoint)TileMap.vGo.elementAt(b0);
         if (PopUp.vPopups.size() >= i && !((PopUp)PopUp.vPopups.elementAt(b0)).isPaint) {
            return null;
         }

         if (this.cx >= waypoint.minX
            && this.cx <= waypoint.maxX
            && this.cy >= waypoint.minY
            && this.cy <= waypoint.maxY
            && waypoint.isEnter
            && waypoint.isOffline) {
            return waypoint;
         }
      }

      return null;
   }

   public void checkFrameTick(int[] array) {
      this.t++;
      if (this.t > array.length - 1) {
         this.t = 0;
      }

      this.frame = array[this.t];
   }

   public final void setHeldByMabu(boolean isHeld) {
      this.isMabuHold = isHeld;
   }

   public void updateSkillFall() {
      this.ty = 0;
      this.cp1++;
      if (this.cdir == 1) {
         if ((TileMap.tileTypeAtPixel(this.cx + this.chw, this.cy - this.chh) & 4) == 4) {
            this.cvx = 0;
         }
      } else if ((TileMap.tileTypeAtPixel(this.cx - this.chw, this.cy - this.chh) & 8) == 8) {
         this.cvx = 0;
      }

      if (this.cy > this.ch && TileMap.tileTypeAt(this.cx, this.cy - this.ch + 24, 8192)) {
         if (!TileMap.tileTypeAt(this.cx, this.cy, 2)) {
            this.statusMe = 4;
            this.cp1 = 0;
            this.cp2 = 0;
            this.cvy = 1;
         } else {
            this.cy = TileMap.tileYofPixel(this.cy);
         }
      }

      this.cx = this.cx + this.cvx;
      this.cy = this.cy + this.cvy;
      if (this.cy < 0) {
         this.cy = this.cvy = 0;
      }

      if (this.cvy == 0) {
         if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) != 2) {
            this.statusMe = 4;
            this.cvx = (this.cspeed >> 1) * this.cdir;
            this.cp1 = this.cp2 = 0;
         }
      } else if (this.cvy < 0) {
         this.cvy++;
         if (this.cvy == 0) {
            this.cvy = 1;
         }
      } else {
         if (this.cvy < 20 && this.cp1 % 5 == 0) {
            this.cvy++;
         }

         if (this.cvy > 3) {
            this.cvy = 3;
         }

         if ((TileMap.tileTypeAtPixel(this.cx, this.cy + 3) & 2) == 2 && this.cy <= TileMap.tileXofPixel(this.cy + 3)) {
            this.cvx = this.cvy = 0;
            this.cy = TileMap.tileXofPixel(this.cy + 3);
         }
      }

      if (this.cvx > 0) {
         this.cvx--;
      } else if (this.cvx < 0) {
         this.cvx++;
      }
   }

   public void paint(mGraphics g) {
      if (!this.isHide) {
         if (this.isMafuba) {
            this.paintCharWithoutSkill(g);
         } else if (this.isMabuHold) {
            if (this.cmtoChar) {
               GameScr.cmtoX = this.cx - GameScr.gW2;
               GameScr.cmtoY = this.cy - GameScr.gH23 - 1;
               if (!GameCanvas.isTouchControl) {
                  GameScr.cmtoX = GameScr.cmtoX + GameScr.gW6 * this.cdir;
               }
            }
         } else if (this.isPaint()) {
            if (this.petFollow != null) {
               PetFollow petfollow = this.petFollow;
               int i = 32;
               int j = 32;
               int k = GameCanvas.gameTick % 10 > 5 ? 1 : 0;
               if (petfollow.fimg > 0) {
                  i = petfollow.wimg;
                  j = petfollow.himg;
                  k = 0;
               }

               SmallImage.drawSmallImage(
                  g, petfollow.smallID, petfollow.f, petfollow.cmx, petfollow.cmy + 3 + k, i, j, petfollow.dir == 1 ? 0 : 2, StaticObj.VCENTER_HCENTER
               );
            }

            if (!ReduceGraphics.enabled && this.xMount > GameScr.cmx && this.xMount < GameScr.cmx + GameCanvas.w) {
               if (this.me) {
                  if (this.isEndMount || this.isStartMount || this.isMount) {
                     if (this.idMount >= idNewMount) {
                        FrameImage frameimage1;
                        if ((frameimage1 = mSystem.getFrameImage(this.strMount + (this.idMount - idNewMount) + "_0")) != null) {
                           frameimage1.drawFrame(this.frameNewMount / 2 % frameimage1.nFrame, this.xMount, this.yMount + this.yBobMount, this.transMount, 3, g);
                        }
                     } else if (!this.isSpeacialMount) {
                        if (this.isEventMount) {
                           g.drawRegion(
                              imgDragonWing,
                              0,
                              this.mountFrames[this.frameMount] * 60,
                              60,
                              60,
                              this.transMount,
                              this.xMount + this.dxMount,
                              this.yMount + this.dyMount + this.yBobMount,
                              0
                           );
                        } else if (this.mountGender == 2) {
                           if (!this.isMountVip) {
                              g.drawRegion(
                                 imgMount30,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           } else {
                              g.drawRegion(
                                 imgMount31,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           }
                        } else if (this.mountGender == 1) {
                           if (!this.isMountVip) {
                              g.drawRegion(
                                 imgMount20,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           } else {
                              g.drawRegion(
                                 imgMount22,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           }
                        }
                     }
                  }
               } else if (!this.me) {
                  if (this.idMount >= idNewMount) {
                     FrameImage frameimage;
                     if ((frameimage = mSystem.getFrameImage(this.strMount + (this.idMount - idNewMount) + "_0")) != null) {
                        frameimage.drawFrame(this.frameNewMount / 2 % frameimage.nFrame, this.xMount, this.yMount + this.yBobMount, this.transMount, 3, g);
                     }
                  } else if (!this.isSpeacialMount) {
                     if (this.isEventMount) {
                        g.drawRegion(
                           imgDragonWing,
                           0,
                           this.mountFrames[this.frameMount] * 60,
                           60,
                           60,
                           this.transMount,
                           this.xMount + this.dxMount,
                           this.yMount + this.dyMount + this.yBobMount,
                           0
                        );
                     } else if (this.isMount) {
                        if (this.mountGender == 2) {
                           if (!this.isMountVip) {
                              g.drawRegion(
                                 imgMount30,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           } else {
                              g.drawRegion(
                                 imgMount31,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           }
                        } else if (this.mountGender == 1) {
                           if (!this.isMountVip) {
                              g.drawRegion(
                                 imgMount20,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           } else {
                              g.drawRegion(
                                 imgMount22,
                                 0,
                                 this.mountFrames[this.frameMount] * 40,
                                 50,
                                 40,
                                 this.transMount,
                                 this.xMount + this.dxMount,
                                 this.yMount + this.dyMount + this.yBobMount,
                                 0
                              );
                           }
                        }
                     }
                  }
               }
            }

            if ((!TileMap.isInAirMap() || this.cy < TileMap.pxh - 48) && !this.isTeleport) {
               if (this.holder && GameCanvas.gameTick % 2 == 0) {
                  g.setColor(16185600);
                  if (this.charHold != null) {
                     g.drawLine(this.cx, this.cy - this.ch / 2, this.charHold.cx, this.charHold.cy - this.charHold.ch / 2);
                  }

                  if (this.mobHold != null) {
                     g.drawLine(this.cx, this.cy - this.ch / 2, this.mobHold.x, this.mobHold.y - this.mobHold.h / 2);
                  }
               }

               if (!HideObjects.hideAura
                  && (!this.me || isPaintAura2)
                  && this.idAuraEff < 0
                  && (this.statusMe == 1 || this.statusMe == 6)
                  && mSystem.currentTimeMillis() - this.timeStartAura > 0L
                  && !this.isCopy
                  && this.clevel >= 16) {
                  int l = 7598;
                  if (this.clevel >= 19) {
                     l = 7676;
                  }

                  if (this.clevel >= 22) {
                     l = 7677;
                  }

                  if (this.clevel >= 25) {
                     l = 7678;
                  }

                  if (l != -1) {
                     Small small;
                     if ((small = SmallImage.imgNew[l]) == null) {
                        SmallImage.createImage(l);
                     } else {
                        l = GameCanvas.gameTick / 4 % 4 * (mGraphics.getImageHeight(small.img) / 4);
                        g.drawRegion(small.img, 0, l, mGraphics.getImageWidth(small.img), mGraphics.getImageHeight(small.img) / 4, 0, this.cx, this.cy + 2, 33);
                     }
                  }
               }

               FrameImage frameimage2;
               if (!ReduceGraphics.enabled
                  && (!this.me || isPaintAura)
                  && this.idAuraEff >= 0
                  && (this.statusMe == 1 || this.statusMe == 6)
                  && !GameCanvas.panel.isShow
                  && mSystem.currentTimeMillis() - this.timeStartAura > 0L
                  && (frameimage2 = mSystem.getFrameImage(this.strAura + this.idAuraEff + "_0")) != null) {
                  frameimage2.drawFrame(GameCanvas.gameTick / 4 % frameimage2.nFrame, this.cx, this.cy, this.cdir == 1 ? 0 : 2, 33, g);
               }

               this.paintEffBehind(g);
               if (!ReduceGraphics.enabled && this.idEff_Set_Item != -1) {
                  if (this.fraEffSetItem0 != null) {
                     this.fraEffSetItem0.drawFrame(GameCanvas.gameTick / 4 % this.fraEffSetItem0.nFrame, this.cx, this.cy + 3, this.cdir == 1 ? 0 : 2, 33, g);
                  } else {
                     this.fraEffSetItem0 = mSystem.getFrameImage(this.strEffSetItem + this.idEff_Set_Item + "_0");
                  }
               }

               this.paintOverlay(g);
               if (this.afterImageTime > 0) {
                  if (GameCanvas.gameTick % 2 == 0) {
                     this.paintCharBody(g, this.shadowX, this.shadowY, this.cdir, 25, true);
                  } else if (this.afterImageTime > 5) {
                     this.paintCharBody(g, this.shadowX, this.shadowY, this.cdir, 7, true);
                  }
               }

               if (this.isPaint()
                  || this.skillPaint == null
                  || this.skillPaint.id >= 70 && this.skillPaint.id <= 76
                  || this.skillPaint.id >= 77 && this.skillPaint.id <= 83) {
                  if (this.statusMe != 15 && (this.teleportInfo == null || this.teleportInfo[0] <= 0)) {
                     Part part = GameScr.parts[this.getAnimatedHeadFrame(this.head)];
                     int i1x = CharInfo[this.cf][0][2] - part.pi[CharInfo[this.cf][0][0]].dy + 5;
                     if ((!this.isInvisiblez || this.me) && (this.me || TileMap.mapID != 113 || this.cy < 360)) {
                        if (this.me) {
                           i1x += 5;
                           this.paintHp(g, this.cx, this.cy - i1x + 3);
                        } else {
                           boolean flag1 = myChar.clan != null && this.clanID == myChar.clan.ID;
                           boolean flag4 = this.cTypePk == 3 || this.cTypePk == 5;
                           boolean flag = this.cTypePk == 4;
                           if (this.cName.startsWith("$")) {
                              this.cName = this.cName.substring(1);
                              this.isPet = true;
                           }

                           if (this.cName.startsWith("#")) {
                              this.cName = this.cName.substring(1);
                              this.isMiniPet = true;
                           }

                           if (myCharz().charFocus != null && myCharz().charFocus.equals(this)) {
                              i1x += 5;
                              this.paintHp(g, this.cx, this.cy - i1x + 3);
                           }

                           i1x += mFont.tahoma_7.getWidth();
                           mFont mfont = mFont.tahoma_7_whiteSmall;
                           if (this.isPet || this.isMiniPet) {
                              mfont = mFont.tahoma_7_blue1Small;
                           } else if (flag4) {
                              mfont = mFont.nameFontRed;
                           } else if (flag) {
                              mfont = mFont.nameFontYellow;
                           } else if (flag1) {
                              mfont = mFont.nameFontGreen;
                           }

                           if (TileMap.mapID == 170) {
                              if (this.flagImage == 2325) {
                                 mfont = mFont.tahoma_7_blue;
                              } else if (this.flagImage == 2323) {
                                 mfont = mFont.tahoma_7_red;
                              }
                           }

                           if ((this.canPaintName || flag4 || flag) && !flag1) {
                              if (mSystem.clientType == 1) {
                                 mfont.drawString(g, this.cName, this.cx, this.cy - i1x, 2, mFont.tahoma_7_greySmall);
                              } else {
                                 mfont.drawString(g, this.cName, this.cx, this.cy - i1x, 2);
                              }

                              i1x += mFont.tahoma_7.getWidth();
                           }

                           if (flag1) {
                              if (myCharz().charFocus != null && myCharz().charFocus.equals(this)) {
                                 mfont.drawString(g, this.cName, this.cx, this.cy - i1x, 2, mFont.tahoma_7_greySmall);
                              } else if (this.charFocus == null) {
                                 mfont.drawString(g, this.cName, this.cx - 10, this.cy - i1x + 3, 0, mFont.tahoma_7_grey);
                                 this.paintHp(g, this.cx - 16, this.cy - i1x + 10);
                              }
                           }
                        }
                     }

                     if (this.skillPaint == null || this.skillInfoPaint() == null || this.indexSkill >= this.skillInfoPaint().length) {
                        this.paintCharWithoutSkill(g);
                     }

                     if (this.arr != null) {
                        this.arr.paint(g);
                     }

                     if (this.dart != null) {
                        this.dart.paint(g);
                     }

                     this.paintEffect(g);
                     this.paintMount(g);
                     if (!ReduceGraphics.enabled && this.idEff_Set_Item != -1) {
                        if (this.fraEffSetItem1 != null) {
                           this.fraEffSetItem1
                              .drawFrame(GameCanvas.gameTick / 4 % this.fraEffSetItem1.nFrame, this.cx, this.cy + 8, this.cdir == 1 ? 0 : 2, 33, g);
                        } else {
                           this.fraEffSetItem1 = mSystem.getFrameImage(this.strEffSetItem + this.idEff_Set_Item + "_1");
                        }
                     }

                     if (!HideObjects.hideAura && isPaintAura2) {
                        if (this.statusMe != 1 && this.statusMe != 6) {
                           this.timeStartAura = mSystem.currentTimeMillis() + 1500L;
                           this.auraDustPending1 = true;
                           this.auraDustPending2 = true;
                        } else if (mSystem.currentTimeMillis() - this.timeStartAura > 0L) {
                           if (this.isCopy) {
                              if (GameCanvas.gameTick % 2 == 0) {
                                 this.auraFrame++;
                              }

                              if (this.auraFrame > 6) {
                                 this.auraFrame = 0;
                              }

                              g.drawImage(GameCanvas.imgViolet[this.auraFrame], this.cx, this.cy + 9, 33);
                           } else {
                              if (this.clevel >= 14 && !GameCanvas.lowGraphic) {
                                 boolean flag2 = false;
                                 if (mSystem.currentTimeMillis() - this.timeStartAura > -1000L && this.auraDustPending1) {
                                    flag2 = true;
                                    this.auraDustPending1 = false;
                                 }

                                 if (mSystem.currentTimeMillis() - this.timeStartAura > -500L && this.auraDustPending2) {
                                    flag2 = true;
                                    this.auraDustPending2 = false;
                                 }

                                 if (flag2) {
                                    GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
                                    GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                                    this.addDustEff(1);
                                 }
                              }

                              if (this.clevel == 14) {
                                 if (GameCanvas.gameTick % 2 == 0) {
                                    this.auraFrame++;
                                 }

                                 if (this.auraFrame > 6) {
                                    this.auraFrame = 0;
                                 }

                                 g.drawImage(GameCanvas.imgBlue[this.auraFrame], this.cx, this.cy + 9, 33);
                              } else if (this.clevel == 15) {
                                 if (GameCanvas.gameTick % 2 == 0) {
                                    this.auraFrame++;
                                 }

                                 if (this.auraFrame > 6) {
                                    this.auraFrame = 0;
                                 }

                                 g.drawImage(GameCanvas.imgViolet[this.auraFrame], this.cx, this.cy + 9, 33);
                              } else if (this.clevel >= 16) {
                                 int j1 = -1;
                                 if (this.clevel >= 16 && this.clevel < 22) {
                                    j1 = 7599;
                                 }

                                 if (j1 != -1) {
                                    Small small1;
                                    if ((small1 = SmallImage.imgNew[7599]) == null) {
                                       SmallImage.createImage(7599);
                                    } else {
                                       j1 = GameCanvas.gameTick / 4 % 4 * (mGraphics.getImageHeight(small1.img) / 4);
                                       g.drawRegion(
                                          small1.img,
                                          0,
                                          j1,
                                          mGraphics.getImageWidth(small1.img),
                                          mGraphics.getImageHeight(small1.img) / 4,
                                          0,
                                          this.cx,
                                          this.cy + 2,
                                          33
                                       );
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if ((!this.me || isPaintAura) && this.idAuraEff >= 0) {
                        if (this.statusMe != 1 && this.statusMe != 6) {
                           this.timeStartAura = mSystem.currentTimeMillis() + 1500L;
                           this.auraDustPending1 = true;
                           this.auraDustPending2 = true;
                        } else if (!GameCanvas.panel.isShow && !GameCanvas.lowGraphic) {
                           boolean flag3 = false;
                           if (mSystem.currentTimeMillis() - this.timeStartAura > -1000L && this.auraDustPending1) {
                              flag3 = true;
                              this.auraDustPending1 = false;
                           }

                           if (mSystem.currentTimeMillis() - this.timeStartAura > -500L && this.auraDustPending2) {
                              flag3 = true;
                              this.auraDustPending2 = false;
                           }

                           if (flag3) {
                              GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
                              GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                              this.addDustEff(1);
                           }

                           FrameImage frameimage3;
                           if (mSystem.currentTimeMillis() - this.timeStartAura > 0L
                              && (frameimage3 = mSystem.getFrameImage(this.strAura + this.idAuraEff + "_1")) != null) {
                              frameimage3.drawFrame(GameCanvas.gameTick / 4 % frameimage3.nFrame, this.cx, this.cy + 2, this.cdir == 1 ? 0 : 2, 33, g);
                           }
                        }
                     }

                     this.paintEffFront(g);
                     if (!this.isSkillSpecial && this.handPointX != 0 && this.handPointY != 0 && this.statusMe != 14) {
                        byte b0 = 0;
                        i1x = this.cx - 30;
                        int k1 = this.cy - 15;
                        if (Res.abs(this.cy - this.handPointY) > 150) {
                           if (this.cy > this.handPointY) {
                              b0 = 7;
                              i1x = this.cx;
                              k1 = this.cy - 15 - 60;
                           } else {
                              b0 = 5;
                              i1x = this.cx;
                              k1 = this.cy - 15 + 60;
                           }
                        } else if (this.cx > this.handPointX) {
                           b0 = 2;
                        } else if (this.cx <= this.handPointX) {
                           i1x = this.cx + 30;
                        }

                        if (GameCanvas.gameTick % 10 >= 5) {
                           if (Res.abs(this.cx - this.handPointX) > 100) {
                              g.drawRegion(GameScr.arrow, 0, 0, 13, 16, b0, i1x, k1, StaticObj.VCENTER_HCENTER);
                              return;
                           }

                           if (Res.abs(this.cx - this.handPointX) < 50) {
                              g.drawImage(Panel.imgBantay, this.handPointX + -30, this.handPointY - 60 + 5, 0);
                           }
                        }
                     }
                  }
               } else {
                  if (this.skillPaint != null) {
                     this.indexSkill = this.skillInfoPaint().length;
                     this.skillPaint = null;
                  }

                  this.effPaints = null;
                  this.unusedEffCharPaint = null;
                  this.effTask = null;
                  this.indexEff = -1;
                  this.indexEffTask = -1;
               }
            }
         }
      }
   }

   public void hide() {
      this.isHide = true;
      EffecMn.addEff(new Effect(107, this.cx, this.cy + 25, 3, 15, 1));
   }

   public final void setPartTemp(int headId, int bodyId, int legId, int bagId) {
      if (headId != -1) {
         this.head = headId;
      }

      if (bodyId != -1) {
         this.body = bodyId;
      }

      if (legId != -1) {
         this.leg = legId;
      }

      if (bagId != -1) {
         this.bag = bagId;
      }
   }

   public final void startDie(short toX, short toY) {
      this.isMonkey = 0;
      this.isWaitMonkey = false;
      if (!this.me || !this.isDie) {
         if (this.me) {
            this.isLockMove = true;

            for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
               ((Char)GameScr.vCharInMap.elementAt(i)).killCharId = -9999;
            }

            if (GameCanvas.panel != null && GameCanvas.panel.cp != null) {
               GameCanvas.panel.cp = null;
            }

            if (GameCanvas.panel2 != null && GameCanvas.panel2.cp != null) {
               GameCanvas.panel2.cp = null;
            }
         }

         this.statusMe = 5;
         this.cp2 = toX;
         this.cp3 = toY;
         this.cp1 = 0;
         this.cHP = 0L;
         this.testCharId = -9999;
         this.killCharId = -9999;
         if (this.me && this.myskill != null && this.myskill.template.id != 14) {
            this.stopUseChargeSkill();
         }

         this.cTypePk = 0;
      }
   }

   public final void resetPartTemp() {
      if (this.savedHead != -1) {
         this.head = this.savedHead;
         this.savedHead = -1;
      }

      if (this.savedBody != -1) {
         this.body = this.savedBody;
         this.savedBody = -1;
      }

      if (this.savedLeg != -1) {
         this.leg = this.savedLeg;
         this.savedLeg = -1;
      }

      if (this.savedBag != -1) {
         this.bag = this.savedBag;
         this.savedBag = -1;
      }
   }

   public int getTimeHold() {
      int i = 35;

      try {
         if (!this.me) {
            i = 120;
         } else {
            i = myCharz().getSkill(myCharz().nClass.skillTemplates[6]).point * 5;
         }
      } catch (Exception exception) {
         i = 35;
      }

      return i;
   }

   public void addDustEff(int type) {
      if (!GameCanvas.lowGraphic) {
         if (type == 1) {
            EffecMn.addEff(new Effect(19, this.cx - 5, this.cy + 20, 2, 1, -1));
            return;
         }

         if (type == 2) {
            if (this.me && this.isMonkey == 1) {
               return;
            }

            if (this.isNhapThe && GameCanvas.gameTick % 5 == 0) {
               EffecMn.addEff(new Effect(22, this.cx - 5, this.cy + 35, 2, 1, -1));
               return;
            }
         } else if (type == 3 && this.ySd - this.cy <= 5) {
            EffecMn.addEff(new Effect(19, this.cx - 5, this.ySd + 20, 2, 1, -1));
         }
      }
   }

   public final void setSkillPaint(SkillPaint sp, int skillType) {
      this.hasSendAttack = false;
      if (!this.stone && (!this.me || this.myskill.template.id != 9 || this.cHP > this.cHPFull / 10L)) {
         if (this.me) {
            if (this.mobFocus == null && this.charFocus == null) {
               this.stopUseChargeSkill();
            }

            if (this.mobFocus != null && (this.mobFocus.status == 1 || this.mobFocus.status == 0)) {
               this.stopUseChargeSkill();
            }

            if (this.charFocus != null && (this.charFocus.statusMe == 14 || this.charFocus.statusMe == 5)) {
               this.stopUseChargeSkill();
            }

            if (this.myskill.template.id == 23) {
               if (this.charFocus != null && this.charFocus.holdEffID != 0) {
                  return;
               }

               if (this.mobFocus != null && this.mobFocus.holdEffID != 0) {
                  return;
               }

               if (this.holdEffID != 0) {
                  return;
               }
            }

            if (this.sleepEff || this.blindEff) {
               return;
            }
         }

         if ((!this.me || this.dart == null) && !TileMap.isOfflineMap()) {
            long i = System.currentTimeMillis();
            if (this.me) {
               if (this.isSelectingSkillBuffToPlayer() && this.charFocus == null) {
                  return;
               }

               if (i - this.myskill.lastTimeUseThisSkill < this.myskill.coolDown) {
                  this.myskill.paintCanNotUseSkill = true;
                  return;
               }

               this.myskill.lastTimeUseThisSkill = i;
               if (this.myskill.template.manaUseType == 2) {
                  this.cMP = 1L;
               } else if (this.myskill.template.manaUseType != 1) {
                  this.cMP = this.cMP - this.myskill.manaUse;
               } else {
                  this.cMP = this.cMP - this.myskill.manaUse * this.cMPFull / 100L;
               }

               myCharz().cStamina--;
               GameScr.gI().isInjureMp = true;
               GameScr.gI().twMp = 0L;
               if (this.cMP < 0L) {
                  this.cMP = 0L;
               }
            }

            if (this.me) {
               if (this.myskill.template.id == 10) {
                  Service.gI().skill_not_focus((byte)4);
               }

               if (this.myskill.template.id == 11) {
                  Service.gI().skill_not_focus((byte)4);
               }

               if (this.myskill.template.id == 7) {
                  SoundMn.gI();
               }

               if (this.myskill.template.id == 6) {
                  Service.gI().skill_not_focus((byte)0);
                  GameScr.gI().isUseFreez = true;
                  SoundMn.gI();
               }

               if (this.myskill.template.id == 8) {
                  if (!this.isCharge) {
                     SoundMn.gI();
                     Service.gI().skill_not_focus((byte)1);
                     this.isCharge = true;
                     this.chargeStartTime = this.chargeNowTime = System.currentTimeMillis();
                  } else {
                     Service.gI().skill_not_focus((byte)3);
                     this.isCharge = false;
                     SoundMn.gI();
                  }
               }

               if (this.myskill.template.id == 13) {
                  if (this.isMonkey != 0) {
                     GameScr.gI().auto = 0;
                     return;
                  }

                  if (this.isCreateDark) {
                     return;
                  }

                  SoundMn.gI();
                  Service.gI().skill_not_focus((byte)6);
                  this.chargeCount = 0;
                  this.isWaitMonkey = true;
                  return;
               }

               if (this.myskill.template.id == 14) {
                  SoundMn.gI();
                  Service.gI().skill_not_focus((byte)7);
                  this.useChargeSkill(true);
               }

               if (this.myskill.template.id == 21) {
                  Service.gI().skill_not_focus((byte)10);
                  return;
               }

               if (this.myskill.template.id == 12) {
                  Service.gI().skill_not_focus((byte)8);
               }

               if (this.myskill.template.id == 19) {
                  Service.gI().skill_not_focus((byte)9);
                  return;
               }
            }

            if (this.isMonkey == 1 && sp.id >= 35 && sp.id <= 41) {
               sp = GameScr.sks[106];
            }

            if (sp.id >= 128 && sp.id <= 134) {
               sp = GameScr.sks[sp.id - 65];
               if (this.charFocus != null) {
                  this.cx = this.charFocus.cx;
                  this.cy = this.charFocus.cy;
                  this.currentMovePoint = null;
               }

               if (this.mobFocus != null) {
                  this.cx = this.mobFocus.x;
                  this.cy = this.mobFocus.y;
                  this.currentMovePoint = null;
               }

               ServerEffect.addServerEffect(60, this.cx, this.cy, 1);
               this.telePortSkill = true;
            }

            if (sp.id >= 107 && sp.id <= 113) {
               sp = GameScr.sks[sp.id - 44];
               EffecMn.addEff(new Effect(23, this.cx, this.cy + this.ch / 2, 3, 2, 1));
            }

            this.setAutoSkillPaint(sp, skillType);
         }
      }
   }

   public Effect getEffById(int id) {
      for (int i = 0; i < this.vEff.size(); i++) {
         Effect effect;
         if ((effect = (Effect)this.vEff.elementAt(i)).effId == id) {
            return effect;
         }
      }

      return null;
   }

   public final boolean hasOutfit1265(int itemId) {
      if (this.arrItemBody != null) {
         for (int i = 0; i < this.arrItemBody.length; i++) {
            if (this.arrItemBody[i] != null && this.arrItemBody[i].template != null && this.arrItemBody[i].template.id == 1265) {
               return true;
            }
         }
      }

      Res.err("tim kiem id cai trang 1265 ko tim thay");
      return false;
   }

   public final void show() {
      this.isHide = false;
      EffecMn.addEff(new Effect(107, this.cx, this.cy + 25, 3, 10, 1));
   }

   public static void clearMyChar() {
      myChar = null;
   }

   public void updateCharJump() {
      this.setMountIsStart();
      this.addDustEff(3);
      this.ty = 0;
      this.isFreez = false;
      if (this.isCharge) {
         this.isCharge = false;
         SoundMn.gI();
         Service.gI().skill_not_focus((byte)3);
      }

      this.cx = this.cx + this.cvx;
      this.cy = this.cy + this.cvy;
      if (this.cy < 0) {
         this.cy = 0;
         this.cvy = -1;
      }

      this.cvy++;
      if (this.cvy > 0) {
         this.cvy = 0;
      }

      label98:
      if (!this.me && this.currentMovePoint != null) {
         int i;
         if ((i = this.currentMovePoint.xEnd - this.cx) > 0) {
            if (this.cvx > i) {
               this.cvx = i;
            }

            if (this.cvx >= 0) {
               break label98;
            }
         } else if (i < 0) {
            if (this.cvx < i) {
               this.cvx = i;
            }

            if (this.cvx <= 0) {
               break label98;
            }
         }

         this.cvx = i;
      }

      if (this.cdir == 1) {
         if ((TileMap.tileTypeAtPixel(this.cx + this.chw, this.cy - 1) & 4) == 4 && this.cx <= TileMap.tileXofPixel(this.cx + this.chw) + 12) {
            this.cx = TileMap.tileXofPixel(this.cx + this.chw) - this.chw;
            this.cvx = 0;
         }
      } else if ((TileMap.tileTypeAtPixel(this.cx - this.chw, this.cy - 1) & 8) == 8 && this.cx >= TileMap.tileXofPixel(this.cx - this.chw) + 12) {
         this.cx = TileMap.tileXofPixel(this.cx + 24 - this.chw) + this.chw;
         this.cvx = 0;
      }

      if (this.cvy == 0) {
         if (this.me) {
            this.startFly();
         } else {
            this.stop();
         }
      }

      if (this.me && !ischangingMap && this.isInWaypoint() && !nro.hook.core.Travel.mapLocked()) {
         Service.gI().charMove();
         if (TileMap.isTrainingMap()) {
            ischangingMap = true;
            Service.gI().getMapOffline();
         } else {
            Service.gI().requestChangeMap();
         }

         isLockKey = true;
         ischangingMap = true;
         GameCanvas.clearKeyHold();
         GameCanvas.clearKeyPressed();
         InfoDlg.showWait();
      } else {
         if (this.statusMe != 16 && (TileMap.tileTypeAt(this.cx, this.cy - this.ch + 24, 8192) || this.cy < 0)) {
            this.statusMe = 4;
            this.cp1 = 0;
            this.cp2 = 0;
            this.cvy = 1;
            this.delayFall = 0;
            if (this.cy < 0) {
               this.cy = 0;
            }

            this.cy = TileMap.tileYofPixel(this.cy + 25);
            GameCanvas.clearKeyHold();
         }

         if (this.cp3 < 0) {
            this.cp3++;
         }

         this.cf = 7;
         if (!this.me && this.currentMovePoint != null && this.cy < this.currentMovePoint.yEnd) {
            this.stop();
         }
      }
   }

   public final boolean isMeCanAttackOtherPlayer(Char cAtt) {
      return cAtt != null
            && myCharz().myskill != null
            && myCharz().myskill.template.type != 2
            && (myCharz().myskill.template.type != 4 || cAtt.statusMe == 14 || cAtt.statusMe == 5)
         ? (
               cAtt.cTypePk == 3 && myCharz().cTypePk == 3
                  || myCharz().cTypePk == 5
                  || cAtt.cTypePk == 5
                  || myCharz().cTypePk == 1 && cAtt.cTypePk == 1
                  || myCharz().cTypePk == 4 && cAtt.cTypePk == 4
                  || myCharz().testCharId >= 0 && myCharz().testCharId == cAtt.charID
                  || myCharz().killCharId >= 0 && myCharz().killCharId == cAtt.charID && !isLang()
                  || cAtt.killCharId >= 0 && cAtt.killCharId == myCharz().charID && !isLang()
                  || myCharz().cFlag == 8 && cAtt.cFlag != 0
                  || myCharz().cFlag != 0 && cAtt.cFlag == 8
                  || myCharz().cFlag != cAtt.cFlag && myCharz().cFlag != 0 && cAtt.cFlag != 0
            )
            && cAtt.statusMe != 14
            && cAtt.statusMe != 5
         : false;
   }

   public Char() {
      this.statusMe = 6;
   }

   public final int getW() {
      return 24;
   }

   public final String getStrLevel() {
      String s;
      if ((s = this.strLevel[this.clevel] + "+" + this.cLevelPercent / 100L + "." + this.cLevelPercent % 100L + "%").length() > 23 && s.indexOf("cấp ") >= 0) {
         s = Res.replace(s, "cấp ", "c");
      }

      return s;
   }

   public static void taskAction(boolean isNextStep) {
      String s;
      NinjaUtil ninjautil;
      if ((s = (ninjautil = myCharz().taskMaint).contentInfo[ninjautil.index]) != null && !s.equals("")) {
         if (s.startsWith("#")) {
            s = NinjaUtil.replace(s, "#", "");
            Npc npc;
            (npc = new Npc(5, 0, -100, -100, 5, GameScr.info1.charId[myCharz().cgender][2])).cx = npc.cy = -100;
            npc.avatar = GameScr.info1.charId[myCharz().cgender][2];
            npc.charID = 5;
            if (GameCanvas.currentScreen == GameScr.instance) {
               ChatPopup.addNextPopUpMultiLine(s, npc);
            }
         } else {
            GameScr.info1.addInfo(s, 0);
         }
      }

      GameScr.isHaveSelectSkill = true;
      Res.outz("TASKx " + myCharz().taskMaint.taskId);
      if (myCharz().taskMaint.taskId <= 2) {
         myCharz().canFly = false;
      } else {
         myCharz().canFly = true;
      }

      GameScr.gI().left = null;
      if (ninjautil.taskId == 0) {
         Hint.isViewMap = false;
         Hint.isViewPotential = false;
         GameScr.gI().right = null;
         GameScr.isHaveSelectSkill = false;
         GameScr.gI().left = null;
         if (ninjautil.index < 4) {
            MagicTree.isPaint = false;
            GameScr.isPaintRada = -1;
         }

         if (ninjautil.index == 4) {
            GameScr.isPaintRada = 1;
            MagicTree.isPaint = true;
         }

         if (ninjautil.index >= 5) {
            GameScr.gI().right = GameScr.gI().cmdFocus;
         }
      }

      if (ninjautil.taskId == 1) {
         GameScr.isHaveSelectSkill = true;
      }

      if (ninjautil.taskId > 0) {
         GameScr.gI().right = GameScr.gI().cmdFocus;
         GameScr.gI().left = GameScr.gI().cmdMenu;
      }

      if (ninjautil.taskId >= 0) {
         Panel.isPaintMap = true;
      } else {
         Panel.isPaintMap = false;
      }

      if (ninjautil.taskId < 12) {
         GameCanvas.panel.mainTabName = mResources.mainTabNames;
      } else {
         GameCanvas.panel.mainTabName = mResources.mainTabNamesWithClan;
      }

      GameCanvas.panel.tabName[0] = GameCanvas.panel.mainTabName;
      if (myChar.taskMaint.taskId > 10) {
         Rms.saveRMSString("fake", "aa");
      }
   }

   public final void focusManualTo(Object objectz) {
      if (KeepTarget.target == null) {
         if (objectz instanceof Mob) {
            this.mobFocus = (Mob)objectz;
            this.deFocusNPC();
            this.charFocus = null;
            this.itemFocus = null;
         } else if (objectz instanceof Npc) {
            myCharz().mobFocus = null;
            myCharz().deFocusNPC();
            myCharz().npcFocus = (Npc)objectz;
            myCharz().charFocus = null;
            myCharz().itemFocus = null;
         } else if (objectz instanceof Char) {
            myCharz().mobFocus = null;
            myCharz().deFocusNPC();
            myCharz().charFocus = (Char)objectz;
            myCharz().itemFocus = null;
         } else if (objectz instanceof ItemMap) {
            myCharz().mobFocus = null;
            myCharz().deFocusNPC();
            myCharz().charFocus = null;
            myCharz().itemFocus = (ItemMap)objectz;
         }

         isManualFocus = true;
      }
   }

   public final void setHoldChar(Char target) {
      if (this.cx < target.cx) {
         this.cdir = 1;
      } else {
         this.cdir = -1;
      }

      this.charHold = target;
      this.holder = true;
      if (this.me) {
         this.holdStartTime = System.currentTimeMillis();
         this.holdSeconds = this.getTimeHold();
      }
   }

   public final Waypoint isInEnterOnlinePoint() {
      NinjaUtil ninjautil = myChar.taskMaint;
      if (myChar.taskMaint != null && ninjautil.taskId == 0 && ninjautil.index < 6) {
         return null;
      }

      int i = TileMap.vGo.size();

      for (byte b0 = 0; b0 < i; b0++) {
         Waypoint waypoint = (Waypoint)TileMap.vGo.elementAt(b0);
         if (PopUp.vPopups.size() >= i && !((PopUp)PopUp.vPopups.elementAt(b0)).isPaint) {
            return null;
         }

         if (this.cx >= waypoint.minX
            && this.cx <= waypoint.maxX
            && this.cy >= waypoint.minY
            && this.cy <= waypoint.maxY
            && waypoint.isEnter
            && !waypoint.isOffline) {
            return waypoint;
         }
      }

      return null;
   }

   public boolean isInWaypoint() {
      if (TileMap.isInAirMap() && this.cy >= TileMap.pxh - 48) {
         return true;
      }

      if (!this.isTeleport && !this.isTeleport1) {
         int i = TileMap.vGo.size();

         for (byte b0 = 0; b0 < i; b0++) {
            Waypoint waypoint = (Waypoint)TileMap.vGo.elementAt(b0);
            if ((TileMap.mapID == 47 || TileMap.isInAirMap()) && this.cy <= waypoint.minY + waypoint.maxY && this.cx > waypoint.minX && this.cx < waypoint.maxX
               )
             {
               if (TileMap.isInAirMap() && this.cTypePk != 0) {
                  return false;
               }

               return true;
            }

            if (this.cx >= waypoint.minX && this.cx <= waypoint.maxX && this.cy >= waypoint.minY && this.cy <= waypoint.maxY && !waypoint.isEnter) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean isSideHatFrame(int frameIndex) {
      return frameIndex == 2
         || frameIndex == 3
         || frameIndex == 4
         || frameIndex == 5
         || frameIndex == 6
         || frameIndex == 9
         || frameIndex == 10
         || frameIndex == 13
         || frameIndex == 14
         || frameIndex == 15
         || frameIndex == 16
         || frameIndex == 26
         || frameIndex == 27
         || frameIndex == 28
         || frameIndex == 29;
   }

   public final void useChargeSkillIfReady() {
      if (!this.me || !this.isFreez && !this.isTeleport1) {
         long i = System.currentTimeMillis();
         if (this.me && i - this.myskill.lastTimeUseThisSkill < this.myskill.coolDown) {
            this.myskill.paintCanNotUseSkill = true;
         } else {
            if (this.myskill.template.id == 10) {
               this.useChargeSkill(false);
            }

            if (this.myskill.template.id == 11) {
               this.useChargeSkill(true);
            }
         }
      } else {
         GameScr.gI().auto = 0;
      }
   }

   public void updateAnimatedHeadTick() {
      if (isAnimatedHead(this.head)) {
         this.partAnimTick++;
         if (this.partAnimTick <= 10000) {
            return;
         }
      }

      this.partAnimTick = 0;
   }

   public final boolean isSkillSpec() {
      return this.myskill != null && this.myskill.template.isSkillSpec();
   }

   public void updateResetPoint() {
      InfoDlg.hide();
      GameCanvas.clearAllPointerEvent();
      this.currentMovePoint = null;
      this.cp1++;
      this.cx = this.cx + (this.cp2 - this.cx) / 4;
      if (this.cp1 > 7) {
         this.cy = this.cy + (this.cp3 - this.cy) / 4;
      } else {
         this.cy = this.cy + (this.cp1 - 10);
      }

      if (Res.abs(this.cp2 - this.cx) < 4 && Res.abs(this.cp3 - this.cy) < 10) {
         this.cx = this.cp2;
         this.cy = this.cp3;
         this.statusMe = 1;
         this.cp3 = 0;
         ischangingMap = false;
         Service.gI().charMove();
      }

      this.cf = 23;
   }

   public void updateEff() {
      for (int i = 0; i < this.vEff.size(); i++) {
         ((Effect)this.vEff.elementAt(i)).update();
      }
   }

   public void clearFocus(int index) {
      if (KeepTarget.target == null) {
         if (index == 0) {
            this.deFocusNPC();
            this.charFocus = null;
            this.itemFocus = null;
         } else if (index == 1) {
            this.mobFocus = null;
            this.charFocus = null;
            this.itemFocus = null;
         } else if (index == 2) {
            this.mobFocus = null;
            this.deFocusNPC();
            this.itemFocus = null;
         } else if (index == 3) {
            this.mobFocus = null;
            this.deFocusNPC();
            this.charFocus = null;
         }
      }
   }

   public final boolean isUseChargeSkill() {
      return !this.isUseSkillAfterCharge && this.myskill != null && (this.myskill.template.id == 10 || this.myskill.template.id == 11);
   }

   public static boolean isCharInScreen(Char c) {
      int i = GameScr.cmx;
      int j = GameScr.cmx + GameCanvas.w;
      int k = GameScr.cmy + 10;
      int l = GameScr.cmy + GameScr.gH;
      return c.statusMe != 15 && !c.isInvisiblez && i <= c.cx && c.cx <= j && k <= c.cy && c.cy <= l;
   }

   public int getMonkeyTime() {
      int i = 120;

      try {
         if (!this.me) {
            i = 120;
         } else {
            i = myCharz().getSkill(myCharz().nClass.skillTemplates[4]).point * 10 + 50;
         }
      } catch (Exception exception) {
         i = 120;
      }

      return i;
   }

   public final void setAfterImage(int x, int y, int duration) {
      this.shadowX = x;
      this.shadowY = y;
      this.afterImageTime = 10;
   }

   public void stop() {
      this.statusMe = 6;
      this.cp3 = 0;
      this.cvx = 0;
      this.cvy = 0;
      this.cp1 = this.cp2 = 0;
   }

   public final void setDefaultPart() {
      this.setDefaultWeapon();
      this.setDefaultBody();
      this.setDefaultLeg();
   }

   public int getTimeProtect() {
      int i = 45;

      try {
         if (!this.me) {
            i = 45;
         } else {
            i = myCharz().getSkill(myCharz().nClass.skillTemplates[7]).point * 5 + 10;
         }
      } catch (Exception exception) {
         i = 45;
      }

      return i;
   }

   public final void stopMoving() {
   }

   public void deFocusNPC() {
      if (this.me && this.npcFocus != null) {
         if (!GameCanvas.menu.showMenu) {
            chatPopup = null;
         }

         this.npcFocus = null;
      }
   }

   public final void setFusion(byte fusion) {
      // fused or split is game state, not an effect: "Xoá hiệu ứng" (hideFusion) skipped it too, so Tự hợp thể never
      // saw the fusion and used the Porata earring again 10 s later, which split it (user report 2026-11-07)
      this.isNhapThe = fusion != 1;
      if ((fusion == 4 || fusion == 5) && this.me) {
         Service.gI().funsion(fusion); // the stock reply, also with the effect hidden (as MOD DP 250 does)
      }

      if (!HideObjects.hideFusion) {
         this.tFusion = 0;
         if (fusion == 4 || fusion == 5) {
            EffecMn.addEff(new Effect(34, this.cx, this.cy + 12, 2, 1, -1));
         }

         if (fusion == 6) {
            EffecMn.addEff(new Effect(38, this.cx, this.cy + 12, 2, 1, -1));
         }

         if (this.me) {
            GameCanvas.panel.hideNow();
            isLockKey = true;
         }

         this.isFusion = true;
         if (fusion == 1) {
            this.isNhapThe = false;
         } else {
            this.isNhapThe = true;
         }
      }
   }

   public final void liveFromDead() {
      this.cHP = this.cHPFull;
      this.cMP = this.cMPFull;
      this.statusMe = 1;
      this.cp1 = this.cp2 = this.cp3 = 0;
      ServerEffect.addServerEffect(109, this, 2);
      GameScr.gI().center = null;
      GameScr.isHaveSelectSkill = true;
   }

   public int getSkill6Time() {
      int i = 11;

      try {
         if (!this.me) {
            i = 11;
         } else {
            i = myCharz().getSkill(myCharz().nClass.skillTemplates[6]).point + 4;
         }
      } catch (Exception exception) {
         i = 11;
      }

      return i;
   }

   public int getFixedTime4() {
      return 4;
   }

   public final void setPowerInfo(String info, short p, short maxP, short sc) {
      this.powerPoint = p;
      this.strInfo = info;
      this.maxPowerPoint = maxP;
      this.secondPower = sc;
      Res.outz("sc= " + sc + " max= " + maxP);
      this.lastSecondPowerTick = this.lastPowerCheckTime = System.currentTimeMillis();
   }

   public final void removeBlindEff() {
      this.blindEff = false;
   }

   public final void removeAllEff() {
      if (this.holdEffID != 0) {
         this.holdEffID = 0;
      }

      if (this.holder) {
         this.holder = false;
      }

      if (this.protectEff) {
         this.protectEff = false;
      }

      this.effProtect = null;
      this.charHold = null;
      this.mobHold = null;
      this.blindEff = false;
      this.sleepEff = false;
   }

   public int getAnimatedHeadFrame(int partId) {
      for (int i = 0; i < partAnimFrames.length; i++) {
         if (partAnimFrames[i][0] == partId) {
            return partAnimFrames[i][this.partAnimTick / 4 % partAnimFrames[i].length];
         }
      }

      return partId;
   }

   public void stepSkillPaint() {
      if (this.statusMe != 14 && this.statusMe != 5) {
         if (this.skillPaint != null
            && (
               this.charFocus != null && this.isMeCanAttackOtherPlayer(this.charFocus) && this.charFocus.statusMe == 14
                  || this.mobFocus != null && this.mobFocus.status == 0
            )) {
            if (!this.me) {
               if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) == 2) {
                  this.statusMe = 1;
               } else {
                  this.statusMe = 6;
               }

               this.cp3 = 0;
            }

            this.indexSkill = 0;
            this.skillPaint = null;
            this.skillPaintRandomPaint = null;
            this.eff0 = this.eff1 = this.eff2 = null;
            this.i0 = this.i1 = this.i2 = 0;
            this.mobFocus = null;
            this.charFocus = null;
            this.effPaints = null;
            this.currentMovePoint = null;
            this.arr = null;
            if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) != 2) {
               this.delayFall = 5;
            }
         }

         if (this.skillPaint != null && this.arr == null && this.skillInfoPaint() != null && this.indexSkill >= this.skillInfoPaint().length) {
            if (!this.me) {
               if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) == 2) {
                  this.statusMe = 1;
               } else {
                  this.statusMe = 6;
               }

               this.cp3 = 0;
            }

            this.indexSkill = 0;
            this.skillPaint = null;
            this.skillPaintRandomPaint = null;
            this.eff0 = this.eff1 = this.eff2 = null;
            this.i0 = this.i1 = this.i2 = 0;
            this.arr = null;
            if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) != 2) {
               this.delayFall = 5;
            }
         }

         SkillInfoPaint[] askillinfopaint;
         if ((askillinfopaint = this.skillInfoPaint()) != null && this.indexSkill >= 0 && this.indexSkill <= askillinfopaint.length - 1) {
            if (askillinfopaint[this.indexSkill].effS0Id != 0) {
               this.eff0 = GameScr.efs[askillinfopaint[this.indexSkill].effS0Id - 1];
               this.i0 = this.dx0 = this.dy0 = 0;
            }

            if (askillinfopaint[this.indexSkill].effS1Id != 0) {
               this.eff1 = GameScr.efs[askillinfopaint[this.indexSkill].effS1Id - 1];
               this.i1 = this.dx1 = this.dy1 = 0;
            }

            if (askillinfopaint[this.indexSkill].effS2Id != 0) {
               this.eff2 = GameScr.efs[askillinfopaint[this.indexSkill].effS2Id - 1];
               this.i2 = this.dx2 = this.dy2 = 0;
            }

            int i = this.indexSkill;
            if (askillinfopaint != null && askillinfopaint[i] != null && i >= 0 && i <= askillinfopaint.length - 1 && askillinfopaint[i].arrowId != 0) {
               int j = askillinfopaint[i].arrowId;
               if (askillinfopaint[i].arrowId >= 100) {
                  IMapObject imapobject;
                  if (this.mobFocus == null) {
                     imapobject = this.charFocus;
                  } else {
                     imapobject = this.mobFocus;
                  }

                  IMapObject imapobject1 = imapobject;
                  if (imapobject != null) {
                     int k = Res.abs(imapobject1.getX() - this.cx);
                     int l = Res.abs(imapobject1.getY() - this.cy);
                     byte b0;
                     if (k > l * 4) {
                        b0 = 0;
                     } else {
                        if (imapobject1.getY() < this.cy) {
                           b0 = -3;
                        } else {
                           b0 = 3;
                        }

                        BigBoss bigboss;
                        if (imapobject1 instanceof BigBoss && (bigboss = (BigBoss)imapobject1).isSecondForm) {
                           b0 = -20;
                        }
                     }

                     this.dart = new PlayerDart(
                        this, j - 100, this.skillPaintRandomPaint, this.cx + (askillinfopaint[i].adx - 10) * this.cdir, this.cy + askillinfopaint[i].ady + b0
                     );
                     if (this.myskill != null) {
                        if (this.myskill.template.id == 1) {
                           SoundMn.gI();
                        } else if (this.myskill.template.id == 3) {
                           SoundMn.gI();
                        } else if (this.myskill.template.id == 5) {
                           SoundMn.gI();
                        } else if (this.myskill.template.id == 11) {
                           SoundMn.gI();
                        }
                     }
                  } else if (this.isFlyAndCharge || this.isUseSkillAfterCharge) {
                     this.stopUseChargeSkill();
                  }
               } else {
                  this.arr = new Arrow(this, GameScr.arrs[j - 1]);
                  this.arr.life = 10;
                  this.arr.x = this.cx + askillinfopaint[i].adx;
                  this.arr.ay = this.cy + askillinfopaint[i].ady;
               }
            }

            if ((
                  this.mobFocus != null
                     || !this.me && this.charFocus != null
                     || this.me
                        && this.charFocus != null
                        && (this.isMeCanAttackOtherPlayer(this.charFocus) || this.isSelectingSkillBuffToPlayer())
                        && this.arr == null
                        && this.dart == null
               )
               && this.indexSkill == askillinfopaint.length - 1) {
               this.setAttack();
            }

            if (!this.me) {
               IMapObject imapobject2 = null;
               if (this.mobFocus != null) {
                  imapobject2 = this.mobFocus;
               } else if (this.charFocus != null) {
                  imapobject2 = this.charFocus;
               }

               if (imapobject2 != null) {
                  if (Res.abs(imapobject2.getX() - this.cx) < 10) {
                     if (imapobject2.getX() > this.cx) {
                        this.cx -= 10;
                     } else {
                        this.cx += 10;
                     }
                  }

                  if (imapobject2.getX() > this.cx) {
                     this.cdir = 1;
                     return;
                  }

                  this.cdir = -1;
               }
            }
         }
      }
   }

   public final void setDefaultLeg() {
      if (this.cgender == 0) {
         this.leg = 58;
      } else if (this.cgender == 1) {
         this.leg = 60;
      } else if (this.cgender == 2) {
         this.leg = 58;
      }
   }

   public static boolean isAnimatedHead(int partId) {
      for (int i = 0; i < partAnimFrames.length; i++) {
         if (partAnimFrames[i][0] == partId) {
            return true;
         }
      }

      return false;
   }

   public int getSkill2Time() {
      int i = 9;

      try {
         if (!this.me) {
            i = 9;
         } else {
            i = (myCharz().getSkill(myCharz().nClass.skillTemplates[2]).point + 2) * (isWearingFullSetOption(141) ? 2 : 1);
         }
      } catch (Exception exception) {
         i = 9;
      }

      return i;
   }

   public final boolean focusToAttack() {
      return this.mobFocus != null || this.charFocus != null && this.isMeCanAttackOtherPlayer(this.charFocus);
   }

   public final void paintHead(mGraphics g, int x, int y, int look) {
      Part part = GameScr.parts[this.head];
      SmallImage.drawSmallImage(g, part.pi[CharInfo[0][0][0]].id, x + CharInfo[0][0][1] + part.pi[CharInfo[0][0][0]].dx - 3, y + 3, look, 36);
   }

   public final void removeFusion() {
      this.isFusion = false;
      isLockKey = false;
      this.tFusion = 0;
   }

   public final void removeHuytSao() {
      this.huytSao = false;
   }

   public void updateMount() {
      this.frameMount++;
      if (this.frameMount > this.mountFrames.length - 1) {
         this.frameMount = 0;
      }

      this.frameNewMount++;
      if (this.frameNewMount > 1000) {
         this.frameNewMount = 0;
      }

      if (this.isStartMount && !this.isMount) {
         this.yMount = this.cy;
         if (this.transMount == 0) {
            if (this.xMount - this.cx >= this.speedMount) {
               this.xMount = this.xMount - this.speedMount;
               return;
            }

            this.xMount = this.cx;
            this.isMount = true;
            this.isEndMount = false;
            return;
         }

         if (this.transMount == 2) {
            if (this.cx - this.xMount >= this.speedMount) {
               this.xMount = this.xMount + this.speedMount;
               return;
            }

            this.xMount = this.cx;
            this.isMount = true;
            this.isEndMount = false;
            return;
         }
      } else {
         if (this.isMount) {
            if ((this.statusMe == 14 || this.ySd - this.cy < 24) && this.ySd - this.cy < 24 && !this.isEndMount) {
               this.isStartMount = false;
               this.isMount = false;
               this.isEndMount = true;
               this.mountDistance = 0;
            }

            if (this.cp1 % 15 < 5) {
               this.cf = 0;
            } else {
               this.cf = 1;
            }

            this.transMount = this.cdir;
            this.updateSuperEff();
            if (this.transMount < 0) {
               this.transMount = 0;
               this.dxMount = -19;
            } else if (this.transMount == 1) {
               this.transMount = 2;
               this.dxMount = -31;
               if (this.isEventMount) {
                  this.dxMount = -38;
               }
            }

            if (this.skillInfoPaint() != null) {
               this.dyMount = -15;
            } else {
               this.dyMount = -17;
            }

            this.yMount = this.cy;
            this.xMount = this.cx;
            return;
         }

         if (this.isEndMount) {
            if (this.transMount == 0) {
               if (this.xMount > GameScr.cmx - 100) {
                  this.xMount -= 20;
                  return;
               }

               this.isStartMount = false;
               this.isMount = false;
               this.isEndMount = false;
               return;
            }

            if (this.transMount == 2) {
               if (this.xMount < GameScr.cmx + GameCanvas.w + 50) {
                  this.xMount += 20;
                  return;
               }

               this.isStartMount = false;
               this.isMount = false;
               this.isEndMount = false;
               return;
            }
         } else if (!this.isStartMount || !this.isMount || !this.isEndMount) {
            this.xMount = GameScr.cmx - 100;
            this.yMount = GameScr.cmy - 100;
         }
      }
   }

   public final void removeHoleEff() {
      if (this.holder) {
         this.holder = false;
         this.charHold = null;
         this.mobHold = null;
      } else {
         this.holdEffID = 0;
         this.charHold = null;
         this.mobHold = null;
      }
   }

   public final boolean isOutOfScreenX() {
      return this.cx < GameScr.cmx ? true : this.cx > GameScr.cmx + GameScr.gW;
   }

   public final void stackBoxItems() {
      try {
         MyVector myvector = new MyVector("items");

         for (int i = 0; i < this.arrItemBox.length; i++) {
            Item item;
            if ((item = this.arrItemBox[i]) != null && item.template.isUpToUp && !item.isExpires) {
               myvector.addElement(item);
            }
         }

         for (int k = 0; k < myvector.size(); k++) {
            Item item2;
            if ((item2 = (Item)myvector.elementAt(k)) != null) {
               for (int j = k + 1; j < myvector.size(); j++) {
                  Item item1;
                  if ((item1 = (Item)myvector.elementAt(j)) != null && item2.template.equals(item1.template) && item2.isLock == item1.isLock) {
                     item2.quantity = item2.quantity + item1.quantity;
                     this.arrItemBox[item1.indexUI] = null;
                     myvector.setElementAt(null, j);
                  }
               }
            }
         }

         for (int l = 0; l < this.arrItemBox.length; l++) {
            if (this.arrItemBox[l] != null) {
               for (int i1x = 0; i1x <= l; i1x++) {
                  if (this.arrItemBox[i1x] == null) {
                     this.arrItemBox[i1x] = this.arrItemBox[l];
                     this.arrItemBox[i1x].indexUI = i1x;
                     this.arrItemBox[l] = null;
                     break;
                  }
               }
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         Res.outz("Char.boxSort()");
      }
   }

   public final void paintHp(mGraphics g, int x, int y) {
      int i;
      if ((i = (int)((int)this.cHP * 100 / this.cHPFull) / 10 - 1) < 0) {
         i = 0;
      }

      if (i > 9) {
         i = 9;
      }

      if (!this.me) {
         g.drawRegion(Mob.imgHP, 0, 6 * (9 - i), 9, 6, 0, x, y - mFont.tahoma_7.getWidth() - 6, 3);
      }

      if (this.cTypePk != 0 || myCharz().cFlag != 0 && this.cFlag != 0 && (this.cFlag == 8 || myCharz().cFlag == 8 || this.cFlag != myCharz().cFlag)) {
         this.hpBarWidth = (int)(this.cHP * 100L / this.cHPFull * this.hpBarMaxWidth) / 100;
         if ((i = (int)(this.cHP * 100L / this.cHPFull)) < 30) {
            this.imgHPtem = GameScr.imgHpTmDo;
         } else if (i < 60) {
            this.imgHPtem = GameScr.imgHpTmVang;
         } else {
            this.imgHPtem = GameScr.imgHP_tm_vang;
         }

         int j = mGraphics.getImageWidth(GameScr.imgHP_tm_xam);
         int k = mGraphics.getImageHeight(GameScr.imgHP_tm_xam);
         i = j * i / 100;
         g.drawImage(GameScr.imgHP_tm_xam, x - (j >> 1), y - 1, 20);
         if (this.hpBarWidth >= 5 || GameCanvas.gameTick % 6 < 3) {
            g.drawRegion(this.imgHPtem, 0, 0, i, k, 0, x - (j >> 1), y - 1, 20);
         }
      }
   }

   public void startHoverIfHigh() {
      boolean flag = true;

      for (int b0 = 0; b0 < 150; b0 += 24) {
         if ((TileMap.tileTypeAtPixel(this.cx, this.cy + b0) & 2) == 2 || this.cy + b0 > TileMap.tmh * TileMap.size - 24) {
            flag = false;
            break;
         }
      }

      if (flag) {
         this.delayFall = 40;
      }
   }

   public final void sendNewAttack(short idTemplateSkill) {
      short short1 = -1;
      short short2 = -1;
      if (this.mobFocus != null) {
         short1 = (short)this.mobFocus.x;
         short2 = (short)this.mobFocus.y;
      }

      if (this.charFocus != null && !this.charFocus.isPet && !this.charFocus.isMiniPet) {
         short1 = (short)this.charFocus.cx;
         short2 = (short)this.charFocus.cy;
      }

      Service.gI().new_skill_not_focus((byte)idTemplateSkill, (byte)this.cdir, short1, short2);
   }

   public final Char clone() {
      Char c0;
      (c0 = new Char()).charID = this.charID;
      c0.cx = this.cx;
      c0.cy = this.cy;
      c0.cdir = this.cdir;
      if (this.arrItemBody != null) {
         c0.arrItemBody = new Item[this.arrItemBody.length];

         for (int i = 0; i < this.arrItemBody.length; i++) {
            if (this.arrItemBody[i] == null) {
               c0.arrItemBody[i] = null;
            } else {
               Item[] aitem = c0.arrItemBody;
               Item item = this.arrItemBody[i];
               Item item1;
               (item1 = new Item()).template = item.template;
               if (item.options != null) {
                  item1.options = new MyVector("item.options");

                  for (int j = 0; j < item.options.size(); j++) {
                     ItemOption itemoption;
                     (itemoption = new ItemOption()).optionTemplate = ((ItemOption)item.options.elementAt(j)).optionTemplate;
                     itemoption.param = ((ItemOption)item.options.elementAt(j)).param;
                     item1.options.addElement(itemoption);
                  }
               }

               item1.itemId = item.itemId;
               item1.playerId = item.playerId;
               item1.indexUI = item.indexUI;
               item1.quantity = item.quantity;
               item1.isLock = item.isLock;
               item1.sys = item.sys;
               item1.upgrade = item.upgrade;
               item1.buyCoin = item.buyCoin;
               item1.buyCoinLock = item.buyCoinLock;
               item1.buyGold = item.buyGold;
               item1.buyGoldLock = item.buyGoldLock;
               item1.saleCoinLock = item.saleCoinLock;
               item1.typeUI = item.typeUI;
               item1.isExpires = item.isExpires;
               aitem[i] = item1;
            }
         }
      }

      return c0;
   }

   public final int checkLuong() {
      return this.luong + this.luongKhoa;
   }

   public void paintOverlay(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < this.vEff.size(); i++) {
            Effect effect;
            if ((effect = (Effect)this.vEff.elementAt(i)).effId >= 201) {
               effect.paint(g);
            }
         }
      }
   }

   public void updateCharFly() {
      int i = this.isMonkey == 1 && !this.me ? 2 : 1;
      this.setMountIsStart();
      if (this.statusMe == 16 || !TileMap.tileTypeAt(this.cx, this.cy - this.ch + 24, 8192) && this.cy >= 0) {
         int j;
         boolean flag;
         label179: {
            j = this.cy;
            int k = this.head;
            if (flyAnimHeadIds.length > 0) {
               for (int l = 0; l < flyAnimHeadIds.length; l++) {
                  if (flyAnimHeadIds[l] == k) {
                     flag = true;
                     break label179;
                  }
               }
            }

            flag = false;
         }

         if (flag) {
            if (GameCanvas.gameTick % 3 == 0) {
               this.cp1++;
            }

            if (this.cp1 > 4) {
               this.cp1 = 0;
            }

            this.cf = this.cp1 + 2;
         } else {
            this.cp1++;
            if (this.cp1 >= 9) {
               this.cp1 = 0;
               if (!this.me) {
                  this.cvx = this.cvy = 0;
               }

               this.unusedCycleCounter = 0;
            }

            this.cf = 8;
            if (Res.abs(this.cvx) <= 4 && this.me) {
               if (this.currentMovePoint != null) {
                  int i1x = abs(this.cx - this.currentMovePoint.xEnd);
                  int j1 = abs(this.cy - this.currentMovePoint.yEnd);
                  if (i1x > j1 * 10) {
                     this.cf = 8;
                  } else if (i1x > j1 && i1x > 48 && j1 > 32) {
                     this.cf = 8;
                  } else {
                     this.cf = 7;
                  }
               } else {
                  if (this.cvy < 0) {
                     this.cvy = 0;
                  }

                  if (this.cvy > 16) {
                     this.cvy = 16;
                  }

                  this.cf = 7;
               }
            }

            if (!this.me) {
               if (abs(this.cvx) < 2) {
                  this.cvx = (this.cdir << 1) * i;
               }

               if (this.cvy != 0) {
                  this.cf = 7;
               }

               if (abs(this.cvx) <= 2) {
                  this.cp2++;
                  if (this.cp2 > 32) {
                     this.statusMe = 4;
                     this.cvx = 0;
                     this.cvy = 0;
                  }
               }
            }
         }

         if (this.cdir == 1) {
            if (TileMap.tileTypeAt(this.cx + this.chw, this.cy - 1, 4)) {
               this.cvx = 0;
               this.cx = TileMap.tileXofPixel(this.cx + this.chw) - this.chw;
               if (this.cvy == 0) {
                  this.currentMovePoint = null;
               }
            }
         } else if (TileMap.tileTypeAt(this.cx - this.chw - 1, this.cy - 1, 8)) {
            this.cvx = 0;
            this.cx = TileMap.tileXofPixel(this.cx - this.chw - 1) + TileMap.size + this.chw;
            if (this.cvy == 0) {
               this.currentMovePoint = null;
            }
         }

         this.cx = this.cx + this.cvx * i;
         this.cy = this.cy + this.cvy * i;
         if (!this.isMount && j - this.cy == 0) {
            this.ty++;
            this.mountBobTick++;
            this.yBobMount = this.yBobMount + (!this.wy ? 1 : -1);
            if (this.mountBobTick == 10) {
               this.mountBobTick = 0;
               this.wy = !this.wy;
            }

            if (this.ty > 20) {
               this.delayFall = 10;
               if (GameCanvas.gameTick % 3 == 0) {
                  ServerEffect.addServerEffect(111, this.cx + (this.cdir == 1 ? -17 : 27), this.cy + this.yBobMount + 13, 1, this.cdir != 1 ? 2 : 0);
               }
            }
         }

         if (this.me) {
            if (this.cvx > 0) {
               this.cvx--;
            } else if (this.cvx < 0) {
               this.cvx++;
            } else if (this.cvy == 0) {
               this.statusMe = 4;
               this.startHoverIfHigh();
               Service.gI().charMove();
            }

            if ((TileMap.tileTypeAtPixel(this.cx, this.cy + 20) & 2) == 2 || (TileMap.tileTypeAtPixel(this.cx, this.cy + 40) & 2) == 2) {
               if (this.cvy == 0) {
                  this.delayFall = 0;
               }

               this.cyStartFall = 0;
               this.cvx = this.cvy = 0;
               this.cp1 = this.cp2 = 0;
               this.statusMe = 4;
               this.addDustEff(3);
            }

            if (abs(this.cx - this.cxSend) > 96 || abs(this.cy - this.cySend) > 24) {
               Service.gI().charMove();
            }
         }
      } else {
         if (this.cy - this.ch < 0) {
            this.cy = this.ch;
         }

         this.cf = 7;
         this.statusMe = 4;
         this.cvx = 0;
         this.cp2 = 0;
         this.currentMovePoint = null;
      }
   }

   public static void useSelectedSkill() {
      GameScr.gI().auto = 0;
      myCharz().setSkillPaint(GameScr.sks[myCharz().myskill.skillId], TileMap.tileTypeAt(myCharz().cx, myCharz().cy, 2) ? 0 : 1);
   }

   public void paintCharWithoutSkill(mGraphics g) {
      try {
         if (this.isMafuba) {
            this.paintCharBody(g, this.fixedPaintX, this.fixedPaintY, this.cdir, this.cf, false);
         } else if (this.isInvisiblez) {
            if (this.me) {
               if (GameCanvas.gameTick % 50 != 48 && GameCanvas.gameTick % 50 != 90) {
                  SmallImage.drawSmallImage(g, 1195, this.cx, this.cy - 18, 0, 3);
               } else {
                  SmallImage.drawSmallImage(g, 1196, this.cx, this.cy - 18, 0, 3);
               }

               return;
            }
         } else {
            this.paintCharBody(g, this.cx, this.cy + this.yBobMount, this.cdir, this.cf, true);
         }
      } catch (Exception exception) {
      }
   }

   public final void setHoldMob(Mob mob) {
      if (this.cx < mob.x) {
         this.cdir = 1;
      } else {
         this.cdir = -1;
      }

      this.mobHold = mob;
      this.holder = true;
      if (this.me) {
         this.holdStartTime = System.currentTimeMillis();
         this.holdSeconds = this.getTimeHold();
      }
   }

   public final void paintHeadWithXY(mGraphics g, int x, int y, int look) {
      Part part = GameScr.parts[this.head];
      SmallImage.drawSmallImage(g, part.pi[CharInfo[0][0][0]].id, x, y, 0, 10);
   }

   private static boolean usesImage(Part part, int frame, int imageId) {
      return part != null && frame < part.pi.length && part.pi[frame] != null && part.pi[frame].id == imageId;
   }

   public final boolean isPartImageInUse(int imageId) {
      Part part = GameScr.parts[this.head];
      Part part1 = GameScr.parts[this.leg];
      Part part2 = GameScr.parts[this.body];

      // a part with fewer frames than CharInfo (the Halloween disguise 651-656 a creature puts on the player) must not
      // throw: this runs on the game loop, which an exception stops for good
      for (int i = 0; i < CharInfo.length; i++) {
         if (usesImage(part, CharInfo[i][0][0], imageId) || usesImage(part1, CharInfo[i][1][0], imageId)
            || usesImage(part2, CharInfo[i][2][0], imageId)) {
            return true;
         }
      }

      return false;
   }

   public void updateCharRun() {
      if (this.cx >= GameScr.cmx && this.cx <= GameScr.cmx + GameCanvas.w) {
         if (this.isMonkey == 0) {
            SoundMn.gI();
         } else {
            SoundMn.gI();
         }
      }

      this.ty = 0;
      this.isFreez = false;
      if (this.isCharge) {
         this.isCharge = false;
         SoundMn.gI();
         Service.gI().skill_not_focus((byte)3);
      }

      int i = 0;
      if (!this.me && this.currentMovePoint != null) {
         i = abs(this.cx - this.currentMovePoint.xEnd);
      }

      this.cp1++;
      if (this.cp1 >= 10) {
         this.cp1 = 0;
         this.unusedCycleCounter = 0;
      }

      this.cf = (this.cp1 >> 1) + 2;
      if ((TileMap.tileTypeAtPixel(this.cx, this.cy - 1) & 64) == 64) {
         this.cx = this.cx + (this.cvx >> 1);
      } else {
         this.cx = this.cx + this.cvx;
      }

      if (this.cdir == 1) {
         if (TileMap.tileTypeAt(this.cx + this.chw, this.cy - this.chh, 4)) {
            if (this.me) {
               this.cvx = 0;
               this.cx = TileMap.tileXofPixel(this.cx + this.chw) - this.chw;
            } else {
               this.stop();
            }
         }
      } else if (TileMap.tileTypeAt(this.cx - this.chw - 1, this.cy - this.chh, 8)) {
         if (this.me) {
            this.cvx = 0;
            this.cx = TileMap.tileXofPixel(this.cx - this.chw - 1) + TileMap.size + this.chw;
         } else {
            this.stop();
         }
      }

      if (this.me) {
         if (this.cvx > 0) {
            this.cvx--;
         } else if (this.cvx < 0) {
            this.cvx++;
         } else {
            if (this.cx - this.cxSend != 0 && this.me) {
               Service.gI().charMove();
            }

            this.statusMe = 1;
            this.unusedCycleCounter = 0;
         }
      }

      if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) != 2) {
         if (this.me) {
            if (this.cx - this.cxSend != 0 || this.cy - this.cySend != 0) {
               Service.gI().charMove();
            }

            this.cf = 7;
            this.statusMe = 4;
            this.delayFall = 0;
            this.cvx = 3 * this.cdir;
            this.cp2 = 0;
         } else {
            this.stop();
         }
      }

      if (!this.me && this.currentMovePoint != null && abs(this.cx - this.currentMovePoint.xEnd) > i) {
         this.stop();
      }

      GameCanvas.gI().startDust(this.cdir, this.cx - (this.cdir << 3), this.cy);
      this.updateCharInBridge();
      this.addDustEff(2);
   }

   public final SkillInfoPaint[] skillInfoPaint() {
      if (this.skillPaint == null) {
         return null;
      } else if (this.skillPaintRandomPaint == null) {
         return null;
      } else {
         return this.sType == 0 ? this.skillPaintRandomPaint.skillStand : this.skillPaintRandomPaint.skillfly;
      }
   }

   public void paintRedEye(mGraphics g, int xx, int yy, int trans, int anchor) {
      if (!ReduceGraphics.enabled) {
         if (this.head == 934 && (this.statusMe == 1 || this.statusMe == 6)) {
            if (fraRedEye == null || fraRedEye.imgFrame == null) {
               Image image = mSystem.load("/redeye.png");
               fraRedEye = new FrameImage(image, 14, 10);
               return;
            }

            if (this.redEyeFrames[this.redEyeFrame] != -1) {
               byte b0 = 8;
               if (trans == 2) {
                  b0 = -8;
               }

               fraRedEye.drawFrame(this.redEyeFrames[this.redEyeFrame], xx + b0, yy + 15, trans, anchor, g);
            }
         }
      }
   }

   public void paintEffect(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         if (this.effPaints != null) {
            for (int i = 0; i < this.effPaints.length; i++) {
               if (this.effPaints[i] != null) {
                  if (this.effPaints[i].eMob != null) {
                     int j = this.effPaints[i].eMob.y;
                     if (this.effPaints[i].eMob instanceof BigBoss) {
                        j = this.effPaints[i].eMob.y - 60;
                     }

                     if (this.effPaints[i].eMob instanceof BigBoss2) {
                        j = this.effPaints[i].eMob.y - 50;
                     }

                     if (this.effPaints[i].eMob instanceof BachTuoc) {
                        j = this.effPaints[i].eMob.y - 40;
                     }

                     SmallImage.drawSmallImage(g, this.effPaints[i].getImgId(), this.effPaints[i].eMob.x, j, 0, 33);
                  } else if (this.effPaints[i].eChar != null) {
                     SmallImage.drawSmallImage(g, this.effPaints[i].getImgId(), this.effPaints[i].eChar.cx, this.effPaints[i].eChar.cy, 0, 33);
                  }
               }
            }
         }

         if (this.indexEffTask >= 0 && this.effTask != null) {
            SmallImage.drawSmallImage(
               g,
               this.effTask.arrEfInfo[this.indexEffTask].idImg,
               this.cx + this.effTask.arrEfInfo[this.indexEffTask].dx,
               this.cy + this.effTask.arrEfInfo[this.indexEffTask].dy,
               0,
               3
            );
         }
      }
   }

   public void updateCharFall() {
      if (!this.holder) {
         this.ty = 0;
         if (this.cy + 4 >= TileMap.pxh) {
            this.statusMe = 1;
            if (this.me) {
               SoundMn.gI();
            }

            this.cvx = this.cvy = 0;
            this.cp3 = 0;
         } else {
            if (this.cy % 24 == 0 && (TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) == 2) {
               this.delayFall = 0;
               if (this.me) {
                  if (this.cy - this.cySend > 0 || this.cx - this.cxSend != 0 || this.cy - this.cySend < 0) {
                     Service.gI().charMove();
                  }

                  this.cvx = this.cvy = 0;
                  this.cp1 = this.cp2 = 0;
                  this.statusMe = 1;
                  this.cp3 = 0;
                  return;
               }

               this.stop();
               this.cf = 0;
               GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
               GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
               this.addDustEff(1);
            }

            if (this.delayFall > 0) {
               this.delayFall--;
               if (this.delayFall % 10 > 5) {
                  this.cy++;
               } else {
                  this.cy--;
               }
            } else {
               if (this.cvy < -4) {
                  this.cf = 7;
               } else {
                  this.cf = 12;
               }

               this.cx = this.cx + this.cvx;
               label130:
               if (!this.me && this.currentMovePoint != null) {
                  int i;
                  if ((i = this.currentMovePoint.xEnd - this.cx) > 0) {
                     if (this.cvx > i) {
                        this.cvx = i;
                     }

                     if (this.cvx >= 0) {
                        break label130;
                     }
                  } else if (i < 0) {
                     if (this.cvx < i) {
                        this.cvx = i;
                     }

                     if (this.cvx <= 0) {
                        break label130;
                     }
                  }

                  this.cvx = i;
               }

               this.cvy++;
               if (this.cvy > 8) {
                  this.cvy = 8;
               }

               if (this.skillPaintRandomPaint == null) {
                  this.cy = this.cy + this.cvy;
               }

               if (this.cdir == 1) {
                  if ((TileMap.tileTypeAtPixel(this.cx + this.chw, this.cy - 1) & 4) == 4 && this.cx <= TileMap.tileXofPixel(this.cx + this.chw) + 12) {
                     this.cx = TileMap.tileXofPixel(this.cx + this.chw) - this.chw;
                     this.cvx = 0;
                  }
               } else if ((TileMap.tileTypeAtPixel(this.cx - this.chw, this.cy - 1) & 8) == 8 && this.cx >= TileMap.tileXofPixel(this.cx - this.chw) + 12) {
                  this.cx = TileMap.tileXofPixel(this.cx + 24 - this.chw) + this.chw;
                  this.cvx = 0;
               }

               if (this.cvy <= 3
                  || this.cyStartFall != 0 && this.cyStartFall > TileMap.tileYofPixel(this.cy + 3)
                  || (TileMap.tileTypeAtPixel(this.cx, this.cy + 3) & 2) != 2) {
                  this.cf = 12;
                  if (!this.me) {
                     if ((TileMap.tileTypeAtPixel(this.cx, this.cy + 1) & 2) == 2) {
                        this.cf = 0;
                     }

                     if (this.currentMovePoint != null && this.cy > this.currentMovePoint.yEnd) {
                        this.stop();
                        this.cy = TileMap.tileXofPixel(this.cy + 3);
                        this.currentMovePoint = null;
                     }
                  }
               } else if (this.me) {
                  this.cyStartFall = 0;
                  this.cvx = this.cvy = 0;
                  this.cp1 = this.cp2 = 0;
                  this.cy = TileMap.tileXofPixel(this.cy + 3);
                  this.statusMe = 1;
                  if (this.me) {
                     SoundMn.gI();
                  }

                  this.cp3 = 0;
                  GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
                  GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                  this.addDustEff(1);
                  if (this.cy - this.cySend > 0) {
                     if (this.me) {
                        Service.gI().charMove();
                        return;
                     }
                  } else if ((this.cx - this.cxSend != 0 || this.cy - this.cySend < 0) && this.me) {
                     Service.gI().charMove();
                     return;
                  }
               } else {
                  this.stop();
                  this.cy = TileMap.tileXofPixel(this.cy + 3);
                  this.cf = 0;
                  GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
                  GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                  this.addDustEff(1);
                  this.currentMovePoint = null;
               }
            }
         }
      }
   }

   public final boolean isSelectingSkillUseAlone() {
      return this.myskill != null && this.myskill.template.isUseAlone();
   }

   public final void setDefaultWeapon() {
      if (this.cgender == 0) {
         this.wp = 0;
      }
   }

   public final int avatarz() {
      int i = this.head;

      for (int j = 0; j < idHead.length; j++) {
         if (i == idHead[j]) {
            return idAvatar[j];
         }
      }

      return -1;
   }

   public final void paintShadow(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         if (!this.isMabuHold && this.head != 377 && this.leg != 471 && !this.isTeleport && !this.isFlyUp) {
            byte b0 = TileMap.size;
            if ((TileMap.mapID < 114 || TileMap.mapID > 120)
               && TileMap.mapID != 127
               && TileMap.mapID != 128
               && !TileMap.tileTypeAt(this.xSd + b0 / 2, this.ySd + 1, 4)) {
               if (TileMap.tileTypeAt((this.xSd - b0 / 2) / b0, (this.ySd + 1) / b0) == 0) {
                  g.setClip(this.xSd / b0 * b0, (this.ySd - 30) / b0 * b0, 100, 100);
               } else if (TileMap.tileTypeAt((this.xSd + b0 / 2) / b0, (this.ySd + 1) / b0) == 0) {
                  g.setClip(this.xSd / b0 * b0, (this.ySd - 30) / b0 * b0, b0, 100);
               } else if (TileMap.tileTypeAt(this.xSd - b0 / 2, this.ySd + 1, 8)) {
                  g.setClip(this.xSd / 24 * b0, (this.ySd - 30) / b0 * b0, b0, 100);
               }
            }

            g.drawImage(TileMap.bong, this.xSd, this.ySd, 3);
            g.setClip(GameScr.cmx, GameScr.cmy - GameCanvas.transY, GameScr.gW, GameScr.gH + 2 * GameCanvas.transY);
         }
      }
   }

   public void isHead_2Fr(mGraphics g, int frameIndex, int y) {
      try {
         if (this.idHat != -1) {
            if (isSideHatFrame(frameIndex)) {
               if (this.fraHatBackSide != null) {
                  this.fraHatBackSide
                     .drawFrame(
                        GameCanvas.gameTick / 4 % this.fraHatBackSide.nFrame,
                        this.cx + hatOffsets[frameIndex][0] * (this.cdir == 1 ? 1 : -1),
                        y + hatOffsets[frameIndex][1],
                        this.cdir == 1 ? 0 : 2,
                        33,
                        g
                     );
               } else {
                  this.fraHatBackSide = mSystem.getFrameImage(this.strHatBack + this.strHatSide + this.idHat);
               }
            } else if (this.fraHatBack != null) {
               this.fraHatBack
                  .drawFrame(
                     GameCanvas.gameTick / 4 % this.fraHatBack.nFrame,
                     this.cx + hatOffsets[frameIndex][0] * (this.cdir == 1 ? 1 : -1),
                     y + hatOffsets[frameIndex][1],
                     this.cdir == 1 ? 0 : 2,
                     33,
                     g
                  );
            } else {
               this.fraHatBack = mSystem.getFrameImage(this.strHatBack + this.idHat);
            }
         }
      } catch (Exception exception) {
      }
   }

   public static boolean isWearingFullSetOption(int optionId) {
      int i = 0;

      for (int j = 0; j < 5; j++) {
         Item item = myCharz().arrItemBody[j];
         if (item == null || item.itemOption == null) {
            return false;
         }

         for (int k = 0; k < item.itemOption.length; k++) {
            if (item.itemOption[k].optionTemplate.id == optionId) {
               if (++i == 5) {
                  return true;
               }
            }
         }
      }

      return i == 5;
   }

   public void paintEffFront(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < this.vEff.size(); i++) {
            Effect effect;
            if ((effect = (Effect)this.vEff.elementAt(i)).layer == 1) {
               boolean flag = true;
               if (effect.isStand == 0) {
                  if (this.statusMe != 1 && this.statusMe != 6) {
                     flag = false;
                  } else {
                     flag = true;
                  }
               }

               if (flag) {
                  effect.paint(g);
               }
            }
         }
      }
   }

   public final void applyCharLevelPercent() {
      try {
         long i = 1L;
         long j = 0L;
         int k = 0;

         for (int l = GameScr.exps.length - 1; l >= 0; l--) {
            if (this.cPower >= GameScr.exps[l]) {
               if (l == GameScr.exps.length - 1) {
                  i = 1L;
               } else {
                  i = GameScr.exps[l + 1] - GameScr.exps[l];
               }

               j = this.cPower - GameScr.exps[l];
               k = l;
               break;
            }
         }

         this.clevel = k;
         this.cLevelPercent = (int)(j * 10000L / i);
      } catch (Exception exception) {
      }
   }

   public void update() {
      if (this.isMafuba) {
         this.cf = 23;
         this.heldByEffectTick++;
         if (this.heldByEffectTick > 150) {
            this.isMafuba = false;
         }
      } else {
         this.heldByEffectTick = 0;
         if (!this.isHide && !this.isMabuHold) {
            if (this.petFollow != null) {
               if (GameCanvas.gameTick % 3 == 0) {
                  if (myCharz().cdir == 1) {
                     this.petFollow.cmtoX = this.cx - 20;
                  }

                  if (myCharz().cdir == -1) {
                     this.petFollow.cmtoX = this.cx + 20;
                  }

                  this.petFollow.cmtoY = this.cy - 40;
                  if (this.petFollow.cmx > this.cx) {
                     this.petFollow.dir = -1;
                  } else {
                     this.petFollow.dir = 1;
                  }

                  if (this.petFollow.cmtoX < 100) {
                     this.petFollow.cmtoX = 100;
                  }

                  if (this.petFollow.cmtoX > TileMap.pxw - 100) {
                     this.petFollow.cmtoX = TileMap.pxw - 100;
                  }
               }

               PetFollow petfollow = this.petFollow;
               PetFollow petfollow1 = this.petFollow;
               if (this.petFollow.cmy != petfollow1.cmtoY) {
                  petfollow1.cmdy = petfollow1.cmtoY - petfollow1.cmy << 2;
                  petfollow1.cmvy = petfollow1.cmvy + petfollow1.cmdy;
                  petfollow1.cmy = petfollow1.cmy + (petfollow1.cmvy >> 4);
                  petfollow1.cmvy &= 15;
               }

               if (petfollow1.cmx != petfollow1.cmtoX) {
                  petfollow1.cmdx = petfollow1.cmtoX - petfollow1.cmx << 2;
                  petfollow1.cmvx = petfollow1.cmvx + petfollow1.cmdx;
                  petfollow1.cmx = petfollow1.cmx + (petfollow1.cmvx >> 4);
                  petfollow1.cmvx &= 15;
               }

               if (GameCanvas.gameTick % 3 == 0) {
                  petfollow.f = petfollow.frame[petfollow.count];
                  petfollow.count++;
               }

               if (petfollow.count >= petfollow.frame.length) {
                  petfollow.count = 0;
               }
            }

            if (!this.me && this.cHP <= 0L && this.clanID != -100 && this.statusMe != 14 && this.statusMe != 5) {
               this.startDie((short)this.cx, (short)this.cy);
            }

            if (this.isDelayHPShow) {
               this.delayHPShowTick++;
               if (this.delayHPShowTick == 20) {
                  this.delayHPShowTick = 0;
                  this.isDelayHPShow = false;
               }
            } else if (this.cHPShow > this.cHP) {
               long i;
               if ((i = this.cHPShow - this.cHP >> 1) < 1L) {
                  i = 1L;
               }

               this.cHPShow -= i;
            } else {
               this.cHPShow = this.cHP;
            }

            if (this.secondPower != 0) {
               this.lastPowerCheckTime = System.currentTimeMillis();
               if (this.lastPowerCheckTime - this.lastSecondPowerTick >= 1000L) {
                  this.lastSecondPowerTick = System.currentTimeMillis();
                  this.secondPower--;
               }
            }

            if (this.isSkillSpecial) {
               if (GameCanvas.timeNow > this.timeEndSkillSpecial || this.statusMe == 14 || this.statusMe == 5) {
                  this.timeEndSkillSpecial = 0L;
                  this.isSkillSpecial = false;
               }

               if (this.stt == 0) {
                  if (this.isFly && this.count_NEW < 20) {
                     this.cvy = -3;
                     this.cy = this.cy + this.cvy;
                  }

                  if (this.fr_start.length == 1) {
                     this.cf = this.fr_start[0];
                  } else if (this.count_NEW > this.fr_start.length - 1) {
                     this.cf = this.fr_start[this.fr_start.length - 1];
                  } else {
                     this.cf = this.fr_start[this.count_NEW];
                  }
               } else if (this.stt == 1) {
                  this.cf = this.fr_atk[this.count_NEW % this.fr_atk.length];
                  if (mSystem.currentTimeMillis() - this.timeSkillSpecialFire > 0L) {
                     this.SetSkillPaint_STT(2, (short)0, (Point)null, (short)0, (short)0, (byte)0, (Point[])null, (byte)0);
                  }

                  if (this.count_NEW % 5 == 0) {
                     GameScr.shock_scr = 5;
                  }

                  if (this.typeFrame == 1 && this.count_NEW < 10 && !TileMap.tileTypeAt(this.cx - (this.chw + 1) * this.cdir, this.cy, this.cdir == 1 ? 8 : 4)) {
                     this.cx = this.cx - this.cdir;
                  }
               } else if (this.stt == 2) {
                  if (this.fr_end.length == 1) {
                     this.cf = this.fr_end[0];
                  } else if (this.count_NEW > this.fr_end.length - 1) {
                     this.cf = this.fr_end[this.fr_end.length - 1];
                  } else {
                     this.cf = this.fr_end[this.count_NEW];
                  }

                  if (this.isFly) {
                     this.cvx = this.cvy = 0;
                     this.statusMe = 4;
                  }

                  this.isSkillSpecial = false;
               }

               this.count_NEW++;
               if (this.isShadown) {
                  this.createShadow();
               }
            } else {
               if (this.holdSeconds > 0 && System.currentTimeMillis() - this.holdStartTime > 1000L) {
                  this.holdStartTime = System.currentTimeMillis();
                  this.holdSeconds--;
               }

               if (this.extraEffSeconds > 0 && System.currentTimeMillis() - this.extraEffStartTime > 1000L) {
                  this.extraEffStartTime = System.currentTimeMillis();
                  this.extraEffSeconds--;
               }

               if (this.sleepEff) {
                  if (!this.isSleepStarted) {
                     this.isSleepStarted = true;
                     this.sleepSeconds = 11;
                     this.sleepLastTick = System.currentTimeMillis();
                  }

                  if (this.sleepSeconds > 0 && System.currentTimeMillis() - this.sleepLastTick > 1000L) {
                     this.sleepSeconds--;
                     this.sleepLastTick = System.currentTimeMillis();
                  }

                  if (GameCanvas.gameTick % 10 == 0) {
                     EffecMn.addEff(new Effect(41, this.cx, this.cy, 3, 1, 1));
                  }
               } else {
                  this.isSleepStarted = false;
               }

               if (this.cDamGoc == 1) {
                  if (!this.isMonkeyTimerStarted) {
                     this.isMonkeyTimerStarted = true;
                     this.monkeySeconds = this.getMonkeyTime();
                     this.monkeyLastTick = System.currentTimeMillis();
                  }

                  if (this.monkeySeconds > 0 && System.currentTimeMillis() - this.monkeyLastTick >= 1000L) {
                     this.monkeyLastTick = System.currentTimeMillis();
                     this.monkeySeconds--;
                  }
               } else {
                  this.isMonkeyTimerStarted = false;
               }

               if (this.huytSao) {
                  this.huytSao = false;
                  this.huytSaoSeconds = 30;
                  this.huytSaoLastTick = System.currentTimeMillis();
                  EffecMn.addEff(new Effect(39, this.cx, this.cy, 3, 3, 1));
               }

               if (this.huytSaoSeconds > 0 && System.currentTimeMillis() - this.huytSaoLastTick >= 1000L) {
                  this.huytSaoLastTick = System.currentTimeMillis();
                  this.huytSaoSeconds--;
               }

               if (this.blindEff) {
                  if (!this.isBlindStarted) {
                     this.isBlindStarted = true;
                     this.stunSeconds = 4;
                     this.blindLastTick = System.currentTimeMillis();
                  }

                  if (this.stunSeconds > 0 && System.currentTimeMillis() - this.blindLastTick > 1000L) {
                     this.stunSeconds--;
                     this.blindLastTick = System.currentTimeMillis();
                  }

                  if (GameCanvas.gameTick % 5 == 0) {
                     ServerEffect.addServerEffect(113, this, 1);
                  }
               } else {
                  this.isBlindStarted = false;
               }

               if (this.protectEff) {
                  if (!this.isProtectStarted) {
                     this.isProtectStarted = true;
                     this.protectSeconds = this.getTimeProtect();
                     this.protectLastTick = System.currentTimeMillis();
                  }

                  if (this.protectSeconds > 0 && System.currentTimeMillis() - this.protectLastTick > 1000L) {
                     this.protectLastTick = System.currentTimeMillis();
                     this.protectSeconds--;
                  }

                  if (GameCanvas.gameTick % 5 == 0) {
                     this.effProtect = new Effect(33, this.cx, this.cy + 37, 3, 3, 1);
                  }

                  if (this.effProtect != null) {
                     this.effProtect.update();
                     this.effProtect.x = this.cx;
                     this.effProtect.y = this.cy + 37;
                  }
               } else {
                  this.isProtectStarted = false;
               }

               if (this.sleepEff && GameCanvas.gameTick % 10 == 0) {
                  EffecMn.addEff(new Effect(41, this.cx, this.cy, 3, 1, 1));
               }

               if (this.huytSao) {
                  this.huytSao = false;
                  EffecMn.addEff(new Effect(39, this.cx, this.cy, 3, 3, 1));
               }

               if (this.blindEff && GameCanvas.gameTick % 5 == 0) {
                  ServerEffect.addServerEffect(113, this, 1);
               }

               if (this.protectEff) {
                  int j = this.headY + 73;
                  if (GameCanvas.gameTick % 5 == 0) {
                     this.effProtect = new Effect(33, this.cx, j, 3, 3, 1);
                  }

                  if (this.effProtect != null) {
                     this.effProtect.update();
                     this.effProtect.x = this.cx;
                     this.effProtect.y = j;
                  }
               }

               if (this.isCheckBanner) {
                  String s;
                  if (this.effCustom == null && (s = (String)GameCanvas.hashCharBanner.get(String.valueOf(this.charID))) != null) {
                     String[] astring;
                     short short1 = Short.parseShort((astring = Res.split(s.trim(), ",", 0))[0]);
                     short short2 = Short.parseShort(astring[1]);
                     this.effCustom = new Effect(short1, this.cx, this.headY + 73, 1, -1, -1);
                     this.effCustom.timeStop = short2 * 1000 + mSystem.currentTimeMillis();
                  }

                  if (this.effCustom != null) {
                     this.effCustom.update();
                     this.effCustom.x = this.cx;
                     this.effCustom.y = this.headY;
                     if (this.effCustom.timeStop <= mSystem.currentTimeMillis()) {
                        this.effCustom = null;
                        GameCanvas.hashCharBanner.remove(String.valueOf(this.charID));
                     }
                  }
               }

               if (this.charFocus != null && this.charFocus.cy < 0) {
                  this.charFocus = null;
               }

               if (this.isFusion) {
                  this.tFusion++;
               }

               if (this.isNhapThe && GameCanvas.gameTick % 25 == 0) {
                  ServerEffect.addServerEffect(114, this, 1);
               }

               if (this.isSetPos) {
                  this.setPosTick++;
                  if (this.setPosTick == 1) {
                     this.setPosTick = 0;
                     this.isSetPos = false;
                     this.cx = this.xPos;
                     this.cy = this.yPos;
                     this.cp1 = this.cp2 = this.cp3 = 0;
                     Res.outz("set pox x= " + this.xPos + " y= " + this.yPos);
                     if (this.setPosType == 1) {
                        if (this.me) {
                           this.cxSend = this.cx;
                           this.cySend = this.cy;
                        }

                        this.currentMovePoint = null;
                        this.telePortSkill = false;
                        ServerEffect.addServerEffect(173, this.cx, this.cy, 1);
                     } else {
                        ServerEffect.addServerEffect(60, this.cx, this.cy, 1);
                     }

                     if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) == 2) {
                        this.statusMe = 1;
                        return;
                     }

                     this.statusMe = 4;
                  }
               } else {
                  this.updateSkillPaint();
                  if (!this.stone) {
                     if (this.isFreez) {
                        if (GameCanvas.gameTick % 5 == 0) {
                           ServerEffect.addServerEffect(113, this.cx, this.cy, 1);
                        }

                        this.cf = 23;
                        long k;
                        if ((k = System.currentTimeMillis()) - this.freezLastTick >= 1000L) {
                           this.freezSeconds--;
                           this.freezLastTick = k;
                           if (this.freezSeconds < 0) {
                              this.isFreez = false;
                              this.seconds = 0;
                              if (this.me) {
                                 myCharz().isLockMove = false;
                                 GameScr.gI().tFreeze = 0;
                                 GameScr.gI().isFreez = false;
                              }
                           }
                        }

                        if (TileMap.tileTypeAt(this.cx / TileMap.size, this.cy / TileMap.size) == 0) {
                           this.ty++;
                           this.mountBobTick++;
                           this.yBobMount = this.yBobMount + (!this.wy ? 1 : -1);
                           if (this.mountBobTick == 10) {
                              this.mountBobTick = 0;
                              this.wy = !this.wy;
                           }
                        }
                     } else if (this.isWaitMonkey) {
                        this.isLockMove = true;
                        this.cf = 17;
                        if (GameCanvas.gameTick % 5 == 0) {
                           ServerEffect.addServerEffect(154, this.cx, this.cy - 10, 2);
                        }

                        if (GameCanvas.gameTick % 5 == 0) {
                           ServerEffect.addServerEffect(1, this.cx, this.cy + 10, 1);
                        }

                        this.chargeCount++;
                        if (this.chargeCount == 500) {
                           this.isWaitMonkey = false;
                           this.isLockMove = false;
                        }
                     } else if (this.isStandAndCharge) {
                        this.chargeCount++;
                        boolean flag = !TileMap.tileTypeAt(myCharz().cx, myCharz().cy, 2);
                        this.updateEffect();
                        this.stepSkillPaint();
                        this.teleportInfo = null;
                        this.currentMovePoint = null;
                        this.cf = 17;
                        if (flag && this.cgender != 2) {
                           this.cf = 12;
                        }

                        if (this.cgender == 2) {
                           if (TileMap.mapID == 170) {
                              if (GameCanvas.gameTick % 2 == 0) {
                                 if (this.cdir == 1) {
                                    ServerEffect.addServerEffect(70, this.cx - 18, this.cy - this.ch / 2 + 8, 1);
                                    ServerEffect.addServerEffect(70, this.cx + 23, this.cy - this.ch / 2 + 15, 1);
                                 } else {
                                    ServerEffect.addServerEffect(70, this.cx + 18, this.cy - this.ch / 2 + 8, 1);
                                    ServerEffect.addServerEffect(70, this.cx - 23, this.cy - this.ch / 2 + 15, 1);
                                 }
                              }
                           } else {
                              if (GameCanvas.gameTick % 3 == 0) {
                                 ServerEffect.addServerEffect(154, this.cx, this.cy - this.ch / 2 + 10, 1);
                              }

                              if (GameCanvas.gameTick % 5 == 0) {
                                 ServerEffect.addServerEffect(114, this.cx + Res.random(-20, 20), this.cy + Res.random(-20, 20), 1);
                              }
                           }
                        }

                        if (this.cgender == 1 && GameCanvas.gameTick % 2 == 0) {
                           if (this.cdir == 1) {
                              ServerEffect.addServerEffect(70, this.cx - 18, this.cy - this.ch / 2 + 8, 1);
                              ServerEffect.addServerEffect(70, this.cx + 23, this.cy - this.ch / 2 + 15, 1);
                           } else {
                              ServerEffect.addServerEffect(70, this.cx + 18, this.cy - this.ch / 2 + 8, 1);
                              ServerEffect.addServerEffect(70, this.cx - 23, this.cy - this.ch / 2 + 15, 1);
                           }
                        }

                        if (this.cgender == 0 && GameCanvas.gameTick % 2 == 0) {
                           if (this.cdir == 1) {
                              ServerEffect.addServerEffect(70, this.cx - 18, this.cy - this.ch / 2 + 8, 1);
                              ServerEffect.addServerEffect(70, this.cx + 23, this.cy - this.ch / 2 + 15, 1);
                           } else {
                              ServerEffect.addServerEffect(70, this.cx + 18, this.cy - this.ch / 2 + 8, 1);
                              ServerEffect.addServerEffect(70, this.cx - 23, this.cy - this.ch / 2 + 15, 1);
                           }
                        }

                        this.chargeNowTime = System.currentTimeMillis();
                        Res.outz("  7.5 gong namekLazer " + this.cName + "_" + this.cgender);
                        if (this.chargeNowTime - this.chargeStartTime > this.seconds || this.chargeNowTime - this.chargeStartTime > 10000L) {
                           Res.outz("<*> 8  namekLazer gong xong " + this.cName);
                           this.stopUseChargeSkill();
                           this.isStandAndCharge = false;
                           int l1;
                           if (this.me) {
                              if (this.cgender == 2) {
                                 Res.outz("<*> 9 [me] xay da xong  " + myCharz().myskill.skillId);
                                 myCharz().setSkillPaint(GameScr.sks[myCharz().myskill.skillId], !flag ? 0 : 1);
                              }

                              if (this.cgender == 1) {
                                 Res.outz("<*> 9 [me] namec xong " + myCharz().myskill.skillId);
                                 this.isCreateDark = true;
                                 myCharz().setSkillPaint(GameScr.sks[myCharz().myskill.skillId], !flag ? 0 : 1);
                              }

                              if (this.cgender == 0) {
                                 Res.outz("<*> 9 [me] namec xong " + myCharz().myskill.skillId);
                                 myCharz().setSkillPaint(GameScr.sks[myCharz().myskill.skillId], !flag ? 0 : 1);
                              }

                              if (myCharz().myskill.skillId >= 77 && myCharz().myskill.skillId <= 83) {
                                 Service.gI().skill_not_focus((byte)4);
                              }

                              l1 = myCharz().myskill.skillId;
                           } else {
                              if (this.cgender == 2) {
                                 this.setSkillPaint(GameScr.sks[this.skillTemplateId], !flag ? 0 : 1);
                                 Res.outz("<*> 10 xay da xong 111   " + this.skillTemplateId);
                              }

                              if (this.cgender == 1) {
                                 this.setSkillPaint(GameScr.sks[this.skillTemplateId], !flag ? 0 : 1);
                                 Res.outz("<*> 10 C_NAMEC xong 222   " + this.skillTemplateId);
                              }

                              if (this.cgender == 0) {
                                 this.setSkillPaint(GameScr.sks[this.skillTemplateId], !flag ? 0 : 1);
                                 Res.outz("<*> 10  C_TRAIDAT xong 333   " + this.skillTemplateId);
                              }

                              l1 = this.skillTemplateId;
                           }

                           if (this.cgender == 2 && this.statusMe != 14 && this.statusMe != 5 && (l1 < 77 || l1 > 83)) {
                              GameScr.gI().activeSuperPower(this.cx, this.cy);
                           }

                           Res.outz("<*> 11 Hoàn thành skill not focus -  STAND");
                        }

                        this.chargeCount++;
                        if (this.chargeCount == 500) {
                           this.stopUseChargeSkill();
                        }
                     } else if (this.isFlyAndCharge) {
                        this.updateEffect();
                        this.stepSkillPaint();
                        this.teleportInfo = null;
                        this.currentMovePoint = null;
                        this.posDisY++;
                        if (TileMap.tileTypeAt(this.cx, this.cy - this.ch, 8192)) {
                           this.stopUseChargeSkill();
                        } else {
                           if (this.posDisY == 20) {
                              this.chargeStartTime = System.currentTimeMillis();
                           }

                           Res.outz("<*> 11 gồng qua cau kinh khi  " + this.cName);
                           if (this.posDisY <= 20) {
                              if (this.statusMe != 14) {
                                 this.statusMe = 3;
                              }

                              this.cvy = -3;
                              this.cy = this.cy + this.cvy;
                              this.cf = 7;
                           } else {
                              this.chargeNowTime = System.currentTimeMillis();
                              if (this.chargeNowTime - this.chargeStartTime <= this.seconds && this.chargeNowTime - this.chargeStartTime <= 10000L) {
                                 this.cf = 32;
                                 if (this.cgender == 0 && GameCanvas.gameTick % 3 == 0) {
                                    ServerEffect.addServerEffect(153, this.cx, this.cy - this.ch, 2);
                                 }

                                 if (TileMap.mapID == 170 && (this.cgender == 2 || this.cgender == 1) && GameCanvas.gameTick % 3 == 0) {
                                    ServerEffect.addServerEffect(153, this.cx, this.cy - this.ch, 2);
                                 }

                                 this.chargeCount++;
                                 if (this.chargeCount == 500) {
                                    this.stopUseChargeSkill();
                                 }
                              } else {
                                 Res.outz("<*> 12 kết thúc skill  qua cau kinh khi \tFLY " + this.cName);
                                 this.isFlyAndCharge = false;
                                 if (this.me) {
                                    this.isCreateDark = true;
                                    boolean flag1 = TileMap.tileTypeAt(myCharz().cx, myCharz().cy, 2);
                                    this.isUseSkillAfterCharge = true;
                                    this.setSkillPaint(GameScr.sks[myCharz().myskill.skillId], flag1 ? 0 : 1);
                                 } else if (TileMap.mapID == 170) {
                                    this.isCreateDark = true;
                                    this.isUseSkillAfterCharge = true;
                                    boolean flag2 = TileMap.tileTypeAt(this.cx, this.cy, 2);
                                    this.setSkillPaint(GameScr.sks[this.skillTemplateId], flag2 ? 0 : 1);
                                 }
                              }
                           }
                        }
                     } else {
                        if (this.me && GameCanvas.isTouch) {
                           if (this.charFocus != null
                              && this.charFocus.charID >= 0
                              && this.charFocus.cx > 100
                              && this.charFocus.cx < TileMap.pxw - 100
                              && this.isInEnterOnlinePoint() == null
                              && this.isInEnterOfflinePoint() == null
                              && !this.isAttacPlayerStatus()
                              && TileMap.mapID != 51
                              && TileMap.mapID != 52
                              && GameCanvas.panel.vPlayerMenu.size() > 0
                              && GameScr.gI().popUpYesNo == null) {
                              int l = Math.abs(this.cx - this.charFocus.cx);
                              int i2x = Math.abs(this.cy - this.charFocus.cy);
                              if (l < 60 && i2x < 40) {
                                 if (this.cmdMenu == null) {
                                    this.cmdMenu = new Command(mResources.menu, 11111);
                                    this.cmdMenu.playClickSound = false;
                                 }

                                 this.cmdMenu.x = this.charFocus.cx - GameScr.cmx;
                                 this.cmdMenu.y = this.charFocus.cy - this.charFocus.ch - 30 - GameScr.cmy;
                              } else {
                                 this.cmdMenu = null;
                              }
                           } else {
                              this.cmdMenu = null;
                           }
                        }

                        if (this.isShadown) {
                           this.createShadow();
                        }

                        if (!this.isTeleport) {
                           if (this.chatInfo != null) {
                              this.chatInfo.update();
                           }

                           if (this.afterImageTime > 0) {
                              this.afterImageTime--;
                           }

                           if (this.countdownTick > 0 && GameCanvas.gameTick % 2 == 0) {
                              this.countdownTick--;
                              if (this.countdownTick == 30 || this.countdownTick == 60) {
                                 this.countdownTick = 0;
                              }
                           }

                           this.stepSkillPaint();
                           if (this.mobMe != null) {
                              if (this.tMobMeBorn != 0) {
                                 this.tMobMeBorn--;
                              }

                              if (this.tMobMeBorn == 0) {
                                 this.mobMe.xFirst = this.cdir == 1 ? this.cx - 30 : this.cx + 30;
                                 this.mobMe.yFirst = this.cy - 60;
                                 int i1x = this.mobMe.xFirst - this.mobMe.x;
                                 int j2 = this.mobMe.yFirst - this.mobMe.y;
                                 Mob mob = this.mobMe;
                                 mob.x += i1x / 4;
                                 mob = this.mobMe;
                                 mob.y += j2 / 4;
                                 this.mobMe.dir = this.cdir;
                              }
                           }

                           if (this.arr != null) {
                              this.arr.update();
                           }

                           if (this.dart != null) {
                              this.dart.update();
                           }

                           this.updateEffect();
                           if (this.holdEffID != 0) {
                              if (GameCanvas.gameTick % 5 == 0) {
                                 EffecMn.addEff(new Effect(32, this.cx, this.cy + 24, 3, 5, 1));
                              }
                           } else if (!this.blindEff && !this.sleepEff) {
                              if (this.holder) {
                                 if (this.charHold != null && (this.charHold.statusMe == 14 || this.charHold.statusMe == 5)) {
                                    this.removeHoleEff();
                                 }

                                 if (this.mobHold != null && this.mobHold.status == 1) {
                                    this.removeHoleEff();
                                 }

                                 if (this.me && this.statusMe == 2 && this.currentMovePoint != null) {
                                    this.holder = false;
                                    this.charHold = null;
                                    this.mobHold = null;
                                 }

                                 if (TileMap.tileTypeAt(this.cx, this.cy, 2)) {
                                    this.cf = 16;
                                 } else {
                                    this.cf = 31;
                                 }
                              } else {
                                 if (this.cHP > 0L) {
                                    for (int j1 = 0; j1 < this.vEffChar.size(); j1++) {
                                       EffectChar effectchar = (EffectChar)this.vEffChar.elementAt(j1);
                                       if (GameCanvas.isEff1) {
                                          this.cHP = this.cHP + effectchar.param;
                                          this.cMP = this.cMP + effectchar.param;
                                       }
                                    }

                                    if (this.eff5BuffHp > 0 && GameCanvas.isEff2) {
                                       this.cHP = this.cHP + this.eff5BuffHp;
                                    }

                                    if (this.eff5BuffMp > 0 && GameCanvas.isEff2) {
                                       this.cMP = this.cMP + this.eff5BuffMp;
                                    }

                                    if (this.cHP > this.cHPFull) {
                                       this.cHP = this.cHPFull;
                                    }

                                    if (this.cMP > this.cMPFull) {
                                       this.cMP = this.cMPFull;
                                    }
                                 }

                                 if (this.cmtoChar) {
                                    GameScr.cmtoX = this.cx - GameScr.gW2;
                                    GameScr.cmtoY = this.cy - GameScr.gH23 - 1;
                                    if (!GameCanvas.isTouchControl) {
                                       GameScr.cmtoX = GameScr.cmtoX + GameScr.gW6 * this.cdir;
                                    }
                                 }

                                 this.tickMod100 = (this.tickMod100 + 1) % 100;
                                 if (this.me) {
                                    if (this.charFocus != null && !GameScr.vCharInMap.contains(this.charFocus)) {
                                       this.charFocus = null;
                                    }

                                    if (this.cx < 10) {
                                       this.cvx = 0;
                                       this.cx = 10;
                                    } else if (this.cx > TileMap.pxw - 10) {
                                       this.cx = TileMap.pxw - 10;
                                       this.cvx = 0;
                                    }

                                    if (!ischangingMap && this.isInWaypoint() && !nro.hook.core.Travel.mapLocked()) {
                                       Service.gI().charMove();
                                       if (TileMap.isTrainingMap()) {
                                          Service.gI().getMapOffline();
                                          ischangingMap = true;
                                       } else {
                                          Service.gI().requestChangeMap();
                                       }

                                       isLockKey = true;
                                       ischangingMap = true;
                                       GameCanvas.clearKeyHold();
                                       GameCanvas.clearKeyPressed();
                                       InfoDlg.showWait();
                                       return;
                                    }

                                    if (this.statusMe != 4
                                       && Res.abs(this.cx - this.cxSend) + Res.abs(this.cy - this.cySend) >= 70
                                       && this.cy - this.cySend <= 0
                                       && this.me) {
                                       Service.gI().charMove();
                                    }

                                    if (this.isLockMove) {
                                       this.currentMovePoint = null;
                                    }

                                    if (this.currentMovePoint != null) {
                                       if (abs(this.cx - this.currentMovePoint.xEnd) <= 16 && abs(this.cy - this.currentMovePoint.yEnd) <= 16) {
                                          this.cx = (this.currentMovePoint.xEnd + this.cx) / 2;
                                          this.cy = this.currentMovePoint.yEnd;
                                          this.currentMovePoint = null;
                                          GameScr.instance.isClickMoveEffect = false;
                                          this.performEndMovePointCommand();
                                          this.cvx = this.cvy = 0;
                                          if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) == 2) {
                                             this.statusMe = 1;
                                          } else {
                                             this.startFly();
                                             this.startHoverIfHigh();
                                          }

                                          Service.gI().charMove();
                                       } else {
                                          this.cdir = this.currentMovePoint.xEnd > this.cx ? 1 : -1;
                                          if (TileMap.tileTypeAt(this.cx, this.cy, 2)) {
                                             this.statusMe = 2;
                                             if (this.currentMovePoint != null) {
                                                this.cvx = this.cspeed * this.cdir;
                                                this.cvy = 0;
                                             }

                                             if (abs(this.cx - this.currentMovePoint.xEnd) <= 10) {
                                                if (this.currentMovePoint.yEnd <= this.cy) {
                                                   SoundMn.gI();
                                                   this.cx = this.currentMovePoint.xEnd;
                                                   this.statusMe = 10;
                                                   this.cvy = -5;
                                                   this.cvx = 0;
                                                } else if (this.currentMovePoint.yEnd > this.cy) {
                                                   boolean flag4 = false;
                                                   byte b0;
                                                   if (this.cdir == 1) {
                                                      b0 = 1;
                                                   } else {
                                                      b0 = -1;
                                                   }

                                                   for (int k2 = 0; k2 < 2; k2++) {
                                                      if (TileMap.tileTypeAt(this.currentMovePoint.xEnd + this.chw * b0, this.cy + this.chh * k2, 2)) {
                                                         flag4 = true;
                                                         break;
                                                      }
                                                   }

                                                   if (flag4) {
                                                      this.currentMovePoint = null;
                                                      GameScr.instance.isClickMoveEffect = false;
                                                      this.statusMe = 1;
                                                      this.cvx = this.cvy = 0;
                                                      this.performEndMovePointCommand();
                                                   } else {
                                                      SoundMn.gI();
                                                      this.cx = this.currentMovePoint.xEnd;
                                                      this.statusMe = 10;
                                                      this.cvy = -5;
                                                      this.cvx = 0;
                                                      Res.outz("Jum lun");
                                                   }
                                                }
                                             }

                                             if (this.cdir == 1) {
                                                if (TileMap.tileTypeAt(this.cx + this.chw, this.cy - this.chh, 4)) {
                                                   this.cvx = this.cspeed * this.cdir;
                                                   this.statusMe = 10;
                                                   this.cvy = -5;
                                                }
                                             } else if (TileMap.tileTypeAt(this.cx - this.chw - 1, this.cy - this.chh, 8)) {
                                                this.cvx = this.cspeed * this.cdir;
                                                this.statusMe = 10;
                                                this.cvy = -5;
                                             }
                                          } else {
                                             if (this.currentMovePoint.yEnd < this.cy + 10) {
                                                this.statusMe = 10;
                                                this.cvy = -5;
                                                if (abs(this.cy - this.currentMovePoint.yEnd) <= 10) {
                                                   this.cy = this.currentMovePoint.yEnd;
                                                   this.cvy = 0;
                                                }

                                                if (abs(this.cx - this.currentMovePoint.xEnd) <= 10) {
                                                   this.cvx = 0;
                                                } else {
                                                   this.cvx = this.cspeed * this.cdir;
                                                }
                                             } else if (TileMap.tileTypeAt(this.cx, this.cy, 2)) {
                                                this.currentMovePoint = null;
                                                GameScr.instance.isClickMoveEffect = false;
                                                this.statusMe = 1;
                                                this.cvx = this.cvy = 0;
                                                this.performEndMovePointCommand();
                                             } else {
                                                if (this.statusMe == 10 || this.statusMe == 2) {
                                                   this.cvy = 0;
                                                }

                                                this.statusMe = 4;
                                             }

                                             if (this.currentMovePoint.yEnd > this.cy) {
                                                if (this.cdir == 1) {
                                                   if (TileMap.tileTypeAt(this.cx + this.chw, this.cy - this.chh, 4)) {
                                                      this.cvx = this.cvy = 0;
                                                      this.statusMe = 4;
                                                      this.currentMovePoint = null;
                                                      GameScr.instance.isClickMoveEffect = false;
                                                      this.performEndMovePointCommand();
                                                   }
                                                } else if (TileMap.tileTypeAt(this.cx - this.chw - 1, this.cy - this.chh, 8)) {
                                                   this.cvx = this.cvy = 0;
                                                   this.statusMe = 4;
                                                   this.currentMovePoint = null;
                                                   GameScr.instance.isClickMoveEffect = false;
                                                   this.performEndMovePointCommand();
                                                }
                                             }
                                          }
                                       }
                                    }

                                    this.searchFocus();
                                 } else {
                                    this.checkNameOverlap();
                                    if (this.statusMe == 1 || this.statusMe == 6) {
                                       boolean flag3;
                                       label1201: {
                                          flag3 = false;
                                          if (this.currentMovePoint != null) {
                                             if (abs(this.currentMovePoint.xEnd - this.cx) < 17 && abs(this.currentMovePoint.yEnd - this.cy) < 25) {
                                                this.cx = this.currentMovePoint.xEnd;
                                                this.cy = this.currentMovePoint.yEnd;
                                                this.currentMovePoint = null;
                                                if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) == 2) {
                                                   this.statusMe = 1;
                                                   this.cp3 = 0;
                                                   GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
                                                   GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                                                } else {
                                                   this.statusMe = 4;
                                                   this.cvy = 0;
                                                   this.cp1 = 0;
                                                }

                                                flag3 = true;
                                                break label1201;
                                             }

                                             if (this.prevStatusMe != 10 && this.cf != 8 || this.vMovePoints.size() <= 0) {
                                                if (this.cy == this.currentMovePoint.yEnd) {
                                                   if (this.cx != this.currentMovePoint.xEnd) {
                                                      this.cx = (this.cx + this.currentMovePoint.xEnd) / 2;
                                                      this.cf = GameCanvas.gameTick % 5 + 2;
                                                   }
                                                } else if (this.cy < this.currentMovePoint.yEnd) {
                                                   this.cf = 12;
                                                   this.cx = (this.cx + this.currentMovePoint.xEnd) / 2;
                                                   if (this.cvy < 0) {
                                                      this.cvy = 0;
                                                   }

                                                   this.cy = this.cy + this.cvy;
                                                   if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) == 2) {
                                                      GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
                                                      GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                                                   }

                                                   this.cvy++;
                                                   if (this.cvy > 16) {
                                                      this.cy = (this.cy + this.currentMovePoint.yEnd) / 2;
                                                   }
                                                } else {
                                                   this.cf = 7;
                                                   this.cx = (this.cx + this.currentMovePoint.xEnd) / 2;
                                                   this.cy = (this.cy + this.currentMovePoint.yEnd) / 2;
                                                }
                                                break label1201;
                                             }
                                          }

                                          flag3 = true;
                                       }

                                       if (flag3 && this.vMovePoints.size() > 0) {
                                          this.currentMovePoint = (MovePoint)this.vMovePoints.firstElement();
                                          this.vMovePoints.removeElementAt(0);
                                          if (this.currentMovePoint.status == 2) {
                                             if ((TileMap.tileTypeAtPixel(this.cx, this.cy + 12) & 2) != 2) {
                                                this.statusMe = 10;
                                                this.cp1 = 0;
                                                this.cp2 = 0;
                                                this.cvx = -(this.cx - this.currentMovePoint.xEnd) / 10;
                                                this.cvy = -(this.cy - this.currentMovePoint.yEnd) / 10;
                                                if (this.cx - this.currentMovePoint.xEnd > 0) {
                                                   this.cdir = -1;
                                                } else if (this.cx - this.currentMovePoint.xEnd < 0) {
                                                   this.cdir = 1;
                                                }
                                             } else {
                                                this.statusMe = 2;
                                                if (this.cx - this.currentMovePoint.xEnd > 0) {
                                                   this.cdir = -1;
                                                } else if (this.cx - this.currentMovePoint.xEnd < 0) {
                                                   this.cdir = 1;
                                                }

                                                this.cvx = this.cspeed * this.cdir;
                                                this.cvy = 0;
                                             }
                                          } else if (this.currentMovePoint.status == 3) {
                                             if ((TileMap.tileTypeAtPixel(this.cx, this.cy + 23) & 2) != 2) {
                                                this.statusMe = 10;
                                                this.cp1 = 0;
                                                this.cp2 = 0;
                                                this.cvx = -(this.cx - this.currentMovePoint.xEnd) / 10;
                                                this.cvy = -(this.cy - this.currentMovePoint.yEnd) / 10;
                                                if (this.cx - this.currentMovePoint.xEnd > 0) {
                                                   this.cdir = -1;
                                                } else if (this.cx - this.currentMovePoint.xEnd < 0) {
                                                   this.cdir = 1;
                                                }
                                             } else {
                                                this.statusMe = 3;
                                                GameCanvas.gI().startDust(-1, this.cx - -8, this.cy);
                                                GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                                                if (this.cx - this.currentMovePoint.xEnd > 0) {
                                                   this.cdir = -1;
                                                } else if (this.cx - this.currentMovePoint.xEnd < 0) {
                                                   this.cdir = 1;
                                                }

                                                this.cvx = abs(this.cx - this.currentMovePoint.xEnd) / 10 * this.cdir;
                                                this.cvy = -10;
                                             }
                                          } else if (this.currentMovePoint.status == 4) {
                                             this.statusMe = 4;
                                             if (this.cx - this.currentMovePoint.xEnd > 0) {
                                                this.cdir = -1;
                                             } else if (this.cx - this.currentMovePoint.xEnd < 0) {
                                                this.cdir = 1;
                                             }

                                             this.cvx = abs(this.cx - this.currentMovePoint.xEnd) / 9 * this.cdir;
                                             this.cvy = 0;
                                          } else {
                                             this.cx = this.currentMovePoint.xEnd;
                                             this.cy = this.currentMovePoint.yEnd;
                                             this.currentMovePoint = null;
                                          }
                                       }
                                    }
                                 }

                                 switch (this.statusMe) {
                                    case 1:
                                       this.updateCharStand();
                                       break;
                                    case 2:
                                       this.updateCharRun();
                                       break;
                                    case 3:
                                       this.updateCharJump();
                                       break;
                                    case 4:
                                       this.updateCharFall();
                                       break;
                                    case 5:
                                       this.updateCharDeadFly();
                                       break;
                                    case 6:
                                       if (this.isInjure <= 0) {
                                          this.cf = 0;
                                       } else if (this.prevStatusMe == 10) {
                                          this.cx = this.cx + this.cvx;
                                       } else if (this.cf <= 1) {
                                          this.cp1++;
                                          if (this.cp1 > 6) {
                                             this.cf = 0;
                                          } else {
                                             this.cf = 1;
                                          }

                                          if (this.cp1 > 10) {
                                             this.cp1 = 0;
                                          }
                                       }

                                       if (this.cf != 7 && this.cf != 12 && (TileMap.tileTypeAtPixel(this.cx, this.cy + 1) & 2) != 2) {
                                          this.cvx = 0;
                                          this.cvy = 0;
                                          this.statusMe = 4;
                                          this.cf = 7;
                                       }

                                       if (!this.me) {
                                          this.cp3++;
                                          if (this.cp3 > 10) {
                                             if ((TileMap.tileTypeAtPixel(this.cx, this.cy + 1) & 2) != 2) {
                                                this.cy += 5;
                                             } else {
                                                this.cf = 0;
                                             }
                                          }

                                          if (this.cp3 > 50) {
                                             this.cp3 = 0;
                                             this.currentMovePoint = null;
                                          }
                                       }
                                    case 7:
                                    case 8:
                                    case 11:
                                    case 13:
                                    case 15:
                                    default:
                                       break;
                                    case 9:
                                       this.updateCharAutoJump();
                                       break;
                                    case 10:
                                       this.updateCharFly();
                                       break;
                                    case 12:
                                       this.updateSkillFall();
                                       break;
                                    case 14:
                                       this.cp1++;
                                       if (this.cp1 > 30) {
                                          this.cp1 = 0;
                                       }

                                       if (this.cp1 % 15 < 5) {
                                          this.cf = 0;
                                       } else {
                                          this.cf = 1;
                                       }
                                       break;
                                    case 16:
                                       this.updateResetPoint();
                                 }

                                 if (this.isInjure > 0) {
                                    this.cf = 23;
                                    this.isInjure--;
                                 }

                                 if (this.wdx != 0 || this.wdy != 0) {
                                    this.startDie(this.wdx, this.wdy);
                                    this.wdx = 0;
                                    this.wdy = 0;
                                 }

                                 if (this.teleportInfo != null) {
                                    if (this.teleportInfo[0] == 0) {
                                       this.teleportInfo[0]++;
                                       ServerEffect.addServerEffect(60, this, 1);
                                    } else if (this.teleportInfo[0] < 10) {
                                       this.teleportInfo[0]++;
                                    } else {
                                       this.cx = this.teleportInfo[1];
                                       this.cy = this.teleportInfo[2];
                                       this.teleportInfo = null;
                                       ServerEffect.addServerEffect(60, this, 1);
                                       if (this.me) {
                                          if ((TileMap.tileTypeAtPixel(this.cx, this.cy) & 2) != 2) {
                                             this.statusMe = 4;
                                             myCharz().setAutoSkillPaint(GameScr.sks[38], 1);
                                          } else {
                                             Service.gI().charMove();
                                             myCharz().setAutoSkillPaint(GameScr.sks[38], 0);
                                          }
                                       }
                                    }
                                 }

                                 if (this.statusMe != 10) {
                                    this.yBobMount = 0;
                                 }

                                 if (this.isCharge) {
                                    this.cf = 17;
                                    if (GameCanvas.gameTick % 4 == 0) {
                                       ServerEffect.addServerEffect(1, this.cx, this.cy + GameCanvas.transY, 1);
                                    }

                                    long k1;
                                    if (this.me && (k1 = System.currentTimeMillis()) - this.chargeStartTime >= 1000L) {
                                       Res.outz("%= " + this.myskill.damage);
                                       this.chargeStartTime = k1;
                                       this.cHP = this.cHP + this.cHPFull * this.myskill.damage / 100L;
                                       this.cMP = this.cMP + this.cMPFull * this.myskill.damage / 100L;
                                       if (this.cHP < this.cHPFull) {
                                          GameScr.startFlyText(
                                             "+" + this.cHPFull * this.myskill.damage / 100L + " " + mResources.hp, this.cx, this.cy - this.ch - 20, 0, -1, 9
                                          );
                                       }

                                       if (this.cMP < this.cMPFull) {
                                          GameScr.startFlyText(
                                             "+" + this.cMPFull * this.myskill.damage / 100L + " " + mResources.ki, this.cx, this.cy - this.ch - 20, 0, -2, 10
                                          );
                                       }

                                       Service.gI().skill_not_focus((byte)2);
                                    }
                                 }

                                 if (this.isFlyUp) {
                                    if (this.me) {
                                       isLockKey = true;
                                       this.statusMe = 3;
                                       this.cvy = -8;
                                       if (this.cy <= TileMap.pxh - 240) {
                                          this.isFlyUp = false;
                                          isLockKey = false;
                                          this.statusMe = 4;
                                       }
                                    } else {
                                       this.statusMe = 3;
                                       this.cvy = -8;
                                       if (this.cy <= TileMap.pxh - 240) {
                                          this.cvy = 0;
                                          this.isFlyUp = false;
                                          this.cvy = 0;
                                          this.statusMe = 1;
                                       }
                                    }
                                 }

                                 this.updateMount();
                                 this.updateEff();
                                 if (this.head == 934) {
                                    if (GameCanvas.timeNow - this.redEyeNextTime > 0L) {
                                       this.redEyeFrame++;
                                       if (this.redEyeFrame > this.redEyeFrames.length - 1) {
                                          this.redEyeFrame = 0;
                                          this.redEyeNextTime = GameCanvas.timeNow + Res.random(2000, 3500);
                                          this.redEyeFrames = this.redEyeFramesB;
                                          if (Res.random(2) == 0) {
                                             this.redEyeFrames = this.redEyeFramesA;
                                          }
                                       }
                                    } else {
                                       this.redEyeFrame = 0;
                                    }
                                 }

                                 this.updateAnimatedHeadTick();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public final void removeProtectEff() {
      this.protectEff = false;
      this.effProtect = null;
   }

   public int getSkill4LongTime() {
      int i = 270;

      try {
         if (!this.me) {
            i = 270;
         } else {
            i = myCharz().getSkill(myCharz().nClass.skillTemplates[4]).point * 10 + 200;
         }
      } catch (Exception exception) {
         i = 270;
      }

      return i;
   }

   public void updateCharInBridge() {
      if (!GameCanvas.lowGraphic) {
         if (TileMap.tileTypeAt(this.cx, this.cy + 1, 1024)) {
            TileMap.addTileType(this.cx, this.cy + 1, 512);
            TileMap.addTileType(this.cx, this.cy - 2, 512);
         }

         if (TileMap.tileTypeAt(this.cx - TileMap.size, this.cy + 1, 512)) {
            TileMap.removeTileType(this.cx - TileMap.size, this.cy + 1, 512);
            TileMap.removeTileType(this.cx - TileMap.size, this.cy - 2, 512);
         }

         if (TileMap.tileTypeAt(this.cx + TileMap.size, this.cy + 1, 512)) {
            TileMap.removeTileType(this.cx + TileMap.size, this.cy + 1, 512);
            TileMap.removeTileType(this.cx + TileMap.size, this.cy - 2, 512);
         }
      }
   }

   public final boolean useBeanFromBag() {
      if (this.arrItemBag == null) {
         return false;
      }

      for (int i = 0; i < this.arrItemBag.length; i++) {
         if (this.arrItemBag[i] != null && this.arrItemBag[i].template.type == 6) {
            Service.gI().useItem((byte)0, (byte)1, (byte)-1, this.arrItemBag[i].template.id);
            return true;
         }
      }

      return false;
   }

   public void updateCharDeadFly() {
      this.isFreez = false;
      if (this.isCharge) {
         this.isCharge = false;
         SoundMn.gI();
         Service.gI().skill_not_focus((byte)3);
      }

      this.cp1++;
      this.cx = this.cx + (this.cp2 - this.cx) / 4;
      if (this.cp1 > 7) {
         this.cy = this.cy + (this.cp3 - this.cy) / 4;
      } else {
         this.cy = this.cy + (this.cp1 - 10);
      }

      if (Res.abs(this.cp2 - this.cx) < 4 && Res.abs(this.cp3 - this.cy) < 10) {
         this.cx = this.cp2;
         this.cy = this.cp3;
         this.statusMe = 14;
         if (this.me) {
            GameScr.gI().resetButton();
            Service.gI().charMove();
         }
      }

      this.cf = 23;
   }

   public final void removeSleepEff() {
      this.sleepEff = false;
   }

   public final void findNextFocusByKey() {
      if (KeepTarget.target == null) {
         if (myCharz().skillPaint == null && myCharz().arr == null && myCharz().dart == null && myCharz().skillInfoPaint() == null || this.focus.size() != 0) {
            this.focus.removeAllElements();
            int i = 0;
            int j = GameScr.cmx + 10;
            int k = GameScr.cmx + GameCanvas.w - 10;
            int l = GameScr.cmy + 10;
            int i1x = GameScr.cmy + GameScr.gH;

            for (int j1 = 0; j1 < GameScr.vCharInMap.size(); j1++) {
               Char c0;
               if ((c0 = (Char)GameScr.vCharInMap.elementAt(j1)).statusMe != 15
                  && !c0.isInvisiblez
                  && !HideObjects.hidden(c0)
                  && j <= c0.cx
                  && c0.cx <= k
                  && l <= c0.cy
                  && c0.cy <= i1x
                  && c0.charID != -114
                  && (TileMap.mapID != 129 || TileMap.mapID == 129 && myCharz().cy > 264)) {
                  this.focus.addElement(c0);
                  if (this.charFocus != null && c0.equals(this.charFocus)) {
                     i = this.focus.size();
                  }
               }
            }

            if (this.me && this.isAttacPlayerStatus()) {
               Res.outz("co the tan cong nguoi");

               for (int j2 = 0; j2 < GameScr.vMob.size(); j2++) {
                  Mob mob1 = (Mob)GameScr.vMob.elementAt(j2);
                  GameScr.gI();
                  if (!GameScr.isMeCanAttackMob(mob1)) {
                     Res.outz("khong the tan cong quai");
                     this.mobFocus = null;
                  } else {
                     Res.outz("co the tan ong quai");
                     this.focus.addElement(mob1);
                     if (this.mobFocus != null) {
                        i = this.focus.size();
                     }
                  }
               }

               this.npcFocus = null;
               this.itemFocus = null;
               if (this.focus.size() > 0) {
                  if (i >= this.focus.size()) {
                     i = 0;
                  }

                  this.focusManualTo(this.focus.elementAt(i));
               } else {
                  this.mobFocus = null;
                  this.deFocusNPC();
                  this.charFocus = null;
                  this.itemFocus = null;
                  isManualFocus = false;
               }
            } else {
               for (int k1 = 0; k1 < GameScr.vItemMap.size(); k1++) {
                  ItemMap itemmap = (ItemMap)GameScr.vItemMap.elementAt(k1);
                  if (j <= itemmap.x && itemmap.x <= k && l <= itemmap.y && itemmap.y <= i1x) {
                     this.focus.addElement(itemmap);
                     if (this.itemFocus != null && itemmap.equals(this.itemFocus)) {
                        i = this.focus.size();
                     }
                  }
               }

               for (int l1 = 0; l1 < GameScr.vMob.size(); l1++) {
                  Mob mob;
                  if ((mob = (Mob)GameScr.vMob.elementAt(l1)).status != 1 && mob.status != 0 && j <= mob.x && mob.x <= k && l <= mob.y && mob.y <= i1x) {
                     this.focus.addElement(mob);
                     if (this.mobFocus != null && mob.equals(this.mobFocus)) {
                        i = this.focus.size();
                     }
                  }
               }

               for (int i2x = 0; i2x < GameScr.vNpc.size(); i2x++) {
                  Npc npc;
                  if ((npc = (Npc)GameScr.vNpc.elementAt(i2x)).statusMe != 15 && j <= npc.cx && npc.cx <= k && l <= npc.cy && npc.cy <= i1x) {
                     this.focus.addElement(npc);
                     if (this.npcFocus != null && npc.equals(this.npcFocus)) {
                        i = this.focus.size();
                     }
                  }
               }

               if (this.focus.size() > 0) {
                  if (i >= this.focus.size()) {
                     i = 0;
                  }

                  this.focusManualTo(this.focus.elementAt(i));
               } else {
                  this.mobFocus = null;
                  this.deFocusNPC();
                  this.charFocus = null;
                  this.itemFocus = null;
                  isManualFocus = false;
               }
            }
         }
      }
   }

   public final void setPos(short posX, short posY, byte typePos) {
      this.isSetPos = true;
      this.xPos = posX;
      this.yPos = posY;
      this.setPosType = typePos;
      this.setPosTick = 0;
      if (this.me) {
         if (GameCanvas.panel != null) {
            GameCanvas.panel.hide();
         }

         if (GameCanvas.panel2 != null) {
            GameCanvas.panel2.hide();
         }
      }
   }

   public final void doInjure(long hpLost, long mpLost, boolean isCritical, boolean isFromMob) {
      this.isCrit = isCritical;
      this.isMob = isFromMob;
      this.cHP -= hpLost;
      this.cMP -= mpLost;
      GameScr.gI().isInjureHp = true;
      GameScr.gI().twHp = 0L;
      GameScr.gI().isInjureMp = true;
      GameScr.gI().twMp = 0L;
      if (this.cHP < 0L) {
         this.cHP = 0L;
      }

      if (this.cMP < 0L) {
         this.cMP = 0L;
      }

      if (isFromMob || !isFromMob && this.cTypePk != 4) {
         String s;
         int i;
         int j;
         byte b0;
         byte b1;
         int k;
         if (hpLost <= 0L) {
            if (this.me) {
               s = mResources.miss;
               i = this.cx;
               j = this.cy - this.ch;
               b0 = 0;
               b1 = -2;
               k = 7;
            } else {
               s = mResources.miss;
               i = this.cx;
               j = this.cy - this.ch;
               b0 = 0;
               b1 = -2;
               k = 4;
            }
         } else {
            s = "-" + hpLost;
            i = this.cx;
            j = this.cy - this.ch;
            b0 = 0;
            b1 = -2;
            k = !isCritical ? 0 : 3;
         }

         GameScr.startFlyText(s, i, j, b0, b1, k);
      }

      if (hpLost > 0L) {
         this.isInjure = 6;
      }

      ServerEffect.addServerEffect(80, this, 1);
      if (this.isDie) {
         this.isDie = false;
         isLockKey = false;
         this.startDie((short)this.xSd, (short)this.ySd);
      }
   }

   public final int getY() {
      return this.cy;
   }

   public int getdySkill() {
      return this.myskill != null ? this.myskill.dy : 0;
   }

   public static int abs(int i) {
      return i > 0 ? i : -i;
   }

   static {
      mSystem.loadImage("/mainImage/glass0.png");
      mSystem.loadImage("/mainImage/glass1.png");
      int[] aint1 = new int[]{-2, -6, 22, 21, 19, 22, 10, -2, -2, 5, 19};
      aint1 = new int[]{9, 22, 25, 17, 26, 37, 36, 49, 50, 52, 36};
      String[][] astring = new String[][]{{"1", "1", "chiêu 1", "0"}, {"2", "2", "chiêu 2", "5"}};
      int[][] aint = new int[][]{
         {1, 0, 1, 1000, 40, 1, 0, 20, 0, 0, 0, 0},
         {2, 1, 10, 1000, 100, 1, 0, 40, 0, 0, 0, 0},
         {2, 2, 11, 800, 100, 1, 0, 45, 0, 0, 0, 0},
         {2, 3, 12, 600, 100, 1, 0, 50, 0, 0, 0, 0},
         {2, 4, 13, 500, 100, 1, 0, 55, 0, 0, 0, 0},
         {3, 1, 14, 500, 100, 1, 0, 60, 0, 0, 0, 0},
         {3, 2, 14, 500, 100, 1, 0, 60, 0, 0, 0, 0},
         {3, 3, 14, 500, 100, 1, 0, 60, 0, 0, 0, 0},
         {3, 4, 14, 500, 100, 1, 0, 60, 0, 0, 0, 0},
         {3, 5, 14, 500, 100, 1, 0, 60, 0, 0, 0, 0}
      };
   }

   public final void SetSkillPaint_STT(
      int sttValue, short idskillPaint, Point targetDame, short timeDame, short rangeDame, byte typePaint, Point[] listObj, byte typeItem
   ) {
      this.stt = sttValue;
      this.skillIdSpecial = idskillPaint;
      this.count_NEW = 0;
      this.skillSpecialTarget = targetDame;
      this.timeSkillSpecialFire = mSystem.currentTimeMillis() + timeDame;
      if (this.stt == 1) {
         if (this.skillIdSpecial == 24) {
            GameScr.addEffectEnd_Target(18, 1, typePaint, this, (Point)null, 3, timeDame, (short)0);
            GameScr.addEffectEnd_Target(24, 0, typePaint, this, this.skillSpecialTarget, 1, timeDame, rangeDame);
         }

         if (this.skillIdSpecial == 25) {
            GameScr.addEffectEnd_Target(19, 0, typePaint, this, (Point)null, 3, timeDame, (short)0);
            GameScr.addEffectEnd_Target(25, 0, typePaint, this, this.skillSpecialTarget, 1, timeDame, rangeDame);
         }

         if (this.skillIdSpecial == 26) {
            GameScr.addEffectEnd_Target(20, 0, typePaint, this, (Point)null, 3, timeDame, (short)0);
            GameScr.addEffectEnd(26, typeItem, typePaint, targetDame.x, targetDame.y, 1, 0, timeDame, listObj);
         }
      }
   }

   public final void moveTo(int toX, int toY, int type) {
      if (type != 1 && Res.abs(toX - this.cx) <= 100 && Res.abs(toY - this.cy) <= 300) {
         int b1 = 0;
         byte b0 = 0;
         int i = toX - this.cx;
         int j = toY - this.cy;
         if (i == 0 && j == 0) {
            b0 = 1;
            this.cp3 = 0;
         } else if (j == 0) {
            b0 = 2;
            if (i > 0) {
               b1 = 1;
            }

            if (i < 0) {
               b1 = -1;
            }
         } else if (j != 0) {
            if (j < 0) {
               b0 = 3;
            }

            if (j > 0) {
               b0 = 4;
            }

            if (i < 0) {
               b1 = -1;
            }

            if (i > 0) {
               b1 = 1;
            }
         }

         this.vMovePoints.addElement(new MovePoint(toX, toY, b0, b1));
         if (this.statusMe != 6) {
            this.prevStatusMe = this.statusMe;
         }

         this.statusMe = 6;
         this.cp3 = 0;
      } else {
         this.setAfterImage(this.cx, this.cy, 10);
         this.cx = toX;
         this.cy = toY;
         this.vMovePoints.removeAllElements();
         this.statusMe = 6;
         this.cp3 = 0;
         this.currentMovePoint = null;
         this.cf = 25;
      }
   }

   public final void useChargeSkill(boolean isGround) {
      if (!this.isCreateDark) {
         GameScr.gI().auto = 0;
         if (isGround) {
            if (!this.isStandAndCharge) {
               this.chargeCount = 0;
               this.seconds = 50000;
               this.posDisY = 0;
               this.chargeStartTime = System.currentTimeMillis();
               if (this.me) {
                  this.isLockMove = true;
                  if (this.cgender == 1) {
                     Service.gI().skill_not_focus((byte)4);
                  }

                  if (TileMap.mapID == 170 && this.cgender != 1) {
                     Service.gI().skill_not_focus((byte)4);
                  }
               }

               if (this.cgender == 1) {
                  SoundMn.gI();
               }

               if (TileMap.mapID == 170 && this.cgender != 1) {
                  SoundMn.gI();
               }

               this.isStandAndCharge = true;
               return;
            }
         } else if (!this.isFlyAndCharge) {
            if (this.me) {
               GameScr.gI().auto = 0;
               this.isLockMove = true;
               Service.gI().skill_not_focus((byte)4);
            }

            this.isUseSkillAfterCharge = false;
            this.chargeCount = 0;
            this.isFlyAndCharge = true;
            this.posDisY = 0;
            this.seconds = 50000;
         }
      }
   }

   public final void SetSkillPaint_NEW(short idskillPaint, boolean isFlying, byte frameType, byte typePaint, byte dir, short timeGong, byte typeItem) {
      this.isSkillSpecial = true;
      this.timeEndSkillSpecial = GameCanvas.timeNow + 10000L;
      this.skillIdSpecial = idskillPaint;
      this.isFly = isFlying;
      this.typeFrame = frameType;
      this.cdir = dir;
      this.count_NEW = 0;
      this.stt = 0;
      long i = mSystem.currentTimeMillis();
      if (this.me) {
         this.myskill.lastTimeUseThisSkill = i;
         if (this.myskill.template.manaUseType == 2) {
            this.cMP = 1L;
         } else if (this.myskill.template.manaUseType != 1) {
            this.cMP = this.cMP - this.myskill.manaUse;
         } else {
            this.cMP = this.cMP - this.myskill.manaUse * this.cMPFull / 100L;
         }

         myCharz().cStamina--;
         GameScr.gI().isInjureMp = true;
         GameScr.gI().twMp = 0L;
         if (this.cMP < 0L) {
            this.cMP = 0L;
         }
      }

      if (idskillPaint == 24) {
         GameScr.addEffectEnd_Target(18, 0, typePaint, this.clone(), (Point)null, 3, timeGong, (short)0);
         GameScr.addEffectEnd_Target(21, 0, typePaint, this.clone(), (Point)null, 1, timeGong, (short)0);
      } else if (idskillPaint == 25) {
         GameScr.addEffectEnd_Target(19, 0, typePaint, this.clone(), (Point)null, 3, timeGong, (short)0);
         GameScr.addEffectEnd_Target(22, 0, typePaint, this.clone(), (Point)null, 1, timeGong, (short)0);
      } else if (idskillPaint == 26) {
         GameScr.addEffectEnd_Target(20, 0, typePaint, this.clone(), (Point)null, 3, timeGong, (short)0);
         GameScr.addEffectEnd_Target(23, 0, typePaint, this.clone(), (Point)null, 1, timeGong, (short)0);
      }

      if (this.typeFrame == 1) {
         if (!this.isFly) {
            this.fr_start = new byte[]{20, 20, 20, 20, 20, 20, 19};
            this.fr_atk = new byte[]{20};
            this.fr_end = new byte[1];
         } else {
            this.fr_start = new byte[]{31, 31, 31, 31, 31, 31, 30};
            this.fr_atk = new byte[]{31};
            this.fr_end = new byte[]{12};
         }
      }

      if (this.typeFrame == 2) {
         if (!this.isFly) {
            this.fr_start = new byte[]{20};
            this.fr_atk = new byte[]{13, 13, 13, 14, 14, 14};
            this.fr_end = new byte[1];
         } else {
            this.fr_start = new byte[]{31};
            this.fr_atk = new byte[]{26, 26, 26, 27, 27, 27};
            this.fr_end = new byte[]{12};
         }
      }

      if (this.typeFrame == 4) {
         if (!this.isFly) {
            this.fr_start = new byte[]{17, 17, 17, 18, 18, 18};
            this.fr_atk = new byte[]{18};
            this.fr_end = new byte[1];
         } else {
            this.fr_start = new byte[]{7, 7, 7, 12, 12, 12, 12};
            this.fr_atk = new byte[]{12};
            this.fr_end = new byte[]{12};
         }
      }

      if (this.typeFrame == 3) {
         if (!this.isFly) {
            this.fr_start = new byte[]{24, 24, 24, 17, 17, 17, 18, 18, 18};
            this.fr_atk = new byte[]{20};
            this.fr_end = new byte[1];
            return;
         }

         this.fr_start = new byte[]{23, 23, 23, 7, 7, 7, 12, 12, 12, 12};
         this.fr_atk = new byte[]{31};
         this.fr_end = new byte[]{12};
      }
   }

   public final void setDefaultBody() {
      if (this.cgender == 0) {
         this.body = 57;
      } else if (this.cgender == 1) {
         this.body = 59;
      } else if (this.cgender == 2) {
         this.body = 57;
      }
   }

   public final void addEffChar(Effect e) {
      this.removeEffChar(0, e.effId);
      this.vEff.addElement(e);
   }

   public final boolean isSelectingSkillBuffToPlayer() {
      return this.myskill != null && this.myskill.template.isBuffToPlayer();
   }

   public void searchFocus() {
      if (KeepTarget.target == null) {
         if (myCharz().skillPaint != null || myCharz().arr != null || myCharz().dart != null) {
            this.timeFocusToMob = 200;
         } else if (this.timeFocusToMob > 0) {
            this.timeFocusToMob--;
         } else {
            if (isManualFocus && this.charFocus != null && (this.charFocus.statusMe == 15 || this.charFocus.isInvisiblez || HideObjects.hidden(this.charFocus))) {
               this.charFocus = null;
            }

            if (GameCanvas.gameTick % 2 != 0 && !this.isMeCanAttackOtherPlayer(this.charFocus)) {
               byte b0 = 0;
               if (this.nClass != null && (this.nClass.classId == 0 || this.nClass.classId == 1 || this.nClass.classId == 3 || this.nClass.classId == 5)) {
                  b0 = 40;
               }

               int[] aint = new int[]{-1, -1, -1, -1};
               int i = GameScr.cmx - 10;
               int j = GameScr.cmx + GameCanvas.w + 10;
               int k = GameScr.cmy;
               int l = GameScr.cmy + GameCanvas.h - GameScr.cmdBarH + 10;
               if (isManualFocus) {
                  if (this.mobFocus != null
                        && this.mobFocus.status != 1
                        && this.mobFocus.status != 0
                        && i <= this.mobFocus.x
                        && this.mobFocus.x <= j
                        && k <= this.mobFocus.y
                        && this.mobFocus.y <= l
                     || this.npcFocus != null && i <= this.npcFocus.cx && this.npcFocus.cx <= j && k <= this.npcFocus.cy && this.npcFocus.cy <= l
                     || this.charFocus != null && i <= this.charFocus.cx && this.charFocus.cx <= j && k <= this.charFocus.cy && this.charFocus.cy <= l
                     || this.itemFocus != null && i <= this.itemFocus.x && this.itemFocus.x <= j && k <= this.itemFocus.y && this.itemFocus.y <= l) {
                     return;
                  }

                  isManualFocus = false;
               }

               i = myCharz().cx - 80;
               j = myCharz().cx + 80;
               k = myCharz().cy - 30;
               l = myCharz().cy + 30;
               if (this.npcFocus != null && this.npcFocus.template.npcTemplateId == 6) {
                  i = myCharz().cx - 20;
                  j = myCharz().cx + 20;
                  k = myCharz().cy - 10;
                  l = myCharz().cy + 10;
               }

               if (this.npcFocus == null) {
                  for (int i2x = 0; i2x < GameScr.vNpc.size(); i2x++) {
                     Npc npc1;
                     if ((npc1 = (Npc)GameScr.vNpc.elementAt(i2x)).statusMe != 15) {
                        int j4 = Math.abs(myCharz().cx - npc1.cx);
                        int i6 = Math.abs(myCharz().cy - npc1.cy);
                        int l7 = j4 > i6 ? j4 : i6;
                        i = myCharz().cx - 80;
                        j = myCharz().cx + 80;
                        k = myCharz().cy - 30;
                        l = myCharz().cy + 30;
                        if (npc1.template.npcTemplateId == 6) {
                           i = myCharz().cx - 20;
                           j = myCharz().cx + 20;
                           k = myCharz().cy - 10;
                           l = myCharz().cy + 10;
                        }

                        if (i <= npc1.cx && npc1.cx <= j && k <= npc1.cy && npc1.cy <= l && (this.npcFocus == null || l7 < aint[1])) {
                           this.npcFocus = npc1;
                           aint[1] = l7;
                        }
                     }
                  }
               } else {
                  if (i <= this.npcFocus.cx && this.npcFocus.cx <= j && k <= this.npcFocus.cy && this.npcFocus.cy <= l) {
                     this.clearFocus(1);
                     return;
                  }

                  this.deFocusNPC();

                  for (int i1x = 0; i1x < GameScr.vNpc.size(); i1x++) {
                     Npc npc;
                     if ((npc = (Npc)GameScr.vNpc.elementAt(i1x)).statusMe != 15) {
                        int j1 = Math.abs(myCharz().cx - npc.cx);
                        int k1 = Math.abs(myCharz().cy - npc.cy);
                        int l1 = j1 > k1 ? j1 : k1;
                        i = myCharz().cx - 80;
                        j = myCharz().cx + 80;
                        k = myCharz().cy - 30;
                        l = myCharz().cy + 30;
                        if (npc.template.npcTemplateId == 6) {
                           i = myCharz().cx - 20;
                           j = myCharz().cx + 20;
                           k = myCharz().cy - 10;
                           l = myCharz().cy + 10;
                        }

                        if (i <= npc.cx && npc.cx <= j && k <= npc.cy && npc.cy <= l && (this.npcFocus == null || l1 < aint[1])) {
                           this.npcFocus = npc;
                           aint[1] = l1;
                        }
                     }
                  }
               }

               if (this.itemFocus == null) {
                  for (int k2 = 0; k2 < GameScr.vItemMap.size(); k2++) {
                     ItemMap itemmap1 = (ItemMap)GameScr.vItemMap.elementAt(k2);
                     int l4 = Math.abs(myCharz().cx - itemmap1.x);
                     int k6 = Math.abs(myCharz().cy - itemmap1.y);
                     int j8 = l4 > k6 ? l4 : k6;
                     if (l4 <= 48 && k6 <= 48 && (this.itemFocus == null || j8 < aint[3])) {
                        if (GameScr.gI().auto != 0) {
                           GameScr.gI();
                           if (GameScr.isBagFull() && itemmap1.template.type != 9) {
                              continue;
                           }

                           // the auto-fire picks what it focuses: never an item Auto nhặt's lists exclude (nopickids)
                           if (!nro.hook.core.PickCore.wanted(itemmap1, true)) {
                              continue;
                           }
                        }

                        this.itemFocus = itemmap1;
                        aint[3] = j8;
                     }
                  }
               } else {
                  if (i <= this.itemFocus.x && this.itemFocus.x <= j && k <= this.itemFocus.y && this.itemFocus.y <= l) {
                     this.clearFocus(3);
                     return;
                  }

                  this.itemFocus = null;

                  for (int j2 = 0; j2 < GameScr.vItemMap.size(); j2++) {
                     ItemMap itemmap = (ItemMap)GameScr.vItemMap.elementAt(j2);
                     int k4 = Math.abs(myCharz().cx - itemmap.x);
                     int j6 = Math.abs(myCharz().cy - itemmap.y);
                     int i8 = k4 > j6 ? k4 : j6;
                     if (i <= itemmap.x && itemmap.x <= j && k <= itemmap.y && itemmap.y <= l && (this.itemFocus == null || i8 < aint[3])) {
                        if (GameScr.gI().auto != 0) {
                           GameScr.gI();
                           if (GameScr.isBagFull() && itemmap.template.type != 9) {
                              continue;
                           }

                           // the auto-fire picks what it focuses: never an item Auto nhặt's lists exclude (nopickids)
                           if (!nro.hook.core.PickCore.wanted(itemmap, true)) {
                              continue;
                           }
                        }

                        this.itemFocus = itemmap;
                        aint[3] = i8;
                     }
                  }
               }

               i = myCharz().cx - myCharz().getdxSkill() - 10;
               j = myCharz().cx + myCharz().getdxSkill() + 10;
               k = myCharz().cy - myCharz().getdySkill() - b0 - 20;
               if ((l = myCharz().cy + myCharz().getdySkill() + 20) > myCharz().cy + 30) {
                  l = myCharz().cy + 30;
               }

               if (this.mobFocus == null) {
                  for (int i3 = 0; i3 < GameScr.vMob.size(); i3++) {
                     Mob mob1 = (Mob)GameScr.vMob.elementAt(i3);
                     int j5 = Math.abs(myCharz().cx - mob1.x);
                     int i7 = Math.abs(myCharz().cy - mob1.y);
                     int l8 = j5 > i7 ? j5 : i7;
                     if (i <= mob1.x && mob1.x <= j && k <= mob1.y && mob1.y <= l && (this.mobFocus == null || l8 < aint[0])) {
                        this.mobFocus = mob1;
                        aint[0] = l8;
                     }
                  }
               } else {
                  if (this.mobFocus.status != 1
                     && this.mobFocus.status != 0
                     && i <= this.mobFocus.x
                     && this.mobFocus.x <= j
                     && k <= this.mobFocus.y
                     && this.mobFocus.y <= l) {
                     this.clearFocus(0);
                     return;
                  }

                  this.mobFocus = null;

                  for (int l2 = 0; l2 < GameScr.vMob.size(); l2++) {
                     Mob mob = (Mob)GameScr.vMob.elementAt(l2);
                     int i5 = Math.abs(myCharz().cx - mob.x);
                     int l6 = Math.abs(myCharz().cy - mob.y);
                     int k8 = i5 > l6 ? i5 : l6;
                     if (i <= mob.x && mob.x <= j && k <= mob.y && mob.y <= l && (this.mobFocus == null || k8 < aint[0])) {
                        this.mobFocus = mob;
                        aint[0] = k8;
                     }
                  }
               }

               if (this.charFocus == null) {
                  for (int k3 = 0; k3 < GameScr.vCharInMap.size(); k3++) {
                     Char c1;
                     if ((c1 = (Char)GameScr.vCharInMap.elementAt(k3)).statusMe != 15 && !c1.isInvisiblez && !HideObjects.hidden(c1) && this.wdx == 0 && this.wdy == 0) {
                        int l5 = Math.abs(myCharz().cx - c1.cx);
                        int k7 = Math.abs(myCharz().cy - c1.cy);
                        int j9 = l5 > k7 ? l5 : k7;
                        if (i <= c1.cx && c1.cx <= j && k <= c1.cy && c1.cy <= l && (this.charFocus == null || j9 < aint[2])) {
                           this.charFocus = c1;
                           aint[2] = j9;
                        }
                     }
                  }
               } else {
                  if (i <= this.charFocus.cx
                     && this.charFocus.cx <= j
                     && k <= this.charFocus.cy
                     && this.charFocus.cy <= l
                     && this.charFocus.statusMe != 15
                     && !this.charFocus.isInvisiblez
                     && !HideObjects.hidden(this.charFocus)) {
                     this.clearFocus(2);
                     return;
                  }

                  this.charFocus = null;

                  for (int j3 = 0; j3 < GameScr.vCharInMap.size(); j3++) {
                     Char c0;
                     if ((c0 = (Char)GameScr.vCharInMap.elementAt(j3)).statusMe != 15 && !c0.isInvisiblez && !HideObjects.hidden(c0) && this.wdx == 0 && this.wdy == 0) {
                        int k5 = Math.abs(myCharz().cx - c0.cx);
                        int j7 = Math.abs(myCharz().cy - c0.cy);
                        int i9 = k5 > j7 ? k5 : j7;
                        if (i <= c0.cx && c0.cx <= j && k <= c0.cy && c0.cy <= l && (this.charFocus == null || i9 < aint[2])) {
                           this.charFocus = c0;
                           aint[2] = i9;
                        }
                     }
                  }
               }

               int l3 = -1;

               for (int i4 = 0; i4 < aint.length; i4++) {
                  if (l3 == -1) {
                     if (aint[i4] != -1) {
                        l3 = i4;
                     }
                  } else if (aint[i4] < aint[l3] && aint[i4] != -1) {
                     l3 = i4;
                  }
               }

               this.clearFocus(l3);
               if (this.me && this.isAttacPlayerStatus()) {
                  if (this.mobFocus != null && !this.mobFocus.isMobMe) {
                     this.mobFocus = null;
                  }

                  this.npcFocus = null;
                  this.itemFocus = null;
               }
            }
         }
      }
   }

   public static boolean isPKFlagLoaded(byte flagId) {
      boolean flag = true;

      for (int i = 0; i < GameScr.vFlag.size(); i++) {
         PKFlag pkflag;
         if ((pkflag = (PKFlag)GameScr.vFlag.elementAt(i)) != null) {
            if (pkflag.cflag == flagId) {
               return true;
            }

            flag = false;
         }
      }

      return flag;
   }

   public int getdxSkill() {
      return this.myskill != null ? this.myskill.dx : 0;
   }

   public final boolean isInvisible() {
      return false;
   }

   public final void createShadow() {
      int i = 0;
      this.xSd = this.cx;
      if (TileMap.tileTypeAt(this.cx, this.cy, 2)) {
         this.ySd = this.cy;
      } else {
         this.ySd = this.cy;

         while (i < 30) {
            i++;
            this.ySd += 24;
            if (TileMap.tileTypeAt(this.xSd, this.ySd, 2)) {
               if (this.ySd % 24 != 0) {
                  this.ySd = this.ySd - this.ySd % 24;
                  return;
               }
               break;
            }
         }
      }
   }

   public final void paintMount(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         if (this.xMount > GameScr.cmx && this.xMount < GameScr.cmx + GameCanvas.w) {
            if (this.me) {
               if (this.isEndMount || this.isStartMount || this.isMount) {
                  if (this.idMount >= idNewMount) {
                     FrameImage frameimage;
                     if ((frameimage = mSystem.getFrameImage(this.strMount + (this.idMount - idNewMount) + "_1")) != null) {
                        frameimage.drawFrame(this.frameNewMount / 2 % frameimage.nFrame, this.xMount, this.yMount + this.yBobMount, this.transMount, 3, g);
                     }

                     return;
                  }

                  if (this.isSpeacialMount) {
                     this.checkFrameTick(this.newMountFrames);
                     if (Mob.arrMobTemplate[50] != null && Mob.arrMobTemplate[50].data != null) {
                        Mob.arrMobTemplate[50]
                           .data
                           .paintFrame(g, this.frame, this.xMount + (this.cdir == 1 ? -8 : 8), this.yMount + 35, this.cdir == 1 ? 0 : 1, 0);
                        return;
                     }

                     loadMobTemplate50();
                     return;
                  }

                  if (this.isEventMount) {
                     g.drawRegion(
                        imgDragon,
                        0,
                        this.mountFrames[this.frameMount] * 60,
                        60,
                        60,
                        this.transMount,
                        this.xMount + this.dxMount,
                        this.yMount + this.dyMount + this.yBobMount,
                        0
                     );
                     return;
                  }

                  if (this.mountGender == 0) {
                     if (!this.isMountVip) {
                        g.drawRegion(
                           imgMount10,
                           0,
                           this.mountFrames[this.frameMount] * 40,
                           50,
                           40,
                           this.transMount,
                           this.xMount + this.dxMount,
                           this.yMount + this.dyMount + this.yBobMount,
                           0
                        );
                        return;
                     }

                     g.drawRegion(
                        imgMount11,
                        0,
                        this.mountFrames[this.frameMount] * 40,
                        50,
                        40,
                        this.transMount,
                        this.xMount + this.dxMount,
                        this.yMount + this.dyMount + this.yBobMount,
                        0
                     );
                     return;
                  }

                  if (this.mountGender == 1) {
                     if (!this.isMountVip) {
                        g.drawRegion(
                           imgMount21,
                           0,
                           this.mountFrames[this.frameMount] * 40,
                           50,
                           40,
                           this.transMount,
                           this.xMount + this.dxMount,
                           this.yMount + this.dyMount + this.yBobMount,
                           0
                        );
                        return;
                     }

                     g.drawRegion(
                        imgMount23,
                        0,
                        this.mountFrames[this.frameMount] * 40,
                        50,
                        40,
                        this.transMount,
                        this.xMount + this.dxMount,
                        this.yMount + this.dyMount + this.yBobMount,
                        0
                     );
                     return;
                  }
               }
            } else if (!this.me) {
               if (this.idMount >= idNewMount) {
                  FrameImage frameimage1;
                  if ((frameimage1 = mSystem.getFrameImage(this.strMount + (this.idMount - idNewMount) + "_1")) != null) {
                     frameimage1.drawFrame(this.frameNewMount / 2 % frameimage1.nFrame, this.xMount, this.yMount + this.yBobMount, this.transMount, 3, g);
                  }

                  return;
               }

               if (this.isSpeacialMount) {
                  this.checkFrameTick(this.newMountFrames);
                  if (Mob.arrMobTemplate[50] != null && Mob.arrMobTemplate[50].data != null) {
                     Mob.arrMobTemplate[50]
                        .data
                        .paintFrame(g, this.frame, this.xMount + (this.cdir == 1 ? -8 : 8), this.yMount + 35, this.cdir == 1 ? 0 : 1, 0);
                     return;
                  }

                  loadMobTemplate50();
                  return;
               }

               if (this.isEventMount) {
                  g.drawRegion(
                     imgDragon,
                     0,
                     this.mountFrames[this.frameMount] * 60,
                     60,
                     60,
                     this.transMount,
                     this.xMount + this.dxMount,
                     this.yMount + this.dyMount + this.yBobMount,
                     0
                  );
                  return;
               }

               if (this.isMount) {
                  if (this.mountGender == 0) {
                     if (!this.isMountVip) {
                        g.drawRegion(
                           imgMount10,
                           0,
                           this.mountFrames[this.frameMount] * 40,
                           50,
                           40,
                           this.transMount,
                           this.xMount + this.dxMount,
                           this.yMount + this.dyMount + this.yBobMount,
                           0
                        );
                        return;
                     }

                     g.drawRegion(
                        imgMount11,
                        0,
                        this.mountFrames[this.frameMount] * 40,
                        50,
                        40,
                        this.transMount,
                        this.xMount + this.dxMount,
                        this.yMount + this.dyMount + this.yBobMount,
                        0
                     );
                     return;
                  }

                  if (this.mountGender == 1) {
                     if (!this.isMountVip) {
                        g.drawRegion(
                           imgMount21,
                           0,
                           this.mountFrames[this.frameMount] * 40,
                           50,
                           40,
                           this.transMount,
                           this.xMount + this.dxMount,
                           this.yMount + this.dyMount + this.yBobMount,
                           0
                        );
                        return;
                     }

                     g.drawRegion(
                        imgMount23,
                        0,
                        this.mountFrames[this.frameMount] * 40,
                        50,
                        40,
                        this.transMount,
                        this.xMount + this.dxMount,
                        this.yMount + this.dyMount + this.yBobMount,
                        0
                     );
                  }
               }
            }
         }
      }
   }

   public final void setAutoSkillPaint(SkillPaint sp, int skillType) {
      this.skillPaint = sp;
      if (sp.id >= 0 && sp.id <= 6) {
         int i1x;
         if ((i1x = Res.random(0, sp.id + 4) - 1) < 0) {
            i1x = 0;
         }

         if (i1x > 6) {
            i1x = 6;
         }

         this.skillPaintRandomPaint = GameScr.sks[i1x];
      } else if (sp.id >= 14 && sp.id <= 20) {
         int l;
         if ((l = Res.random(0, sp.id - 14 + 4) - 1) < 0) {
            l = 0;
         }

         if (l > 6) {
            l = 6;
         }

         this.skillPaintRandomPaint = GameScr.sks[l + 14];
      } else if (sp.id >= 28 && sp.id <= 34) {
         int k;
         if ((k = Res.random(0, (this.isMonkey == 1 ? 105 : sp.id) - (this.isMonkey == 1 ? 105 : 28) + 4) - 1) < 0) {
            k = 0;
         }

         if (k > 6) {
            k = 6;
         }

         if (this.isMonkey == 1) {
            k = 0;
         }

         this.skillPaintRandomPaint = GameScr.sks[k + (this.isMonkey == 1 ? 105 : 28)];
      } else if (sp.id >= 63 && sp.id <= 69) {
         int j;
         if ((j = Res.random(0, sp.id - 63 + 4) - 1) < 0) {
            j = 0;
         }

         if (j > 6) {
            j = 6;
         }

         this.skillPaintRandomPaint = GameScr.sks[j + 63];
      } else if (sp.id >= 107 && sp.id <= 109) {
         int i;
         if ((i = Res.random(0, sp.id - 107 + 4) - 1) < 0) {
            i = 0;
         }

         if (i > 6) {
            i = 6;
         }

         this.skillPaintRandomPaint = GameScr.sks[i + 107];
      } else {
         this.skillPaintRandomPaint = sp;
      }

      this.sType = skillType;
      this.indexSkill = 0;
      this.i0 = this.i1 = this.i2 = this.dx0 = this.dx1 = this.dx2 = this.dy0 = this.dy1 = this.dy2 = 0;
      this.eff0 = null;
      this.eff1 = null;
      this.eff2 = null;
      this.cvy = 0;
   }

   public void updateSuperEff() {
      if (!HideObjects.hideAura) {
         if (!this.isCopy
            && !this.isFusion
            && !this.isSetPos
            && !this.isPet
            && !this.isMiniPet
            && this.isMonkey != 1
            && (!this.me || isPaintAura2 || this.idAuraEff < 0)
            && (this.me || this.idAuraEff < 0)) {
            this.ty++;
            if (this.clevel >= 9 && this.clevel < 14) {
               if ((this.ty == 40 || this.ty == 50) && !GameCanvas.lowGraphic) {
                  GameCanvas.gI().startDust(-1, this.cx + 8, this.cy);
                  GameCanvas.gI().startDust(1, this.cx - 8, this.cy);
                  this.addDustEff(1);
               }

               if (this.ty > 50) {
                  switch (this.cgender) {
                     case 0:
                        if (GameCanvas.gameTick % 25 == 0) {
                           ServerEffect.addServerEffect(114, this, 1);
                        }

                        if (this.clevel >= 13 && GameCanvas.gameTick % 4 == 0) {
                           ServerEffect.addServerEffect(132, this, 1);
                           return;
                        }
                        break;
                     case 1:
                        if (GameCanvas.gameTick % 4 == 0) {
                           ServerEffect.addServerEffect(132, this, 1);
                        }

                        if (this.clevel >= 13 && GameCanvas.gameTick % 12 == 0) {
                           ServerEffect.addServerEffect(114, this, 1);
                        }

                        if (this.clevel >= 13 && GameCanvas.gameTick % 25 == 0) {
                           ServerEffect.addServerEffect(131, this, 1);
                           return;
                        }
                        break;
                     case 2:
                        if (GameCanvas.gameTick % 4 == 0) {
                           ServerEffect.addServerEffect(131, this, 1);
                        }

                        if (this.clevel >= 13 && GameCanvas.gameTick % 25 == 0) {
                           ServerEffect.addServerEffect(114, this, 1);
                        }
                  }
               }
            }
         }
      }
   }

   public final void setAttack() {
      if (this.me) {
         SkillPaint skillpaint = this.skillPaintRandomPaint;
         if (this.dart != null) {
            skillpaint = this.dart.skillPaint;
         }

         if (skillpaint != null) {
            MyVector myvector = new MyVector("vMob");
            MyVector myvector1 = new MyVector("vChar");
            if (this.charFocus != null) {
               myvector1.addElement(this.charFocus);
            } else if (this.mobFocus != null) {
               myvector.addElement(this.mobFocus);
            }

            this.effPaints = new EffectPaint[myvector.size() + myvector1.size()];

            for (int i = 0; i < myvector.size(); i++) {
               this.effPaints[i] = new EffectPaint();
               this.effPaints[i].effCharPaint = GameScr.efs[skillpaint.effectHappenOnMob - 1];
               if (!this.isSelectingSkillUseAlone()) {
                  this.effPaints[i].eMob = (Mob)myvector.elementAt(i);
               }
            }

            for (int l = 0; l < myvector1.size(); l++) {
               this.effPaints[l + myvector.size()] = new EffectPaint();
               this.effPaints[l + myvector.size()].effCharPaint = GameScr.efs[skillpaint.effectHappenOnMob - 1];
               this.effPaints[l + myvector.size()].eChar = (Char)myvector1.elementAt(l);
            }

            byte b0 = 0;
            if (this.mobFocus != null) {
               b0 = 1;
            } else if (this.charFocus != null) {
               b0 = 2;
            }

            if (myvector.size() == 0 && myvector1.size() == 0) {
               this.stopUseChargeSkill();
            }

            if (this.me && !this.isSelectingSkillUseAlone() && !this.hasSendAttack) {
               Service.gI().sendPlayerAttack(myvector, myvector1, b0);
               this.hasSendAttack = true;
               return;
            }
         }
      } else {
         SkillPaint skillpaint1 = this.skillPaintRandomPaint;
         if (this.dart != null) {
            skillpaint1 = this.dart.skillPaint;
         }

         if (skillpaint1 != null) {
            if (this.attMobs != null) {
               this.effPaints = new EffectPaint[this.attMobs.length];

               for (int k = 0; k < this.attMobs.length; k++) {
                  this.effPaints[k] = new EffectPaint();
                  this.effPaints[k].effCharPaint = GameScr.efs[skillpaint1.effectHappenOnMob - 1];
                  this.effPaints[k].eMob = this.attMobs[k];
               }

               this.attMobs = null;
               return;
            }

            if (this.attChars != null) {
               this.effPaints = new EffectPaint[this.attChars.length];

               for (int j = 0; j < this.attChars.length; j++) {
                  this.effPaints[j] = new EffectPaint();
                  this.effPaints[j].effCharPaint = GameScr.efs[skillpaint1.effectHappenOnMob - 1];
                  this.effPaints[j].eChar = this.attChars[j];
               }

               this.attChars = null;
            }
         }
      }
   }

   public void updateCharStand() {
      this.unusedMoveFlag = false;
      this.unusedStandFlag = false;
      this.cvx = 0;
      this.cvy = 0;
      this.cp1++;
      if (this.cp1 > 30) {
         this.cp1 = 0;
      }

      if (this.cp1 % 15 < 5) {
         this.cf = 0;
      } else {
         this.cf = 1;
      }

      this.updateCharInBridge();
      if (!this.me) {
         this.cp3++;
         if (this.cp3 > 50) {
            this.cp3 = 0;
            this.currentMovePoint = null;
         }
      }

      this.updateSuperEff();
      if (this.me && GameScr.vCharInMap.size() != 0 && TileMap.mapID == 50) {
         Char c0;
         if (!(c0 = (Char)GameScr.vCharInMap.elementAt(0)).changePos) {
            if (c0.statusMe != 2) {
               c0.moveTo(this.cx - 45, this.cy, 0);
            }

            System.currentTimeMillis();
            if (Res.abs(this.cx - 45 - c0.cx) <= 10) {
               c0.changePos = true;
            }
         } else {
            if (c0.statusMe != 2) {
               c0.moveTo(this.cx + 45, this.cy, 0);
            }

            System.currentTimeMillis();
            if (Res.abs(this.cx + 45 - c0.cx) <= 10) {
               c0.changePos = false;
            }
         }

         if (GameCanvas.gameTick % 100 == 0) {
            c0.addInfo("Cắc cùm cum");
         }
      }
   }

   public final void setResetPoint(int x, int y) {
      InfoDlg.hide();
      Res.outz("REST POINT x= " + x + " y= " + y);
      this.currentMovePoint = null;
      if (this.cy - y == 0) {
         this.cx = x;
         ischangingMap = false;
         isLockKey = false;
      } else {
         this.statusMe = 16;
         this.cp2 = x;
         this.cp3 = y;
         this.cp1 = 0;
         myCharz().cxSend = x;
         myCharz().cySend = y;
      }
   }

   public final void removeEffChar(int type, int id) {
      if (type == -1) {
         this.vEff.removeAllElements();
      } else if (this.getEffById(id) != null) {
         this.vEff.removeElement(this.getEffById(id));
      }
   }

   public final void setDieTo(short dieX, short dieY) {
      this.wdx = dieX;
      this.wdy = dieY;
   }

   public final void stopUseChargeSkill() {
      this.isFlyAndCharge = false;
      this.isStandAndCharge = false;
      this.isUseSkillAfterCharge = false;
      this.isCreateDark = false;
      if (this.me && this.statusMe != 14 && this.statusMe != 5) {
         this.isLockMove = false;
      }

      GameScr.gI().auto = 0;
   }

   public void setMountIsStart() {
      if (this.me) {
         boolean flag = false;
         short short1 = -1;
         Item[] aitem = this.arrItemBody;

         for (int i = 0; i < aitem.length; i++) {
            if (aitem[i] != null && (aitem[i].template.type == 24 || aitem[i].template.type == 23)) {
               if (aitem[i].template.part >= 0) {
                  short1 = (short)(idNewMount + aitem[i].template.part);
               } else {
                  short1 = aitem[i].template.id;
               }

               flag = true;
               break;
            }
         }

         this.isMountVip = false;
         this.isSpeacialMount = false;
         this.isEventMount = false;
         this.idMount = -1;
         if (short1 == 349 || short1 == 350 || short1 == 351) {
            this.isMountVip = true;
         } else if (short1 == 396) {
            this.isEventMount = true;
         } else if (short1 == 532) {
            this.isSpeacialMount = true;
         } else if (short1 >= idNewMount) {
            this.idMount = short1;
         }

         this.isHaveMount = flag;
         if (TileMap.isVoDaiMap()) {
            this.isHaveMount = false;
         }
      }

      if (this.isHaveMount) {
         if (this.ySd - this.cy <= 20) {
            this.mountStartX = this.cx;
         }

         if (this.mountDistance < 100) {
            this.mountDistance = Res.abs(this.mountStartX - this.cx);
         }

         if (this.mountDistance >= 70 && this.ySd - this.cy > 30 && !this.isStartMount && !this.isEndMount) {
            int j = this.cgender;
            int k = this.cdir;
            int l = this.charID;
            this.transMount = k;
            this.mountGender = j;
            this.speedMount = 30;
            if (this.transMount < 0) {
               this.transMount = 0;
               this.xMount = GameScr.cmx + GameCanvas.w + 50;
               this.dxMount = -19;
            } else if (this.transMount == 1) {
               this.transMount = 2;
               this.xMount = GameScr.cmx - 100;
               this.dxMount = -33;
            }

            this.dyMount = -17;
            this.yMount = this.cy;
            this.frameMount = 0;
            this.frameNewMount = 0;
            this.isMount = false;
            this.isEndMount = false;
            this.isStartMount = true;
         }
      }
   }

   public final void addInfo(String info) {
      nro.ManagerHook.onChat(this, info);
      if (nro.hook.ui.ChatFilter.hides(info)) {
         return; // Control Manager: ads and other mods' tagged auto chat hidden (MOD DP 250)
      }

      if (this.chatInfo == null) {
         this.chatInfo = new Info();
      }

      this.chatInfo.addInfo(info, 0, (Char)null, false);
   }

   public void updateSkillPaint() {
      if (this.me && this.statusMe == 10 && this.cf == 8 && this.ty > 20 && GameCanvas.gameTick % 20 == 0) {
         SoundMn.gI();
      }

      if (this.skillPaint != null && this.skillInfoPaint() != null && this.indexSkill < this.skillInfoPaint().length) {
         boolean flag;
         label82: {
            if (this.skillPaint != null) {
               if (this.skillPaint.id >= 0 && this.skillPaint.id <= 6) {
                  flag = true;
                  break label82;
               }

               if (this.skillPaint.id >= 14 && this.skillPaint.id <= 20) {
                  flag = true;
                  break label82;
               }

               if (this.skillPaint.id >= 28 && this.skillPaint.id <= 34) {
                  flag = true;
                  break label82;
               }

               if (this.skillPaint.id >= 63 && this.skillPaint.id <= 69) {
                  flag = true;
                  break label82;
               }
            }

            flag = false;
         }

         if (flag && (this.me || !this.me && this.cx >= GameScr.cmx && this.cx <= GameScr.cmx + GameCanvas.w) && GameCanvas.gameTick % 5 == 0) {
            if (this.cf == 9 || this.cf == 10 || this.cf == 11) {
               SoundMn.gI();
               return;
            }

            SoundMn.gI();
         }
      }
   }

   public final int getX() {
      return this.cx;
   }

   public void updateEffect() {
      if (this.effPaints != null) {
         for (int i = 0; i < this.effPaints.length; i++) {
            if (this.effPaints[i] != null) {
               if (this.effPaints[i].eMob != null) {
                  if (!this.effPaints[i].isFly) {
                     this.effPaints[i].eMob.setInjure();
                     this.effPaints[i].eMob.injureBy = this;
                     if (this.me) {
                        myCharz();
                        myCharz();
                        boolean flag = true;
                        new Random().nextInt(11);
                     }

                     int j = this.effPaints[i].eMob.h >> 1;
                     if (this.effPaints[i].eMob.isBigBoss()) {
                        j = this.effPaints[i].eMob.getY() + 20;
                     }

                     GameScr.startSplash(this.effPaints[i].eMob.x, this.effPaints[i].eMob.y - j, this.cdir);
                     this.effPaints[i].isFly = true;
                  }
               } else if (this.effPaints[i].eChar != null && !this.effPaints[i].isFly) {
                  if (this.effPaints[i].eChar.charID >= 0) {
                     this.effPaints[i].eChar.doInjure();
                  }

                  GameScr.startSplash(this.effPaints[i].eChar.cx, this.effPaints[i].eChar.cy - (this.effPaints[i].eChar.ch >> 1), this.cdir);
                  this.effPaints[i].isFly = true;
               }

               this.effPaints[i].index++;
               if (this.effPaints[i].index >= this.effPaints[i].effCharPaint.arrEfInfo.length) {
                  this.effPaints[i] = null;
               }
            }
         }
      }

      if (this.indexEffTask >= 0 && this.effTask != null && GameCanvas.gameTick % 2 == 0) {
         this.indexEffTask++;
         if (this.indexEffTask >= this.effTask.arrEfInfo.length) {
            this.indexEffTask = -1;
            this.effTask = null;
         }
      }
   }

   public final Skill getSkill(SkillTemplate skillTemplate) {
      for (int i = 0; i < this.vSkill.size(); i++) {
         if (((Skill)this.vSkill.elementAt(i)).template.id == skillTemplate.id) {
            return (Skill)this.vSkill.elementAt(i);
         }
      }

      return null;
   }

   public static boolean isLang() {
      return TileMap.mapID == 1
         || TileMap.mapID == 27
         || TileMap.mapID == 72
         || TileMap.mapID == 10
         || TileMap.mapID == 17
         || TileMap.mapID == 22
         || TileMap.mapID == 32
         || TileMap.mapID == 38
         || TileMap.mapID == 43
         || TileMap.mapID == 48;
   }

   public final void setPartOld() {
      this.savedHead = this.head;
      this.savedBody = this.body;
      this.savedLeg = this.leg;
      this.savedBag = this.bag;
   }

   public final boolean isAttacPlayerStatus() {
      return this.cTypePk == 4 || this.cTypePk == 3;
   }

   public static Char myCharz() {
      if (myChar == null) {
         (myChar = new Char()).me = true;
         myChar.cmtoChar = true;
      }

      return myChar;
   }

   public static void clearTask() {
      myCharz().taskMaint = null;

      for (int i = 0; i < myCharz().arrItemBag.length; i++) {
         if (myCharz().arrItemBag[i] != null && myCharz().arrItemBag[i].template.type == 8) {
            myCharz().arrItemBag[i] = null;
         }
      }

      Npc.clearEffTask();
   }

   public void paintEffBehind(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < this.vEff.size(); i++) {
            Effect effect;
            if ((effect = (Effect)this.vEff.elementAt(i)).layer == 0) {
               boolean flag = true;
               if (effect.isStand == 0) {
                  if (this.statusMe != 1 && this.statusMe != 6) {
                     flag = false;
                  } else {
                     flag = true;
                  }
               }

               if (flag) {
                  effect.paint(g);
               }
            }
         }
      }
   }

   public void checkNameOverlap() {
      if (GameCanvas.gameTick % 20 == 0 && this.charID >= 0) {
         this.canPaintName = true;

         for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
            Char c0 = null;

            try {
               c0 = (Char)GameScr.vCharInMap.elementAt(i);
            } catch (Exception exception1) {
            }

            if (c0 != null
               && !c0.equals(this)
               && (c0.cy == this.cy && Res.abs(c0.cx - this.cx) < 35 || this.cy - c0.cy < 32 && this.cy - c0.cy > 0 && Res.abs(c0.cx - this.cx) < 24)) {
               this.canPaintName = false;
            }
         }

         for (int j = 0; j < GameScr.vNpc.size(); j++) {
            Npc npc = null;

            try {
               npc = (Npc)GameScr.vNpc.elementAt(j);
            } catch (Exception exception) {
            }

            if (npc != null && npc.cy == this.cy && Res.abs(npc.cx - this.cx) < 24) {
               this.canPaintName = false;
            }
         }
      }
   }

   public void startFly() {
      this.cyStartFall = this.cy;
      this.cp1 = 0;
      this.cp2 = 0;
      this.statusMe = 10;
      this.cvx = this.cdir << 2;
      this.cvy = 0;
      this.cy = TileMap.tileYofPixel(this.cy) + 12;
      if (this.me
         && (this.cx - this.cxSend != 0 || this.cy - this.cySend != 0)
         && (Res.abs(myCharz().cx - myCharz().cxSend) > 96 || Res.abs(myCharz().cy - myCharz().cySend) > 24)) {
         Service.gI().charMove();
      }
   }

   public static void loadMobTemplate50() {
      if (Mob.arrMobTemplate[50].data == null) {
         Mob.arrMobTemplate[50].data = new EffectData();
         String s = "/Mob/50";
         if ("".getClass().getResourceAsStream(s) != null) {
            Mob.arrMobTemplate[50].data.readData(s + "/data");
            Mob.arrMobTemplate[50].data.img = mSystem.load(s + "/img.png");
         } else {
            Service.gI().requestModTemplate(50);
         }

         Mob.lastMob.addElement("50");
      }
   }

   public final void paintBag(mGraphics g, short[] id, int x, int y, int dir, boolean isPaintChar) {
      byte b0 = 0;
      byte b1 = 0;
      if (this.statusMe == 6) {
         b0 = 8;
         b1 = 17;
      }

      if (this.statusMe == 1) {
         if (this.cp1 % 15 < 5) {
            b0 = 8;
            b1 = 17;
         } else {
            b0 = 8;
            b1 = 18;
         }
      }

      if (this.statusMe == 2) {
         if (this.cf <= 3) {
            b0 = 7;
            b1 = 17;
         } else {
            b0 = 7;
            b1 = 18;
         }
      }

      if (this.statusMe == 3 || this.statusMe == 9) {
         b0 = 5;
         b1 = 20;
      }

      if (this.statusMe == 4) {
         if (this.cf == 8) {
            b0 = 5;
            b1 = 16;
         } else {
            b0 = 5;
            b1 = 20;
         }
      }

      if (this.statusMe == 10) {
         if (this.cf == 8) {
            b0 = 0;
            b1 = 23;
         } else {
            b0 = 5;
            b1 = 22;
         }
      }

      if (this.isInjure > 0) {
         b0 = 5;
         b1 = 18;
      }

      if (this.skillPaint != null && this.skillInfoPaint() != null && this.indexSkill < this.skillInfoPaint().length) {
         b0 = -1;
         b1 = 17;
      }

      this.fBag++;
      if (this.fBag > 10000) {
         this.fBag = 0;
      }

      byte b2 = (byte)(this.fBag / 4 % id.length);
      if (!isPaintChar) {
         if (id.length == 2) {
            b2 = 1;
         }

         if (id.length == 3) {
            if (id[2] >= 0) {
               b2 = 2;
               if (GameCanvas.gameTick % 10 > 5) {
                  b2 = 1;
               }
            } else {
               b2 = 1;
            }
         }
      } else if (id.length > 1 && (b2 == 0 || b2 == 1) && this.statusMe != 1 && this.statusMe != 6) {
         this.fBag = 0;
         b2 = 0;
         if (GameCanvas.gameTick % 10 > 5) {
            b2 = 1;
         }
      }

      SmallImage.drawSmallImage(g, id[b2], x + (dir == 1 ? -b0 : b0), y - b1, dir == 1 ? 0 : 2, StaticObj.VCENTER_HCENTER);
   }

   public final void paintCharWithSkill(mGraphics g) {
      this.ty = 0;
      SkillInfoPaint[] askillinfopaint = this.skillInfoPaint();
      this.cf = askillinfopaint[this.indexSkill].status;
      this.paintCharWithoutSkill(g);
      if (this.cdir == 1) {
         if (this.eff0 != null) {
            if (this.dx0 == 0) {
               this.dx0 = askillinfopaint[this.indexSkill].e0dx;
            }

            if (this.dy0 == 0) {
               this.dy0 = askillinfopaint[this.indexSkill].e0dy;
            }

            SmallImage.drawSmallImage(
               g,
               this.eff0.arrEfInfo[this.i0].idImg,
               this.cx + this.dx0 + this.eff0.arrEfInfo[this.i0].dx,
               this.cy + this.dy0 + this.eff0.arrEfInfo[this.i0].dy,
               0,
               3
            );
            this.i0++;
            if (this.i0 >= this.eff0.arrEfInfo.length) {
               this.eff0 = null;
               this.i0 = this.dx0 = this.dy0 = 0;
            }
         }

         if (this.eff1 != null) {
            if (this.dx1 == 0) {
               this.dx1 = askillinfopaint[this.indexSkill].e1dx;
            }

            if (this.dy1 == 0) {
               this.dy1 = askillinfopaint[this.indexSkill].e1dy;
            }

            SmallImage.drawSmallImage(
               g,
               this.eff1.arrEfInfo[this.i1].idImg,
               this.cx + this.dx1 + this.eff1.arrEfInfo[this.i1].dx,
               this.cy + this.dy1 + this.eff1.arrEfInfo[this.i1].dy,
               0,
               3
            );
            this.i1++;
            if (this.i1 >= this.eff1.arrEfInfo.length) {
               this.eff1 = null;
               this.i1 = this.dx1 = this.dy1 = 0;
            }
         }

         if (this.eff2 != null) {
            if (this.dx2 == 0) {
               this.dx2 = askillinfopaint[this.indexSkill].e2dx;
            }

            if (this.dy2 == 0) {
               this.dy2 = askillinfopaint[this.indexSkill].e2dy;
            }

            SmallImage.drawSmallImage(
               g,
               this.eff2.arrEfInfo[this.i2].idImg,
               this.cx + this.dx2 + this.eff2.arrEfInfo[this.i2].dx,
               this.cy + this.dy2 + this.eff2.arrEfInfo[this.i2].dy,
               0,
               3
            );
            this.i2++;
            if (this.i2 >= this.eff2.arrEfInfo.length) {
               this.eff2 = null;
               this.i2 = this.dx2 = this.dy2 = 0;
            }
         }
      } else {
         if (this.eff0 != null) {
            if (this.dx0 == 0) {
               this.dx0 = askillinfopaint[this.indexSkill].e0dx;
            }

            if (this.dy0 == 0) {
               this.dy0 = askillinfopaint[this.indexSkill].e0dy;
            }

            SmallImage.drawSmallImage(
               g,
               this.eff0.arrEfInfo[this.i0].idImg,
               this.cx - this.dx0 - this.eff0.arrEfInfo[this.i0].dx,
               this.cy + this.dy0 + this.eff0.arrEfInfo[this.i0].dy,
               2,
               3
            );
            this.i0++;
            if (this.i0 >= this.eff0.arrEfInfo.length) {
               this.eff0 = null;
               this.i0 = 0;
               this.dx0 = 0;
               this.dy0 = 0;
            }
         }

         if (this.eff1 != null) {
            if (this.dx1 == 0) {
               this.dx1 = askillinfopaint[this.indexSkill].e1dx;
            }

            if (this.dy1 == 0) {
               this.dy1 = askillinfopaint[this.indexSkill].e1dy;
            }

            SmallImage.drawSmallImage(
               g,
               this.eff1.arrEfInfo[this.i1].idImg,
               this.cx - this.dx1 - this.eff1.arrEfInfo[this.i1].dx,
               this.cy + this.dy1 + this.eff1.arrEfInfo[this.i1].dy,
               2,
               3
            );
            this.i1++;
            if (this.i1 >= this.eff1.arrEfInfo.length) {
               this.eff1 = null;
               this.i1 = 0;
               this.dx1 = 0;
               this.dy1 = 0;
            }
         }

         if (this.eff2 != null) {
            if (this.dx2 == 0) {
               this.dx2 = askillinfopaint[this.indexSkill].e2dx;
            }

            if (this.dy2 == 0) {
               this.dy2 = askillinfopaint[this.indexSkill].e2dy;
            }

            SmallImage.drawSmallImage(
               g,
               this.eff2.arrEfInfo[this.i2].idImg,
               this.cx - this.dx2 - this.eff2.arrEfInfo[this.i2].dx,
               this.cy + this.dy2 + this.eff2.arrEfInfo[this.i2].dy,
               2,
               3
            );
            this.i2++;
            if (this.i2 >= this.eff2.arrEfInfo.length) {
               this.eff2 = null;
               this.i2 = 0;
               this.dx2 = 0;
               this.dy2 = 0;
            }
         }
      }

      this.indexSkill++;
   }

   public final void doInjure() {
      GameScr.gI().isInjureHp = true;
      GameScr.gI().twHp = 0L;
      GameScr.gI().isInjureMp = true;
      GameScr.gI().twMp = 0L;
      this.isInjure = 6;
      ServerEffect.addServerEffect(8, this, 1);
      this.isDelayHPShow = true;
      this.delayHPShowTick = 0;
   }

   public void performEndMovePointCommand() {
      if (this.endMovePointCommand != null) {
         Command command = this.endMovePointCommand;
         this.endMovePointCommand = null;
         command.performAction();
      }
   }

   public final int getH() {
      return 32;
   }

   public static Char myPetz() {
      if (myPet == null) {
         (myPet = new Char()).me = false;
      }

      return myPet;
   }

   public void updateCharAutoJump() {
      this.isFreez = false;
      if (this.isCharge) {
         this.isCharge = false;
         SoundMn.gI();
         Service.gI().skill_not_focus((byte)3);
      }

      this.cx = this.cx + this.cvx * this.cdir;
      this.cy = this.cy + this.cvyJump;
      this.cvyJump++;
      if (this.cp1 == 0) {
         this.cf = 7;
      } else {
         this.cf = 23;
      }

      if (this.cvyJump == -3) {
         this.cf = 8;
      } else if (this.cvyJump == -2) {
         this.cf = 9;
      } else if (this.cvyJump == -1) {
         this.cf = 10;
      } else if (this.cvyJump == 0) {
         this.cf = 11;
      }

      if (this.cvyJump == 0) {
         this.statusMe = 6;
         this.cp3 = 0;
         ((MovePoint)this.vMovePoints.firstElement()).status = 4;
         this.cp1 = 0;
         this.cvy = 1;
      }
   }
}
