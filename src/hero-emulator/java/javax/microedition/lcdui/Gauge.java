package javax.microedition.lcdui;

public class Gauge extends Item {
   public static final int CONTINUOUS_RUNNING = 2;
   public static final int INDEFINITE = -1;
   public static final int CONTINUOUS_IDLE = 0;
   public static final int INCREMENTAL_UPDATING = 3;
   public static final int IDEFINITE_FRAMES = 4;
   public static final int INCREMENTAL_IDLE = 1;
   public static int HEIGHT = 15;
   public static int PAINT_TIMEOUT = 500;
   public boolean interactive;
   public int prefWidth;
   public int indefiniteFrame;
   public int maxValue;
   public int value;
   public int prefHeight;

   @Override
   public void setItemCommandListener(ItemCommandListener l) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setItemCommandListener(l);
      }
   }

   @Override
   public void setLabel(String label) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setLabel(label);
      }
   }

   @Override
   public void setPreferredSize(int w, int h) {
      Screen screen;
      if ((screen = this.getOwner()) == null || !(screen instanceof Alert)) {
         super.setPreferredSize(w, h);
      }
   }

   public boolean hasIndefiniteRange() {
      return !this.isInteractive() && this.getMaxValue() == -1;
   }

   public void updateIndefiniteFrame() {
      if (this.hasIndefiniteRange() && (this.getValue() == 2 || this.getValue() == 3)) {
         if (this.indefiniteFrame + 1 < 4) {
            this.indefiniteFrame++;
         } else {
            this.indefiniteFrame = 0;
         }

         this.repaint();
      }
   }

   @Override
   public void setDefaultCommand(Command cmd) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setDefaultCommand(cmd);
      }
   }

   public int getValue() {
      return this.value;
   }

   @Override
   public void addCommand(Command cmd) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.addCommand(cmd);
      }
   }

   public void setValue(int newValue) {
      if (this.hasIndefiniteRange()) {
         if (newValue != 0 && newValue != 2 && newValue != 1 && newValue != 3) {
            throw new IllegalArgumentException();
         }

         if (newValue == 3 && this.value == 3) {
            this.updateIndefiniteFrame();
         } else {
            this.value = newValue;
            this.repaint();
         }
      } else {
         if (newValue < 0) {
            newValue = 0;
         }

         if (newValue > this.maxValue) {
            newValue = this.maxValue;
         }

         this.value = newValue;
         this.repaint();
      }
   }

   @Override
   public int getHeight() {
      return super.getHeight() + HEIGHT;
   }

   public Gauge(String label, boolean interactiveMode, int maximum, int initialValue) {
      super(label);
      this.interactive = interactiveMode;
      this.setMaxValue(maximum);
      this.setValue(initialValue);
   }

   public void setMaxValue(int newMaxValue) {
      if (newMaxValue > 0) {
         this.maxValue = newMaxValue;
         this.setValue(this.getValue());
      } else {
         if (this.isInteractive()) {
            throw new IllegalArgumentException();
         }

         if (newMaxValue != -1) {
            throw new IllegalArgumentException();
         }

         if (this.maxValue != -1) {
            this.maxValue = -1;
            this.value = 1;
            this.repaint();
         }
      }
   }

   @Override
   public void keyPressed(int keyCode) {
      if (Display.getGameAction(keyCode) == 2 && this.value > 0) {
         this.value--;
         this.repaint();
      } else if (Display.getGameAction(keyCode) == 5 && this.value < this.maxValue) {
         this.value++;
         this.repaint();
      }
   }

   @Override
   public void setLayout(int layoutDirectives) {
      if (this.owner == null || !(this.owner instanceof Alert)) {
         super.setLayout(layoutDirectives);
      }
   }

   public int getMaxValue() {
      return this.maxValue;
   }

   public boolean isInteractive() {
      return this.interactive;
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
   public int paint(Graphics g) {
      super.paintContent(g);
      g.translate(0, super.getHeight());
      if (this.hasFocus()) {
         g.drawRect(2, 2, this.owner.getWidth() - 5, HEIGHT - 5);
      }

      if (this.hasIndefiniteRange()) {
         if (this.getValue() != 0 && this.getValue() != 1) {
            int l;
            int j = ((l = (this.owner.getWidth() - 8 << 1) / 4) >>> 1) * this.indefiniteFrame;
            int k = 0;
            if (j + l > this.owner.getWidth() - 8) {
               k = j + l - (this.owner.getWidth() - 8);
               l -= k;
            }

            g.fillRect(j + 4, 4, l, HEIGHT - 8);
            if (k != 0) {
               g.fillRect(4, 4, k, HEIGHT - 8);
            }
         } else {
            int i = this.owner.getWidth() - 9;
            g.drawRect(4, 4, i, HEIGHT - 9);
         }
      } else {
         int i1 = (this.owner.getWidth() - 8) * this.value / this.maxValue;
         g.fillRect(4, 4, i1, HEIGHT - 8);
      }

      g.translate(0, -super.getHeight());
      return this.getHeight();
   }

   @Override
   public boolean isFocusable() {
      return this.interactive;
   }
}
