package javax.microedition.lcdui;

import emu.StringComponent;

public class StringItem extends Item {
   public StringComponent stringComponent;

   public Font getFont() {
      return Font.getDefaultFont();
   }

   public int getAppearanceMode() {
      return 0;
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom, boolean action) {
      Font font = Font.getDefaultFont();
      if (gameKeyCode == 1) {
         if (top > 0) {
            return top % font.getHeight() == 0 ? -font.getHeight() : -(top % font.getHeight());
         } else {
            return Integer.MAX_VALUE;
         }
      } else if (gameKeyCode == 6) {
         if (bottom < this.getHeight()) {
            return this.getHeight() - bottom < font.getHeight() ? this.getHeight() - bottom : font.getHeight();
         } else {
            return Integer.MAX_VALUE;
         }
      } else {
         return 0;
      }
   }

   public StringItem(String label, String text) {
      this(label, text, 0);
   }

   public void setText(String text) {
      this.stringComponent.setText(text);
      this.repaint();
   }

   @Override
   public void setPreferredSize(int width, int height) {
   }

   public void setFont(Font font) {
   }

   public String getText() {
      return this.stringComponent.text;
   }

   public StringItem(String label, String text, int appearanceMode) {
      super(label);
      this.stringComponent = new StringComponent(text);
   }

   @Override
   public int paint(Graphics g) {
      super.paintContent(g);
      g.translate(0, super.getHeight());
      this.stringComponent.paint(g);
      g.translate(0, -super.getHeight());
      return this.getHeight();
   }

   @Override
   public int getHeight() {
      return super.getHeight() + this.stringComponent.getHeight();
   }
}
