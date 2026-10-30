package nro.screen;

import java.io.IOException;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.FireWorkMn;
import nro.gfx.Part;
import nro.gfx.SmallImage;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.BgItem;
import nro.map.MapTemplate;
import nro.map.TileMap;
import nro.model.Char;
import nro.net.Service;
import nro.net.Session_ME;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.InfoDlg;
import nro.ui.Paint;
import nro.ui.TField;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.StaticObj;
import nro.util.mResources;
import nro.util.mSystem;

public final class CreateCharScr extends mScreen implements IActionListener {
   public static boolean isCreateChar = false;
   public static int[][] hairID = new int[][]{{64, 30, 31}, {9, 29, 32}, {6, 27, 28}};
   public static int[] defaultLeg = new int[]{2, 13, 8};
   public static int[] defaultBody = new int[]{1, 12, 7};
   public static int indexGender;
   public static TField tAddName;
   public static int indexHair;
   public static int selected;
   public static CreateCharScr instance;
   public int[] bgID = new int[]{0, 4, 8};
   public int cx = 168;
   public int cy = 350;
   public int dy = 45;
   public int cp1;
   public int cf;
   public Command cmdChangeServer;

   public final void switchToMe() {
      LoginScr.isContinueToLogin = false;
      GameCanvas.menu.showMenu = false;
      GameCanvas.endDlg();
      super.switchToMe();
      indexGender = Res.random(0, 3);
      indexHair = Res.random(0, 3);
      this.doChangeMap();
      Char.isLoadingMap = false;
      if (tAddName != null) {
         tAddName.name = mResources.charName;
      }

      if (GameCanvas.isTouch) {
         this.cmdChangeServer = new Command(ServerListScreen.nameServer[ServerListScreen.ipSelect], this, 10018, null);
         this.cmdChangeServer.x = 1;
         this.cmdChangeServer.y = 3;
      }
   }

   public final void paint(mGraphics g) {
      if (!Char.isLoadingMap) {
         GameCanvas.paintBGGameScr(g);
         g.translate(-GameScr.cmx, -GameScr.cmy);
         if (!GameCanvas.lowGraphic) {
            for (int i = 0; i < MapTemplate.vCurrItem[indexGender].size(); i++) {
               BgItem bgitem;
               if ((bgitem = (BgItem)MapTemplate.vCurrItem[indexGender].elementAt(i)).idImage != -1 && bgitem.layer == 1) {
                  bgitem.paint(g);
               }
            }
         }

         TileMap.paintOutTilemap(g);
         byte b0 = 30;
         if (GameCanvas.w == 128) {
            b0 = 20;
         }

         int j1 = hairID[indexGender][indexHair];
         int j = defaultLeg[indexGender];
         int k = defaultBody[indexGender];
         g.drawImage(TileMap.bong, this.cx, this.cy + this.dy, 3);
         Part part = GameScr.parts[j1];
         Part part1 = GameScr.parts[j];
         Part part2 = GameScr.parts[k];
         SmallImage.drawSmallImage(
            g,
            part.pi[Char.CharInfo[this.cp1][0][0]].id,
            this.cx + Char.CharInfo[this.cp1][0][1] + part.pi[Char.CharInfo[this.cp1][0][0]].dx,
            this.cy - Char.CharInfo[this.cp1][0][2] + part.pi[Char.CharInfo[this.cp1][0][0]].dy + this.dy,
            0,
            0
         );
         SmallImage.drawSmallImage(
            g,
            part1.pi[Char.CharInfo[this.cp1][1][0]].id,
            this.cx + Char.CharInfo[this.cp1][1][1] + part1.pi[Char.CharInfo[this.cp1][1][0]].dx,
            this.cy - Char.CharInfo[this.cp1][1][2] + part1.pi[Char.CharInfo[this.cp1][1][0]].dy + this.dy,
            0,
            0
         );
         SmallImage.drawSmallImage(
            g,
            part2.pi[Char.CharInfo[this.cp1][2][0]].id,
            this.cx + Char.CharInfo[this.cp1][2][1] + part2.pi[Char.CharInfo[this.cp1][2][0]].dx,
            this.cy - Char.CharInfo[this.cp1][2][2] + part2.pi[Char.CharInfo[this.cp1][2][0]].dy + this.dy,
            0,
            0
         );
         if (!GameCanvas.lowGraphic) {
            for (int l = 0; l < MapTemplate.vCurrItem[indexGender].size(); l++) {
               BgItem bgitem1;
               if ((bgitem1 = (BgItem)MapTemplate.vCurrItem[indexGender].elementAt(l)).idImage != -1 && bgitem1.layer == 3) {
                  bgitem1.paint(g);
               }
            }
         }

         g.translate(-g.getTranslateX(), -g.getTranslateY());
         if (GameCanvas.w < 200) {
            Paint.paintFrame(GameScr.popupX, GameScr.popupY, GameScr.popupW, GameScr.popupH, g);
            SmallImage.drawSmallImage(
               g,
               part.pi[Char.CharInfo[0][0][0]].id,
               GameCanvas.w / 2 + Char.CharInfo[0][0][1] + part.pi[Char.CharInfo[0][0][0]].dx,
               GameScr.popupY + 30 + b0 * 3 - Char.CharInfo[0][0][2] + part.pi[Char.CharInfo[0][0][0]].dy + this.dy,
               0,
               0
            );
            SmallImage.drawSmallImage(
               g,
               part1.pi[Char.CharInfo[0][1][0]].id,
               GameCanvas.w / 2 + Char.CharInfo[0][1][1] + part1.pi[Char.CharInfo[0][1][0]].dx,
               GameScr.popupY + 30 + b0 * 3 - Char.CharInfo[0][1][2] + part1.pi[Char.CharInfo[0][1][0]].dy + this.dy,
               0,
               0
            );
            SmallImage.drawSmallImage(
               g,
               part2.pi[Char.CharInfo[0][2][0]].id,
               GameCanvas.w / 2 + Char.CharInfo[0][2][1] + part2.pi[Char.CharInfo[0][2][0]].dx,
               GameScr.popupY + 30 + b0 * 3 - Char.CharInfo[0][2][2] + part2.pi[Char.CharInfo[0][2][0]].dy + this.dy,
               0,
               0
            );

            for (int k1 = 0; k1 < mResources.charInfoLabels.length; k1++) {
               if (selected == k1) {
                  g.drawRegion(
                     GameScr.arrow,
                     0,
                     0,
                     13,
                     16,
                     2,
                     GameScr.popupX + 10 + (GameCanvas.gameTick % 7 > 3 ? 1 : 0),
                     GameScr.popupY + 35 + k1 * b0,
                     StaticObj.VCENTER_HCENTER
                  );
                  g.drawRegion(
                     GameScr.arrow,
                     0,
                     0,
                     13,
                     16,
                     0,
                     GameScr.popupX + GameScr.popupW - 10 - (GameCanvas.gameTick % 7 > 3 ? 1 : 0),
                     GameScr.popupY + 35 + k1 * b0,
                     StaticObj.VCENTER_HCENTER
                  );
               }

               mFont.tahoma_7b_dark.drawString(g, mResources.charInfoLabels[k1], GameScr.popupX + 20, GameScr.popupY + 30 + k1 * b0, 0);
            }

            mFont.tahoma_7b_dark.drawString(g, mResources.planetNames[indexGender], GameScr.popupX + 70, GameScr.popupY + 30 + b0 * 1, 0);
            mFont.tahoma_7b_dark.drawString(g, mResources.defaultCharNames[indexGender][indexHair], GameScr.popupX + 55, GameScr.popupY + 30 + b0 * 2, 0);
         } else {
            byte b1 = 110;
            byte b2 = 60;
            if (GameCanvas.w > GameCanvas.h) {
               b1 = 100;
               b2 = 45;
            }

            for (int i1 = 0; i1 < 3; i1++) {
               if (i1 != indexGender) {
                  g.drawImage(GameScr.imgLbtn, GameCanvas.w / 2 - 78 + i1 * 78, b1, 3);
               } else {
                  if (selected == 1) {
                     g.drawRegion(
                        GameScr.arrow,
                        0,
                        0,
                        13,
                        16,
                        4,
                        GameCanvas.w / 2 - 78 + i1 * 78,
                        b1 - 20 + (GameCanvas.gameTick % 7 > 3 ? 1 : 0),
                        StaticObj.VCENTER_HCENTER
                     );
                  }

                  g.drawImage(GameScr.imgLbtnFocus, GameCanvas.w / 2 - 78 + i1 * 78, b1, 3);
               }

               mFont.tahoma_7b_dark.drawString(g, mResources.planetNames[i1], GameCanvas.w / 2 - 78 + i1 * 78, b1 - 5, 2);
            }

            for (int l1 = 0; l1 < 3; l1++) {
               if (l1 != indexHair) {
                  g.drawImage(GameScr.imgLbtn, GameCanvas.w / 2 - 78 + l1 * 78, b1 + b2, 3);
               } else {
                  if (selected == 2) {
                     g.drawRegion(
                        GameScr.arrow,
                        0,
                        0,
                        13,
                        16,
                        4,
                        GameCanvas.w / 2 - 78 + l1 * 78,
                        b1 + b2 - 20 + (GameCanvas.gameTick % 7 > 3 ? 1 : 0),
                        StaticObj.VCENTER_HCENTER
                     );
                  }

                  g.drawImage(GameScr.imgLbtnFocus, GameCanvas.w / 2 - 78 + l1 * 78, b1 + b2, 3);
               }

               mFont.tahoma_7b_dark.drawString(g, mResources.defaultCharNames[indexGender][l1], GameCanvas.w / 2 - 78 + l1 * 78, b1 + b2 - 5, 2);
            }

            if (selected == 0) {
               g.drawRegion(GameScr.arrow, 0, 0, 13, 16, 4, GameCanvas.w / 2, 20 + (GameCanvas.gameTick % 7 > 3 ? 1 : 0), StaticObj.VCENTER_HCENTER);
            }
         }

         tAddName.paint(g);
         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
         if (this.cmdChangeServer != null) {
            this.cmdChangeServer.paint(g);
         }

         super.paint(g);
      }
   }

   public final void update() {
      this.cf++;
      if (this.cf > 30) {
         this.cf = 0;
      }

      if (this.cf % 15 < 5) {
         this.cp1 = 0;
      } else {
         this.cp1 = 1;
      }

      tAddName.update();
      if (this.cmdChangeServer != null && this.cmdChangeServer.isPointerPressInside()) {
         this.cmdChangeServer.performAction();
      }

      if (selected != 0) {
         tAddName.isFocus = false;
      }
   }

   public final void perform(int idAction, Object p) {
      switch (idAction) {
         case 8000:
            if (tAddName.getText().equals("")) {
               GameCanvas.startOKDlg(mResources.charNameBlank);
               return;
            } else if (tAddName.getText().length() < 5) {
               GameCanvas.startOKDlg(mResources.charNameTooShort);
               return;
            } else {
               if (tAddName.getText().length() > 15) {
                  GameCanvas.startOKDlg(mResources.charNameTooLong);
                  return;
               }

               InfoDlg.showWait();
               Service.gI().createChar(tAddName.getText(), indexGender, hairID[indexGender][indexHair]);
               return;
            }
         case 8001:
            if (GameCanvas.loginScr.isLogin2) {
               GameCanvas.startYesNoDlg(
                  mResources.confirmChangeAccount, new Command(mResources.YES, this, 10019, null), new Command(mResources.NO, this, 10020, null)
               );
               return;
            }

            Session_ME.gI().close();
            GameCanvas.serverScreen.switchToMe();
            return;
         case 10018:
            ServerListScreen.setIpSelect(-1, true);
            ServerScr.onlyShowPlayedServers = false;
            GameCanvas.serverScr.switchToMe();
         default:
            return;
         case 10019:
            Session_ME.gI().close();
            GameCanvas.endDlg();
            GameCanvas.serverScreen.switchToMe();
            return;
         case 10020:
            GameCanvas.endDlg();
      }
   }

   public final void keyPress(int keyCode) {
      tAddName.keyPressed(keyCode);
   }

   public final void updateKey() {
      if (GameCanvas.keyPressed[2] && --selected < 0) {
         selected = mResources.charInfoLabels.length - 1;
      }

      if (GameCanvas.keyPressed[8] && ++selected >= mResources.charInfoLabels.length) {
         selected = 0;
      }

      if (selected == 0) {
         if (!GameCanvas.isTouch) {
            super.right = tAddName.cmdClear;
         }

         tAddName.update();
      }

      if (selected == 1) {
         if (GameCanvas.keyPressed[4]) {
            if (--indexGender < 0) {
               indexGender = mResources.planetNames.length - 1;
            }

            this.doChangeMap();
         }

         if (GameCanvas.keyPressed[6]) {
            if (++indexGender > mResources.planetNames.length - 1) {
               indexGender = 0;
            }

            this.doChangeMap();
         }

         super.right = null;
      }

      if (selected == 2) {
         if (GameCanvas.keyPressed[4] && --indexHair < 0) {
            indexHair = mResources.defaultCharNames[0].length - 1;
         }

         if (GameCanvas.keyPressed[6] && ++indexHair > mResources.defaultCharNames[0].length - 1) {
            indexHair = 0;
         }

         super.right = null;
      }

      if (GameCanvas.isPointerJustRelease) {
         byte b0 = 110;
         byte b1 = 60;
         if (GameCanvas.w > GameCanvas.h) {
            b0 = 100;
            b1 = 40;
         }

         if (GameCanvas.isPointerHoldIn(GameCanvas.w / 2 - 117, 15, 234, 80)) {
            selected = 0;
            tAddName.isFocus = true;
         }

         if (GameCanvas.isPointerHoldIn(GameCanvas.w / 2 - 117, b0 - 30, 234, b1 + 5)) {
            selected = 1;
            int i = indexGender;
            if ((indexGender = (GameCanvas.px - (GameCanvas.w / 2 - 117)) / 78) < 0) {
               indexGender = 0;
            }

            if (indexGender > mResources.planetNames.length - 1) {
               indexGender = mResources.planetNames.length - 1;
            }

            if (i != indexGender) {
               this.doChangeMap();
            }
         }

         if (GameCanvas.isPointerHoldIn(GameCanvas.w / 2 - 117, b0 - 30 + b1 + 5, 234, 65)) {
            selected = 2;
            int j = indexHair;
            if ((indexHair = (GameCanvas.px - (GameCanvas.w / 2 - 117)) / 78) < 0) {
               indexHair = 0;
            }

            if (indexHair > mResources.defaultCharNames[0].length - 1) {
               indexHair = mResources.defaultCharNames[0].length - 1;
            }

            if (j != selected) {
               this.doChangeMap();
            }
         }
      }

      super.updateKey();
      GameCanvas.clearKeyHold();
      GameCanvas.clearKeyPressed();
   }

   public static void loadMapFromResource(byte[] mapID) throws IOException {
      for (int i = 0; i < mapID.length; i++) {
         InputStream inputstream = FireWorkMn.loadResourceStream("/mymap/" + mapID[i]);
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

   public void doChangeMap() {
      TileMap.maps = new int[MapTemplate.maps[indexGender].length];

      for (int i = 0; i < MapTemplate.maps[indexGender].length; i++) {
         TileMap.maps[i] = MapTemplate.maps[indexGender][i];
      }

      TileMap.types = MapTemplate.types[indexGender];
      TileMap.pxh = MapTemplate.pxh[indexGender];
      TileMap.pxw = MapTemplate.pxw[indexGender];
      TileMap.tileID = MapTemplate.pxw[indexGender];
      TileMap.tmw = MapTemplate.tmw[indexGender];
      TileMap.tmh = MapTemplate.tmh[indexGender];
      TileMap.tileID = this.bgID[indexGender] + 1;
      TileMap.loadTileImage();
      GameCanvas.loadBG(this.bgID[indexGender]);
      GameScr.loadCamera(this.cx, this.cy);
   }

   public static CreateCharScr gI() {
      if (instance == null) {
         instance = new CreateCharScr();
      }

      return instance;
   }

   public CreateCharScr() {
      if (GameCanvas.loginScr == null) {
         GameCanvas.loginScr = new LoginScr();
      }

      try {
         if (!GameCanvas.lowGraphic) {
            byte[] abyte = new byte[]{39, 40, 41};
            if (!GameCanvas.lowGraphic) {
               try {
                  for (int i = 0; i < abyte.length; i++) {
                     InputStream inputstream = FireWorkMn.loadResourceStream("/mymap/mapTable" + abyte[i]);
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

         loadMapFromResource(new byte[]{39, 40, 41});
      } catch (Exception exception2) {
         exception2.printStackTrace();
      }

      if (GameCanvas.w <= 200) {
         GameScr.setPopupSize(128, 100);
         GameScr.popupX = (GameCanvas.w - 128) / 2;
         GameScr.popupY = 10;
         this.cy += 15;
         this.dy -= 15;
      }

      indexGender = 1;
      (tAddName = new TField()).width = GameCanvas.loginScr.tfUser.width;
      if (GameCanvas.w < 200) {
         tAddName.width = 60;
      }

      tAddName.height = 26;
      if (GameCanvas.w < 200) {
         tAddName.x = GameScr.popupX + 45;
         tAddName.y = GameScr.popupY + 12;
      } else {
         tAddName.x = GameCanvas.w / 2 - tAddName.width / 2;
         tAddName.y = 35;
      }

      if (!GameCanvas.isTouch) {
         tAddName.isFocus = true;
      }

      tAddName.setIputType(0);
      tAddName.name = mResources.charName;
      if (tAddName.getText().equals("@")) {
         tAddName.setText(GameCanvas.loginScr.tfUser.getText().substring(0, GameCanvas.loginScr.tfUser.getText().indexOf("@")));
      }

      indexGender = 1;
      indexHair = 0;
      super.center = new Command(mResources.createNew, this, 8000, null);
      super.left = new Command(mResources.close, this, 8001, null);
      if (!GameCanvas.isTouch) {
         super.right = tAddName.cmdClear;
      }
   }
}
