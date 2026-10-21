package javax.microedition.lcdui;

import emu.StringComponent;
import emu.TextFieldInputMethodListener;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodListener;

public class TextField extends Item {
   public static final int ANY = 0;
   public static final int INITIAL_CAPS_WORD = 1048576;
   public static final int EMAILADDR = 1;
   public static final int SENSITIVE = 262144;
   public static final int PASSWORD = 65536;
   public static final int DECIMAL = 5;
   public static final int CONSTRAINT_MASK = 65535;
   public static final int NUMERIC = 2;
   public static final int UNEDITABLE = 131072;
   public static final int PHONENUMBER = 3;
   public static final int INITIAL_CAPS_SENTENCE = 2097152;
   public static final int NON_PREDICTIVE = 524288;
   public static final int URL = 4;
   public InputMethodListener inputMethodListener = new TextFieldInputMethodListener(this);
   public int maxSize;
   public StringComponent stringComponent;
   public boolean caretVisible;
   public String field;
   public int constraints;
   public int caret;

   @Override
   public int getHeight() {
      return super.getHeight() + this.stringComponent.getHeight() + 8;
   }

   public int getConstraints() {
      return this.constraints;
   }

   public void setString(String text, int caretPosition) {
      if (!InputMethod.validate(text, this.constraints)) {
         throw new IllegalArgumentException();
      }

      if (text == null) {
         this.field = "";
         this.stringComponent.setText("");
      } else {
         if (text.length() > this.maxSize) {
            throw new IllegalArgumentException();
         }

         this.field = text;
         if ((this.constraints & 65536) == 0) {
            this.stringComponent.setText(text);
         } else {
            StringBuffer stringbuffer = new StringBuffer();

            for (int i = 0; i < text.length(); i++) {
               stringbuffer.append('*');
            }

            this.stringComponent.setText(stringbuffer.toString());
         }
      }

      this.setCaretPosition(caretPosition);
      this.setCaretVisible(false);
      this.repaint();
   }

   public void setString(String text) {
      this.setString(text, text.length());
   }

   public void setChars(char[] data, int offset, int length) {
      if (data == null) {
         this.setString("");
      } else {
         if (length > this.maxSize) {
            throw new IllegalArgumentException();
         }

         String s;
         if (!InputMethod.validate(s = new String(data, offset, length), this.constraints)) {
            throw new IllegalArgumentException();
         }

         this.setString(s);
      }

      this.repaint();
   }

   @Override
   public void setFocus(boolean hasFocus) {
      super.setFocus(hasFocus);
      if (hasFocus) {
         InputMethod inputmethod;
         (inputmethod = DeviceFactory.getDevice().getInputMethod()).setInputMethodListener(this.inputMethodListener);
         inputmethod.setMaxSize(this.getMaxSize());
         this.setCaretVisible(true);
      } else {
         DeviceFactory.getDevice().getInputMethod().removeInputMethodListener(this.inputMethodListener);
         this.setCaretVisible(false);
      }
   }

   public void setInitialInputMode(String characterSubset) {
   }

   public int getChars(char[] data) {
      if (data.length < this.field.length()) {
         throw new ArrayIndexOutOfBoundsException();
      }

      this.getString().getChars(0, this.field.length(), data, 0);
      return this.field.length();
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom, boolean action) {
      if (gameKeyCode == 1) {
         return top > 0 ? -top : Integer.MAX_VALUE;
      } else if (gameKeyCode == 6) {
         return this.getHeight() > bottom ? this.getHeight() - bottom : Integer.MAX_VALUE;
      } else {
         return 0;
      }
   }

   @Override
   public void paintContent(Graphics g) {
      this.stringComponent.paint(g);
      if (this.caretVisible) {
         int i = this.stringComponent.getCharPositionX(this.caret);
         int j = this.stringComponent.getCharPositionY(this.caret);
         g.drawLine(i, j, i, j + Font.getDefaultFont().getHeight());
      }
   }

   public void insert(char[] data, int offset, int length, int position) {
      if (offset + length > data.length) {
         throw new ArrayIndexOutOfBoundsException();
      }

      this.insert(new String(data, offset, length), position);
   }

   public void delete(int offset, int length) {
      if (offset + length > this.field.length()) {
         throw new StringIndexOutOfBoundsException();
      }

      String s = "";
      if (offset > 0) {
         s = this.getString().substring(0, offset);
      }

      if (offset + length < this.field.length()) {
         s = s + this.getString().substring(offset + length);
      }

      this.setString(s);
      this.repaint();
   }

   public int setMaxSize(int size) {
      if (size <= 0) {
         throw new IllegalArgumentException();
      }

      if (this.field.length() > size) {
         this.setString(this.getString().substring(0, size));
      }

      this.maxSize = size;
      return size;
   }

   public void setConstraints(int newConstraints) {
      if ((newConstraints & 65535) >= 0 && (newConstraints & 65535) <= 5) {
         this.constraints = newConstraints;
         if (!InputMethod.validate(this.field, newConstraints)) {
            this.setString("");
         }
      } else {
         throw new IllegalArgumentException("constraints " + newConstraints + " is an illegal value");
      }
   }

   @Override
   public int paint(Graphics g) {
      super.paintContent(g);
      g.translate(0, super.getHeight());
      int i = g.getColor();
      if (!this.hasFocus()) {
         g.setGrayScale(127);
      }

      g.drawRect(1, 1, this.owner.getWidth() - 3, this.stringComponent.getHeight() + 4);
      if (!this.hasFocus()) {
         g.setColor(i);
      }

      g.translate(3, 3);
      this.paintContent(g);
      g.translate(-3, -3);
      g.translate(0, -super.getHeight());
      return this.getHeight();
   }

   public TextField(String label, String text, int maxLength, int inputConstraints) {
      super(label);
      if (maxLength <= 0) {
         throw new IllegalArgumentException();
      }

      this.setConstraints(inputConstraints);
      if (!InputMethod.validate(text, inputConstraints)) {
         throw new IllegalArgumentException();
      }

      this.maxSize = maxLength;
      this.stringComponent = new StringComponent();
      if (text != null) {
         this.setString(text);
      } else {
         this.setString("");
      }

      this.stringComponent.setWidthDecreaser(8);
   }

   public void setCaretVisible(boolean state) {
      this.caretVisible = state;
   }

   @Override
   public boolean isFocusable() {
      return true;
   }

   public int getCaretPosition() {
      return this.caret;
   }

   @Override
   public void pointerPressed(int x, int y) {
      this.setCaretVisible(true);
      int i = x - 3;
      if (i <= 0) {
         this.setCaretPosition(0);
      } else if (this.field != null) {
         int j = this.field.length();
         int k = j;

         for (int l = 0; l <= j; l++) {
            int i1 = this.stringComponent.getCharPositionX(l);
            if (i1 >= i) {
               k = l;
               break;
            }
         }

         this.setCaretPosition(k);
      }

      this.repaint();
   }

   public String getString() {
      return this.field;
   }

   public int getMaxSize() {
      return this.maxSize;
   }

   public void insert(String src, int position) {
      if (!InputMethod.validate(src, this.constraints)) {
         throw new IllegalArgumentException();
      }

      if (this.field.length() + src.length() > this.maxSize) {
         throw new IllegalArgumentException();
      }

      String s = "";
      if (position > 0) {
         s = this.getString().substring(0, position);
      }

      s = s + src;
      if (position < this.field.length()) {
         s = s + this.getString().substring(position + 1);
      }

      this.setString(s);
      this.repaint();
   }

   public int size() {
      return this.field.length();
   }

   public void setCaretPosition(int position) {
      this.caret = position;
   }
}
