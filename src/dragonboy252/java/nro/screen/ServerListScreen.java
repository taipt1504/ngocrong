package nro.screen;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.EffectManager;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.net.Service;
import nro.net.Session_ME;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.InfoDlg;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.Rms;
import nro.util.mResources;
import nro.util.mSystem;

public final class ServerListScreen extends mScreen implements IActionListener {
   public static String smartPhoneVN = "Vũ trụ 1:dragon1.teamobi.com:14445:0:0:0,Vũ trụ 2:dragon2.teamobi.com:14445:0:0:0,Vũ trụ 3:dragon3.teamobi.com:14445:0:0:0,Vũ trụ 4:dragon4.teamobi.com:14445:0:0:0,Vũ trụ 5:dragon5.teamobi.com:14445:0:0:0,Vũ trụ 6:dragon6.teamobi.com:14445:0:0:0,Vũ trụ 7:dragon7.teamobi.com:14445:0:0:0,Vũ trụ 8:dragon10.teamobi.com:14446:0:0:0,Vũ trụ 9:dragon10.teamobi.com:14447:0:0:0,Vũ trụ 10:dragon10.teamobi.com:14445:0:0:0,Vũ trụ 11:dragon11.teamobi.com:14445:0:0:0,Võ đài liên vũ trụ:dragonwar.teamobi.com:20000:0:0:0,Universe 1:dragon.indonaga.com:14445:1:0:0,Naga:dragon.indonaga.com:14446:2:0:0,0,0";
   // the list the official server sent on 2026-10-23 (22 servers): a new slot that cannot reach the first server
   // still knows Vũ trụ 12-15
   public static String javaVN = "Vũ trụ 1:112.213.94.23:14445:0:0:0,Vũ trụ 2:27.0.14.69:14445:0:0:0,Vũ trụ 3:112.213.85.88:14445:0:0:0,Vũ trụ 4:27.0.12.164:14445:0:0:0,Vũ trụ 5:27.0.12.16:14445:0:0:0,Vũ trụ 6:27.0.12.173:14445:0:0:0,Vũ trụ 7:112.213.94.223:14445:0:0:0,Vũ trụ 8:27.0.14.66:14446:0:0:0,Vũ trụ 9:27.0.14.66:14447:0:0:0,Vũ trụ 10:27.0.14.66:14445:0:0:0,Vũ trụ 11:112.213.85.35:14445:0:0:0,Vũ trụ 12:dragon12.teamobi.com:14445:0:0:0,Võ đài liên vũ trụ:27.0.12.173:20000:0:0:0,Universe 1:52.74.230.22:14445:1:0:0,Naga:52.74.230.22:14446:2:0:0,Super 1:112.213.85.35:14446:0:1:0,Super 2:103.77.167.153:17001:0:1:0,Vũ trụ 13:27.0.12.164:14446:0:0:0,VIP 2:112.213.85.35:18001:0:0:0,Vũ trụ 14:27.0.12.16:18001:0:0:0,Vũ trụ 15:210.211.109.199:14445:0:0:1,Super 3:103.77.166.230:17001:0:1:1,0,0";
   public static String smartPhoneE = "Naga:dragon.indonaga.com:14446:2:0:0,2,0";
   public static String javaE = "Naga:52.74.230.22:14446:2:0:0,2,0";
   public static String smartPhoneIn = "Universe 1:dragon.indonaga.com:14445:1:0:0,1,0";
   public static int selected;
   public static String javaIn = "Universe 1:52.74.230.22:14445:1:0:0,1,0";
   public static String linkDefault = javaVN;
   public static String rmsServerList = "NRlink3";
   public static boolean isGetData = false;
   public static int flagServer = -1;
   public static boolean isAutoConect = true;
   public static String rmsSvSelect = "svselect";
   public static String rmsExtraLink = "NRlink_extra";
   public static int ipSelect;
   public static int nBig;
   public static byte[] typeClass;
   public static boolean stopDownload;
   public static boolean hasExtraChar;
   public static byte serverPriority;
   public static String[] nameServer;
   public static byte[] typeSv;
   public static short[] port;
   public static Command cmdDownload;
   public static int demPercent;
   public static int percent;
   public static int tWaitToLogin;
   public static String[] address;
   public static boolean bigOk;
   public static Char[] listChar;
   public static boolean loadScreen;
   public static boolean isWait;
   public static String linkweb;
   public static byte[] language;
   public static boolean waitToLogin;
   public static byte[] isNew;
   public static long timeReconnect;
   public Command cmdCallHotline;
   public int nCmdPlay;
   public Command[] cmd;

   public void updateCenterCommand() {
      Res.outz("load Screen= " + loadScreen + " select= " + selected);
      if (loadScreen) {
         super.center = new Command("", this, this.cmd[selected].idAction, null);
      } else {
         super.center = cmdDownload;
      }
   }

   public static void saveIP() {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);

      try {
         dataoutputstream.writeByte(mResources.language);
         dataoutputstream.writeByte(nameServer.length);

         for (int i = 0; i < nameServer.length; i++) {
            dataoutputstream.writeUTF(nameServer[i]);
            dataoutputstream.writeUTF(address[i]);
            dataoutputstream.writeShort(port[i]);
            dataoutputstream.writeByte(language[i]);

            try {
               dataoutputstream.writeByte(typeSv[i]);
            } catch (Exception exception1) {
               dataoutputstream.writeByte(0);
            }

            try {
               dataoutputstream.writeByte(isNew[i]);
            } catch (Exception exception) {
               dataoutputstream.writeByte(0);
            }
         }

         dataoutputstream.writeByte(serverPriority);
         Rms.saveRMS(rmsServerList, bytearrayoutputstream.toByteArray());
         dataoutputstream.close();
         SplashScr.loadIP();
      } catch (Exception exception2) {
         exception2.printStackTrace();
      }
   }

   public static void paintLoadingStatus(mGraphics g) {
   }

   public final void update() {
      if (waitToLogin) {
         if (++tWaitToLogin == 50) {
            GameCanvas.serverScreen.selectServer();
            waitToLogin = false;
         }

         if (tWaitToLogin == 100) {
            if (GameCanvas.loginScr == null) {
               GameCanvas.loginScr = new LoginScr();
            }

            GameCanvas.loginScr.doLogin();
            Service.gI().finishUpdate();
            waitToLogin = false;
         }
      }

      for (int i = 0; i < this.cmd.length; i++) {
         if (i == selected) {
            this.cmd[i].isFocus = true;
         } else {
            this.cmd[i].isFocus = false;
         }
      }

      GameScr.cmx++;
      if (!loadScreen && (bigOk || percent == 100)) {
         cmdDownload = null;
      }

      super.update();
      if (!Char.isLoadingMap && loadScreen && isAutoConect && GameCanvas.currentScreen == this) {
         if (!Session_ME.gI().isConnected()) {
            if (mSystem.currentTimeMillis() <= timeReconnect) {
               return;
            }

            setIpSelect(ipSelect, true);
            Session_ME.gI().close();
            connectSelectedServer();
         }

         timeReconnect = mSystem.currentTimeMillis() + 5000L;
      }
   }

   public final void selectServer() {
      Session_ME.gI().close();
      TaiptMidlet.IP = address[ipSelect];
      TaiptMidlet.PORT = port[ipSelect];
      Rms.saveRMSInt(rmsSvSelect, ipSelect);
      if (language[ipSelect] != mResources.language) {
         mResources.loadLanguague(language[ipSelect]);
      }

      LoginScr.serverName = nameServer[ipSelect];
      this.initCommand();
      loadScreen = true;
      flagServer = -1;
      isAutoConect = true;
   }

   public final void show() {
      GameScr.cmy = 0;
      GameScr.cmx = 0;
      this.initCommand();
      isWait = false;
      GameCanvas.loginScr = null;
      String s;
      if (((s = Rms.loadRMSString(Rms.rmsResVersion)) != null && s != "" ? Integer.parseInt(s) : -1) > 0) {
         loadScreen = true;
         GameCanvas.loadBG(0);
      }

      bigOk = true;
      this.cmd[2 + this.nCmdPlay].caption = mResources.server + ": " + nameServer[ipSelect];
      super.center = new Command("", this, this.cmd[selected].idAction, null);
      this.cmd[1 + this.nCmdPlay].caption = mResources.changeAccount;
      if (this.cmd.length == 4 + this.nCmdPlay) {
         this.cmd[3 + this.nCmdPlay].caption = mResources.option;
      }

      super.switchToMe();
   }

   public static void getServerList(String str) {
      String[] astring = Res.split(str.trim(), ",", 0);
      Res.outz(">>> getServerList= " + str);
      mResources.loadLanguague(Byte.parseByte(astring[astring.length - 2]));
      nameServer = new String[astring.length - 2];
      address = new String[astring.length - 2];
      port = new short[astring.length - 2];
      language = new byte[astring.length - 2];
      typeSv = new byte[astring.length - 2];
      isNew = new byte[astring.length - 2];

      for (int i = 0; i < astring.length - 2; i++) {
         String[] astring1 = Res.split(astring[i].trim(), ":", 0);
         nameServer[i] = astring1[0];
         address[i] = astring1[1];
         port[i] = Short.parseShort(astring1[2]);
         language[i] = Byte.parseByte(astring1[3].trim());

         try {
            typeSv[i] = Byte.parseByte(astring1[4].trim());
         } catch (Exception exception1) {
            typeSv[i] = 0;
         }

         try {
            isNew[i] = Byte.parseByte(astring1[5].trim());
         } catch (Exception exception) {
            isNew[i] = 0;
         }
      }

      serverPriority = Byte.parseByte(astring[astring.length - 1]);
      Res.outz(">>> getServerList= serverPriority: " + serverPriority);
      saveIP();
   }

   public final void show2() {
      GameScr.cmx = 0;
      GameScr.cmy = 0;
      this.initCommand();
      loadScreen = false;
      percent = 0;
      bigOk = false;
      isGetData = false;
      demPercent = 0;
      Char.isLoadingMap = false;
      if (!loadScreen) {
         (cmdDownload = new Command(mResources.downloadData, this, 2, null)).isFocus = true;
         cmdDownload.x = GameCanvas.w / 2 - mScreen.cmdW / 2;
         cmdDownload.y = GameCanvas.hh + 45;
         if (cmdDownload.y > GameCanvas.h - 26) {
            cmdDownload.y = GameCanvas.h - 26;
         }
      }

      if (!GameCanvas.isTouch) {
         selected = 0;
         this.updateCenterCommand();
      }

      super.switchToMe();
   }

   public final void switchToMe() {
      EffectManager.removeAllEffects();
      GameScr.cmy = 0;
      GameScr.cmx = 0;
      this.initCommand();
      isWait = false;
      GameCanvas.loginScr = null;
      String s;
      if (((s = Rms.loadRMSString(Rms.rmsResVersion)) != null && s != "" ? Integer.parseInt(s) : -1) > 0) {
         loadScreen = true;
         GameCanvas.loadBG(0);
      }

      bigOk = true;
      this.cmd[2 + this.nCmdPlay].caption = mResources.server + ": " + nameServer[ipSelect];
      super.center = new Command("", this, this.cmd[selected].idAction, null);
      this.cmd[1 + this.nCmdPlay].caption = mResources.changeAccount;
      if (this.cmd.length == 4 + this.nCmdPlay) {
         this.cmd[3 + this.nCmdPlay].caption = mResources.option;
      }

      Char.isLoadingMap = false;
      mSystem.resetCurInapp();
      super.switchToMe();
   }

   public final void updateKey() {
      if (GameCanvas.isTouch) {
         if (this.cmdCallHotline != null && this.cmdCallHotline.isPointerPressInside()) {
            this.cmdCallHotline.performAction();
         }

         if (!loadScreen) {
            if (cmdDownload != null && cmdDownload.isPointerPressInside()) {
               cmdDownload.performAction();
            }

            super.updateKey();
            return;
         }

         int i = this.cmd.length;

         for (int j = 0; j < i; j++) {
            if (this.cmd[j] != null && this.cmd[j].isPointerPressInside()) {
               this.cmd[j].performAction();
            }
         }
      } else {
         if (mSystem.clientType == 1 && GameCanvas.keyPressed[13]) {
            GameCanvas.keyPressed[13] = false;
            this.cmdCallHotline.performAction();
         }

         if (loadScreen) {
            if (GameCanvas.keyPressed[8]) {
               int k = this.cmd.length - 1;
               GameCanvas.keyPressed[8] = false;
               if (++selected > k) {
                  selected = 0;
               }

               this.updateCenterCommand();
            }

            if (GameCanvas.keyPressed[2]) {
               int l = this.cmd.length - 1;
               GameCanvas.keyPressed[2] = false;
               if (--selected < 0) {
                  selected = l;
               }

               this.updateCenterCommand();
            }
         }
      }

      super.updateKey();
   }

   public static void setIpSelect(int index, boolean isSave) {
      ipSelect = index;
      if (isSave) {
         Rms.saveRMSInt(rmsSvSelect, ipSelect);
         Res.err("2>>>saveRMSInt:  RMS_svselect == " + ipSelect);
      }
   }

   public final void cancel() {
      if (GameCanvas.serverScreen == null) {
         GameCanvas.serverScreen = new ServerListScreen();
      }

      demPercent = 0;
      percent = 0;
      stopDownload = true;
      GameCanvas.serverScreen.show2();
      isGetData = false;
      cmdDownload.isFocus = true;
      super.center = new Command("", this, 2, null);
   }

   public static void connectSelectedServer() {
      TaiptMidlet.IP = address[ipSelect];
      TaiptMidlet.PORT = port[ipSelect];
      mResources.loadLanguague(language[ipSelect]);
      LoginScr.serverName = nameServer[ipSelect];
      GameCanvas.connect();
   }

   public final void paint(mGraphics g) {
      if (!loadScreen) {
         g.setColor(0);
         g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
      } else {
         GameCanvas.paintBGGameScr(g);
      }

      mFont.tahoma_7_white.drawString(g, "v2.5.2(" + mGraphics.zoomLevel + ")", GameCanvas.w - 2, 17, 1, mFont.tahoma_7_grey);

      try {
         String s = "";
         if (flagServer == 0) {
            new StringBuffer(String.valueOf(s)).append(nameServer[ipSelect]).append(" disconnect").toString();
         } else {
            new StringBuffer(String.valueOf(s)).append(nameServer[ipSelect]).append(" connected").toString();
         }
      } catch (Exception exception) {
      }

      if (isGetData && !loadScreen) {
         mFont.tahoma_7_white.drawString(g, linkweb, GameCanvas.w - 2, 2, 1, mFont.tahoma_7_grey);
      } else if (mSystem.clientType == 1 && !GameCanvas.isTouch) {
         mFont.tahoma_7_white.drawString(g, linkweb, GameCanvas.w - 2, GameCanvas.h - 15, 1, mFont.tahoma_7_grey);
      } else {
         mFont.tahoma_7_white.drawString(g, linkweb, GameCanvas.w - 2, 2, 1, mFont.tahoma_7_grey);
      }

      if (!loadScreen) {
         if (!bigOk) {
            g.drawImage(LoginScr.imgTitle, GameCanvas.hw, GameCanvas.hh - 32, 3);
            if (isGetData) {
               if (cmdDownload != null) {
                  cmdDownload.paint(g);
               }

               g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
               mFont.tahoma_7b_white.drawString(g, mResources.loading + percent + "%", GameCanvas.w / 2, GameCanvas.hh + 24, 2);
               GameScr.paintOngMauPercent(GameScr.frBarPow0, GameScr.frBarPow1, GameScr.frBarPow2, GameCanvas.w / 2 - 50, GameCanvas.hh + 45, 100, 100.0F, g);
               GameScr.paintOngMauPercent(
                  GameScr.frBarPow20, GameScr.frBarPow21, GameScr.frBarPow22, GameCanvas.w / 2 - 50, GameCanvas.hh + 45, 100, percent, g
               );
               return;
            }

            mFont.tahoma_7b_white.drawString(g, mResources.pleaseDownloadData, GameCanvas.hw, GameCanvas.hh + 24, 2);
            if (cmdDownload != null) {
               cmdDownload.paint(g);
               return;
            }
         }
      } else {
         int j;
         if ((j = GameCanvas.hh - 15 * this.cmd.length - 15) < 25) {
            j = 25;
         }

         if (LoginScr.imgTitle != null) {
            g.drawImage(LoginScr.imgTitle, GameCanvas.hw, j, 3);
         }

         j = this.cmd.length;

         for (int i = 0; i < j; i++) {
            this.cmd[i].paint(g);
         }

         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         if (mGraphics.zoomLevel == 1) {
            if (flagServer == -1) {
               if (GameCanvas.gameTick % 20 > 10) {
                  g.drawRegion(
                     GameScr.imgRoomStat,
                     0,
                     14,
                     7,
                     7,
                     0,
                     (GameCanvas.w - mFont.tahoma_7b_dark.getWidth(this.cmd[2 + this.nCmdPlay].caption) >> 1) - 10,
                     this.cmd[2 + this.nCmdPlay].y + 10,
                     0
                  );
                  return;
               }
            } else {
               g.drawRegion(
                  GameScr.imgRoomStat,
                  0,
                  flagServer * 7,
                  7,
                  7,
                  0,
                  (GameCanvas.w - mFont.tahoma_7b_dark.getWidth(this.cmd[2 + this.nCmdPlay].caption) >> 1) - 10,
                  this.cmd[2 + this.nCmdPlay].y + 9,
                  0
               );
            }
         }
      }
   }

   public final void perform(int idAction, Object p) {
      Res.outz("perform trong ServerListScreen" + idAction);
      if (idAction == 1000) {
         GameCanvas.connect();
      }

      if (idAction == 1 || idAction == 4) {
         Session_ME.gI().close();
         isAutoConect = false;
         loadScreen = true;
         flagServer = 0;
         isGetData = false;
         Rms.clearAll();
         this.switchToMe();
      }

      if (idAction == 2) {
         stopDownload = false;
         (cmdDownload = new Command(mResources.cancel2, this, 4, null)).x = GameCanvas.w / 2 - mScreen.cmdW / 2;
         cmdDownload.y = GameCanvas.hh + 65;
         super.right = null;
         if (!GameCanvas.isTouch) {
            cmdDownload.x = GameCanvas.w / 2 - mScreen.cmdW / 2;
            cmdDownload.y = GameCanvas.h - mScreen.cmdH - 1;
         }

         super.center = new Command("", this, 4, null);
         if (!isGetData) {
            Service.gI().getResource((byte)1, (MyVector)null);
            if (!GameCanvas.isTouch) {
               cmdDownload.isFocus = true;
               super.center = new Command("", this, 4, null);
            }

            isGetData = true;
         }
      }

      if (idAction == 3) {
         loginSelectedServer();
      }

      if (idAction == 10100) {
         if (GameCanvas.loginScr == null) {
            GameCanvas.loginScr = new LoginScr();
         }

         GameCanvas.loginScr.switchToMe();
         GameCanvas.connect();
         Service.gI().login2("");
         Res.outz("tao user ao");
         GameCanvas.startWaitDlg();
         LoginScr.serverName = nameServer[ipSelect];
      }

      if (idAction == 5) {
         doUpdateServer();
         if (nameServer.length == 1) {
            return;
         }

         MyVector myvector = new MyVector("");

         for (int i = 0; i < nameServer.length; i++) {
            myvector.addElement(new Command(nameServer[i], this, 6, null));
         }

         GameCanvas.menu.startAt(myvector);
         if (!GameCanvas.isTouch) {
            GameCanvas.menu.menuSelectedItem = ipSelect;
         }
      }

      if (idAction == 6) {
         setIpSelect(GameCanvas.menu.menuSelectedItem, false);
         this.selectServer();
      }

      if (idAction == 7) {
         if (GameCanvas.loginScr == null) {
            GameCanvas.loginScr = new LoginScr();
         }

         GameCanvas.loginScr.switchToMe();
      }

      if (idAction == 8) {
         boolean flag = Rms.loadRMSInt("lowGraphic") == 1;
         MyVector myvector1;
         (myvector1 = new MyVector("cau hinh")).addElement(new Command(mResources.lowConfig, this, 9, null));
         myvector1.addElement(new Command(mResources.highConfig, this, 10, null));
         GameCanvas.menu.startAt(myvector1);
         if (flag) {
            GameCanvas.menu.menuSelectedItem = 0;
         } else {
            GameCanvas.menu.menuSelectedItem = 1;
         }
      }

      if (idAction == 9) {
         Rms.saveRMSInt("lowGraphic", 1);
         GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
      }

      if (idAction == 10) {
         Rms.saveRMSInt("lowGraphic", 0);
         GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
      }

      if (idAction == 11) {
         if (GameCanvas.loginScr == null) {
            GameCanvas.loginScr = new LoginScr();
         }

         GameCanvas.loginScr.switchToMe();
         String s;
         if ((s = Rms.loadRMSString(Rms.rmsUserAo + ipSelect)) != null && !s.equals("")) {
            GameCanvas.loginScr.isLogin2 = true;
            GameCanvas.connect();
            Service.gI().setClientType();
            Service.gI().login(s, "", "2.5.2", (byte)1);
         } else {
            Service.gI().login2("");
         }

         GameCanvas.startWaitDlg(mResources.pleaseWait);
         Res.outz("tao user ao");
      }

      if (idAction == 12) {
         TaiptMidlet.instance.exit();
      }

      if (idAction == 13 && (!isGetData || loadScreen)) {
         switch (mSystem.clientType) {
            case 1:
               mSystem.openHotlineUrl();
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
         }
      }

      if (idAction == 14) {
         Command command = new Command(mResources.YES, GameCanvas.serverScreen, 15, null);
         Command command1 = new Command(mResources.NO, GameCanvas.serverScreen, 16, null);
         GameCanvas.startYesNoDlg(mResources.deleteDataNotice, command, command1);
      }

      if (idAction == 15) {
         Rms.clearAll();
         GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
      }

      if (idAction == 16) {
         InfoDlg.hide();
         GameCanvas.currentDialog = null;
      }

      if (idAction == 17) {
         if (GameCanvas.serverScr == null) {
            GameCanvas.serverScr = new ServerScr();
         }

         GameCanvas.serverScr.switchToMe();
      }

      if (idAction == 18) {
         GameCanvas.endDlg();
         InfoDlg.hide();
         if (GameCanvas.serverScr == null) {
            GameCanvas.serverScr = new ServerScr();
         }

         GameCanvas.serverScr.switchToMe();
      }

      if (idAction == 19) {
         if (mSystem.clientType == 1) {
            InfoDlg.hide();
            GameCanvas.currentDialog = null;
            return;
         }

         flagServer = 0;
         isAutoConect = true;
      }
   }

   public static void saveExtraLink() {
      if (typeClass != null) {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);

         try {
            dataoutputstream.writeByte((byte)typeClass.length);

            for (int i = 0; i < typeClass.length; i++) {
               dataoutputstream.writeByte(typeClass[i]);
               if (typeClass[i] >= 0 && listChar != null && listChar[i] != null) {
                  dataoutputstream.writeShort((short)listChar[i].head);
                  dataoutputstream.writeShort((short)listChar[i].body);
                  dataoutputstream.writeShort((short)listChar[i].leg);
                  dataoutputstream.writeShort((short)listChar[i].bag);
                  dataoutputstream.writeUTF(listChar[i].cName);
               }
            }

            Rms.saveRMS(rmsExtraLink, bytearrayoutputstream.toByteArray());
            dataoutputstream.close();
            SplashScr.loadIP();
         } catch (Exception exception) {
         }
      }
   }

   public ServerListScreen() {
      System.getProperty("com.sonyericsson.imei");
      this.initCommand();
      if (!GameCanvas.isTouch) {
         selected = 0;
         this.updateCenterCommand();
      }

      GameScr.loadCamera(-1, -1);
      GameScr.cmx = 100;
      GameScr.cmy = 200;
      if (this.cmdCallHotline == null) {
         this.cmdCallHotline = new Command("Gọi hotline", this, 13, null);
         this.cmdCallHotline.x = GameCanvas.w - 75;
         if (mSystem.clientType == 1 && !GameCanvas.isTouch) {
            this.cmdCallHotline.y = GameCanvas.h - 20;
         } else {
            this.cmdCallHotline.y = 8;
         }
      }

      boolean flag = false;
      if (flag) {
         linkDefault = javaIn;
         if (mSystem.clientType == 1) {
            linkDefault = javaIn;
         } else {
            linkDefault = smartPhoneIn;
         }
      } else {
         linkDefault = javaVN;
         if (mSystem.clientType == 1) {
            linkDefault = javaVN;
         } else {
            linkDefault = smartPhoneVN;
         }
      }
   }

   public static void loadIP() {
      byte[] abyte;
      if ((abyte = Rms.loadRMS(rmsServerList)) == null) {
         getServerList(linkDefault);
      } else {
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
         DataInputStream datainputstream = new DataInputStream(bytearrayinputstream);

         try {
            mResources.loadLanguague(datainputstream.readByte());
            byte b0;
            nameServer = new String[b0 = datainputstream.readByte()];
            address = new String[b0];
            port = new short[b0];
            language = new byte[b0];
            typeSv = new byte[b0];
            isNew = new byte[b0];

            for (int i = 0; i < b0; i++) {
               nameServer[i] = datainputstream.readUTF();
               address[i] = datainputstream.readUTF();
               port[i] = datainputstream.readShort();
               language[i] = datainputstream.readByte();

               try {
                  typeSv[i] = datainputstream.readByte();
               } catch (Exception exception1) {
                  typeSv[i] = 0;
               }

               try {
                  isNew[i] = datainputstream.readByte();
               } catch (Exception exception) {
                  isNew[i] = 0;
               }
            }

            serverPriority = datainputstream.readByte();
            datainputstream.close();
            SplashScr.loadIP();
         } catch (IOException ioexception) {
         }
      }
   }

   public static void updateLoadingStatus() {
   }

   public static void doUpdateServer() {
      getServerList(linkDefault);
   }

   public static void loginSelectedServer() {
      if (GameCanvas.loginScr == null) {
         GameCanvas.loginScr = new LoginScr();
      }

      GameCanvas.loginScr.switchToMe();
      boolean flag = false;
      boolean flag1 = false;
      String s = Rms.loadRMSString(Rms.rmsUserAo + ipSelect);

      try {
         if (!Rms.loadRMSString(Rms.rmsAcc).equals("")) {
            flag = true;
         }

         if (!s.equals("")) {
            flag1 = true;
         }
      } catch (Exception exception) {
      }

      GameCanvas.connect();
      Service.gI().setClientType();
      if (!flag && !flag1) {
         GameCanvas.connect();
         if (s != null && !s.equals("")) {
            GameCanvas.loginScr.isLogin2 = true;
            Service.gI().login(s, "", "2.5.2", (byte)1);
         } else {
            Service.gI().login2("");
         }

         Rms.saveRMSInt(rmsSvSelect, ipSelect);
         if (Session_ME.gI().connected) {
            GameCanvas.startWaitDlg();
         } else {
            GameCanvas.startOK(mResources.plsRestartGame, 8884, null);
         }
      } else {
         GameCanvas.loginScr.doLogin();
      }

      LoginScr.serverName = nameServer[ipSelect];
   }

   public void initCommand() {
      this.nCmdPlay = 0;
      String s;
      if ((s = Rms.loadRMSString(Rms.rmsAcc)) == null
         ? Rms.loadRMS(Rms.rmsUserAo + ipSelect) != null
         : !s.equals("") || Rms.loadRMS(Rms.rmsUserAo + ipSelect) != null) {
         this.nCmdPlay = 1;
      }

      int i = mGraphics.zoomLevel;
      boolean flag = true;
      this.cmd = new Command[4 + this.nCmdPlay];
      int j = GameCanvas.hh - 15 * this.cmd.length + 28;

      for (int k = 0; k < this.cmd.length; k++) {
         switch (k) {
            case 0:
               this.cmd[0] = new Command("", this, 3, null);
               if (s == null) {
                  this.cmd[0].caption = mResources.newPlay;
                  if (Rms.loadRMS(Rms.rmsUserAo + ipSelect) != null) {
                     this.cmd[0].caption = mResources.continuePlay;
                  }
               } else if (s.equals("")) {
                  this.cmd[0].caption = mResources.newPlay;
                  if (Rms.loadRMS(Rms.rmsUserAo + ipSelect) != null) {
                     this.cmd[0].caption = mResources.continuePlay;
                  }
               } else {
                  this.cmd[0].caption = mResources.playAccount + ": " + nro.hook.ui.LoginMask.shown(s); // Control Manager: LoginMask
                  if (this.cmd[0].caption.length() > 23) {
                     this.cmd[0].caption = this.cmd[0].caption.substring(0, 23);
                     Command command = this.cmd[0];
                     command.caption = command.caption + "...";
                  }
               }
               break;
            case 1:
               if (this.nCmdPlay == 1) {
                  this.cmd[1] = new Command("", this, 10100, null);
                  this.cmd[1].caption = mResources.newPlay;
               } else {
                  this.cmd[1] = new Command(mResources.changeAccount, this, 7, null);
               }
               break;
            case 2:
               if (this.nCmdPlay == 1) {
                  this.cmd[2] = new Command(mResources.changeAccount, this, 7, null);
               } else {
                  this.cmd[2] = new Command("", this, 17, null);
               }
               break;
            case 3:
               if (this.nCmdPlay == 1) {
                  this.cmd[3] = new Command("", this, 17, null);
               } else {
                  this.cmd[3] = new Command(mResources.option, this, 8, null);
               }
               break;
            case 4:
               this.cmd[4] = new Command(mResources.option, this, 8, null);
         }

         this.cmd[k].y = j;
         this.cmd[k].setType();
         this.cmd[k].x = (GameCanvas.w - this.cmd[k].w) / 2;
         j += 30;
      }
   }
}
