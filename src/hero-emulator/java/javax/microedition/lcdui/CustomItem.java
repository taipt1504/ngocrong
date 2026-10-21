package javax.microedition.lcdui;

public abstract class CustomItem extends Item {
   public static final int KEY_REPEAT = 16;
   public static final int TRAVERSE_HORIZONTAL = 1;
   public static final int KEY_RELEASE = 8;
   public static final int NONE = 0;
   public static final int POINTER_RELEASE = 64;
   public static final int POINTER_PRESS = 32;
   public static final int TRAVERSE_VERTICAL = 2;
   public static final int KEY_PRESS = 4;
   public static final int POINTER_DRAG = 128;
   public int width = 0;
   public int height = 0;

   public void showNotify() {
   }

   @Override
   public final void repaint() {
      super.repaint();
   }

   @Override
   public int paint(Graphics g) {
      this.width = this.getPrefContentWidth(-1);
      this.height = this.getPrefContentHeight(-1);
      super.paintContent(g);
      g.translate(0, super.getHeight());
      this.paint(g, this.width, this.height);
      return this.height;
   }

   public abstract int getPrefContentHeight(int value4);

   public abstract void paint(Graphics g2, int value2, int value3);

   public void traverseOut() {
   }

   public abstract int getMinContentWidth();

   @Override
   public void pointerPressed(int x, int y) {
   }

   public final int getInteractionModes() {
      return 0;
   }

   @Override
   public void keyPressed(int keyCode) {
   }

   public void pointerDragged(int x, int y) {
   }

   public abstract int getMinContentHeight();

   public boolean traverse(int dir, int viewportWidth, int viewportHeight, int[] visRect_inout) {
      return false;
   }

   public final void invalidate() {
      this.repaintOwner();
   }

   public void keyReleased(int keyCode) {
   }

   public CustomItem(String label) {
      super(label);
   }

   public void keyRepeated(int keyCode) {
   }

   @Override
   public int getHeight() {
      return super.getHeight() + this.height;
   }

   public int getGameAction(int keycode) {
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

   public abstract int getPrefContentWidth(int value);

   public void hideNotify() {
   }

   public final void repaint(int x, int y, int w, int h) {
      this.repaint();
   }

   public void pointerReleased(int x, int y) {
   }

   public void sizeChanged(int w, int h) {
   }
}
