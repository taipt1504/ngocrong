package nro.ui;

import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;
import nro.GameCanvas;
import nro.TCanvas;
import nro.TaiptMidlet;
import nro.mod.ModSettingInput;
import nro.util.mResources;

public final class TextBoxListener implements CommandListener {
   public TField tField;
   public final TextBox textBox;

   public final void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      boolean flag = false;
      if (cmd.getLabel().equals(mResources.OK)) {
         this.tField.setText(this.textBox.getString());
         if (!this.textBox.getString().equals("")) {
            flag = true;
         }
      }

      TCanvas.setCurrentScreen(TaiptMidlet.instance);
      GameCanvas.instance.setFullScreenMode(true);
      this.tField.justReturnFromTextBox = true;
      if (!flag) {
         ModSettingInput.closeIfModInput();
      }
   }

   public TextBoxListener(TField tf, TextBox box) {
      this.tField = tf;
      this.textBox = box;
   }
}
