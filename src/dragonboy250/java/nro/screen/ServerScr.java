package nro.screen;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.model.Mob;
import nro.net.Session_ME;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.ListScroller;
import nro.ui.Panel;
import nro.ui.PopUp;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.Rms;
import nro.util.mResources;
import nro.util.mSystem;

public final class ServerScr extends mScreen implements IActionListener {
   public static String rmsAreaSelect = "area_select";
   public static Image[] imgServerIcons;
   public static boolean onlyShowPlayedServers;
   public int mainSelect = 0;
   public MyVector vecServer = new MyVector("");
   public byte regionIndex = 0;
   public byte areaIndex = 0;
   public byte serverTypeIndex = 0;
   public int regionItemH = 15;
   public String[] regionNames;
   public String[] serverTypeNames;
   public String[] serverTypeDescriptions;
   public String strOnlyPlayed;
   public int typeBtnH;
   public Command cmdGlobal;
   public boolean isPaintNewUi;
   public int descX;
   public int descW;
   public int typeBtnX;
   public int bgH;
   public boolean isShowRegionList;
   public int titleX;
   public int listStartY;
   public ListScroller scroll;
   public int typeBtnW;
   public int typeBtnY;
   public int bgX;
   public int descH;
   public int listH;
   public int bgW;
   public int nRows;
   public int descY;
   public int regionListY;
   public int listX;
   public int regionBoxW;
   public int padding;
   public int ntypeSv;
   public int numw;
   public int regionBoxH;
   public int titleY;
   public int btnW;
   public boolean isChooseArea;
   public int regionBoxX;
   public int regionBoxY;
   public int listY;
   public int listW;
   public Command cmdVietNam;
   public int bgY;
   public Command cmdSelect;
   public Command cmdOk;
   public int listStartX;
   public int btnH;
   public int checkboxSize;

   public void GetVecTypeSv(byte area, byte typeSv) {
      this.vecServer.removeAllElements();
      this.ntypeSv = 1;
      this.regionIndex = area;
      mResources.loadLanguague(area);

      for (int i = 0; i < ServerListScreen.nameServer.length; i++) {
         if (area == 1) {
            if (ServerListScreen.language[i] != 0 && ServerListScreen.typeSv[i] == 1) {
               this.ntypeSv = 2;
            }
         } else if (ServerListScreen.typeSv[i] == 1) {
            this.ntypeSv = 2;
         }
      }

      if (typeSv > (byte)(this.ntypeSv - 1)) {
         typeSv = (byte)(this.ntypeSv - 1);
      }

      this.serverTypeIndex = typeSv;

      for (int k = 0; k < ServerListScreen.nameServer.length; k++) {
         if (area == 1) {
            if (ServerListScreen.language[k] != 0) {
               if (ServerListScreen.typeSv[k] == 1) {
                  this.ntypeSv = 2;
               }

               if (ServerListScreen.typeSv[k] == typeSv) {
                  byte b0 = -1;
                  if (ServerListScreen.typeClass != null && k < ServerListScreen.typeClass.length) {
                     b0 = ServerListScreen.typeClass[k];
                  }

                  if (!onlyShowPlayedServers || b0 != -1) {
                     Command command;
                     (command = new Command(ServerListScreen.nameServer[k], this, k + 100, null)).isNew = ServerListScreen.isNew[k] == 1;
                     if (b0 >= 0) {
                        command.icon = imgServerIcons[b0];
                     }

                     this.vecServer.addElement(command);
                  }
               }
            }
         } else {
            if (ServerListScreen.typeSv[k] == 1) {
               this.ntypeSv = 2;
            }

            if (ServerListScreen.language[k] == 0 && ServerListScreen.typeSv[k] == typeSv) {
               byte b1 = -1;
               if (ServerListScreen.typeClass != null && k < ServerListScreen.typeClass.length) {
                  b1 = ServerListScreen.typeClass[k];
               }

               if (!onlyShowPlayedServers || b1 != -1) {
                  Command command3;
                  (command3 = new Command(ServerListScreen.nameServer[k], this, k + 100, null)).isNew = ServerListScreen.isNew[k] == 1;
                  if (b1 >= 0) {
                     command3.icon = imgServerIcons[b1];
                  }

                  this.vecServer.addElement(command3);
               }
            }
         }
      }

      ServerScr serverscr = this;

      for (int l = 0; l < serverscr.vecServer.size() - 1; l++) {
         Command command4 = (Command)serverscr.vecServer.elementAt(l);

         for (int j = l + 1; j < serverscr.vecServer.size(); j++) {
            Command command1;
            if ((command1 = (Command)serverscr.vecServer.elementAt(j)).isNew && !command4.isNew) {
               Command command2 = command4;
               command4 = command1;
               serverscr.vecServer.setElementAt(command1, l);
               serverscr.vecServer.setElementAt(command2, j);
            }
         }
      }

      serverscr = this;
      this.mainSelect = ServerListScreen.ipSelect;
      this.padding = 5;
      this.btnW = 76;
      this.btnH = mScreen.cmdH;
      this.numw = 1;
      int i1 = this.listX + this.listW / 2 + 3;
      this.listStartY = this.listY + 5;
      this.numw = this.listW / (this.btnW + this.padding);
      if (this.numw <= 0) {
         this.numw = 1;
      }

      this.nRows = this.vecServer.size() / this.numw + (this.vecServer.size() % this.numw == 0 ? 0 : 1);
      this.listStartX = i1 - this.numw * (this.btnW + this.padding) / 2;

      for (int j1 = 0; j1 < serverscr.vecServer.size(); j1++) {
         Command command5;
         if ((command5 = (Command)serverscr.vecServer.elementAt(j1)) != null) {
            int l1 = serverscr.listStartX + j1 % serverscr.numw * (serverscr.btnW + serverscr.padding);
            int i2 = serverscr.listStartY + j1 / serverscr.numw * (serverscr.btnH + serverscr.padding);
            command5.x = l1;
            command5.y = i2;
            command5.w = serverscr.btnW;
         }
      }

      serverscr.scroll = new ListScroller(serverscr.listX, serverscr.listY, serverscr.listW, serverscr.listH, 0, 0, 0, true);
      int k1 = serverscr.nRows * (serverscr.btnH + serverscr.padding) - serverscr.listH;
      ListScroller listscroller = serverscr.scroll;
      if (k1 < 0) {
         k1 = 0;
      }

      listscroller.cmyLim = k1;
      if (listscroller.cmy > listscroller.cmyLim) {
         listscroller.cmy = listscroller.cmyLim;
      }

      if (listscroller.cmtoY > listscroller.cmyLim) {
         listscroller.cmtoY = listscroller.cmyLim;
      }

      serverscr.scroll.cmtoY = 0;
   }

   public void layoutButtons() {
      this.mainSelect = ServerListScreen.ipSelect;
      this.padding = 5;
      this.btnW = 90;
      this.btnH = mScreen.cmdH;
      this.numw = 2;
      if (this.vecServer.size() > 2) {
         this.numw = GameCanvas.w / (this.btnW + this.padding);
      }

      this.nRows = this.vecServer.size() / this.numw + (this.vecServer.size() % this.numw == 0 ? 0 : 1);

      for (int i = 0; i < this.vecServer.size(); i++) {
         Command command;
         if ((command = (Command)this.vecServer.elementAt(i)) != null) {
            int j = GameCanvas.hw - this.numw * (this.btnW + this.padding) / 2 + i % this.numw * (this.btnW + this.padding);
            int k = GameCanvas.hh - this.nRows * (this.btnH + this.padding) / 2 + i / this.numw * (this.btnH + this.padding);
            command.x = j;
            command.y = k;
            command.w = this.btnW;
         }
      }
   }

   public final void paint(mGraphics g) {
      GameCanvas.paintBGGameScr(g);
      if (this.isChooseArea) {
         if (this.isChooseArea) {
            this.paintRegionSelect(g, GameCanvas.hw - this.regionBoxW / 2, this.regionBoxY);
            this.cmdOk.paint(g);
         }
      } else if (this.isPaintNewUi) {
         mGraphics mgraphics = g;
         ServerScr serverscr = this;
         if (this.isPaintNewUi) {
            g.setColor(14601141);
            g.fillRect(this.bgX, this.bgY, this.bgW, this.bgH);
            PopUp.paintPopUp(g, this.titleX - 50, this.titleY, 100, 20, 0, true);
            mFont.tahoma_7b_dark.drawString(g, mResources.selectServer, this.titleX, this.titleY + 5, 2);

            for (int i = 0; i < serverscr.ntypeSv; i++) {
               int j = serverscr.typeBtnY + i * (serverscr.typeBtnH + 5);
               PopUp.paintPopUp(mgraphics, serverscr.typeBtnX, j, serverscr.typeBtnW, serverscr.typeBtnH, serverscr.serverTypeIndex == i ? 1 : 0, true);
               mFont.tahoma_7b_dark.drawString(mgraphics, serverscr.serverTypeNames[i], serverscr.typeBtnX + serverscr.typeBtnW / 2, j + 5, 2);
            }

            mgraphics.setColor(10254674);
            mgraphics.fillRect(serverscr.descX, serverscr.descY, serverscr.descW, serverscr.descH);
            String[] astring = mFont.tahoma_7.splitFontArray(serverscr.serverTypeDescriptions[serverscr.serverTypeIndex], serverscr.descW - 10);

            for (int j1 = 0; j1 < astring.length; j1++) {
               mFont.tahoma_7_white.drawString(mgraphics, astring[j1], serverscr.descX + 5, serverscr.descY + 5 + j1 * 11, 0);
            }

            int k1 = serverscr.descX;
            int k = serverscr.descY + serverscr.descH + 2;
            mgraphics.setColor(16777215);
            mgraphics.fillRect(k1, k, serverscr.checkboxSize, serverscr.checkboxSize);
            if (onlyShowPlayedServers) {
               mgraphics.setColor(3329330);
               mgraphics.fillRect(k1 + 1, k + 1, serverscr.checkboxSize - 2, serverscr.checkboxSize - 2);
            }

            mFont.tahoma_7b_dark.drawString(mgraphics, serverscr.strOnlyPlayed, k1 + serverscr.checkboxSize + 2, k, 0);
            serverscr.paintRegionSelect(mgraphics, 10, serverscr.regionBoxY);
            mgraphics.setColor(10254674);
            mgraphics.fillRect(serverscr.listX, serverscr.listY, serverscr.listW, serverscr.listH);
            mgraphics.setClip(serverscr.listX, serverscr.listY, serverscr.listW, serverscr.listH);
            mgraphics.translate(0, -serverscr.scroll.cmy);

            for (int l = 0; l < serverscr.vecServer.size(); l++) {
               Command command;
               if ((command = (Command)serverscr.vecServer.elementAt(l)) != null) {
                  command.paint(mgraphics);
                  if (command.isNew && GameCanvas.gameTick % 10 > 1) {
                     mgraphics.drawImage(Panel.imgNew, command.x + 60, command.y, 0);
                  }
               }
            }

            GameCanvas.resetTrans(mgraphics);
         }
      } else {
         for (int i1 = 0; i1 < this.vecServer.size(); i1++) {
            if (this.vecServer.elementAt(i1) != null) {
               ((Command)this.vecServer.elementAt(i1)).paint(g);
            }
         }
      }

      super.paint(g);
   }

   public void paintRegionSelect(mGraphics g, int x, int y) {
      x -= 5;
      this.regionBoxX = x;
      PopUp.paintPopUp(g, x, y, this.regionBoxW, this.regionBoxH, 0, true);
      mFont.tahoma_7b_dark.drawString(g, this.regionNames[this.regionIndex], x + (this.regionBoxW - 10) / 2, y + 5, 2);
      g.drawRegion(Mob.imgHP, 0, 30, 9, 6, 0, x + this.regionBoxW - 10, y + 14, 33);
      if (this.isShowRegionList) {
         this.regionListY = y + this.regionBoxH + 5;
         g.setColor(10254674);
         g.fillRect(x, this.regionListY, this.regionBoxW, this.regionNames.length * this.regionItemH + 1);

         for (int i = 0; i < this.regionNames.length; i++) {
            mFont.tahoma_7_white.drawString(g, this.regionNames[i], x + this.regionBoxW / 2, this.regionListY + i * this.regionItemH + 2, 2);
            if (this.regionIndex == i) {
               g.setColor(15591444);
               g.drawRect(x + 2, this.regionListY + i * this.regionItemH + 1, this.regionBoxW - 4, this.regionItemH - 2);
            }
         }
      }
   }

   public void updateRegionSelect() {
      if (GameCanvas.isPointerHoldInRect(this.regionBoxX, this.regionBoxY, this.regionBoxW, this.regionBoxH) && GameCanvas.isPointerJustRelease) {
         this.isShowRegionList = !this.isShowRegionList;
         GameCanvas.isPointerJustRelease = false;
      }

      if (this.isShowRegionList) {
         for (byte b0 = 0; b0 < this.regionNames.length; b0++) {
            int i = this.regionListY + b0 * this.regionItemH;
            if (GameCanvas.isPointerHoldIn(this.regionBoxX, i, this.regionBoxW, this.regionItemH) && GameCanvas.isPointerDown) {
               if (this.isChooseArea) {
                  this.regionIndex = b0;
               } else {
                  this.SetNewSelectMenu(b0, this.serverTypeIndex);
               }

               this.isShowRegionList = false;
               return;
            }
         }
      }
   }

   public final void switchToMe() {
      SoundMn.gI();
      super.switchToMe();
      if (imgServerIcons == null) {
         imgServerIcons = new Image[3];

         for (int i = 0; i < imgServerIcons.length; i++) {
            imgServerIcons[i] = mSystem.load("/iconHead_" + i + ".png");
         }
      }

      this.mainSelect = ServerListScreen.ipSelect;
      this.numw = 1;
      this.nRows = 1;
      if (GameCanvas.isTouch) {
         if (Rms.loadRMS(rmsAreaSelect) == null) {
            this.isChooseArea = true;
            this.cmdOk = new Command(mResources.OK, this, 999, null);
            this.cmdOk.x = GameCanvas.hw - 38;
            this.cmdOk.y = GameCanvas.hh + 50;
            this.vecServer = new MyVector("");
            this.vecServer.addElement(this.cmdOk);
            this.regionBoxY = GameCanvas.hh - 30;
            this.regionBoxW = 70;
            this.regionBoxH = 20;
         } else {
            this.isChooseArea = false;
            this.loadAreaSelect();
            this.SetNewSelectMenu(this.regionIndex, this.serverTypeIndex);
         }
      }

      if (!this.isPaintNewUi && !this.isChooseArea) {
         this.cmdVietNam = new Command(this.regionNames[0], this, 98, null);
         this.cmdVietNam.x = 0;
         this.cmdVietNam.y = 0;
         this.cmdGlobal = new Command(this.regionNames[1], this, 97, null);
         this.cmdGlobal.x = 50;
         this.cmdGlobal.y = 0;
         this.vecServer = new MyVector("");
         this.vecServer.addElement(this.cmdVietNam);
         this.vecServer.addElement(this.cmdGlobal);
         this.layoutButtons();
      }
   }

   public void loadAreaSelect() {
      byte[] abyte = Rms.loadRMS(rmsAreaSelect);

      try {
         this.regionIndex = abyte[0];
         this.areaIndex = abyte[1];
      } catch (Exception exception) {
         this.regionIndex = this.areaIndex = 0;
      }
   }

   public void updateServerList() {
      if (this.isPaintNewUi) {
         int i = 0;
         if (this.scroll != null) {
            this.scroll.updateCamera();
            if (GameCanvas.isPointerHoldInRect(this.listX, 0, this.listW, GameCanvas.h)) {
               this.scroll.updateKey();
            }

            i = this.scroll.cmy;
         }

         if (GameCanvas.isPointerHoldInRect(this.listX, this.listY, this.listW, this.listH)) {
            int j = (GameCanvas.px - this.listStartX) / (this.btnW + this.padding)
               + (GameCanvas.py - this.listStartY + i) / (this.btnH + this.padding) * this.numw;
            int k = this.vecServer.size();
            if (j >= 0 && j < k) {
               this.mainSelect = j;

               for (int l = 0; l < this.vecServer.size(); l++) {
                  Command command;
                  if ((command = (Command)this.vecServer.elementAt(l)) != null) {
                     if (l == this.mainSelect) {
                        if (command.isPointerPressInsideCamera(0, i)) {
                           command.performAction();
                        }
                     } else {
                        command.isFocus = false;
                     }
                  }
               }
            }
         }

         if (GameCanvas.isPointerHoldInRect(this.descX - 2, this.descY + this.descH, this.checkboxSize + 4, this.checkboxSize + 4)
            && GameCanvas.isPointerJustRelease) {
            onlyShowPlayedServers = !onlyShowPlayedServers;
            this.GetVecTypeSv(this.regionIndex, this.serverTypeIndex);
         }

         if (this.ntypeSv != 1) {
            for (byte b0 = 0; b0 < this.ntypeSv; b0++) {
               int i1 = this.typeBtnY + b0 * (this.typeBtnH + 5);
               if (GameCanvas.isPointerHoldIn(this.typeBtnX, i1, this.typeBtnW, this.typeBtnH) && GameCanvas.isPointerDown) {
                  this.GetVecTypeSv(this.regionIndex, b0);
                  return;
               }
            }
         }
      }
   }

   public final void perform(int idAction, Object p) {
      Res.outz("perform trong ServerScr:" + idAction);
      switch (idAction) {
         case 97:
            if (!this.isPaintNewUi) {
               this.vecServer.removeAllElements();

               for (int j = 0; j < ServerListScreen.nameServer.length; j++) {
                  if (ServerListScreen.language[j] != 0) {
                     this.vecServer.addElement(new Command(ServerListScreen.nameServer[j], this, j + 100, null));
                  }
               }

               this.layoutButtons();
               return;
            }

            return;
         case 98:
            if (!this.isPaintNewUi) {
               this.vecServer.removeAllElements();

               for (int i = 0; i < ServerListScreen.nameServer.length; i++) {
                  if (ServerListScreen.language[i] == 0) {
                     this.vecServer.addElement(new Command(ServerListScreen.nameServer[i], this, i + 100, null));
                  }
               }

               this.layoutButtons();
               return;
            }

            return;
         case 99:
            Session_ME.gI().clearSendingMessage();
            ServerListScreen.setIpSelect(this.mainSelect, false);
            break;
         case 999:
            byte[] abyte;
            (abyte = new byte[2])[0] = this.regionIndex;
            abyte[1] = this.areaIndex;
            Rms.saveRMS(rmsAreaSelect, abyte);
            this.SetNewSelectMenu(this.regionIndex, 0);
            return;
         default:
            Session_ME.gI().close();
            ServerListScreen.setIpSelect(idAction - 100, true);
            ServerListScreen.connectSelectedServer();
            if (GameCanvas.serverScreen == null) {
               GameCanvas.serverScreen = new ServerListScreen();
            }
      }

      GameCanvas.serverScreen.selectServer();
      GameCanvas.serverScreen.switchToMe();
   }

   public ServerScr() {
      String[] astring = new String[]{"Tiếng Việt", "English", "Indo"};
      this.regionNames = new String[]{"VIỆT NAM", "GLOBAL"};
      this.serverTypeNames = new String[]{"Máy chủ tiêu chuẩn", "Máy chủ Super"};
      this.serverTypeDescriptions = new String[]{
         "Máy chủ tiêu chuẩn:\nTiến trình game bình thường.",
         "Máy chủ Super:\n -Không thể giao dịch vàng.\n x3 Sức mạnh\n x3 Tiềm năng\n x3 Vàng\n x3 Vật phẩm khác"
      };
      this.strOnlyPlayed = "Chỉ hiện thị máy chủ đã chơi.";
      if ((TileMap.bgID = (byte)(System.currentTimeMillis() % 9L)) == 5 || TileMap.bgID == 6) {
         TileMap.bgID = 4;
      }

      GameScr.loadCamera(-1, -1);
      GameScr.cmx = 100;
      GameScr.cmy = 200;
   }

   public void SetNewSelectMenu(int area, int typeSv) {
      this.isChooseArea = false;
      if (mSystem.clientType != 1) {
         this.isPaintNewUi = true;
      }

      this.checkboxSize = 10;
      this.bgW = GameCanvas.w / 3 << 1;
      this.bgH = GameCanvas.h / 3 << 1;
      this.bgX = (GameCanvas.w - this.bgW) / 2;
      this.bgY = (GameCanvas.h - this.bgH) / 2 + 20;
      this.titleX = GameCanvas.w / 2;
      this.titleY = this.bgY - 30;
      this.listW = this.bgW / 3 << 1;
      this.typeBtnW = this.bgW - this.listW - 15;
      if (this.typeBtnW < 80) {
         this.typeBtnW = 80;
         this.listW = this.bgW - this.typeBtnW - 15;
      }

      this.listH = this.bgH - 10 - this.checkboxSize;
      this.listX = this.bgX + this.bgW - this.listW - 5;
      this.listY = this.bgY + 5;
      this.typeBtnX = this.bgX + 5;
      this.typeBtnY = this.bgY + 5;
      this.typeBtnH = 20;
      this.descX = this.bgX + 5;
      this.descY = this.bgY + this.serverTypeNames.length * (this.typeBtnH + 5) + 5;
      this.descW = this.typeBtnW;
      this.descH = this.bgH - (5 + this.serverTypeNames.length * (this.typeBtnH + 5) + 5) - this.checkboxSize;
      this.regionBoxY = 10;
      this.regionBoxW = 70;
      this.regionBoxH = 20;
      this.GetVecTypeSv((byte)area, (byte)typeSv);
   }

   public final void updateKey() {
      super.updateKey();
      int i = this.mainSelect % this.numw;
      int j = this.mainSelect / this.numw;
      if (GameCanvas.keyPressed[4]) {
         if (i > 0) {
            this.mainSelect--;
         }

         GameCanvas.keyPressed[4] = false;
      } else if (GameCanvas.keyPressed[6]) {
         if (i < this.numw - 1) {
            this.mainSelect++;
         }

         GameCanvas.keyPressed[6] = false;
      } else if (GameCanvas.keyPressed[2]) {
         if (j > 0) {
            this.mainSelect = this.mainSelect - this.numw;
         }

         GameCanvas.keyPressed[2] = false;
      } else if (GameCanvas.keyPressed[8]) {
         System.out.println("-----------vo mainSelect: " + this.mainSelect);
         if (j < this.nRows - 1) {
            this.mainSelect = this.mainSelect + this.numw;
         }

         GameCanvas.keyPressed[8] = false;
      }

      if (this.mainSelect < 0) {
         this.mainSelect = 0;
      }

      if (this.mainSelect >= this.vecServer.size()) {
         this.mainSelect = this.vecServer.size() - 1;
      }

      if (GameCanvas.keyPressed[5]) {
         ((Command)this.vecServer.elementAt(i)).performAction();
         GameCanvas.keyPressed[5] = false;
      }

      GameCanvas.clearKeyPressed();
   }

   public final void update() {
      if (++GameScr.cmx > GameCanvas.w * 3 + 100) {
         GameScr.cmx = 100;
      }

      if (!this.isPaintNewUi) {
         for (int i = 0; i < this.vecServer.size(); i++) {
            Command command = (Command)this.vecServer.elementAt(i);
            if (!GameCanvas.isTouch) {
               if (i == this.mainSelect) {
                  if (GameCanvas.gameTick % 10 < 4) {
                     command.isFocus = true;
                  } else {
                     command.isFocus = false;
                  }

                  this.cmdSelect = new Command(mResources.SELECT, this, command.idAction, null);
                  super.center = this.cmdSelect;
               } else {
                  command.isFocus = false;
               }
            } else if (command != null && command.isPointerPressInside()) {
               Res.outz("sellllect      " + this.mainSelect + "   " + command.caption);
               command.performAction();
            }
         }
      }

      this.updateServerList();
      this.updateRegionSelect();
      ServerListScreen.updateLoadingStatus();
   }
}
