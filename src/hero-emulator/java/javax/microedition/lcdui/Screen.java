package javax.microedition.lcdui;

import emu.StringComponent;

public abstract class Screen extends Displayable {
   @Override
   public final void paint(Graphics g) {
      int i = 0;
      if (this.viewPortY == 0) {
         this.currentDisplay.setScrollUp(false);
      } else {
         this.currentDisplay.setScrollUp(true);
      }

      g.setGrayScale(255);
      g.fillRect(0, 0, this.getWidth(), this.getHeight());
      g.setGrayScale(0);
      if (this.getTicker() != null) {
         i = 0 + this.getTicker().paintContent(g);
      }

      g.translate(0, i);
      int j = i;
      StringComponent stringcomponent = new StringComponent(this.getTitle());
      i += stringcomponent.paint(g);
      g.drawLine(0, stringcomponent.getHeight(), this.getWidth(), stringcomponent.getHeight());
      i++;
      g.translate(0, i - j);
      j = i;
      g.setClip(0, 0, this.getWidth(), this.getHeight() - i);
      g.translate(0, -this.viewPortY);
      i += this.paintContent(g);
      g.translate(0, this.viewPortY);
      if (i - this.viewPortY > this.getHeight()) {
         this.currentDisplay.setScrollDown(true);
      } else {
         this.currentDisplay.setScrollDown(false);
      }

      g.translate(0, -j);
   }

   @Override
   public void keyRepeated(int keyCode) throws Throwable {
      this.keyPressed(keyCode);
   }

   public abstract int paintContent(Graphics g);

   public abstract int traverse(int gameKeyCode, int top, int bottom);

   public void scroll(int gameKeyCode) {
      this.viewPortY = this.viewPortY + this.traverse(gameKeyCode, this.viewPortY, this.viewPortY + this.viewPortHeight);
      this.repaint();
   }

   @Override
   public void keyPressed(int keyCode) throws Throwable {
      if ((keyCode = Display.getGameAction(keyCode)) == 1 || keyCode == 6) {
         this.viewPortY = this.viewPortY + this.traverse(keyCode, this.viewPortY, this.viewPortY + this.viewPortHeight);
         this.repaint();
      }
   }

   public Screen(String screenTitle) {
      super(screenTitle);
   }

   @Override
   public void hideNotify() {
      super.hideNotify();
   }

   @Override
   public void showNotify() {
      this.viewPortY = 0;
      super.showNotify();
   }

   @Override
   public void repaint() {
      super.repaint();
   }
}
