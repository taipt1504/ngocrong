package javax.microedition.lcdui;

import emu.StringComponent;
import emu.TextBoxInputMethodListener;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodListener;
import org.microemu.device.ui.TextBoxUI;

public class TextBox extends Screen {
   public InputMethodListener inputMethodListener = new TextBoxInputMethodListener(this);
   public TextField tf;

   public void insert(char[] data, int offset, int length, int position) {
      this.tf.insert(data, offset, length, position);
   }

   public int getMaxSize() {
      return this.tf.getMaxSize();
   }

   public void setString(String text) {
      if (this.ui != null && this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidTextBoxUI")) {
         ((TextBoxUI)this.ui).setString(text);
      } else {
         this.tf.setString(text);
      }
   }

   public String getString() {
      return this.ui != null && this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidTextBoxUI")
         ? ((TextBoxUI)this.ui).getString()
         : this.tf.getString();
   }

   @Override
   public void showNotify() {
      super.showNotify();
      InputMethod inputmethod;
      (inputmethod = DeviceFactory.getDevice().getInputMethod()).setInputMethodListener(this.inputMethodListener);
      inputmethod.setMaxSize(this.getMaxSize());
      this.setCaretPosition(this.getString().length());
      this.tf.setCaretVisible(true);
   }

   public void setCaretPosition(int position) {
      this.tf.setCaretPosition(position);
      StringComponent stringcomponent = this.tf.stringComponent;
      if (this.tf.stringComponent.getCharPositionY(position) < this.viewPortY) {
         this.viewPortY = stringcomponent.getCharPositionY(position);
      } else if (stringcomponent.getCharPositionY(position) + StringComponent.getCharHeight() > this.viewPortY + this.viewPortHeight - 6) {
         this.viewPortY = stringcomponent.getCharPositionY(position) + StringComponent.getCharHeight() - (this.viewPortHeight - 6);
      }
   }

   public void setChars(char[] data, int offset, int length) {
      this.tf.setChars(data, offset, length);
   }

   public TextBox(String screenTitle, String text, int maxSize, int constraints) {
      super(screenTitle);
      this.tf = new TextField((String)null, text, maxSize, constraints);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createTextBoxUI(this));
   }

   @Override
   public void hideNotify() {
      DeviceFactory.getDevice().getInputMethod().removeInputMethodListener(this.inputMethodListener);
      super.hideNotify();
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom) {
      int i;
      return (i = this.tf.traverse(gameKeyCode, top, bottom, true)) == Integer.MAX_VALUE ? 0 : i;
   }

   public int getChars(char[] data) {
      return this.tf.getChars(data);
   }

   public void setConstraints(int constraints) {
      this.tf.setConstraints(constraints);
   }

   public int setMaxSize(int maxSize) {
      return this.tf.setMaxSize(maxSize);
   }

   @Override
   public void setTitle(String s) {
      super.setTitle(s);
   }

   public int getCaretPosition() {
      return this.ui != null && this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidTextBoxUI")
         ? ((TextBoxUI)this.ui).getCaretPosition()
         : this.tf.getCaretPosition();
   }

   public void setInitialInputMode(String characterSubset) {
   }

   public void delete(int offset, int length) {
      this.tf.delete(offset, length);
   }

   public int getConstraints() {
      return this.tf.getConstraints();
   }

   public void insert(String src, int position) {
      this.tf.insert(src, position);
   }

   public int size() {
      return this.tf.size();
   }

   @Override
   public void setTicker(Ticker newTicker) {
   }

   @Override
   public int paintContent(Graphics g) {
      g.translate(0, this.viewPortY);
      g.drawRect(1, 1, this.getWidth() - 3, this.viewPortHeight - 3);
      g.setClip(3, 3, this.getWidth() - 6, this.viewPortHeight - 6);
      g.translate(3, 3);
      g.translate(0, -this.viewPortY);
      this.tf.paintContent(g);
      return this.tf.stringComponent.getHeight() + 6;
   }
}
