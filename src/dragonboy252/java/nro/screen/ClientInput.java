package nro.screen;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.net.Service;
import nro.ui.ChatTextField;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.PopUp;
import nro.ui.TField;
import nro.util.Res;
import nro.util.mResources;
import nro.util.mSystem;

public final class ClientInput extends mScreen implements IActionListener {
   public static ClientInput instance;
   public int x;
   public int nTf;
   public ChatTextField chatTField;
   public int h;
   public String title;
   public int y;
   public int w;
   public String[] strPaint;
   public int focus;
   public TField[] tf;

   public final void update() {
      GameScr.gI().update();

      for (int i = 0; i < this.tf.length; i++) {
         this.tf[i].update();
      }
   }

   public final void setInput(int numFields, String titleText) {
      this.nTf = numFields;
      ClientInput clientinput = this;
      this.title = titleText;
      this.w = GameCanvas.w - 20;
      if (this.w > 320) {
         this.w = 320;
      }

      Res.outz("title= " + titleText);
      this.strPaint = mFont.tahoma_7b_dark.splitFontArray(titleText, this.w - 20);
      this.x = (GameCanvas.w - this.w) / 2;
      this.tf = new TField[this.nTf];
      this.h = this.tf.length * 35 + (this.strPaint.length - 1) * 20 + 40;
      this.y = GameCanvas.h - this.h - 40 - (this.strPaint.length - 1) * 20;

      for (int i = 0; i < clientinput.tf.length; i++) {
         clientinput.tf[i] = new TField();
         clientinput.tf[i].name = "";
         clientinput.tf[i].x = clientinput.x + 10;
         clientinput.tf[i].y = clientinput.y + 35 + (clientinput.strPaint.length - 1) * 20 + i * 35;
         clientinput.tf[i].width = clientinput.w - 20;
         clientinput.tf[i].height = mScreen.ITEM_HEIGHT + 2;
         if (GameCanvas.isTouch) {
            clientinput.tf[0].isFocus = false;
         } else {
            clientinput.tf[0].isFocus = true;
         }

         if (!GameCanvas.isTouch) {
            clientinput.right = clientinput.tf[0].cmdClear;
         }
      }

      clientinput.left = new Command(mResources.CLOSE, clientinput, 1, null);
      clientinput.center = new Command(mResources.OK, clientinput, 2, null);
      if (GameCanvas.isTouch) {
         clientinput.center.x = GameCanvas.w / 2 + 18;
         clientinput.left.x = GameCanvas.w / 2 - 85;
         clientinput.center.y = clientinput.left.y = clientinput.y + clientinput.h + 5;
      }

      this.switchToMe();
   }

   public final void updateKey() {
      if (GameCanvas.keyPressed[2]) {
         this.focus--;
         if (this.focus < 0) {
            this.focus = this.tf.length - 1;
         }
      } else if (GameCanvas.keyPressed[8]) {
         this.focus++;
         if (this.focus > this.tf.length - 1) {
            this.focus = 0;
         }
      }

      if (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[8]) {
         GameCanvas.clearKeyPressed();

         for (int i = 0; i < this.tf.length; i++) {
            if (this.focus == i) {
               this.tf[i].isFocus = true;
               if (!GameCanvas.isTouch) {
                  super.right = this.tf[i].cmdClear;
               }
            } else {
               this.tf[i].isFocus = false;
            }

            if (GameCanvas.isPointerJustRelease && GameCanvas.isPointerHoldIn(this.tf[i].x, this.tf[i].y, this.tf[i].width, this.tf[i].height)) {
               this.focus = i;
               break;
            }
         }
      }

      super.updateKey();
      GameCanvas.clearKeyPressed();
   }

   public final void keyPress(int keyCode) {
      for (int i = 0; i < this.tf.length; i++) {
         if (this.tf[i].isFocus) {
            this.tf[i].keyPressed(keyCode);
            break;
         }
      }

      super.keyPress(keyCode);
   }

   public final void switchToMe() {
      if (mSystem.clientType == 5 && this.tf.length == 1 || mSystem.clientType == 3 && this.tf.length == 1) {
         this.chatTField = new ChatTextField();
         this.chatTField.strChat = this.title;
         this.chatTField.tfChat.name = this.tf[0].title;
         this.chatTField.to = "";
         this.chatTField.isShow = true;
         this.chatTField.tfChat.setIputType(0);
         if (GameCanvas.isTouch) {
            return;
         }
      } else {
         this.focus = 0;
         super.switchToMe();
      }
   }

   public final void paint(mGraphics g) {
      GameScr.gI().paint(g);
      PopUp.paintPopUp(g, this.x, this.y, this.w, this.h, -1, true);

      for (int i = 0; i < this.strPaint.length; i++) {
         mFont.tahoma_7b_green2.drawString(g, this.strPaint[i], GameCanvas.w / 2, this.y + 15 + i * 20, 2);
      }

      for (int j = 0; j < this.tf.length; j++) {
         this.tf[j].paint(g);
      }

      super.paint(g);
   }

   public static ClientInput gI() {
      if (instance == null) {
         instance = new ClientInput();
      }

      return instance;
   }

   public final void perform(int idAction, Object p) {
      if (idAction == 1) {
         GameScr.instance.switchToMe();
         instance = null;
      }

      if (idAction == 2) {
         if (mSystem.clientType == 5 && this.tf.length == 1 || mSystem.clientType == 3 && this.tf.length == 1) {
            if (this.chatTField.tfChat.getText() != null && !this.chatTField.tfChat.getText().equals("")) {
               this.tf[0].setText(this.chatTField.tfChat.getText());
               Service.gI().sendClientInput(this.tf);
               GameScr.instance.switchToMe();
               return;
            }

            GameCanvas.startOKDlg(mResources.inputValidQuantity);
            return;
         }

         for (int i = 0; i < this.tf.length; i++) {
            if (this.tf[i].getText() == null || this.tf[i].getText().equals("")) {
               GameCanvas.startOKDlg(mResources.inputValidQuantity);
               return;
            }
         }

         Service.gI().sendClientInput(this.tf);
         GameScr.instance.switchToMe();
      }
   }
}
