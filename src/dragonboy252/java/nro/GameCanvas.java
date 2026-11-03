package nro;

import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import nro.effect.BackgroudEffect;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.Effect2;
import nro.effect.FireWorkEff;
import nro.gfx.Small;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.Position;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoUpPotential;
import nro.mod.auto.CustomBackground;
import nro.mod.auto.ReduceGraphics;
import nro.model.Char;
import nro.model.ClanMessage;
import nro.model.Item;
import nro.model.ItemMap;
import nro.net.Controller;
import nro.net.Service;
import nro.net.Session_ME;
import nro.screen.CrackBallScr;
import nro.screen.CreateCharScr;
import nro.screen.GameScr;
import nro.screen.LoginScr;
import nro.screen.RegisterScreen;
import nro.screen.SelectCharScr;
import nro.screen.ServerListScreen;
import nro.screen.ServerScr;
import nro.screen.SplashScr;
import nro.screen.mScreen;
import nro.ui.ChatPopup;
import nro.ui.ChatTextField;
import nro.ui.Command;
import nro.ui.Dialog;
import nro.ui.Hint;
import nro.ui.IActionListener;
import nro.ui.InfoDlg;
import nro.ui.InputDlg;
import nro.ui.Menu;
import nro.ui.MsgDlg;
import nro.ui.Paint;
import nro.ui.Panel;
import nro.ui.PopUp;
import nro.util.MyHashTable;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.Rms;
import nro.util.StaticObj;
import nro.util.mResources;
import nro.util.mSystem;

public final class GameCanvas extends TCanvas implements IActionListener {
   public static boolean lowGraphic = false;
   public static long timeNow = 0L;
   public static boolean isMoveNumberPad = true;
   public static boolean isTouch = false;
   public static boolean[] keyPressed = new boolean[15];
   public static boolean[] keyReleased = new boolean[15];
   public static boolean[] keyHold = new boolean[15];
   public static Position[] arrPos = new Position[4];
   public static int w;
   public static int curPos = 0;
   public static int h;
   public static Image[] imgBlue = new Image[7];
   public static Image[] imgViolet = new Image[7];
   public static Menu menu;
   public static MyHashTable hashCharBanner = new MyHashTable("");
   public static Panel panel;
   public static MyVector vRunText = new MyVector("");
   public static int loadMapStep = -1;
   public static int runTextSpeed = -1;
   public static int hw;
   public static Image[] imgBorder = new Image[3];
   public static Image[] imgSunSpec = new Image[3];
   public static int hh;
   public static int typeBg = -1;
   public static int[] yb = new int[5];
   public static int nBg = 0;
   public static boolean isTouchControl;
   public static boolean isTouchControlSmallScreen;
   public static MsgDlg msgdlg;
   public static int[] bgRainTypes = new int[]{1, 4, 11};
   public static long lastTimePress = 0L;
   public static GameCanvas instance;
   public static Paint paintz;
   public static int updateCounter = 0;
   public static int xThongBaoTranslate = w - 60;
   public static Image[][] imgDust;
   public static MyVector vDebugText = new MyVector("");
   public static boolean isNewPointerPress = false;
   public static boolean isPlaySound = true;
   public static int timeLoading = 15;
   public static Image imgShuriken;
   public static MyVector debugUpdate;
   public static MyVector debugPaint;
   public static MyVector debugSession;
   public static Image img18;
   public static ServerListScreen serverScreen;
   public static ServerScr serverScr;
   public static LoginScr loginScr;
   public static SelectCharScr selectCharScr;
   public static int fps;
   public static int[] colorBotton;
   public static int[] moveXSpeed;
   public static int gameTick;
   public static boolean isBoltEff;
   public static Image[] imgBG;
   public static int[] wsX;
   public static int py;
   public static boolean isEff1;
   public static int[] moveX;
   public static int[] bgH;
   public static int sunY;
   public static boolean isPointerMove;
   public static boolean isLoading;
   public static boolean boltActive;
   public static int skyColor;
   public static boolean isPointerDown;
   public static int[] bgW;
   public static int[] layerSpeed;
   public static boolean paintBG;
   public static Dialog currentDialog;
   public static int[] colorTop;
   public static long lastLoadingCountdownTime;
   public static boolean isPointerJustRelease;
   public static long timeTickEff2;
   public static int frameCount;
   public static long loadMapStepTime;
   public static int px;
   public static boolean isPointerSelect;
   public static boolean isEff2;
   public static int tBolt;
   public static long timeTickEff1;
   public static int[] cloudX;
   public static Panel panel2;
   public static Image[] imgWS;
   public static int pxLast;
   public static boolean isPointerClick;
   public static int[] cloudY;
   public static long lastFpsTime;
   public static Image tam;
   public static int keyAsciiPress;
   public static Image imgSun2;
   public static int sunY2;
   public static int timeOpenKeyBoard;
   public static boolean isBgLoaded;
   public static Image imgCaycot;
   public static boolean isShowImg18;
   public static int shurikenTick;
   public static int pyFirst;
   public static int transY;
   public static int sunX;
   public static Image imgSun;
   public static int pyLast;
   public static boolean isFocusPanel2;
   public static int sunX2;
   public static int pxFirst;
   public static RegisterScreen registerScr;
   public static int taskTick;
   public static String thongBaoTest;
   public static mScreen currentScreen;
   public mGraphics g = new mGraphics();
   public long timefps = System.currentTimeMillis() + 1000L;
   public long updateCounter2ResetTime = System.currentTimeMillis() + 1000L;
   public int debugLineHeight = 12;
   public int[] dustX;
   public int[] dustY;
   public int[] dustState;
   public int tickWaitThongBao;
   public boolean isResetToLoginScr;

   public static void loadWaterSplash() {
      if (!lowGraphic) {
         imgWS = new Image[3];

         for (int i = 0; i < 3; i++) {
            imgWS[i] = mSystem.load("/e/w" + i + ".png");
         }

         (wsX = new int[2])[0] = wsX[1] = -1;
      }
   }

   public final void perform(int idAction, Object p) {
      switch (idAction) {
         case 999:
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 8881:
            String s = (String)p;

            try {
               TaiptMidlet.instance.platformRequest(s);
            } catch (Exception exception3) {
               exception3.printStackTrace();
            }

            currentDialog = null;
            return;
         case 8882:
            InfoDlg.hide();
            currentDialog = null;
            ServerListScreen.isAutoConect = false;
            return;
         case 8884:
            currentDialog = null;
            InfoDlg.hide();
            if (serverScr == null) {
               serverScr = new ServerScr();
            }

            serverScr.switchToMe();
            return;
         case 8885:
            TaiptMidlet.instance.exit();
            return;
         case 8886:
            currentDialog = null;
            InfoDlg.hide();
            String s1 = (String)p;
            Service.gI().addFriend(s1);
            return;
         case 8887:
            currentDialog = null;
            InfoDlg.hide();
            idAction = (Integer)p;
            Service.gI().addPartyAccept(idAction);
            return;
         case 8888:
            idAction = (Integer)p;
            Service.gI().addPartyCancel(idAction);
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 8889:
            String s2 = (String)p;
            currentDialog = null;
            InfoDlg.hide();
            Service.gI().acceptPleaseParty(s2);
            return;
         case 9000:
            currentDialog = null;
            InfoDlg.hide();
            SplashScr.imgLogo = null;
            SmallImage.loadBigRMS();
            System.gc();
            ServerListScreen.bigOk = true;
            ServerListScreen.loadScreen = true;
            GameScr.gI().loadGameScr();
            if (currentScreen != loginScr) {
               serverScreen.show();
               return;
            }
            break;
         case 9999:
            currentDialog = null;
            InfoDlg.hide();
            connect();
            Service.gI().setClientType();
            loginScr.doLogin();
            return;
         case 10000:
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 10001:
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 20000:
            TaiptMidlet.instance.exit();
            return;
         case 88810:
            idAction = (Integer)p;
            currentDialog = null;
            InfoDlg.hide();
            Service.gI().acceptInviteTrade(idAction);
            return;
         case 88811:
            currentDialog = null;
            InfoDlg.hide();
            Service.gI().cancelInviteTrade();
            return;
         case 88814:
            Item[] aitem = (Item[])p;
            currentDialog = null;
            InfoDlg.hide();
            Service.gI().crystalCollectLock(aitem);
            return;
         case 88815:
            return;
         case 88817:
            ChatPopup.addChatPopup("", 1, Char.myCharz().npcFocus);
            Service.gI().menu(Char.myCharz().npcFocus.template.npcTemplateId, menu.menuSelectedItem, 0);
            return;
         case 88818:
            int short2 = (Short)p;
            Service.gI().textBoxId((short)short2, ((InputDlg)null).tfInput.getText());
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 88819:
            int short1 = (Short)p;
            Service.gI().menuId((short)short1);
            return;
         case 88820:
            String[] astring = (String[])p;
            if (Char.myCharz().npcFocus == null) {
               return;
            }

            Integer integer = new Integer(menu.menuSelectedItem);
            if (astring.length <= 1) {
               ChatPopup.addChatPopup("", 1, Char.myCharz().npcFocus);
               Service.gI().menu(Char.myCharz().npcFocus.template.npcTemplateId, integer, 0);
               return;
            }

            MyVector myvector = new MyVector("vSub");

            for (int k = 0; k < astring.length - 1; k++) {
               myvector.addElement(new Command(astring[k + 1], instance, 88821, integer));
            }

            menu.startAt(myvector);
            return;
         case 88821:
            int i = (Integer)p;
            ChatPopup.addChatPopup("", 1, Char.myCharz().npcFocus);
            Service.gI().menu(Char.myCharz().npcFocus.template.npcTemplateId, i, menu.menuSelectedItem);
            return;
         case 88822:
            ChatPopup.addChatPopup("", 1, Char.myCharz().npcFocus);
            Service.gI().menu(Char.myCharz().npcFocus.template.npcTemplateId, menu.menuSelectedItem, 0);
            return;
         case 88823:
            startOKDlg(mResources.smsSentWaitConfirm);
            return;
         case 88824:
            startOKDlg(mResources.cannotSendSmsCheckMoney);
            return;
         case 88825:
            startCancelDlg(mResources.sendMsgSuccess);
            return;
         case 88826:
            startCancelDlg(mResources.cannotSendMsg);
            return;
         case 88827:
            startOKDlg(mResources.sendGuessMsgSuccess);
            return;
         case 88828:
            startOKDlg(mResources.sendMsgFail);
            return;
         case 88829:
            String s3;
            if ((s3 = ((InputDlg)null).tfInput.getText()).equals("")) {
               return;
            }

            Service.gI().changeName(s3, (Integer)p);
            InfoDlg.showWait();
            return;
         case 88836:
            ((InputDlg)null).tfInput.setMaxTextLenght(6);
            ((InputDlg)null).show(mResources.inputProtectPass, new Command(mResources.ACCEPT, instance, 888361, null), 1);
            return;
         case 88837:
            String s4 = ((InputDlg)null).tfInput.getText();
            currentDialog = null;
            InfoDlg.hide();

            try {
               Service.gI().openLockAccProtect(Integer.parseInt(s4.trim()));
               return;
            } catch (Exception exception2) {
               return;
            }
         case 88839:
            String s5 = ((InputDlg)null).tfInput.getText();
            currentDialog = null;
            InfoDlg.hide();
            if (s5.length() >= 6 && !s5.equals("")) {
               try {
                  Object object = null;
                  boolean flag = true;
                  int j = 888391;
                  String s8 = mResources.confirmCancelProtect;
                  msgdlg.setInfo(
                     s8,
                     new Command(mResources.YES, instance, 888391, s5),
                     new Command("", instance, 888391, s5),
                     new Command(mResources.NO, instance, 8882, null)
                  );
                  msgdlg.show();
                  return;
               } catch (Exception exception1) {
                  startOKDlg(mResources.ALERT_PRIVATE_PASS_2);
                  return;
               }
            }

            startOKDlg(mResources.ALERT_PRIVATE_PASS_1);
            return;
         case 100001:
            Service.gI().getFlag((byte)0, (byte)-1);
            InfoDlg.showWait();
            return;
         case 100002:
            if (loginScr == null) {
               loginScr = new LoginScr();
            }

            LoginScr.backToRegister();
            return;
         case 100003:
            return;
         case 100004:
            return;
         case 100005:
            if (Char.myCharz().statusMe == 14) {
               startOKDlg(mResources.can_not_do_when_die);
               return;
            }

            Service.gI().openUIZone();
            return;
         case 100006:
            mSystem.onDisconnected(true);
            return;
         case 100016:
            ServerListScreen.setIpSelect(17, false);
            resetToLoginScr();
            ServerListScreen.waitToLogin = true;
            currentDialog = null;
            InfoDlg.hide();
            break;
         case 101024:
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 101025:
            currentDialog = null;
            InfoDlg.hide();
            if (ServerListScreen.loadScreen) {
               serverScreen.switchToMe();
               return;
            }

            serverScreen.show2();
            return;
         case 101026:
            mSystem.onDisconnected(true);
            return;
         case 888361:
            String s6 = ((InputDlg)null).tfInput.getText();
            currentDialog = null;
            InfoDlg.hide();
            if (s6.length() >= 6 && !s6.equals("")) {
               try {
                  Service.gI().activeAccProtect(Integer.parseInt(s6));
                  return;
               } catch (Exception exception) {
                  startOKDlg(mResources.ALERT_PRIVATE_PASS_2);
                  return;
               }
            }

            startOKDlg(mResources.ALERT_PRIVATE_PASS_1);
            return;
         case 888391:
            String s7 = (String)p;
            currentDialog = null;
            InfoDlg.hide();
            Service.gI().clearAccProtect(Integer.parseInt(s7));
            return;
         case 888392:
            Service.gI().menu(4, menu.menuSelectedItem, 0);
            return;
         case 888393:
            loginScr.doLogin();
            return;
         case 888394:
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 888395:
            if (!currentScreen.equals(SplashScr.instance) && !currentScreen.equals(serverScreen)) {
               loginScr.switchToMe();
            } else {
               serverScreen.switchToMe();
            }

            currentDialog = null;
            InfoDlg.hide();
            return;
         case 888396:
            currentDialog = null;
            InfoDlg.hide();
            return;
         case 888397:
            currentDialog = null;
            InfoDlg.hide();
            return;
      }
   }

   public static void paintBGGameScr(mGraphics graphics) {
      if (TaiptMod.backgroundMode == 0 && CustomBackground.bgImage != null) {
         CustomBackground.paint(graphics);
      } else if (ReduceGraphics.enabled) {
         if (!ReduceGraphics.paintCustomBackground(graphics)) { // xdh keeps the player's bgcolor (FEATURES.md X28)
            graphics.setColor(6316128);
            graphics.fillRect(0, 0, w, h);
         }
      } else if (!ReduceGraphics.paintCustomBackground(graphics)) {
         if (!paintBG) {
            graphics.setColor(0);
            graphics.fillRect(0, 0, w, h);
         }

         if (!Char.isLoadingMap) {
            int i = GameScr.gW;
            graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
            graphics.setColor(0);
            graphics.fillRect(0, 0, w, h);

            try {
               if (isBgLoaded && !lowGraphic) {
                  if (currentScreen == GameScr.gI()) {
                     if (TileMap.mapID != 172
                        && (
                           TileMap.mapID == 137
                              || TileMap.mapID == 115
                              || TileMap.mapID == 117
                              || TileMap.mapID == 118
                              || TileMap.mapID == 120
                              || TileMap.isMapDouble
                        )) {
                        graphics.setColor(0);
                        graphics.fillRect(0, 0, w, h);
                        return;
                     }

                     if (TileMap.mapID == 138) {
                        graphics.setColor(6776679);
                        graphics.fillRect(0, 0, w, h);
                        return;
                     }
                  }

                  if (typeBg == 0) {
                     paintBackgroundtLayer(graphics, 4, 6, colorTop[3], colorBotton[3]);
                     paintBackgroundtLayer(graphics, 3, 4, -1, colorBotton[2]);
                     paintBackgroundtLayer(graphics, 2, 3, -1, colorBotton[1]);
                     paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                     return;
                  }

                  if (typeBg == 1) {
                     paintBackgroundtLayer(graphics, 4, 6, -1, -1);
                     paintBackgroundtLayer(graphics, 3, 3, -1, -1);
                     fillRect(graphics, colorTop[2], 0, -(GameScr.cmy >> 5), i, yb[2], 5);
                     fillRect(graphics, colorBotton[2], 0, yb[2] + bgH[2] - (GameScr.cmy >> 3), i, 70, 3);
                     paintBackgroundtLayer(graphics, 2, 2, -1, -1);
                     paintBackgroundtLayer(graphics, 1, 1, -1, colorBotton[0]);
                     return;
                  }

                  if (typeBg == 2) {
                     paintBackgroundtLayer(graphics, 5, 10, colorTop[4], colorBotton[4]);
                     paintBackgroundtLayer(graphics, 4, 8, -1, colorTop[2]);
                     paintBackgroundtLayer(graphics, 3, 5, -1, colorBotton[2]);
                     paintBackgroundtLayer(graphics, 2, 2, -1, colorBotton[1]);
                     paintBackgroundtLayer(graphics, 1, 1, -1, colorBotton[0]);
                     return;
                  }

                  if (typeBg == 3) {
                     int i1 = GameScr.cmy - (325 - GameScr.gH23);
                     graphics.translate(0, -i1);
                     fillRect(
                        graphics,
                        !GameScr.gI().isRongThanXuatHien && !GameScr.gI().isFireWorks ? colorTop[2] : GameScr.gI().mautroi,
                        0,
                        i1 - (GameScr.cmy >> 3),
                        i,
                        yb[2] - i1 + (GameScr.cmy >> 3) + 100,
                        2
                     );
                     paintBackgroundtLayer(graphics, 3, 2, -1, colorBotton[2]);
                     paintBackgroundtLayer(graphics, 2, 0, -1, -1);
                     paintBackgroundtLayer(graphics, 1, 0, -1, colorBotton[0]);
                     graphics.translate(0, -graphics.getTranslateY());
                     return;
                  }

                  if (typeBg == 4) {
                     paintBackgroundtLayer(graphics, 4, 7, colorTop[3], -1);
                     paintBackgroundtLayer(graphics, 3, 3, -1, mGraphics.zoomLevel > 1 ? colorBotton[2] : colorTop[1]);
                     paintBackgroundtLayer(graphics, 2, 2, colorTop[1], colorBotton[1]);
                     paintBackgroundtLayer(graphics, 1, 1, -1, colorBotton[0]);
                     return;
                  }

                  if (typeBg == 5) {
                     paintBackgroundtLayer(graphics, 4, 15, colorTop[3], -1);
                     drawSun1(graphics);
                     graphics.translate(100, 10);
                     drawSun1(graphics);
                     graphics.translate(-100, -10);
                     drawSun2(graphics);
                     paintBackgroundtLayer(graphics, 3, 10, -1, -1);
                     paintBackgroundtLayer(graphics, 2, 6, -1, -1);
                     paintBackgroundtLayer(graphics, 1, 4, -1, -1);
                     graphics.translate(0, 27);
                     paintBackgroundtLayer(graphics, 1, 2, -1, -1);
                     graphics.translate(0, 20);
                     paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                     graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
                     return;
                  }

                  if (typeBg == 6) {
                     paintBackgroundtLayer(graphics, 5, 10, colorTop[4], colorBotton[4]);
                     drawSun1(graphics);
                     drawSun2(graphics);
                     graphics.translate(60, 40);
                     drawSun2(graphics);
                     graphics.translate(-60, -40);
                     paintBackgroundtLayer(graphics, 4, 7, -1, colorBotton[3]);
                     BackgroudEffect.paintBack(graphics);
                     paintBackgroundtLayer(graphics, 3, 4, -1, -1);
                     paintBackgroundtLayer(graphics, 2, 3, -1, colorBotton[1]);
                     paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                     return;
                  }

                  if (typeBg == 7) {
                     paintBackgroundtLayer(graphics, 4, 6, colorTop[3], colorBotton[3]);
                     paintBackgroundtLayer(graphics, 3, 5, -1, -1);
                     paintBackgroundtLayer(graphics, 2, 4, -1, -1);
                     paintBackgroundtLayer(graphics, 1, 3, -1, colorBotton[0]);
                     return;
                  }

                  if (typeBg != 8) {
                     if (typeBg == 9) {
                        paintBackgroundtLayer(graphics, 4, 8, colorTop[3], colorBotton[3]);
                        drawSun1(graphics);
                        drawSun2(graphics);
                        graphics.translate(-80, 20);
                        drawSun2(graphics);
                        graphics.translate(80, -20);
                        BackgroudEffect.paintBack(graphics);
                        paintBackgroundtLayer(graphics, 3, 5, -1, -1);
                        paintBackgroundtLayer(graphics, 2, 3, -1, -1);
                        paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                        return;
                     }

                     if (typeBg == 10) {
                        int l = GameScr.cmy - (380 - GameScr.gH23);
                        graphics.translate(0, -l);
                        fillRect(
                           graphics,
                           GameScr.gI().isRongThanXuatHien ? GameScr.gI().mautroi : colorTop[1],
                           0,
                           l - (GameScr.cmy >> 2),
                           i,
                           yb[1] - l + (GameScr.cmy >> 2) + 100,
                           2
                        );
                        paintBackgroundtLayer(graphics, 2, 2, -1, colorBotton[1]);
                        drawSun1(graphics);
                        drawSun2(graphics);
                        paintBackgroundtLayer(graphics, 1, 0, -1, -1);
                        graphics.translate(0, -graphics.getTranslateY());
                        return;
                     }

                     if (typeBg == 11) {
                        paintBackgroundtLayer(graphics, 3, 6, colorTop[2], colorBotton[2]);
                        drawSun1(graphics);
                        paintBackgroundtLayer(graphics, 2, 3, -1, colorBotton[1]);
                        paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                        return;
                     }

                     if (typeBg == 12) {
                        graphics.setColor(9161471);
                        graphics.fillRect(0, 0, w, h);
                        paintBackgroundtLayer(graphics, 3, 4, -1, 14417919);
                        paintBackgroundtLayer(graphics, 2, 3, -1, 14417919);
                        paintBackgroundtLayer(graphics, 1, 2, -1, 14417919);
                        return;
                     }

                     if (typeBg == 13) {
                        graphics.setColor(15268088);
                        graphics.fillRect(0, 0, w, h);
                        paintBackgroundtLayer(graphics, 1, 5, -1, 15268088);
                        return;
                     }

                     if (typeBg == 15) {
                        graphics.setColor(2631752);
                        graphics.fillRect(0, 0, w, h);
                        paintBackgroundtLayer(graphics, 2, 3, -1, colorBotton[1]);
                        paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                        return;
                     }

                     if (typeBg != 16) {
                        if (typeBg == 19) {
                           paintBackgroundtLayer(graphics, 5, 10, colorTop[4], colorBotton[4]);
                           paintBackgroundtLayer(graphics, 4, 8, -1, colorTop[2]);
                           paintBackgroundtLayer(graphics, 3, 5, -1, colorBotton[2]);
                           paintBackgroundtLayer(graphics, 2, 2, -1, colorBotton[1]);
                           paintBackgroundtLayer(graphics, 1, 1, -1, colorBotton[0]);
                           return;
                        }

                        fillRect(graphics, colorBotton[3], 0, yb[3] + bgH[3], GameScr.gW, yb[2] + bgH[2], 6);
                        paintBackgroundtLayer(graphics, 4, 6, colorTop[3], colorBotton[3]);
                        drawSun1(graphics);
                        paintBackgroundtLayer(graphics, 3, 4, -1, colorBotton[2]);
                        paintBackgroundtLayer(graphics, 2, 3, -1, colorBotton[1]);
                        paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                        return;
                     }

                     paintBackgroundtLayer(graphics, 4, 6, colorTop[3], colorBotton[3]);

                     for (int k = 0; k < imgSunSpec.length; k++) {
                        graphics.drawImage(imgSunSpec[k], cloudX[k], cloudY[k], 33);
                     }

                     paintBackgroundtLayer(graphics, 3, 4, -1, colorBotton[2]);
                     paintBackgroundtLayer(graphics, 2, 3, -1, colorBotton[1]);
                     paintBackgroundtLayer(graphics, 1, 2, -1, colorBotton[0]);
                     return;
                  }

                  paintBackgroundtLayer(graphics, 4, 8, colorTop[3], colorBotton[3]);
                  drawSun1(graphics);
                  drawSun2(graphics);
                  paintBackgroundtLayer(graphics, 3, 4, -1, colorBotton[2]);
                  paintBackgroundtLayer(graphics, 2, 2, -1, colorBotton[1]);
                  if ((TileMap.mapID < 92 || TileMap.mapID > 96) && TileMap.mapID != 51 && TileMap.mapID != 52 || currentScreen == loginScr) {
                     paintBackgroundtLayer(graphics, 1, 1, -1, colorBotton[0]);
                     return;
                  }
               } else {
                  graphics.setColor(2315859);
                  graphics.fillRect(0, 0, w, h);
                  if (tam != null) {
                     for (int j = -((GameScr.cmx >> 2) % mGraphics.getImageWidth(tam)); j < GameScr.gW; j += mGraphics.getImageWidth(tam)) {
                        graphics.drawImage(tam, j, (GameScr.cmy >> 3) + h / 2 - 50, 0);
                     }

                     graphics.setColor(5084791);
                     graphics.fillRect(0, (GameScr.cmy >> 3) + h / 2 - 50 + mGraphics.getImageHeight(tam), i, h);
                     return;
                  }
               }
            } catch (Exception exception) {
               graphics.setColor(0);
               graphics.fillRect(0, 0, w, h);
            }
         }
      }
   }

   public static boolean isPointerHoldInRect(int x, int y, int width, int height) {
      return !isPointerDown && !isPointerJustRelease ? false : px >= x && px <= x + width && py >= y && py <= y + height;
   }

   public static void startExitDlg(String info) {
      msgdlg.setInfo(info, (Command)null, new Command("OK", instance, 20000, null), (Command)null);
      currentDialog = msgdlg;
      msgdlg.isWait = true;
   }

   public final void keyPressed(int keyCode) {
      lastTimePress = System.currentTimeMillis();
      if (nro.hook.ui.UiKeys.latch(keyCode)) { // Control Manager: UI
         return; // Control Manager: UI
      } // Control Manager: UI
      {
         if (keyCode >= 48 && keyCode <= 57
            || keyCode >= 65 && keyCode <= 122
            || keyCode == 10
            || keyCode == 8
            || keyCode == 13
            || keyCode == 32
            || keyCode == 31) {
            keyAsciiPress = keyCode;
         }

         if (currentDialog != null) {
            currentDialog.keyPress(keyCode);
            keyAsciiPress = 0;
         } else {
            currentScreen.keyPress(keyCode);
            switch (keyCode) {
               case -39:
               case -2:
                  if (currentScreen instanceof GameScr || currentScreen instanceof CrackBallScr) {
                     Char.myCharz();
                  }

                  keyHold[8] = true;
                  keyPressed[8] = true;
                  return;
               case -38:
               case -1:
                  if (currentScreen instanceof GameScr || currentScreen instanceof CrackBallScr) {
                     Char.myCharz();
                  }

                  keyHold[2] = true;
                  keyPressed[2] = true;
                  return;
               case -22:
               case -7:
                  keyHold[13] = true;
                  keyPressed[13] = true;
                  return;
               case -21:
               case -6:
                  keyHold[12] = true;
                  keyPressed[12] = true;
                  return;
               case -5:
               case 10:
                  if (currentScreen instanceof GameScr || currentScreen instanceof CrackBallScr) {
                     Char.myCharz();
                  }

                  keyHold[5] = true;
                  keyPressed[5] = true;
                  return;
               case -4:
                  if (currentScreen instanceof GameScr || currentScreen instanceof CrackBallScr) {
                     Char.myCharz();
                  }

                  keyHold[6] = true;
                  keyPressed[6] = true;
                  return;
               case -3:
                  if (currentScreen instanceof GameScr || currentScreen instanceof CrackBallScr) {
                     Char.myCharz();
                  }

                  keyHold[4] = true;
                  keyPressed[4] = true;
                  return;
               case 35:
                  keyHold[11] = true;
                  keyPressed[11] = true;
                  return;
               case 42:
                  keyHold[10] = true;
                  keyPressed[10] = true;
                  return;
               case 48:
                  keyHold[0] = true;
                  keyPressed[0] = true;
                  return;
               case 49:
                  if (currentScreen == CrackBallScr.instance || currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
                     keyHold[1] = true;
                     keyPressed[1] = true;
                  }

                  return;
               case 50:
                  if (currentScreen == CrackBallScr.instance || currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
                     keyHold[2] = true;
                     keyPressed[2] = true;
                  }

                  return;
               case 51:
                  if (currentScreen == CrackBallScr.instance || currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
                     keyHold[3] = true;
                     keyPressed[3] = true;
                  }

                  return;
               case 52:
                  if (currentScreen == CrackBallScr.instance || currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
                     keyHold[4] = true;
                     keyPressed[4] = true;
                  }

                  return;
               case 53:
                  if (currentScreen == CrackBallScr.instance || currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
                     keyHold[5] = true;
                     keyPressed[5] = true;
                  }
               case -37:
               case -36:
               case -35:
               case -34:
               case -33:
               case -32:
               case -31:
               case -30:
               case -29:
               case -28:
               case -27:
               case -26:
               case -25:
               case -24:
               case -23:
               case -20:
               case -19:
               case -18:
               case -17:
               case -16:
               case -15:
               case -14:
               case -13:
               case -12:
               case -11:
               case -10:
               case -9:
               case -8:
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
               case 20:
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               case 26:
               case 27:
               case 28:
               case 29:
               case 30:
               case 31:
               case 32:
               case 33:
               case 34:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 41:
               case 43:
               case 44:
               case 45:
               case 46:
               case 47:
               default:
                  return;
               case 54:
                  if (currentScreen == CrackBallScr.instance || currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
                     keyHold[6] = true;
                     keyPressed[6] = true;
                  }

                  return;
               case 55:
                  keyHold[7] = true;
                  keyPressed[7] = true;
                  return;
               case 56:
                  if (currentScreen == CrackBallScr.instance || currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
                     keyHold[8] = true;
                     keyPressed[8] = true;
                  }

                  return;
               case 57:
                  keyHold[9] = true;
                  keyPressed[9] = true;
            }
         }
      }
   }

   public final void onDrag(int x, int y) {
      isPointerSelect = false;
      if (Res.abs(x - pxLast) >= 10 || Res.abs(y - pyLast) >= 10) {
         isPointerClick = false;
         isPointerDown = true;
         isPointerMove = true;
      }

      px = x;
      py = y;
      if (++curPos > 3) {
         curPos = 0;
      }

      arrPos[curPos] = new Position(x, y);
   }

   public static void startYesNoDlg(String info, Command cmdYes, Command cmdNo) {
      msgdlg.setInfo(info, cmdYes, (Command)null, cmdNo);
      msgdlg.show();
   }

   public final boolean startDust(int dir, int x, int y) {
      if (lowGraphic) {
         return false;
      }

      dir = dir == 1 ? 0 : 1;
      if (this.dustState[dir] != -1) {
         return false;
      }

      this.dustState[dir] = 0;
      this.dustX[dir] = x;
      this.dustY[dir] = y;
      return true;
   }

   public static void clearKeyHold() {
      for (int i = 0; i < keyHold.length; i++) {
         keyHold[i] = false;
      }
   }

   public GameCanvas() {
      w = this.getWidthz();
      h = this.getHeightz();
      mScreen.ITEM_HEIGHT = mFont.tahoma_8b.getWidth() + 8;
      menu = new Menu();
      panel = new Panel();
      new MyVector("vCurrPopup");
      hw = w / 2;
      hh = h / 2;
      if (this.hasPointerEvents()) {
         isTouch = true;
         if (w >= 240) {
            isTouchControl = true;
         }

         if (w < 320) {
            isTouchControlSmallScreen = true;
         }
      }

      msgdlg = new MsgDlg();
      if (h <= 160) {
         Paint.hTab = 15;
         mScreen.cmdH = 17;
      }

      instance = this;
      System.gc();
      paintz = new Paint();
      if (!lowGraphic) {
         if (imgDust == null) {
            imgDust = new Image[2][5];

            for (int i = 0; i < 2; i++) {
               for (int j = 0; j < 5; j++) {
                  imgDust[i][j] = mSystem.load("/e/d" + i + j + ".png");
               }
            }
         }

         this.dustX = new int[2];
         this.dustY = new int[2];
         this.dustState = new int[2];
         this.dustState[0] = this.dustState[1] = -1;
      }

      loadWaterSplash();
      imgShuriken = mSystem.load("/mainImage/myTexture2df.png");
      int k;
      if ((k = Rms.loadRMSInt(Rms.rmsClientType)) != -1) {
         mSystem.clientType = k;
      }

      if (mSystem.clientType == 7 && (Rms.loadRMSString("fake") == null || Rms.loadRMSString("fake") == "")) {
         imgShuriken = mSystem.load("/mainImage/wait.png");
      }

      debugUpdate = new MyVector("vDebugUpdate");
      debugPaint = new MyVector("vDeBugPait");
      debugSession = new MyVector("vDebugSesion");

      for (int l = 0; l < 3; l++) {
         imgBorder[l] = mSystem.load("/mainImage/myTexture2dbd" + l + ".png");
      }

      mGraphics.getImageWidth(imgBorder[0]);
      mGraphics.getImageHeight(imgBorder[0]);
      mGraphics.getImageWidth(imgBorder[1]);
      mGraphics.getImageHeight(imgBorder[1]);
      Panel.graphics = Rms.loadRMSInt("lowGraphic");
      lowGraphic = Rms.loadRMSInt("lowGraphic") == 1;
      GameScr.isPaintChatVip = Rms.loadRMSInt("serverchat") != 1;
      Char.isPaintAura = Rms.loadRMSInt("isPaintAura") == 1;
      Char.isPaintAura2 = Rms.loadRMSInt("isPaintAura2") == 1;
      Res.init();
      SmallImage.loadBigImage();
      PopUp.loadBg();
      Panel.WIDTH_PANEL = nro.hook.ui.UiLayout.panelWidth(w); // Control Manager: UI (client-ui.md)

      img18 = mSystem.load("/mainImage/18+.png");

      for (int i1 = 0; i1 < 7; i1++) {
         imgBlue[i1] = mSystem.load("/effectdata/blue/" + i1 + ".png");
         imgViolet[i1] = mSystem.load("/effectdata/violet/" + i1 + ".png");
      }

      serverScreen = new ServerListScreen();
      serverScr = new ServerScr();
      loginScr = new LoginScr();
      selectCharScr = new SelectCharScr();
      TaiptMod.getInstance();
   }

   public static void getYBackground(int bgType) {
      try {
         int i = GameScr.gH23;
         switch (bgType) {
            case 0:
               yb[0] = i - bgH[0] + 70;
               yb[1] = yb[0] - bgH[1] + 20;
               yb[2] = yb[1] - bgH[2] + 30;
               yb[3] = yb[2] - bgH[3] + 50;
               return;
            case 1:
               yb[0] = i - bgH[0] + 120;
               yb[1] = yb[0] - bgH[1] + 40;
               yb[2] = yb[1] - 90;
               yb[3] = yb[2] - 25;
               return;
            case 2:
               yb[0] = i - bgH[0] + 150;
               yb[1] = yb[0] - bgH[1] - 60;
               yb[2] = yb[1] - bgH[2] - 40;
               yb[3] = yb[2] - bgH[3] - 10;
               yb[4] = yb[3] - bgH[4];
               return;
            case 3:
               yb[0] = i - bgH[0] + 10;
               yb[1] = yb[0] + 80;
               yb[2] = yb[1] - bgH[2] - 10;
               return;
            case 4:
               yb[0] = i - bgH[0] + 130;
               yb[1] = yb[0] - bgH[1];
               yb[2] = yb[1] - bgH[2] - 20;
               yb[3] = yb[1] - bgH[2] - 80;
               return;
            case 5:
               yb[0] = i - bgH[0] + 40;
               yb[1] = yb[0] - bgH[1] + 10;
               yb[2] = yb[1] - bgH[2] + 15;
               yb[3] = yb[2] - bgH[3] + 50;
               return;
            case 6:
               yb[0] = i - bgH[0] + 100;
               yb[1] = yb[0] - bgH[1] - 30;
               yb[2] = yb[1] - bgH[2] + 10;
               yb[3] = yb[2] - bgH[3] + 15;
               yb[4] = yb[3] - bgH[4] + 15;
               return;
            case 7:
               yb[0] = i - bgH[0] + 20;
               yb[1] = yb[0] - bgH[1] + 15;
               yb[2] = yb[1] - bgH[2] + 20;
               yb[3] = yb[1] - bgH[2] - 10;
               return;
            case 8:
               yb[0] = i - 103 + 150;
               if (TileMap.mapID == 103) {
                  int[] aint = yb;
                  aint[0] -= 100;
               }

               yb[1] = yb[0] - bgH[1] - 10;
               yb[2] = yb[1] - bgH[2] + 40;
               yb[3] = yb[2] - bgH[3] + 10;
               return;
            case 9:
               yb[0] = i - bgH[0] + 100;
               yb[1] = yb[0] - bgH[1] + 22;
               yb[2] = yb[1] - bgH[2] + 50;
               yb[3] = yb[2] - bgH[3];
               return;
            case 10:
               yb[0] = i - bgH[0] - 45;
               yb[1] = yb[0] - bgH[1] - 10;
               return;
            case 11:
               yb[0] = i - bgH[0] + 60;
               yb[1] = yb[0] - bgH[1] + 5;
               yb[2] = yb[1] - bgH[2] - 15;
               return;
            case 12:
               yb[0] = i + 40;
               yb[1] = yb[0] - 40;
               yb[2] = yb[1] - 40;
               return;
            case 13:
               yb[0] = i - 80;
               yb[1] = yb[0];
               return;
            case 14:
            case 17:
            case 18:
            default:
               yb[0] = i - bgH[0] + 75;
               yb[1] = yb[0] - bgH[1] + 50;
               yb[2] = yb[1] - bgH[2] + 50;
               yb[3] = yb[2] - bgH[3] + 90;
               return;
            case 15:
               yb[0] = i - 20;
               yb[1] = yb[0] - 80;
               return;
            case 16:
               yb[0] = i - bgH[0] + 75;
               yb[1] = yb[0] - bgH[1] + 50;
               yb[2] = yb[1] - bgH[2] + 50;
               yb[3] = yb[2] - bgH[3] + 90;
               return;
            case 19:
               yb[0] = i - bgH[0] + 150;
               yb[1] = yb[0] - bgH[1] - 60;
               yb[2] = yb[1] - bgH[2] - 40;
               yb[3] = yb[2] - bgH[3] - 10;
               yb[4] = yb[3] - bgH[4];
         }
      } catch (Exception exception) {
         for (int j = 0; j < yb.length; j++) {
            yb[j] = 1;
         }
      }
   }

   public static void resetToLoginScr() {
      try {
         Char.isLoadingMap = false;
         Char.ischangingMap = false;
         SoundMn.gI();
         LoginScr.isContinueToLogin = false;
         TileMap.bgType = 0;
         TileMap.lastType = 0;
         Char.clearMyChar();
         GameScr.clearGameScr();
         GameScr.resetAllvector();
         InfoDlg.hide();
         GameScr.info1.info.hide();
         GameScr.info2.info.hide();
         GameScr.info2.cmdChat = null;
         ChatPopup.currChatPopup = null;
         Controller.isStopReadMessage = false;
         GameScr.loadCamera(-1, -1);
         GameScr.textTime.removeAllElements();
         GameScr.cmx = 100;
         panel.currentTabIndex = 0;
         panel.selected = isTouch ? -1 : 0;
         panel.init();
         panel2 = null;
         GameScr.isPaint = true;
         ClanMessage.vMessage.removeAllElements();
         GameScr.vClan.removeAllElements();
         GameScr.vFriend.removeAllElements();
         GameScr.vEnemies.removeAllElements();
         TileMap.vCurrItem.removeAllElements();
         BackgroudEffect.vBgEffect.removeAllElements();
         EffecMn.vEff.removeAllElements();
         Effect.vNewEff.removeAllElements();
         menu.showMenu = false;
         panel.isShow = false;
         panel.vItemCombine.removeAllElements();
         if (panel.tabIcon != null) {
            panel.tabIcon.isShow = false;
         }

         Session_ME.gI().close();
         Session_ME.gI2().close();
      } catch (Exception exception) {
      }

      ServerListScreen.isAutoConect = true;
      ServerListScreen.flagServer = -1;
      ServerListScreen.loadScreen = true;
      if (ServerListScreen.ipSelect == -1) {
         serverScr.switchToMe();
      } else {
         if (serverScreen == null) {
            serverScreen = new ServerListScreen();
         }

         serverScreen.switchToMe();
      }

      System.gc();
   }

   public static void drawSun2(mGraphics graphics) {
      if (imgSun2 != null) {
         graphics.drawImage(imgSun2, sunX2, sunY2, 0);
      }
   }

   public final void resetToLoginScrz() {
      this.isResetToLoginScr = true;
   }

   public static void fillRect(mGraphics graphics, int color, int x, int y, int width, int height, int detalY) {
      graphics.setColor(color);
      color = GameScr.cmy;
      if (GameScr.cmy > h) {
         color = h;
      }

      graphics.fillRect(0, y - (detalY != 0 ? color >> detalY : 0), width, height + (detalY != 0 ? color >> detalY : 0));
   }

   public static void startWaitDlg(String info) {
      msgdlg.setInfo(info, (Command)null, new Command(mResources.CANCEL, instance, 8882, null), (Command)null);
      currentDialog = msgdlg;
      msgdlg.isWait = true;
   }

   static {
      new Object();
      int[] aint = new int[]{-1};
      new MyVector("vFlyText");
      new Random();
   }

   public static void drawSun1(mGraphics graphics) {
      if (imgSun != null) {
         graphics.drawImage(imgSun, sunX, sunY, 0);
      }

      if (isBoltEff) {
         if (gameTick % 200 == 0) {
            boltActive = true;
         }

         if (boltActive) {
            if (++tBolt == 10) {
               tBolt = 0;
               boltActive = false;
            }

            if (tBolt % 2 == 0) {
               graphics.setColor(16777215);
               graphics.fillRect(0, 0, w, h);
            }
         }
      }
   }

   public final void keyReleased(int keyCode) {
      keyAsciiPress = 0;
      switch (keyCode) {
         case -39:
         case -2:
            keyHold[8] = false;
            return;
         case -38:
         case -1:
            keyHold[2] = false;
            return;
         case -22:
         case -7:
            keyHold[13] = false;
            keyReleased[13] = true;
            return;
         case -21:
         case -6:
            keyHold[12] = false;
            keyReleased[12] = true;
            return;
         case -5:
         case 10:
            keyHold[5] = false;
            keyReleased[5] = true;
            return;
         case -4:
            keyHold[6] = false;
            return;
         case -3:
            keyHold[4] = false;
            return;
         case 35:
            keyHold[11] = false;
            keyReleased[11] = true;
            return;
         case 42:
            keyHold[10] = false;
            keyReleased[10] = true;
            return;
         case 48:
            keyHold[0] = false;
            keyReleased[0] = true;
            return;
         case 49:
            if (currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
               keyHold[1] = false;
               keyReleased[1] = true;
            }

            return;
         case 50:
            if (currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
               keyHold[2] = false;
               keyReleased[2] = true;
            }

            return;
         case 51:
            if (currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
               keyHold[3] = false;
               keyReleased[3] = true;
            }

            return;
         case 52:
            if (currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
               keyHold[4] = false;
               keyReleased[4] = true;
            }

            return;
         case 53:
            if (currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
               keyHold[5] = false;
               keyReleased[5] = true;
            }
         case -37:
         case -36:
         case -35:
         case -34:
         case -33:
         case -32:
         case -31:
         case -30:
         case -29:
         case -28:
         case -27:
         case -26:
         case -25:
         case -24:
         case -23:
         case -20:
         case -19:
         case -18:
         case -17:
         case -16:
         case -15:
         case -14:
         case -13:
         case -12:
         case -11:
         case -10:
         case -9:
         case -8:
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         default:
            return;
         case 54:
            if (currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
               keyHold[6] = false;
               keyReleased[6] = true;
            }

            return;
         case 55:
            keyHold[7] = false;
            keyReleased[7] = true;
            return;
         case 56:
            if (currentScreen == GameScr.instance && isMoveNumberPad && !ChatTextField.gI().isShow) {
               keyHold[8] = false;
               keyReleased[8] = true;
            }

            return;
         case 57:
            keyHold[9] = false;
            keyReleased[9] = true;
      }
   }

   public static void loadBG(int typeBG) {
      try {
         if (!ReduceGraphics.enabled) {
            paintBG = true;
            if (typeBg == 12) {
               BackgroudEffect.yfog = TileMap.pxh - 100;
            } else {
               BackgroudEffect.yfog = TileMap.pxh - 160;
            }

            Res.outz("load bg id= " + typeBG + "map ID= " + TileMap.mapID);
            BackgroudEffect.resetWaterY();
            randomRainByBgType(typeBG);
            if ((TileMap.lastBgID != typeBG || TileMap.lastType != TileMap.bgType) && typeBG != -1) {
               transY = 12;
               TileMap.lastBgID = (byte)typeBG;
               TileMap.lastType = (byte)TileMap.bgType;
               layerSpeed = new int[]{1, 2, 3, 7, 8};
               moveX = new int[5];
               moveXSpeed = new int[5];
               typeBg = typeBG;
               isBoltEff = false;
               imgBG = null;
               imgSun = null;
               imgCaycot = null;
               switch (typeBg) {
                  case 0:
                     imgCaycot = mSystem.loadImageRMS("/bg/caycot.png");
                     layerSpeed = new int[]{1, 3, 5, 7};
                     nBg = 4;
                     if (TileMap.bgType == 2) {
                        transY = 8;
                     }
                     break;
                  case 1:
                     transY = 7;
                     nBg = 4;
                     break;
                  case 2:
                     moveX = new int[]{0, 0, 1, 0, 0};
                     moveXSpeed = new int[]{0, 0, 2, 0, 0};
                     nBg = 5;
                     break;
                  case 3:
                     nBg = 3;
                     break;
                  case 4:
                     BackgroudEffect.addEffect(3);
                     moveX = new int[]{0, 1, 0, 0, 0};
                     moveXSpeed = new int[]{0, 1, 0, 0, 0};
                     nBg = 4;
                     break;
                  case 5:
                     nBg = 4;
                     break;
                  case 6:
                     moveX = new int[]{1, 0, 0, 0, 0};
                     moveXSpeed = new int[]{2, 0, 0, 0, 0};
                     nBg = 5;
                     break;
                  case 7:
                     nBg = 4;
                     break;
                  case 8:
                     transY = 8;
                     nBg = 4;
                     break;
                  case 9:
                     BackgroudEffect.addEffect(9);
                     nBg = 4;
                     break;
                  case 10:
                     nBg = 2;
                     break;
                  case 11:
                     transY = 7;
                     layerSpeed[2] = 0;
                     nBg = 3;
                     break;
                  case 12:
                     moveX = new int[]{1, 1, 0, 0, 0};
                     moveXSpeed = new int[]{2, 1, 0, 0, 0};
                     nBg = 3;
                     break;
                  case 13:
                     nBg = 2;
                     break;
                  case 14:
                  case 17:
                  case 18:
                  default:
                     layerSpeed = new int[]{1, 3, 5, 7};
                     nBg = 4;
                     break;
                  case 15:
                     Res.outz("HELL");
                     nBg = 2;
                     break;
                  case 16:
                     layerSpeed = new int[]{1, 3, 5, 7};
                     nBg = 4;
                     break;
                  case 19:
                     moveX = new int[]{0, 2, 1, 0, 0};
                     moveXSpeed = new int[]{0, 2, 1, 0, 0};
                     nBg = 5;
               }

               if (typeBG <= 16) {
                  skyColor = StaticObj.skyColor[typeBg];
               } else {
                  try {
                     String s = "/bg/b" + typeBg + 3 + ".png";
                     if (TileMap.bgType != 0) {
                        s = "/bg/b" + typeBg + 3 + "-" + TileMap.bgType + ".png";
                     }

                     int[] aint = new int[1];
                     Image image;
                     (image = mSystem.loadImageRMS(s)).getRGB(aint, 0, 1, mGraphics.getRealImageWidth(image) / 2, 0, 1, 1);
                     skyColor = aint[0];
                  } catch (Exception exception) {
                     skyColor = StaticObj.skyColor[StaticObj.skyColor.length - 1];
                  }
               }

               colorTop = new int[StaticObj.skyColor.length];
               colorBotton = new int[StaticObj.skyColor.length];

               for (int i = 0; i < StaticObj.skyColor.length; i++) {
                  colorTop[i] = StaticObj.skyColor[i];
                  colorBotton[i] = StaticObj.skyColor[i];
               }

               if (lowGraphic) {
                  tam = mSystem.loadImageRMS("/bg/b63.png");
               } else {
                  imgBG = new Image[nBg];
                  bgW = new int[nBg];
                  bgH = new int[nBg];
                  colorBotton = new int[nBg];
                  colorTop = new int[nBg];
                  if (TileMap.bgType == 100) {
                     imgBG[0] = mSystem.loadImageRMS("/bg/b100.png");
                     imgBG[1] = mSystem.loadImageRMS("/bg/b100.png");
                     imgBG[2] = mSystem.loadImageRMS("/bg/b82-1.png");
                     imgBG[3] = mSystem.loadImageRMS("/bg/b93.png");

                     for (int j = 0; j < nBg; j++) {
                        if (imgBG[j] != null) {
                           int[] aint1 = new int[1];
                           imgBG[j].getRGB(aint1, 0, 1, mGraphics.getRealImageWidth(imgBG[j]) / 2, 0, 1, 1);
                           colorTop[j] = aint1[0];
                           aint1 = new int[1];
                           imgBG[j].getRGB(aint1, 0, 1, mGraphics.getRealImageWidth(imgBG[j]) / 2, mGraphics.getRealImageHeight(imgBG[j]) - 1, 1, 1);
                           colorBotton[j] = aint1[0];
                           bgW[j] = mGraphics.getImageWidth(imgBG[j]);
                           bgH[j] = mGraphics.getImageHeight(imgBG[j]);
                        } else if (nBg > 1) {
                           imgBG[j] = mSystem.loadImageRMS("/bg/b" + typeBg + "0.png");
                           bgW[j] = mGraphics.getImageWidth(imgBG[j]);
                           bgH[j] = mGraphics.getImageHeight(imgBG[j]);
                        }
                     }
                  } else {
                     for (int k = 0; k < nBg; k++) {
                        String s1 = "/bg/b" + typeBg + k + ".png";
                        if (TileMap.bgType != 0) {
                           s1 = "/bg/b" + typeBg + k + "-" + TileMap.bgType + ".png";
                        }

                        imgBG[k] = mSystem.loadImageRMS(s1);
                        if (imgBG[k] != null) {
                           int[] aint2 = new int[1];
                           imgBG[k].getRGB(aint2, 0, 1, mGraphics.getRealImageWidth(imgBG[k]) / 2, 0, 1, 1);
                           colorTop[k] = aint2[0];
                           aint2 = new int[1];
                           imgBG[k].getRGB(aint2, 0, 1, mGraphics.getRealImageWidth(imgBG[k]) / 2, mGraphics.getRealImageHeight(imgBG[k]) - 1, 1, 1);
                           colorBotton[k] = aint2[0];
                           bgW[k] = mGraphics.getImageWidth(imgBG[k]);
                           bgH[k] = mGraphics.getImageHeight(imgBG[k]);
                        } else if (nBg > 1) {
                           imgBG[k] = mSystem.loadImageRMS("/bg/b" + typeBg + "0.png");
                           bgW[k] = mGraphics.getImageWidth(imgBG[k]);
                           bgH[k] = mGraphics.getImageHeight(imgBG[k]);
                        }
                     }
                  }

                  getYBackground(typeBg);
                  Res.outz("5");
                  cloudX = new int[]{GameScr.gW / 2 - 40, GameScr.gW / 2 + 40, GameScr.gW / 2 - 100, GameScr.gW / 2 - 80, GameScr.gW / 2 - 120};
                  cloudY = new int[]{130, 100, 150, 140, 80};
                  imgSunSpec = null;
                  if (typeBg != 0) {
                     if (typeBg == 2) {
                        imgSun = mSystem.loadImageRMS("/bg/sun0.png");
                        sunX = GameScr.gW / 2 + 50;
                        sunY = yb[4] - 40;
                        TileMap.imgWaterflow = mSystem.loadImageRMS("/tWater/wts");
                     } else if (typeBg == 19) {
                        TileMap.imgWaterflow = mSystem.loadImageRMS("/tWater/water_flow_32");
                     } else if (typeBg == 4) {
                        imgSun = mSystem.loadImageRMS("/bg/sun2.png");
                        sunX = GameScr.gW / 2 + 30;
                        sunY = yb[3];
                     } else if (typeBg == 7) {
                        imgSun = mSystem.loadImageRMS("/bg/sun3" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        imgSun2 = mSystem.loadImageRMS("/bg/sun4" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        sunX = GameScr.gW - GameScr.gW / 3;
                        sunY = yb[3] - 80;
                        sunX2 = sunX - 100;
                        sunY2 = yb[3] - 30;
                     } else if (typeBg == 6) {
                        imgSun = mSystem.loadImageRMS("/bg/sun5" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        imgSun2 = mSystem.loadImageRMS("/bg/sun6" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        sunX = GameScr.gW - GameScr.gW / 3;
                        sunY = yb[4];
                        sunX2 = sunX - 100;
                        sunY2 = yb[4] + 20;
                     } else if (typeBG == 5) {
                        imgSun = mSystem.loadImageRMS("/bg/sun8" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        imgSun2 = mSystem.loadImageRMS("/bg/sun7" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        sunX = GameScr.gW / 2 - 50;
                        sunY = yb[3] + 20;
                        sunX2 = GameScr.gW / 2 + 20;
                        sunY2 = yb[3] - 30;
                     } else if (typeBg == 8 && TileMap.mapID < 90) {
                        imgSun = mSystem.loadImageRMS("/bg/sun9" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        imgSun2 = mSystem.loadImageRMS("/bg/sun10" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        sunX = GameScr.gW / 2 - 30;
                        sunY = yb[3] + 60;
                        sunX2 = GameScr.gW / 2 + 20;
                        sunY2 = yb[3] + 10;
                     } else if (typeBG == 9) {
                        imgSun = mSystem.loadImageRMS("/bg/sun11" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        imgSun2 = mSystem.loadImageRMS("/bg/sun12" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        sunX = GameScr.gW - GameScr.gW / 3;
                        sunY = yb[4] + 20;
                        sunX2 = sunX - 80;
                        sunY2 = yb[4] + 40;
                     } else if (typeBG == 10) {
                        imgSun = mSystem.loadImageRMS("/bg/sun13" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        imgSun2 = mSystem.loadImageRMS("/bg/sun14" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        sunX = GameScr.gW - GameScr.gW / 3;
                        sunY = yb[1] - 30;
                        sunX2 = sunX - 80;
                        sunY2 = yb[1];
                     } else if (typeBG == 11) {
                        imgSun = mSystem.loadImageRMS("/bg/sun15" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        imgSun2 = mSystem.loadImageRMS("/bg/b113" + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                        sunX = GameScr.gW / 2 - 30;
                        sunY = yb[2] - 30;
                     } else if (typeBG == 12) {
                        cloudY = new int[]{200, 170, 220, 150, 250};
                     } else if (typeBG != 16) {
                        if (typeBG == 19) {
                           moveX = new int[]{0, 2, 1, 0, 0};
                           moveXSpeed = new int[]{0, 2, 1, 0, 0};
                           nBg = 5;
                        } else {
                           imgSun = null;
                           imgSun2 = null;
                           imgSun = mSystem.loadImageRMS("/bg/sun" + typeBG + (TileMap.bgType == 0 ? "" : "-" + TileMap.bgType) + ".png");
                           if (mSystem.loadImageRMS("/tWater/water_flow_" + typeBG) != null) {
                              TileMap.imgWaterflow = mSystem.loadImageRMS("/tWater/water_flow_" + typeBG);
                           }

                           sunX = GameScr.gW - GameScr.gW / 3;
                           sunY = yb[2] - 30;
                        }
                     } else {
                        cloudX = new int[]{90, 170, 250, 320, 400, 450, 500};
                        cloudY = new int[]{yb[2] + 5, yb[2] - 20, yb[2] - 50, yb[2] - 30, yb[2] - 50, yb[2], yb[2] - 40};
                        imgSunSpec = new Image[7];

                        for (int l = 0; l < imgSunSpec.length; l++) {
                           short short1 = 160;
                           if (l == 1 || l == 3) {
                              short1 = 161;
                           }

                           imgSunSpec[l] = mSystem.loadImageRMS("/bg/sun" + short1 + ".png");
                        }
                     }
                  }

                  isBgLoaded = false;
                  isBgLoaded = true;
               }
            }
         }
      } catch (Exception exception1) {
         paintBG = false;
      }
   }

   public static void connect2() {
      if (!Session_ME.gI2().isConnected()) {
         Res.outz("IP2= " + TaiptMidlet.IP2 + " PORT 2= " + TaiptMidlet.PORT2);
         Session_ME.gI2().connect(TaiptMidlet.IP2, TaiptMidlet.PORT2);
      }
   }

   public static void resetTransToCamera(mGraphics graphics) {
      graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
      graphics.translate(0, 0);
      graphics.setClip(0, 0, w, h);
      graphics.translate(-GameScr.cmx, -GameScr.cmy);
   }

   public static void startWaitDlg() {
      Char.isLoadingMap = true;
   }

   public static void randomRainByBgType(int bgType) {
      for (int i = 0; i < bgRainTypes.length; i++) {
         if (bgType == bgRainTypes[i] && Res.random(0, 2) == 0) {
            BackgroudEffect.addEffect(0);
            return;
         }
      }
   }

   public static void startCancelDlg(String info) {
      msgdlg.setInfo(info, (Command)null, new Command(mResources.CANCEL, instance, 8882, null), (Command)null);
      currentDialog = msgdlg;
      msgdlg.isWait = true;
   }

   public static void connect() {
      if (!Session_ME.gI().isConnected()) {
         Session_ME.gI().connect(TaiptMidlet.IP, TaiptMidlet.PORT);
      }
   }

   public final void onPress(int x, int y) {
      isPointerSelect = false;
      isPointerJustRelease = false;
      isNewPointerPress = true;
      isPointerDown = true;
      isPointerClick = false;
      isPointerMove = false;
      lastTimePress = System.currentTimeMillis();
      pxFirst = x;
      pyFirst = y;
      pxLast = x;
      pyLast = y;
      px = x;
      py = y;
   }

   public static void paintBackgroundtLayer(mGraphics graphics, int layer, int deltaY, int color1, int color2) {
      try {
         int i;
         if ((i = layer - 1) == imgBG.length - 1 && (GameScr.gI().isRongThanXuatHien || GameScr.gI().isFireWorks)) {
            graphics.setColor(GameScr.gI().mautroi);
            graphics.fillRect(0, 0, w, h);
            if (typeBg == 2 || typeBg == 4 || typeBg == 7) {
               drawSun1(graphics);
               drawSun2(graphics);
            }

            if (GameScr.gI().isFireWorks && !lowGraphic) {
               FireWorkEff.paint(graphics);
            }

            return;
         }

         if (imgBG != null && imgBG[i] != null) {
            if (moveX[i] != 0) {
               int[] aint = moveX;
               aint[i] += moveXSpeed[i];
            }

            int k = GameScr.cmy;
            if (GameScr.cmy > h) {
               k = h;
            }

            if (layerSpeed[i] != 0) {
               for (int l = -((GameScr.cmx + moveX[i] >> layerSpeed[i]) % bgW[i]); l < GameScr.gW; l += bgW[i]) {
                  graphics.drawImage(imgBG[i], l, yb[i] - (deltaY > 0 ? k >> deltaY : 0), 0);
               }
            } else {
               for (int j = 0; j < GameScr.gW; j += bgW[i]) {
                  graphics.drawImage(imgBG[i], j, yb[i] - (deltaY > 0 ? k >> deltaY : 0), 0);
               }
            }

            if (color1 != -1) {
               if (i == nBg - 1) {
                  fillRect(graphics, color1, 0, -(k >> deltaY), GameScr.gW, yb[i], deltaY);
               } else {
                  fillRect(graphics, color1, 0, yb[i - 1] + bgH[i - 1], GameScr.gW, yb[i] - (yb[i - 1] + bgH[i - 1]), deltaY);
               }
            }

            if (color2 != -1) {
               if (i == 0) {
                  fillRect(graphics, color2, 0, yb[i] + bgH[i], GameScr.gW, GameScr.gH - (yb[i] + bgH[i]), deltaY);
               } else {
                  fillRect(graphics, color2, 0, yb[i] + bgH[i], GameScr.gW, yb[i - 1] - (yb[i] + bgH[i]) + 80, deltaY);
               }
            }

            if (currentScreen == GameScr.instance) {
               if (layer == 1 && typeBg == 11 && TileMap.bgType == 0) {
                  graphics.drawImage(imgSun2, -(GameScr.cmx >> layerSpeed[0]) + 400, yb[0] + 30 - (k >> 2), StaticObj.BOTTOM_HCENTER);
               }

               if (layer == 1 && typeBg == 13) {
                  graphics.drawImage(imgBG[1], -(GameScr.cmx >> layerSpeed[0]) + TileMap.tmw * 24 / 4, yb[0] - (k >> 3) + 30, 0);
                  graphics.drawRegion(
                     imgBG[1], 0, 0, bgW[1], bgH[1], 2, -(GameScr.cmx >> layerSpeed[0]) + TileMap.tmw * 24 / 4 + bgW[1], yb[0] - (k >> 3) + 30, 0
                  );
               }

               if (layer == 3 && TileMap.mapID == 1) {
                  for (int i1 = 0; i1 < TileMap.pxh / mGraphics.getImageHeight(imgCaycot); i1++) {
                     graphics.drawImage(imgCaycot, -(GameScr.cmx >> layerSpeed[2]) + 300, i1 * mGraphics.getImageHeight(imgCaycot) - (k >> 3), 0);
                  }
               }
            }

            int j1 = -(GameScr.cmx + moveX[i] >> layerSpeed[i]);
            EffecMn.paintBackGroundUnderLayer(graphics, j1, yb[i] + bgH[i] - (k >> deltaY), i);
            return;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void clearKeyPressed() {
      for (int i = 0; i < keyPressed.length; i++) {
         keyPressed[i] = false;
      }

      isPointerJustRelease = false;
   }

   public static void clearAllPointerEvent() {
      isPointerClick = false;
      isPointerDown = false;
      isNewPointerPress = false;
      isPointerJustRelease = false;
      isPointerSelect = false;
      GameScr.gI().lastClickTime = 0L;
      GameScr.gI().isPointerDowning = false;
   }

   public static boolean isPaint(int x, int y) {
      if (x < GameScr.cmx) {
         return false;
      } else if (x > GameScr.cmx + GameScr.gW) {
         return false;
      } else {
         return y < GameScr.cmy ? false : y <= GameScr.cmy + GameScr.gH + 30;
      }
   }

   public final void onRelease(int x, int y) {
      if (!isPointerMove) {
         isPointerSelect = true;
      }

      isPointerDown = false;
      isPointerJustRelease = true;
      isPointerMove = false;
      isPointerClick = true;
      mScreen.keyTouch = -1;
      px = x;
      py = y;
   }

   public static GameCanvas gI() {
      return instance;
   }

   public static void resetTrans(mGraphics graphics) {
      graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
      graphics.setClip(0, 0, w, h);
   }

   public final void paint(Graphics gx) {
      if (!ManagerHook.shouldPaint()) {
         return;
      }

      long hookPaintT0 = nro.hook.core.Perf.start(); // Control Manager: UI
      long i = System.currentTimeMillis();
      frameCount++;
      if (i - lastFpsTime >= 1000L) {
         fps = frameCount;
         frameCount = 0;
         lastFpsTime = i;
      }

      this.g.cachedTextures = gx;
      debugPaint.removeAllElements();
      if (currentScreen != null) {
         currentScreen.paint(this.g);
      }

      this.g.translate(-this.g.getTranslateX(), -this.g.getTranslateY());
      this.g.setClip(0, 0, w, h);
      if (panel.isShow) {
         panel.paint(this.g);
         if (panel2 != null && panel2.isShow) {
            panel2.paint(this.g);
         }

         if (panel.chatTField != null && panel.chatTField.isShow) {
            panel.chatTField.paint(this.g);
         }

         if (panel2 != null && panel2.chatTField != null && panel2.chatTField.isShow) {
            panel2.chatTField.paint(this.g);
         }
      }
      nro.hook.ui.UiSkillDrag.paint(this.g); // Control Manager: UI

      if (GameScr.isShowDebugInfo) {
         Res.paintOnScreenDebug(this.g);
      }

      InfoDlg.paint(this.g);
      if (currentDialog != null) {
         currentDialog.paint(this.g);
      } else if (menu.showMenu) {
         resetTrans(this.g);
         menu.paintMenu(this.g);
      }

      GameScr.info1.paint(this.g);
      GameScr.info2.paint(this.g);
      if (GameScr.gI().popUpYesNo != null) {
         GameScr.gI().popUpYesNo.paint(this.g);
      }

      if (ChatPopup.currChatPopup != null) {
         ChatPopup.currChatPopup.paint(this.g);
      }

      mGraphics mgraphicsx = this.g;
      if (ChatPopup.serverChatPopUp == null && !Char.myCharz().isTeleport1 && !Char.myCharz().isTeleport) {
         mGraphics mgraphicsx2 = mgraphicsx;

         try {
            if (Hint.isPaintArrow
               && (Hint.x <= GameScr.cmx || Hint.x >= GameScr.cmx + GameScr.gW || Hint.y <= GameScr.cmy || Hint.y >= GameScr.cmy + GameScr.gH)
               && gameTick % 10 >= 5
               && ChatPopup.currChatPopup == null
               && ChatPopup.serverChatPopUp == null
               && !panel.isShow
               && Hint.isCamera) {
               int j = Hint.x - Char.myCharz().cx;
               int k = Hint.y - Char.myCharz().cy;
               int l = 0;
               int i1 = 0;
               byte b0 = 0;
               if (j > 0 && k >= 0) {
                  if (Res.abs(j) >= Res.abs(k)) {
                     l = GameScr.gW - 10;
                     i1 = GameScr.gH / 2 + 30;
                     if (isTouch) {
                        i1 = GameScr.gH / 2 + 10;
                     }

                     b0 = 0;
                  } else {
                     l = GameScr.gW / 2;
                     i1 = GameScr.gH - 10;
                     b0 = 5;
                  }
               } else if (j >= 0 && k < 0) {
                  if (Res.abs(j) >= Res.abs(k)) {
                     l = GameScr.gW - 10;
                     i1 = GameScr.gH / 2 + 30;
                     if (isTouch) {
                        i1 = GameScr.gH / 2 + 10;
                     }

                     b0 = 0;
                  } else {
                     l = GameScr.gW / 2;
                     i1 = 10;
                     b0 = 6;
                  }
               }

               if (j < 0 && k >= 0) {
                  if (Res.abs(j) >= Res.abs(k)) {
                     l = 10;
                     i1 = GameScr.gH / 2 + 30;
                     if (isTouch) {
                        i1 = GameScr.gH / 2 + 10;
                     }

                     b0 = 3;
                  } else {
                     l = GameScr.gW / 2;
                     i1 = GameScr.gH - 10;
                     b0 = 5;
                  }
               } else if (j <= 0 && k < 0) {
                  if (Res.abs(j) >= Res.abs(k)) {
                     l = 10;
                     i1 = GameScr.gH / 2 + 30;
                     if (isTouch) {
                        i1 = GameScr.gH / 2 + 10;
                     }

                     b0 = 3;
                  } else {
                     l = GameScr.gW / 2;
                     i1 = 10;
                     b0 = 6;
                  }
               }

               GameScr.resetTranslate(mgraphicsx2);
               mgraphicsx2.drawRegion(GameScr.arrow, 0, 0, 13, 16, b0, l, i1, StaticObj.VCENTER_HCENTER);
            }
         } catch (Exception exception) {
         }

         if (menu.tDelay == 0
            && Hint.isShow
            && ChatPopup.scr == null
            && !Char.ischangingMap
            && currentScreen == GameScr.gI()
            && (!panel.isShow || panel.cmx == 0)) {
            if (Hint.isCamera) {
               mgraphicsx2.translate(-GameScr.cmx, -GameScr.cmy);
            }

            if (Hint.handDirection == 0) {
               mgraphicsx2.drawImage(Panel.imgBantay, Hint.x - 15, Hint.y, 0);
            }

            if (Hint.handDirection == 1) {
               mgraphicsx2.drawRegion(Panel.imgBantay, 0, 0, 14, 16, 2, Hint.x + 15, Hint.y, StaticObj.TOP_RIGHT);
            }

            if (Hint.paintFlare) {
               mgraphicsx2.drawImage(ItemMap.imageFlare, Hint.x, Hint.y, 3);
            }

            mgraphicsx2.translate(-mgraphicsx2.getTranslateX(), -mgraphicsx2.getTranslateY());
         }
      }

      if (ChatPopup.serverChatPopUp != null) {
         ChatPopup.serverChatPopUp.paint(this.g);
      }

      for (int j1 = 0; j1 < Effect2.vEffect2.size(); j1++) {
         Effect2 effect2;
         if ((effect2 = (Effect2)Effect2.vEffect2.elementAt(j1)) instanceof ChatPopup
            && !effect2.equals(ChatPopup.currChatPopup)
            && !effect2.equals(ChatPopup.serverChatPopUp)) {
            effect2.paint(this.g);
         }
      }

      if (currentDialog != null) {
         currentDialog.paint(this.g);
      }

      if (Char.isLoadingMap || LoginScr.isContinueToLogin || ServerListScreen.waitToLogin || SelectCharScr.isDisconnected) {
         mgraphicsx = this.g;
         String s = "";
         resetTrans(mgraphicsx);
         mgraphicsx.setColor(0);
         mgraphicsx.fillRect(0, 0, w, h);
         mgraphicsx.drawImage(LoginScr.imgTitle, w / 2, h / 2 - 24, StaticObj.BOTTOM_HCENTER);
         paintShukiren(hw, h / 2 + 24, mgraphicsx);
         mFont.tahoma_7b_white.drawString(mgraphicsx, mResources.pleaseWait + (LoginScr.timeLogin > 0 ? " " + LoginScr.timeLogin + "s" : s), w / 2, h / 2, 2);
         if (timeLoading > 0 && LoginScr.timeLogin <= 0 && mSystem.currentTimeMillis() - lastLoadingCountdownTime >= 1000L) {
            if (--timeLoading == 0) {
               timeLoading = 15;
            }

            lastLoadingCountdownTime = mSystem.currentTimeMillis();
         }
      }

      resetTrans(this.g);
      EffecMn.paintLayer4(this.g);
      if (isShowImg18 && !isLoading) {
         if (currentScreen == loginScr || currentScreen == serverScreen || currentScreen == serverScr) {
            this.g.drawImage(img18, 5, 5, 0);
         }

         if (currentScreen == CreateCharScr.instance) {
            this.g.drawImage(img18, hw, 5, 0);
         }
      }

      for (int k1 = 0; k1 < vDebugText.size(); k1++) {
         String s1 = (String)vDebugText.elementAt(k1);
         mFont.tahoma_7b_red.drawString(this.g, s1, w, h - this.debugLineHeight - k1 * this.debugLineHeight, 1);
         mFont.tahoma_7b_white.drawString(this.g, s1, w - 1, h - this.debugLineHeight - k1 * this.debugLineHeight - 1, 1);
      }

      resetTrans(this.g);
      int l1 = h / 4;
      if (currentScreen != null && currentScreen instanceof GameScr && thongBaoTest != null) {
         this.g.setClip(60, l1, w - 120, mFont.tahoma_7_white.getWidth() + 2);
         mFont.tahoma_7_grey.drawString(this.g, thongBaoTest, xThongBaoTranslate, l1 + 1, 0);
         mFont.tahoma_7_yellow.drawString(this.g, thongBaoTest, xThongBaoTranslate, l1, 0);
         this.g.setClip(0, 0, w, h);
      }

      resetTrans(this.g);
      nro.hook.ui.Hud.paintDebug(this.g); // Control Manager: UI (client-ui.md)
      nro.hook.core.Perf.end("paint", hookPaintT0); // Control Manager: UI
   }

   public final void sizeChanged(int width, int height) {
   }

   public final void update() {
      ManagerHook.tick();
      nro.hook.ui.UiKeys.run(); // Control Manager: UI
      if (loadMapStep == 1 && loadMapStepTime < mSystem.currentTimeMillis()) {
         loadMapStepTime = mSystem.currentTimeMillis();
         loadMapStep = -1;
         Char.isLoadingMap = false;
         currentDialog = null;
         InfoDlg.hide();
         mSystem.onConnectionFail(true);
      }

      if (loadMapStep == 2 && loadMapStepTime < mSystem.currentTimeMillis() && gameTick % 2 == 0 && currentScreen != null) {
         if (currentScreen == GameScr.gI()) {
            if (Char.isLoadingMap) {
               Char.isLoadingMap = false;
            }

            if (ServerListScreen.waitToLogin) {
               ServerListScreen.waitToLogin = false;
            }
         }

         if (SmallImage.vt_images_watingDowload.size() > 0) {
            Small small = (Small)SmallImage.vt_images_watingDowload.elementAt(0);
            Service.gI().requestIcon(small.id);
            SmallImage.vt_images_watingDowload.removeElementAt(0);
         }

         Effect.vDownloadEff.size();
      }

      if (mSystem.currentTimeMillis() > this.timefps) {
         this.timefps += 1000L;
         updateCounter = 0;
      }

      updateCounter++;
      if (vRunText.size() > 0 && thongBaoTest == null) {
         thongBaoTest = (String)vRunText.elementAt(0);
         xThongBaoTranslate = w - 60;
         runTextSpeed = -1;
         vRunText.removeElementAt(0);
      }

      if (gameTick % 5 == 0) {
         timeNow = mSystem.currentTimeMillis();
      }

      if (mSystem.currentTimeMillis() > this.updateCounter2ResetTime) {
         this.updateCounter2ResetTime += 1000L;
         timeOpenKeyBoard = 0;
      }

      timeOpenKeyBoard++;
      debugUpdate.removeAllElements();
      long l = System.currentTimeMillis();
      if (GameScr.isShowDebugInfo) {
         Res.updateCheckLog();
      }

      if (l - timeTickEff1 >= 780L && !isEff1) {
         timeTickEff1 = l;
         isEff1 = true;
      } else {
         isEff1 = false;
      }

      if (l - timeTickEff2 >= 7800L && !isEff2) {
         timeTickEff2 = l;
         isEff2 = true;
      } else {
         isEff2 = false;
      }

      if (taskTick > 0) {
         taskTick--;
      }

      if (++gameTick > 10000) {
         if (System.currentTimeMillis() - lastTimePress > 20000L && currentScreen == loginScr) {
            TaiptMidlet.instance.exit();
         }

         gameTick = 0;
      }

      if (currentScreen != null) {
         if (ChatPopup.serverChatPopUp != null) {
            ChatPopup.serverChatPopUp.update();
            ChatPopup.serverChatPopUp.updateKey();
         } else if (ChatPopup.currChatPopup != null) {
            ChatPopup.currChatPopup.update();
            ChatPopup.currChatPopup.updateKey();
         } else if (currentDialog != null) {
            currentDialog.update();
         } else if (menu.showMenu) {
            menu.updateMenu();
            menu.updateMenuKey();
         } else if (panel.isShow) {
            panel.update();
            if (isPointerHoldInRect(panel.X, 0, panel.W, panel.H)) {
               isFocusPanel2 = false;
            }

            if (panel2 != null && panel2.isShow) {
               panel2.update();
               if (isPointerHoldInRect(panel2.X, 0, panel2.W, panel2.H)) {
                  isFocusPanel2 = true;
               }
            }

            if (panel2 != null) {
               if (isFocusPanel2) {
                  panel2.updateKey();
               } else {
                  panel.updateKey();
               }
            } else {
               panel.updateKey();
            }

            if (panel.chatTField != null && panel.chatTField.isShow) {
               panel.chatTFUpdateKey();
            } else if (panel2 != null && panel2.chatTField != null && panel2.chatTField.isShow) {
               panel2.chatTFUpdateKey();
            } else if ((!isPointerHoldInRect(panel.X, 0, panel.W, panel.H) || panel2 == null) && panel2 != null) {
               if (panel2 != null && panel2.isShow && isPointerHoldInRect(panel2.X, 0, panel2.W, panel2.H)) {
                  panel2.updateKey();
               }
            } else {
               panel.updateKey();
            }

            if (isPointerHoldInRect(panel.X + panel.W, 0, w - (panel.W << 1), panel.H) && isPointerJustRelease && panel.isDoneCombine) {
               panel.hide();
            }
         }

         if (!isLoading) {
            currentScreen.update();
         }

         if (!panel.isShow && ChatPopup.serverChatPopUp == null) {
            currentScreen.updateKey();
         }

         label391: {
            if (Char.myCharz().taskMaint != null && currentScreen == GameScr.instance) {
               int i = Char.myCharz().taskMaint.taskId;
               int j = Char.myCharz().taskMaint.index;
               Hint.isCamera = false;
               Hint.handDirection = 0;
               Hint.type = 0;
               Hint.isShow = true;
               Hint.isPaintArrow = true;
               if (menu.showMenu && i > 0) {
                  Hint.isShow = false;
               }

               switch (i) {
                  case 0:
                     if (ChatPopup.currChatPopup == null && Char.myCharz().statusMe != 14) {
                        if (j == 0 && TileMap.vGo.size() != 0) {
                           Hint.x = ((Waypoint)TileMap.vGo.elementAt(0)).minX - 100;
                           Hint.y = ((Waypoint)TileMap.vGo.elementAt(0)).minY + 40;
                           Hint.isCamera = true;
                        }

                        if (j == 1) {
                           Hint.clickPopup(0);
                        }

                        if (j == 2) {
                           Hint.clickNpc();
                        }

                        if (j == 3) {
                           if (!panel.isShow) {
                              Hint.clickNpc();
                           } else if (panel.currentTabIndex == 0) {
                              if (panel.cp == null) {
                                 Hint.x = panel.xScroll + panel.wScroll / 2;
                                 Hint.y = panel.yScroll + 20;
                              } else if (menu.tDelay != 0) {
                                 Hint.x = panel.xScroll + 25;
                                 Hint.y = panel.yScroll + 60;
                              }
                           } else if (panel.currentTabIndex == 1) {
                              Hint.x = panel.startTabPos + 10;
                              Hint.y = 65;
                           }
                        }

                        if (j == 4) {
                           if (panel.isShow) {
                              Hint.x = panel.left.x + 5;
                              Hint.y = panel.left.y + 5;
                           } else if (menu.showMenu) {
                              Hint.x = w / 2;
                              Hint.y = h - 20;
                           } else {
                              Hint.clickNpc();
                           }
                        }

                        if (j == 5) {
                           Hint.clickNpc();
                        }
                        break label391;
                     }

                     Hint.x = w / 2;
                     Hint.y = h - 15;
                     break label391;
                  case 1:
                     if (ChatPopup.currChatPopup == null && Char.myCharz().statusMe != 14) {
                        if (j == 0) {
                           if (TileMap.isOfflineMap()) {
                              Hint.clickPopup(0);
                           } else {
                              Hint.clickMob();
                           }
                        }

                        if (j == 1) {
                           if (!TileMap.isOfflineMap()) {
                              Hint.clickPopup(1);
                           } else {
                              Hint.clickNpc();
                           }
                        }
                        break label391;
                     }

                     Hint.x = w / 2;
                     Hint.y = h - 15;
                     break label391;
                  case 2:
                     if (ChatPopup.currChatPopup != null || Char.myCharz().statusMe == 14) {
                        Hint.x = w / 2;
                        Hint.y = h - 15;
                        break label391;
                     }

                     if (j == 0) {
                        if (!TileMap.isOfflineMap()) {
                           Hint.isViewMap = true;
                        }

                        if (!panel.isShow) {
                           if (!Hint.isViewMap) {
                              Hint.x = GameScr.gI().cmdMenu.x;
                              Hint.y = GameScr.gI().cmdMenu.y + 13;
                              Hint.handDirection = 1;
                           } else {
                              if (GameScr.getTaskMapId() == TileMap.mapID) {
                                 if (!Hint.clickItemMap()) {
                                    Hint.clickMob();
                                 }
                              } else {
                                 Hint.clickPopup(0);
                              }

                              if (Hint.isViewMap) {
                                 Hint.isCloseMap = true;
                              }
                           }
                        } else if (!Hint.isViewMap) {
                           if (panel.currentTabIndex == 0) {
                              i = h > 300 ? 15 : 10;
                              Hint.x = panel.xScroll + panel.wScroll / 2;
                              Hint.y = panel.yScroll + panel.hScroll - i;
                           } else {
                              Hint.x = panel.startTabPos + 10;
                              Hint.y = 65;
                           }
                        } else if (!Hint.isCloseMap) {
                           Hint.x = panel.left.x + 5;
                           Hint.y = panel.left.y + 5;
                        } else {
                           Hint.isShow = false;
                        }

                        if (Char.myCharz().cMP <= 0L) {
                           Hint.x = GameScr.xHP + 5;
                           Hint.y = GameScr.yHP + 13;
                           Hint.isCamera = false;
                        }
                     }

                     if (j != 1) {
                        break label391;
                     }
                     break;
                  case 3:
                     if (ChatPopup.currChatPopup == null && Char.myCharz().statusMe != 14) {
                        if (j == 0) {
                           if (!panel.isShow) {
                              if (!Hint.isViewPotential) {
                                 Hint.x = GameScr.gI().cmdMenu.x;
                                 Hint.y = GameScr.gI().cmdMenu.y + 13;
                                 Hint.handDirection = 1;
                              } else {
                                 if (GameScr.getTaskMapId() == TileMap.mapID) {
                                    if (!Hint.clickItemMap()) {
                                       Hint.clickMob();
                                    }
                                 } else {
                                    Hint.clickPopup(0);
                                 }

                                 if (Hint.isViewMap) {
                                    Hint.isCloseMap = true;
                                 }
                              }
                           } else if (!Hint.isViewPotential) {
                              Hint.x = panel.xScroll + 10 + 108 - 18;
                              Hint.y = 65;
                           } else if (!Hint.isCloseMap) {
                              Hint.x = panel.left.x + 5;
                              Hint.y = panel.left.y + 5;
                           } else {
                              Hint.isShow = false;
                           }

                           if (Char.myCharz().cMP <= 0L) {
                              Hint.x = GameScr.xHP + 5;
                              Hint.y = GameScr.yHP + 13;
                              Hint.isCamera = false;
                           }
                        } else {
                           Hint.isShow = false;
                           Hint.isPaintArrow = false;
                        }
                        break label391;
                     }

                     Hint.x = w / 2;
                     Hint.y = h - 15;
                     break label391;
                  default:
                     if (Char.myCharz().taskMaint.taskId == 9 && Char.myCharz().taskMaint.index == 2) {
                        for (int k = 0; k < PopUp.vPopups.size(); k++) {
                           PopUp popup;
                           if ((popup = (PopUp)PopUp.vPopups.elementAt(k)).cy <= 24) {
                              Hint.x = popup.cx + popup.sayWidth / 2;
                              Hint.y = popup.cy + 30;
                              Hint.isCamera = true;
                              Hint.isShow = false;
                              Hint.isPaintArrow = true;
                              break label391;
                           }
                        }
                     }

                     Hint.isShow = false;
                     Hint.isPaintArrow = false;
                     break label391;
               }
            }

            Hint.isShow = false;
            Hint.isPaintArrow = false;
         }

         int i1 = Hint.handDirection == 0 ? 2 : -2;
         if (!Hint.trans) {
            Hint.paintFlare = false;
            if (++Hint.t == 50) {
               Hint.t = 0;
               Hint.trans = true;
            }
         } else {
            Hint.t++;
            if (Hint.type == 0) {
               if (Hint.t == 2) {
                  Hint.x += i1 * 2;
                  Hint.y -= 4;
                  Hint.paintFlare = true;
               }

               if (Hint.t == 4) {
                  Hint.x -= i1 * 2;
                  Hint.y += 4;
                  Hint.trans = false;
                  Hint.paintFlare = false;
                  Hint.t = 0;
               }

               if (Hint.t > 4) {
                  Hint.trans = false;
               }
            }

            if (Hint.type == 1) {
               if (Hint.t == 2) {
                  if (isTouch) {
                     GameScr.startFlyText(mResources.doubleTap, Hint.x, Hint.y + 10, 0, 20, 7);
                  }

                  Hint.paintFlare = true;
                  Hint.x += i1 * 2;
                  Hint.y -= 4;
               }

               if (Hint.t == 4) {
                  Hint.paintFlare = false;
                  Hint.x -= i1;
                  Hint.y += 2;
               }

               if (Hint.t == 6) {
                  Hint.paintFlare = true;
                  Hint.x += i1;
                  Hint.y -= 2;
               }

               if (Hint.t == 8) {
                  Hint.paintFlare = false;
                  Hint.x -= i1;
                  Hint.y += 2;
               }

               if (Hint.t == 10) {
                  Hint.x -= i1;
                  Hint.y += 2;
                  Hint.trans = false;
                  Hint.t = 0;
               }
            }
         }

         SoundMn.gI();
      }

      System.currentTimeMillis();
      InfoDlg.update();
      if (this.isResetToLoginScr) {
         this.isResetToLoginScr = false;
         resetToLoginScr();
      }

      if (currentScreen != null
         && currentScreen instanceof GameScr
         && (xThongBaoTranslate = xThongBaoTranslate + (runTextSpeed << 1)) - Panel.imgNew.getWidth() <= 60) {
         runTextSpeed = 0;
         this.tickWaitThongBao++;
         if (this.tickWaitThongBao > 150) {
            this.tickWaitThongBao = 0;
            thongBaoTest = null;
         }
      }

      if (currentScreen != null && currentScreen.equals(GameScr.gI())) {
         if (GameScr.info1 != null) {
            GameScr.info1.update();
         }

         if (GameScr.info2 != null) {
            GameScr.info2.update();
         }
      }

      isPointerSelect = false;
   }

   public static boolean isPointerHoldIn(int x, int y, int width, int height) {
      return !isPointerDown && !isPointerJustRelease ? false : px >= x && px <= x + width && py >= y && py <= y + height;
   }

   public static void startOK(String info, int actionID, Object p) {
      msgdlg.setInfo(info, (Command)null, new Command(mResources.OK, instance, actionID, null), (Command)null);
      msgdlg.show();
   }

   public static void paintShukiren(int x, int y, mGraphics graphics) {
      int i = shurikenTick % (mSystem.clientType == 7 ? 8 : 9);
      if (++shurikenTick == 1000) {
         shurikenTick = 0;
      }

      graphics.drawRegion(imgShuriken, 0, i << 4, 16, 16, 0, x, y, 3);
   }

   public static void endDlg() {
      currentDialog = null;
      InfoDlg.hide();
   }

   public static void startOKDlg(String info) {
      AutoUpPotential.checkStopMessage(info);
      if (!info.startsWith("Bạn không thể đổi khu vực này")
         && !info.startsWith("Không thể đổi khu vực trong map này")
         && !info.startsWith("Không thể chuyển khu vực.")
         && !info.startsWith("Không thể đổi khu vực")
         && !info.startsWith("Can not change zone in this map")
         && !info.startsWith("Tidak bisa")) {
         msgdlg.setInfo(info, (Command)null, new Command(mResources.OK, instance, 8882, null), (Command)null);
         currentDialog = msgdlg;
      }
   }

   public final void updateDust() {
      if (!lowGraphic) {
         try {
            for (int i = 0; i < 2; i++) {
               if (this.dustState[i] != -1) {
                  this.dustState[i]++;
                  if (this.dustState[i] >= 5) {
                     this.dustState[i] = -1;
                  }

                  if (i == 0) {
                     this.dustX[i]--;
                  } else {
                     this.dustX[i]++;
                  }

                  this.dustY[i]--;
               }
            }
         } catch (Exception exception) {
         }
      }
   }
}
