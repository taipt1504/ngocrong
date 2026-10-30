package nro.screen;

import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.FireWorkMn;
import nro.gfx.Small;
import nro.gfx.SmallImage;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.BgItem;
import nro.map.MapTemplate;
import nro.map.TileMap;
import nro.model.Char;
import nro.net.Controller;
import nro.net.Service;
import nro.net.Session_ME;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.util.MyVector;
import nro.util.mResources;
import nro.util.mSystem;

public final class SelectCharScr extends mScreen implements IActionListener {
   public static boolean isDisconnected;
   public int charYOffset = 45;
   public int[] tileIdByGender = new int[]{0, 4, 8};
   public int[] frames = new int[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1};
   public int tick = 0;
   public int camX;
   public int camY;
   public Char selectedChar;
   public int gender;
   public Command cmdServer;

   public SelectCharScr() {
      try {
         if (!GameCanvas.lowGraphic) {
            byte[] abyte = new byte[]{39, 40, 41};

            for (int i = 0; i < abyte.length; i++) {
               InputStream inputstream = FireWorkMn.loadResourceStream("/mymap/" + abyte[i]);
               DataInputStream datainputstream = new DataInputStream(inputstream);
               MapTemplate.tmw[i] = (char)datainputstream.read();
               MapTemplate.tmh[i] = (char)datainputstream.read();
               MapTemplate.maps[i] = new int[datainputstream.available()];

               for (int j = 0; j < MapTemplate.tmw[i] * MapTemplate.tmh[i]; j++) {
                  MapTemplate.maps[i][j] = datainputstream.read();
               }

               MapTemplate.types[i] = new int[MapTemplate.maps[i].length];
            }
         }

         loadMapTable(new byte[]{39, 40, 41});
      } catch (Exception exception) {
      }

      this.camX = 168;
      this.camY = 350;
      SmallImage.imgNew = new Small[32000];
      SmallImage.newSmallVersion = new byte[32000];
      SmallImage.maxSmall = 32000;
   }

   public final void paint(mGraphics g) {
      if (Controller.isGetClientInfo && !isDisconnected && !Char.isLoadingMap) {
         GameCanvas.paintBGGameScr(g);
         g.translate(-GameScr.cmx, -GameScr.cmy);

         for (int i = 0; i < MapTemplate.vCurrItem[this.gender].size(); i++) {
            BgItem bgitem;
            if ((bgitem = (BgItem)MapTemplate.vCurrItem[this.gender].elementAt(i)).idImage != -1 && bgitem.layer == 1) {
               bgitem.paint(g);
            }
         }

         TileMap.paintOutTilemap(g);
         g.drawImage(TileMap.bong, GameScr.cmx + GameCanvas.hw, this.camY + this.charYOffset + 1, 3);
         if (this.selectedChar != null) {
            this.selectedChar.paintCharBody(g, GameScr.cmx + GameCanvas.hw, this.camY + this.charYOffset, 1, this.frames[this.tick], true);
            mFont.tahoma_7b_yellow.drawString(g, this.selectedChar.cName, GameScr.cmx + GameCanvas.hw, this.camY - 15, 2, mFont.tahoma_7_greySmall);
         }

         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         super.paint(g);
         this.cmdServer.paint(g);
      }
   }

   public final void update() {
      super.update();
      if (!Session_ME.gI().isConnected()) {
         isDisconnected = true;
         this.tick++;
         if (this.tick > 50) {
            ServerListScreen.connectSelectedServer();
            this.tick = 0;
         }
      } else {
         isDisconnected = false;
         this.tick++;
         if (this.tick > this.frames.length - 1) {
            this.tick = 0;
         }

         if (this.cmdServer != null && this.cmdServer.isPointerPressInside()) {
            this.cmdServer.performAction();
         }
      }
   }

   public static void loadMapTable(byte[] mapIds) {
      if (!GameCanvas.lowGraphic) {
         try {
            for (int i = 0; i < mapIds.length; i++) {
               InputStream inputstream = FireWorkMn.loadResourceStream("/mymap/mapTable" + mapIds[i]);
               DataInputStream datainputstream;
               short short1 = (datainputstream = new DataInputStream(inputstream)).readShort();
               MapTemplate.vCurrItem[i] = new MyVector("MapTemplate.vCurrItem[a] ");

               for (int j = 0; j < short1; j++) {
                  short short2 = datainputstream.readShort();
                  short short3 = datainputstream.readShort();
                  short short4 = datainputstream.readShort();
                  if (TileMap.getBIById(short2) != null) {
                     BgItem bgitem = TileMap.getBIById(short2);
                     BgItem bgitem1;
                     (bgitem1 = new BgItem()).id = short2;
                     bgitem1.idImage = bgitem.idImage;
                     bgitem1.dx = bgitem.dx;
                     bgitem1.dy = bgitem.dy;
                     bgitem1.x = short3 * TileMap.size;
                     bgitem1.y = short4 * TileMap.size;
                     bgitem1.layer = bgitem.layer;
                     MapTemplate.vCurrItem[i].addElement(bgitem1);
                     if (!BgItem.imgNew.containsKey(String.valueOf(bgitem1.idImage))) {
                        try {
                           Image image = mSystem.load("/mapBackGround/" + bgitem1.idImage + ".png");
                           BgItem.imgNew.put(String.valueOf(bgitem1.idImage), image);
                        } catch (Exception exception) {
                           Image image1;
                           if ((image1 = mSystem.loadImage("/mapBackGround/" + bgitem1.idImage + ".png")) == null) {
                              image1 = Image.createRGBImage(new int[]{-2013265920}, 1, 1, true);
                              Service.gI().getBgTemplate(bgitem1.idImage);
                           }

                           BgItem.imgNew.put(String.valueOf(bgitem1.idImage), image1);
                        }

                        BgItem.vKeysLast.addElement(String.valueOf(bgitem1.idImage));
                     }

                     if (!BgItem.isExistKeyNews(String.valueOf(bgitem1.idImage))) {
                        BgItem.vKeysNew.addElement(String.valueOf(bgitem1.idImage));
                     }
                  }
               }
            }
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }
   }

   public final void initSelectChar(Char source) {
      this.selectedChar = new Char();
      this.gender = this.selectedChar.cgender = source.cgender;
      this.selectedChar.head = source.head;
      this.selectedChar.headICON = source.headICON;
      this.selectedChar.body = source.body;
      this.selectedChar.leg = source.leg;
      this.selectedChar.bag = source.bag;
      this.selectedChar.cName = source.cName;
      this.switchToMe();
   }

   public final void switchToMe() {
      GameCanvas.menu.showMenu = false;
      GameCanvas.endDlg();
      GameScr.gI().readPart();
      super.switchToMe();
      SelectCharScr selectcharscr = this;
      TileMap.maps = new int[MapTemplate.maps[this.gender].length];

      for (int i = 0; i < MapTemplate.maps[selectcharscr.gender].length; i++) {
         TileMap.maps[i] = MapTemplate.maps[selectcharscr.gender][i];
      }

      TileMap.types = MapTemplate.types[selectcharscr.gender];
      TileMap.pxh = MapTemplate.pxh[selectcharscr.gender];
      TileMap.pxw = MapTemplate.pxw[selectcharscr.gender];
      TileMap.tileID = MapTemplate.pxw[selectcharscr.gender];
      TileMap.tmw = MapTemplate.tmw[selectcharscr.gender];
      TileMap.tmh = MapTemplate.tmh[selectcharscr.gender];
      TileMap.tileID = selectcharscr.tileIdByGender[selectcharscr.gender] + 1;
      TileMap.loadTileImage();
      GameCanvas.loadBG(selectcharscr.tileIdByGender[selectcharscr.gender]);
      GameScr.loadCamera(selectcharscr.camX, selectcharscr.camY);
      Char.isLoadingMap = false;
      super.center = new Command(mResources.SELECT, this, 100, null);
      super.left = new Command(mResources.close, this, 101, null);
      this.cmdServer = new Command(ServerListScreen.nameServer[ServerListScreen.ipSelect], this, 102, null);
      this.cmdServer.x = 1;
      this.cmdServer.y = 3;
   }

   public final void perform(int idAction, Object p) {
      switch (idAction) {
         case 100:
            ServerListScreen.loginSelectedServer();
            return;
         case 101:
            GameCanvas.serverScreen.switchToMe();
            return;
         case 102:
            ServerListScreen.setIpSelect(-1, true);
            ServerScr.onlyShowPlayedServers = false;
            GameCanvas.serverScr.switchToMe();
      }
   }
}
