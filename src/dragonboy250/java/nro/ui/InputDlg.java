package nro.ui;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.screen.mScreen;
import nro.util.mResources;

public final class InputDlg extends Dialog {
   public int padLeft = 40;
   public TField tfInput;
   public String[] info;

   public final void update() {
      this.tfInput.update();
      super.update();
   }

   public final void keyPress(int keyCode) {
      this.tfInput.keyPressed(keyCode);
      super.keyPress(keyCode);
   }

   public InputDlg() {
      if (GameCanvas.w <= 176) {
         this.padLeft = 10;
      }

      this.tfInput = new TField();
      this.tfInput.x = this.padLeft + 10;
      this.tfInput.y = GameCanvas.h - mScreen.ITEM_HEIGHT - 43;
      this.tfInput.width = GameCanvas.w - 2 * (this.padLeft + 10);
      this.tfInput.height = mScreen.ITEM_HEIGHT + 2;
      this.tfInput.isFocus = true;
      super.right = this.tfInput.cmdClear;
   }

   public final void paint(mGraphics g) {
      GameCanvas.paintz.paintCmdBar(g, this.padLeft, GameCanvas.h - 77 - mScreen.cmdH, GameCanvas.w - (this.padLeft << 1), 69, this.info);
      this.tfInput.paint(g);
      super.paint(g);
   }

   public final void show(String infoText, Command ok, int type) {
      this.tfInput.setText("");
      this.tfInput.setIputType(type);
      this.info = mFont.tahoma_8b.splitFontArray(infoText, GameCanvas.w - (this.padLeft << 1));
      super.left = new Command(mResources.CLOSE, GameCanvas.gI(), 8882, null);
      super.center = ok;
      GameCanvas.currentDialog = this;
   }
}
