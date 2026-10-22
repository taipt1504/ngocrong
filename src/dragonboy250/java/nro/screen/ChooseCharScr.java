package nro.screen;

import nro.GameCanvas;
import nro.gfx.Part;
import nro.gfx.SmallImage;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.model.PlayerData;
import nro.net.Service;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.PopUp;
import nro.util.Res;
import nro.util.mResources;

public final class ChooseCharScr extends mScreen implements IActionListener {
   public static PlayerData[] playerData;
   public int[] xChar = new int[]{GameCanvas.w / 2 - 100, GameCanvas.w / 2 - 100};
   public int focus = 0;
   public int[] cy = new int[2];
   public int[] rectPanel = new int[]{GameCanvas.w / 2 - 150, GameCanvas.h / 2 - 100, 300, 200};
   public int offsetY = -35;
   public int offsetX = -35;
   public Command[] vc_players;
   public int cf;

   public final void switchToMe() {
      ServerListScreen.isWait = false;
      Char.isLoadingMap = false;
      LoginScr.isContinueToLogin = false;
      ServerListScreen.waitToLogin = false;
      GameScr.gI().readPart();
      super.switchToMe();
   }

   public final void perform(int idAction, Object p) {
      switch (idAction) {
         case 1:
            if (this.focus != -1) {
               GameCanvas.startWaitDlg();
               Service.gI().finishUpdate(playerData[this.focus].playerID);
               return;
            }
            break;
         case 2:
            GameCanvas.resetToLoginScr();
      }
   }

   public final void update() {
      if (GameCanvas.gameTick % 10 > 2) {
         this.cf = 1;
      } else {
         this.cf = 0;
      }

      for (int i = 0; i < this.vc_players.length; i++) {
         if (this.vc_players[i].isPointerPressInside()) {
            this.vc_players[i].performAction();
         }
      }

      for (int j = 0; j < this.xChar.length; j++) {
         if (GameCanvas.isPointerHoldIn(this.xChar[j] + this.offsetX, this.cy[j] + this.offsetY, this.rectPanel[2], 60) && GameCanvas.isPointerDown) {
            this.focus = j;
            break;
         }
      }

      super.update();
   }

   public final void updateChooseCharacter(byte len) {
      this.xChar = new int[len];
      this.cy = new int[len];

      for (int i = 0; i < len; i++) {
         this.xChar[i] = this.rectPanel[0] + 20;
         this.cy[i] = i * 70 + this.rectPanel[1] + 50;
      }

      this.vc_players = new Command[2];
      this.vc_players[1] = new Command("Vào game", this, 1, null, this.rectPanel[0] + this.rectPanel[2] - 80 - 80, this.rectPanel[1] + this.rectPanel[3] - 30);
      this.vc_players[0] = new Command("Trờ ra", this, 2, null, this.rectPanel[0] + this.rectPanel[2] - 80, this.rectPanel[1] + this.rectPanel[3] - 30);
   }

   public final void paint(mGraphics g) {
      GameCanvas.paintBGGameScr(g);

      try {
         PopUp.paintPopUp(g, this.rectPanel[0] - 10, this.rectPanel[1], this.rectPanel[2] + 20, this.rectPanel[3], 16777215, true);
         if (this.vc_players != null) {
            for (int i = 0; i < this.vc_players.length; i++) {
               this.vc_players[i].paint(g);
            }
         }

         if (playerData != null) {
            for (int j = 0; j < playerData.length; j++) {
               PopUp.paintPopUp(g, this.xChar[j] - 20, this.cy[j] + this.offsetY, this.rectPanel[2], 60, 16777215, false);
               Part part = GameScr.parts[playerData[j].head];
               Part part1 = GameScr.parts[playerData[j].leg];
               Part part2 = GameScr.parts[playerData[j].body];
               SmallImage.drawSmallImage(
                  g,
                  part.pi[Char.CharInfo[this.cf][0][0]].id,
                  this.xChar[j] + Char.CharInfo[this.cf][0][1] + part.pi[Char.CharInfo[this.cf][0][0]].dx,
                  this.cy[j] - Char.CharInfo[this.cf][0][2] + part.pi[Char.CharInfo[this.cf][0][0]].dy,
                  0,
                  0
               );
               SmallImage.drawSmallImage(
                  g,
                  part1.pi[Char.CharInfo[this.cf][1][0]].id,
                  this.xChar[j] + Char.CharInfo[this.cf][1][1] + part1.pi[Char.CharInfo[this.cf][1][0]].dx,
                  this.cy[j] - Char.CharInfo[this.cf][1][2] + part1.pi[Char.CharInfo[this.cf][1][0]].dy,
                  0,
                  0
               );
               SmallImage.drawSmallImage(
                  g,
                  part2.pi[Char.CharInfo[this.cf][2][0]].id,
                  this.xChar[j] + Char.CharInfo[this.cf][2][1] + part2.pi[Char.CharInfo[this.cf][2][0]].dx,
                  this.cy[j] - Char.CharInfo[this.cf][2][2] + part2.pi[Char.CharInfo[this.cf][2][0]].dy,
                  0,
                  0
               );
               if (this.focus == j) {
                  mFont.tahoma_7b_yellow.drawString(g, playerData[j].name, this.xChar[j] + this.rectPanel[2] - 25, this.cy[j] + this.offsetY, 1);
                  mFont.tahoma_7b_yellow
                     .drawString(
                        g,
                        mResources.power_point + " " + Res.formatNumber(playerData[j].powpoint),
                        this.xChar[j] + this.rectPanel[2] - 25,
                        this.cy[j] + this.offsetY + mFont.tahoma_7b_yellow.getWidth(),
                        1
                     );
               } else {
                  mFont.tahoma_7b_dark.drawString(g, playerData[j].name, this.xChar[j] + this.rectPanel[2] - 25, this.cy[j] + this.offsetY, 1);
                  mFont.tahoma_7b_dark
                     .drawString(
                        g,
                        mResources.power_point + " " + Res.formatNumber(playerData[j].powpoint),
                        this.xChar[j] + this.rectPanel[2] - 25,
                        this.cy[j] + this.offsetY + mFont.tahoma_7b_dark.getWidth(),
                        1
                     );
               }
            }
         }
      } catch (Exception exception) {
      }

      super.paint(g);
   }
}
