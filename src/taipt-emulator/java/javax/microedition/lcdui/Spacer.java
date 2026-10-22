package javax.microedition.lcdui;

public class Spacer extends Item {
   @Override
   public void addCommand(Command cmd) {
      throw new IllegalStateException("Spacer items can't have commands");
   }

   public void setMinimumSize(int minWidth, int minHeight) {
      if (minWidth < 0 || minHeight < 0) {
         throw new IllegalArgumentException();
      }
   }

   public Spacer(int minWidth, int minHeight) {
      super((String)null);
      this.setMinimumSize(minWidth, minHeight);
   }

   @Override
   public void setLabel(String label) {
      throw new IllegalStateException("Spacer items can't have labels");
   }

   @Override
   public void setDefaultCommand(Command cmd) {
      throw new IllegalStateException("Spacer items can't have commands");
   }

   @Override
   public int paint(Graphics g) {
      return 0;
   }
}
