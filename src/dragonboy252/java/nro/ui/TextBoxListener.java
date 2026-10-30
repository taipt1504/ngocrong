package nro.ui;

import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;
import nro.GameCanvas;
import nro.TCanvas;
import nro.TaiptMidlet;
import nro.util.mResources;

public final class TextBoxListener implements CommandListener {
   public TField tField;
   public final TextBox textBox;

   public final void commandAction(javax.microedition.lcdui.Command cmd, Displayable displayable) {
      if (cmd.getLabel().equals(mResources.OK)) {
         this.tField.setText(this.textBox.getString());
      }

      TCanvas.setCurrentScreen(TaiptMidlet.instance);
      GameCanvas.instance.setFullScreenMode(true);
      this.tField.justReturnFromTextBox = true;
   }

   public TextBoxListener(TField tf, TextBox box) {
      this.tField = tf;
      this.textBox = box;
   }
}
