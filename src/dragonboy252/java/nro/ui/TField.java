package nro.ui;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextBox;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.util.Rms;
import nro.util.mResources;
import nro.util.mSystem;

public final class TField implements IActionListener {
   public static int typeXpeed = 2;
   public static final int[] MAX_TIME_TO_CONFIRM_KEY = new int[]{18, 14, 11, 9, 6, 4, 2};
   public static int CARET_HEIGHT = 0;
   public static int unusedModeReset;
   public static boolean isQwerty;
   public static String[] print = new String[]{
      " 0",
      ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1",
      "abc2áàảãạâấầẩẫậăắằẳẵặ2",
      "def3đéèẻẽẹêếềểễệ3",
      "ghi4íìỉĩị4",
      "jkl5",
      "mno6óòỏõọôốồổỗộơớờởỡợ6",
      "pqrs7",
      "tuv8úùủũụưứừửữự8",
      "wxyz9ýỳỷỹỵ9",
      "*",
      "#"
   };
   public static String[] printA = new String[]{"0", "1", "abc2", "def3", "ghi4", "jkl5", "mno6", "pqrs7", "tuv8", "wxyz9", "0", "0"};
   public static int changeModeKey = 11;
   public static Image imgClear = mSystem.load("/mainImage/myTexture2der.png");
   public static Image imgTf = mSystem.load("/mainImage/myTexture2dtf.png");
   public boolean unusedFlag = false;
   public String title = "";
   public String text = "";
   public String passwordText = "";
   public String paintedText = "";
   /** Shown instead of a non-empty text (LoginMask); the text itself, what is sent, stays as it is. */
   public String mask;
   public int caretPos = 0;
   public int counter = 0;
   public int maxTextLength = 500;
   public int offsetX = 0;
   public int lastKey = -1984;
   public int keyInActiveState = 0;
   public int indexOfActiveChar = 0;
   public int showCaretCounter = 10;
   public int inputType = 0;
   public int mode = 0;
   public String name = "";
   public boolean resetClip = true;
   public boolean isPaintCarret = true;
   public Command cmdClear;
   public int height;
   public boolean isFocus;
   public int x;
   public int width;
   public boolean justReturnFromTextBox;
   public int y;

   public final void setMaxTextLenght(int maxTextLenght) {
      this.maxTextLength = maxTextLenght;
   }

   public final String getText() {
      return this.text;
   }

   public final void update() {
      this.isPaintCarret = true;
      this.counter++;
      if (this.keyInActiveState > 0) {
         this.keyInActiveState--;
         if (this.keyInActiveState == 0) {
            this.indexOfActiveChar = 0;
            if (this.mode == 1 && this.lastKey != changeModeKey) {
               this.mode = 0;
            }

            this.lastKey = -1984;
            this.setPasswordText();
         }
      }

      if (this.showCaretCounter > 0) {
         this.showCaretCounter--;
      }

      if (GameCanvas.isPointerJustRelease) {
         if (GameCanvas.isPointerHoldIn(this.x + this.width - 20, this.y, 40, this.height)) {
            this.text = "";
            this.caretPos = 0;
            this.setOffset();
            this.setPasswordText();
            this.isFocus = true;
            return;
         }

         if (GameCanvas.isPointerHoldIn(this.x, this.y, this.width, this.height)) {
            this.doChangeToTextBox();
            return;
         }

         this.isFocus = false;
      }
   }

   public final void paint(mGraphics g) {
      if (this.resetClip) {
         g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      }

      boolean flag = this.isFocus;
      if (this.inputType == 2) {
         this.paintedText = this.passwordText;
      } else {
         this.paintedText = this.text;
      }

      if (this.mask != null && this.text != null && this.text.length() > 0) {
         this.paintedText = this.mask; // Control Manager: LoginMask
      }

      int i = this.x;
      int j = this.y - 1;
      int k = this.width;
      int l = this.height;
      int i1 = 6 + this.offsetX + this.x;
      int j1 = this.y + (this.height - mFont.tahoma_8b.getWidth()) / 2;
      String s = this.name;
      String s1 = this.paintedText;
      int k1 = j1;
      int l1 = i1;
      int i2 = l;
      int j2 = k;
      int k2 = j;
      int l2 = i;
      mGraphics mgraphics = g;
      g.setColor(0);
      if (flag) {
         g.drawRegion(imgTf, 0, 81, 29, 27, 0, l2, k2, 0);
         g.drawRegion(imgTf, 0, 135, 29, 27, 0, l2 + j2 - 29, k2, 0);
         g.drawRegion(imgTf, 0, 108, 29, 27, 0, l2 + j2 - 58, k2, 0);

         for (int i3 = 0; i3 < (j2 - 58) / 29; i3++) {
            mgraphics.drawRegion(imgTf, 0, 108, 29, 27, 0, l2 + 29 + i3 * 29, k2, 0);
         }
      } else {
         g.drawRegion(imgTf, 0, 0, 29, 27, 0, l2, k2, 0);
         g.drawRegion(imgTf, 0, 54, 29, 27, 0, l2 + j2 - 29, k2, 0);
         g.drawRegion(imgTf, 0, 27, 29, 27, 0, l2 + j2 - 58, k2, 0);

         for (int j3 = 0; j3 < (j2 - 58) / 29; j3++) {
            mgraphics.drawRegion(imgTf, 0, 27, 29, 27, 0, l2 + 29 + j3 * 29, k2, 0);
         }
      }

      mgraphics.setClip(l2 + 3, k2 + 1, j2 - 4, i2);
      if (s1 != null && !s1.equals("")) {
         mFont.tahoma_8b.drawString(mgraphics, s1, l1, k1, 0);
      } else if (s != null) {
         if (flag) {
            mFont.tahoma_7b_focus.drawString(mgraphics, s, l1, k1 + 2, 0);
         } else {
            mFont.tahoma_7b_unfocus.drawString(mgraphics, s, l1, k1 + 2, 0);
         }
      }

      g.setColor(0);
      if (this.isFocus && this.isPaintCarret) {
         if (this.keyInActiveState == 0 && (this.showCaretCounter > 0 || this.counter / 5 % 2 == 0)) {
            g.setColor(7999781);
            g.fillRect(
               7 + this.offsetX + this.x + mFont.tahoma_8b.getWidth(this.paintedText.substring(0, Math.min(this.caretPos, this.paintedText.length()))) - 1,
               this.y + (this.height - CARET_HEIGHT) / 2 + 1,
               1,
               CARET_HEIGHT
            );
         }

         GameCanvas.resetTrans(g);
         if (this.text != null && this.text.length() > 0 && GameCanvas.isTouch && flag) {
            g.drawImage(imgClear, this.x + this.width - 13, this.y + this.height / 2 + 1, 3);
         }
      }
   }

   public final void setText(String str) {
      if (str != null) {
         this.lastKey = -1984;
         this.keyInActiveState = 0;
         this.indexOfActiveChar = 0;
         this.text = str;
         this.paintedText = str;
         this.setPasswordText();
         this.caretPos = str.length();
         this.setOffset();
      }
   }

   public final void setIputType(int iputType) {
      this.inputType = iputType;
      short short1 = 500;
      this.maxTextLength = short1;
   }

   public final boolean keyPressed(int keyCode) {
      if (keyCode != 8 && keyCode != -8 && keyCode != 204) {
         if (keyCode >= 65 && keyCode <= 122 && !isQwerty) {
            isQwerty = true;
            unusedModeReset = 0;
            Rms.saveRMSInt("qwerty", 1);
         }

         if (isQwerty) {
            if (keyCode == 45) {
               if (keyCode == this.lastKey && this.keyInActiveState < MAX_TIME_TO_CONFIRM_KEY[typeXpeed]) {
                  this.text = this.text.substring(0, this.caretPos - 1) + '_';
                  this.paintedText = this.text;
                  this.setPasswordText();
                  this.setOffset();
                  this.lastKey = -1984;
                  return false;
               }

               this.lastKey = 45;
            }

            if (keyCode >= 32) {
               this.insertChar(keyCode);
               return false;
            }
         }

         if (keyCode == changeModeKey) {
            this.mode++;
            if (this.mode > 3) {
               this.mode = 0;
            }

            this.keyInActiveState = 1;
            this.lastKey = keyCode;
            return false;
         } else {
            if (keyCode == 42) {
               keyCode = 58;
            }

            if (keyCode == 35) {
               keyCode = 59;
            }

            if (keyCode < 48 || keyCode > 59) {
               this.indexOfActiveChar = 0;
               this.lastKey = -1984;
               if (keyCode == 14) {
                  if (this.caretPos > 0) {
                     this.caretPos--;
                     this.setOffset();
                     this.showCaretCounter = 10;
                     return false;
                  }
               } else if (keyCode == 15) {
                  if (this.caretPos < this.text.length()) {
                     this.caretPos++;
                     this.setOffset();
                     this.showCaretCounter = 10;
                     return false;
                  }
               } else {
                  if (keyCode == 19) {
                     this.clear();
                     return false;
                  }

                  this.lastKey = keyCode;
               }
            } else if (this.inputType == 0 || this.inputType == 2 || this.inputType == 3) {
               int i = keyCode;
               String[] astring;
               if (this.inputType != 2 && this.inputType != 3) {
                  astring = print;
               } else {
                  astring = printA;
               }

               if (i == this.lastKey) {
                  this.indexOfActiveChar = (this.indexOfActiveChar + 1) % astring[i - 48].length();
                  char c0 = astring[i - 48].charAt(this.indexOfActiveChar);
                  char c1;
                  if (this.mode == 0) {
                     c1 = Character.toLowerCase(c0);
                  } else if (this.mode == 1) {
                     c1 = Character.toUpperCase(c0);
                  } else if (this.mode == 2) {
                     c1 = Character.toUpperCase(c0);
                  } else {
                     c1 = astring[i - 48].charAt(astring[i - 48].length() - 1);
                  }

                  String s = this.text.substring(0, this.caretPos - 1) + c1;
                  if (this.caretPos < this.text.length()) {
                     s = s + this.text.substring(this.caretPos, this.text.length());
                  }

                  this.text = s;
                  this.keyInActiveState = MAX_TIME_TO_CONFIRM_KEY[typeXpeed];
                  this.setPasswordText();
               } else if (this.text.length() < this.maxTextLength) {
                  if (this.mode == 1 && this.lastKey != -1984) {
                     this.mode = 0;
                  }

                  this.indexOfActiveChar = 0;
                  char c2 = astring[i - 48].charAt(this.indexOfActiveChar);
                  char c3;
                  if (this.mode == 0) {
                     c3 = Character.toLowerCase(c2);
                  } else if (this.mode == 1) {
                     c3 = Character.toUpperCase(c2);
                  } else if (this.mode == 2) {
                     c3 = Character.toUpperCase(c2);
                  } else {
                     c3 = astring[i - 48].charAt(astring[i - 48].length() - 1);
                  }

                  String s1 = this.text.substring(0, this.caretPos) + c3;
                  if (this.caretPos < this.text.length()) {
                     s1 = s1 + this.text.substring(this.caretPos, this.text.length());
                  }

                  this.text = s1;
                  this.keyInActiveState = MAX_TIME_TO_CONFIRM_KEY[typeXpeed];
                  this.caretPos++;
                  this.setPasswordText();
                  this.setOffset();
               }

               this.lastKey = i;
            } else if (this.inputType == 1) {
               this.insertChar(keyCode);
               this.keyInActiveState = 1;
            }

            return true;
         }
      } else {
         this.clear();
         return true;
      }
   }

   public void setPasswordText() {
      if (this.inputType == 2) {
         this.passwordText = "";

         for (int i = 0; i < this.text.length(); i++) {
            this.passwordText = this.passwordText + "*";
         }

         if (this.keyInActiveState > 0 && this.caretPos > 0) {
            this.passwordText = this.passwordText.substring(0, this.caretPos - 1)
               + this.text.charAt(this.caretPos - 1)
               + this.passwordText.substring(this.caretPos, this.passwordText.length());
         }
      }
   }

   public TField() {
      this.text = "";
      CARET_HEIGHT = mFont.tahoma_8b.getWidth() + 1;
      this.cmdClear = new Command(mResources.delete, this, 1000, null);
      unusedModeReset = 0;
      if (Rms.loadRMSInt("qwerty") == 1) {
         isQwerty = true;
      }
   }

   public final void clear() {
      if (this.caretPos > 0 && this.text.length() > 0) {
         this.text = this.text.substring(0, this.caretPos - 1) + this.text.substring(this.caretPos, this.text.length());
         this.caretPos--;
         this.setOffset();
         this.setPasswordText();
      }
   }

   public void insertChar(int keyCode) {
      if (keyCode == 432) {
         keyCode = 119;
      }

      if ((this.inputType != 2 && this.inputType != 3 || keyCode >= 48 && keyCode <= 57 || keyCode >= 65 && keyCode <= 90 || keyCode >= 97 && keyCode <= 122)
         && this.text.length() < this.maxTextLength) {
         String s = this.text.substring(0, this.caretPos) + (char)keyCode;
         if (this.caretPos < this.text.length()) {
            s = s + this.text.substring(this.caretPos, this.text.length());
         }

         this.text = s;
         this.caretPos++;
         this.setPasswordText();
         this.setOffset();
      }
   }

   public void setOffset() {
      if (this.inputType == 2) {
         this.paintedText = this.passwordText;
      } else {
         this.paintedText = this.text;
      }

      if (this.mask != null && this.text != null && this.text.length() > 0) {
         this.paintedText = this.mask; // Control Manager: LoginMask (the offset of what is shown)
         this.offsetX = 0;
         return;
      }

      if (this.offsetX < 0 && mFont.tahoma_8b.getWidth(this.paintedText) + this.offsetX < this.width - 6 - 13) {
         this.offsetX = this.width - 10 - mFont.tahoma_8b.getWidth(this.paintedText);
      }

      if (this.offsetX + mFont.tahoma_8b.getWidth(this.paintedText.substring(0, this.caretPos)) <= 0) {
         this.offsetX = -mFont.tahoma_8b.getWidth(this.paintedText.substring(0, this.caretPos));
         this.offsetX += 40;
      } else if (this.offsetX + mFont.tahoma_8b.getWidth(this.paintedText.substring(0, this.caretPos)) >= this.width - 22) {
         this.offsetX = this.width - 10 - mFont.tahoma_8b.getWidth(this.paintedText.substring(0, this.caretPos)) - 12;
      }

      if (this.offsetX > 0) {
         this.offsetX = 0;
      }
   }

   public final void perform(int idAction, Object p) {
      switch (idAction) {
         case 1000:
            this.clear();
      }
   }

   static {
      String[] astring = new String[]{"abc", "Abc", "ABC", "123"};
      int[][] aint = new int[][]{
         {32, 48},
         {49, 69},
         {50, 84},
         {51, 85},
         {52, 68},
         {53, 71},
         {54, 74},
         {55, 67},
         {56, 66},
         {57, 77},
         {42, 128},
         {35, 137},
         {33, 113},
         {63, 97},
         {64, 121, 122},
         {46, 111},
         {44, 108}
      };
   }

   public final void doChangeToTextBox() {
      TextBox textbox;
      (textbox = new TextBox(this.name, "", this.maxTextLength, 0)).addCommand(new javax.microedition.lcdui.Command(mResources.OK, 4, 0));
      textbox.addCommand(new javax.microedition.lcdui.Command(mResources.CANCEL, 3, 0));
      textbox.setCommandListener(new TextBoxListener(this, textbox));

      try {
         if (this.inputType == 2) {
            textbox.setConstraints(65536);
         } else if (this.inputType == 1) {
            textbox.setConstraints(2);
         } else {
            textbox.setConstraints(0);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      textbox.setString(this.text);
      textbox.setMaxSize(this.maxTextLength);
      Display.getDisplay(TaiptMidlet.instance).setCurrent(textbox);
   }
}
