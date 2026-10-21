package nro;

import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;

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

      TCanvas.setCurrentScreen(hero69.instance);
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
